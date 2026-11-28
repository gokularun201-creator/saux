package com.wangzan101.mika.memory.ui;

import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.core.learn.memory.MemoryStatus;
import com.wangzan101.mika.settings.MemorySwitches;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: MemoryViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/memory/ui/MemoryUi;", "l", "items", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "sw", "Lcom/wangzan101/mika/settings/MemorySwitches;", "broken", "", "<unused var>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.memory.ui.MemoryViewModel$ui$1", f = "MemoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MemoryViewModel$ui$1 extends SuspendLambda implements Function6<MemoryUi, List<? extends MemoryItem>, MemorySwitches, String, Integer, Continuation<? super MemoryUi>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;
    final /* synthetic */ MemoryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MemoryViewModel$ui$1(MemoryViewModel memoryViewModel, Continuation<? super MemoryViewModel$ui$1> continuation) {
        super(6, continuation);
        this.this$0 = memoryViewModel;
    }

    public final Object invoke(MemoryUi memoryUi, List<MemoryItem> list, MemorySwitches memorySwitches, String str, int i, Continuation<? super MemoryUi> continuation) {
        MemoryViewModel$ui$1 memoryViewModel$ui$1 = new MemoryViewModel$ui$1(this.this$0, continuation);
        memoryViewModel$ui$1.L$0 = memoryUi;
        memoryViewModel$ui$1.L$1 = list;
        memoryViewModel$ui$1.L$2 = memorySwitches;
        memoryViewModel$ui$1.L$3 = str;
        return memoryViewModel$ui$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Object invoke(MemoryUi memoryUi, List<? extends MemoryItem> list, MemorySwitches memorySwitches, String str, Integer num, Continuation<? super MemoryUi> continuation) {
        return invoke(memoryUi, (List<MemoryItem>) list, memorySwitches, str, num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MemoryUi memoryUi = (MemoryUi) this.L$0;
        List list = (List) this.L$1;
        MemorySwitches memorySwitches = (MemorySwitches) this.L$2;
        String str = (String) this.L$3;
        List listFiltered = this.this$0.filtered(list, memoryUi.getQuery());
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listFiltered) {
            if (((MemoryItem) obj2).getStatus() == MemoryStatus.pending) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        MemoryViewModel memoryViewModel = this.this$0;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(memoryViewModel.row((MemoryItem) it.next()));
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : listFiltered) {
            if (((MemoryItem) obj3).getStatus() == MemoryStatus.active) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = arrayList5;
        MemoryViewModel memoryViewModel2 = this.this$0;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList7.add(memoryViewModel2.row((MemoryItem) it2.next()));
        }
        return memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : null, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : arrayList4, (447 & 8) != 0 ? memoryUi.rows : arrayList7, (447 & 16) != 0 ? memoryUi.brokenNotice : str, (447 & 32) != 0 ? memoryUi.switches : memorySwitches, (447 & 64) != 0 ? memoryUi.message : null, (447 & 128) != 0 ? memoryUi.clearStage : 0, (447 & 256) != 0 ? memoryUi.skills : this.this$0.skillsUi());
    }
}
