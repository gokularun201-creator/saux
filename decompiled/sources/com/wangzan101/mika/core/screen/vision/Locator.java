package com.wangzan101.mika.core.screen.vision;

import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.TreeAdequacy;
import com.wangzan101.mika.core.screen.uistate.TreeQuality;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Locator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002LMB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0013J@\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u001cJP\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0002\u0010\"J@\u0010#\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010(J \u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\u0016\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\"J\u0012\u00100\u001a\u0004\u0018\u00010\u0011H\u0080@¢\u0006\u0004\b1\u00102J\u000e\u00103\u001a\u000204H\u0082@¢\u0006\u0002\u00102J\u0010\u00105\u001a\u0004\u0018\u000106H\u0082@¢\u0006\u0002\u00102J\u0016\u00107\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0082@¢\u0006\u0002\u00102J\u0010\u00108\u001a\u0004\u0018\u000109H\u0082@¢\u0006\u0002\u00102J \u0010:\u001a\u0004\u0018\u00010\u00172\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J(\u0010;\u001a\u0004\u0018\u00010\u00172\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\u0012\u0010<\u001a\u0004\u0018\u00010%2\u0006\u0010=\u001a\u00020\u0011H\u0002J\u0010\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u0011H\u0002J\u0018\u0010@\u001a\u00020\u00192\u0006\u0010A\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0011H\u0002J\u0010\u0010B\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\u0017H\u0002J\u0010\u0010D\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u0011H\u0002J\u0018\u0010F\u001a\u00020,2\u0006\u0010A\u001a\u00020,2\u0006\u0010*\u001a\u00020,H\u0002J\u001c\u0010G\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0H2\u0006\u0010C\u001a\u00020\u0017H\u0002J\u0010\u0010I\u001a\u00020J2\u0006\u0010C\u001a\u00020\u0017H\u0002J\u0018\u0010K\u001a\u00020\u00192\u0006\u0010A\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/Locator;", "", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "vision", "Lcom/wangzan101/mika/core/screen/vision/VisionService;", "registry", "Lcom/wangzan101/mika/core/screen/vision/LocateRegistry;", "family", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;Lcom/wangzan101/mika/core/screen/vision/VisionService;Lcom/wangzan101/mika/core/screen/vision/LocateRegistry;Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;)V", "m", "Lcom/wangzan101/mika/core/screen/vision/LocateMessages;", "locate", "Lcom/wangzan101/mika/core/screen/vision/LocateResult;", "target", "", "text", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "locateByVision", "elements", "", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "synced", "", "shot", "Lcom/wangzan101/mika/core/screen/vision/Locator$Shot$Ok;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/wangzan101/mika/core/screen/vision/Locator$Shot$Ok;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visionOnce", "locatePrompt", "confirmPrompt", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/wangzan101/mika/core/screen/vision/Locator$Shot$Ok;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nothingToCheckAgainst", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "secondLook", "first", "Lcom/wangzan101/mika/core/screen/vision/Locator$Box;", "png", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/vision/Locator$Box;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contains", "b", "x", "", "y", "describe", "task", "visionBlocker", "visionBlocker$core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "capture", "Lcom/wangzan101/mika/core/screen/vision/Locator$Shot;", "clearForVision", "Lcom/wangzan101/mika/core/screen/vision/Locator$Shot$Missing;", "readElements", "peekOrNull", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "exactMatch", "elementAt", "parseBox", TaskService.KEY_REPLY, "unescape", "raw", "disagree", "a", "onScreen", "e", "norm", "s", "mid", "center", "Lkotlin/Pair;", "area", "", "nested", "Box", "Shot", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Locator {
    private final LocateMessages m;
    private final LocateRegistry registry;
    private final ScreenPort screen;
    private final VisionService vision;

    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TreeQuality.values().length];
            try {
                iArr[TreeQuality.Unusable.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TreeQuality.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$capture$1, reason: invalid class name */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {3}, l = {226, 227, 229, 237}, m = "capture", n = {"png"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.capture(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$clearForVision$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {}, l = {246}, m = "clearForVision", n = {}, s = {})
    static final class C14961 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14961(Continuation<? super C14961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.clearForVision(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$describe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {0, 1, 1}, l = {203, 204, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m = "describe", n = {"task", "task", "shot"}, s = {"L$0", "L$0", "L$1"})
    static final class C14971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14971(Continuation<? super C14971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.describe(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$locate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {90, 91, SkinSpec.MAX_SCRIM, 105, 106}, m = "locate", n = {"target", "text", "target", "text", "first", "target", "text", "first", "elements", "target", "text", "elements", "second", "synced"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class C14981 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C14981(Continuation<? super C14981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.locate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$locateByVision$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {117}, m = "locateByVision", n = {"target", "text", "elements", "shot", "locatePrompt", "confirmPrompt", "last", "synced"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0"})
    static final class C14991 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14991(Continuation<? super C14991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.locateByVision(null, null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$nothingToCheckAgainst$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {0}, l = {178}, m = "nothingToCheckAgainst", n = {"text"}, s = {"L$0"})
    static final class C15001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15001(Continuation<? super C15001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.nothingToCheckAgainst(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$peekOrNull$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {}, l = {257}, m = "peekOrNull", n = {}, s = {})
    static final class C15011 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15011(Continuation<? super C15011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.peekOrNull(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$readElements$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {}, l = {254}, m = "readElements", n = {}, s = {})
    static final class C15021 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15021(Continuation<? super C15021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.readElements(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$secondLook$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {0, 0, 0, 0, 0}, l = {190, 196}, m = "secondLook", n = {"target", "text", "first", "png", "confirmPrompt"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C15031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C15031(Continuation<? super C15031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.secondLook(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.vision.Locator$visionOnce$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {130, 149, 158, 161}, m = "visionOnce", n = {"target", "text", "elements", "shot", "locatePrompt", "confirmPrompt", "synced", "target", "text", "shot", "locatePrompt", "confirmPrompt", "located", "box", "occupant", "boxArr", "x", "y", "target", "text", "shot", "locatePrompt", "confirmPrompt", "located", "box", "boxArr", "x", "y", "nameChecked", "shot", "box", "boxArr", "x", "y", "nameChecked", "visionOnly"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3"})
    static final class C15041 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C15041(Continuation<? super C15041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Locator.this.visionOnce(null, null, null, false, null, null, null, this);
        }
    }

    public Locator(ScreenPort screen, VisionService vision, LocateRegistry registry, ScreenFamily family) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(vision, "vision");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(family, "family");
        this.screen = screen;
        this.vision = vision;
        this.registry = registry;
        this.m = new LocateMessages(family);
    }

    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/Locator$Box;", "", "l", "", "t", "r", "b", "seen", "", "<init>", "(IIIILjava/lang/String;)V", "getL", "()I", "getT", "getR", "getB", "getSeen", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Box {
        private final int b;
        private final int l;
        private final int r;
        private final String seen;
        private final int t;

        public Box(int i, int i2, int i3, int i4, String str) {
            this.l = i;
            this.t = i2;
            this.r = i3;
            this.b = i4;
            this.seen = str;
        }

        public final int getB() {
            return this.b;
        }

        public final int getL() {
            return this.l;
        }

        public final int getR() {
            return this.r;
        }

        public final String getSeen() {
            return this.seen;
        }

        public final int getT() {
            return this.t;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX WARN: Code duplicated, block: B:50:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0111  */
    /* JADX WARN: Code duplicated, block: B:53:0x0123  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01df  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0200 A[PHI: r1
  0x0200: PHI (r1v22 java.lang.Object) = (r1v21 java.lang.Object), (r1v1 java.lang.Object) binds: [B:73:0x01fd, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object locate(String str, String str2, Continuation<? super LocateResult> continuation) throws IOException {
        C14981 c14981;
        String str3;
        String str4;
        String str5;
        Shot.Ok ok;
        String str6;
        List<UiElement> list;
        String str7;
        Shot.Ok ok2;
        String str8;
        Shot shot;
        Shot.Ok ok3;
        C14981 c14982;
        int i;
        Object objClearForVision;
        Shot.Ok ok4;
        List<UiElement> list2;
        String str9;
        UiElement uiElementExactMatch;
        Shot.Missing missing;
        if (continuation instanceof C14981) {
            c14981 = (C14981) continuation;
            if ((c14981.label & Integer.MIN_VALUE) != 0) {
                c14981.label -= Integer.MIN_VALUE;
            } else {
                c14981 = new C14981(continuation);
            }
        } else {
            c14981 = new C14981(continuation);
        }
        C14981 c14983 = c14981;
        Object elements = c14983.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14983.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str3 = (String) c14983.L$1;
                str4 = (String) c14983.L$0;
                ResultKt.throwOnFailure(elements);
            } else if (i2 == 2) {
                ok2 = (Shot.Ok) c14983.L$2;
                str7 = (String) c14983.L$1;
                str8 = (String) c14983.L$0;
                ResultKt.throwOnFailure(elements);
                str5 = str8;
                str6 = str7;
                ok = ok2;
                list = (List) elements;
                c14983.L$0 = str5;
                c14983.L$1 = str6;
                c14983.L$2 = ok;
                c14983.L$3 = list;
                c14983.label = 3;
                elements = capture(c14983);
                if (elements == coroutine_suspended) {
                    return coroutine_suspended;
                }
                shot = (Shot) elements;
                if (shot instanceof Shot.Ok) {
                    ok3 = (Shot.Ok) shot;
                } else {
                    ok3 = null;
                }
                if (ok3 == null) {
                    Intrinsics.checkNotNull(shot, "null cannot be cast to non-null type com.wangzan101.mika.core.screen.vision.Locator.Shot.Missing");
                    return ((Shot.Missing) shot).asNotFound();
                }
                if (list != null) {
                    c14982 = c14983;
                    if (ImageOpsKt.hamming(ok.getHash(), ok3.getHash()) <= 8) {
                        i = 1;
                    }
                    if (str6 != null) {
                        Intrinsics.checkNotNull(list);
                        uiElementExactMatch = exactMatch(list, str6);
                        if (uiElementExactMatch != null) {
                            List<Integer> bounds = uiElementExactMatch.getBounds();
                            int iMid = mid(bounds.get(0).intValue(), bounds.get(2).intValue());
                            int iMid2 = mid(bounds.get(1).intValue(), bounds.get(3).intValue());
                            Pair<String, String> pairPut = this.registry.put(iMid, iMid2, ok3.getHash());
                            return new LocateResult.Found(pairPut.component1(), pairPut.component2(), iMid, iMid2, new int[]{bounds.get(0).intValue(), bounds.get(1).intValue(), bounds.get(2).intValue(), bounds.get(3).intValue()}, null, "elements", null, false, 256, null);
                        }
                    }
                    c14983 = c14982;
                    c14983.L$0 = str5;
                    c14983.L$1 = str6;
                    c14983.L$2 = list;
                    c14983.L$3 = ok3;
                    c14983.I$0 = i;
                    c14983.label = 4;
                    objClearForVision = clearForVision(c14983);
                    if (objClearForVision == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ok4 = ok3;
                    list2 = list;
                    str9 = str6;
                    missing = (Shot.Missing) objClearForVision;
                    if (missing != null) {
                        return missing.asNotFound();
                    }
                    if (i != 0) {
                    }
                    c14983.L$0 = null;
                    c14983.L$1 = null;
                    c14983.L$2 = null;
                    c14983.L$3 = null;
                    c14983.label = 5;
                    elements = locateByVision(str5, str9, list2, z, ok4, c14983);
                    if (elements == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    c14982 = c14983;
                }
                i = 0;
                if (str6 != null) {
                    Intrinsics.checkNotNull(list);
                    uiElementExactMatch = exactMatch(list, str6);
                    if (uiElementExactMatch != null) {
                        List<Integer> bounds2 = uiElementExactMatch.getBounds();
                        int iMid3 = mid(bounds2.get(0).intValue(), bounds2.get(2).intValue());
                        int iMid4 = mid(bounds2.get(1).intValue(), bounds2.get(3).intValue());
                        Pair<String, String> pairPut2 = this.registry.put(iMid3, iMid4, ok3.getHash());
                        return new LocateResult.Found(pairPut2.component1(), pairPut2.component2(), iMid3, iMid4, new int[]{bounds2.get(0).intValue(), bounds2.get(1).intValue(), bounds2.get(2).intValue(), bounds2.get(3).intValue()}, null, "elements", null, false, 256, null);
                    }
                }
                c14983 = c14982;
                c14983.L$0 = str5;
                c14983.L$1 = str6;
                c14983.L$2 = list;
                c14983.L$3 = ok3;
                c14983.I$0 = i;
                c14983.label = 4;
                objClearForVision = clearForVision(c14983);
                if (objClearForVision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ok4 = ok3;
                list2 = list;
                str9 = str6;
                missing = (Shot.Missing) objClearForVision;
                if (missing != null) {
                    return missing.asNotFound();
                }
                if (i != 0) {
                }
                c14983.L$0 = null;
                c14983.L$1 = null;
                c14983.L$2 = null;
                c14983.L$3 = null;
                c14983.label = 5;
                elements = locateByVision(str5, str9, list2, z, ok4, c14983);
                if (elements == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i2 == 3) {
                list = (List) c14983.L$3;
                ok = (Shot.Ok) c14983.L$2;
                str6 = (String) c14983.L$1;
                str5 = (String) c14983.L$0;
                ResultKt.throwOnFailure(elements);
                shot = (Shot) elements;
                if (shot instanceof Shot.Ok) {
                    ok3 = (Shot.Ok) shot;
                } else {
                    ok3 = null;
                }
                if (ok3 == null) {
                    Intrinsics.checkNotNull(shot, "null cannot be cast to non-null type com.wangzan101.mika.core.screen.vision.Locator.Shot.Missing");
                    return ((Shot.Missing) shot).asNotFound();
                }
                if (list != null) {
                    c14982 = c14983;
                    if (ImageOpsKt.hamming(ok.getHash(), ok3.getHash()) <= 8) {
                        i = 1;
                    }
                    if (str6 != null && i != 0) {
                        Intrinsics.checkNotNull(list);
                        uiElementExactMatch = exactMatch(list, str6);
                        if (uiElementExactMatch != null) {
                            List<Integer> bounds3 = uiElementExactMatch.getBounds();
                            int iMid5 = mid(bounds3.get(0).intValue(), bounds3.get(2).intValue());
                            int iMid6 = mid(bounds3.get(1).intValue(), bounds3.get(3).intValue());
                            Pair<String, String> pairPut3 = this.registry.put(iMid5, iMid6, ok3.getHash());
                            return new LocateResult.Found(pairPut3.component1(), pairPut3.component2(), iMid5, iMid6, new int[]{bounds3.get(0).intValue(), bounds3.get(1).intValue(), bounds3.get(2).intValue(), bounds3.get(3).intValue()}, null, "elements", null, false, 256, null);
                        }
                    }
                    c14983 = c14982;
                    c14983.L$0 = str5;
                    c14983.L$1 = str6;
                    c14983.L$2 = list;
                    c14983.L$3 = ok3;
                    c14983.I$0 = i;
                    c14983.label = 4;
                    objClearForVision = clearForVision(c14983);
                    if (objClearForVision == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ok4 = ok3;
                    list2 = list;
                    str9 = str6;
                    missing = (Shot.Missing) objClearForVision;
                    if (missing != null) {
                        return missing.asNotFound();
                    }
                    if (i != 0) {
                    }
                    c14983.L$0 = null;
                    c14983.L$1 = null;
                    c14983.L$2 = null;
                    c14983.L$3 = null;
                    c14983.label = 5;
                    elements = locateByVision(str5, str9, list2, z, ok4, c14983);
                    if (elements == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    c14982 = c14983;
                }
                i = 0;
                if (str6 != null) {
                    Intrinsics.checkNotNull(list);
                    uiElementExactMatch = exactMatch(list, str6);
                    if (uiElementExactMatch != null) {
                        List<Integer> bounds4 = uiElementExactMatch.getBounds();
                        int iMid7 = mid(bounds4.get(0).intValue(), bounds4.get(2).intValue());
                        int iMid8 = mid(bounds4.get(1).intValue(), bounds4.get(3).intValue());
                        Pair<String, String> pairPut4 = this.registry.put(iMid7, iMid8, ok3.getHash());
                        return new LocateResult.Found(pairPut4.component1(), pairPut4.component2(), iMid7, iMid8, new int[]{bounds4.get(0).intValue(), bounds4.get(1).intValue(), bounds4.get(2).intValue(), bounds4.get(3).intValue()}, null, "elements", null, false, 256, null);
                    }
                }
                c14983 = c14982;
                c14983.L$0 = str5;
                c14983.L$1 = str6;
                c14983.L$2 = list;
                c14983.L$3 = ok3;
                c14983.I$0 = i;
                c14983.label = 4;
                objClearForVision = clearForVision(c14983);
                if (objClearForVision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ok4 = ok3;
                list2 = list;
                str9 = str6;
                missing = (Shot.Missing) objClearForVision;
                if (missing != null) {
                    return missing.asNotFound();
                }
                if (i != 0) {
                }
                c14983.L$0 = null;
                c14983.L$1 = null;
                c14983.L$2 = null;
                c14983.L$3 = null;
                c14983.label = 5;
                elements = locateByVision(str5, str9, list2, z, ok4, c14983);
                if (elements == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i2 == 4) {
                int i3 = c14983.I$0;
                Shot.Ok ok5 = (Shot.Ok) c14983.L$3;
                List<UiElement> list3 = (List) c14983.L$2;
                String str10 = (String) c14983.L$1;
                String str11 = (String) c14983.L$0;
                ResultKt.throwOnFailure(elements);
                list2 = list3;
                str5 = str11;
                i = i3;
                str9 = str10;
                ok4 = ok5;
                objClearForVision = elements;
                missing = (Shot.Missing) objClearForVision;
                if (missing != null) {
                    return missing.asNotFound();
                }
                boolean z = i != 0;
                c14983.L$0 = null;
                c14983.L$1 = null;
                c14983.L$2 = null;
                c14983.L$3 = null;
                c14983.label = 5;
                elements = locateByVision(str5, str9, list2, z, ok4, c14983);
                if (elements == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(elements);
            }
            return elements;
        }
        ResultKt.throwOnFailure(elements);
        c14983.L$0 = str;
        str3 = str2;
        c14983.L$1 = str3;
        c14983.label = 1;
        Object objCapture = capture(c14983);
        if (objCapture == coroutine_suspended) {
            return coroutine_suspended;
        }
        str4 = str;
        elements = objCapture;
        Shot shot2 = (Shot) elements;
        Shot.Ok ok6 = shot2 instanceof Shot.Ok ? (Shot.Ok) shot2 : null;
        if (ok6 == null) {
            Intrinsics.checkNotNull(shot2, "null cannot be cast to non-null type com.wangzan101.mika.core.screen.vision.Locator.Shot.Missing");
            return ((Shot.Missing) shot2).asNotFound();
        }
        if (str3 != null) {
            c14983.L$0 = str4;
            c14983.L$1 = str3;
            c14983.L$2 = ok6;
            c14983.label = 2;
            elements = readElements(c14983);
            if (elements == coroutine_suspended) {
                return coroutine_suspended;
            }
            String str12 = str4;
            str7 = str3;
            ok2 = ok6;
            str8 = str12;
            str5 = str8;
            str6 = str7;
            ok = ok2;
            list = (List) elements;
        } else {
            str5 = str4;
            ok = ok6;
            str6 = str3;
            list = null;
        }
        c14983.L$0 = str5;
        c14983.L$1 = str6;
        c14983.L$2 = ok;
        c14983.L$3 = list;
        c14983.label = 3;
        elements = capture(c14983);
        if (elements == coroutine_suspended) {
            return coroutine_suspended;
        }
        shot = (Shot) elements;
        if (shot instanceof Shot.Ok) {
            ok3 = (Shot.Ok) shot;
        } else {
            ok3 = null;
        }
        if (ok3 == null) {
            Intrinsics.checkNotNull(shot, "null cannot be cast to non-null type com.wangzan101.mika.core.screen.vision.Locator.Shot.Missing");
            return ((Shot.Missing) shot).asNotFound();
        }
        if (list != null) {
            c14982 = c14983;
            if (ImageOpsKt.hamming(ok.getHash(), ok3.getHash()) <= 8) {
                i = 1;
            }
            if (str6 != null) {
                Intrinsics.checkNotNull(list);
                uiElementExactMatch = exactMatch(list, str6);
                if (uiElementExactMatch != null) {
                    List<Integer> bounds5 = uiElementExactMatch.getBounds();
                    int iMid9 = mid(bounds5.get(0).intValue(), bounds5.get(2).intValue());
                    int iMid10 = mid(bounds5.get(1).intValue(), bounds5.get(3).intValue());
                    Pair<String, String> pairPut5 = this.registry.put(iMid9, iMid10, ok3.getHash());
                    return new LocateResult.Found(pairPut5.component1(), pairPut5.component2(), iMid9, iMid10, new int[]{bounds5.get(0).intValue(), bounds5.get(1).intValue(), bounds5.get(2).intValue(), bounds5.get(3).intValue()}, null, "elements", null, false, 256, null);
                }
            }
            c14983 = c14982;
            c14983.L$0 = str5;
            c14983.L$1 = str6;
            c14983.L$2 = list;
            c14983.L$3 = ok3;
            c14983.I$0 = i;
            c14983.label = 4;
            objClearForVision = clearForVision(c14983);
            if (objClearForVision == coroutine_suspended) {
                return coroutine_suspended;
            }
            ok4 = ok3;
            list2 = list;
            str9 = str6;
            missing = (Shot.Missing) objClearForVision;
            if (missing != null) {
                return missing.asNotFound();
            }
            if (i != 0) {
            }
            c14983.L$0 = null;
            c14983.L$1 = null;
            c14983.L$2 = null;
            c14983.L$3 = null;
            c14983.label = 5;
            elements = locateByVision(str5, str9, list2, z, ok4, c14983);
            if (elements == coroutine_suspended) {
                return coroutine_suspended;
            }
            return elements;
        }
        c14982 = c14983;
        i = 0;
        if (str6 != null) {
            Intrinsics.checkNotNull(list);
            uiElementExactMatch = exactMatch(list, str6);
            if (uiElementExactMatch != null) {
                List<Integer> bounds6 = uiElementExactMatch.getBounds();
                int iMid11 = mid(bounds6.get(0).intValue(), bounds6.get(2).intValue());
                int iMid12 = mid(bounds6.get(1).intValue(), bounds6.get(3).intValue());
                Pair<String, String> pairPut6 = this.registry.put(iMid11, iMid12, ok3.getHash());
                return new LocateResult.Found(pairPut6.component1(), pairPut6.component2(), iMid11, iMid12, new int[]{bounds6.get(0).intValue(), bounds6.get(1).intValue(), bounds6.get(2).intValue(), bounds6.get(3).intValue()}, null, "elements", null, false, 256, null);
            }
        }
        c14983 = c14982;
        c14983.L$0 = str5;
        c14983.L$1 = str6;
        c14983.L$2 = list;
        c14983.L$3 = ok3;
        c14983.I$0 = i;
        c14983.label = 4;
        objClearForVision = clearForVision(c14983);
        if (objClearForVision == coroutine_suspended) {
            return coroutine_suspended;
        }
        ok4 = ok3;
        list2 = list;
        str9 = str6;
        missing = (Shot.Missing) objClearForVision;
        if (missing != null) {
            return missing.asNotFound();
        }
        if (i != 0) {
        }
        c14983.L$0 = null;
        c14983.L$1 = null;
        c14983.L$2 = null;
        c14983.L$3 = null;
        c14983.label = 5;
        elements = locateByVision(str5, str9, list2, z, ok4, c14983);
        if (elements == coroutine_suspended) {
            return coroutine_suspended;
        }
        return elements;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0093  */
    /* JADX WARN: Code duplicated, block: B:18:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:29:0x0103  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.wangzan101.mika.core.screen.vision.LocateResult, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00cb -> B:20:0x00dc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object locateByVision(java.lang.String r25, java.lang.String r26, java.util.List<com.wangzan101.mika.core.screen.uistate.UiElement> r27, boolean r28, com.wangzan101.mika.core.screen.vision.Locator.Shot.Ok r29, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.vision.LocateResult> r30) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.screen.vision.Locator.locateByVision(java.lang.String, java.lang.String, java.util.List, boolean, com.wangzan101.mika.core.screen.vision.Locator$Shot$Ok, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11791. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object visionOnce(java.lang.String r29, java.lang.String r30, java.util.List<com.wangzan101.mika.core.screen.uistate.UiElement> r31, boolean r32, com.wangzan101.mika.core.screen.vision.Locator.Shot.Ok r33, java.lang.String r34, java.lang.String r35, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.vision.LocateResult> r36) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1179
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.screen.vision.Locator.visionOnce(java.lang.String, java.lang.String, java.util.List, boolean, com.wangzan101.mika.core.screen.vision.Locator$Shot$Ok, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object nothingToCheckAgainst(String str, Continuation<? super Boolean> continuation) {
        C15001 c15001;
        if (continuation instanceof C15001) {
            c15001 = (C15001) continuation;
            if ((c15001.label & Integer.MIN_VALUE) != 0) {
                c15001.label -= Integer.MIN_VALUE;
            } else {
                c15001 = new C15001(continuation);
            }
        } else {
            c15001 = new C15001(continuation);
        }
        Object objPeekOrNull = c15001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15001.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeekOrNull);
            c15001.L$0 = str;
            c15001.label = 1;
            objPeekOrNull = peekOrNull(c15001);
            if (objPeekOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c15001.L$0;
            ResultKt.throwOnFailure(objPeekOrNull);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeekOrNull;
        if (screenSnapshot == null) {
            return Boxing.boxBoolean(false);
        }
        TreeQuality quality = TreeAdequacy.INSTANCE.ofTree(screenSnapshot).getQuality();
        int i2 = quality == null ? -1 : WhenMappings.$EnumSwitchMapping$0[quality.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                z = false;
                break;
            }
            if (str != null) {
                List<UiElement> elements = screenSnapshot.getElements();
                if (!(elements instanceof Collection) || !elements.isEmpty()) {
                    for (UiElement uiElement : elements) {
                        if (!StringsKt.isBlank(uiElement.getName()) && StringsKt.contains$default((CharSequence) norm(uiElement.getName()), (CharSequence) norm(str), false, 2, (Object) null)) {
                            z = false;
                            break;
                        }
                    }
                }
            }
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object secondLook(String str, String str2, Box box, byte[] bArr, String str3, String str4, Continuation<? super Boolean> continuation) throws ModelError {
        C15031 c15031;
        byte[] bArr2;
        String str5;
        String str6;
        Box box2;
        String str7;
        Locator locator;
        String seen;
        String seen2;
        Regex regex;
        if (continuation instanceof C15031) {
            c15031 = (C15031) continuation;
            if ((c15031.label & Integer.MIN_VALUE) != 0) {
                c15031.label -= Integer.MIN_VALUE;
            } else {
                c15031 = new C15031(continuation);
            }
        } else {
            c15031 = new C15031(continuation);
        }
        Object objAsk = c15031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15031.label;
        if (i != 0) {
            if (i == 1) {
                locator = (Locator) c15031.L$5;
                String str8 = (String) c15031.L$4;
                byte[] bArr3 = (byte[]) c15031.L$3;
                box2 = (Box) c15031.L$2;
                str6 = (String) c15031.L$1;
                str7 = (String) c15031.L$0;
                ResultKt.throwOnFailure(objAsk);
                str5 = str8;
                bArr2 = bArr3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                regex = (Regex) c15031.L$0;
                ResultKt.throwOnFailure(objAsk);
            }
            return Boxing.boxBoolean(regex.containsMatchIn(StringsKt.trim((CharSequence) objAsk).toString()));
        }
        ResultKt.throwOnFailure(objAsk);
        VisionService visionService = this.vision;
        String str9 = str2 != null ? str + " (label: \"" + str2 + "\")" : str;
        List<byte[]> listListOf = CollectionsKt.listOf(bArr);
        c15031.L$0 = str;
        c15031.L$1 = str2;
        c15031.L$2 = box;
        bArr2 = bArr;
        c15031.L$3 = bArr2;
        str5 = str4;
        c15031.L$4 = str5;
        c15031.L$5 = this;
        c15031.label = 1;
        objAsk = visionService.ask(str3, str9, listListOf, c15031);
        if (objAsk == coroutine_suspended) {
            return coroutine_suspended;
        }
        str6 = str2;
        box2 = box;
        str7 = str;
        locator = this;
        Box box3 = locator.parseBox((String) objAsk);
        if (box3 != null && (seen = box2.getSeen()) != null && (seen2 = box3.getSeen()) != null) {
            if (disagree(seen, seen2) || (str6 != null && disagree(seen2, str6))) {
                return Boxing.boxBoolean(false);
            }
            if (!contains(box2, mid(box3.getL(), box3.getR()), mid(box3.getT(), box3.getB())) || !contains(box3, mid(box2.getL(), box2.getR()), mid(box2.getT(), box2.getB()))) {
                return Boxing.boxBoolean(false);
            }
            byte[] bArrDrawFrame$default = ImageOps.DefaultImpls.drawFrame$default(this.vision.getOps(), bArr2, new int[]{box3.getL(), box3.getT(), box3.getR(), box3.getB()}, 0, 0, 12, null);
            Regex regex2 = LocatorKt.YES;
            VisionService visionService2 = this.vision;
            String strReplace$default = StringsKt.replace$default(str5, "{target}", str7, false, 4, (Object) null);
            List<byte[]> listListOf2 = CollectionsKt.listOf(bArrDrawFrame$default);
            c15031.L$0 = regex2;
            c15031.L$1 = null;
            c15031.L$2 = null;
            c15031.L$3 = null;
            c15031.L$4 = null;
            c15031.L$5 = null;
            c15031.label = 2;
            objAsk = visionService2.ask(strReplace$default, "Yes or no?", listListOf2, c15031);
            if (objAsk == coroutine_suspended) {
                return coroutine_suspended;
            }
            regex = regex2;
            return Boxing.boxBoolean(regex.containsMatchIn(StringsKt.trim((CharSequence) objAsk).toString()));
        }
        return Boxing.boxBoolean(false);
    }

    private final boolean contains(Box b, int x, int y) {
        int l = b.getL();
        if (x <= b.getR() && l <= x) {
            int t = b.getT();
            if (y <= b.getB() && t <= y) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object describe(String str, Continuation<? super String> continuation) throws ModelError, ScreenUnavailable {
        C14971 c14971;
        String str2;
        Shot.Ok ok;
        Shot.Missing missing;
        if (continuation instanceof C14971) {
            c14971 = (C14971) continuation;
            if ((c14971.label & Integer.MIN_VALUE) != 0) {
                c14971.label -= Integer.MIN_VALUE;
            } else {
                c14971 = new C14971(continuation);
            }
        } else {
            c14971 = new C14971(continuation);
        }
        Object objCapture = c14971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14971.label;
        if (i != 0) {
            if (i == 1) {
                str = (String) c14971.L$0;
                ResultKt.throwOnFailure(objCapture);
            } else if (i == 2) {
                ok = (Shot.Ok) c14971.L$1;
                str2 = (String) c14971.L$0;
                ResultKt.throwOnFailure(objCapture);
                missing = (Shot.Missing) objCapture;
                if (missing == null) {
                    throw new ScreenUnavailable(missing.getReason(), missing.getMessage());
                }
                List<byte[]> listListOf = CollectionsKt.listOf(ok.getPng());
                c14971.L$0 = null;
                c14971.L$1 = null;
                c14971.label = 3;
                objCapture = this.vision.ask(LocatorKt.getDESCRIBE_PROMPT(), "What I want to do now: " + str2, listListOf, c14971);
                if (objCapture == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCapture);
            }
            return objCapture;
        }
        ResultKt.throwOnFailure(objCapture);
        c14971.L$0 = str;
        c14971.label = 1;
        objCapture = capture(c14971);
        if (objCapture == coroutine_suspended) {
            return coroutine_suspended;
        }
        Shot shot = (Shot) objCapture;
        Shot.Ok ok2 = shot instanceof Shot.Ok ? (Shot.Ok) shot : null;
        if (ok2 == null) {
            Intrinsics.checkNotNull(shot, "null cannot be cast to non-null type com.wangzan101.mika.core.screen.vision.Locator.Shot.Missing");
            Shot.Missing missing2 = (Shot.Missing) shot;
            throw new ScreenUnavailable(missing2.getReason(), missing2.getMessage());
        }
        c14971.L$0 = str;
        c14971.L$1 = ok2;
        c14971.label = 2;
        objCapture = clearForVision(c14971);
        if (objCapture == coroutine_suspended) {
            return coroutine_suspended;
        }
        Shot.Ok ok3 = ok2;
        str2 = str;
        ok = ok3;
        missing = (Shot.Missing) objCapture;
        if (missing == null) {
            throw new ScreenUnavailable(missing.getReason(), missing.getMessage());
        }
        List<byte[]> listListOf2 = CollectionsKt.listOf(ok.getPng());
        c14971.L$0 = null;
        c14971.L$1 = null;
        c14971.label = 3;
        objCapture = this.vision.ask(LocatorKt.getDESCRIBE_PROMPT(), "What I want to do now: " + str2, listListOf2, c14971);
        if (objCapture == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objCapture;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object visionBlocker$core(Continuation<? super String> continuation) {
        Locator$visionBlocker$1 locator$visionBlocker$1;
        if (continuation instanceof Locator$visionBlocker$1) {
            locator$visionBlocker$1 = (Locator$visionBlocker$1) continuation;
            if ((locator$visionBlocker$1.label & Integer.MIN_VALUE) != 0) {
                locator$visionBlocker$1.label -= Integer.MIN_VALUE;
            } else {
                locator$visionBlocker$1 = new Locator$visionBlocker$1(this, continuation);
            }
        } else {
            locator$visionBlocker$1 = new Locator$visionBlocker$1(this, continuation);
        }
        Object objClearForVision = locator$visionBlocker$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = locator$visionBlocker$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objClearForVision);
            locator$visionBlocker$1.label = 1;
            objClearForVision = clearForVision(locator$visionBlocker$1);
            if (objClearForVision == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objClearForVision);
        }
        Shot.Missing missing = (Shot.Missing) objClearForVision;
        if (missing != null) {
            return missing.getReason();
        }
        return null;
    }

    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/Locator$Shot;", "", "Ok", "Missing", "Lcom/wangzan101/mika/core/screen/vision/Locator$Shot$Missing;", "Lcom/wangzan101/mika/core/screen/vision/Locator$Shot$Ok;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface Shot {

        /* JADX INFO: compiled from: Locator.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/Locator$Shot$Ok;", "Lcom/wangzan101/mika/core/screen/vision/Locator$Shot;", "png", "", "hash", "", "<init>", "([BJ)V", "getPng", "()[B", "getHash", "()J", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements Shot {
            private final long hash;
            private final byte[] png;

            public Ok(byte[] png, long j) {
                Intrinsics.checkNotNullParameter(png, "png");
                this.png = png;
                this.hash = j;
            }

            public final long getHash() {
                return this.hash;
            }

            public final byte[] getPng() {
                return this.png;
            }
        }

        /* JADX INFO: compiled from: Locator.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/Locator$Shot$Missing;", "Lcom/wangzan101/mika/core/screen/vision/Locator$Shot;", HelperHandoff.KEY_REASON, "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getMessage", "asNotFound", "Lcom/wangzan101/mika/core/screen/vision/LocateResult$NotFound;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Missing implements Shot {
            private final String message;
            private final String reason;

            public Missing(String reason, String message) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(message, "message");
                this.reason = reason;
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }

            public final String getReason() {
                return this.reason;
            }

            public final LocateResult.NotFound asNotFound() {
                return new LocateResult.NotFound(this.reason, this.message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0104  */
    /* JADX WARN: Code duplicated, block: B:64:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object capture(Continuation<? super Shot> continuation) {
        AnonymousClass1 anonymousClass1;
        byte[] bArr;
        Object objIsProtected;
        byte[] bArr2;
        ScreenSnapshot screenSnapshot;
        String captureError;
        Shot.Missing missing;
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
        Object objIsProtected2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objIsProtected2);
            ScreenPort screenPort = this.screen;
            anonymousClass1.label = 1;
            objIsProtected2 = screenPort.isProtected(anonymousClass1);
            if (objIsProtected2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bArr2 = (byte[]) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objIsProtected2);
                        if (((Boolean) objIsProtected2).booleanValue()) {
                            return new Shot.Missing("protected_content", this.m.getProtectedScreen());
                        }
                        bArr = bArr2;
                        return new Shot.Ok(bArr, this.vision.getOps().aHash(bArr));
                    }
                    ResultKt.throwOnFailure(objIsProtected2);
                    screenSnapshot = (ScreenSnapshot) objIsProtected2;
                    if (screenSnapshot != null) {
                        captureError = screenSnapshot.getCaptureError();
                    } else {
                        captureError = null;
                    }
                    if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                        return new Shot.Missing(screenSnapshot.getCaptureError(), Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE));
                    }
                    if (screenSnapshot == null && screenSnapshot.getPackageName() == null && screenSnapshot.getElements().isEmpty() && !screenSnapshot.getHasWindow()) {
                        missing = new Shot.Missing("no_app_open", this.m.getNoApp());
                    } else {
                        missing = new Shot.Missing("screenshot_unavailable", this.m.getNoShot());
                    }
                    return missing;
                }
                ResultKt.throwOnFailure(objIsProtected2);
                bArr = (byte[]) objIsProtected2;
                if (bArr == null) {
                    anonymousClass1.label = 3;
                    objIsProtected2 = peekOrNull(anonymousClass1);
                    if (objIsProtected2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot = (ScreenSnapshot) objIsProtected2;
                    if (screenSnapshot != null) {
                        captureError = screenSnapshot.getCaptureError();
                    } else {
                        captureError = null;
                    }
                    if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                        return new Shot.Missing(screenSnapshot.getCaptureError(), Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE));
                    }
                    if (screenSnapshot == null) {
                        missing = new Shot.Missing("screenshot_unavailable", this.m.getNoShot());
                    } else {
                        missing = new Shot.Missing("screenshot_unavailable", this.m.getNoShot());
                    }
                    return missing;
                }
                if (this.vision.getOps().isMostlyBlack(bArr)) {
                    ScreenPort screenPort2 = this.screen;
                    anonymousClass1.L$0 = bArr;
                    anonymousClass1.label = 4;
                    objIsProtected = screenPort2.isProtected(anonymousClass1);
                    if (objIsProtected == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bArr2 = bArr;
                    objIsProtected2 = objIsProtected;
                    if (((Boolean) objIsProtected2).booleanValue()) {
                        return new Shot.Missing("protected_content", this.m.getProtectedScreen());
                    }
                    bArr = bArr2;
                }
                return new Shot.Ok(bArr, this.vision.getOps().aHash(bArr));
            }
            ResultKt.throwOnFailure(objIsProtected2);
        }
        if (((Boolean) objIsProtected2).booleanValue()) {
            return new Shot.Missing("protected_content", this.m.getProtectedScreen());
        }
        ScreenPort screenPort3 = this.screen;
        anonymousClass1.label = 2;
        objIsProtected2 = screenPort3.screenshotPng(anonymousClass1);
        if (objIsProtected2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        bArr = (byte[]) objIsProtected2;
        if (bArr == null) {
            anonymousClass1.label = 3;
            objIsProtected2 = peekOrNull(anonymousClass1);
            if (objIsProtected2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSnapshot = (ScreenSnapshot) objIsProtected2;
            if (screenSnapshot != null) {
                captureError = screenSnapshot.getCaptureError();
            } else {
                captureError = null;
            }
            if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                return new Shot.Missing(screenSnapshot.getCaptureError(), Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE));
            }
            if (screenSnapshot == null) {
                missing = new Shot.Missing("screenshot_unavailable", this.m.getNoShot());
            } else {
                missing = new Shot.Missing("screenshot_unavailable", this.m.getNoShot());
            }
            return missing;
        }
        if (this.vision.getOps().isMostlyBlack(bArr)) {
            ScreenPort screenPort4 = this.screen;
            anonymousClass1.L$0 = bArr;
            anonymousClass1.label = 4;
            objIsProtected = screenPort4.isProtected(anonymousClass1);
            if (objIsProtected == coroutine_suspended) {
                return coroutine_suspended;
            }
            bArr2 = bArr;
            objIsProtected2 = objIsProtected;
            if (((Boolean) objIsProtected2).booleanValue()) {
                return new Shot.Missing("protected_content", this.m.getProtectedScreen());
            }
            bArr = bArr2;
        }
        return new Shot.Ok(bArr, this.vision.getOps().aHash(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object clearForVision(Continuation<? super Shot.Missing> continuation) {
        C14961 c14961;
        if (continuation instanceof C14961) {
            c14961 = (C14961) continuation;
            if ((c14961.label & Integer.MIN_VALUE) != 0) {
                c14961.label -= Integer.MIN_VALUE;
            } else {
                c14961 = new C14961(continuation);
            }
        } else {
            c14961 = new C14961(continuation);
        }
        Object objPeekOrNull = c14961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14961.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeekOrNull);
            c14961.label = 1;
            objPeekOrNull = peekOrNull(c14961);
            if (objPeekOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPeekOrNull);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeekOrNull;
        if (screenSnapshot == null) {
            return new Shot.Missing("vision_unavailable", this.m.getUnchecked());
        }
        if (Intrinsics.areEqual(screenSnapshot.getCaptureError(), ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
            return new Shot.Missing(screenSnapshot.getCaptureError(), Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE));
        }
        if (screenSnapshot.getProtected()) {
            return new Shot.Missing("protected_content", this.m.getProtectedScreen());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readElements(Continuation<? super List<UiElement>> continuation) {
        C15021 c15021;
        if (continuation instanceof C15021) {
            c15021 = (C15021) continuation;
            if ((c15021.label & Integer.MIN_VALUE) != 0) {
                c15021.label -= Integer.MIN_VALUE;
            } else {
                c15021 = new C15021(continuation);
            }
        } else {
            c15021 = new C15021(continuation);
        }
        Object objPeekOrNull = c15021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15021.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeekOrNull);
            c15021.label = 1;
            objPeekOrNull = peekOrNull(c15021);
            if (objPeekOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPeekOrNull);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeekOrNull;
        if (screenSnapshot == null) {
            return null;
        }
        if (screenSnapshot.getProtected()) {
            screenSnapshot = null;
        }
        if (screenSnapshot != null) {
            return screenSnapshot.getElements();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object peekOrNull(Continuation<? super ScreenSnapshot> continuation) {
        C15011 c15011;
        if (continuation instanceof C15011) {
            c15011 = (C15011) continuation;
            if ((c15011.label & Integer.MIN_VALUE) != 0) {
                c15011.label -= Integer.MIN_VALUE;
            } else {
                c15011 = new C15011(continuation);
            }
        } else {
            c15011 = new C15011(continuation);
        }
        Object objPeek = c15011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15011.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objPeek);
                ScreenPort screenPort = this.screen;
                c15011.label = 1;
                objPeek = screenPort.peek(c15011);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objPeek);
            }
            return (ScreenSnapshot) objPeek;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    private final UiElement exactMatch(List<UiElement> elements, String text) throws IOException {
        UiElement uiElement;
        String resourceId;
        String strNorm = norm(text);
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement2 = (UiElement) obj;
            if (onScreen(uiElement2) && (Intrinsics.areEqual(norm(uiElement2.getName()), strNorm) || ((resourceId = uiElement2.getResourceId()) != null && Intrinsics.areEqual(norm(resourceId), strNorm)))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        for (Object obj2 : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UiElement uiElement3 = (UiElement) obj2;
            List listTake = CollectionsKt.take(arrayList2, i);
            if ((listTake instanceof Collection) && listTake.isEmpty()) {
                arrayList3.add(obj2);
                break;
                break;
            }
            Iterator it = listTake.iterator();
            do {
                if (it.hasNext()) {
                    uiElement = (UiElement) it.next();
                    if (Intrinsics.areEqual(center(uiElement), center(uiElement3))) {
                        break;
                    }
                } else {
                    arrayList3.add(obj2);
                    break;
                }
            } while (!nested(uiElement, uiElement3));
            i = i2;
        }
        return (UiElement) CollectionsKt.singleOrNull((List) arrayList3);
    }

    private final UiElement elementAt(List<UiElement> elements, int x, int y) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : elements) {
            UiElement uiElement = (UiElement) obj2;
            List<Integer> bounds = uiElement.getBounds();
            if (bounds.size() == 4) {
                int iIntValue = bounds.get(0).intValue();
                if (x <= bounds.get(2).intValue() && iIntValue <= x) {
                    int iIntValue2 = bounds.get(1).intValue();
                    if (y <= bounds.get(3).intValue() && iIntValue2 <= y && area(uiElement) < 499000) {
                        arrayList.add(obj2);
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long jArea = area((UiElement) next);
                do {
                    Object next2 = it.next();
                    long jArea2 = area((UiElement) next2);
                    if (jArea > jArea2) {
                        next = next2;
                        jArea = jArea2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (UiElement) obj;
    }

    private final Box parseBox(String reply) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        String str;
        String strUnescape;
        String string;
        String strTake;
        String string2 = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) reply).toString(), (CharSequence) "```json"), (CharSequence) "```"), (CharSequence) "```")).toString();
        String str2 = null;
        if (Intrinsics.areEqual(string2, AbstractJsonLexerKt.NULL)) {
            return null;
        }
        String str3 = string2;
        if (SequencesKt.count(Regex.findAll$default(new Regex("bbox_2d"), str3, 0, 2, null)) > 1 || SequencesKt.count(Regex.findAll$default(LocatorKt.FOUR_NUMBERS, str3, 0, 2, null)) > 1 || ((matchResultFind$default = Regex.find$default(LocatorKt.BBOX_2D, str3, 0, 2, null)) == null && (matchResultFind$default = Regex.find$default(LocatorKt.BARE_BOX, str3, 0, 2, null)) == null)) {
            return null;
        }
        List listDrop = CollectionsKt.drop(matchResultFind$default.getGroupValues(), 1);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDrop, 10));
        Iterator it = listDrop.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(Double.parseDouble((String) it.next())));
        }
        ArrayList arrayList2 = arrayList;
        double dDoubleValue = ((Number) arrayList2.get(0)).doubleValue();
        double dDoubleValue2 = ((Number) arrayList2.get(1)).doubleValue();
        double dDoubleValue3 = ((Number) arrayList2.get(2)).doubleValue();
        double dDoubleValue4 = ((Number) arrayList2.get(3)).doubleValue();
        List listListOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(dDoubleValue), Double.valueOf(dDoubleValue2), Double.valueOf(dDoubleValue3), Double.valueOf(dDoubleValue4)});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it2 = listListOf.iterator();
            while (it2.hasNext()) {
                if (((Number) it2.next()).doubleValue() > 1000.0d) {
                }
            }
            if (dDoubleValue3 > dDoubleValue || dDoubleValue4 <= dDoubleValue2 || ComparisonsKt.maxOf(dDoubleValue, dDoubleValue2, dDoubleValue3, dDoubleValue4) <= 1.0d) {
                return null;
            }
            MatchResult matchResultFind$default2 = Regex.find$default(LocatorKt.SEEN, str3, 0, 2, null);
            if (matchResultFind$default2 != null && (groupValues = matchResultFind$default2.getGroupValues()) != null && (str = groupValues.get(1)) != null && (strUnescape = unescape(str)) != null && (string = StringsKt.trim((CharSequence) strUnescape).toString()) != null && (strTake = StringsKt.take(string, 120)) != null) {
                String str4 = strTake;
                str2 = str4.length() != 0 ? str4 : null;
            }
            return new Box(parseBox$scale(dDoubleValue), parseBox$scale(dDoubleValue2), parseBox$scale(dDoubleValue3), parseBox$scale(dDoubleValue4), str2);
        }
        if (dDoubleValue3 > dDoubleValue) {
        }
        return null;
    }

    private static final int parseBox$scale(double d) {
        return MathKt.roundToInt((d * ((double) 999)) / ((double) 1000));
    }

    private final String unescape(String raw) {
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement("\"" + raw + "\"");
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
            return ((JsonPrimitive) toJsonElement).getContent();
        } catch (Exception unused) {
            return raw;
        }
    }

    private final boolean disagree(String a, String b) throws IOException {
        String strNorm = norm(a);
        String strNorm2 = norm(b);
        String str = strNorm;
        if (str.length() <= 0) {
            return false;
        }
        String str2 = strNorm2;
        return (str2.length() <= 0 || StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) ? false : true;
    }

    private final boolean onScreen(UiElement e) {
        List<Integer> bounds = e.getBounds();
        return bounds.size() == 4 && bounds.get(0).intValue() >= 0 && bounds.get(1).intValue() >= 0 && bounds.get(2).intValue() <= 999 && bounds.get(3).intValue() <= 999 && bounds.get(2).intValue() > bounds.get(0).intValue() && bounds.get(3).intValue() > bounds.get(1).intValue();
    }

    private final int mid(int a, int b) {
        return MathKt.roundToInt(((double) (a + b)) / 2.0d);
    }

    private final Pair<Integer, Integer> center(UiElement e) {
        return TuplesKt.to(Integer.valueOf(mid(e.getBounds().get(0).intValue(), e.getBounds().get(2).intValue())), Integer.valueOf(mid(e.getBounds().get(1).intValue(), e.getBounds().get(3).intValue())));
    }

    private final long area(UiElement e) {
        return ((long) (e.getBounds().get(2).intValue() - e.getBounds().get(0).intValue())) * ((long) (e.getBounds().get(3).intValue() - e.getBounds().get(1).intValue()));
    }

    private final boolean nested(UiElement a, UiElement b) {
        List<Integer> bounds = a.getBounds();
        List<Integer> bounds2 = b.getBounds();
        return (bounds.get(0).intValue() <= bounds2.get(0).intValue() && bounds.get(1).intValue() <= bounds2.get(1).intValue() && bounds.get(2).intValue() >= bounds2.get(2).intValue() && bounds.get(3).intValue() >= bounds2.get(3).intValue()) || (bounds2.get(0).intValue() <= bounds.get(0).intValue() && bounds2.get(1).intValue() <= bounds.get(1).intValue() && bounds2.get(2).intValue() >= bounds.get(2).intValue() && bounds2.get(3).intValue() >= bounds.get(3).intValue());
    }

    private final String norm(String s) throws IOException {
        String str = s;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
