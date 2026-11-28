package com.wangzan101.mika.cap.web;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.Log;
import android.webkit.WebView;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.core.cap.web.ElementFusion;
import com.wangzan101.mika.core.cap.web.ElementProbe;
import com.wangzan101.mika.core.cap.web.PageTree;
import com.wangzan101.mika.core.cap.web.WebPortKt;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.cap.web.cdp.CdpSession;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.ElementLocator;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.WebInfo;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: WebSnapshotOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a6\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0080@¢\u0006\u0002\u0010\f\u001aV\u0010\r\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0080@¢\u0006\u0002\u0010\u0018\u001a*\u0010\u0019\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0080@¢\u0006\u0002\u0010\u001c\u001a\u0016\u0010\u001d\u001a\u00020\u0013*\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000\u001a \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\u00020\u00022\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001fH\u0000\u001a\u0014\u0010#\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u001c\u0010$\u001a\u0004\u0018\u00010%*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010&\u001a\u001a\u0010'\u001a\u00020(*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010&\u001a\u001a\u0010)\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010&¨\u0006*"}, d2 = {"ready", "Lcom/wangzan101/mika/cap/web/WebScreen$Ready;", "Lcom/wangzan101/mika/cap/web/WebScreen;", "read", "Lcom/wangzan101/mika/cap/web/WebScreen$Snap;", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "key", "", "id", "fuse", "", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fused", "s", "Lcom/wangzan101/mika/cap/web/PageScript;", "session", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "scale", "", "mut", "", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Lcom/wangzan101/mika/cap/web/PageScript;Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;DJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dialogSnap", "d", "Lcom/wangzan101/mika/core/screen/uistate/PageDialog;", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/uistate/PageDialog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emptySnapshot", "locators", "", "Lcom/wangzan101/mika/core/screen/uistate/ElementLocator;", "elements", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "borrowed", "viewFrame", "Landroid/graphics/Bitmap;", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unzoom", "", "pinched", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebSnapshotOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebSnapshotOpsKt$dialogSnap$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebSnapshotOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebSnapshotOpsKt", f = "WebSnapshotOps.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {TarConstants.SPARSELEN_GNU, 97, TaskService.REQUEST_CLOSE_KEPT}, m = "dialogSnap", n = {"$this$dialogSnap", "tab", "id", "d", "$this$dialogSnap", "tab", "id", "d", "u", "tab", "id", "d"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSnapshotOpsKt.dialogSnap(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebSnapshotOpsKt$fused$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebSnapshotOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebSnapshotOpsKt", f = "WebSnapshotOps.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {73, 86}, m = "fused", n = {"$this$fused", "tab", "s", "key", "id", "snapshot", "scale", "mut", "$this$fused", "tab", "key", "id", "snapshot", "outcome", "r", "scale", "mut"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "D$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "D$0", "J$0"})
    static final class C11331 extends ContinuationImpl {
        double D$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C11331(Continuation<? super C11331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSnapshotOpsKt.fused(null, null, null, null, null, null, null, 0.0d, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebSnapshotOpsKt$pinched$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebSnapshotOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebSnapshotOpsKt", f = "WebSnapshotOps.kt", i = {}, l = {TarConstants.CHKSUM_OFFSET}, m = "pinched", n = {}, s = {})
    static final class C11341 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11341(Continuation<? super C11341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSnapshotOpsKt.pinched(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebSnapshotOpsKt$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebSnapshotOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebSnapshotOpsKt", f = "WebSnapshotOps.kt", i = {1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7}, l = {48, 50, 51, BuildConfig.VERSION_CODE, 53, 54, 58, 66}, m = "read", n = {"$this$read", "tab", "key", "id", "s", "fuse", "$this$read", "tab", "key", "id", "s", "urlBefore", "fuse", "$this$read", "tab", "key", "id", "s", "urlBefore", "fuse", "mutBefore", "$this$read", "tab", "key", "id", "s", "urlBefore", "json", "fuse", "mutBefore", "$this$read", "tab", "key", "id", "s", "urlBefore", "json", "fuse", "mutBefore", "w", "h", "$this$read", "tab", "key", "id", "s", "urlBefore", "json", "urlAfter", "vw", "fuse", "mutBefore", "w", "h", "mut", "$this$read", "tab", "key", "id", "snapshot", "mut", "scale"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "J$0", "I$0", "I$1", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "D$0"})
    static final class C11351 extends ContinuationImpl {
        double D$0;
        int I$0;
        int I$1;
        long J$0;
        long J$1;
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

        C11351(Continuation<? super C11351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSnapshotOpsKt.read(null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebSnapshotOpsKt$unzoom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebSnapshotOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebSnapshotOpsKt", f = "WebSnapshotOps.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3}, l = {138, DrawerStylesKt.MENU_OUT_MS, 141, 142}, m = "unzoom", n = {"$this$unzoom", "tab", "$this$unzoom", "tab", "$this$unzoom", "tab", "more", "$this$unzoom", "tab"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "Z$0", "L$0", "L$1"})
    static final class C11361 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11361(Continuation<? super C11361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSnapshotOpsKt.unzoom(null, null, this);
        }
    }

    public static final WebScreen.Ready ready(WebScreen webScreen) {
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        WebTab webTabInvoke = webScreen.getCurrentTab$app_release().invoke();
        String str = WebScreen.TAB_CRASHED;
        if (webTabInvoke == null) {
            if (WebDevtoolsOpsKt.crashedTab(webScreen) == null) {
                str = "no_tab_open";
            }
            return new WebScreen.Ready.Fail(new ActionResult.Failed(str, null, 2, null));
        }
        if (webTabInvoke.getCrashed()) {
            return new WebScreen.Ready.Fail(new ActionResult.Failed(WebScreen.TAB_CRASHED, null, 2, null));
        }
        WebTabPool pool = webScreen.getPool();
        if (pool == null || !pool.isLocked(webTabInvoke.getId())) {
            return webTabInvoke.getDialogs().getCurrent() != null ? new WebScreen.Ready.Fail(new ActionResult.Failed(WebPortKt.DIALOG_OPEN, null, 2, null)) : new WebScreen.Ready.Tab(webTabInvoke);
        }
        return new WebScreen.Ready.Fail(new ActionResult.Failed(WebScreen.HANDED_OVER, null, 2, null));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0373  */
    /* JADX WARN: Code duplicated, block: B:106:0x037c  */
    /* JADX WARN: Code duplicated, block: B:109:0x039e  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:112:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:115:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:117:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:119:0x03fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:123:0x040f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x0410  */
    /* JADX WARN: Code duplicated, block: B:125:0x041b  */
    /* JADX WARN: Code duplicated, block: B:31:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:35:0x01f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x021c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x021d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0259 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x025a  */
    /* JADX WARN: Code duplicated, block: B:50:0x027a A[Catch: all -> 0x0283, TryCatch #0 {all -> 0x0283, blocks: (B:48:0x0276, B:50:0x027a, B:52:0x027e), top: B:128:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x027d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0298  */
    /* JADX WARN: Code duplicated, block: B:64:0x029d  */
    /* JADX WARN: Code duplicated, block: B:65:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:68:0x02af  */
    /* JADX WARN: Code duplicated, block: B:69:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:74:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x02da  */
    /* JADX WARN: Code duplicated, block: B:88:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x0326 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x0327  */
    /* JADX WARN: Code duplicated, block: B:98:0x0362  */
    /* JADX WARN: Code duplicated, block: B:99:0x036b  */
    public static final Object read(WebScreen webScreen, WebTab webTab, String str, String str2, boolean z, Continuation<? super WebScreen.Snap> continuation) {
        C11351 c11351;
        PageScript pageScriptScript$app_release;
        String str3;
        boolean z2;
        Object objUrl$app_release;
        String str4;
        Object objMutationCount;
        WebScreen webScreen2;
        boolean z3;
        String str5;
        WebTab webTab2;
        String str6;
        String str7;
        PageScript pageScript;
        long jLongValue;
        Object objTree;
        boolean z4;
        WebScreen webScreen3;
        WebTab webTab3;
        String str8;
        String str9;
        String str10;
        long j;
        String str11;
        Object objViewSize;
        WebScreen webScreen4;
        String str12;
        PageScript pageScript2;
        String str13;
        WebTab webTab4;
        String str14;
        int iIntValue;
        int iIntValue2;
        Object objUrl$app_release2;
        String str15;
        PageScript pageScript3;
        boolean z5;
        int i;
        WebScreen webScreen5;
        WebTab webTab5;
        String str16;
        int i2;
        long j2;
        String str17;
        Object obj;
        Object objM9749constructorimpl;
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        long jLongValue2;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive2;
        Double doubleOrNull;
        String str18;
        int i3;
        Double d;
        int i4;
        Object objTitle$app_release;
        Object obj2;
        String str19;
        String str20;
        String str21;
        int i5;
        int i6;
        long j3;
        PageScript pageScript4;
        String str22;
        WebScreen webScreen6;
        long j4;
        Long longOrNull;
        JsonElement toJsonElement;
        JsonObject jsonObject2;
        String strHost;
        boolean z6;
        ScreenSnapshot screenSnapshotCopy;
        double dDoubleValue;
        CdpSession cdpSessionSession;
        ScreenSnapshot screenSnapshot;
        double d2;
        String str23;
        WebTab webTab6;
        long j5;
        double d3;
        String str24;
        WebTab webTab7;
        long j6;
        Object objFused;
        String str25;
        ScreenSnapshot screenSnapshot2;
        String str26;
        WebTab webTab8;
        long j7;
        WebScreen webScreen7;
        double d4;
        WebScreen.Snap snap;
        WebScreen webScreen8 = webScreen;
        WebTab webTab9 = webTab;
        String str27 = str2;
        if (continuation instanceof C11351) {
            c11351 = (C11351) continuation;
            if ((c11351.label & Integer.MIN_VALUE) != 0) {
                c11351.label -= Integer.MIN_VALUE;
            } else {
                c11351 = new C11351(continuation);
            }
        } else {
            c11351 = new C11351(continuation);
        }
        Object objDialogSnap = c11351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11351.label) {
            case 0:
                ResultKt.throwOnFailure(objDialogSnap);
                PageDialog current = webTab.getDialogs().getCurrent();
                if (current != null) {
                    c11351.label = 1;
                    objDialogSnap = dialogSnap(webScreen8, webTab9, str27, current, c11351);
                    return objDialogSnap == coroutine_suspended ? coroutine_suspended : objDialogSnap;
                }
                pageScriptScript$app_release = webScreen.script$app_release(webTab);
                c11351.L$0 = webScreen8;
                c11351.L$1 = webTab9;
                str3 = str;
                c11351.L$2 = str3;
                c11351.L$3 = str27;
                c11351.L$4 = pageScriptScript$app_release;
                z2 = z;
                c11351.Z$0 = z2;
                c11351.label = 2;
                objUrl$app_release = webScreen8.url$app_release(webTab9, c11351);
                if (objUrl$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str4 = (String) objUrl$app_release;
                c11351.L$0 = webScreen8;
                c11351.L$1 = webTab9;
                c11351.L$2 = str3;
                c11351.L$3 = str27;
                c11351.L$4 = pageScriptScript$app_release;
                c11351.L$5 = str4;
                c11351.Z$0 = z2;
                c11351.label = 3;
                objMutationCount = pageScriptScript$app_release.mutationCount(c11351);
                if (objMutationCount == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webScreen2 = webScreen8;
                z3 = z2;
                str5 = str27;
                webTab2 = webTab9;
                str6 = str4;
                str7 = str3;
                pageScript = pageScriptScript$app_release;
                objDialogSnap = objMutationCount;
                jLongValue = ((Number) objDialogSnap).longValue();
                c11351.L$0 = webScreen2;
                c11351.L$1 = webTab2;
                c11351.L$2 = str7;
                c11351.L$3 = str5;
                c11351.L$4 = pageScript;
                c11351.L$5 = str6;
                c11351.Z$0 = z3;
                c11351.J$0 = jLongValue;
                c11351.label = 4;
                objTree = pageScript.tree(str7, c11351);
                if (objTree == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z4 = z3;
                objDialogSnap = objTree;
                webScreen3 = webScreen2;
                webTab3 = webTab2;
                str8 = str7;
                str9 = str5;
                str10 = str6;
                j = jLongValue;
                str11 = (String) objDialogSnap;
                c11351.L$0 = webScreen3;
                c11351.L$1 = webTab3;
                c11351.L$2 = str8;
                c11351.L$3 = str9;
                c11351.L$4 = pageScript;
                c11351.L$5 = str10;
                c11351.L$6 = str11;
                c11351.Z$0 = z4;
                c11351.J$0 = j;
                c11351.label = 5;
                objViewSize = WebDevtoolsOpsKt.viewSize(webScreen3, webTab3, c11351);
                if (objViewSize == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webScreen4 = webScreen3;
                str12 = str8;
                pageScript2 = pageScript;
                str13 = str11;
                objDialogSnap = objViewSize;
                webTab4 = webTab3;
                str14 = str9;
                Pair pair = (Pair) objDialogSnap;
                iIntValue = ((Number) pair.component1()).intValue();
                iIntValue2 = ((Number) pair.component2()).intValue();
                c11351.L$0 = webScreen4;
                c11351.L$1 = webTab4;
                c11351.L$2 = str12;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript2;
                c11351.L$5 = str10;
                c11351.L$6 = str13;
                c11351.Z$0 = z4;
                c11351.J$0 = j;
                c11351.I$0 = iIntValue;
                c11351.I$1 = iIntValue2;
                c11351.label = 6;
                objUrl$app_release2 = webScreen4.url$app_release(webTab4, c11351);
                if (objUrl$app_release2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str15 = str13;
                pageScript3 = pageScript2;
                String str28 = str12;
                z5 = z4;
                i = iIntValue2;
                objDialogSnap = objUrl$app_release2;
                webScreen5 = webScreen4;
                webTab5 = webTab4;
                str16 = str28;
                i2 = iIntValue;
                j2 = j;
                str17 = (String) objDialogSnap;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    toJsonElement = Json.INSTANCE.parseToJsonElement(str15);
                    obj = coroutine_suspended;
                    try {
                        if (toJsonElement instanceof JsonObject) {
                            jsonObject2 = (JsonObject) toJsonElement;
                        } else {
                            jsonObject2 = null;
                        }
                        objM9749constructorimpl = Result.m9749constructorimpl(jsonObject2);
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    obj = coroutine_suspended;
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject != null) {
                    jsonElement = (JsonElement) jsonObject.get((Object) "mut");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) jsonElement;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) {
                    jLongValue2 = j2;
                } else {
                    jLongValue2 = longOrNull.longValue();
                }
                if (jsonObject != null) {
                    jsonElement2 = (JsonElement) jsonObject.get((Object) "vw");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonPrimitive) {
                    jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                } else {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive2)) == null || doubleOrNull.doubleValue() <= 0.0d) {
                    doubleOrNull = null;
                }
                if (str17 == null) {
                    str18 = "";
                } else {
                    str18 = str17;
                }
                c11351.L$0 = webScreen5;
                c11351.L$1 = webTab5;
                c11351.L$2 = str16;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript3;
                c11351.L$5 = str10;
                c11351.L$6 = str15;
                c11351.L$7 = str17;
                c11351.L$8 = doubleOrNull;
                c11351.L$9 = str18;
                c11351.Z$0 = z5;
                c11351.J$0 = j2;
                c11351.I$0 = i2;
                i3 = i;
                c11351.I$1 = i3;
                d = doubleOrNull;
                i4 = i2;
                c11351.J$1 = jLongValue2;
                c11351.label = 7;
                objTitle$app_release = webScreen5.title$app_release(webTab5, c11351);
                obj2 = obj;
                if (objTitle$app_release == obj2) {
                    return obj2;
                }
                str19 = str18;
                str20 = str15;
                str21 = str14;
                i5 = i3;
                i6 = i4;
                j3 = j2;
                pageScript4 = pageScript3;
                str22 = str17;
                objDialogSnap = objTitle$app_release;
                webScreen6 = webScreen5;
                j4 = jLongValue2;
                ScreenSnapshot screenSnapshot3 = PageTree.INSTANCE.parse(str20, i6, i5, str21, new WebInfo(str19, (String) objDialogSnap, webTab5.getId(), webTab5.getHttpErrorStatus(), false, 0, null, 112, null));
                if (str22 != null) {
                    strHost = WebUrlPolicy.INSTANCE.host(str22);
                } else {
                    strHost = null;
                }
                if (Intrinsics.areEqual(str10, str22) || j4 != j3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                screenSnapshotCopy = screenSnapshot3.copy((7161 & 1) != 0 ? screenSnapshot3.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot3.packageName : strHost, (7161 & 4) != 0 ? screenSnapshot3.elements : null, (7161 & 8) != 0 ? screenSnapshot3.width : 0, (7161 & 16) != 0 ? screenSnapshot3.height : 0, (7161 & 32) != 0 ? screenSnapshot3.changedDuringRead : z6, (7161 & 64) != 0 ? screenSnapshot3.protected : false, (7161 & 128) != 0 ? screenSnapshot3.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot3.web : null, (7161 & 512) != 0 ? screenSnapshot3.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot3.windows : null, (7161 & 2048) != 0 ? screenSnapshot3.opened : null, (7161 & 4096) != 0 ? screenSnapshot3.captureError : null);
                if (d != null) {
                    dDoubleValue = ((double) i6) / d.doubleValue();
                } else {
                    dDoubleValue = 1.0d;
                }
                if (z5 || screenSnapshotCopy.getElements().isEmpty()) {
                    cdpSessionSession = null;
                } else {
                    cdpSessionSession = webTab5.getDevtools().session(webTab5);
                }
                if (cdpSessionSession != null) {
                    Intrinsics.checkNotNull(pageScript4);
                    c11351.L$0 = webScreen6;
                    c11351.L$1 = webTab5;
                    c11351.L$2 = str16;
                    c11351.L$3 = str21;
                    c11351.L$4 = screenSnapshotCopy;
                    c11351.L$5 = null;
                    c11351.L$6 = null;
                    c11351.L$7 = null;
                    c11351.L$8 = null;
                    c11351.L$9 = null;
                    c11351.J$0 = j4;
                    c11351.D$0 = dDoubleValue;
                    c11351.label = 8;
                    d3 = dDoubleValue;
                    str24 = str16;
                    webTab7 = webTab5;
                    j6 = j4;
                    objFused = fused(webScreen6, webTab5, pageScript4, cdpSessionSession, str16, str21, screenSnapshotCopy, d3, j4, c11351);
                    if (objFused == obj2) {
                        return obj2;
                    }
                    str25 = str21;
                    screenSnapshot2 = screenSnapshotCopy;
                    objDialogSnap = objFused;
                    str26 = str24;
                    webTab8 = webTab7;
                    j7 = j6;
                    webScreen7 = webScreen6;
                    d4 = d3;
                    snap = (WebScreen.Snap) objDialogSnap;
                    if (snap != null) {
                        return snap;
                    }
                    webTab6 = webTab8;
                    j5 = j7;
                    screenSnapshot = screenSnapshot2;
                    str21 = str25;
                    double d5 = d4;
                    webScreen6 = webScreen7;
                    str23 = str26;
                    d2 = d5;
                } else {
                    screenSnapshot = screenSnapshotCopy;
                    d2 = dDoubleValue;
                    str23 = str16;
                    webTab6 = webTab5;
                    j5 = j4;
                }
                return new WebScreen.Snap(str21, webTab6, str23, screenSnapshot, locators(webScreen6, screenSnapshot.getElements()), d2, j5, null, null, null, 896, null);
            case 1:
                ResultKt.throwOnFailure(objDialogSnap);
            case 2:
                boolean z7 = c11351.Z$0;
                PageScript pageScript5 = (PageScript) c11351.L$4;
                str27 = (String) c11351.L$3;
                String str29 = (String) c11351.L$2;
                WebTab webTab10 = (WebTab) c11351.L$1;
                WebScreen webScreen9 = (WebScreen) c11351.L$0;
                ResultKt.throwOnFailure(objDialogSnap);
                objUrl$app_release = objDialogSnap;
                pageScriptScript$app_release = pageScript5;
                webTab9 = webTab10;
                str3 = str29;
                z2 = z7;
                webScreen8 = webScreen9;
                str4 = (String) objUrl$app_release;
                c11351.L$0 = webScreen8;
                c11351.L$1 = webTab9;
                c11351.L$2 = str3;
                c11351.L$3 = str27;
                c11351.L$4 = pageScriptScript$app_release;
                c11351.L$5 = str4;
                c11351.Z$0 = z2;
                c11351.label = 3;
                objMutationCount = pageScriptScript$app_release.mutationCount(c11351);
                if (objMutationCount == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webScreen2 = webScreen8;
                z3 = z2;
                str5 = str27;
                webTab2 = webTab9;
                str6 = str4;
                str7 = str3;
                pageScript = pageScriptScript$app_release;
                objDialogSnap = objMutationCount;
                jLongValue = ((Number) objDialogSnap).longValue();
                c11351.L$0 = webScreen2;
                c11351.L$1 = webTab2;
                c11351.L$2 = str7;
                c11351.L$3 = str5;
                c11351.L$4 = pageScript;
                c11351.L$5 = str6;
                c11351.Z$0 = z3;
                c11351.J$0 = jLongValue;
                c11351.label = 4;
                objTree = pageScript.tree(str7, c11351);
                if (objTree == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z4 = z3;
                objDialogSnap = objTree;
                webScreen3 = webScreen2;
                webTab3 = webTab2;
                str8 = str7;
                str9 = str5;
                str10 = str6;
                j = jLongValue;
                str11 = (String) objDialogSnap;
                c11351.L$0 = webScreen3;
                c11351.L$1 = webTab3;
                c11351.L$2 = str8;
                c11351.L$3 = str9;
                c11351.L$4 = pageScript;
                c11351.L$5 = str10;
                c11351.L$6 = str11;
                c11351.Z$0 = z4;
                c11351.J$0 = j;
                c11351.label = 5;
                objViewSize = WebDevtoolsOpsKt.viewSize(webScreen3, webTab3, c11351);
                if (objViewSize == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webScreen4 = webScreen3;
                str12 = str8;
                pageScript2 = pageScript;
                str13 = str11;
                objDialogSnap = objViewSize;
                webTab4 = webTab3;
                str14 = str9;
                Pair pair2 = (Pair) objDialogSnap;
                iIntValue = ((Number) pair2.component1()).intValue();
                iIntValue2 = ((Number) pair2.component2()).intValue();
                c11351.L$0 = webScreen4;
                c11351.L$1 = webTab4;
                c11351.L$2 = str12;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript2;
                c11351.L$5 = str10;
                c11351.L$6 = str13;
                c11351.Z$0 = z4;
                c11351.J$0 = j;
                c11351.I$0 = iIntValue;
                c11351.I$1 = iIntValue2;
                c11351.label = 6;
                objUrl$app_release2 = webScreen4.url$app_release(webTab4, c11351);
                if (objUrl$app_release2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str15 = str13;
                pageScript3 = pageScript2;
                String str210 = str12;
                z5 = z4;
                i = iIntValue2;
                objDialogSnap = objUrl$app_release2;
                webScreen5 = webScreen4;
                webTab5 = webTab4;
                str16 = str210;
                i2 = iIntValue;
                j2 = j;
                str17 = (String) objDialogSnap;
                Result.Companion companion3 = Result.INSTANCE;
                toJsonElement = Json.INSTANCE.parseToJsonElement(str15);
                obj = coroutine_suspended;
                if (toJsonElement instanceof JsonObject) {
                    jsonObject2 = (JsonObject) toJsonElement;
                } else {
                    jsonObject2 = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(jsonObject2);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject != null) {
                    jsonElement = (JsonElement) jsonObject.get((Object) "mut");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) jsonElement;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    jLongValue2 = j2;
                } else {
                    jLongValue2 = j2;
                }
                if (jsonObject != null) {
                    jsonElement2 = (JsonElement) jsonObject.get((Object) "vw");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonPrimitive) {
                    jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                } else {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    doubleOrNull = null;
                } else {
                    doubleOrNull = null;
                }
                if (str17 == null) {
                    str18 = "";
                } else {
                    str18 = str17;
                }
                c11351.L$0 = webScreen5;
                c11351.L$1 = webTab5;
                c11351.L$2 = str16;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript3;
                c11351.L$5 = str10;
                c11351.L$6 = str15;
                c11351.L$7 = str17;
                c11351.L$8 = doubleOrNull;
                c11351.L$9 = str18;
                c11351.Z$0 = z5;
                c11351.J$0 = j2;
                c11351.I$0 = i2;
                i3 = i;
                c11351.I$1 = i3;
                d = doubleOrNull;
                i4 = i2;
                c11351.J$1 = jLongValue2;
                c11351.label = 7;
                objTitle$app_release = webScreen5.title$app_release(webTab5, c11351);
                obj2 = obj;
                if (objTitle$app_release == obj2) {
                    return obj2;
                }
                str19 = str18;
                str20 = str15;
                str21 = str14;
                i5 = i3;
                i6 = i4;
                j3 = j2;
                pageScript4 = pageScript3;
                str22 = str17;
                objDialogSnap = objTitle$app_release;
                webScreen6 = webScreen5;
                j4 = jLongValue2;
                ScreenSnapshot screenSnapshot4 = PageTree.INSTANCE.parse(str20, i6, i5, str21, new WebInfo(str19, (String) objDialogSnap, webTab5.getId(), webTab5.getHttpErrorStatus(), false, 0, null, 112, null));
                if (str22 != null) {
                    strHost = WebUrlPolicy.INSTANCE.host(str22);
                } else {
                    strHost = null;
                }
                if (Intrinsics.areEqual(str10, str22)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                screenSnapshotCopy = screenSnapshot4.copy((7161 & 1) != 0 ? screenSnapshot4.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot4.packageName : strHost, (7161 & 4) != 0 ? screenSnapshot4.elements : null, (7161 & 8) != 0 ? screenSnapshot4.width : 0, (7161 & 16) != 0 ? screenSnapshot4.height : 0, (7161 & 32) != 0 ? screenSnapshot4.changedDuringRead : z6, (7161 & 64) != 0 ? screenSnapshot4.protected : false, (7161 & 128) != 0 ? screenSnapshot4.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot4.web : null, (7161 & 512) != 0 ? screenSnapshot4.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot4.windows : null, (7161 & 2048) != 0 ? screenSnapshot4.opened : null, (7161 & 4096) != 0 ? screenSnapshot4.captureError : null);
                if (d != null) {
                    dDoubleValue = ((double) i6) / d.doubleValue();
                } else {
                    dDoubleValue = 1.0d;
                }
                if (z5) {
                    cdpSessionSession = null;
                } else {
                    cdpSessionSession = null;
                }
                if (cdpSessionSession != null) {
                    Intrinsics.checkNotNull(pageScript4);
                    c11351.L$0 = webScreen6;
                    c11351.L$1 = webTab5;
                    c11351.L$2 = str16;
                    c11351.L$3 = str21;
                    c11351.L$4 = screenSnapshotCopy;
                    c11351.L$5 = null;
                    c11351.L$6 = null;
                    c11351.L$7 = null;
                    c11351.L$8 = null;
                    c11351.L$9 = null;
                    c11351.J$0 = j4;
                    c11351.D$0 = dDoubleValue;
                    c11351.label = 8;
                    d3 = dDoubleValue;
                    str24 = str16;
                    webTab7 = webTab5;
                    j6 = j4;
                    objFused = fused(webScreen6, webTab5, pageScript4, cdpSessionSession, str16, str21, screenSnapshotCopy, d3, j4, c11351);
                    if (objFused == obj2) {
                        return obj2;
                    }
                    str25 = str21;
                    screenSnapshot2 = screenSnapshotCopy;
                    objDialogSnap = objFused;
                    str26 = str24;
                    webTab8 = webTab7;
                    j7 = j6;
                    webScreen7 = webScreen6;
                    d4 = d3;
                    snap = (WebScreen.Snap) objDialogSnap;
                    if (snap != null) {
                        return snap;
                    }
                    webTab6 = webTab8;
                    j5 = j7;
                    screenSnapshot = screenSnapshot2;
                    str21 = str25;
                    double d6 = d4;
                    webScreen6 = webScreen7;
                    str23 = str26;
                    d2 = d6;
                } else {
                    screenSnapshot = screenSnapshotCopy;
                    d2 = dDoubleValue;
                    str23 = str16;
                    webTab6 = webTab5;
                    j5 = j4;
                }
                return new WebScreen.Snap(str21, webTab6, str23, screenSnapshot, locators(webScreen6, screenSnapshot.getElements()), d2, j5, null, null, null, 896, null);
            case 3:
                z3 = c11351.Z$0;
                str6 = (String) c11351.L$5;
                PageScript pageScript6 = (PageScript) c11351.L$4;
                String str30 = (String) c11351.L$3;
                String str31 = (String) c11351.L$2;
                WebTab webTab11 = (WebTab) c11351.L$1;
                WebScreen webScreen10 = (WebScreen) c11351.L$0;
                ResultKt.throwOnFailure(objDialogSnap);
                webTab2 = webTab11;
                webScreen2 = webScreen10;
                str5 = str30;
                str7 = str31;
                pageScript = pageScript6;
                jLongValue = ((Number) objDialogSnap).longValue();
                c11351.L$0 = webScreen2;
                c11351.L$1 = webTab2;
                c11351.L$2 = str7;
                c11351.L$3 = str5;
                c11351.L$4 = pageScript;
                c11351.L$5 = str6;
                c11351.Z$0 = z3;
                c11351.J$0 = jLongValue;
                c11351.label = 4;
                objTree = pageScript.tree(str7, c11351);
                if (objTree == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z4 = z3;
                objDialogSnap = objTree;
                webScreen3 = webScreen2;
                webTab3 = webTab2;
                str8 = str7;
                str9 = str5;
                str10 = str6;
                j = jLongValue;
                str11 = (String) objDialogSnap;
                c11351.L$0 = webScreen3;
                c11351.L$1 = webTab3;
                c11351.L$2 = str8;
                c11351.L$3 = str9;
                c11351.L$4 = pageScript;
                c11351.L$5 = str10;
                c11351.L$6 = str11;
                c11351.Z$0 = z4;
                c11351.J$0 = j;
                c11351.label = 5;
                objViewSize = WebDevtoolsOpsKt.viewSize(webScreen3, webTab3, c11351);
                if (objViewSize == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webScreen4 = webScreen3;
                str12 = str8;
                pageScript2 = pageScript;
                str13 = str11;
                objDialogSnap = objViewSize;
                webTab4 = webTab3;
                str14 = str9;
                Pair pair3 = (Pair) objDialogSnap;
                iIntValue = ((Number) pair3.component1()).intValue();
                iIntValue2 = ((Number) pair3.component2()).intValue();
                c11351.L$0 = webScreen4;
                c11351.L$1 = webTab4;
                c11351.L$2 = str12;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript2;
                c11351.L$5 = str10;
                c11351.L$6 = str13;
                c11351.Z$0 = z4;
                c11351.J$0 = j;
                c11351.I$0 = iIntValue;
                c11351.I$1 = iIntValue2;
                c11351.label = 6;
                objUrl$app_release2 = webScreen4.url$app_release(webTab4, c11351);
                if (objUrl$app_release2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str15 = str13;
                pageScript3 = pageScript2;
                String str211 = str12;
                z5 = z4;
                i = iIntValue2;
                objDialogSnap = objUrl$app_release2;
                webScreen5 = webScreen4;
                webTab5 = webTab4;
                str16 = str211;
                i2 = iIntValue;
                j2 = j;
                str17 = (String) objDialogSnap;
                Result.Companion companion4 = Result.INSTANCE;
                toJsonElement = Json.INSTANCE.parseToJsonElement(str15);
                obj = coroutine_suspended;
                if (toJsonElement instanceof JsonObject) {
                    jsonObject2 = (JsonObject) toJsonElement;
                } else {
                    jsonObject2 = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(jsonObject2);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject != null) {
                    jsonElement = (JsonElement) jsonObject.get((Object) "mut");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) jsonElement;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    jLongValue2 = j2;
                } else {
                    jLongValue2 = j2;
                }
                if (jsonObject != null) {
                    jsonElement2 = (JsonElement) jsonObject.get((Object) "vw");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonPrimitive) {
                    jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                } else {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    doubleOrNull = null;
                } else {
                    doubleOrNull = null;
                }
                if (str17 == null) {
                    str18 = "";
                } else {
                    str18 = str17;
                }
                c11351.L$0 = webScreen5;
                c11351.L$1 = webTab5;
                c11351.L$2 = str16;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript3;
                c11351.L$5 = str10;
                c11351.L$6 = str15;
                c11351.L$7 = str17;
                c11351.L$8 = doubleOrNull;
                c11351.L$9 = str18;
                c11351.Z$0 = z5;
                c11351.J$0 = j2;
                c11351.I$0 = i2;
                i3 = i;
                c11351.I$1 = i3;
                d = doubleOrNull;
                i4 = i2;
                c11351.J$1 = jLongValue2;
                c11351.label = 7;
                objTitle$app_release = webScreen5.title$app_release(webTab5, c11351);
                obj2 = obj;
                if (objTitle$app_release == obj2) {
                    return obj2;
                }
                str19 = str18;
                str20 = str15;
                str21 = str14;
                i5 = i3;
                i6 = i4;
                j3 = j2;
                pageScript4 = pageScript3;
                str22 = str17;
                objDialogSnap = objTitle$app_release;
                webScreen6 = webScreen5;
                j4 = jLongValue2;
                ScreenSnapshot screenSnapshot5 = PageTree.INSTANCE.parse(str20, i6, i5, str21, new WebInfo(str19, (String) objDialogSnap, webTab5.getId(), webTab5.getHttpErrorStatus(), false, 0, null, 112, null));
                if (str22 != null) {
                    strHost = WebUrlPolicy.INSTANCE.host(str22);
                } else {
                    strHost = null;
                }
                if (Intrinsics.areEqual(str10, str22)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                screenSnapshotCopy = screenSnapshot5.copy((7161 & 1) != 0 ? screenSnapshot5.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot5.packageName : strHost, (7161 & 4) != 0 ? screenSnapshot5.elements : null, (7161 & 8) != 0 ? screenSnapshot5.width : 0, (7161 & 16) != 0 ? screenSnapshot5.height : 0, (7161 & 32) != 0 ? screenSnapshot5.changedDuringRead : z6, (7161 & 64) != 0 ? screenSnapshot5.protected : false, (7161 & 128) != 0 ? screenSnapshot5.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot5.web : null, (7161 & 512) != 0 ? screenSnapshot5.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot5.windows : null, (7161 & 2048) != 0 ? screenSnapshot5.opened : null, (7161 & 4096) != 0 ? screenSnapshot5.captureError : null);
                if (d != null) {
                    dDoubleValue = ((double) i6) / d.doubleValue();
                } else {
                    dDoubleValue = 1.0d;
                }
                if (z5) {
                    cdpSessionSession = null;
                } else {
                    cdpSessionSession = null;
                }
                if (cdpSessionSession != null) {
                    Intrinsics.checkNotNull(pageScript4);
                    c11351.L$0 = webScreen6;
                    c11351.L$1 = webTab5;
                    c11351.L$2 = str16;
                    c11351.L$3 = str21;
                    c11351.L$4 = screenSnapshotCopy;
                    c11351.L$5 = null;
                    c11351.L$6 = null;
                    c11351.L$7 = null;
                    c11351.L$8 = null;
                    c11351.L$9 = null;
                    c11351.J$0 = j4;
                    c11351.D$0 = dDoubleValue;
                    c11351.label = 8;
                    d3 = dDoubleValue;
                    str24 = str16;
                    webTab7 = webTab5;
                    j6 = j4;
                    objFused = fused(webScreen6, webTab5, pageScript4, cdpSessionSession, str16, str21, screenSnapshotCopy, d3, j4, c11351);
                    if (objFused == obj2) {
                        return obj2;
                    }
                    str25 = str21;
                    screenSnapshot2 = screenSnapshotCopy;
                    objDialogSnap = objFused;
                    str26 = str24;
                    webTab8 = webTab7;
                    j7 = j6;
                    webScreen7 = webScreen6;
                    d4 = d3;
                    snap = (WebScreen.Snap) objDialogSnap;
                    if (snap != null) {
                        return snap;
                    }
                    webTab6 = webTab8;
                    j5 = j7;
                    screenSnapshot = screenSnapshot2;
                    str21 = str25;
                    double d7 = d4;
                    webScreen6 = webScreen7;
                    str23 = str26;
                    d2 = d7;
                } else {
                    screenSnapshot = screenSnapshotCopy;
                    d2 = dDoubleValue;
                    str23 = str16;
                    webTab6 = webTab5;
                    j5 = j4;
                }
                return new WebScreen.Snap(str21, webTab6, str23, screenSnapshot, locators(webScreen6, screenSnapshot.getElements()), d2, j5, null, null, null, 896, null);
            case 4:
                j = c11351.J$0;
                z4 = c11351.Z$0;
                String str32 = (String) c11351.L$5;
                pageScript = (PageScript) c11351.L$4;
                String str33 = (String) c11351.L$3;
                String str34 = (String) c11351.L$2;
                WebTab webTab12 = (WebTab) c11351.L$1;
                WebScreen webScreen11 = (WebScreen) c11351.L$0;
                ResultKt.throwOnFailure(objDialogSnap);
                webScreen3 = webScreen11;
                webTab3 = webTab12;
                str8 = str34;
                str9 = str33;
                str10 = str32;
                str11 = (String) objDialogSnap;
                c11351.L$0 = webScreen3;
                c11351.L$1 = webTab3;
                c11351.L$2 = str8;
                c11351.L$3 = str9;
                c11351.L$4 = pageScript;
                c11351.L$5 = str10;
                c11351.L$6 = str11;
                c11351.Z$0 = z4;
                c11351.J$0 = j;
                c11351.label = 5;
                objViewSize = WebDevtoolsOpsKt.viewSize(webScreen3, webTab3, c11351);
                if (objViewSize == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webScreen4 = webScreen3;
                str12 = str8;
                pageScript2 = pageScript;
                str13 = str11;
                objDialogSnap = objViewSize;
                webTab4 = webTab3;
                str14 = str9;
                Pair pair4 = (Pair) objDialogSnap;
                iIntValue = ((Number) pair4.component1()).intValue();
                iIntValue2 = ((Number) pair4.component2()).intValue();
                c11351.L$0 = webScreen4;
                c11351.L$1 = webTab4;
                c11351.L$2 = str12;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript2;
                c11351.L$5 = str10;
                c11351.L$6 = str13;
                c11351.Z$0 = z4;
                c11351.J$0 = j;
                c11351.I$0 = iIntValue;
                c11351.I$1 = iIntValue2;
                c11351.label = 6;
                objUrl$app_release2 = webScreen4.url$app_release(webTab4, c11351);
                if (objUrl$app_release2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str15 = str13;
                pageScript3 = pageScript2;
                String str212 = str12;
                z5 = z4;
                i = iIntValue2;
                objDialogSnap = objUrl$app_release2;
                webScreen5 = webScreen4;
                webTab5 = webTab4;
                str16 = str212;
                i2 = iIntValue;
                j2 = j;
                str17 = (String) objDialogSnap;
                Result.Companion companion5 = Result.INSTANCE;
                toJsonElement = Json.INSTANCE.parseToJsonElement(str15);
                obj = coroutine_suspended;
                if (toJsonElement instanceof JsonObject) {
                    jsonObject2 = (JsonObject) toJsonElement;
                } else {
                    jsonObject2 = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(jsonObject2);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject != null) {
                    jsonElement = (JsonElement) jsonObject.get((Object) "mut");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) jsonElement;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    jLongValue2 = j2;
                } else {
                    jLongValue2 = j2;
                }
                if (jsonObject != null) {
                    jsonElement2 = (JsonElement) jsonObject.get((Object) "vw");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonPrimitive) {
                    jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                } else {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    doubleOrNull = null;
                } else {
                    doubleOrNull = null;
                }
                if (str17 == null) {
                    str18 = "";
                } else {
                    str18 = str17;
                }
                c11351.L$0 = webScreen5;
                c11351.L$1 = webTab5;
                c11351.L$2 = str16;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript3;
                c11351.L$5 = str10;
                c11351.L$6 = str15;
                c11351.L$7 = str17;
                c11351.L$8 = doubleOrNull;
                c11351.L$9 = str18;
                c11351.Z$0 = z5;
                c11351.J$0 = j2;
                c11351.I$0 = i2;
                i3 = i;
                c11351.I$1 = i3;
                d = doubleOrNull;
                i4 = i2;
                c11351.J$1 = jLongValue2;
                c11351.label = 7;
                objTitle$app_release = webScreen5.title$app_release(webTab5, c11351);
                obj2 = obj;
                if (objTitle$app_release == obj2) {
                    return obj2;
                }
                str19 = str18;
                str20 = str15;
                str21 = str14;
                i5 = i3;
                i6 = i4;
                j3 = j2;
                pageScript4 = pageScript3;
                str22 = str17;
                objDialogSnap = objTitle$app_release;
                webScreen6 = webScreen5;
                j4 = jLongValue2;
                ScreenSnapshot screenSnapshot6 = PageTree.INSTANCE.parse(str20, i6, i5, str21, new WebInfo(str19, (String) objDialogSnap, webTab5.getId(), webTab5.getHttpErrorStatus(), false, 0, null, 112, null));
                if (str22 != null) {
                    strHost = WebUrlPolicy.INSTANCE.host(str22);
                } else {
                    strHost = null;
                }
                if (Intrinsics.areEqual(str10, str22)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                screenSnapshotCopy = screenSnapshot6.copy((7161 & 1) != 0 ? screenSnapshot6.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot6.packageName : strHost, (7161 & 4) != 0 ? screenSnapshot6.elements : null, (7161 & 8) != 0 ? screenSnapshot6.width : 0, (7161 & 16) != 0 ? screenSnapshot6.height : 0, (7161 & 32) != 0 ? screenSnapshot6.changedDuringRead : z6, (7161 & 64) != 0 ? screenSnapshot6.protected : false, (7161 & 128) != 0 ? screenSnapshot6.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot6.web : null, (7161 & 512) != 0 ? screenSnapshot6.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot6.windows : null, (7161 & 2048) != 0 ? screenSnapshot6.opened : null, (7161 & 4096) != 0 ? screenSnapshot6.captureError : null);
                if (d != null) {
                    dDoubleValue = ((double) i6) / d.doubleValue();
                } else {
                    dDoubleValue = 1.0d;
                }
                if (z5) {
                    cdpSessionSession = null;
                } else {
                    cdpSessionSession = null;
                }
                if (cdpSessionSession != null) {
                    Intrinsics.checkNotNull(pageScript4);
                    c11351.L$0 = webScreen6;
                    c11351.L$1 = webTab5;
                    c11351.L$2 = str16;
                    c11351.L$3 = str21;
                    c11351.L$4 = screenSnapshotCopy;
                    c11351.L$5 = null;
                    c11351.L$6 = null;
                    c11351.L$7 = null;
                    c11351.L$8 = null;
                    c11351.L$9 = null;
                    c11351.J$0 = j4;
                    c11351.D$0 = dDoubleValue;
                    c11351.label = 8;
                    d3 = dDoubleValue;
                    str24 = str16;
                    webTab7 = webTab5;
                    j6 = j4;
                    objFused = fused(webScreen6, webTab5, pageScript4, cdpSessionSession, str16, str21, screenSnapshotCopy, d3, j4, c11351);
                    if (objFused == obj2) {
                        return obj2;
                    }
                    str25 = str21;
                    screenSnapshot2 = screenSnapshotCopy;
                    objDialogSnap = objFused;
                    str26 = str24;
                    webTab8 = webTab7;
                    j7 = j6;
                    webScreen7 = webScreen6;
                    d4 = d3;
                    snap = (WebScreen.Snap) objDialogSnap;
                    if (snap != null) {
                        return snap;
                    }
                    webTab6 = webTab8;
                    j5 = j7;
                    screenSnapshot = screenSnapshot2;
                    str21 = str25;
                    double d8 = d4;
                    webScreen6 = webScreen7;
                    str23 = str26;
                    d2 = d8;
                } else {
                    screenSnapshot = screenSnapshotCopy;
                    d2 = dDoubleValue;
                    str23 = str16;
                    webTab6 = webTab5;
                    j5 = j4;
                }
                return new WebScreen.Snap(str21, webTab6, str23, screenSnapshot, locators(webScreen6, screenSnapshot.getElements()), d2, j5, null, null, null, 896, null);
            case 5:
                j = c11351.J$0;
                z4 = c11351.Z$0;
                String str35 = (String) c11351.L$6;
                String str36 = (String) c11351.L$5;
                PageScript pageScript7 = (PageScript) c11351.L$4;
                String str37 = (String) c11351.L$3;
                String str38 = (String) c11351.L$2;
                WebTab webTab13 = (WebTab) c11351.L$1;
                WebScreen webScreen12 = (WebScreen) c11351.L$0;
                ResultKt.throwOnFailure(objDialogSnap);
                webTab4 = webTab13;
                webScreen4 = webScreen12;
                str14 = str37;
                str12 = str38;
                pageScript2 = pageScript7;
                str10 = str36;
                str13 = str35;
                Pair pair5 = (Pair) objDialogSnap;
                iIntValue = ((Number) pair5.component1()).intValue();
                iIntValue2 = ((Number) pair5.component2()).intValue();
                c11351.L$0 = webScreen4;
                c11351.L$1 = webTab4;
                c11351.L$2 = str12;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript2;
                c11351.L$5 = str10;
                c11351.L$6 = str13;
                c11351.Z$0 = z4;
                c11351.J$0 = j;
                c11351.I$0 = iIntValue;
                c11351.I$1 = iIntValue2;
                c11351.label = 6;
                objUrl$app_release2 = webScreen4.url$app_release(webTab4, c11351);
                if (objUrl$app_release2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str15 = str13;
                pageScript3 = pageScript2;
                String str213 = str12;
                z5 = z4;
                i = iIntValue2;
                objDialogSnap = objUrl$app_release2;
                webScreen5 = webScreen4;
                webTab5 = webTab4;
                str16 = str213;
                i2 = iIntValue;
                j2 = j;
                str17 = (String) objDialogSnap;
                Result.Companion companion6 = Result.INSTANCE;
                toJsonElement = Json.INSTANCE.parseToJsonElement(str15);
                obj = coroutine_suspended;
                if (toJsonElement instanceof JsonObject) {
                    jsonObject2 = (JsonObject) toJsonElement;
                } else {
                    jsonObject2 = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(jsonObject2);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject != null) {
                    jsonElement = (JsonElement) jsonObject.get((Object) "mut");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) jsonElement;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    jLongValue2 = j2;
                } else {
                    jLongValue2 = j2;
                }
                if (jsonObject != null) {
                    jsonElement2 = (JsonElement) jsonObject.get((Object) "vw");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonPrimitive) {
                    jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                } else {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    doubleOrNull = null;
                } else {
                    doubleOrNull = null;
                }
                if (str17 == null) {
                    str18 = "";
                } else {
                    str18 = str17;
                }
                c11351.L$0 = webScreen5;
                c11351.L$1 = webTab5;
                c11351.L$2 = str16;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript3;
                c11351.L$5 = str10;
                c11351.L$6 = str15;
                c11351.L$7 = str17;
                c11351.L$8 = doubleOrNull;
                c11351.L$9 = str18;
                c11351.Z$0 = z5;
                c11351.J$0 = j2;
                c11351.I$0 = i2;
                i3 = i;
                c11351.I$1 = i3;
                d = doubleOrNull;
                i4 = i2;
                c11351.J$1 = jLongValue2;
                c11351.label = 7;
                objTitle$app_release = webScreen5.title$app_release(webTab5, c11351);
                obj2 = obj;
                if (objTitle$app_release == obj2) {
                    return obj2;
                }
                str19 = str18;
                str20 = str15;
                str21 = str14;
                i5 = i3;
                i6 = i4;
                j3 = j2;
                pageScript4 = pageScript3;
                str22 = str17;
                objDialogSnap = objTitle$app_release;
                webScreen6 = webScreen5;
                j4 = jLongValue2;
                ScreenSnapshot screenSnapshot7 = PageTree.INSTANCE.parse(str20, i6, i5, str21, new WebInfo(str19, (String) objDialogSnap, webTab5.getId(), webTab5.getHttpErrorStatus(), false, 0, null, 112, null));
                if (str22 != null) {
                    strHost = WebUrlPolicy.INSTANCE.host(str22);
                } else {
                    strHost = null;
                }
                if (Intrinsics.areEqual(str10, str22)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                screenSnapshotCopy = screenSnapshot7.copy((7161 & 1) != 0 ? screenSnapshot7.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot7.packageName : strHost, (7161 & 4) != 0 ? screenSnapshot7.elements : null, (7161 & 8) != 0 ? screenSnapshot7.width : 0, (7161 & 16) != 0 ? screenSnapshot7.height : 0, (7161 & 32) != 0 ? screenSnapshot7.changedDuringRead : z6, (7161 & 64) != 0 ? screenSnapshot7.protected : false, (7161 & 128) != 0 ? screenSnapshot7.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot7.web : null, (7161 & 512) != 0 ? screenSnapshot7.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot7.windows : null, (7161 & 2048) != 0 ? screenSnapshot7.opened : null, (7161 & 4096) != 0 ? screenSnapshot7.captureError : null);
                if (d != null) {
                    dDoubleValue = ((double) i6) / d.doubleValue();
                } else {
                    dDoubleValue = 1.0d;
                }
                if (z5) {
                    cdpSessionSession = null;
                } else {
                    cdpSessionSession = null;
                }
                if (cdpSessionSession != null) {
                    Intrinsics.checkNotNull(pageScript4);
                    c11351.L$0 = webScreen6;
                    c11351.L$1 = webTab5;
                    c11351.L$2 = str16;
                    c11351.L$3 = str21;
                    c11351.L$4 = screenSnapshotCopy;
                    c11351.L$5 = null;
                    c11351.L$6 = null;
                    c11351.L$7 = null;
                    c11351.L$8 = null;
                    c11351.L$9 = null;
                    c11351.J$0 = j4;
                    c11351.D$0 = dDoubleValue;
                    c11351.label = 8;
                    d3 = dDoubleValue;
                    str24 = str16;
                    webTab7 = webTab5;
                    j6 = j4;
                    objFused = fused(webScreen6, webTab5, pageScript4, cdpSessionSession, str16, str21, screenSnapshotCopy, d3, j4, c11351);
                    if (objFused == obj2) {
                        return obj2;
                    }
                    str25 = str21;
                    screenSnapshot2 = screenSnapshotCopy;
                    objDialogSnap = objFused;
                    str26 = str24;
                    webTab8 = webTab7;
                    j7 = j6;
                    webScreen7 = webScreen6;
                    d4 = d3;
                    snap = (WebScreen.Snap) objDialogSnap;
                    if (snap != null) {
                        return snap;
                    }
                    webTab6 = webTab8;
                    j5 = j7;
                    screenSnapshot = screenSnapshot2;
                    str21 = str25;
                    double d9 = d4;
                    webScreen6 = webScreen7;
                    str23 = str26;
                    d2 = d9;
                } else {
                    screenSnapshot = screenSnapshotCopy;
                    d2 = dDoubleValue;
                    str23 = str16;
                    webTab6 = webTab5;
                    j5 = j4;
                }
                return new WebScreen.Snap(str21, webTab6, str23, screenSnapshot, locators(webScreen6, screenSnapshot.getElements()), d2, j5, null, null, null, 896, null);
            case 6:
                int i7 = c11351.I$1;
                i2 = c11351.I$0;
                long j8 = c11351.J$0;
                boolean z8 = c11351.Z$0;
                String str39 = (String) c11351.L$6;
                String str40 = (String) c11351.L$5;
                PageScript pageScript8 = (PageScript) c11351.L$4;
                str14 = (String) c11351.L$3;
                String str41 = (String) c11351.L$2;
                WebTab webTab14 = (WebTab) c11351.L$1;
                WebScreen webScreen13 = (WebScreen) c11351.L$0;
                ResultKt.throwOnFailure(objDialogSnap);
                webScreen5 = webScreen13;
                webTab5 = webTab14;
                str16 = str41;
                z5 = z8;
                i = i7;
                str15 = str39;
                str10 = str40;
                pageScript3 = pageScript8;
                j2 = j8;
                str17 = (String) objDialogSnap;
                Result.Companion companion7 = Result.INSTANCE;
                toJsonElement = Json.INSTANCE.parseToJsonElement(str15);
                obj = coroutine_suspended;
                if (toJsonElement instanceof JsonObject) {
                    jsonObject2 = (JsonObject) toJsonElement;
                } else {
                    jsonObject2 = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(jsonObject2);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject != null) {
                    jsonElement = (JsonElement) jsonObject.get((Object) "mut");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) jsonElement;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    jLongValue2 = j2;
                } else {
                    jLongValue2 = j2;
                }
                if (jsonObject != null) {
                    jsonElement2 = (JsonElement) jsonObject.get((Object) "vw");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonPrimitive) {
                    jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                } else {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    doubleOrNull = null;
                } else {
                    doubleOrNull = null;
                }
                if (str17 == null) {
                    str18 = "";
                } else {
                    str18 = str17;
                }
                c11351.L$0 = webScreen5;
                c11351.L$1 = webTab5;
                c11351.L$2 = str16;
                c11351.L$3 = str14;
                c11351.L$4 = pageScript3;
                c11351.L$5 = str10;
                c11351.L$6 = str15;
                c11351.L$7 = str17;
                c11351.L$8 = doubleOrNull;
                c11351.L$9 = str18;
                c11351.Z$0 = z5;
                c11351.J$0 = j2;
                c11351.I$0 = i2;
                i3 = i;
                c11351.I$1 = i3;
                d = doubleOrNull;
                i4 = i2;
                c11351.J$1 = jLongValue2;
                c11351.label = 7;
                objTitle$app_release = webScreen5.title$app_release(webTab5, c11351);
                obj2 = obj;
                if (objTitle$app_release == obj2) {
                    return obj2;
                }
                str19 = str18;
                str20 = str15;
                str21 = str14;
                i5 = i3;
                i6 = i4;
                j3 = j2;
                pageScript4 = pageScript3;
                str22 = str17;
                objDialogSnap = objTitle$app_release;
                webScreen6 = webScreen5;
                j4 = jLongValue2;
                ScreenSnapshot screenSnapshot8 = PageTree.INSTANCE.parse(str20, i6, i5, str21, new WebInfo(str19, (String) objDialogSnap, webTab5.getId(), webTab5.getHttpErrorStatus(), false, 0, null, 112, null));
                if (str22 != null) {
                    strHost = WebUrlPolicy.INSTANCE.host(str22);
                } else {
                    strHost = null;
                }
                if (Intrinsics.areEqual(str10, str22)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                screenSnapshotCopy = screenSnapshot8.copy((7161 & 1) != 0 ? screenSnapshot8.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot8.packageName : strHost, (7161 & 4) != 0 ? screenSnapshot8.elements : null, (7161 & 8) != 0 ? screenSnapshot8.width : 0, (7161 & 16) != 0 ? screenSnapshot8.height : 0, (7161 & 32) != 0 ? screenSnapshot8.changedDuringRead : z6, (7161 & 64) != 0 ? screenSnapshot8.protected : false, (7161 & 128) != 0 ? screenSnapshot8.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot8.web : null, (7161 & 512) != 0 ? screenSnapshot8.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot8.windows : null, (7161 & 2048) != 0 ? screenSnapshot8.opened : null, (7161 & 4096) != 0 ? screenSnapshot8.captureError : null);
                if (d != null) {
                    dDoubleValue = ((double) i6) / d.doubleValue();
                } else {
                    dDoubleValue = 1.0d;
                }
                if (z5) {
                    cdpSessionSession = null;
                } else {
                    cdpSessionSession = null;
                }
                if (cdpSessionSession != null) {
                    Intrinsics.checkNotNull(pageScript4);
                    c11351.L$0 = webScreen6;
                    c11351.L$1 = webTab5;
                    c11351.L$2 = str16;
                    c11351.L$3 = str21;
                    c11351.L$4 = screenSnapshotCopy;
                    c11351.L$5 = null;
                    c11351.L$6 = null;
                    c11351.L$7 = null;
                    c11351.L$8 = null;
                    c11351.L$9 = null;
                    c11351.J$0 = j4;
                    c11351.D$0 = dDoubleValue;
                    c11351.label = 8;
                    d3 = dDoubleValue;
                    str24 = str16;
                    webTab7 = webTab5;
                    j6 = j4;
                    objFused = fused(webScreen6, webTab5, pageScript4, cdpSessionSession, str16, str21, screenSnapshotCopy, d3, j4, c11351);
                    if (objFused == obj2) {
                        return obj2;
                    }
                    str25 = str21;
                    screenSnapshot2 = screenSnapshotCopy;
                    objDialogSnap = objFused;
                    str26 = str24;
                    webTab8 = webTab7;
                    j7 = j6;
                    webScreen7 = webScreen6;
                    d4 = d3;
                    snap = (WebScreen.Snap) objDialogSnap;
                    if (snap != null) {
                        return snap;
                    }
                    webTab6 = webTab8;
                    j5 = j7;
                    screenSnapshot = screenSnapshot2;
                    str21 = str25;
                    double d10 = d4;
                    webScreen6 = webScreen7;
                    str23 = str26;
                    d2 = d10;
                } else {
                    screenSnapshot = screenSnapshotCopy;
                    d2 = dDoubleValue;
                    str23 = str16;
                    webTab6 = webTab5;
                    j5 = j4;
                }
                return new WebScreen.Snap(str21, webTab6, str23, screenSnapshot, locators(webScreen6, screenSnapshot.getElements()), d2, j5, null, null, null, 896, null);
            case 7:
                long j9 = c11351.J$1;
                int i8 = c11351.I$1;
                i6 = c11351.I$0;
                long j10 = c11351.J$0;
                boolean z9 = c11351.Z$0;
                String str42 = (String) c11351.L$9;
                Double d11 = (Double) c11351.L$8;
                String str43 = (String) c11351.L$7;
                String str44 = (String) c11351.L$6;
                str10 = (String) c11351.L$5;
                PageScript pageScript9 = (PageScript) c11351.L$4;
                String str45 = (String) c11351.L$3;
                String str46 = (String) c11351.L$2;
                WebTab webTab15 = (WebTab) c11351.L$1;
                webScreen6 = (WebScreen) c11351.L$0;
                ResultKt.throwOnFailure(objDialogSnap);
                i5 = i8;
                str19 = str42;
                d = d11;
                str20 = str44;
                str21 = str45;
                str16 = str46;
                z5 = z9;
                obj2 = coroutine_suspended;
                j4 = j9;
                j3 = j10;
                pageScript4 = pageScript9;
                str22 = str43;
                webTab5 = webTab15;
                ScreenSnapshot screenSnapshot9 = PageTree.INSTANCE.parse(str20, i6, i5, str21, new WebInfo(str19, (String) objDialogSnap, webTab5.getId(), webTab5.getHttpErrorStatus(), false, 0, null, 112, null));
                if (str22 != null) {
                    strHost = WebUrlPolicy.INSTANCE.host(str22);
                } else {
                    strHost = null;
                }
                if (Intrinsics.areEqual(str10, str22)) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                screenSnapshotCopy = screenSnapshot9.copy((7161 & 1) != 0 ? screenSnapshot9.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot9.packageName : strHost, (7161 & 4) != 0 ? screenSnapshot9.elements : null, (7161 & 8) != 0 ? screenSnapshot9.width : 0, (7161 & 16) != 0 ? screenSnapshot9.height : 0, (7161 & 32) != 0 ? screenSnapshot9.changedDuringRead : z6, (7161 & 64) != 0 ? screenSnapshot9.protected : false, (7161 & 128) != 0 ? screenSnapshot9.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot9.web : null, (7161 & 512) != 0 ? screenSnapshot9.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot9.windows : null, (7161 & 2048) != 0 ? screenSnapshot9.opened : null, (7161 & 4096) != 0 ? screenSnapshot9.captureError : null);
                if (d != null) {
                    dDoubleValue = ((double) i6) / d.doubleValue();
                } else {
                    dDoubleValue = 1.0d;
                }
                if (z5) {
                    cdpSessionSession = null;
                } else {
                    cdpSessionSession = null;
                }
                if (cdpSessionSession != null) {
                    Intrinsics.checkNotNull(pageScript4);
                    c11351.L$0 = webScreen6;
                    c11351.L$1 = webTab5;
                    c11351.L$2 = str16;
                    c11351.L$3 = str21;
                    c11351.L$4 = screenSnapshotCopy;
                    c11351.L$5 = null;
                    c11351.L$6 = null;
                    c11351.L$7 = null;
                    c11351.L$8 = null;
                    c11351.L$9 = null;
                    c11351.J$0 = j4;
                    c11351.D$0 = dDoubleValue;
                    c11351.label = 8;
                    d3 = dDoubleValue;
                    str24 = str16;
                    webTab7 = webTab5;
                    j6 = j4;
                    objFused = fused(webScreen6, webTab5, pageScript4, cdpSessionSession, str16, str21, screenSnapshotCopy, d3, j4, c11351);
                    if (objFused == obj2) {
                        return obj2;
                    }
                    str25 = str21;
                    screenSnapshot2 = screenSnapshotCopy;
                    objDialogSnap = objFused;
                    str26 = str24;
                    webTab8 = webTab7;
                    j7 = j6;
                    webScreen7 = webScreen6;
                    d4 = d3;
                    snap = (WebScreen.Snap) objDialogSnap;
                    if (snap != null) {
                        return snap;
                    }
                    webTab6 = webTab8;
                    j5 = j7;
                    screenSnapshot = screenSnapshot2;
                    str21 = str25;
                    double d12 = d4;
                    webScreen6 = webScreen7;
                    str23 = str26;
                    d2 = d12;
                } else {
                    screenSnapshot = screenSnapshotCopy;
                    d2 = dDoubleValue;
                    str23 = str16;
                    webTab6 = webTab5;
                    j5 = j4;
                }
                return new WebScreen.Snap(str21, webTab6, str23, screenSnapshot, locators(webScreen6, screenSnapshot.getElements()), d2, j5, null, null, null, 896, null);
            case 8:
                d4 = c11351.D$0;
                j7 = c11351.J$0;
                screenSnapshot2 = (ScreenSnapshot) c11351.L$4;
                str25 = (String) c11351.L$3;
                str26 = (String) c11351.L$2;
                webTab8 = (WebTab) c11351.L$1;
                webScreen7 = (WebScreen) c11351.L$0;
                ResultKt.throwOnFailure(objDialogSnap);
                snap = (WebScreen.Snap) objDialogSnap;
                if (snap != null) {
                    return snap;
                }
                webTab6 = webTab8;
                j5 = j7;
                screenSnapshot = screenSnapshot2;
                str21 = str25;
                double d13 = d4;
                webScreen6 = webScreen7;
                str23 = str26;
                d2 = d13;
                return new WebScreen.Snap(str21, webTab6, str23, screenSnapshot, locators(webScreen6, screenSnapshot.getElements()), d2, j5, null, null, null, 896, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object read$default(WebScreen webScreen, WebTab webTab, String str, String str2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return read(webScreen, webTab, str, str2, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x011a  */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0165  */
    /* JADX WARN: Code duplicated, block: B:65:0x01af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x0223  */
    public static final Object fused(WebScreen webScreen, WebTab webTab, PageScript pageScript, CdpSession cdpSession, String str, String str2, ScreenSnapshot screenSnapshot, double d, long j, Continuation<? super WebScreen.Snap> continuation) {
        C11331 c11331;
        WebTab webTab2;
        double d2;
        boolean z;
        long j2;
        String str3;
        ScreenSnapshot screenSnapshot2;
        long j3;
        WebTab webTab3;
        WebScreen webScreen2;
        PageScript pageScript2;
        String str4;
        double d3;
        long j4;
        String message;
        PageScript pageScript3;
        String str5;
        ElementProbe.Outcome outcome;
        ScreenSnapshot screenSnapshot3;
        String str6;
        WebTab webTab4;
        ElementFusion.Result result;
        Object objMutationCount;
        ScreenSnapshot screenSnapshot4;
        ElementFusion.Result result2;
        WebScreen webScreen3;
        String str7;
        ElementProbe.Outcome outcome2;
        double d4;
        String str8;
        long j5;
        boolean z2;
        boolean z3;
        WebInfo web;
        WebInfo webInfoCopy$default;
        PageScript pageScript4 = pageScript;
        String str9 = str;
        if (continuation instanceof C11331) {
            c11331 = (C11331) continuation;
            if ((c11331.label & Integer.MIN_VALUE) != 0) {
                c11331.label -= Integer.MIN_VALUE;
            } else {
                c11331 = new C11331(continuation);
            }
        } else {
            c11331 = new C11331(continuation);
        }
        Object objEnrich = c11331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11331.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objEnrich);
                    try {
                        ElementProbe elementProbe = new ElementProbe(cdpSession, 0L, 2, null);
                        String strRefNodesExpression$app_release = pageScript4.refNodesExpression$app_release(str9);
                        c11331.L$0 = webScreen;
                        webTab2 = webTab;
                        try {
                            c11331.L$1 = webTab2;
                            c11331.L$2 = pageScript4;
                            c11331.L$3 = str9;
                            c11331.L$4 = str2;
                            c11331.L$5 = screenSnapshot;
                            d2 = d;
                            try {
                                c11331.D$0 = d2;
                                j2 = j;
                                try {
                                    c11331.J$0 = j2;
                                    try {
                                        c11331.label = 1;
                                        z = true;
                                        try {
                                            objEnrich = elementProbe.enrich(screenSnapshot, strRefNodesExpression$app_release, d, c11331);
                                            if (objEnrich == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            str3 = str2;
                                            screenSnapshot2 = screenSnapshot;
                                            pageScript2 = pageScript4;
                                            str4 = str9;
                                            d3 = d2;
                                            j4 = j2;
                                            webTab3 = webTab2;
                                            webScreen2 = webScreen;
                                        } catch (Exception e) {
                                            e = e;
                                            str3 = str2;
                                            screenSnapshot2 = screenSnapshot;
                                            j3 = j2;
                                            webTab3 = webTab2;
                                            webScreen2 = webScreen;
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = e.getClass().getSimpleName();
                                            }
                                            Intrinsics.checkNotNull(message);
                                            ElementProbe.Outcome.Skipped skipped = new ElementProbe.Outcome.Skipped(message);
                                            pageScript3 = pageScript4;
                                            str5 = str3;
                                            outcome = skipped;
                                            screenSnapshot3 = screenSnapshot2;
                                            str6 = str9;
                                            j4 = j3;
                                            d3 = d2;
                                            webTab4 = webTab3;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        z = true;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    z = true;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                z = true;
                                j2 = j;
                                str3 = str2;
                                screenSnapshot2 = screenSnapshot;
                                j3 = j2;
                                webTab3 = webTab2;
                                webScreen2 = webScreen;
                                message = e.getMessage();
                                if (message == null) {
                                    message = e.getClass().getSimpleName();
                                }
                                Intrinsics.checkNotNull(message);
                                ElementProbe.Outcome.Skipped skipped2 = new ElementProbe.Outcome.Skipped(message);
                                pageScript3 = pageScript4;
                                str5 = str3;
                                outcome = skipped2;
                                screenSnapshot3 = screenSnapshot2;
                                str6 = str9;
                                j4 = j3;
                                d3 = d2;
                                webTab4 = webTab3;
                                if (!(outcome instanceof ElementProbe.Outcome.Fused)) {
                                    String id = webTab4.getId();
                                    Intrinsics.checkNotNull(outcome, "null cannot be cast to non-null type com.wangzan101.mika.core.cap.web.ElementProbe.Outcome.Skipped");
                                    Log.i(WebScreen.TAG, "element fusion skipped on tab " + id + ": " + ((ElementProbe.Outcome.Skipped) outcome).getReason());
                                    return null;
                                }
                                ElementProbe.Outcome.Fused fused = (ElementProbe.Outcome.Fused) outcome;
                                PageScript pageScript5 = pageScript3;
                                Log.d(WebScreen.TAG, "element fusion " + str5 + ": " + fused.getStats());
                                result = fused.getResult();
                                c11331.L$0 = webScreen2;
                                c11331.L$1 = webTab4;
                                c11331.L$2 = str6;
                                c11331.L$3 = str5;
                                c11331.L$4 = screenSnapshot3;
                                c11331.L$5 = outcome;
                                c11331.L$6 = result;
                                c11331.D$0 = d3;
                                c11331.J$0 = j4;
                                c11331.label = 2;
                                objMutationCount = pageScript5.mutationCount(c11331);
                                if (objMutationCount == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                screenSnapshot4 = screenSnapshot3;
                                String str10 = str6;
                                result2 = result;
                                objEnrich = objMutationCount;
                                webScreen3 = webScreen2;
                                double d5 = d3;
                                str7 = str10;
                                long j6 = j4;
                                outcome2 = outcome;
                                d4 = d5;
                                str8 = str5;
                                j5 = j6;
                                if (((Number) objEnrich).longValue() != j5) {
                                    z2 = z;
                                } else {
                                    z2 = false;
                                }
                                List<UiElement> elements = result2.getElements();
                                if (screenSnapshot4.getChangedDuringRead()) {
                                    z3 = z;
                                } else {
                                    z3 = z;
                                }
                                web = screenSnapshot4.getWeb();
                                if (web != null) {
                                    webInfoCopy$default = WebInfo.copy$default(web, null, null, null, null, (!web.getTruncated() || result2.getOmitted() > 0) ? z : false, result2.getOmitted(), null, 79, null);
                                } else {
                                    webInfoCopy$default = null;
                                }
                                ScreenSnapshot screenSnapshotCopy = screenSnapshot4.copy((7161 & 1) != 0 ? screenSnapshot4.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot4.packageName : null, (7161 & 4) != 0 ? screenSnapshot4.elements : elements, (7161 & 8) != 0 ? screenSnapshot4.width : 0, (7161 & 16) != 0 ? screenSnapshot4.height : 0, (7161 & 32) != 0 ? screenSnapshot4.changedDuringRead : z3, (7161 & 64) != 0 ? screenSnapshot4.protected : false, (7161 & 128) != 0 ? screenSnapshot4.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot4.web : webInfoCopy$default, (7161 & 512) != 0 ? screenSnapshot4.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot4.windows : null, (7161 & 2048) != 0 ? screenSnapshot4.opened : null, (7161 & 4096) != 0 ? screenSnapshot4.captureError : null);
                                return new WebScreen.Snap(str8, webTab4, str7, screenSnapshotCopy, locators(webScreen3, screenSnapshotCopy.getElements()), d4, j5, result2.getPageRefs(), result2.getBackendIds(), ((ElementProbe.Outcome.Fused) outcome2).getAnchors());
                            }
                        } catch (Exception e5) {
                            e = e5;
                            d2 = d;
                            z = true;
                            j2 = j;
                            str3 = str2;
                            screenSnapshot2 = screenSnapshot;
                            j3 = j2;
                            webTab3 = webTab2;
                            webScreen2 = webScreen;
                            message = e.getMessage();
                            if (message == null) {
                                message = e.getClass().getSimpleName();
                            }
                            Intrinsics.checkNotNull(message);
                            ElementProbe.Outcome.Skipped skipped3 = new ElementProbe.Outcome.Skipped(message);
                            pageScript3 = pageScript4;
                            str5 = str3;
                            outcome = skipped3;
                            screenSnapshot3 = screenSnapshot2;
                            str6 = str9;
                            j4 = j3;
                            d3 = d2;
                            webTab4 = webTab3;
                            if (!(outcome instanceof ElementProbe.Outcome.Fused)) {
                                String id2 = webTab4.getId();
                                Intrinsics.checkNotNull(outcome, "null cannot be cast to non-null type com.wangzan101.mika.core.cap.web.ElementProbe.Outcome.Skipped");
                                Log.i(WebScreen.TAG, "element fusion skipped on tab " + id2 + ": " + ((ElementProbe.Outcome.Skipped) outcome).getReason());
                                return null;
                            }
                            ElementProbe.Outcome.Fused fused2 = (ElementProbe.Outcome.Fused) outcome;
                            PageScript pageScript6 = pageScript3;
                            Log.d(WebScreen.TAG, "element fusion " + str5 + ": " + fused2.getStats());
                            result = fused2.getResult();
                            c11331.L$0 = webScreen2;
                            c11331.L$1 = webTab4;
                            c11331.L$2 = str6;
                            c11331.L$3 = str5;
                            c11331.L$4 = screenSnapshot3;
                            c11331.L$5 = outcome;
                            c11331.L$6 = result;
                            c11331.D$0 = d3;
                            c11331.J$0 = j4;
                            c11331.label = 2;
                            objMutationCount = pageScript6.mutationCount(c11331);
                            if (objMutationCount == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            screenSnapshot4 = screenSnapshot3;
                            String str11 = str6;
                            result2 = result;
                            objEnrich = objMutationCount;
                            webScreen3 = webScreen2;
                            double d6 = d3;
                            str7 = str11;
                            long j7 = j4;
                            outcome2 = outcome;
                            d4 = d6;
                            str8 = str5;
                            j5 = j7;
                            if (((Number) objEnrich).longValue() != j5) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            List<UiElement> elements2 = result2.getElements();
                            if (screenSnapshot4.getChangedDuringRead()) {
                                z3 = z;
                            } else {
                                z3 = z;
                            }
                            web = screenSnapshot4.getWeb();
                            if (web != null) {
                                webInfoCopy$default = WebInfo.copy$default(web, null, null, null, null, (!web.getTruncated() || result2.getOmitted() > 0) ? z : false, result2.getOmitted(), null, 79, null);
                            } else {
                                webInfoCopy$default = null;
                            }
                            ScreenSnapshot screenSnapshotCopy2 = screenSnapshot4.copy((7161 & 1) != 0 ? screenSnapshot4.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot4.packageName : null, (7161 & 4) != 0 ? screenSnapshot4.elements : elements2, (7161 & 8) != 0 ? screenSnapshot4.width : 0, (7161 & 16) != 0 ? screenSnapshot4.height : 0, (7161 & 32) != 0 ? screenSnapshot4.changedDuringRead : z3, (7161 & 64) != 0 ? screenSnapshot4.protected : false, (7161 & 128) != 0 ? screenSnapshot4.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot4.web : webInfoCopy$default, (7161 & 512) != 0 ? screenSnapshot4.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot4.windows : null, (7161 & 2048) != 0 ? screenSnapshot4.opened : null, (7161 & 4096) != 0 ? screenSnapshot4.captureError : null);
                            return new WebScreen.Snap(str8, webTab4, str7, screenSnapshotCopy2, locators(webScreen3, screenSnapshotCopy2.getElements()), d4, j5, result2.getPageRefs(), result2.getBackendIds(), ((ElementProbe.Outcome.Fused) outcome2).getAnchors());
                        }
                    } catch (Exception e6) {
                        e = e6;
                        webTab2 = webTab;
                    }
                } else {
                    if (i == 1) {
                        j4 = c11331.J$0;
                        d3 = c11331.D$0;
                        screenSnapshot2 = (ScreenSnapshot) c11331.L$5;
                        str3 = (String) c11331.L$4;
                        str4 = (String) c11331.L$3;
                        pageScript2 = (PageScript) c11331.L$2;
                        webTab3 = (WebTab) c11331.L$1;
                        webScreen2 = (WebScreen) c11331.L$0;
                        try {
                            ResultKt.throwOnFailure(objEnrich);
                            z = true;
                        } catch (Exception e7) {
                            e = e7;
                            d2 = d3;
                            z = true;
                            j3 = j4;
                            str9 = str4;
                            pageScript4 = pageScript2;
                            message = e.getMessage();
                            if (message == null) {
                                message = e.getClass().getSimpleName();
                            }
                            Intrinsics.checkNotNull(message);
                            ElementProbe.Outcome.Skipped skipped4 = new ElementProbe.Outcome.Skipped(message);
                            pageScript3 = pageScript4;
                            str5 = str3;
                            outcome = skipped4;
                            screenSnapshot3 = screenSnapshot2;
                            str6 = str9;
                            j4 = j3;
                            d3 = d2;
                            webTab4 = webTab3;
                            if (!(outcome instanceof ElementProbe.Outcome.Fused)) {
                                String id3 = webTab4.getId();
                                Intrinsics.checkNotNull(outcome, "null cannot be cast to non-null type com.wangzan101.mika.core.cap.web.ElementProbe.Outcome.Skipped");
                                Log.i(WebScreen.TAG, "element fusion skipped on tab " + id3 + ": " + ((ElementProbe.Outcome.Skipped) outcome).getReason());
                                return null;
                            }
                            ElementProbe.Outcome.Fused fused3 = (ElementProbe.Outcome.Fused) outcome;
                            PageScript pageScript7 = pageScript3;
                            Log.d(WebScreen.TAG, "element fusion " + str5 + ": " + fused3.getStats());
                            result = fused3.getResult();
                            c11331.L$0 = webScreen2;
                            c11331.L$1 = webTab4;
                            c11331.L$2 = str6;
                            c11331.L$3 = str5;
                            c11331.L$4 = screenSnapshot3;
                            c11331.L$5 = outcome;
                            c11331.L$6 = result;
                            c11331.D$0 = d3;
                            c11331.J$0 = j4;
                            c11331.label = 2;
                            objMutationCount = pageScript7.mutationCount(c11331);
                            if (objMutationCount == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            screenSnapshot4 = screenSnapshot3;
                            String str12 = str6;
                            result2 = result;
                            objEnrich = objMutationCount;
                            webScreen3 = webScreen2;
                            double d7 = d3;
                            str7 = str12;
                            long j8 = j4;
                            outcome2 = outcome;
                            d4 = d7;
                            str8 = str5;
                            j5 = j8;
                            if (((Number) objEnrich).longValue() != j5) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            List<UiElement> elements3 = result2.getElements();
                            if (screenSnapshot4.getChangedDuringRead()) {
                                z3 = z;
                            } else {
                                z3 = z;
                            }
                            web = screenSnapshot4.getWeb();
                            if (web != null) {
                                webInfoCopy$default = WebInfo.copy$default(web, null, null, null, null, (!web.getTruncated() || result2.getOmitted() > 0) ? z : false, result2.getOmitted(), null, 79, null);
                            } else {
                                webInfoCopy$default = null;
                            }
                            ScreenSnapshot screenSnapshotCopy3 = screenSnapshot4.copy((7161 & 1) != 0 ? screenSnapshot4.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot4.packageName : null, (7161 & 4) != 0 ? screenSnapshot4.elements : elements3, (7161 & 8) != 0 ? screenSnapshot4.width : 0, (7161 & 16) != 0 ? screenSnapshot4.height : 0, (7161 & 32) != 0 ? screenSnapshot4.changedDuringRead : z3, (7161 & 64) != 0 ? screenSnapshot4.protected : false, (7161 & 128) != 0 ? screenSnapshot4.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot4.web : webInfoCopy$default, (7161 & 512) != 0 ? screenSnapshot4.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot4.windows : null, (7161 & 2048) != 0 ? screenSnapshot4.opened : null, (7161 & 4096) != 0 ? screenSnapshot4.captureError : null);
                            return new WebScreen.Snap(str8, webTab4, str7, screenSnapshotCopy3, locators(webScreen3, screenSnapshotCopy3.getElements()), d4, j5, result2.getPageRefs(), result2.getBackendIds(), ((ElementProbe.Outcome.Fused) outcome2).getAnchors());
                        }
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        long j9 = c11331.J$0;
                        double d8 = c11331.D$0;
                        result2 = (ElementFusion.Result) c11331.L$6;
                        ElementProbe.Outcome outcome3 = (ElementProbe.Outcome) c11331.L$5;
                        ScreenSnapshot screenSnapshot5 = (ScreenSnapshot) c11331.L$4;
                        String str13 = (String) c11331.L$3;
                        String str14 = (String) c11331.L$2;
                        webTab4 = (WebTab) c11331.L$1;
                        webScreen3 = (WebScreen) c11331.L$0;
                        ResultKt.throwOnFailure(objEnrich);
                        screenSnapshot4 = screenSnapshot5;
                        z = true;
                        outcome2 = outcome3;
                        d4 = d8;
                        str8 = str13;
                        str7 = str14;
                        j5 = j9;
                    }
                    if (((Number) objEnrich).longValue() != j5) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    List<UiElement> elements4 = result2.getElements();
                    if (screenSnapshot4.getChangedDuringRead() || z2) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    web = screenSnapshot4.getWeb();
                    if (web != null) {
                        webInfoCopy$default = WebInfo.copy$default(web, null, null, null, null, (!web.getTruncated() || result2.getOmitted() > 0) ? z : false, result2.getOmitted(), null, 79, null);
                    } else {
                        webInfoCopy$default = null;
                    }
                    ScreenSnapshot screenSnapshotCopy4 = screenSnapshot4.copy((7161 & 1) != 0 ? screenSnapshot4.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot4.packageName : null, (7161 & 4) != 0 ? screenSnapshot4.elements : elements4, (7161 & 8) != 0 ? screenSnapshot4.width : 0, (7161 & 16) != 0 ? screenSnapshot4.height : 0, (7161 & 32) != 0 ? screenSnapshot4.changedDuringRead : z3, (7161 & 64) != 0 ? screenSnapshot4.protected : false, (7161 & 128) != 0 ? screenSnapshot4.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot4.web : webInfoCopy$default, (7161 & 512) != 0 ? screenSnapshot4.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot4.windows : null, (7161 & 2048) != 0 ? screenSnapshot4.opened : null, (7161 & 4096) != 0 ? screenSnapshot4.captureError : null);
                    return new WebScreen.Snap(str8, webTab4, str7, screenSnapshotCopy4, locators(webScreen3, screenSnapshotCopy4.getElements()), d4, j5, result2.getPageRefs(), result2.getBackendIds(), ((ElementProbe.Outcome.Fused) outcome2).getAnchors());
                }
                webTab4 = webTab3;
                String str15 = str3;
                outcome = (ElementProbe.Outcome) objEnrich;
                pageScript3 = pageScript2;
                str5 = str15;
                String str16 = str4;
                screenSnapshot3 = screenSnapshot2;
                str6 = str16;
            } catch (Exception e8) {
                e = e8;
                d2 = d3;
                j3 = j4;
                str9 = str4;
                pageScript4 = pageScript2;
                message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                Intrinsics.checkNotNull(message);
                ElementProbe.Outcome.Skipped skipped5 = new ElementProbe.Outcome.Skipped(message);
                pageScript3 = pageScript4;
                str5 = str3;
                outcome = skipped5;
                screenSnapshot3 = screenSnapshot2;
                str6 = str9;
                j4 = j3;
                d3 = d2;
                webTab4 = webTab3;
            }
            if (!(outcome instanceof ElementProbe.Outcome.Fused)) {
                String id4 = webTab4.getId();
                Intrinsics.checkNotNull(outcome, "null cannot be cast to non-null type com.wangzan101.mika.core.cap.web.ElementProbe.Outcome.Skipped");
                Log.i(WebScreen.TAG, "element fusion skipped on tab " + id4 + ": " + ((ElementProbe.Outcome.Skipped) outcome).getReason());
                return null;
            }
            ElementProbe.Outcome.Fused fused4 = (ElementProbe.Outcome.Fused) outcome;
            PageScript pageScript8 = pageScript3;
            Log.d(WebScreen.TAG, "element fusion " + str5 + ": " + fused4.getStats());
            result = fused4.getResult();
            c11331.L$0 = webScreen2;
            c11331.L$1 = webTab4;
            c11331.L$2 = str6;
            c11331.L$3 = str5;
            c11331.L$4 = screenSnapshot3;
            c11331.L$5 = outcome;
            c11331.L$6 = result;
            c11331.D$0 = d3;
            c11331.J$0 = j4;
            c11331.label = 2;
            objMutationCount = pageScript8.mutationCount(c11331);
            if (objMutationCount == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSnapshot4 = screenSnapshot3;
            String str17 = str6;
            result2 = result;
            objEnrich = objMutationCount;
            webScreen3 = webScreen2;
            double d9 = d3;
            str7 = str17;
            long j10 = j4;
            outcome2 = outcome;
            d4 = d9;
            str8 = str5;
            j5 = j10;
            if (((Number) objEnrich).longValue() != j5) {
                z2 = z;
            } else {
                z2 = false;
            }
            List<UiElement> elements5 = result2.getElements();
            if (screenSnapshot4.getChangedDuringRead()) {
                z3 = z;
            } else {
                z3 = z;
            }
            web = screenSnapshot4.getWeb();
            if (web != null) {
                webInfoCopy$default = WebInfo.copy$default(web, null, null, null, null, (!web.getTruncated() || result2.getOmitted() > 0) ? z : false, result2.getOmitted(), null, 79, null);
            } else {
                webInfoCopy$default = null;
            }
            ScreenSnapshot screenSnapshotCopy5 = screenSnapshot4.copy((7161 & 1) != 0 ? screenSnapshot4.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot4.packageName : null, (7161 & 4) != 0 ? screenSnapshot4.elements : elements5, (7161 & 8) != 0 ? screenSnapshot4.width : 0, (7161 & 16) != 0 ? screenSnapshot4.height : 0, (7161 & 32) != 0 ? screenSnapshot4.changedDuringRead : z3, (7161 & 64) != 0 ? screenSnapshot4.protected : false, (7161 & 128) != 0 ? screenSnapshot4.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot4.web : webInfoCopy$default, (7161 & 512) != 0 ? screenSnapshot4.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot4.windows : null, (7161 & 2048) != 0 ? screenSnapshot4.opened : null, (7161 & 4096) != 0 ? screenSnapshot4.captureError : null);
            return new WebScreen.Snap(str8, webTab4, str7, screenSnapshotCopy5, locators(webScreen3, screenSnapshotCopy5.getElements()), d4, j5, result2.getPageRefs(), result2.getBackendIds(), ((ElementProbe.Outcome.Fused) outcome2).getAnchors());
        } catch (CancellationException e9) {
            throw e9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0122 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0123  */
    /* JADX WARN: Code duplicated, block: B:34:0x0154  */
    /* JADX WARN: Code duplicated, block: B:35:0x0157  */
    /* JADX WARN: Code duplicated, block: B:37:0x015b  */
    /* JADX WARN: Code duplicated, block: B:38:0x015e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0162  */
    /* JADX WARN: Code duplicated, block: B:41:0x0165  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object dialogSnap(WebScreen webScreen, WebTab webTab, String str, PageDialog pageDialog, Continuation<? super WebScreen.Snap> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        PageDialog pageDialog2;
        Object objUrl$app_release;
        String str3;
        PageDialog pageDialog3;
        String str4;
        WebScreen webScreen2;
        int iIntValue;
        int iIntValue2;
        String strHost;
        List listEmptyList;
        Object objTitle$app_release;
        int i;
        List list;
        int i2;
        String str5;
        int i3;
        int i4;
        String str6;
        String str7;
        String str8;
        PageDialog pageDialog4;
        WebTab webTab2;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        WebScreen webScreen3 = webScreen;
        WebTab webTab3 = webTab;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = anonymousClass1.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = webScreen3;
            anonymousClass1.L$1 = webTab3;
            str2 = str;
            anonymousClass1.L$2 = str2;
            pageDialog2 = pageDialog;
            anonymousClass1.L$3 = pageDialog2;
            anonymousClass1.label = 1;
            objUrl$app_release = webScreen3.url$app_release(webTab3, anonymousClass1);
            if (objUrl$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 == 1) {
                PageDialog pageDialog5 = (PageDialog) anonymousClass1.L$3;
                String str9 = (String) anonymousClass1.L$2;
                WebTab webTab4 = (WebTab) anonymousClass1.L$1;
                WebScreen webScreen4 = (WebScreen) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                pageDialog2 = pageDialog5;
                webScreen3 = webScreen4;
                objUrl$app_release = obj;
                str2 = str9;
                webTab3 = webTab4;
            } else if (i6 == 2) {
                String str10 = (String) anonymousClass1.L$4;
                PageDialog pageDialog6 = (PageDialog) anonymousClass1.L$3;
                String str11 = (String) anonymousClass1.L$2;
                WebTab webTab5 = (WebTab) anonymousClass1.L$1;
                webScreen2 = (WebScreen) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                pageDialog3 = pageDialog6;
                str3 = str11;
                webTab3 = webTab5;
                str4 = str10;
                Pair pair = (Pair) obj;
                iIntValue = ((Number) pair.component1()).intValue();
                iIntValue2 = ((Number) pair.component2()).intValue();
                strHost = WebUrlPolicy.INSTANCE.host(str4);
                listEmptyList = CollectionsKt.emptyList();
                anonymousClass1.L$0 = webTab3;
                anonymousClass1.L$1 = str3;
                anonymousClass1.L$2 = pageDialog3;
                anonymousClass1.L$3 = str3;
                anonymousClass1.L$4 = strHost;
                anonymousClass1.L$5 = listEmptyList;
                anonymousClass1.L$6 = str4;
                anonymousClass1.I$0 = iIntValue;
                anonymousClass1.I$1 = iIntValue2;
                anonymousClass1.I$2 = 0;
                anonymousClass1.I$3 = 0;
                anonymousClass1.I$4 = 0;
                anonymousClass1.label = 3;
                objTitle$app_release = webScreen2.title$app_release(webTab3, anonymousClass1);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = iIntValue;
                list = listEmptyList;
                obj = objTitle$app_release;
                i2 = iIntValue2;
                str5 = str4;
                i3 = 0;
                i4 = 0;
                str6 = strHost;
                str7 = str3;
                str8 = str7;
                pageDialog4 = pageDialog3;
                webTab2 = webTab3;
                i5 = 0;
            } else {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = anonymousClass1.I$4;
                i5 = anonymousClass1.I$3;
                i4 = anonymousClass1.I$2;
                int i7 = anonymousClass1.I$1;
                int i8 = anonymousClass1.I$0;
                String str12 = (String) anonymousClass1.L$6;
                List list2 = (List) anonymousClass1.L$5;
                String str13 = (String) anonymousClass1.L$4;
                String str14 = (String) anonymousClass1.L$3;
                PageDialog pageDialog7 = (PageDialog) anonymousClass1.L$2;
                String str15 = (String) anonymousClass1.L$1;
                WebTab webTab6 = (WebTab) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                i2 = i7;
                i = i8;
                str5 = str12;
                list = list2;
                str6 = str13;
                pageDialog4 = pageDialog7;
                str7 = str15;
                str8 = str14;
                webTab2 = webTab6;
            }
            WebInfo webInfo = new WebInfo(str5, (String) obj, webTab2.getId(), webTab2.getHttpErrorStatus(), false, 0, pageDialog4, 48, null);
            if (i4 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (i5 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i3 != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new WebScreen.Snap(str7, webTab2, null, new ScreenSnapshot(str8, str6, list, i, i2, z, z2, z3, webInfo, null, null, null, null, 7904, null), CollectionsKt.emptyList(), 1.0d, 0L, null, null, null, 896, null);
        }
        String str16 = (String) objUrl$app_release;
        if (str16 == null) {
            str16 = "";
        }
        anonymousClass1.L$0 = webScreen3;
        anonymousClass1.L$1 = webTab3;
        anonymousClass1.L$2 = str2;
        anonymousClass1.L$3 = pageDialog2;
        anonymousClass1.L$4 = str16;
        anonymousClass1.label = 2;
        Object objViewSize = WebDevtoolsOpsKt.viewSize(webScreen3, webTab3, anonymousClass1);
        if (objViewSize == coroutine_suspended) {
            return coroutine_suspended;
        }
        str3 = str2;
        pageDialog3 = pageDialog2;
        obj = objViewSize;
        str4 = str16;
        webScreen2 = webScreen3;
        Pair pair2 = (Pair) obj;
        iIntValue = ((Number) pair2.component1()).intValue();
        iIntValue2 = ((Number) pair2.component2()).intValue();
        strHost = WebUrlPolicy.INSTANCE.host(str4);
        listEmptyList = CollectionsKt.emptyList();
        anonymousClass1.L$0 = webTab3;
        anonymousClass1.L$1 = str3;
        anonymousClass1.L$2 = pageDialog3;
        anonymousClass1.L$3 = str3;
        anonymousClass1.L$4 = strHost;
        anonymousClass1.L$5 = listEmptyList;
        anonymousClass1.L$6 = str4;
        anonymousClass1.I$0 = iIntValue;
        anonymousClass1.I$1 = iIntValue2;
        anonymousClass1.I$2 = 0;
        anonymousClass1.I$3 = 0;
        anonymousClass1.I$4 = 0;
        anonymousClass1.label = 3;
        objTitle$app_release = webScreen2.title$app_release(webTab3, anonymousClass1);
        if (objTitle$app_release == coroutine_suspended) {
            return coroutine_suspended;
        }
        i = iIntValue;
        list = listEmptyList;
        obj = objTitle$app_release;
        i2 = iIntValue2;
        str5 = str4;
        i3 = 0;
        i4 = 0;
        str6 = strHost;
        str7 = str3;
        str8 = str7;
        pageDialog4 = pageDialog3;
        webTab2 = webTab3;
        i5 = 0;
        WebInfo webInfo2 = new WebInfo(str5, (String) obj, webTab2.getId(), webTab2.getHttpErrorStatus(), false, 0, pageDialog4, 48, null);
        if (i4 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (i5 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i3 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        return new WebScreen.Snap(str7, webTab2, null, new ScreenSnapshot(str8, str6, list, i, i2, z, z2, z3, webInfo2, null, null, null, null, 7904, null), CollectionsKt.emptyList(), 1.0d, 0L, null, null, null, 896, null);
    }

    public static final ScreenSnapshot emptySnapshot(WebScreen webScreen, WebTab webTab) {
        String id;
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        if (webTab == null || (id = webTab.getId()) == null) {
            id = ProviderStore.USE_NONE;
        }
        return new ScreenSnapshot("w" + id + "-empty", null, CollectionsKt.emptyList(), webScreen.getHost().getWidth(), webScreen.getHost().getHeight(), false, false, false, null, null, null, null, null, 8032, null);
    }

    public static final List<ElementLocator> locators(WebScreen webScreen, List<UiElement> elements) {
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        List<UiElement> list = elements;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        String name = null;
        for (UiElement uiElement : list) {
            ElementLocator elementLocator = new ElementLocator(uiElement.getRole(), uiElement.getName(), uiElement.getResourceId(), uiElement.getCenterX(), uiElement.getCenterY(), name, uiElement.getHint(), false, 128, null);
            if (!StringsKt.isBlank(uiElement.getName())) {
                name = uiElement.getName();
            }
            arrayList.add(elementLocator);
        }
        return arrayList;
    }

    public static final boolean borrowed(WebScreen webScreen, WebTab tab) {
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        Intrinsics.checkNotNullParameter(tab, "tab");
        WebTabPool pool = webScreen.getPool();
        return pool != null && pool.isExternal(tab.getId());
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebSnapshotOpsKt$viewFrame$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebSnapshotOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebSnapshotOpsKt$viewFrame$2", f = "WebSnapshotOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ WebTab $tab;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WebTab webTab, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$tab = webTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$tab, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebView view = this.$tab.getView();
            if (this.$tab.getDestroyed() || view.getWidth() <= 0 || view.getHeight() <= 0) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                view.draw(new Canvas(bitmapCreateBitmap));
                objM9749constructorimpl = Result.m9749constructorimpl(bitmapCreateBitmap);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            WebTab webTab = this.$tab;
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(WebScreen.TAG, "could not draw borrowed tab " + webTab.getId(), thM9752exceptionOrNullimpl);
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                return null;
            }
            return objM9749constructorimpl;
        }
    }

    public static final Object viewFrame(WebScreen webScreen, WebTab webTab, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(webTab, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00ee -> B:41:0x00f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object unzoom(com.wangzan101.mika.cap.web.WebScreen r10, com.wangzan101.mika.cap.web.WebTab r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.WebSnapshotOpsKt.unzoom(com.wangzan101.mika.cap.web.WebScreen, com.wangzan101.mika.cap.web.WebTab, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object pinched(WebScreen webScreen, WebTab webTab, Continuation<? super Boolean> continuation) {
        C11341 c11341;
        if (continuation instanceof C11341) {
            c11341 = (C11341) continuation;
            if ((c11341.label & Integer.MIN_VALUE) != 0) {
                c11341.label -= Integer.MIN_VALUE;
            } else {
                c11341 = new C11341(continuation);
            }
        } else {
            c11341 = new C11341(continuation);
        }
        Object objWithTimeoutOrNull = c11341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11341.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            WebSnapshotOpsKt$pinched$raw$1 webSnapshotOpsKt$pinched$raw$1 = new WebSnapshotOpsKt$pinched$raw$1(webTab, null);
            c11341.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(480L, webSnapshotOpsKt$pinched$raw$1, c11341);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        String str = (String) objWithTimeoutOrNull;
        return Boxing.boxBoolean(Intrinsics.areEqual(str != null ? StringsKt.trim(str, '\"') : null, "1"));
    }
}
