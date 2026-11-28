package com.wangzan101.mika.wechat;

import com.wangzan101.mika.core.cap.wechat.WechatAccount;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.KeyCipher;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.UUID;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: WechatStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000eJ\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u0013J\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0013J\u0006\u0010\u001f\u001a\u00020\u0013J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0013J\u0010\u0010!\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010#J\u0006\u0010$\u001a\u00020%J\u001a\u0010&\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010(\u001a\u0004\u0018\u00010%2\u0006\u0010)\u001a\u00020%J\u001a\u0010*\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020%J$\u0010-\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020%2\b\u0010.\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010)\u001a\u00020%J\u001a\u0010/\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010%Jc\u00100\u001a\u00020\u00132\u0006\u0010,\u001a\u00020%2\u0006\u0010\"\u001a\u00020#2\u0006\u00101\u001a\u00020%2\n\b\u0002\u00102\u001a\u0004\u0018\u00010%2\b\b\u0002\u00103\u001a\u00020\u00132\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106¢\u0006\u0002\u00108J&\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\u0006\u0010\"\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020%J\f\u00109\u001a\b\u0012\u0004\u0012\u00020:06J\u001a\u0010;\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000eJ\b\u0010<\u001a\u0004\u0018\u00010#J\b\u0010=\u001a\u00020\u0010H\u0002J\n\u0010>\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010?\u001a\u00020\u0013H\u0002J\u0012\u0010@\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0010H\u0002J\u0018\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020DH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006F"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatStore;", "", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "unlockFile", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Ljava/io/File;)V", "json", "Lkotlinx/serialization/json/Json;", "credentials", "stateFile", "account", "Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;", "state", "Lcom/wangzan101/mika/wechat/WechatState;", "_allowUnlock", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "revocationPending", "allowUnlock", "Lkotlinx/coroutines/flow/StateFlow;", "getAllowUnlock", "()Lkotlinx/coroutines/flow/StateFlow;", "saveAccount", "", "value", "clear", PocketGuardManager.ENABLED, "setEnabled", "unlockAllowed", "setUnlockAllowed", "canUnlock", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "cursor", "", "saveCursor", "expectedAccount", "contextToken", "peerId", "accepts", "hasMessage", "messageId", "rememberContext", HelperHandoff.KEY_TOKEN, "messagePeer", "journal", "text", "replyToAskId", "imageFailure", "requireMatchingAsk", "sourceImages", "", "Lcom/wangzan101/mika/wechat/SavedWechatImage;", "(Ljava/lang/String;Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;ZLcom/wangzan101/mika/core/cap/wechat/WechatAccount;Ljava/lang/Boolean;Ljava/util/List;)Z", "pending", "Lcom/wangzan101/mika/wechat/PendingWechatMessage;", "acknowledge", "boundOwnerPeer", "readState", "readAccount", "readUnlockAllowed", "saveState", "writeAtomic", "file", "bytes", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatStore {
    public static final int MAX_ACKNOWLEDGED_MESSAGES = 512;
    private final MutableStateFlow<Boolean> _allowUnlock;
    private volatile WechatAccount account;
    private final StateFlow<Boolean> allowUnlock;
    private final KeyCipher cipher;
    private final File credentials;
    private final File dir;
    private final Json json;
    private boolean revocationPending;
    private WechatState state;
    private final File stateFile;
    private final File unlockFile;
    public static final int $stable = 8;

    public WechatStore(File dir, KeyCipher cipher, File unlockFile) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(unlockFile, "unlockFile");
        this.dir = dir;
        this.cipher = cipher;
        this.unlockFile = unlockFile;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.wechat.WechatStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatStore.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.credentials = new File(dir, "account.enc");
        this.stateFile = new File(dir, "state.json");
        this.account = readAccount();
        this.state = readState();
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(readUnlockAllowed()));
        this._allowUnlock = MutableStateFlow;
        this.allowUnlock = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ WechatStore(File file, KeyCipher keyCipher, File file2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? new File(file, "unlock.json") : file2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setExplicitNulls(false);
        return Unit.INSTANCE;
    }

    public final StateFlow<Boolean> getAllowUnlock() {
        return this.allowUnlock;
    }

    public final synchronized WechatAccount account() {
        return this.account;
    }

    public final synchronized void saveAccount(WechatAccount value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setUnlockAllowed(false);
        WechatAccount wechatAccount = this.account;
        if (wechatAccount == null || !Intrinsics.areEqual(wechatAccount.getOwnerId(), value.getOwnerId()) || !Intrinsics.areEqual(wechatAccount.getBotId(), value.getBotId())) {
            this.state = new WechatState(false, (String) null, (Map) null, (Map) null, (List) null, (List) null, (List) null, 127, (DefaultConstructorMarker) null);
            saveState$default(this, null, 1, null);
        }
        File file = this.credentials;
        KeyCipher keyCipher = this.cipher;
        byte[] bytes = this.json.encodeToString(WechatAccount.INSTANCE.serializer(), value).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        writeAtomic(file, keyCipher.encrypt(bytes));
        this.account = value;
    }

    public final synchronized void clear() {
        setUnlockAllowed(false);
        this.account = null;
        this.state = new WechatState(false, (String) null, (Map) null, (Map) null, (List) null, (List) null, (List) null, 127, (DefaultConstructorMarker) null);
        this.credentials.delete();
        saveState$default(this, null, 1, null);
    }

    public final synchronized boolean enabled() {
        return this.state.getEnabled();
    }

    public final synchronized void setEnabled(boolean value) {
        WechatState wechatStateCopy$default = WechatState.copy$default(this.state, value, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        if (!value) {
            this.state = wechatStateCopy$default;
        }
        try {
            saveState(wechatStateCopy$default);
            this.state = wechatStateCopy$default;
        } catch (Exception e) {
            if (!value) {
                try {
                    setUnlockAllowed(false);
                } catch (Exception e2) {
                    ExceptionsKt.addSuppressed(e, e2);
                }
            }
            throw e;
        }
    }

    public final synchronized boolean unlockAllowed() {
        return this._allowUnlock.getValue().booleanValue() && !this.revocationPending;
    }

    public final synchronized void setUnlockAllowed(boolean value) {
        if (!value) {
            this.revocationPending = true;
            try {
                File file = this.unlockFile;
                byte[] bytes = this.json.encodeToString(WechatUnlockGrant.INSTANCE.serializer(), new WechatUnlockGrant((String) null, (String) null, false, 7, (DefaultConstructorMarker) null)).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                writeAtomic(file, bytes);
            } catch (Exception e) {
                if (!this.unlockFile.delete() && this.unlockFile.exists()) {
                    throw e;
                }
            }
            this._allowUnlock.setValue(false);
            this.revocationPending = false;
            return;
        }
        WechatAccount wechatAccount = this.account;
        if (wechatAccount == null) {
            throw new IllegalStateException("Bind WeChat before allowing unlock".toString());
        }
        WechatUnlockGrant wechatUnlockGrant = new WechatUnlockGrant(wechatAccount.getOwnerId(), wechatAccount.getBotId(), true);
        File file2 = this.unlockFile;
        byte[] bytes2 = this.json.encodeToString(WechatUnlockGrant.INSTANCE.serializer(), wechatUnlockGrant).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        writeAtomic(file2, bytes2);
        this.revocationPending = false;
        this._allowUnlock.setValue(true);
    }

    public final synchronized boolean canUnlock(ChannelPeer peer) {
        WechatAccount wechatAccount = this.account;
        boolean z = false;
        if (wechatAccount == null) {
            return false;
        }
        if (this.state.getEnabled() && unlockAllowed() && peer != null && Intrinsics.areEqual(peer.getChannelId(), WechatChannel.ID) && Intrinsics.areEqual(peer.getPeerId(), wechatAccount.getOwnerId()) && Intrinsics.areEqual(this.state.getThreads().get(wechatAccount.getOwnerId()), peer.getThreadId())) {
            z = true;
        }
        return z;
    }

    public final synchronized String cursor() {
        return this.state.getCursor();
    }

    public static /* synthetic */ void saveCursor$default(WechatStore wechatStore, String str, WechatAccount wechatAccount, int i, Object obj) {
        if ((i & 2) != 0) {
            wechatAccount = null;
        }
        wechatStore.saveCursor(str, wechatAccount);
    }

    public final synchronized void saveCursor(String value, WechatAccount expectedAccount) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (expectedAccount == null || (Intrinsics.areEqual(this.account, expectedAccount) && this.state.getEnabled())) {
            WechatState wechatStateCopy$default = WechatState.copy$default(this.state, false, value, null, null, null, null, null, 125, null);
            saveState(wechatStateCopy$default);
            this.state = wechatStateCopy$default;
        }
    }

    public final synchronized String contextToken(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        return this.state.getContextTokens().get(peerId);
    }

    public static /* synthetic */ boolean accepts$default(WechatStore wechatStore, ChannelPeer channelPeer, WechatAccount wechatAccount, int i, Object obj) {
        if ((i & 2) != 0) {
            wechatAccount = null;
        }
        return wechatStore.accepts(channelPeer, wechatAccount);
    }

    public final synchronized boolean accepts(ChannelPeer peer, WechatAccount expectedAccount) {
        Intrinsics.checkNotNullParameter(peer, "peer");
        WechatAccount wechatAccount = this.account;
        boolean z = false;
        if (wechatAccount == null) {
            return false;
        }
        if ((expectedAccount == null || Intrinsics.areEqual(expectedAccount, wechatAccount)) && this.state.getEnabled() && Intrinsics.areEqual(peer.getChannelId(), WechatChannel.ID) && Intrinsics.areEqual(peer.getPeerId(), wechatAccount.getOwnerId()) && Intrinsics.areEqual(this.state.getThreads().get(peer.getPeerId()), peer.getThreadId())) {
            z = true;
        }
        return z;
    }

    public final synchronized boolean hasMessage(String messageId) {
        boolean z;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        if (this.state.getAcknowledgedMessages().contains(messageId)) {
            z = true;
        } else {
            List<PendingWechatMessage> pending = this.state.getPending();
            if (!(pending instanceof Collection) || !pending.isEmpty()) {
                Iterator<T> it = pending.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((PendingWechatMessage) it.next()).getMessageId(), messageId)) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        return z;
    }

    public static /* synthetic */ void rememberContext$default(WechatStore wechatStore, String str, String str2, WechatAccount wechatAccount, int i, Object obj) {
        if ((i & 4) != 0) {
            wechatAccount = null;
        }
        wechatStore.rememberContext(str, str2, wechatAccount);
    }

    public final synchronized void rememberContext(String peerId, String token, WechatAccount expectedAccount) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        if (expectedAccount == null || (Intrinsics.areEqual(this.account, expectedAccount) && this.state.getEnabled() && Intrinsics.areEqual(expectedAccount.getOwnerId(), peerId))) {
            String str = token;
            if (str != null && !StringsKt.isBlank(str) && !Intrinsics.areEqual(this.state.getContextTokens().get(peerId), token)) {
                WechatState wechatState = this.state;
                WechatState wechatStateCopy$default = WechatState.copy$default(wechatState, false, null, null, MapsKt.plus(wechatState.getContextTokens(), TuplesKt.to(peerId, token)), null, null, null, 119, null);
                saveState(wechatStateCopy$default);
                this.state = wechatStateCopy$default;
            }
        }
    }

    public final synchronized ChannelPeer peer(String peerId) {
        String str;
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        str = this.state.getThreads().get(peerId);
        if (str == null) {
            str = "wechat-" + UUID.randomUUID();
            WechatState wechatState = this.state;
            WechatState wechatStateCopy$default = WechatState.copy$default(wechatState, false, null, MapsKt.plus(wechatState.getThreads(), TuplesKt.to(peerId, str)), null, null, null, null, 123, null);
            saveState(wechatStateCopy$default);
            this.state = wechatStateCopy$default;
        }
        return new ChannelPeer(WechatChannel.ID, peerId, str);
    }

    public final synchronized ChannelPeer messagePeer(WechatAccount expectedAccount, String token) {
        Intrinsics.checkNotNullParameter(expectedAccount, "expectedAccount");
        if (Intrinsics.areEqual(this.account, expectedAccount) && this.state.getEnabled()) {
            String ownerId = expectedAccount.getOwnerId();
            String str = this.state.getThreads().get(ownerId);
            if (str == null) {
                str = "wechat-" + UUID.randomUUID();
            }
            WechatState wechatState = this.state;
            String str2 = token;
            WechatState wechatStateCopy$default = WechatState.copy$default(wechatState, false, null, MapsKt.plus(wechatState.getThreads(), TuplesKt.to(ownerId, str)), (str2 == null || StringsKt.isBlank(str2)) ? this.state.getContextTokens() : MapsKt.plus(this.state.getContextTokens(), TuplesKt.to(ownerId, token)), null, null, null, 115, null);
            if (!Intrinsics.areEqual(wechatStateCopy$default, this.state)) {
                saveState(wechatStateCopy$default);
                this.state = wechatStateCopy$default;
            }
            return new ChannelPeer(WechatChannel.ID, ownerId, str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean journal$default(WechatStore wechatStore, String str, ChannelPeer channelPeer, String str2, String str3, boolean z, WechatAccount wechatAccount, Boolean bool, List list, int i, Object obj) {
        return wechatStore.journal(str, channelPeer, str2, (16 & 8) != 0 ? null : str3, (16 & 16) != 0 ? false : z, (16 & 32) != 0 ? null : wechatAccount, (16 & 64) != 0 ? null : bool, (16 & 128) != 0 ? null : list);
    }

    public final synchronized boolean journal(String messageId, ChannelPeer peer, String text, String replyToAskId, boolean imageFailure, WechatAccount expectedAccount, Boolean requireMatchingAsk, List<SavedWechatImage> sourceImages) {
        List<IndexedWechatMessage> listTakeLast;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(peer, "peer");
        Intrinsics.checkNotNullParameter(text, "text");
        if (expectedAccount != null && !accepts(peer, expectedAccount)) {
            return false;
        }
        if (hasMessage(messageId)) {
            return false;
        }
        if (sourceImages == null) {
            listTakeLast = this.state.getRecentSources();
        } else {
            listTakeLast = CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends IndexedWechatMessage>) this.state.getRecentSources(), new IndexedWechatMessage(peer.getThreadId(), messageId, sourceImages)), 512);
        }
        List<IndexedWechatMessage> list = listTakeLast;
        WechatState wechatState = this.state;
        WechatState wechatStateCopy$default = WechatState.copy$default(wechatState, false, null, null, null, CollectionsKt.plus((Collection<? extends PendingWechatMessage>) wechatState.getPending(), new PendingWechatMessage(messageId, peer, text, replyToAskId, imageFailure, requireMatchingAsk)), list, null, 79, null);
        saveState(wechatStateCopy$default);
        this.state = wechatStateCopy$default;
        return true;
    }

    public final synchronized List<SavedWechatImage> sourceImages(ChannelPeer peer, WechatAccount account, String messageId) {
        IndexedWechatMessage indexedWechatMessagePrevious;
        Intrinsics.checkNotNullParameter(peer, "peer");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        if (!accepts(peer, account)) {
            return null;
        }
        List<IndexedWechatMessage> recentSources = this.state.getRecentSources();
        ListIterator<IndexedWechatMessage> listIterator = recentSources.listIterator(recentSources.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                indexedWechatMessagePrevious = null;
                break;
            }
            indexedWechatMessagePrevious = listIterator.previous();
            IndexedWechatMessage indexedWechatMessage = indexedWechatMessagePrevious;
            if (Intrinsics.areEqual(indexedWechatMessage.getThreadId(), peer.getThreadId()) && Intrinsics.areEqual(indexedWechatMessage.getMessageId(), messageId)) {
                break;
            }
        }
        IndexedWechatMessage indexedWechatMessage2 = indexedWechatMessagePrevious;
        return indexedWechatMessage2 != null ? indexedWechatMessage2.getImages() : null;
    }

    public final synchronized List<PendingWechatMessage> pending() {
        return this.state.getPending();
    }

    public static /* synthetic */ void acknowledge$default(WechatStore wechatStore, String str, WechatAccount wechatAccount, int i, Object obj) {
        if ((i & 2) != 0) {
            wechatAccount = null;
        }
        wechatStore.acknowledge(str, wechatAccount);
    }

    public final synchronized void acknowledge(String messageId, WechatAccount expectedAccount) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        if (expectedAccount == null || Intrinsics.areEqual(this.account, expectedAccount)) {
            if (this.state.getAcknowledgedMessages().contains(messageId)) {
                List<PendingWechatMessage> pending = this.state.getPending();
                if (!(pending instanceof Collection) || !pending.isEmpty()) {
                    Iterator<T> it = pending.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!Intrinsics.areEqual(((PendingWechatMessage) it.next()).getMessageId(), messageId));
                }
                return;
            }
            WechatState wechatState = this.state;
            List<PendingWechatMessage> pending2 = wechatState.getPending();
            ArrayList arrayList = new ArrayList();
            for (Object obj : pending2) {
                if (!Intrinsics.areEqual(((PendingWechatMessage) obj).getMessageId(), messageId)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            List<String> acknowledgedMessages = this.state.getAcknowledgedMessages();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : acknowledgedMessages) {
                if (!Intrinsics.areEqual((String) obj2, messageId)) {
                    arrayList3.add(obj2);
                }
            }
            WechatState wechatStateCopy$default = WechatState.copy$default(wechatState, false, null, null, null, arrayList2, null, CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends String>) arrayList3, messageId), 512), 47, null);
            saveState(wechatStateCopy$default);
            this.state = wechatStateCopy$default;
        }
    }

    public final synchronized ChannelPeer boundOwnerPeer() {
        WechatAccount wechatAccount = this.account;
        if (wechatAccount == null) {
            return null;
        }
        if (!this.state.getEnabled()) {
            return null;
        }
        String str = this.state.getContextTokens().get(wechatAccount.getOwnerId());
        if (str != null && !StringsKt.isBlank(str)) {
            String str2 = this.state.getThreads().get(wechatAccount.getOwnerId());
            if (str2 == null) {
                return null;
            }
            return new ChannelPeer(WechatChannel.ID, wechatAccount.getOwnerId(), str2);
        }
        return null;
    }

    private final WechatState readState() {
        Object objM9749constructorimpl;
        if (!this.stateFile.isFile()) {
            return new WechatState(false, (String) null, (Map) null, (Map) null, (List) null, (List) null, (List) null, 127, (DefaultConstructorMarker) null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WechatStore wechatStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl((WechatState) this.json.decodeFromString(WechatState.INSTANCE.serializer(), FilesKt.readText$default(this.stateFile, null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            objM9749constructorimpl = new WechatState(false, (String) null, (Map) null, (Map) null, (List) null, (List) null, (List) null, 127, (DefaultConstructorMarker) null);
        }
        return (WechatState) objM9749constructorimpl;
    }

    private final WechatAccount readAccount() {
        Object objM9749constructorimpl;
        if (!this.credentials.isFile()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WechatStore wechatStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl((WechatAccount) this.json.decodeFromString(WechatAccount.INSTANCE.serializer(), StringsKt.decodeToString(this.cipher.decrypt(FilesKt.readBytes(this.credentials)))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (WechatAccount) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final boolean readUnlockAllowed() {
        Object objM9749constructorimpl;
        WechatAccount wechatAccount = this.account;
        if (wechatAccount == null || !this.unlockFile.isFile()) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WechatStore wechatStore = this;
            boolean z = true;
            WechatUnlockGrant wechatUnlockGrant = (WechatUnlockGrant) this.json.decodeFromString(WechatUnlockGrant.INSTANCE.serializer(), FilesKt.readText$default(this.unlockFile, null, 1, null));
            if (!wechatUnlockGrant.getAllowed() || !Intrinsics.areEqual(wechatUnlockGrant.getOwnerId(), wechatAccount.getOwnerId()) || !Intrinsics.areEqual(wechatUnlockGrant.getBotId(), wechatAccount.getBotId())) {
                z = false;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    static /* synthetic */ void saveState$default(WechatStore wechatStore, WechatState wechatState, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            wechatState = wechatStore.state;
        }
        wechatStore.saveState(wechatState);
    }

    private final void saveState(WechatState value) throws IOException {
        File file = this.stateFile;
        byte[] bytes = this.json.encodeToString(WechatState.INSTANCE.serializer(), value).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        writeAtomic(file, bytes);
    }

    private final void writeAtomic(File file, byte[] bytes) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            FileOutputStream fileOutputStream2 = fileOutputStream;
            fileOutputStream2.write(bytes);
            fileOutputStream2.getFD().sync();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
