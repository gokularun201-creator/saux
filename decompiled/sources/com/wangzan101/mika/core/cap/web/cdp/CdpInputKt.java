package com.wangzan101.mika.core.cap.web.cdp;

import androidx.exifinterface.media.ExifInterface;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.NavAnim;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0002\b\u000bH\u0086@¢\u0006\u0002\u0010\f\u001aW\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0002\b\u000bH\u0086@¢\u0006\u0002\u0010\u000f\u001a\u0012\u0010\u0010\u001a\u00020\u0011*\u00020\bH\u0086@¢\u0006\u0002\u0010\u0012\u001a\"\u0010\u0013\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0017\u001a\"\u0010\u0018\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0017\u001a\"\u0010\u0019\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0017\u001a*\u0010\u001a\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u001c\u001a*\u0010\u001d\u001a\u00020\u0014*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u001c\u001aD\u0010\u001e\u001a\u00020\u001f*\u00020\b2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010'\u001a\u001a\u0010(\u001a\u00020\u0014*\u00020\b2\u0006\u0010)\u001a\u00020*H\u0086@¢\u0006\u0002\u0010+\u001a\u001a\u0010,\u001a\u00020\u0014*\u00020\b2\u0006\u0010-\u001a\u00020.H\u0086@¢\u0006\u0002\u0010/\u001a\u001a\u00100\u001a\u00020\u0014*\u00020\b2\u0006\u0010-\u001a\u00020.H\u0086@¢\u0006\u0002\u0010/\u001a.\u00105\u001a\u0002062\u0006\u00107\u001a\u00020.2\u0006\u00108\u001a\u00020.2\f\u00109\u001a\b\u0012\u0004\u0012\u00020%0:2\u0006\u0010;\u001a\u00020\u001fH\u0002\u001a\u0010\u0010<\u001a\u0002062\u0006\u0010=\u001a\u000206H\u0002\u001a*\u0010>\u001a\u00020?*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010@\u001a\u00020.H\u0086@¢\u0006\u0002\u0010A\"\u000e\u00101\u001a\u00020.X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020.X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00103\u001a\u00020.X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00104\u001a\u00020.X\u0082T¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"input", "Lcom/wangzan101/mika/core/cap/web/cdp/InputOutcome;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "timeoutMs", "", "block", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pacing", "Lcom/wangzan101/mika/core/cap/web/cdp/InputPacing;", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;JLcom/wangzan101/mika/core/cap/web/cdp/InputPacing;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "viewportCssWidth", "", "(Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mouseClick", "", "x", "y", "(Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mouseMove", "approach", "mouseWheel", "distance", "(Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;DDDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wheelInPlace", "mouseDrag", "", "fromX", "fromY", "toX", "toY", "steps", "", "stepDelayMs", "(Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;DDDDIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pressCombo", "combo", "Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;", "(Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeText", "text", "", "(Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertText", "SELECT_OF", "SELECT_INFO", "SELECT_INDEX", "SELECT_SET", "callParams", "Lkotlinx/serialization/json/JsonObject;", "objectId", "fn", "args", "", "byValue", "callResult", "r", "selectOptionAt", "Lcom/wangzan101/mika/core/cap/web/cdp/SelectOutcome;", "wanted", "(Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;DDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CdpInputKt {
    private static final String SELECT_INDEX = "function(i){return this.multiple?(this.options[i]&&this.options[i].selected?i:-1):this.selectedIndex;}";
    private static final String SELECT_INFO = "function(){return {disabled:!!this.disabled,multiple:!!this.multiple,index:this.selectedIndex,options:Array.prototype.slice.call(this.options,0,500).map(function(o){return {text:String(o.label||o.text||''),value:String(o.value),disabled:!!o.disabled};})};}";
    private static final String SELECT_OF = "function(){var n=this;while(n&&!(n.tagName&&n.tagName.toUpperCase()==='SELECT')){n=n.parentElement||(n.parentNode&&n.parentNode.host)||null;}return n;}";
    private static final String SELECT_SET = "function(i){if(this.multiple){this.options[i].selected=true;}else{Object.getOwnPropertyDescriptor(HTMLSelectElement.prototype,'selectedIndex').set.call(this,i);}this.dispatchEvent(new Event('input',{bubbles:true}));this.dispatchEvent(new Event('change',{bubbles:true}));return this.multiple?(this.options[i].selected?i:-1):this.selectedIndex;}";

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$approach$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 0, 1, 1}, l = {213, 214}, m = "approach", n = {"$this$approach", "index$iv", "px", "py", "$this$approach", "index$iv"}, s = {"L$0", "I$0", "D$0", "D$1", "L$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        double D$1;
        int I$0;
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
            return CdpInputKt.approach(null, 0.0d, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$input$2, reason: invalid class name */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 1, 2}, l = {173, 175, 180}, m = "input", n = {"t", "e", "e"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass2<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.input(null, 0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$mouseClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {198, 199, 200, 201, 202}, m = "mouseClick", n = {"$this$mouseClick", "x", "y", "$this$mouseClick", "x", "y", "$this$mouseClick", "x", "y", "$this$mouseClick", "x", "y"}, s = {"L$0", "D$0", "D$1", "L$0", "D$0", "D$1", "L$0", "D$0", "D$1", "L$0", "D$0", "D$1"})
    static final class C13231 extends ContinuationImpl {
        double D$0;
        double D$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13231(Continuation<? super C13231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.mouseClick(null, 0.0d, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$mouseWheel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {223, 225, 226}, m = "mouseWheel", n = {"$this$mouseWheel", "x", "y", "distance", "$this$mouseWheel", "x", "y", "index$iv", "d", "$this$mouseWheel", "x", "y", "index$iv"}, s = {"L$0", "D$0", "D$1", "D$2", "L$0", "D$0", "D$1", "I$0", "D$2", "L$0", "D$0", "D$1", "I$0"})
    static final class C13251 extends ContinuationImpl {
        double D$0;
        double D$1;
        double D$2;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13251(Continuation<? super C13251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.mouseWheel(null, 0.0d, 0.0d, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$pressCombo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6}, l = {NavAnim.MS, 281, 285, 286, 287, 289, 291}, m = "pressCombo", n = {"$this$pressCombo", "combo", "held", "$this$pressCombo", "combo", "held", "$this$pressCombo", "combo", "k", "held", "$this$pressCombo", "combo", "k", "held", "$this$pressCombo", "combo", "held", "$this$pressCombo", "m", "held", "$this$pressCombo", "held"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "L$2", "I$0", "L$0", "I$0"})
    static final class C13261 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13261(Continuation<? super C13261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.pressCombo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$selectOptionAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 9, 9, 9, 9, 9, 9, 9, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 15, 15, 15, 15}, l = {404, 405, 410, 412, 415, 451, 451, 451, 451, 433, 451, 435, 440, 442, 451, 448, 451, 451}, m = "selectOptionAt", n = {"$this$selectOptionAt", "wanted", "x", "y", "$this$selectOptionAt", "wanted", "$this$selectOptionAt", "wanted", "$this$selectOptionAt", "wanted", "$this$selectOptionAt", "wanted", "selectId", "$this$selectOptionAt", "selectId", "options", "want", "multiple", "target", RootControl.KEY_START, "$this$selectOptionAt", "selectId", "options", "want", "target", RootControl.KEY_START, "$this$selectOptionAt", "selectId", "options", "want", "target", MainScreenWatch.KEY_AT, "presses", "$this$selectOptionAt", "selectId", "options", "want", "target", MainScreenWatch.KEY_AT, "presses", "$this$selectOptionAt", "selectId", "want", "target"}, s = {"L$0", "L$1", "D$0", "D$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0"})
    static final class C13271 extends ContinuationImpl {
        double D$0;
        double D$1;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13271(Continuation<? super C13271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.selectOptionAt(null, 0.0d, 0.0d, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$typeText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {1, 1, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7}, l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 304, StatusLine.HTTP_TEMP_REDIRECT, 311, 313, 315, 316, 317}, m = "typeText", n = {"$this$typeText", "run", "$this$typeText", "first", "$this$typeText", "$this$forEachIndexed$iv", "first", "index$iv", "c", "$this$typeText", "$this$forEachIndexed$iv", "first", "index$iv", "$this$typeText", "$this$forEachIndexed$iv", "k", "first", "index$iv", "$this$typeText", "$this$forEachIndexed$iv", "k", "first", "index$iv", "$this$typeText", "$this$forEachIndexed$iv", "first", "index$iv"}, s = {"L$0", "L$2", "L$0", "I$0", "L$0", "L$2", "I$0", "I$1", "C$0", "L$0", "L$2", "I$0", "I$1", "L$0", "L$2", "L$3", "I$0", "I$1", "L$0", "L$2", "L$3", "I$0", "I$1", "L$0", "L$2", "I$0", "I$1"})
    static final class C13281 extends ContinuationImpl {
        char C$0;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13281(Continuation<? super C13281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.typeText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$viewportCssWidth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {}, l = {191}, m = "viewportCssWidth", n = {}, s = {})
    static final class C13291 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13291(Continuation<? super C13291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.viewportCssWidth(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$wheelInPlace$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {237, 238}, m = "wheelInPlace", n = {"$this$wheelInPlace", "px", "py", "index$iv", "d", "$this$wheelInPlace", "px", "py", "index$iv"}, s = {"L$0", "D$0", "D$1", "I$0", "D$2", "L$0", "D$0", "D$1", "I$0"})
    static final class C13301 extends ContinuationImpl {
        double D$0;
        double D$1;
        double D$2;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13301(Continuation<? super C13301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpInputKt.wheelInPlace(null, 0.0d, 0.0d, 0.0d, this);
        }
    }

    public static final <T> Object input(CdpSession cdpSession, long j, Function2<? super InputTrack, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super InputOutcome<? extends T>> continuation) {
        return input(cdpSession, j, InputPacing.INSTANCE.getInstant(), function2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object input(CdpSession cdpSession, long j, InputPacing inputPacing, Function2<? super InputTrack, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super InputOutcome<? extends T>> continuation) {
        AnonymousClass2 anonymousClass2;
        InputTrack inputTrack;
        InputTrack inputTrack2;
        NonCancellable nonCancellable;
        AnonymousClass3 anonymousClass3;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            inputTrack = new InputTrack(cdpSession, j, inputPacing);
            try {
                anonymousClass2.L$0 = inputTrack;
                anonymousClass2.label = 1;
                Object objInvoke = function2.invoke(inputTrack, anonymousClass2);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objInvoke;
                inputTrack2 = inputTrack;
            } catch (CancellationException e) {
                e = e;
                nonCancellable = NonCancellable.INSTANCE;
                anonymousClass3 = new AnonymousClass3(inputTrack, null);
                anonymousClass2.L$0 = e;
                anonymousClass2.label = 2;
                if (BuildersKt.withContext(nonCancellable, anonymousClass3, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw e;
            } catch (Exception e2) {
                e = e2;
                if (!inputTrack.getMayHaveDelivered()) {
                    return new InputOutcome.NotSent(e);
                }
                anonymousClass2.L$0 = e;
                anonymousClass2.label = 3;
                if (inputTrack.release$core(anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return new InputOutcome.Uncertain(e);
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    CancellationException cancellationException = (CancellationException) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw cancellationException;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e = (Exception) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                return new InputOutcome.Uncertain(e);
            }
            inputTrack2 = (InputTrack) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CancellationException e3) {
                inputTrack = inputTrack2;
                e = e3;
                nonCancellable = NonCancellable.INSTANCE;
                anonymousClass3 = new AnonymousClass3(inputTrack, null);
                anonymousClass2.L$0 = e;
                anonymousClass2.label = 2;
                if (BuildersKt.withContext(nonCancellable, anonymousClass3, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw e;
            } catch (Exception e4) {
                inputTrack = inputTrack2;
                e = e4;
                if (!inputTrack.getMayHaveDelivered()) {
                    return new InputOutcome.NotSent(e);
                }
                anonymousClass2.L$0 = e;
                anonymousClass2.label = 3;
                if (inputTrack.release$core(anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return new InputOutcome.Uncertain(e);
            }
        }
        return new InputOutcome.Done(obj);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$input$3, reason: invalid class name */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$input$3", f = "CdpInput.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ InputTrack $t;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(InputTrack inputTrack, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$t = inputTrack;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$t, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$t.release$core(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object viewportCssWidth(InputTrack inputTrack, Continuation<? super Double> continuation) {
        C13291 c13291;
        if (continuation instanceof C13291) {
            c13291 = (C13291) continuation;
            if ((c13291.label & Integer.MIN_VALUE) != 0) {
                c13291.label -= Integer.MIN_VALUE;
            } else {
                c13291 = new C13291(continuation);
            }
        } else {
            c13291 = new C13291(continuation);
        }
        C13291 c13292 = c13291;
        Object objQuery$core$default = c13292.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13292.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQuery$core$default);
            c13292.label = 1;
            objQuery$core$default = InputTrack.query$core$default(inputTrack, "Page.getLayoutMetrics", null, c13292, 2, null);
            if (objQuery$core$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQuery$core$default);
        }
        JsonObject jsonObject = (JsonObject) objQuery$core$default;
        Double dViewportCssWidth$width = viewportCssWidth$width(jsonObject, "cssVisualViewport");
        if (dViewportCssWidth$width == null && (dViewportCssWidth$width = viewportCssWidth$width(jsonObject, "cssLayoutViewport")) == null) {
            throw new CdpException(0, "no viewport size", "Page.getLayoutMetrics", null, 8, null);
        }
        return Boxing.boxDouble(dViewportCssWidth$width.doubleValue());
    }

    private static final Double viewportCssWidth$width(JsonObject jsonObject, String str) {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        Double doubleOrNull;
        Object obj = jsonObject.get((Object) str);
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject2 == null || (jsonElement = (JsonElement) jsonObject2.get((Object) "clientWidth")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) == null || doubleOrNull.doubleValue() <= 0.0d) {
            return null;
        }
        return doubleOrNull;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object mouseClick(InputTrack inputTrack, double d, double d2, Continuation<? super Unit> continuation) {
        C13231 c13231;
        InputTrack inputTrack2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        InputTrack inputTrack3;
        double d9;
        double d10;
        long jPress;
        double d11;
        InputTrack inputTrack4;
        if (continuation instanceof C13231) {
            c13231 = (C13231) continuation;
            if ((c13231.label & Integer.MIN_VALUE) != 0) {
                c13231.label -= Integer.MIN_VALUE;
            } else {
                c13231 = new C13231(continuation);
            }
        } else {
            c13231 = new C13231(continuation);
        }
        Object obj = c13231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13231.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            inputTrack2 = inputTrack;
            c13231.L$0 = inputTrack2;
            d3 = d;
            c13231.D$0 = d3;
            c13231.D$1 = d2;
            c13231.label = 1;
            if (approach(inputTrack, d, d2, c13231) == coroutine_suspended) {
                return coroutine_suspended;
            }
            d4 = d2;
        } else {
            if (i == 1) {
                d4 = c13231.D$1;
                double d12 = c13231.D$0;
                InputTrack inputTrack5 = (InputTrack) c13231.L$0;
                ResultKt.throwOnFailure(obj);
                d3 = d12;
                inputTrack2 = inputTrack5;
            } else if (i == 2) {
                double d13 = c13231.D$1;
                double d14 = c13231.D$0;
                InputTrack inputTrack6 = (InputTrack) c13231.L$0;
                ResultKt.throwOnFailure(obj);
                d6 = d13;
                inputTrack2 = inputTrack6;
                d5 = d14;
                c13231.L$0 = inputTrack2;
                c13231.D$0 = d5;
                c13231.D$1 = d6;
                c13231.label = 3;
                d7 = d5;
                d8 = d6;
                if (inputTrack2.mouse$core("mousePressed", d5, d6, "left", 1, 1, c13231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputTrack3 = inputTrack2;
                d9 = d7;
                d10 = d8;
                jPress = inputTrack3.getPacing().press();
                c13231.L$0 = inputTrack3;
                c13231.D$0 = d9;
                c13231.D$1 = d10;
                c13231.label = 4;
                if (inputTrack3.pause$core(jPress, c13231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d11 = d10;
                inputTrack4 = inputTrack3;
                c13231.L$0 = null;
                c13231.label = 5;
                if (inputTrack4.mouse$core("mouseReleased", d9, d11, "left", 0, 1, c13231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 3) {
                d10 = c13231.D$1;
                d9 = c13231.D$0;
                inputTrack3 = (InputTrack) c13231.L$0;
                ResultKt.throwOnFailure(obj);
                jPress = inputTrack3.getPacing().press();
                c13231.L$0 = inputTrack3;
                c13231.D$0 = d9;
                c13231.D$1 = d10;
                c13231.label = 4;
                if (inputTrack3.pause$core(jPress, c13231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d11 = d10;
                inputTrack4 = inputTrack3;
                c13231.L$0 = null;
                c13231.label = 5;
                if (inputTrack4.mouse$core("mouseReleased", d9, d11, "left", 0, 1, c13231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 4) {
                d10 = c13231.D$1;
                d9 = c13231.D$0;
                inputTrack3 = (InputTrack) c13231.L$0;
                ResultKt.throwOnFailure(obj);
                d11 = d10;
                inputTrack4 = inputTrack3;
                c13231.L$0 = null;
                c13231.label = 5;
                if (inputTrack4.mouse$core("mouseReleased", d9, d11, "left", 0, 1, c13231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        long jDwell = inputTrack2.getPacing().dwell();
        c13231.L$0 = inputTrack2;
        c13231.D$0 = d3;
        c13231.D$1 = d4;
        c13231.label = 2;
        if (inputTrack2.pause$core(jDwell, c13231) == coroutine_suspended) {
            return coroutine_suspended;
        }
        d5 = d3;
        d6 = d4;
        c13231.L$0 = inputTrack2;
        c13231.D$0 = d5;
        c13231.D$1 = d6;
        c13231.label = 3;
        d7 = d5;
        d8 = d6;
        if (inputTrack2.mouse$core("mousePressed", d5, d6, "left", 1, 1, c13231) == coroutine_suspended) {
            return coroutine_suspended;
        }
        inputTrack3 = inputTrack2;
        d9 = d7;
        d10 = d8;
        jPress = inputTrack3.getPacing().press();
        c13231.L$0 = inputTrack3;
        c13231.D$0 = d9;
        c13231.D$1 = d10;
        c13231.label = 4;
        if (inputTrack3.pause$core(jPress, c13231) == coroutine_suspended) {
            return coroutine_suspended;
        }
        d11 = d10;
        inputTrack4 = inputTrack3;
        c13231.L$0 = null;
        c13231.label = 5;
        if (inputTrack4.mouse$core("mouseReleased", d9, d11, "left", 0, 1, c13231) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public static final Object mouseMove(InputTrack inputTrack, double d, double d2, Continuation<? super Unit> continuation) {
        Object objApproach = approach(inputTrack, d, d2, continuation);
        return objApproach == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objApproach : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0098  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00fe -> B:21:0x0092). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object approach(com.wangzan101.mika.core.cap.web.cdp.InputTrack r22, double r23, double r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt.approach(com.wangzan101.mika.core.cap.web.cdp.InputTrack, double, double, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:38:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0103 -> B:14:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x00c6
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object mouseWheel(com.wangzan101.mika.core.cap.web.cdp.InputTrack r18, double r19, double r21, double r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt.mouseWheel(com.wangzan101.mika.core.cap.web.cdp.InputTrack, double, double, double, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e0 A[PHI: r0 r5 r7 r8 r10 r12 r13
  0x00e0: PHI (r0v14 com.wangzan101.mika.core.cap.web.cdp.InputTrack) = (r0v16 com.wangzan101.mika.core.cap.web.cdp.InputTrack), (r0v19 com.wangzan101.mika.core.cap.web.cdp.InputTrack) binds: [B:26:0x00bd, B:15:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r5v1 boolean) = (r5v3 boolean), (r5v0 boolean) binds: [B:26:0x00bd, B:15:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r7v0 int) = (r7v2 int), (r7v4 int) binds: [B:26:0x00bd, B:15:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r8v1 double) = (r8v3 double), (r8v5 double) binds: [B:26:0x00bd, B:15:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r10v2 double) = (r10v4 double), (r10v6 double) binds: [B:26:0x00bd, B:15:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r12v1 java.util.Iterator) = (r12v3 java.util.Iterator), (r12v6 java.util.Iterator) binds: [B:26:0x00bd, B:15:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r13v0 double) = (r13v2 double), (r13v5 double) binds: [B:26:0x00bd, B:15:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00fa -> B:35:0x00fd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x00bf
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object wheelInPlace(com.wangzan101.mika.core.cap.web.cdp.InputTrack r23, double r24, double r26, double r28, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt.wheelInPlace(com.wangzan101.mika.core.cap.web.cdp.InputTrack, double, double, double, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$mouseDrag$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpInputKt$mouseDrag$2", f = "CdpInput.kt", i = {0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9}, l = {248, 251, 252, 253, 254, 257, 260, 262, 264, 266, 271, 271}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", "intercept", "n", "i", "$this$coroutineScope", "intercepted", "intercept", "n", "i", "$this$coroutineScope", "intercepted", "intercept", "$this$coroutineScope", "intercepted", McpCategory.DATA, "intercept", "$this$coroutineScope", "intercepted", McpCategory.DATA, "intercept"}, s = {"L$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class C13242 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ double $fromX;
        final /* synthetic */ double $fromY;
        final /* synthetic */ long $stepDelayMs;
        final /* synthetic */ int $steps;
        final /* synthetic */ InputTrack $this_mouseDrag;
        final /* synthetic */ double $toX;
        final /* synthetic */ double $toY;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13242(InputTrack inputTrack, double d, double d2, int i, long j, double d3, double d4, Continuation<? super C13242> continuation) {
            super(2, continuation);
            this.$this_mouseDrag = inputTrack;
            this.$fromX = d;
            this.$fromY = d2;
            this.$steps = i;
            this.$stepDelayMs = j;
            this.$toX = d3;
            this.$toY = d4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13242 c13242 = new C13242(this.$this_mouseDrag, this.$fromX, this.$fromY, this.$steps, this.$stepDelayMs, this.$toX, this.$toY, continuation);
            c13242.L$0 = obj;
            return c13242;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C13242) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:85:0x020e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:86:0x020f  */
        /* JADX WARN: Code duplicated, block: B:88:0x0213 A[Catch: all -> 0x0069, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0069, blocks: (B:22:0x0060, B:88:0x0213, B:80:0x01ed, B:77:0x01d0), top: B:187:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:96:0x0254 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:98:0x0257  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 10, insn: 0x0103: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:51:0x0102 */
        /* JADX WARN: Not initialized variable reg: 11, insn: 0x00b5: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r11 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:37:0x00b4 */
        /* JADX WARN: Not initialized variable reg: 11, insn: 0x0104: MOVE (r4 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:51:0x0102 */
        /* JADX WARN: Not initialized variable reg: 12, insn: 0x00b6: MOVE (r4 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:37:0x00b4 */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
        /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v16 */
        /* JADX WARN: Type inference failed for: r3v17, types: [boolean] */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v19, types: [boolean] */
        /* JADX WARN: Type inference failed for: r3v22 */
        /* JADX WARN: Type inference failed for: r3v23 */
        /* JADX WARN: Type inference failed for: r3v27 */
        /* JADX WARN: Type inference failed for: r3v31 */
        /* JADX WARN: Type inference failed for: r3v32 */
        /* JADX WARN: Type inference failed for: r3v33 */
        /* JADX WARN: Type inference failed for: r3v35, types: [boolean] */
        /* JADX WARN: Type inference failed for: r3v37 */
        /* JADX WARN: Type inference failed for: r3v38 */
        /* JADX WARN: Type inference failed for: r3v39 */
        /* JADX WARN: Type inference failed for: r3v40 */
        /* JADX WARN: Type inference failed for: r3v41 */
        /* JADX WARN: Type inference failed for: r3v42 */
        /* JADX WARN: Type inference failed for: r3v43 */
        /* JADX WARN: Type inference failed for: r3v44 */
        /* JADX WARN: Type inference failed for: r3v45 */
        /* JADX WARN: Type inference failed for: r3v46 */
        /* JADX WARN: Type inference failed for: r3v47 */
        /* JADX WARN: Type inference failed for: r3v48 */
        /* JADX WARN: Type inference failed for: r3v49 */
        /* JADX WARN: Type inference failed for: r3v9, types: [boolean] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v13 */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v22 */
        /* JADX WARN: Type inference failed for: r9v23 */
        /* JADX WARN: Type inference failed for: r9v25 */
        /* JADX WARN: Type inference failed for: r9v26 */
        /* JADX WARN: Type inference failed for: r9v27 */
        /* JADX WARN: Type inference failed for: r9v33 */
        /* JADX WARN: Type inference failed for: r9v34 */
        /* JADX WARN: Type inference failed for: r9v35 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0252 -> B:97:0x0255). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 1030
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt.C13242.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object mouseDrag(InputTrack inputTrack, double d, double d2, double d3, double d4, int i, long j, Continuation<? super Boolean> continuation) {
        return CoroutineScopeKt.coroutineScope(new C13242(inputTrack, d, d2, i, j, d3, d4, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:30:0x010c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x010a -> B:19:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01e4 -> B:52:0x0198). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object pressCombo(com.wangzan101.mika.core.cap.web.cdp.InputTrack r13, com.wangzan101.mika.core.screen.uistate.KeyCombo r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt.pressCombo(com.wangzan101.mika.core.cap.web.cdp.InputTrack, com.wangzan101.mika.core.screen.uistate.KeyCombo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:32:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0117  */
    /* JADX WARN: Code duplicated, block: B:37:0x0128  */
    /* JADX WARN: Code duplicated, block: B:39:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x013e -> B:26:0x00f1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0140 -> B:42:0x014a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x01c2 -> B:59:0x01c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0216 -> B:13:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object typeText(com.wangzan101.mika.core.cap.web.cdp.InputTrack r18, java.lang.String r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt.typeText(com.wangzan101.mika.core.cap.web.cdp.InputTrack, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final JsonObject callResult(JsonObject jsonObject) {
        JsonObject jsonObject2;
        Object obj = jsonObject.get("exceptionDetails");
        JsonObject jsonObject3 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject3 != null) {
            throw new CdpEvaluationException(jsonObject3);
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get("result");
        return (jsonElement == null || (jsonObject2 = JsonElementKt.getJsonObject(jsonElement)) == null) ? new JsonObject(MapsKt.emptyMap()) : jsonObject2;
    }

    /* JADX WARN: Code duplicated, block: B:285:0x05bd A[Catch: all -> 0x063c, TryCatch #18 {all -> 0x063c, blocks: (B:283:0x05b7, B:285:0x05bd, B:289:0x05cc), top: B:395:0x05b7 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:288:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:291:0x05ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:292:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:296:0x0613 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:297:0x0614  */
    /* JADX WARN: Code duplicated, block: B:300:0x0628  */
    /* JADX WARN: Code duplicated, block: B:395:0x05b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x011d: MOVE (r6 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:50:0x011c */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x011e: MOVE (r5 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:50:0x011c */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [kotlinx.serialization.json.JsonObject] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v102 */
    /* JADX WARN: Type inference failed for: r1v103 */
    /* JADX WARN: Type inference failed for: r1v104 */
    /* JADX WARN: Type inference failed for: r1v105 */
    /* JADX WARN: Type inference failed for: r1v106 */
    /* JADX WARN: Type inference failed for: r1v107 */
    /* JADX WARN: Type inference failed for: r1v108 */
    /* JADX WARN: Type inference failed for: r1v109 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117 */
    /* JADX WARN: Type inference failed for: r1v118 */
    /* JADX WARN: Type inference failed for: r1v119 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v120 */
    /* JADX WARN: Type inference failed for: r1v121 */
    /* JADX WARN: Type inference failed for: r1v122 */
    /* JADX WARN: Type inference failed for: r1v123 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r1v91 */
    /* JADX WARN: Type inference failed for: r1v92 */
    /* JADX WARN: Type inference failed for: r1v93 */
    /* JADX WARN: Type inference failed for: r1v94 */
    /* JADX WARN: Type inference failed for: r1v95 */
    /* JADX WARN: Type inference failed for: r1v96 */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r1v99 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:297:0x0614 -> B:390:0x0620). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object selectOptionAt(com.wangzan101.mika.core.cap.web.cdp.InputTrack r23, double r24, double r26, java.lang.String r28, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.cap.web.cdp.SelectOutcome> r29) {
        /*
            Method dump skipped, instruction units count: 2022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.cdp.CdpInputKt.selectOptionAt(com.wangzan101.mika.core.cap.web.cdp.InputTrack, double, double, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object selectOptionAt$current(InputTrack inputTrack, String str, int i, Continuation<? super Integer> continuation) {
        CdpInputKt$selectOptionAt$current$1 cdpInputKt$selectOptionAt$current$1;
        Integer intOrNull;
        if (continuation instanceof CdpInputKt$selectOptionAt$current$1) {
            cdpInputKt$selectOptionAt$current$1 = (CdpInputKt$selectOptionAt$current$1) continuation;
            if ((cdpInputKt$selectOptionAt$current$1.label & Integer.MIN_VALUE) != 0) {
                cdpInputKt$selectOptionAt$current$1.label -= Integer.MIN_VALUE;
            } else {
                cdpInputKt$selectOptionAt$current$1 = new CdpInputKt$selectOptionAt$current$1(continuation);
            }
        } else {
            cdpInputKt$selectOptionAt$current$1 = new CdpInputKt$selectOptionAt$current$1(continuation);
        }
        Object objQuery$core = cdpInputKt$selectOptionAt$current$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cdpInputKt$selectOptionAt$current$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objQuery$core);
            JsonObject jsonObjectCallParams = callParams(str, SELECT_INDEX, CollectionsKt.listOf(Boxing.boxInt(i)), true);
            cdpInputKt$selectOptionAt$current$1.label = 1;
            objQuery$core = inputTrack.query$core("Runtime.callFunctionOn", jsonObjectCallParams, cdpInputKt$selectOptionAt$current$1);
            if (objQuery$core == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQuery$core);
        }
        Object obj = callResult((JsonObject) objQuery$core).get((Object) "value");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        return Boxing.boxInt((jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) ? -1 : intOrNull.intValue());
    }

    public static final Object insertText(InputTrack inputTrack, String str, Continuation<? super Unit> continuation) throws CdpConnectionClosedException {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", str);
        Unit unit = Unit.INSTANCE;
        Object objEffect$core = inputTrack.effect$core("Input.insertText", jsonObjectBuilder.build(), continuation);
        return objEffect$core == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEffect$core : Unit.INSTANCE;
    }

    private static final JsonObject callParams(String str, String str2, List<Integer> list, boolean z) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "objectId", str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "functionDeclaration", str2);
        JsonElementBuildersKt.put(jsonObjectBuilder, "returnByValue", Boolean.valueOf(z));
        if (!list.isEmpty()) {
            JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "value", Integer.valueOf(iIntValue));
                jsonArrayBuilder.add(jsonObjectBuilder2.build());
            }
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder.put("arguments", jsonArrayBuilder.build());
        }
        return jsonObjectBuilder.build();
    }
}
