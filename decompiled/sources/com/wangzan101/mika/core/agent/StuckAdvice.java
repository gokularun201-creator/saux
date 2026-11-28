package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.safety.guard.GuardVerdict;
import com.wangzan101.mika.core.safety.guard.Severity;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: StuckAdvice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ$\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/agent/StuckAdvice;", "", "<init>", "()V", "STUCK_CODES", "", "", HelperHandoff.KEY_NEXT, "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/agent/StuckState;", "s", "input", "Lcom/wangzan101/mika/core/agent/StuckInput;", "typedText", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "args", "Lkotlinx/serialization/json/JsonObject;", "content", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StuckAdvice {
    public static final StuckAdvice INSTANCE = new StuckAdvice();
    private static final Set<String> STUCK_CODES = SetsKt.setOf((Object[]) new String[]{"no_progress", "no_new_state", "read_loop"});

    private StuckAdvice() {
    }

    public final Pair<StuckState, String> next(StuckState s, StuckInput input) {
        int i;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(input, "input");
        int warnings = input.getProgressed() ? 0 : s.getWarnings();
        List<GuardVerdict> verdicts = input.getVerdicts();
        if ((verdicts instanceof Collection) && verdicts.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (GuardVerdict guardVerdict : verdicts) {
                if (guardVerdict.getSeverity() == Severity.Warn && STUCK_CODES.contains(guardVerdict.getCode()) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i2 = warnings + i;
        Map<String, Integer> mapEmptyMap = input.getProgressed() ? MapsKt.emptyMap() : s.getTyped();
        String typed = input.getTyped();
        String str = null;
        if (typed != null) {
            String str2 = input.getPlace() + "\u0000" + typed;
            Integer num = mapEmptyMap.get(str2);
            int iIntValue = (num != null ? num.intValue() : 0) + 1;
            mapEmptyMap = MapsKt.plus(mapEmptyMap, TuplesKt.to(str2, Integer.valueOf(iIntValue)));
            if (iIntValue >= 2) {
                List<GuardVerdict> verdicts2 = input.getVerdicts();
                if (!(verdicts2 instanceof Collection) || !verdicts2.isEmpty()) {
                    Iterator<T> it = verdicts2.iterator();
                    while (it.hasNext()) {
                        if (STUCK_CODES.contains(((GuardVerdict) it.next()).getCode())) {
                            str = Feedback.INSTANCE.format("repeated_input_advice", TuplesKt.to("text", typed), TuplesKt.to("times", Integer.valueOf(iIntValue)), TuplesKt.to("answer_or_failure", TurnPolicyKt.getANSWER_OR_FAILURE()));
                            break;
                        }
                    }
                }
            }
        }
        if (i2 >= 2) {
            List<GuardVerdict> verdicts3 = input.getVerdicts();
            if (!(verdicts3 instanceof Collection) || !verdicts3.isEmpty()) {
                Iterator<T> it2 = verdicts3.iterator();
                while (it2.hasNext()) {
                    if (STUCK_CODES.contains(((GuardVerdict) it2.next()).getCode())) {
                        str = Feedback.INSTANCE.format("give_up_advice", TuplesKt.to("answer_or_failure", TurnPolicyKt.getANSWER_OR_FAILURE()));
                        break;
                    }
                }
            }
        }
        return TuplesKt.to(new StuckState(i2, mapEmptyMap), str);
    }

    public final String typedText(Verb verb, JsonObject args, JsonObject content) {
        String contentOrNull;
        String string;
        Intrinsics.checkNotNullParameter(args, "args");
        if (verb != Verb.TypeText) {
            return null;
        }
        if (!Intrinsics.areEqual(content != null ? (JsonElement) content.get("ok") : null, JsonElementKt.JsonPrimitive((Boolean) true)) || !Intrinsics.areEqual(content.get("secret"), JsonElementKt.JsonPrimitive((Boolean) false))) {
            return null;
        }
        Object obj = args.get("text");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (string = StringsKt.trim((CharSequence) contentOrNull).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }
}
