package com.wangzan101.mika;

import android.net.Uri;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.AttachmentLimits;
import com.wangzan101.mika.cap.sandbox.Attachments;
import com.wangzan101.mika.cap.sandbox.ImportResult;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.settings.FeatureFlags;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/sandbox/ImportResult;", "id", "", "uris", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$chat$2$19", f = "MikaApp.kt", i = {}, l = {567}, m = "invokeSuspend", n = {}, s = {})
final class MikaApp$chat$2$19 extends SuspendLambda implements Function3<String, List<? extends String>, Continuation<? super ImportResult>, Object> {
    final /* synthetic */ MikaApp $app;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ MikaApp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$chat$2$19(MikaApp mikaApp, MikaApp mikaApp2, Continuation<? super MikaApp$chat$2$19> continuation) {
        super(3, continuation);
        this.$app = mikaApp;
        this.this$0 = mikaApp2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(String str, List<? extends String> list, Continuation<? super ImportResult> continuation) {
        return invoke2(str, (List<String>) list, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(String str, List<String> list, Continuation<? super ImportResult> continuation) {
        MikaApp$chat$2$19 mikaApp$chat$2$19 = new MikaApp$chat$2$19(this.$app, this.this$0, continuation);
        mikaApp$chat$2$19.L$0 = str;
        mikaApp$chat$2$19.L$1 = list;
        return mikaApp$chat$2$19.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        String str = (String) this.L$0;
        List list = (List) this.L$1;
        final AndroidSandbox androidSandbox = new AndroidSandbox(this.$app, SandboxState.INSTANCE.get(this.$app), null, 4, null);
        SandboxDirs sandboxDirs = new SandboxDirs(this.$app);
        final WorkspaceKey workspaceKeyResolve = this.this$0.getWorkspaceResolver().resolve(str);
        FeatureFlags featureFlags = FeatureFlags.INSTANCE.get(this.$app);
        Attachments attachments = Attachments.INSTANCE;
        MikaApp mikaApp = this.$app;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Uri.parse((String) it.next()));
        }
        this.L$0 = null;
        this.label = 1;
        Object objImportInto = attachments.importInto(mikaApp, arrayList, sandboxDirs.workspace(workspaceKeyResolve), sandboxDirs.getGate(), sandboxDirs.getTree(), new AnonymousClass2(androidSandbox), new Function0() { // from class: com.wangzan101.mika.MikaApp$chat$2$19$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(androidSandbox.workspaceBytes(workspaceKeyResolve));
            }
        }, new AttachmentLimits(featureFlags.attachmentMaxBytes(), featureFlags.workspaceMaxBytes()), this);
        return objImportInto == coroutine_suspended ? coroutine_suspended : objImportInto;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$chat$2$19$2, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        AnonymousClass2(Object obj) {
            super(0, obj, AndroidSandbox.class, "freeBytes", "freeBytes()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(((AndroidSandbox) this.receiver).freeBytes());
        }
    }
}
