package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.core.screen.uistate.OpenedElsewhere;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ScreenCapture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$capture$2", f = "ScreenCapture.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
final class ScreenCapture$capture$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenSnapshot>, Object> {
    final /* synthetic */ boolean $fullResourceIds;
    final /* synthetic */ boolean $register;
    int label;
    final /* synthetic */ ScreenCapture this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenCapture$capture$2(ScreenCapture screenCapture, boolean z, boolean z2, Continuation<? super ScreenCapture$capture$2> continuation) {
        super(2, continuation);
        this.this$0 = screenCapture;
        this.$register = z;
        this.$fullResourceIds = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScreenCapture$capture$2(this.this$0, this.$register, this.$fullResourceIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenSnapshot> continuation) {
        return ((ScreenCapture$capture$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0097  */
    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:29:0x00de  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0142  */
    /* JADX WARN: Code duplicated, block: B:37:0x0144  */
    /* JADX WARN: Code duplicated, block: B:44:0x015a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0170  */
    /* JADX WARN: Code duplicated, block: B:47:0x0190  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenSpill.Spill spill;
        Object objLateSpill$app_release;
        ScreenRead screenRead;
        long jTreeHash$app_release;
        String strForegroundTaskPackage$app_release;
        NodeSnapshot nodeSnapshot;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        AndroidScreen.UserPick value;
        OpenedElsewhere openedElsewhere;
        OpenedElsewhere opened;
        UiElement element;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.screen.getHasDisplay$app_release()) {
                return new ScreenSnapshot(NodeIdsKt.snapshotId(), null, CollectionsKt.emptyList(), this.this$0.screen.getScreenWidth$app_release(), this.this$0.screen.getScreenHeight$app_release(), false, false, false, null, null, null, null, null, 8032, null);
            }
            if (this.$register) {
                this.label = 1;
                objLateSpill$app_release = this.this$0.screen.getSpill().lateSpill$app_release(this);
                if (objLateSpill$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                spill = null;
            }
            screenRead = this.this$0.read$app_release();
            jTreeHash$app_release = this.this$0.treeHash$app_release();
            if (screenRead.getTopPackage() == null) {
                strForegroundTaskPackage$app_release = this.this$0.foregroundTaskPackage$app_release();
            } else {
                strForegroundTaskPackage$app_release = null;
            }
            nodeSnapshot = new NodeSnapshot(NodeIdsKt.snapshotId(), screenRead.getEntries());
            if (this.$register) {
                this.this$0.screen.getIds().put(nodeSnapshot);
            }
            String id = nodeSnapshot.getId();
            String topPackage = screenRead.getTopPackage();
            List<NodeEntry> entries = screenRead.getEntries();
            z = this.$fullResourceIds;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            for (NodeEntry nodeEntry : entries) {
                if (z) {
                    UiElement element2 = nodeEntry.getElement();
                    element = element2.copy((130941 & 1) != 0 ? element2.ref : null, (130941 & 2) != 0 ? element2.role : null, (130941 & 4) != 0 ? element2.name : null, (130941 & 8) != 0 ? element2.centerX : 0, (130941 & 16) != 0 ? element2.centerY : 0, (130941 & 32) != 0 ? element2.bounds : null, (130941 & 64) != 0 ? element2.resourceId : nodeEntry.getLocator().getResourceId(), (130941 & 128) != 0 ? element2.clickable : false, (130941 & 256) != 0 ? element2.editable : false, (130941 & 512) != 0 ? element2.scrollable : false, (130941 & 1024) != 0 ? element2.hint : false, (130941 & 2048) != 0 ? element2.focused : false, (130941 & 4096) != 0 ? element2.keyShortcuts : null, (130941 & 8192) != 0 ? element2.secret : false, (130941 & 16384) != 0 ? element2.placeholder : null, (130941 & 32768) != 0 ? element2.searchField : false, (130941 & 65536) != 0 ? element2.states : null);
                } else {
                    element = nodeEntry.getElement();
                }
                arrayList.add(element);
            }
            ArrayList arrayList2 = arrayList;
            int screenWidth$app_release = this.this$0.screen.getScreenWidth$app_release();
            int screenHeight$app_release = this.this$0.screen.getScreenHeight$app_release();
            if (jTreeHash$app_release != screenRead.getHash()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean anyAppWindow = screenRead.getAnyAppWindow();
            List<UiWindowTree> windows = screenRead.getWindows();
            if (spill != null || (opened = spill.getOpened()) == null) {
                value = this.this$0.screen.getSpill().get_userPick$app_release().getValue();
                if (value != null) {
                    openedElsewhere = new OpenedElsewhere(value.getPackageName(), value.getApp(), false, null, true, false, false, false, 232, null);
                } else {
                    openedElsewhere = null;
                }
            } else {
                openedElsewhere = opened;
            }
            if ((!screenRead.getAnyAppWindow() || strForegroundTaskPackage$app_release != null) && this.this$0.frameServable$app_release() && Intrinsics.areEqual(this.this$0.screen.frameBlack$app_release(), Boxing.boxBoolean(true))) {
            }
            return new ScreenSnapshot(id, topPackage, arrayList2, screenWidth$app_release, screenHeight$app_release, z2, false, anyAppWindow, null, strForegroundTaskPackage$app_release, windows, openedElsewhere, str, 320, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        objLateSpill$app_release = obj;
        spill = (ScreenSpill.Spill) objLateSpill$app_release;
        screenRead = this.this$0.read$app_release();
        jTreeHash$app_release = this.this$0.treeHash$app_release();
        if (screenRead.getTopPackage() == null) {
            strForegroundTaskPackage$app_release = this.this$0.foregroundTaskPackage$app_release();
        } else {
            strForegroundTaskPackage$app_release = null;
        }
        nodeSnapshot = new NodeSnapshot(NodeIdsKt.snapshotId(), screenRead.getEntries());
        if (this.$register) {
            this.this$0.screen.getIds().put(nodeSnapshot);
        }
        String id2 = nodeSnapshot.getId();
        String topPackage2 = screenRead.getTopPackage();
        List<NodeEntry> entries2 = screenRead.getEntries();
        z = this.$fullResourceIds;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
        while (r7.hasNext()) {
            if (z) {
                UiElement element3 = nodeEntry.getElement();
                element = element3.copy((130941 & 1) != 0 ? element3.ref : null, (130941 & 2) != 0 ? element3.role : null, (130941 & 4) != 0 ? element3.name : null, (130941 & 8) != 0 ? element3.centerX : 0, (130941 & 16) != 0 ? element3.centerY : 0, (130941 & 32) != 0 ? element3.bounds : null, (130941 & 64) != 0 ? element3.resourceId : nodeEntry.getLocator().getResourceId(), (130941 & 128) != 0 ? element3.clickable : false, (130941 & 256) != 0 ? element3.editable : false, (130941 & 512) != 0 ? element3.scrollable : false, (130941 & 1024) != 0 ? element3.hint : false, (130941 & 2048) != 0 ? element3.focused : false, (130941 & 4096) != 0 ? element3.keyShortcuts : null, (130941 & 8192) != 0 ? element3.secret : false, (130941 & 16384) != 0 ? element3.placeholder : null, (130941 & 32768) != 0 ? element3.searchField : false, (130941 & 65536) != 0 ? element3.states : null);
            } else {
                element = nodeEntry.getElement();
            }
            arrayList.add(element);
        }
        ArrayList arrayList3 = arrayList;
        int screenWidth$app_release2 = this.this$0.screen.getScreenWidth$app_release();
        int screenHeight$app_release2 = this.this$0.screen.getScreenHeight$app_release();
        if (jTreeHash$app_release != screenRead.getHash()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean anyAppWindow2 = screenRead.getAnyAppWindow();
        List<UiWindowTree> windows2 = screenRead.getWindows();
        if (spill != null) {
            value = this.this$0.screen.getSpill().get_userPick$app_release().getValue();
            if (value != null) {
                openedElsewhere = new OpenedElsewhere(value.getPackageName(), value.getApp(), false, null, true, false, false, false, 232, null);
            } else {
                openedElsewhere = null;
            }
        } else {
            value = this.this$0.screen.getSpill().get_userPick$app_release().getValue();
            if (value != null) {
                openedElsewhere = new OpenedElsewhere(value.getPackageName(), value.getApp(), false, null, true, false, false, false, 232, null);
            } else {
                openedElsewhere = null;
            }
        }
        str = !screenRead.getAnyAppWindow() ? ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE : ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE;
        return new ScreenSnapshot(id2, topPackage2, arrayList3, screenWidth$app_release2, screenHeight$app_release2, z2, false, anyAppWindow2, null, strForegroundTaskPackage$app_release, windows2, openedElsewhere, str, 320, null);
    }
}
