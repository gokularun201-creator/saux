(() => {
  const SUPABASE_URL = "https://qruojyfihzlakkljtkoo.supabase.co";
  const SUPABASE_ANON_KEY = "sb_publishable_YCGmQCIlwFIS8hUD7HxD0A_sFZ00JCI";

  const PROVIDER_PRESETS = {
    openai: { baseUrl: "https://api.openai.com/v1", model: "gpt-4o-mini" },
    groq: { baseUrl: "https://api.groq.com/openai/v1", model: "llama-3.3-70b-versatile" },
    openrouter: { baseUrl: "https://openrouter.ai/api/v1", model: "openai/gpt-4o-mini" },
    custom: { baseUrl: "https://api.openai.com/v1", model: "gpt-4o-mini" },
  };

  const DEFAULT_SETTINGS = {
    provider: "openai",
    baseUrl: "https://api.openai.com/v1",
    model: "gpt-4o-mini",
    apiKey: "",
    systemPrompt: "You are Saux, a helpful, precise AI assistant.",
  };

  const STORAGE_KEYS = {
    settings: "saux_web_settings_v1",
    conversations: "saux_web_conversations_v1",
    memories: "saux_web_memories_v1",
  };

  let supabaseClient = null;
  if (window.supabase && typeof window.supabase.createClient === "function") {
    supabaseClient = window.supabase.createClient(SUPABASE_URL, SUPABASE_ANON_KEY);
  }

  const state = {
    user: null,
    conversations: loadJson(STORAGE_KEYS.conversations, []),
    activeConvId: null,
    memories: loadJson(STORAGE_KEYS.memories, []),
    settings: { ...DEFAULT_SETTINGS, ...loadJson(STORAGE_KEYS.settings, {}) },
    webSearchEnabled: false,
    pendingAttachment: null,
    isSending: false,
  };

  // DOM refs
  const sidebar = document.getElementById("sidebar");
  const sidebarBackdrop = document.getElementById("sidebarBackdrop");
  const menuToggleBtn = document.getElementById("menuToggleBtn");
  const newChatBtn = document.getElementById("newChatBtn");
  const brandBtn = document.getElementById("brandBtn");
  const navItems = document.querySelectorAll(".nav-item");
  const views = document.querySelectorAll(".view");
  const conversationList = document.getElementById("conversationList");
  const syncBadge = document.getElementById("syncBadge");
  const authArea = document.getElementById("authArea");
  const activeTitle = document.getElementById("activeTitle");
  const providerBadge = document.getElementById("providerBadge");
  const openSettingsQuickBtn = document.getElementById("openSettingsQuickBtn");
  const messagesContainer = document.getElementById("messagesContainer");
  const composerForm = document.getElementById("composerForm");
  const promptInput = document.getElementById("promptInput");
  const fileInput = document.getElementById("fileInput");
  const attachmentPreview = document.getElementById("attachmentPreview");
  const webSearchToggle = document.getElementById("webSearchToggle");
  const voiceInputBtn = document.getElementById("voiceInputBtn");
  const sendBtn = document.getElementById("sendBtn");

  // Memories & Tools & Settings refs
  const memoryForm = document.getElementById("memoryForm");
  const memoryKind = document.getElementById("memoryKind");
  const memoryText = document.getElementById("memoryText");
  const memoriesList = document.getElementById("memoriesList");
  const searchTestForm = document.getElementById("searchTestForm");
  const searchTestInput = document.getElementById("searchTestInput");
  const searchTestResults = document.getElementById("searchTestResults");
  const settingsForm = document.getElementById("settingsForm");
  const providerSelect = document.getElementById("providerSelect");
  const baseUrlInput = document.getElementById("baseUrlInput");
  const modelInput = document.getElementById("modelInput");
  const apiKeyInput = document.getElementById("apiKeyInput");
  const systemPromptInput = document.getElementById("systemPromptInput");
  const clearKeyBtn = document.getElementById("clearKeyBtn");

  function loadJson(key, fallback) {
    try {
      const raw = localStorage.getItem(key);
      return raw ? JSON.parse(raw) : fallback;
    } catch {
      return fallback;
    }
  }

  function saveJson(key, value) {
    try {
      localStorage.setItem(key, JSON.stringify(value));
    } catch {
      // ignore quota errors
    }
  }

  function uid(prefix = "id") {
    if (window.crypto && typeof window.crypto.randomUUID === "function") {
      return `${prefix}_${window.crypto.randomUUID()}`;
    }
    return `${prefix}_${Date.now()}_${Math.random().toString(36).slice(2, 8)}`;
  }

  function closeSidebarMobile() {
    sidebar.classList.remove("open");
    sidebarBackdrop.classList.add("hidden");
  }

  function switchView(viewName) {
    navItems.forEach((btn) => btn.classList.toggle("active", btn.dataset.view === viewName));
    views.forEach((view) => view.classList.toggle("active", view.id === `view-${viewName}`));
    closeSidebarMobile();
  }

  function getActiveConversation() {
    return state.conversations.find((c) => c.id === state.activeConvId) || null;
  }

  function updateProviderBadge() {
    if (state.settings.apiKey) {
      providerBadge.textContent = `${state.settings.provider} • ${state.settings.model}`;
    } else {
      providerBadge.textContent = "Demo Mode (Set API Key)";
    }
  }

  function renderAuthArea() {
    authArea.innerHTML = "";
    if (!state.user) {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.className = "btn-google";
      btn.textContent = "Continue with Google";
      btn.addEventListener("click", signInWithGoogle);
      authArea.appendChild(btn);
      syncBadge.textContent = "Local";
      return;
    }

    syncBadge.textContent = "Synced";
    const pill = document.createElement("div");
    pill.className = "user-pill";

    const email = document.createElement("div");
    email.className = "user-email";
    email.textContent = state.user.email || "Signed in";

    const actions = document.createElement("div");
    actions.className = "user-actions";

    const switchBtn = document.createElement("button");
    switchBtn.type = "button";
    switchBtn.className = "btn-small";
    switchBtn.textContent = "Switch Account";
    switchBtn.addEventListener("click", signInWithGoogle);

    const logoutBtn = document.createElement("button");
    logoutBtn.type = "button";
    logoutBtn.className = "btn-small";
    logoutBtn.textContent = "Log Out";
    logoutBtn.addEventListener("click", signOut);

    actions.append(switchBtn, logoutBtn);
    pill.append(email, actions);
    authArea.appendChild(pill);
  }

  function renderConversations() {
    conversationList.innerHTML = "";
    if (!state.conversations.length) {
      const empty = document.createElement("div");
      empty.style.color = "var(--muted)";
      empty.style.fontSize = "0.82rem";
      empty.style.padding = "0.4rem 0.25rem";
      empty.textContent = "No conversations yet.";
      conversationList.appendChild(empty);
      return;
    }

    state.conversations.forEach((conv) => {
      const row = document.createElement("div");
      row.className = `conv-item${conv.id === state.activeConvId ? " active" : ""}`;

      const titleBtn = document.createElement("span");
      titleBtn.className = "conv-title";
      titleBtn.textContent = conv.title || "New Chat";
      row.addEventListener("click", () => {
        state.activeConvId = conv.id;
        switchView("chat");
        renderConversations();
        renderMessages();
      });

      const delBtn = document.createElement("button");
      delBtn.type = "button";
      delBtn.className = "conv-del";
      delBtn.title = "Delete conversation";
      delBtn.textContent = "✕";
      delBtn.addEventListener("click", (e) => {
        e.stopPropagation();
        deleteConversation(conv.id);
      });

      row.append(titleBtn, delBtn);
      conversationList.appendChild(row);
    });
  }

  function renderMessages() {
    const conv = getActiveConversation();
    activeTitle.textContent = conv ? conv.title || "Saux Chat" : "Saux Assistant";
    messagesContainer.innerHTML = "";

    if (!conv || !conv.messages.length) {
      const welcome = document.createElement("div");
      welcome.className = "welcome-card";
      welcome.innerHTML = `
        <svg viewBox="0 0 108 108" width="84" height="84" aria-hidden="true">
          <rect width="108" height="108" rx="24" fill="#0B0F19" />
          <path fill="#1E293B" d="M54,14 A40,40 0 1 0 54,94 A40,40 0 1 0 54,14 Z" />
          <path fill="none" stroke="#38BDF8" stroke-width="2.5" d="M54,26 A28,28 0 1 0 54,82 A28,28 0 1 0 54,26 Z" />
          <path fill="#2563EB" d="M66,38 C66,38 42,34 42,46 C42,56 66,54 66,64 C66,74 42,70 42,70 L42,65 C42,65 60,68 60,62 C60,54 36,56 36,44 C36,32 66,32 66,32 Z" />
          <path fill="#38BDF8" d="M66,38 L66,33 C66,33 46,33 42,44 C44,38 56,38 66,38 Z" />
          <path fill="#60A5FA" d="M70,32 L72,36 L76,38 L72,40 L70,44 L68,40 L64,38 L68,36 Z" />
        </svg>
        <h1>How can Saux help today?</h1>
        <p>Chat with your configured AI model, search the web with Saux Search, and sync conversations &amp; memories with Supabase.</p>
        <div class="starter-grid">
          <button class="starter-btn" type="button" data-prompt="Summarize what Saux can do on Android and Web.">Summarize Saux features</button>
          <button class="starter-btn" type="button" data-prompt="Search the web for the latest Android Studio release notes.">Search latest Android news</button>
          <button class="starter-btn" type="button" data-prompt="Help me draft a clean Kotlin coroutine helper with error handling.">Write Kotlin coroutine helper</button>
        </div>
      `;
      welcome.querySelectorAll(".starter-btn").forEach((btn) => {
        btn.addEventListener("click", () => {
          promptInput.value = btn.dataset.prompt;
          sendMessage();
        });
      });
      messagesContainer.appendChild(welcome);
      return;
    }

    conv.messages.forEach((msg) => {
      const row = document.createElement("div");
      row.className = `msg-row ${msg.role}`;

      const bubble = document.createElement("div");
      bubble.className = "msg-bubble";
      bubble.textContent = msg.content;

      const meta = document.createElement("div");
      meta.className = "msg-meta";
      meta.textContent = msg.role === "user" ? "You" : "Saux";

      row.append(bubble, meta);
      messagesContainer.appendChild(row);
    });
    messagesContainer.scrollTop = messagesContainer.scrollHeight;
  }

  function renderMemories() {
    memoriesList.innerHTML = "";
    if (!state.memories.length) {
      memoriesList.innerHTML = `<div class="list-item"><div class="list-item-body"><p>No memories saved yet.</p></div></div>`;
      return;
    }
    state.memories.forEach((mem) => {
      const item = document.createElement("div");
      item.className = "list-item";

      const body = document.createElement("div");
      body.className = "list-item-body";
      const kind = document.createElement("strong");
      kind.textContent = mem.kind;
      const text = document.createElement("p");
      text.textContent = mem.text;
      body.append(kind, text);

      const del = document.createElement("button");
      del.type = "button";
      del.className = "btn-small";
      del.textContent = "Delete";
      del.addEventListener("click", () => deleteMemory(mem.id));

      item.append(body, del);
      memoriesList.appendChild(item);
    });
  }

  function hydrateSettingsForm() {
    providerSelect.value = state.settings.provider || "openai";
    baseUrlInput.value = state.settings.baseUrl || DEFAULT_SETTINGS.baseUrl;
    modelInput.value = state.settings.model || DEFAULT_SETTINGS.model;
    apiKeyInput.value = state.settings.apiKey || "";
    systemPromptInput.value = state.settings.systemPrompt || DEFAULT_SETTINGS.systemPrompt;
    updateProviderBadge();
  }

  // Supabase Auth & Sync
  async function signInWithGoogle() {
    if (!supabaseClient) {
      alert("Supabase client failed to load.");
      return;
    }
    const { error } = await supabaseClient.auth.signInWithOAuth({
      provider: "google",
      options: { redirectTo: window.location.origin },
    });
    if (error) {
      alert(`Google sign-in error: ${error.message}`);
    }
  }

  async function signOut() {
    if (!supabaseClient) return;
    await supabaseClient.auth.signOut();
    state.user = null;
    renderAuthArea();
  }

  async function syncFromSupabase() {
    if (!supabaseClient || !state.user) return;
    const { data: convs, error: convErr } = await supabaseClient
      .from("conversations")
      .select("id, title, updated_at")
      .order("updated_at", { ascending: false })
      .limit(40);
    if (!convErr && convs && convs.length) {
      const hydrated = [];
      for (const c of convs) {
        const { data: turns } = await supabaseClient
          .from("conversation_turns")
          .select("id, turn_index, role, content_json")
          .eq("conversation_id", c.id)
          .order("turn_index", { ascending: true });
        hydrated.push({
          id: c.id,
          title: c.title || "Saux Chat",
          messages: (turns || []).map((t) => ({
            id: t.id,
            role: t.role,
            content: t.content_json?.text || JSON.stringify(t.content_json || {}),
          })),
        });
      }
      state.conversations = hydrated;
      if (!state.activeConvId && hydrated.length) {
        state.activeConvId = hydrated[0].id;
      }
      saveJson(STORAGE_KEYS.conversations, state.conversations);
      renderConversations();
      renderMessages();
    }

    const { data: mems, error: memErr } = await supabaseClient
      .from("memories")
      .select("id, kind, text, updated_at")
      .order("updated_at", { ascending: false });
    if (!memErr && mems) {
      state.memories = mems;
      saveJson(STORAGE_KEYS.memories, state.memories);
      renderMemories();
    }
  }

  async function persistConversationToSupabase(conv) {
    if (!supabaseClient || !state.user) return;
    await supabaseClient.from("conversations").upsert({
      id: conv.id,
      user_id: state.user.id,
      title: (conv.title || "Saux Chat").slice(0, 50),
      updated_at: new Date().toISOString(),
    });
    const turnRows = conv.messages.map((m, idx) => ({
      id: m.id,
      conversation_id: conv.id,
      user_id: state.user.id,
      turn_index: idx,
      role: m.role,
      content_json: { text: m.content },
    }));
    if (turnRows.length) {
      await supabaseClient.from("conversation_turns").upsert(turnRows);
    }
  }

  async function deleteConversation(convId) {
    state.conversations = state.conversations.filter((c) => c.id !== convId);
    if (state.activeConvId === convId) {
      state.activeConvId = state.conversations[0]?.id || null;
    }
    saveJson(STORAGE_KEYS.conversations, state.conversations);
    renderConversations();
    renderMessages();
    if (supabaseClient && state.user) {
      await supabaseClient.from("conversations").delete().eq("id", convId);
    }
  }

  async function deleteMemory(memId) {
    state.memories = state.memories.filter((m) => m.id !== memId);
    saveJson(STORAGE_KEYS.memories, state.memories);
    renderMemories();
    if (supabaseClient && state.user) {
      await supabaseClient.from("memories").delete().eq("id", memId);
    }
  }

  // Saux Free Web Search via /api/search
  async function runSauxWebSearch(query) {
    const resp = await fetch(`/api/search?q=${encodeURIComponent(query)}`);
    if (!resp.ok) {
      throw new Error(`Search HTTP ${resp.status}`);
    }
    return resp.json();
  }

  // AI completion
  async function callModel(messages) {
    if (!state.settings.apiKey) {
      const last = messages[messages.length - 1]?.content || "";
      return (
        "Saux Demo Mode (no API key configured yet).\n\n" +
        `You said: "${last}"\n\n` +
        "To connect a live AI model (OpenAI, Groq, OpenRouter, or custom endpoint), click \"Configure Model\" in the top bar and paste your API key."
      );
    }

    const baseUrl = state.settings.baseUrl.replace(/\/+$/, "");
    const response = await fetch(`${baseUrl}/chat/completions`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${state.settings.apiKey}`,
      },
      body: JSON.stringify({
        model: state.settings.model,
        messages,
      }),
    });

    if (!response.ok) {
      const errText = await response.text();
      throw new Error(`Provider HTTP ${response.status}: ${errText.slice(0, 300)}`);
    }

    const data = await response.json();
    return data.choices?.[0]?.message?.content || "(Empty response)";
  }

  async function sendMessage() {
    if (state.isSending) return;
    const rawText = promptInput.value.trim();
    if (!rawText && !state.pendingAttachment) return;

    let conv = getActiveConversation();
    if (!conv) {
      conv = {
        id: uid("conv"),
        title: rawText.slice(0, 50) || "New Chat",
        messages: [],
      };
      state.conversations.unshift(conv);
      state.activeConvId = conv.id;
    }

    const userContent = state.pendingAttachment
      ? `${rawText}\n\n[Attached: ${state.pendingAttachment.name}]\n${state.pendingAttachment.preview}`
      : rawText;

    conv.messages.push({ id: uid("turn"), role: "user", content: userContent });
    if (conv.messages.length === 1) {
      conv.title = (rawText || "Attachment").slice(0, 50);
    }

    promptInput.value = "";
    state.pendingAttachment = null;
    attachmentPreview.classList.add("hidden");
    saveJson(STORAGE_KEYS.conversations, state.conversations);
    renderConversations();
    renderMessages();

    state.isSending = true;
    sendBtn.disabled = true;
    sendBtn.textContent = "Thinking...";

    try {
      let searchContext = "";
      if (state.webSearchEnabled && rawText) {
        try {
          const searchData = await runSauxWebSearch(rawText);
          if (searchData.results && searchData.results.length) {
            searchContext =
              "\n\n[Saux Web Search Results]\n" +
              searchData.results.map((r, i) => `${i + 1}. ${r.title}: ${r.snippet} (${r.url})`).join("\n");
          }
        } catch (err) {
          searchContext = `\n\n[Web search unavailable: ${err.message}]`;
        }
      }

      const memoryBlock = state.memories.length
        ? "\n\nUser Memories:\n" + state.memories.map((m) => `- [${m.kind}] ${m.text}`).join("\n")
        : "";

      const apiMessages = [
        { role: "system", content: `${state.settings.systemPrompt}${memoryBlock}` },
        ...conv.messages.slice(-14).map((m, idx, arr) =>
          idx === arr.length - 1 && searchContext
            ? { role: m.role, content: `${m.content}${searchContext}` }
            : { role: m.role, content: m.content }
        ),
      ];

      const reply = await callModel(apiMessages);
      conv.messages.push({ id: uid("turn"), role: "assistant", content: reply });
      saveJson(STORAGE_KEYS.conversations, state.conversations);
      renderMessages();
      await persistConversationToSupabase(conv);
    } catch (err) {
      conv.messages.push({ id: uid("turn"), role: "assistant", content: `Error: ${err.message}` });
      saveJson(STORAGE_KEYS.conversations, state.conversations);
      renderMessages();
    } finally {
      state.isSending = false;
      sendBtn.disabled = false;
      sendBtn.textContent = "Send";
    }
  }

  // Event Listeners
  menuToggleBtn.addEventListener("click", () => {
    sidebar.classList.add("open");
    sidebarBackdrop.classList.remove("hidden");
  });
  sidebarBackdrop.addEventListener("click", closeSidebarMobile);

  navItems.forEach((btn) => {
    btn.addEventListener("click", () => switchView(btn.dataset.view));
  });

  openSettingsQuickBtn.addEventListener("click", () => switchView("settings"));
  brandBtn.addEventListener("click", () => switchView("chat"));

  newChatBtn.addEventListener("click", () => {
    state.activeConvId = null;
    switchView("chat");
    renderConversations();
    renderMessages();
  });

  composerForm.addEventListener("submit", (e) => {
    e.preventDefault();
    sendMessage();
  });

  promptInput.addEventListener("keydown", (e) => {
    if (e.key === "Enter" && !e.shiftKey) {
      e.preventDefault();
      sendMessage();
    }
  });

  webSearchToggle.addEventListener("click", () => {
    state.webSearchEnabled = !state.webSearchEnabled;
    webSearchToggle.setAttribute("aria-pressed", String(state.webSearchEnabled));
  });

  fileInput.addEventListener("change", async (e) => {
    const file = e.target.files?.[0];
    if (!file) return;
    let preview = `[Binary file, ${file.size} bytes]`;
    if (file.type.startsWith("text/") || /\.(md|json|csv|py|js|java|txt)$/i.test(file.name)) {
      preview = (await file.text()).slice(0, 1500);
    }
    state.pendingAttachment = { name: file.name, preview };
    attachmentPreview.innerHTML = `<span>Attached: <strong>${file.name}</strong></span><button type="button" class="btn-small" id="removeAttachBtn">Remove</button>`;
    attachmentPreview.classList.remove("hidden");
    document.getElementById("removeAttachBtn").addEventListener("click", () => {
      state.pendingAttachment = null;
      attachmentPreview.classList.add("hidden");
      fileInput.value = "";
    });
  });

  voiceInputBtn.addEventListener("click", () => {
    const SpeechRec = window.SpeechRecognition || window.webkitSpeechRecognition;
    if (!SpeechRec) {
      alert("Speech recognition is not supported in this browser.");
      return;
    }
    const rec = new SpeechRec();
    rec.lang = "en-US";
    voiceInputBtn.classList.add("active");
    rec.onresult = (event) => {
      const transcript = event.results?.[0]?.[0]?.transcript || "";
      promptInput.value = `${promptInput.value} ${transcript}`.trim();
    };
    rec.onend = () => voiceInputBtn.classList.remove("active");
    rec.onerror = () => voiceInputBtn.classList.remove("active");
    rec.start();
  });

  memoryForm.addEventListener("submit", async (e) => {
    e.preventDefault();
    const text = memoryText.value.trim();
    if (!text) return;
    const mem = { id: uid("mem"), kind: memoryKind.value, text, updated_at: new Date().toISOString() };
    state.memories.unshift(mem);
    memoryText.value = "";
    saveJson(STORAGE_KEYS.memories, state.memories);
    renderMemories();
    if (supabaseClient && state.user) {
      await supabaseClient.from("memories").upsert({ ...mem, user_id: state.user.id });
    }
  });

  searchTestForm.addEventListener("submit", async (e) => {
    e.preventDefault();
    const q = searchTestInput.value.trim();
    if (!q) return;
    searchTestResults.innerHTML = `<div class="list-item"><div class="list-item-body"><p>Searching DuckDuckGo...</p></div></div>`;
    try {
      const data = await runSauxWebSearch(q);
      searchTestResults.innerHTML = "";
      if (!data.results?.length) {
        searchTestResults.innerHTML = `<div class="list-item"><div class="list-item-body"><p>No results found.</p></div></div>`;
        return;
      }
      data.results.forEach((r) => {
        const item = document.createElement("div");
        item.className = "list-item";
        item.innerHTML = `<div class="list-item-body"><strong>${r.source || "Web"}</strong><p><a href="${r.url}" target="_blank" rel="noopener">${r.title}</a></p><p>${r.snippet}</p></div>`;
        searchTestResults.appendChild(item);
      });
    } catch (err) {
      searchTestResults.innerHTML = `<div class="list-item"><div class="list-item-body"><p>Search error: ${err.message}</p></div></div>`;
    }
  });

  providerSelect.addEventListener("change", () => {
    const preset = PROVIDER_PRESETS[providerSelect.value];
    if (preset) {
      baseUrlInput.value = preset.baseUrl;
      modelInput.value = preset.model;
    }
  });

  settingsForm.addEventListener("submit", (e) => {
    e.preventDefault();
    state.settings = {
      provider: providerSelect.value,
      baseUrl: baseUrlInput.value.trim(),
      model: modelInput.value.trim(),
      apiKey: apiKeyInput.value.trim(),
      systemPrompt: systemPromptInput.value.trim() || DEFAULT_SETTINGS.systemPrompt,
    };
    saveJson(STORAGE_KEYS.settings, state.settings);
    updateProviderBadge();
    switchView("chat");
  });

  clearKeyBtn.addEventListener("click", () => {
    apiKeyInput.value = "";
    state.settings.apiKey = "";
    saveJson(STORAGE_KEYS.settings, state.settings);
    updateProviderBadge();
  });

  // Init
  async function init() {
    hydrateSettingsForm();
    renderConversations();
    renderMessages();
    renderMemories();
    renderAuthArea();

    if (supabaseClient) {
      const { data } = await supabaseClient.auth.getSession();
      if (data?.session?.user) {
        state.user = data.session.user;
        renderAuthArea();
        await syncFromSupabase();
      }
      supabaseClient.auth.onAuthStateChange(async (_event, session) => {
        state.user = session?.user || null;
        renderAuthArea();
        if (state.user) {
          await syncFromSupabase();
        }
      });
    }
  }

  init();
})();
