package com.wangzan101.mika.cap.phone.setup;

import android.content.Context;
import android.content.SharedPreferences;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PhoneSetupPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0011R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "_needed", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt$Need;", "needed", "Lkotlinx/coroutines/flow/StateFlow;", "getNeeded", "()Lkotlinx/coroutines/flow/StateFlow;", "request", "", TerminalActivity.EXTRA_CONVERSATION, "", "runId", "clear", "guideSeen", "", "markGuideSeen", "Need", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneSetupPrompt {

    @Deprecated
    public static final String PREFS = "phone_setup";

    @Deprecated
    public static final String SEEN = "guide_seen";
    private final MutableStateFlow<Need> _needed;
    private final StateFlow<Need> needed;
    private final SharedPreferences prefs;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public PhoneSetupPrompt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        MutableStateFlow<Need> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._needed = MutableStateFlow;
        this.needed = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: compiled from: PhoneSetupPrompt.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt$Need;", "", TerminalActivity.EXTRA_CONVERSATION, "", "runId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getConversationId", "()Ljava/lang/String;", "getRunId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Need {
        public static final int $stable = 0;
        private final String conversationId;
        private final String runId;

        public static /* synthetic */ Need copy$default(Need need, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = need.conversationId;
            }
            if ((i & 2) != 0) {
                str2 = need.runId;
            }
            return need.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRunId() {
            return this.runId;
        }

        public final Need copy(String conversationId, String runId) {
            return new Need(conversationId, runId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Need)) {
                return false;
            }
            Need need = (Need) other;
            return Intrinsics.areEqual(this.conversationId, need.conversationId) && Intrinsics.areEqual(this.runId, need.runId);
        }

        public int hashCode() {
            String str = this.conversationId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.runId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Need(conversationId=" + this.conversationId + ", runId=" + this.runId + ")";
        }

        public Need(String str, String str2) {
            this.conversationId = str;
            this.runId = str2;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getRunId() {
            return this.runId;
        }
    }

    public final StateFlow<Need> getNeeded() {
        return this.needed;
    }

    public final void request(String conversationId, String runId) {
        this._needed.setValue(new Need(conversationId, runId));
    }

    public final void clear() {
        this._needed.setValue(null);
    }

    public final boolean guideSeen() {
        return this.prefs.getBoolean(SEEN, false);
    }

    public final void markGuideSeen() {
        this.prefs.edit().putBoolean(SEEN, true).apply();
    }

    /* JADX INFO: compiled from: PhoneSetupPrompt.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt$Companion;", "", "<init>", "()V", "PREFS", "", "SEEN", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
