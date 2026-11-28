package com.wangzan101.mika.capsule;

import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleCardModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/capsule/CardContent;", "", "Working", "Takeover", "Confirm", "Question", "Held", "Result", "Lcom/wangzan101/mika/capsule/CardContent$Confirm;", "Lcom/wangzan101/mika/capsule/CardContent$Held;", "Lcom/wangzan101/mika/capsule/CardContent$Question;", "Lcom/wangzan101/mika/capsule/CardContent$Result;", "Lcom/wangzan101/mika/capsule/CardContent$Takeover;", "Lcom/wangzan101/mika/capsule/CardContent$Working;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CardContent {

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/capsule/CardContent$Working;", "Lcom/wangzan101/mika/capsule/CardContent;", "steps", "", "", "<init>", "(Ljava/util/List;)V", "getSteps", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Working implements CardContent {
        public static final int $stable = 8;
        private final List<String> steps;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Working copy$default(Working working, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = working.steps;
            }
            return working.copy(list);
        }

        public final List<String> component1() {
            return this.steps;
        }

        public final Working copy(List<String> steps) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            return new Working(steps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Working) && Intrinsics.areEqual(this.steps, ((Working) other).steps);
        }

        public int hashCode() {
            return this.steps.hashCode();
        }

        public String toString() {
            return "Working(steps=" + this.steps + ")";
        }

        public Working(List<String> steps) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            this.steps = steps;
        }

        public final List<String> getSteps() {
            return this.steps;
        }
    }

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/capsule/CardContent$Takeover;", "Lcom/wangzan101/mika/capsule/CardContent;", "need", "", "body", "queueLine", "canTakeOver", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getNeed", "()Ljava/lang/String;", "getBody", "getQueueLine", "getCanTakeOver", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Takeover implements CardContent {
        public static final int $stable = 0;
        private final String body;
        private final boolean canTakeOver;
        private final String need;
        private final String queueLine;

        public static /* synthetic */ Takeover copy$default(Takeover takeover, String str, String str2, String str3, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = takeover.need;
            }
            if ((i & 2) != 0) {
                str2 = takeover.body;
            }
            if ((i & 4) != 0) {
                str3 = takeover.queueLine;
            }
            if ((i & 8) != 0) {
                z = takeover.canTakeOver;
            }
            return takeover.copy(str, str2, str3, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNeed() {
            return this.need;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getQueueLine() {
            return this.queueLine;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getCanTakeOver() {
            return this.canTakeOver;
        }

        public final Takeover copy(String need, String body, String queueLine, boolean canTakeOver) {
            Intrinsics.checkNotNullParameter(need, "need");
            Intrinsics.checkNotNullParameter(body, "body");
            return new Takeover(need, body, queueLine, canTakeOver);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Takeover)) {
                return false;
            }
            Takeover takeover = (Takeover) other;
            return Intrinsics.areEqual(this.need, takeover.need) && Intrinsics.areEqual(this.body, takeover.body) && Intrinsics.areEqual(this.queueLine, takeover.queueLine) && this.canTakeOver == takeover.canTakeOver;
        }

        public int hashCode() {
            int iHashCode = ((this.need.hashCode() * 31) + this.body.hashCode()) * 31;
            String str = this.queueLine;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.canTakeOver);
        }

        public String toString() {
            return "Takeover(need=" + this.need + ", body=" + this.body + ", queueLine=" + this.queueLine + ", canTakeOver=" + this.canTakeOver + ")";
        }

        public Takeover(String need, String body, String str, boolean z) {
            Intrinsics.checkNotNullParameter(need, "need");
            Intrinsics.checkNotNullParameter(body, "body");
            this.need = need;
            this.body = body;
            this.queueLine = str;
            this.canTakeOver = z;
        }

        public final String getBody() {
            return this.body;
        }

        public final boolean getCanTakeOver() {
            return this.canTakeOver;
        }

        public final String getNeed() {
            return this.need;
        }

        public final String getQueueLine() {
            return this.queueLine;
        }
    }

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/capsule/CardContent$Confirm;", "Lcom/wangzan101/mika/capsule/CardContent;", TerminalActivity.EXTRA_TITLE, "", "body", "key", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getTitle", "()Ljava/lang/String;", "getBody", "getKey", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Confirm implements CardContent {
        public static final int $stable = 0;
        private final String body;
        private final int key;
        private final String title;

        public static /* synthetic */ Confirm copy$default(Confirm confirm, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = confirm.title;
            }
            if ((i2 & 2) != 0) {
                str2 = confirm.body;
            }
            if ((i2 & 4) != 0) {
                i = confirm.key;
            }
            return confirm.copy(str, str2, i);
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

        public final Confirm copy(String title, String body, int key) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            return new Confirm(title, body, key);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Confirm)) {
                return false;
            }
            Confirm confirm = (Confirm) other;
            return Intrinsics.areEqual(this.title, confirm.title) && Intrinsics.areEqual(this.body, confirm.body) && this.key == confirm.key;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + Integer.hashCode(this.key);
        }

        public String toString() {
            return "Confirm(title=" + this.title + ", body=" + this.body + ", key=" + this.key + ")";
        }

        public Confirm(String title, String body, int i) {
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

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/capsule/CardContent$Question;", "Lcom/wangzan101/mika/capsule/CardContent;", PageDialog.PROMPT, "", "options", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPrompt", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Question implements CardContent {
        public static final int $stable = 8;
        private final List<String> options;
        private final String prompt;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Question copy$default(Question question, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = question.prompt;
            }
            if ((i & 2) != 0) {
                list = question.options;
            }
            return question.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrompt() {
            return this.prompt;
        }

        public final List<String> component2() {
            return this.options;
        }

        public final Question copy(String prompt, List<String> options) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            Intrinsics.checkNotNullParameter(options, "options");
            return new Question(prompt, options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Question)) {
                return false;
            }
            Question question = (Question) other;
            return Intrinsics.areEqual(this.prompt, question.prompt) && Intrinsics.areEqual(this.options, question.options);
        }

        public int hashCode() {
            return (this.prompt.hashCode() * 31) + this.options.hashCode();
        }

        public String toString() {
            return "Question(prompt=" + this.prompt + ", options=" + this.options + ")";
        }

        public Question(String prompt, List<String> options) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            Intrinsics.checkNotNullParameter(options, "options");
            this.prompt = prompt;
            this.options = options;
        }

        public final List<String> getOptions() {
            return this.options;
        }

        public final String getPrompt() {
            return this.prompt;
        }
    }

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/capsule/CardContent$Held;", "Lcom/wangzan101/mika/capsule/CardContent;", "why", "", "resumable", "", "<init>", "(Ljava/lang/String;Z)V", "getWhy", "()Ljava/lang/String;", "getResumable", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Held implements CardContent {
        public static final int $stable = 0;
        private final boolean resumable;
        private final String why;

        public static /* synthetic */ Held copy$default(Held held, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = held.why;
            }
            if ((i & 2) != 0) {
                z = held.resumable;
            }
            return held.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWhy() {
            return this.why;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getResumable() {
            return this.resumable;
        }

        public final Held copy(String why, boolean resumable) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new Held(why, resumable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Held)) {
                return false;
            }
            Held held = (Held) other;
            return Intrinsics.areEqual(this.why, held.why) && this.resumable == held.resumable;
        }

        public int hashCode() {
            return (this.why.hashCode() * 31) + Boolean.hashCode(this.resumable);
        }

        public String toString() {
            return "Held(why=" + this.why + ", resumable=" + this.resumable + ")";
        }

        public Held(String why, boolean z) {
            Intrinsics.checkNotNullParameter(why, "why");
            this.why = why;
            this.resumable = z;
        }

        public final boolean getResumable() {
            return this.resumable;
        }

        public final String getWhy() {
            return this.why;
        }
    }

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/capsule/CardContent$Result;", "Lcom/wangzan101/mika/capsule/CardContent;", "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "<init>", "(Lcom/wangzan101/mika/capsule/CapsuleKind;)V", "getKind", "()Lcom/wangzan101/mika/capsule/CapsuleKind;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result implements CardContent {
        public static final int $stable = 0;
        private final CapsuleKind kind;

        public static /* synthetic */ Result copy$default(Result result, CapsuleKind capsuleKind, int i, Object obj) {
            if ((i & 1) != 0) {
                capsuleKind = result.kind;
            }
            return result.copy(capsuleKind);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CapsuleKind getKind() {
            return this.kind;
        }

        public final Result copy(CapsuleKind kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new Result(kind);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Result) && this.kind == ((Result) other).kind;
        }

        public int hashCode() {
            return this.kind.hashCode();
        }

        public String toString() {
            return "Result(kind=" + this.kind + ")";
        }

        public Result(CapsuleKind kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
        }

        public final CapsuleKind getKind() {
            return this.kind;
        }
    }
}
