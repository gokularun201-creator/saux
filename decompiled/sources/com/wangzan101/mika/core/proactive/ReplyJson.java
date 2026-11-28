package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ReplyJson.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ReplyJson;", "", "<init>", "()V", "MAX_CHARS", "", "MAX_STARTS", "strict", "Lkotlinx/serialization/json/Json$Default;", "normalise", "", "raw", "ending", "Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending;", "text", "FENCE", "NUMBER", "Lkotlin/text/Regex;", "standard", "", "root", "Lkotlinx/serialization/json/JsonElement;", "Ending", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplyJson {
    private static final String FENCE = "```";
    public static final int MAX_CHARS = 32000;
    public static final int MAX_STARTS = 200;
    public static final ReplyJson INSTANCE = new ReplyJson();
    private static final Json.Companion strict = Json.INSTANCE;
    private static final Regex NUMBER = new Regex("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][+-]?[0-9]+)?");

    private ReplyJson() {
    }

    /* JADX INFO: compiled from: ReplyJson.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending;", "", "Value", "None", "GaveUp", "Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending$GaveUp;", "Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending$None;", "Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending$Value;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Ending {

        /* JADX INFO: compiled from: ReplyJson.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending$Value;", "Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending;", InterfacesKt.DESCRIBED_ELEMENT, "Lkotlinx/serialization/json/JsonElement;", "<init>", "(Lkotlinx/serialization/json/JsonElement;)V", "getElement", "()Lkotlinx/serialization/json/JsonElement;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Value implements Ending {
            private final JsonElement element;

            public static /* synthetic */ Value copy$default(Value value, JsonElement jsonElement, int i, Object obj) {
                if ((i & 1) != 0) {
                    jsonElement = value.element;
                }
                return value.copy(jsonElement);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final JsonElement getElement() {
                return this.element;
            }

            public final Value copy(JsonElement element) {
                Intrinsics.checkNotNullParameter(element, "element");
                return new Value(element);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Value) && Intrinsics.areEqual(this.element, ((Value) other).element);
            }

            public int hashCode() {
                return this.element.hashCode();
            }

            public String toString() {
                return "Value(element=" + this.element + ")";
            }

            public Value(JsonElement element) {
                Intrinsics.checkNotNullParameter(element, "element");
                this.element = element;
            }

            public final JsonElement getElement() {
                return this.element;
            }
        }

        /* JADX INFO: compiled from: ReplyJson.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending$None;", "Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class None implements Ending {
            public static final None INSTANCE = new None();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof None)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1011137662;
            }

            public String toString() {
                return "None";
            }

            private None() {
            }
        }

        /* JADX INFO: compiled from: ReplyJson.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending$GaveUp;", "Lcom/wangzan101/mika/core/proactive/ReplyJson$Ending;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class GaveUp implements Ending {
            public static final GaveUp INSTANCE = new GaveUp();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GaveUp)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1253776562;
            }

            public String toString() {
                return "GaveUp";
            }

            private GaveUp() {
            }
        }
    }

    public final String normalise(String raw) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(raw, "raw");
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (StringsKt.startsWith$default(string, FENCE, false, 2, (Object) null)) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, '\n', 0, false, 6, (Object) null);
            if (iIndexOf$default < 0) {
                strSubstring = string;
            } else {
                strSubstring = string.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            String strSubstring2 = strSubstring.substring(3);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String string2 = StringsKt.trim((CharSequence) strSubstring2).toString();
            if (string2.length() == 0 || StringsKt.equals(string2, "json", true)) {
                if (iIndexOf$default < 0) {
                    string = "";
                } else {
                    string = string.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                }
            }
        }
        String string3 = StringsKt.trimEnd((CharSequence) string).toString();
        if (StringsKt.endsWith$default(string3, FENCE, false, 2, (Object) null)) {
            string3 = string3.substring(0, string3.length() - 3);
            Intrinsics.checkNotNullExpressionValue(string3, "substring(...)");
        }
        return StringsKt.trim((CharSequence) string3).toString();
    }

    public final Ending ending(String text) {
        char c;
        JsonElement toJsonElement;
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        Character chLastOrNull = StringsKt.lastOrNull(str);
        if (chLastOrNull != null && chLastOrNull.charValue() == '}') {
            c = '{';
        } else {
            if (chLastOrNull == null || chLastOrNull.charValue() != ']') {
                return Ending.None.INSTANCE;
            }
            c = '[';
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        int i = 0;
        while (iIndexOf$default >= 0) {
            int i2 = i + 1;
            if (i2 > 200) {
                return Ending.GaveUp.INSTANCE;
            }
            try {
                Json.Companion companion = strict;
                String strSubstring = text.substring(iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                toJsonElement = companion.parseToJsonElement(strSubstring);
            } catch (Exception unused) {
                toJsonElement = null;
            }
            if (toJsonElement != null) {
                if ((c == '{' ? toJsonElement instanceof JsonObject : toJsonElement instanceof JsonArray) && standard(toJsonElement)) {
                    return new Ending.Value(toJsonElement);
                }
            }
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, c, iIndexOf$default + 1, false, 4, (Object) null);
            i = i2;
        }
        return Ending.None.INSTANCE;
    }

    private final boolean standard(JsonElement root) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(root);
        while (!arrayDeque.isEmpty()) {
            Object obj = (JsonElement) arrayDeque.removeLast();
            if (!(obj instanceof JsonObject)) {
                if (!(obj instanceof JsonArray)) {
                    if (!(obj instanceof JsonPrimitive)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
                    if (!jsonPrimitive.getIsString() && !Intrinsics.areEqual(jsonPrimitive.getContent(), "true") && !Intrinsics.areEqual(jsonPrimitive.getContent(), "false") && !Intrinsics.areEqual(jsonPrimitive.getContent(), AbstractJsonLexerKt.NULL) && !NUMBER.matches(jsonPrimitive.getContent())) {
                        return false;
                    }
                } else {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        arrayDeque.addLast((JsonElement) it.next());
                    }
                }
            } else {
                Iterator<T> it2 = ((JsonObject) obj).values().iterator();
                while (it2.hasNext()) {
                    arrayDeque.addLast((JsonElement) it2.next());
                }
            }
        }
        return true;
    }
}
