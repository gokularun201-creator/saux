package com.wangzan101.mika.personal.ui;

import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.personal.PersonalPhonePreview;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: PersonalReplayDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1", f = "PersonalReplayDialog.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
final class PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isLive;
    final /* synthetic */ Flow<PersonalPhonePreview> $liveFrames;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1(boolean z, Flow<PersonalPhonePreview> flow, Continuation<? super PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1> continuation) {
        super(2, continuation);
        this.$isLive = z;
        this.$liveFrames = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1 personalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1 = new PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1(this.$isLive, this.$liveFrames, continuation);
        personalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1.L$0 = obj;
        return personalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
            if (this.$isLive) {
                this.label = 1;
                if (this.$liveFrames.collect(new FlowCollector() { // from class: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((PersonalPhonePreview) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(PersonalPhonePreview personalPhonePreview, Continuation<? super Unit> continuation) {
                        Bitmap frame;
                        if (personalPhonePreview != null && (frame = personalPhonePreview.getFrame()) != null) {
                            if (frame.isRecycled()) {
                                frame = null;
                            }
                            if (frame != null) {
                                produceStateScope.setValue(frame);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
