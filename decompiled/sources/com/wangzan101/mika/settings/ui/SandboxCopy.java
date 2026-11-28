package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.sandbox.SandboxUsage;
import com.wangzan101.mika.cap.sandbox.WorkspaceUsage;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.i18n.UiTextKt;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: compiled from: AdvancedSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ \u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0 0\u001f2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020!J\u000e\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010&\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R\u0011\u0010(\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0007¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/settings/ui/SandboxCopy;", "", "<init>", "()V", "NETWORK_TITLE", "", "getNETWORK_TITLE", "()Ljava/lang/String;", "NETWORK_SUBTITLE", "getNETWORK_SUBTITLE", "NETWORK_EXPLAIN", "getNETWORK_EXPLAIN", "USAGE_TITLE", "getUSAGE_TITLE", "USAGE_NOTE", "getUSAGE_NOTE", "CLEAR", "getCLEAR", "CLEAR_TITLE", "getCLEAR_TITLE", "CLEAR_ALL", "getCLEAR_ALL", "CLEAR_ALL_TITLE", "getCLEAR_ALL_TITLE", "CLEAR_ALL_BODY", "getCLEAR_ALL_BODY", "clearBody", "w", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceUsage;", "workspaceTitle", "usageRows", "", "Lkotlin/Pair;", "", "u", "Lcom/wangzan101/mika/cap/sandbox/SandboxUsage;", "size", "bytes", "ISOLATION_UNAVAILABLE", "getISOLATION_UNAVAILABLE", "RESET_TITLE", "getRESET_TITLE", "RESET_BODY", "getRESET_BODY", "resetSubtitle", "s", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxCopy {
    public static final int $stable = 0;
    public static final SandboxCopy INSTANCE = new SandboxCopy();

    private SandboxCopy() {
    }

    public final String getNETWORK_TITLE() {
        return UiTextKt.tr(R.string.sandbox_network, new Object[0]);
    }

    public final String getNETWORK_SUBTITLE() {
        return UiTextKt.tr(R.string.sandbox_network_sub, new Object[0]);
    }

    public final String getNETWORK_EXPLAIN() {
        return UiTextKt.tr(R.string.sandbox_network_explain, new Object[0]);
    }

    public final String getUSAGE_TITLE() {
        return UiTextKt.tr(R.string.sandbox_usage, new Object[0]);
    }

    public final String getUSAGE_NOTE() {
        return UiTextKt.tr(R.string.sandbox_usage_note, new Object[0]);
    }

    public final String getCLEAR() {
        return UiTextKt.tr(R.string.sandbox_usage_clear, new Object[0]);
    }

    public final String getCLEAR_TITLE() {
        return UiTextKt.tr(R.string.sandbox_usage_clear_title, new Object[0]);
    }

    public final String getCLEAR_ALL() {
        return UiTextKt.tr(R.string.sandbox_usage_clear_all, new Object[0]);
    }

    public final String getCLEAR_ALL_TITLE() {
        return UiTextKt.tr(R.string.sandbox_usage_clear_all_title, new Object[0]);
    }

    public final String getCLEAR_ALL_BODY() {
        return UiTextKt.tr(R.string.sandbox_usage_clear_all_body, new Object[0]);
    }

    public final String clearBody(WorkspaceUsage w) {
        Intrinsics.checkNotNullParameter(w, "w");
        return UiTextKt.tr(R.string.sandbox_usage_clear_body, workspaceTitle(w));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    public final String workspaceTitle(WorkspaceUsage w) {
        String strTr;
        Intrinsics.checkNotNullParameter(w, "w");
        String title = w.getTitle();
        if (title == null || (strTr = ChatCopy.INSTANCE.plainTitle(title)) == null) {
            strTr = UiTextKt.tr(R.string.sandbox_usage_deleted_chat, new Object[0]);
        } else {
            if (StringsKt.isBlank(strTr)) {
                strTr = null;
            }
            if (strTr == null) {
                strTr = UiTextKt.tr(R.string.sandbox_usage_deleted_chat, new Object[0]);
            }
        }
        return w.getProjectId() != null ? UiTextKt.tr(R.string.chat_project_shared, new Object[0]) + " · " + strTr : strTr;
    }

    public final List<Pair<String, Long>> usageRows(SandboxUsage u) {
        Intrinsics.checkNotNullParameter(u, "u");
        return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(UiTextKt.tr(R.string.sandbox_usage_total, new Object[0]), Long.valueOf(u.getTotal())), TuplesKt.to(UiTextKt.tr(R.string.sandbox_usage_runtime, new Object[0]), Long.valueOf(u.getRuntime())), TuplesKt.to(UiTextKt.tr(R.string.sandbox_usage_skills, new Object[0]), Long.valueOf(u.getSkills())), TuplesKt.to(UiTextKt.tr(R.string.sandbox_usage_workspaces, new Object[0]), Long.valueOf(u.getWorkspacesTotal()))});
    }

    public final String size(long bytes) {
        if (bytes >= FileUtils.ONE_GB) {
            String str = String.format(Locale.ROOT, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / FileUtils.ONE_GB)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (bytes >= 1048576) {
            String str2 = String.format(Locale.ROOT, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1048576)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (bytes >= 1024) {
            String str3 = String.format(Locale.ROOT, "%.0f KB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1024)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        return bytes + " B";
    }

    public final String getISOLATION_UNAVAILABLE() {
        return UiTextKt.tr(R.string.sandbox_isolation_unavailable, new Object[0]);
    }

    public final String getRESET_TITLE() {
        return UiTextKt.tr(R.string.sandbox_reset_title, new Object[0]);
    }

    public final String getRESET_BODY() {
        return UiTextKt.tr(R.string.sandbox_reset_body, new Object[0]);
    }

    public final String resetSubtitle(SandboxStatus s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s instanceof SandboxStatus.Installing) {
            return UiTextKt.tr(R.string.runtime_preparing, new Object[0]);
        }
        return s instanceof SandboxStatus.Broken ? UiTextKt.tr(R.string.sandbox_broken, ((SandboxStatus.Broken) s).getReason()) : UiTextKt.tr(R.string.sandbox_reset_sub, new Object[0]);
    }
}
