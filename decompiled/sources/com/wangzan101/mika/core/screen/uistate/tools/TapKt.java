package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSessionKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.vision.ImageOpsKt;
import com.wangzan101.mika.core.screen.vision.Point;
import com.wangzan101.mika.core.screen.vision.VisionService;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolExecution;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Tap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a4\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010\b\u001a$\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0000\"\u000e\u0010\u0010\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"locatedPixel", "Lkotlin/Pair;", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "ref", "", "snapshotId", "(Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "last", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "DESCRIBE_TAP", "DESCRIBE_ROLE", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TapKt {
    public static final String DESCRIBE_ROLE = "Optional with element: the element's role as shown in the element list (e.g. button, link, textbox), to tell same-named elements apart.";
    public static final String DESCRIBE_TAP = "Instead of ref+snapshotId: the element's visible text or accessible name, as shown on the screen. It must match exactly one element on the screen right now.";

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.TapKt$locatedPixel$1, reason: invalid class name */
    /* JADX INFO: compiled from: Tap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.TapKt", f = "Tap.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 3}, l = {115, 115, 117, 117}, m = "locatedPixel", n = {"ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "screen", "hash", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "hash", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TapKt.locatedPixel(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0100  */
    /* JADX WARN: Code duplicated, block: B:47:0x010c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object locatedPixel(ToolContext toolContext, String str, String str2, Continuation<? super Pair<Integer, Integer>> continuation) {
        AnonymousClass1 anonymousClass1;
        long jLongValue;
        Point point;
        ScreenPort screenPort;
        Point point2;
        ToolContext toolContext2;
        long j;
        ToolContext toolContext3;
        byte[] bArr;
        VisionService vision;
        Point point3;
        ScreenSnapshot screenSnapshot;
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
        Object objIsProtected = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                long j2 = anonymousClass1.J$0;
                screenPort = (ScreenPort) anonymousClass1.L$2;
                point = (Point) anonymousClass1.L$1;
                ToolContext toolContext4 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objIsProtected);
                jLongValue = j2;
                toolContext = toolContext4;
            } else {
                if (i == 2) {
                    j = anonymousClass1.J$0;
                    point2 = (Point) anonymousClass1.L$1;
                    toolContext2 = (ToolContext) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objIsProtected);
                    bArr = (byte[]) objIsProtected;
                    jLongValue = j;
                    toolContext3 = toolContext2;
                    point = point2;
                    if (bArr != null) {
                        vision = toolContext3.getConfig().getVision();
                        Intrinsics.checkNotNull(vision);
                        if (ImageOpsKt.hamming(vision.getOps().aHash(bArr), jLongValue) <= 8) {
                            ScreenSession session = ScreenContextKt.getSession(toolContext3);
                            anonymousClass1.L$0 = toolContext3;
                            anonymousClass1.L$1 = point;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 3;
                            objIsProtected = session.peek(anonymousClass1);
                            if (objIsProtected == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            point3 = point;
                            screenSnapshot = (ScreenSnapshot) objIsProtected;
                            if (screenSnapshot == null) {
                                anonymousClass1.L$0 = point3;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.label = 4;
                                objIsProtected = ScreenContextKt.lastOrSnapshot(toolContext3, anonymousClass1);
                                if (objIsProtected == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return TuplesKt.to(Boxing.boxInt(ScreenSessionKt.toPx(point3.getX(), screenSnapshot.getWidth())), Boxing.boxInt(ScreenSessionKt.toPx(point3.getY(), screenSnapshot.getHeight())));
                        }
                    }
                    return null;
                }
                if (i == 3) {
                    point3 = (Point) anonymousClass1.L$1;
                    toolContext3 = (ToolContext) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objIsProtected);
                    screenSnapshot = (ScreenSnapshot) objIsProtected;
                    if (screenSnapshot == null) {
                        anonymousClass1.L$0 = point3;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 4;
                        objIsProtected = ScreenContextKt.lastOrSnapshot(toolContext3, anonymousClass1);
                        if (objIsProtected == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return TuplesKt.to(Boxing.boxInt(ScreenSessionKt.toPx(point3.getX(), screenSnapshot.getWidth())), Boxing.boxInt(ScreenSessionKt.toPx(point3.getY(), screenSnapshot.getHeight())));
                }
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                point3 = (Point) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objIsProtected);
            }
            screenSnapshot = (ScreenSnapshot) objIsProtected;
            return TuplesKt.to(Boxing.boxInt(ScreenSessionKt.toPx(point3.getX(), screenSnapshot.getWidth())), Boxing.boxInt(ScreenSessionKt.toPx(point3.getY(), screenSnapshot.getHeight())));
        }
        ResultKt.throwOnFailure(objIsProtected);
        Pair<Point, Long> pair = ScreenContextKt.getLocated(toolContext).get(str, str2);
        if (pair == null) {
            return null;
        }
        Point pointComponent1 = pair.component1();
        jLongValue = pair.component2().longValue();
        ScreenPort screen = ScreenContextKt.getScreen(toolContext);
        anonymousClass1.L$0 = toolContext;
        anonymousClass1.L$1 = pointComponent1;
        anonymousClass1.L$2 = screen;
        anonymousClass1.J$0 = jLongValue;
        anonymousClass1.label = 1;
        objIsProtected = screen.isProtected(anonymousClass1);
        if (objIsProtected == coroutine_suspended) {
            return coroutine_suspended;
        }
        point = pointComponent1;
        screenPort = screen;
        if (((Boolean) objIsProtected).booleanValue()) {
            toolContext3 = toolContext;
            bArr = null;
        } else {
            anonymousClass1.L$0 = toolContext;
            anonymousClass1.L$1 = point;
            anonymousClass1.L$2 = null;
            anonymousClass1.J$0 = jLongValue;
            anonymousClass1.label = 2;
            objIsProtected = screenPort.screenshotPng(anonymousClass1);
            if (objIsProtected == coroutine_suspended) {
                return coroutine_suspended;
            }
            point2 = point;
            toolContext2 = toolContext;
            j = jLongValue;
            bArr = (byte[]) objIsProtected;
            jLongValue = j;
            toolContext3 = toolContext2;
            point = point2;
        }
        if (bArr != null) {
            vision = toolContext3.getConfig().getVision();
            Intrinsics.checkNotNull(vision);
            if (ImageOpsKt.hamming(vision.getOps().aHash(bArr), jLongValue) <= 8) {
                ScreenSession session2 = ScreenContextKt.getSession(toolContext3);
                anonymousClass1.L$0 = toolContext3;
                anonymousClass1.L$1 = point;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                objIsProtected = session2.peek(anonymousClass1);
                if (objIsProtected == coroutine_suspended) {
                    return coroutine_suspended;
                }
                point3 = point;
                screenSnapshot = (ScreenSnapshot) objIsProtected;
                if (screenSnapshot == null) {
                    anonymousClass1.L$0 = point3;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 4;
                    objIsProtected = ScreenContextKt.lastOrSnapshot(toolContext3, anonymousClass1);
                    if (objIsProtected == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot = (ScreenSnapshot) objIsProtected;
                }
                return TuplesKt.to(Boxing.boxInt(ScreenSessionKt.toPx(point3.getX(), screenSnapshot.getWidth())), Boxing.boxInt(ScreenSessionKt.toPx(point3.getY(), screenSnapshot.getHeight())));
            }
        }
        return null;
    }

    public static final String refTarget(JsonObject o, ToolExecution r, ScreenSnapshot screenSnapshot) {
        List<UiElement> elements;
        Object next;
        String name;
        String content;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        String strArgStr = EvidenceLogKt.argStr(o, "ref");
        String str = null;
        if (strArgStr == null) {
            return null;
        }
        Object obj = r.getContent().get("located");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) {
            if (screenSnapshot != null && (elements = screenSnapshot.getElements()) != null) {
                Iterator<T> it = elements.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((UiElement) next).getRef(), strArgStr));
                UiElement uiElement = (UiElement) next;
                if (uiElement != null && (name = uiElement.getName()) != null && !StringsKt.isBlank(name)) {
                    str = name;
                }
            }
            if (str != null) {
                strArgStr = str;
            }
        } else {
            strArgStr = content;
        }
        return strArgStr;
    }
}
