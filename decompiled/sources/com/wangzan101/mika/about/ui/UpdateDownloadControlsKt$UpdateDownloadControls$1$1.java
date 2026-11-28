package com.wangzan101.mika.about.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.about.ApkDownloadState;
import com.wangzan101.mika.about.ApkUpdater;
import com.wangzan101.mika.about.ReleaseInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UpdateDownloadControls.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$UpdateDownloadControls$1$1", f = "UpdateDownloadControls.kt", i = {}, l = {88, 90}, m = "invokeSuspend", n = {}, s = {})
final class UpdateDownloadControlsKt$UpdateDownloadControls$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $error$delegate;
    final /* synthetic */ ReleaseInfo $release;
    final /* synthetic */ MutableState<ApkDownloadState> $state$delegate;
    final /* synthetic */ ApkUpdater $updater;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateDownloadControlsKt$UpdateDownloadControls$1$1(ApkUpdater apkUpdater, ReleaseInfo releaseInfo, MutableState<ApkDownloadState> mutableState, MutableState<Integer> mutableState2, Continuation<? super UpdateDownloadControlsKt$UpdateDownloadControls$1$1> continuation) {
        super(2, continuation);
        this.$updater = apkUpdater;
        this.$release = releaseInfo;
        this.$state$delegate = mutableState;
        this.$error$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateDownloadControlsKt$UpdateDownloadControls$1$1(this.$updater, this.$release, this.$state$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateDownloadControlsKt$UpdateDownloadControls$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x006d A[Catch: CancellationException -> 0x0013, Exception -> 0x007d, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0013, Exception -> 0x007d, blocks: (B:6:0x000f, B:16:0x0028, B:19:0x0049, B:21:0x006d, B:13:0x0021), top: B:28:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x007c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007a -> B:16:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            goto L28
        L13:
            r8 = move-exception
            goto L8b
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1d:
            java.lang.Object r1 = r8.L$0
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            goto L49
        L25:
            kotlin.ResultKt.throwOnFailure(r9)
        L28:
            androidx.compose.runtime.MutableState<com.wangzan101.mika.about.ApkDownloadState> r1 = r8.$state$delegate     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$UpdateDownloadControls$1$1$1 r5 = new com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$UpdateDownloadControls$1$1$1     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            com.wangzan101.mika.about.ApkUpdater r6 = r8.$updater     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            com.wangzan101.mika.about.ReleaseInfo r7 = r8.$release     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            r5.<init>(r6, r7, r2)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            r8.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            r8.label = r4     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r5, r6)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            if (r9 != r0) goto L49
            return r0
        L49:
            com.wangzan101.mika.about.ApkDownloadState r9 = (com.wangzan101.mika.about.ApkDownloadState) r9     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            com.wangzan101.mika.about.ui.UpdateDownloadControlsKt.access$UpdateDownloadControls$lambda$2(r1, r9)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            com.wangzan101.mika.about.DownloadPhase[] r9 = new com.wangzan101.mika.about.DownloadPhase[r3]     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            com.wangzan101.mika.about.DownloadPhase r1 = com.wangzan101.mika.about.DownloadPhase.Downloading     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            r5 = 0
            r9[r5] = r1     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            com.wangzan101.mika.about.DownloadPhase r1 = com.wangzan101.mika.about.DownloadPhase.Paused     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            r9[r4] = r1     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            java.util.List r9 = kotlin.collections.CollectionsKt.listOf(r9)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            androidx.compose.runtime.MutableState<com.wangzan101.mika.about.ApkDownloadState> r1 = r8.$state$delegate     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            com.wangzan101.mika.about.ApkDownloadState r1 = com.wangzan101.mika.about.ui.UpdateDownloadControlsKt.access$UpdateDownloadControls$lambda$1(r1)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            com.wangzan101.mika.about.DownloadPhase r1 = r1.getPhase()     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            boolean r9 = r9.contains(r1)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            if (r9 == 0) goto L88
            r9 = r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            r8.L$0 = r2     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            r8.label = r3     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r5, r9)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L7d
            if (r9 != r0) goto L28
            return r0
        L7d:
            androidx.compose.runtime.MutableState<java.lang.Integer> r8 = r8.$error$delegate
            int r9 = com.wangzan101.mika.R.string.about_update_error
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)
            com.wangzan101.mika.about.ui.UpdateDownloadControlsKt.access$UpdateDownloadControls$lambda$8(r8, r9)
        L88:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8b:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$UpdateDownloadControls$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$UpdateDownloadControls$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateDownloadControls.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/about/ApkDownloadState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$UpdateDownloadControls$1$1$1", f = "UpdateDownloadControls.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApkDownloadState>, Object> {
        final /* synthetic */ ReleaseInfo $release;
        final /* synthetic */ ApkUpdater $updater;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ApkUpdater apkUpdater, ReleaseInfo releaseInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$updater = apkUpdater;
            this.$release = releaseInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$updater, this.$release, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApkDownloadState> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$updater.state(this.$release);
        }
    }
}
