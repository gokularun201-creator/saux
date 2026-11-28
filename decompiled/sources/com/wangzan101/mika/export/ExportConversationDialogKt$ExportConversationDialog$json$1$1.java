package com.wangzan101.mika.export;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.export.ExportProgress;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ExportConversationDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ExportConversationDialogKt$ExportConversationDialog$json$1$1 extends FunctionReferenceImpl implements Function1<Uri, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $failure$delegate;
    final /* synthetic */ Handler $handler;
    final /* synthetic */ MutableState<Job> $job$delegate;
    final /* synthetic */ MutableState<ExportOutcome> $outcome$delegate;
    final /* synthetic */ MutableState<ExportRequest> $pending$delegate;
    final /* synthetic */ MutableState<ExportProgress> $progress$delegate;
    final /* synthetic */ MutableState<Boolean> $running$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ String $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExportConversationDialogKt$ExportConversationDialog$json$1$1(CoroutineScope coroutineScope, MutableState<ExportRequest> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<ExportOutcome> mutableState4, MutableState<ExportProgress> mutableState5, Context context, String str, Handler handler, MutableState<Job> mutableState6) {
        super(1, Intrinsics.Kotlin.class, RootControl.KEY_START, "ExportConversationDialog$start(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroid/content/Context;Ljava/lang/String;Landroid/os/Handler;Landroidx/compose/runtime/MutableState;Landroid/net/Uri;)V", 0);
        this.$scope = coroutineScope;
        this.$pending$delegate = mutableState;
        this.$running$delegate = mutableState2;
        this.$failure$delegate = mutableState3;
        this.$outcome$delegate = mutableState4;
        this.$progress$delegate = mutableState5;
        this.$context = context;
        this.$title = str;
        this.$handler = handler;
        this.$job$delegate = mutableState6;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Uri uri) {
        invoke2(uri);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Uri uri) {
        ExportConversationDialogKt.ExportConversationDialog$start(this.$scope, this.$pending$delegate, this.$running$delegate, this.$failure$delegate, this.$outcome$delegate, this.$progress$delegate, this.$context, this.$title, this.$handler, this.$job$delegate, uri);
    }
}
