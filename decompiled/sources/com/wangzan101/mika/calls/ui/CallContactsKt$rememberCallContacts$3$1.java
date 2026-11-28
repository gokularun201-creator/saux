package com.wangzan101.mika.calls.ui;

import android.content.Context;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CallContacts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallContactsKt$rememberCallContacts$3$1", f = "CallContacts.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
final class CallContactsKt$rememberCallContacts$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $granted$delegate;
    final /* synthetic */ String $permission;
    final /* synthetic */ MutableIntState $reload$delegate;
    final /* synthetic */ MutableState<CallContacts> $result$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallContactsKt$rememberCallContacts$3$1(Context context, String str, MutableState<Boolean> mutableState, MutableIntState mutableIntState, MutableState<CallContacts> mutableState2, Continuation<? super CallContactsKt$rememberCallContacts$3$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$permission = str;
        this.$granted$delegate = mutableState;
        this.$reload$delegate = mutableIntState;
        this.$result$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallContactsKt$rememberCallContacts$3$1(this.$context, this.$permission, this.$granted$delegate, this.$reload$delegate, this.$result$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallContactsKt$rememberCallContacts$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<CallContacts> mutableState;
        MutableState<CallContacts> mutableState2;
        CallContacts callContacts;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableState<CallContacts> mutableState3 = this.$result$delegate;
                try {
                    this.L$0 = mutableState3;
                    this.L$1 = mutableState3;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new CallContactsKt$rememberCallContacts$3$1$rows$1(this.$context, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState2 = mutableState3;
                    obj = objWithContext;
                    mutableState = mutableState2;
                } catch (Exception unused) {
                    mutableState = mutableState3;
                    CallContactsKt.rememberCallContacts$lambda$5(this.$granted$delegate, CallContactsKt.rememberCallContacts$hasAccess(this.$context, this.$permission));
                    Integer numBoxInt = Boxing.boxInt(R.string.calls_contacts_failed);
                    Integer numBoxInt2 = Boxing.boxInt(R.string.retry);
                    final MutableIntState mutableIntState = this.$reload$delegate;
                    callContacts = new CallContacts(null, false, numBoxInt, numBoxInt2, new Function0() { // from class: com.wangzan101.mika.calls.ui.CallContactsKt$rememberCallContacts$3$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallContactsKt$rememberCallContacts$3$1.invokeSuspend$lambda$1(mutableIntState);
                        }
                    }, 3, null);
                    mutableState2 = mutableState;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState2 = (MutableState) this.L$1;
                mutableState = (MutableState) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception unused2) {
                    CallContactsKt.rememberCallContacts$lambda$5(this.$granted$delegate, CallContactsKt.rememberCallContacts$hasAccess(this.$context, this.$permission));
                    Integer numBoxInt3 = Boxing.boxInt(R.string.calls_contacts_failed);
                    Integer numBoxInt4 = Boxing.boxInt(R.string.retry);
                    final MutableIntState mutableIntState2 = this.$reload$delegate;
                    callContacts = new CallContacts(null, false, numBoxInt3, numBoxInt4, new Function0() { // from class: com.wangzan101.mika.calls.ui.CallContactsKt$rememberCallContacts$3$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallContactsKt$rememberCallContacts$3$1.invokeSuspend$lambda$1(mutableIntState2);
                        }
                    }, 3, null);
                    mutableState2 = mutableState;
                }
            }
            List list = (List) obj;
            Integer numBoxInt5 = Boxing.boxInt(R.string.calls_contacts_empty);
            numBoxInt5.intValue();
            callContacts = new CallContacts(list, false, list.isEmpty() ? numBoxInt5 : null, null, null, 26, null);
            mutableState2.setValue(callContacts);
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(CallContactsKt.rememberCallContacts$lambda$11(mutableIntState) + 1);
        return Unit.INSTANCE;
    }
}
