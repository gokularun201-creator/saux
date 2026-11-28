package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.Located;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSessionKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.ArgsKt;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: TextTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a.\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u000e\u001a\"\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\tH\u0002\u001a\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0005H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"KEYCODE_ENTER", "", "POINT_ARGS", "", "", "Lkotlinx/serialization/json/JsonObject;", "aim", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/screen/uistate/tools/FieldAim;", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "located", "r", "pointTarget", "o", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TextToolsKt {
    private static final int KEYCODE_ENTER = 66;
    private static final Map<String, JsonObject> POINT_ARGS = MapsKt.mapOf(TuplesKt.to("x", ToolDefKt.m7936int("Instead of a ref: the input box's point (e.g. a visibleText center), tapped before typing. Normalized 0-999 (0,0 is top-left, 999,999 is bottom-right) over the latest screen.", 0, 999)), TuplesKt.to("y", ToolDefKt.m7936int(ToolDefKt.COORD, 0, 999)));

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.TextToolsKt$aim$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.TextToolsKt", f = "TextTools.kt", i = {0, 1, 1}, l = {VoiceCallTone.TONE_MS, 69}, m = "aim", n = {"ref", "x", "y"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TextToolsKt.aim(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object aim(Args args, ToolContext toolContext, Continuation<? super Pair<? extends FieldAim, ToolExecution>> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        Integer numCoord;
        Integer num;
        Pair<String, String> pair;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objLastOrSnapshot = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                pair = (Pair) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objLastOrSnapshot);
                Pair pair2 = (Pair) objLastOrSnapshot;
                return pair2 == null ? TuplesKt.to(null, ToolResultsKt.refExpired(Feedback.INSTANCE.get("located_stale"), "located_stale")) : TuplesKt.to(new FieldAim.Point(((Number) pair2.getFirst()).intValue(), ((Number) pair2.getSecond()).intValue(), pair.getFirst()), null);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            numCoord = (Integer) anonymousClass1.L$1;
            num = (Integer) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objLastOrSnapshot);
            ScreenSnapshot screenSnapshot = (ScreenSnapshot) objLastOrSnapshot;
            return TuplesKt.to(new FieldAim.Point(ScreenSessionKt.toPx(num.intValue(), screenSnapshot.getWidth()), ScreenSessionKt.toPx(numCoord.intValue(), screenSnapshot.getHeight()), null), null);
        }
        ResultKt.throwOnFailure(objLastOrSnapshot);
        Pair<String, String> pairRef = args.ref(true);
        String str = "x";
        Integer numCoord2 = args.coord("x");
        numCoord = args.coord("y");
        if (pairRef != null && (numCoord2 != null || numCoord != null)) {
            throw new ArgError("x", "give either ref+snapshotId or x+y, not both");
        }
        if ((numCoord2 == null) != (numCoord == null)) {
            if (numCoord2 != null) {
                str = "y";
            }
            throw new ArgError(str, "x and y go together");
        }
        if (pairRef != null && ArgsKt.getLOCATED_REF().matches(pairRef.getFirst())) {
            String first = pairRef.getFirst();
            String second = pairRef.getSecond();
            anonymousClass1.L$0 = pairRef;
            anonymousClass1.label = 1;
            Object objLocatedPixel = TapKt.locatedPixel(toolContext, first, second, anonymousClass1);
            if (objLocatedPixel == coroutine_suspended) {
                return coroutine_suspended;
            }
            objLastOrSnapshot = objLocatedPixel;
            pair = pairRef;
            Pair pair3 = (Pair) objLastOrSnapshot;
            if (pair3 == null) {
            }
        }
        if (numCoord2 != null && numCoord != null) {
            anonymousClass1.L$0 = numCoord2;
            anonymousClass1.L$1 = numCoord;
            anonymousClass1.label = 2;
            objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(toolContext, anonymousClass1);
            if (objLastOrSnapshot == coroutine_suspended) {
                return coroutine_suspended;
            }
            num = numCoord2;
            ScreenSnapshot screenSnapshot2 = (ScreenSnapshot) objLastOrSnapshot;
            return TuplesKt.to(new FieldAim.Point(ScreenSessionKt.toPx(num.intValue(), screenSnapshot2.getWidth()), ScreenSessionKt.toPx(numCoord.intValue(), screenSnapshot2.getHeight()), null), null);
        }
        return TuplesKt.to(new FieldAim.Ref(pairRef), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution located(ToolContext toolContext, FieldAim fieldAim, ToolExecution toolExecution) {
        String located;
        Located located2;
        FieldAim.Point point = fieldAim instanceof FieldAim.Point ? (FieldAim.Point) fieldAim : null;
        if (point == null || (located = point.getLocated()) == null || (located2 = ScreenContextKt.getLocatedInfo(toolContext).get(located)) == null) {
            return toolExecution;
        }
        Pair[] pairArr = new Pair[2];
        String target = located2.getTarget();
        pairArr[0] = target != null ? TuplesKt.to("located", JsonElementKt.JsonPrimitive(target)) : null;
        pairArr[1] = located2.getUnverified() ? TuplesKt.to("unverifiedPoint", JsonElementKt.JsonPrimitive((Boolean) true)) : null;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) pairArr);
        return listListOfNotNull.isEmpty() ? toolExecution : ToolExecution.with$default(toolExecution, new JsonObject(MapsKt.plus(toolExecution.getContent(), listListOfNotNull)), null, null, null, null, null, null, null, null, 0L, null, null, 4094, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String pointTarget(JsonObject jsonObject) {
        JsonElement jsonElement = (JsonElement) jsonObject.get("x");
        if (jsonElement == null) {
            return null;
        }
        return jsonElement + "," + jsonObject.get("y");
    }
}
