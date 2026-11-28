package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.settings.AppAccessStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: AppAccessScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3$4$1$1", f = "AppAccessScreen.kt", i = {}, l = {TarConstants.CHKSUM_OFFSET}, m = "invokeSuspend", n = {}, s = {})
final class AppAccessScreenKt$AppAccessScreen$3$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ MutableState<List<Pair<String, String>>> $apps$delegate;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ boolean $classifyApps;
    final /* synthetic */ MutableState<Failure> $failure$delegate;
    final /* synthetic */ String $language;
    final /* synthetic */ AppAccessStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppAccessScreenKt$AppAccessScreen$3$4$1$1(boolean z, AppAccessStore appAccessStore, MikaApp mikaApp, String str, MutableState<Boolean> mutableState, MutableState<Failure> mutableState2, MutableState<List<Pair<String, String>>> mutableState3, Continuation<? super AppAccessScreenKt$AppAccessScreen$3$4$1$1> continuation) {
        super(2, continuation);
        this.$classifyApps = z;
        this.$store = appAccessStore;
        this.$app = mikaApp;
        this.$language = str;
        this.$busy$delegate = mutableState;
        this.$failure$delegate = mutableState2;
        this.$apps$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppAccessScreenKt$AppAccessScreen$3$4$1$1(this.$classifyApps, this.$store, this.$app, this.$language, this.$busy$delegate, this.$failure$delegate, this.$apps$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppAccessScreenKt$AppAccessScreen$3$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (AppAccessScreenKt.AppAccessScreen$refresh(this.$classifyApps, this.$store, this.$app, this.$language, this.$busy$delegate, this.$failure$delegate, this.$apps$delegate, false, this) == coroutine_suspended) {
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
