package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatUiState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\u0082\u0001\n\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "", "Working", "WaitingUnlock", "NeedsTakeover", "NeedsInput", "NeedsConfirmation", "Paused", "Queued", "Done", "Failed", "Cancelled", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Cancelled;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Done;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Failed;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$NeedsConfirmation;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$NeedsInput;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$NeedsTakeover;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Paused;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Queued;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$WaitingUnlock;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Working;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ExchangeStatus {

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Working;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Working implements ExchangeStatus {
        public static final int $stable = 0;
        public static final Working INSTANCE = new Working();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Working)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -462100091;
        }

        public String toString() {
            return "Working";
        }

        private Working() {
        }
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$WaitingUnlock;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WaitingUnlock implements ExchangeStatus {
        public static final int $stable = 0;
        public static final WaitingUnlock INSTANCE = new WaitingUnlock();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaitingUnlock)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1260348229;
        }

        public String toString() {
            return "WaitingUnlock";
        }

        private WaitingUnlock() {
        }
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$NeedsTakeover;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", HelperHandoff.KEY_REASON, "", "message", "item", "amount", "address", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getMessage", "getItem", "getAmount", "getAddress", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NeedsTakeover implements ExchangeStatus {
        public static final int $stable = 0;
        private final String address;
        private final String amount;
        private final String item;
        private final String message;
        private final String reason;

        public static /* synthetic */ NeedsTakeover copy$default(NeedsTakeover needsTakeover, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = needsTakeover.reason;
            }
            if ((i & 2) != 0) {
                str2 = needsTakeover.message;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = needsTakeover.item;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = needsTakeover.amount;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = needsTakeover.address;
            }
            return needsTakeover.copy(str, str6, str7, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        public final NeedsTakeover copy(String reason, String message, String item, String amount, String address) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            return new NeedsTakeover(reason, message, item, amount, address);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NeedsTakeover)) {
                return false;
            }
            NeedsTakeover needsTakeover = (NeedsTakeover) other;
            return Intrinsics.areEqual(this.reason, needsTakeover.reason) && Intrinsics.areEqual(this.message, needsTakeover.message) && Intrinsics.areEqual(this.item, needsTakeover.item) && Intrinsics.areEqual(this.amount, needsTakeover.amount) && Intrinsics.areEqual(this.address, needsTakeover.address);
        }

        public int hashCode() {
            int iHashCode = ((this.reason.hashCode() * 31) + this.message.hashCode()) * 31;
            String str = this.item;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.amount;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.address;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "NeedsTakeover(reason=" + this.reason + ", message=" + this.message + ", item=" + this.item + ", amount=" + this.amount + ", address=" + this.address + ")";
        }

        public NeedsTakeover(String reason, String message, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            this.reason = reason;
            this.message = message;
            this.item = str;
            this.amount = str2;
            this.address = str3;
        }

        public /* synthetic */ NeedsTakeover(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getAddress() {
            return this.address;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final String getItem() {
            return this.item;
        }
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$NeedsInput;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", PageDialog.PROMPT, "", "options", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPrompt", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NeedsInput implements ExchangeStatus {
        public static final int $stable = 8;
        private final List<String> options;
        private final String prompt;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NeedsInput copy$default(NeedsInput needsInput, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = needsInput.prompt;
            }
            if ((i & 2) != 0) {
                list = needsInput.options;
            }
            return needsInput.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrompt() {
            return this.prompt;
        }

        public final List<String> component2() {
            return this.options;
        }

        public final NeedsInput copy(String prompt, List<String> options) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            return new NeedsInput(prompt, options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NeedsInput)) {
                return false;
            }
            NeedsInput needsInput = (NeedsInput) other;
            return Intrinsics.areEqual(this.prompt, needsInput.prompt) && Intrinsics.areEqual(this.options, needsInput.options);
        }

        public int hashCode() {
            int iHashCode = this.prompt.hashCode() * 31;
            List<String> list = this.options;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "NeedsInput(prompt=" + this.prompt + ", options=" + this.options + ")";
        }

        public NeedsInput(String prompt, List<String> list) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            this.prompt = prompt;
            this.options = list;
        }

        public final List<String> getOptions() {
            return this.options;
        }

        public final String getPrompt() {
            return this.prompt;
        }
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$NeedsConfirmation;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", TerminalActivity.EXTRA_TITLE, "", "body", "key", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getTitle", "()Ljava/lang/String;", "getBody", "getKey", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NeedsConfirmation implements ExchangeStatus {
        public static final int $stable = 0;
        private final String body;
        private final int key;
        private final String title;

        public static /* synthetic */ NeedsConfirmation copy$default(NeedsConfirmation needsConfirmation, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = needsConfirmation.title;
            }
            if ((i2 & 2) != 0) {
                str2 = needsConfirmation.body;
            }
            if ((i2 & 4) != 0) {
                i = needsConfirmation.key;
            }
            return needsConfirmation.copy(str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getKey() {
            return this.key;
        }

        public final NeedsConfirmation copy(String title, String body, int key) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            return new NeedsConfirmation(title, body, key);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NeedsConfirmation)) {
                return false;
            }
            NeedsConfirmation needsConfirmation = (NeedsConfirmation) other;
            return Intrinsics.areEqual(this.title, needsConfirmation.title) && Intrinsics.areEqual(this.body, needsConfirmation.body) && this.key == needsConfirmation.key;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + Integer.hashCode(this.key);
        }

        public String toString() {
            return "NeedsConfirmation(title=" + this.title + ", body=" + this.body + ", key=" + this.key + ")";
        }

        public NeedsConfirmation(String title, String body, int i) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            this.title = title;
            this.body = body;
            this.key = i;
        }

        public final String getBody() {
            return this.body;
        }

        public final int getKey() {
            return this.key;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Paused;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "why", "", "resumable", "", "<init>", "(Ljava/lang/String;Z)V", "getWhy", "()Ljava/lang/String;", "getResumable", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Paused implements ExchangeStatus {
        public static final int $stable = 0;
        private final boolean resumable;
        private final String why;

        public static /* synthetic */ Paused copy$default(Paused paused, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = paused.why;
            }
            if ((i & 2) != 0) {
                z = paused.resumable;
            }
            return paused.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWhy() {
            return this.why;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getResumable() {
            return this.resumable;
        }

        public final Paused copy(String why, boolean resumable) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new Paused(why, resumable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Paused)) {
                return false;
            }
            Paused paused = (Paused) other;
            return Intrinsics.areEqual(this.why, paused.why) && this.resumable == paused.resumable;
        }

        public int hashCode() {
            return (this.why.hashCode() * 31) + Boolean.hashCode(this.resumable);
        }

        public String toString() {
            return "Paused(why=" + this.why + ", resumable=" + this.resumable + ")";
        }

        public Paused(String why, boolean z) {
            Intrinsics.checkNotNullParameter(why, "why");
            this.why = why;
            this.resumable = z;
        }

        public /* synthetic */ Paused(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? true : z);
        }

        public final boolean getResumable() {
            return this.resumable;
        }

        public final String getWhy() {
            return this.why;
        }
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Queued;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "why", "", "<init>", "(Ljava/lang/String;)V", "getWhy", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Queued implements ExchangeStatus {
        public static final int $stable = 0;
        private final String why;

        public static /* synthetic */ Queued copy$default(Queued queued, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queued.why;
            }
            return queued.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWhy() {
            return this.why;
        }

        public final Queued copy(String why) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new Queued(why);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Queued) && Intrinsics.areEqual(this.why, ((Queued) other).why);
        }

        public int hashCode() {
            return this.why.hashCode();
        }

        public String toString() {
            return "Queued(why=" + this.why + ")";
        }

        public Queued(String why) {
            Intrinsics.checkNotNullParameter(why, "why");
            this.why = why;
        }

        public final String getWhy() {
            return this.why;
        }
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000e¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Done;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", TaskService.EXTRA_ANSWER, "", "evidence", "verified", "", AppsAfterTask.KEY_NOTE, "unconfirmed", "", "reviewed", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Z)V", "getAnswer", "()Ljava/lang/String;", "getEvidence", "getVerified", "()Z", "getNote", "getUnconfirmed", "()Ljava/util/List;", "getReviewed", "unverifiedLine", "getUnverifiedLine", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Done implements ExchangeStatus {
        public static final int $stable = 8;
        private final String answer;
        private final String evidence;
        private final String note;
        private final boolean reviewed;
        private final List<String> unconfirmed;
        private final boolean verified;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Done copy$default(Done done, String str, String str2, boolean z, String str3, List list, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = done.answer;
            }
            if ((i & 2) != 0) {
                str2 = done.evidence;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                z = done.verified;
            }
            boolean z3 = z;
            if ((i & 8) != 0) {
                str3 = done.note;
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                list = done.unconfirmed;
            }
            List list2 = list;
            if ((i & 32) != 0) {
                z2 = done.reviewed;
            }
            return done.copy(str, str4, z3, str5, list2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAnswer() {
            return this.answer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEvidence() {
            return this.evidence;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getVerified() {
            return this.verified;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final List<String> component5() {
            return this.unconfirmed;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getReviewed() {
            return this.reviewed;
        }

        public final Done copy(String answer, String evidence, boolean verified, String note, List<String> unconfirmed, boolean reviewed) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
            return new Done(answer, evidence, verified, note, unconfirmed, reviewed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Done)) {
                return false;
            }
            Done done = (Done) other;
            return Intrinsics.areEqual(this.answer, done.answer) && Intrinsics.areEqual(this.evidence, done.evidence) && this.verified == done.verified && Intrinsics.areEqual(this.note, done.note) && Intrinsics.areEqual(this.unconfirmed, done.unconfirmed) && this.reviewed == done.reviewed;
        }

        public int hashCode() {
            int iHashCode = this.answer.hashCode() * 31;
            String str = this.evidence;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.verified)) * 31;
            String str2 = this.note;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.unconfirmed.hashCode()) * 31) + Boolean.hashCode(this.reviewed);
        }

        public String toString() {
            return "Done(answer=" + this.answer + ", evidence=" + this.evidence + ", verified=" + this.verified + ", note=" + this.note + ", unconfirmed=" + this.unconfirmed + ", reviewed=" + this.reviewed + ")";
        }

        public Done(String answer, String str, boolean z, String str2, List<String> unconfirmed, boolean z2) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
            this.answer = answer;
            this.evidence = str;
            this.verified = z;
            this.note = str2;
            this.unconfirmed = unconfirmed;
            this.reviewed = z2;
        }

        public final String getAnswer() {
            return this.answer;
        }

        public final String getEvidence() {
            return this.evidence;
        }

        public final String getNote() {
            return this.note;
        }

        public final boolean getVerified() {
            return this.verified;
        }

        public /* synthetic */ Done(String str, String str2, boolean z, String str3, List list, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? true : z2);
        }

        public final boolean getReviewed() {
            return this.reviewed;
        }

        public final List<String> getUnconfirmed() {
            return this.unconfirmed;
        }

        public final String getUnverifiedLine() {
            String strTr;
            if (!this.unconfirmed.isEmpty()) {
                return UiTextKt.tr(R.string.chat_unconfirmed, CollectionsKt.joinToString$default(this.unconfirmed, UiTextKt.tr(R.string.list_sep, new Object[0]), null, null, 0, null, null, 62, null));
            }
            if (this.verified || !this.reviewed) {
                return null;
            }
            String str = this.note;
            return (str == null || (strTr = UiTextKt.tr(R.string.chat_unverified_because, str)) == null) ? UiTextKt.tr(R.string.chat_unverified, new Object[0]) : strTr;
        }
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Failed;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements ExchangeStatus {
        public static final int $stable = 0;
        private final String reason;

        public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.reason;
            }
            return failed.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Failed copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failed(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.reason, ((Failed) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ")";
        }

        public Failed(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ExchangeStatus$Cancelled;", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", ShellService.KEY_COPY_SUMMARY, "", "summarizing", "", "<init>", "(Ljava/lang/String;Z)V", "getSummary", "()Ljava/lang/String;", "getSummarizing", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cancelled implements ExchangeStatus {
        public static final int $stable = 0;
        private final boolean summarizing;
        private final String summary;

        /* JADX WARN: Multi-variable type inference failed */
        public Cancelled() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Cancelled copy$default(Cancelled cancelled, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cancelled.summary;
            }
            if ((i & 2) != 0) {
                z = cancelled.summarizing;
            }
            return cancelled.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSummarizing() {
            return this.summarizing;
        }

        public final Cancelled copy(String summary, boolean summarizing) {
            return new Cancelled(summary, summarizing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cancelled)) {
                return false;
            }
            Cancelled cancelled = (Cancelled) other;
            return Intrinsics.areEqual(this.summary, cancelled.summary) && this.summarizing == cancelled.summarizing;
        }

        public int hashCode() {
            String str = this.summary;
            return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.summarizing);
        }

        public String toString() {
            return "Cancelled(summary=" + this.summary + ", summarizing=" + this.summarizing + ")";
        }

        public Cancelled(String str, boolean z) {
            this.summary = str;
            this.summarizing = z;
        }

        public /* synthetic */ Cancelled(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z);
        }

        public final boolean getSummarizing() {
            return this.summarizing;
        }

        public final String getSummary() {
            return this.summary;
        }
    }
}
