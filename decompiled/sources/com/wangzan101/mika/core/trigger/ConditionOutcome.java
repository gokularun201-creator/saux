package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ConditionOutcome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00042\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/trigger/ConditionOutcome;", "", "Checked", "Error", "Companion", "Lcom/wangzan101/mika/core/trigger/ConditionOutcome$Checked;", "Lcom/wangzan101/mika/core/trigger/ConditionOutcome$Error;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ConditionOutcome {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int VALUE_MAX = 80;

    /* JADX INFO: compiled from: ConditionOutcome.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/trigger/ConditionOutcome$Checked;", "Lcom/wangzan101/mika/core/trigger/ConditionOutcome;", "met", "", "evidence", "", "value", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getMet", "()Z", "getEvidence", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Checked implements ConditionOutcome {
        private final String evidence;
        private final boolean met;
        private final String value;

        public static /* synthetic */ Checked copy$default(Checked checked, boolean z, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = checked.met;
            }
            if ((i & 2) != 0) {
                str = checked.evidence;
            }
            if ((i & 4) != 0) {
                str2 = checked.value;
            }
            return checked.copy(z, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getMet() {
            return this.met;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEvidence() {
            return this.evidence;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Checked copy(boolean met, String evidence, String value) {
            return new Checked(met, evidence, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Checked)) {
                return false;
            }
            Checked checked = (Checked) other;
            return this.met == checked.met && Intrinsics.areEqual(this.evidence, checked.evidence) && Intrinsics.areEqual(this.value, checked.value);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.met) * 31;
            String str = this.evidence;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.value;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Checked(met=" + this.met + ", evidence=" + this.evidence + ", value=" + this.value + ")";
        }

        public Checked(boolean z, String str, String str2) {
            this.met = z;
            this.evidence = str;
            this.value = str2;
        }

        public /* synthetic */ Checked(boolean z, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, str, (i & 4) != 0 ? null : str2);
        }

        public final String getEvidence() {
            return this.evidence;
        }

        public final boolean getMet() {
            return this.met;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ConditionOutcome.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/trigger/ConditionOutcome$Error;", "Lcom/wangzan101/mika/core/trigger/ConditionOutcome;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error implements ConditionOutcome {
        private final String reason;

        public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.reason;
            }
            return error.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Error copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Error(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.reason, ((Error) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Error(reason=" + this.reason + ")";
        }

        public Error(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: ConditionOutcome.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/trigger/ConditionOutcome$Companion;", "", "<init>", "()V", "VALUE_MAX", "", "EVIDENCE_MAX", "parse", "Lcom/wangzan101/mika/core/trigger/ConditionOutcome;", TaskService.EXTRA_ANSWER, "", "text", "e", "Lkotlinx/serialization/json/JsonElement;", "FORMAT", "Lkotlin/text/Regex;", "BLANK", "normalize", "raw", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private static final int EVIDENCE_MAX = 500;
        public static final int VALUE_MAX = 80;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Regex FORMAT = new Regex("\\p{Cf}");
        private static final Regex BLANK = new Regex("[\\s\\p{Cc}\\p{Z}]+");

        private Companion() {
        }

        public final ConditionOutcome parse(String answer) {
            Object objM9749constructorimpl;
            Boolean booleanOrNull;
            String strNormalize;
            Intrinsics.checkNotNullParameter(answer, "answer");
            String string = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) answer).toString(), (CharSequence) "```json"), (CharSequence) "```"), (CharSequence) "```")).toString();
            String str = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(string);
                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
            if (jsonObject == null) {
                return new Error("条件检查没有返回可读取的结果");
            }
            Object obj = jsonObject.get((Object) "met");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                if (jsonPrimitive.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null && (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive)) != null) {
                    boolean zBooleanValue = booleanOrNull.booleanValue();
                    String strText = text((JsonElement) jsonObject.get((Object) "evidence"));
                    String strTake = strText != null ? StringsKt.take(strText, 500) : null;
                    String strText2 = text((JsonElement) jsonObject.get((Object) "value"));
                    if (strText2 != null && (strNormalize = normalize(strText2)) != null) {
                        String str2 = strNormalize;
                        str = str2.length() != 0 ? str2 : null;
                    }
                    return new Checked(zBooleanValue, strTake, str);
                }
            }
            return new Error("条件检查结果缺少 met 状态");
        }

        private final String text(JsonElement e) {
            JsonPrimitive jsonPrimitive = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
            if (jsonPrimitive == null) {
                return null;
            }
            if (jsonPrimitive instanceof JsonNull) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return jsonPrimitive.getContent();
            }
            return null;
        }

        private final String normalize(String raw) {
            String string = StringsKt.trim((CharSequence) BLANK.replace(FORMAT.replace(raw, ""), StringUtils.SPACE)).toString();
            if (string.codePointCount(0, string.length()) <= 80) {
                return string;
            }
            String strSubstring = string.substring(0, string.offsetByCodePoints(0, 80));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return StringsKt.trimEnd((CharSequence) strSubstring).toString();
        }
    }
}
