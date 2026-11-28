package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.decision.DecisionConfig;
import com.wangzan101.mika.settings.DecisionSettings;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: JevSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsScreen$4$1$1", f = "JevSettingsScreen.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
final class JevSettingsScreenKt$JevSettingsScreen$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $apiKey;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<DecisionConfig> $config$delegate;
    final /* synthetic */ MutableState<String> $key$delegate;
    final /* synthetic */ DecisionConfig $next;
    final /* synthetic */ MutableState<Integer> $notice$delegate;
    final /* synthetic */ DecisionSettings $settings;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JevSettingsScreenKt$JevSettingsScreen$4$1$1(DecisionSettings decisionSettings, String str, DecisionConfig decisionConfig, MutableState<DecisionConfig> mutableState, MutableState<String> mutableState2, MutableState<Integer> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super JevSettingsScreenKt$JevSettingsScreen$4$1$1> continuation) {
        super(2, continuation);
        this.$settings = decisionSettings;
        this.$apiKey = str;
        this.$next = decisionConfig;
        this.$config$delegate = mutableState;
        this.$key$delegate = mutableState2;
        this.$notice$delegate = mutableState3;
        this.$busy$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JevSettingsScreenKt$JevSettingsScreen$4$1$1(this.$settings, this.$apiKey, this.$next, this.$config$delegate, this.$key$delegate, this.$notice$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JevSettingsScreenKt$JevSettingsScreen$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$settings, this.$next, this.$apiKey, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.$config$delegate.setValue(this.$settings.getState().getValue());
                    MutableState<String> mutableState = this.$key$delegate;
                    String string = StringsKt.trim((CharSequence) this.$apiKey).toString();
                    DecisionSettings decisionSettings = this.$settings;
                    if (StringsKt.isBlank(string)) {
                        string = JevPreset.INSTANCE.of(decisionSettings.getState().getValue()) == JevPreset.Google ? decisionSettings.storedGeminiApiKey() : "";
                    }
                    mutableState.setValue(string);
                    this.$notice$delegate.setValue(Boxing.boxInt(R.string.jev_saved));
                } catch (Exception unused) {
                    this.$notice$delegate.setValue(Boxing.boxInt(R.string.jev_save_failed));
                }
                JevSettingsScreenKt.JevSettingsScreen$lambda$12(this.$busy$delegate, false);
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            JevSettingsScreenKt.JevSettingsScreen$lambda$12(this.$busy$delegate, false);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsScreen$4$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: JevSettingsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsScreen$4$1$1$1", f = "JevSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ DecisionConfig $next;
        final /* synthetic */ DecisionSettings $settings;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DecisionSettings decisionSettings, DecisionConfig decisionConfig, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$settings = decisionSettings;
            this.$next = decisionConfig;
            this.$apiKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$settings, this.$next, this.$apiKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$settings.save(this.$next, this.$apiKey);
            return Unit.INSTANCE;
        }
    }
}
