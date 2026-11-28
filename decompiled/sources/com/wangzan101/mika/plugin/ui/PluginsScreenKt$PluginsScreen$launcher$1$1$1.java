package com.wangzan101.mika.plugin.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.plugin.PluginDisclosure;
import com.wangzan101.mika.plugin.PluginDisclosureKt;
import com.wangzan101.mika.plugin.PluginInstaller;
import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.plugin.PluginRecord;
import com.wangzan101.mika.plugin.PluginRegistry;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PluginsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$launcher$1$1$1", f = "PluginsScreen.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
final class PluginsScreenKt$PluginsScreen$launcher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Throwable> $failure$delegate;
    final /* synthetic */ PluginInstaller $installer;
    final /* synthetic */ MutableState<Boolean> $installing$delegate;
    final /* synthetic */ MutableState<PluginDisclosure> $pendingDisclosure$delegate;
    final /* synthetic */ PluginRegistry $registry;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginsScreenKt$PluginsScreen$launcher$1$1$1(PluginInstaller pluginInstaller, Uri uri, Context context, PluginRegistry pluginRegistry, MutableState<PluginDisclosure> mutableState, MutableState<Throwable> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super PluginsScreenKt$PluginsScreen$launcher$1$1$1> continuation) {
        super(2, continuation);
        this.$installer = pluginInstaller;
        this.$uri = uri;
        this.$context = context;
        this.$registry = pluginRegistry;
        this.$pendingDisclosure$delegate = mutableState;
        this.$failure$delegate = mutableState2;
        this.$installing$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginsScreenKt$PluginsScreen$launcher$1$1$1(this.$installer, this.$uri, this.$context, this.$registry, this.$pendingDisclosure$delegate, this.$failure$delegate, this.$installing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PluginsScreenKt$PluginsScreen$launcher$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PluginDisclosure pluginDisclosureDisclosure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new PluginsScreenKt$PluginsScreen$launcher$1$1$1$result$1(this.$installer, this.$uri, this.$context, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Object value = ((Result) obj).getValue();
        PluginRegistry pluginRegistry = this.$registry;
        MutableState<PluginDisclosure> mutableState = this.$pendingDisclosure$delegate;
        if (Result.m9756isSuccessimpl(value)) {
            PluginRecord pluginRecord = (PluginRecord) value;
            pluginRegistry.install(pluginRecord);
            PluginManifest pluginManifestManifest = pluginRegistry.manifest(pluginRecord.getId());
            if (pluginManifestManifest != null && (pluginDisclosureDisclosure = PluginDisclosureKt.disclosure(pluginManifestManifest)) != null && (!pluginDisclosureDisclosure.getTools().isEmpty() || pluginDisclosureDisclosure.getRewritesPrompt())) {
                mutableState.setValue(pluginDisclosureDisclosure);
            }
        }
        MutableState<Throwable> mutableState2 = this.$failure$delegate;
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(value);
        if (thM9752exceptionOrNullimpl != null) {
            mutableState2.setValue(thM9752exceptionOrNullimpl);
        }
        PluginsScreenKt.PluginsScreen$lambda$8(this.$installing$delegate, false);
        return Unit.INSTANCE;
    }
}
