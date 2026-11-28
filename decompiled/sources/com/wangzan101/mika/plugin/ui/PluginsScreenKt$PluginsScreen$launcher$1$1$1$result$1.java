package com.wangzan101.mika.plugin.ui;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.wangzan101.mika.plugin.PluginInstaller;
import com.wangzan101.mika.plugin.PluginRecord;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PluginsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/wangzan101/mika/plugin/PluginRecord;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$launcher$1$1$1$result$1", f = "PluginsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PluginsScreenKt$PluginsScreen$launcher$1$1$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends PluginRecord>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ PluginInstaller $installer;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginsScreenKt$PluginsScreen$launcher$1$1$1$result$1(PluginInstaller pluginInstaller, Uri uri, Context context, Continuation<? super PluginsScreenKt$PluginsScreen$launcher$1$1$1$result$1> continuation) {
        super(2, continuation);
        this.$installer = pluginInstaller;
        this.$uri = uri;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginsScreenKt$PluginsScreen$launcher$1$1$1$result$1(this.$installer, this.$uri, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends PluginRecord>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<PluginRecord>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<PluginRecord>> continuation) {
        return ((PluginsScreenKt$PluginsScreen$launcher$1$1$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PluginInstaller pluginInstaller = this.$installer;
        Uri uri = this.$uri;
        ContentResolver contentResolver = this.$context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return Result.m9748boximpl(pluginInstaller.m8169installgIAlus(uri, contentResolver));
    }
}
