package com.wangzan101.mika.chat;

import android.content.Context;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkspaceResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/chat/WorkspaceResolver;", "", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "projects", "Lcom/wangzan101/mika/chat/ProjectStore;", "draftProject", "Lkotlin/Function1;", "", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;Lcom/wangzan101/mika/chat/ProjectStore;Lkotlin/jvm/functions/Function1;)V", "draftProjects", "Ljava/util/concurrent/ConcurrentHashMap;", "setDraftProject", "", TerminalActivity.EXTRA_CONVERSATION, "projectId", "projectIdOf", "resolve", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "isShared", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkspaceResolver {
    private final ConversationStore conversations;
    private final Function1<String, String> draftProject;
    private final ConcurrentHashMap<String, String> draftProjects;
    private final ProjectStore projects;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public WorkspaceResolver(ConversationStore conversations, ProjectStore projects, Function1<? super String, String> draftProject) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(projects, "projects");
        Intrinsics.checkNotNullParameter(draftProject, "draftProject");
        this.conversations = conversations;
        this.projects = projects;
        this.draftProject = draftProject;
        this.draftProjects = new ConcurrentHashMap<>();
    }

    public /* synthetic */ WorkspaceResolver(ConversationStore conversationStore, ProjectStore projectStore, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversationStore, projectStore, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.WorkspaceResolver.1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : anonymousClass1);
    }

    public final void setDraftProject(String conversationId, String projectId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (projectId == null) {
            this.draftProjects.remove(conversationId);
        } else {
            this.draftProjects.put(conversationId, projectId);
        }
    }

    public final String projectIdOf(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        String strProjectId = this.conversations.projectId(conversationId);
        if (strProjectId == null && (strProjectId = this.draftProjects.get(conversationId)) == null) {
            strProjectId = this.draftProject.invoke(conversationId);
        }
        if (strProjectId == null || this.projects.get(strProjectId) == null) {
            return null;
        }
        return strProjectId;
    }

    public final WorkspaceKey resolve(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        String strProjectIdOf = projectIdOf(conversationId);
        return strProjectIdOf != null ? new WorkspaceKey.Project(strProjectIdOf) : new WorkspaceKey.Conversation(conversationId);
    }

    public final boolean isShared(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return projectIdOf(conversationId) != null;
    }

    /* JADX INFO: compiled from: WorkspaceResolver.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/WorkspaceResolver$Companion;", "", "<init>", "()V", "resolveFor", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "context", "Landroid/content/Context;", TerminalActivity.EXTRA_CONVERSATION, "", "resolver", "Lkotlin/Function1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WorkspaceKey resolveFor(Context context, String conversationId) {
            WorkspaceResolver workspaceResolver;
            WorkspaceKey workspaceKeyResolve;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Context applicationContext = context.getApplicationContext();
            MikaApp mikaApp = applicationContext instanceof MikaApp ? (MikaApp) applicationContext : null;
            return (mikaApp == null || (workspaceResolver = mikaApp.getWorkspaceResolver()) == null || (workspaceKeyResolve = workspaceResolver.resolve(conversationId)) == null) ? new WorkspaceKey.Conversation(conversationId) : workspaceKeyResolve;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WorkspaceKey resolver$lambda$0(Context context, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return WorkspaceResolver.INSTANCE.resolveFor(context, id);
        }

        public final Function1<String, WorkspaceKey> resolver(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Function1() { // from class: com.wangzan101.mika.chat.WorkspaceResolver$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WorkspaceResolver.Companion.resolver$lambda$0(context, (String) obj);
                }
            };
        }
    }
}
