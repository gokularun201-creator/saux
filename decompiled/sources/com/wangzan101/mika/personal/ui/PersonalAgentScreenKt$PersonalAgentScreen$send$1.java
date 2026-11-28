package com.wangzan101.mika.personal.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.personal.PersonalSystemException;
import com.wangzan101.mika.personal.PersonalRuntime;
import com.wangzan101.mika.personal.PersonalSystemTextKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalAgentScreen$send$1", f = "PersonalAgentScreen.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
final class PersonalAgentScreenKt$PersonalAgentScreen$send$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $draft$delegate;
    final /* synthetic */ PersonalRuntime $runtime;
    final /* synthetic */ MutableState<String> $sendError$delegate;
    final /* synthetic */ String $sendFailed;
    final /* synthetic */ String $text;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalAgentScreenKt$PersonalAgentScreen$send$1(PersonalRuntime personalRuntime, String str, Context context, String str2, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super PersonalAgentScreenKt$PersonalAgentScreen$send$1> continuation) {
        super(2, continuation);
        this.$runtime = personalRuntime;
        this.$text = str;
        this.$context = context;
        this.$sendFailed = str2;
        this.$draft$delegate = mutableState;
        this.$sendError$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PersonalAgentScreenKt$PersonalAgentScreen$send$1 personalAgentScreenKt$PersonalAgentScreen$send$1 = new PersonalAgentScreenKt$PersonalAgentScreen$send$1(this.$runtime, this.$text, this.$context, this.$sendFailed, this.$draft$delegate, this.$sendError$delegate, continuation);
        personalAgentScreenKt$PersonalAgentScreen$send$1.L$0 = obj;
        return personalAgentScreenKt$PersonalAgentScreen$send$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PersonalAgentScreenKt$PersonalAgentScreen$send$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PersonalRuntime personalRuntime = this.$runtime;
                String str = this.$text;
                Result.Companion companion = Result.INSTANCE;
                this.label = 1;
                if (personalRuntime.send(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        String str2 = this.$text;
        Context context = this.$context;
        String str3 = this.$sendFailed;
        MutableState<String> mutableState = this.$draft$delegate;
        MutableState<String> mutableState2 = this.$sendError$delegate;
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            mutableState.setValue(str2);
            PersonalSystemException personalSystemException = thM9752exceptionOrNullimpl instanceof PersonalSystemException ? (PersonalSystemException) thM9752exceptionOrNullimpl : null;
            String systemType = personalSystemException != null ? personalSystemException.getSystemType() : null;
            String message = thM9752exceptionOrNullimpl.getMessage();
            if (message != null) {
                str3 = message;
            }
            mutableState2.setValue(PersonalSystemTextKt.personalSystemText(context, systemType, str3));
        }
        return Unit.INSTANCE;
    }
}
