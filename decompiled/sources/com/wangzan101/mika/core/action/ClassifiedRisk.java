package com.wangzan101.mika.core.action;

import com.wangzan101.mika.core.safety.gate.IrrevAction;
import com.wangzan101.mika.core.safety.gate.Irreversible;
import com.wangzan101.mika.core.safety.gate.IrreversibleDetector;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RiskJudge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0006J,\u0010\n\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0016J\"\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/action/ClassifiedRisk;", "Lcom/wangzan101/mika/core/action/RiskJudge;", "<init>", "()V", "CHANGE_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "changesState", "", "verb", "assess", "Lcom/wangzan101/mika/core/action/Risk;", "hit", "Lcom/wangzan101/mika/core/safety/gate/Irreversible;", "screen", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "target", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "args", "Lkotlinx/serialization/json/JsonObject;", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClassifiedRisk implements RiskJudge {
    public static final ClassifiedRisk INSTANCE = new ClassifiedRisk();
    private static final Set<Verb> CHANGE_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Tap, Verb.TypeText, Verb.ClearText, Verb.PressKey, Verb.Upload, Verb.Interact});

    /* JADX INFO: compiled from: RiskJudge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IrrevAction.values().length];
            try {
                iArr[IrrevAction.send.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IrrevAction.submit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IrrevAction.pay.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IrrevAction.order.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IrrevAction.delete.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IrrevAction.other.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ClassifiedRisk() {
    }

    public final boolean changesState(Verb verb) {
        return CollectionsKt.contains(CHANGE_VERBS, verb);
    }

    @Override // com.wangzan101.mika.core.action.RiskJudge
    public Risk assess(Verb verb, Irreversible hit, Function0<ScreenSnapshot> screen) {
        ActionRisk actionRisk;
        ScreenSnapshot screenSnapshotInvoke;
        Intrinsics.checkNotNullParameter(screen, "screen");
        IrrevAction action = hit != null ? hit.getAction() : null;
        switch (action == null ? -1 : WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case -1:
                actionRisk = !CollectionsKt.contains(CHANGE_VERBS, verb) ? ActionRisk.Read : ActionRisk.Change;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
                actionRisk = ActionRisk.External;
                break;
            case 3:
            case 4:
            case 5:
                actionRisk = ActionRisk.Irreversible;
                break;
            case 6:
                actionRisk = ActionRisk.Unknown;
                break;
        }
        ActionRisk actionRisk2 = actionRisk;
        if (hit == null) {
            return new Risk(actionRisk2, false, null, 6, null);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[hit.getAction().ordinal()];
        return new Risk(actionRisk2, (i == 1 || i == 2 || (i != 3 && i != 4 && ((screenSnapshotInvoke = screen.invoke()) == null || !IrreversibleDetector.INSTANCE.hasPayableAmount(screenSnapshotInvoke)))) ? false : true, null, 4, null);
    }

    private static final String target$str(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public final UiElement target(Verb verb, JsonObject args, ScreenSnapshot s) {
        Double doubleOrNull;
        Double doubleOrNull2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(s, "s");
        String strTarget$str = target$str(args, "ref");
        Object next = null;
        if (strTarget$str == null) {
            if (verb != Verb.TypeText && verb != Verb.ClearText) {
                String strTarget$str2 = target$str(args, "x");
                if (strTarget$str2 == null || (doubleOrNull = StringsKt.toDoubleOrNull(strTarget$str2)) == null) {
                    return null;
                }
                double dDoubleValue = doubleOrNull.doubleValue();
                String strTarget$str3 = target$str(args, "y");
                if (strTarget$str3 == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(strTarget$str3)) == null) {
                    return null;
                }
                double dDoubleValue2 = doubleOrNull2.doubleValue();
                List<UiElement> elements = s.getElements();
                ArrayList arrayList = new ArrayList();
                for (Object obj : elements) {
                    UiElement uiElement = (UiElement) obj;
                    if (uiElement.getBounds().size() == 4 && dDoubleValue >= uiElement.getBounds().get(0).intValue() && dDoubleValue <= uiElement.getBounds().get(2).intValue() && dDoubleValue2 >= uiElement.getBounds().get(1).intValue() && dDoubleValue2 <= uiElement.getBounds().get(3).intValue()) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        UiElement uiElement2 = (UiElement) next;
                        long jIntValue = ((long) (uiElement2.getBounds().get(2).intValue() - uiElement2.getBounds().get(0).intValue())) * ((long) (uiElement2.getBounds().get(3).intValue() - uiElement2.getBounds().get(1).intValue()));
                        do {
                            Object next2 = it.next();
                            UiElement uiElement3 = (UiElement) next2;
                            long jIntValue2 = ((long) (uiElement3.getBounds().get(2).intValue() - uiElement3.getBounds().get(0).intValue())) * ((long) (uiElement3.getBounds().get(3).intValue() - uiElement3.getBounds().get(1).intValue()));
                            if (jIntValue > jIntValue2) {
                                next = next2;
                                jIntValue = jIntValue2;
                            }
                        } while (it.hasNext());
                    }
                }
                return (UiElement) next;
            }
            for (Object obj2 : s.getElements()) {
                UiElement uiElement4 = (UiElement) obj2;
                if (uiElement4.getFocused() && uiElement4.getEditable()) {
                    next = obj2;
                    break;
                }
            }
            return (UiElement) next;
        }
        for (Object obj3 : s.getElements()) {
            if (Intrinsics.areEqual(((UiElement) obj3).getRef(), strTarget$str)) {
                next = obj3;
                break;
            }
        }
        return (UiElement) next;
    }
}
