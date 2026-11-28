package com.wangzan101.mika.export;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.export.AssetKind;
import com.wangzan101.mika.core.export.AssetRequest;
import com.wangzan101.mika.core.export.ExportAsset;
import com.wangzan101.mika.core.export.ExportAssetReader;
import com.wangzan101.mika.core.export.ExportFileRef;
import com.wangzan101.mika.core.export.ExportRunRecord;
import com.wangzan101.mika.core.export.ExportSource;
import com.wangzan101.mika.core.export.ExportTurnRecord;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.run.record.RunSummary;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ConversationExportSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\t0\b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'H\u0002J \u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0002J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\t0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\n \u0011*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/wangzan101/mika/export/ConversationExportSource;", "Lcom/wangzan101/mika/core/export/ExportSource;", "Lcom/wangzan101/mika/core/export/ExportAssetReader;", "context", "Landroid/content/Context;", TerminalActivity.EXTRA_CONVERSATION, "", "records", "", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/agent/Turn;", "Lcom/wangzan101/mika/chat/SharedFile;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)V", "getRecords$app_release", "()Ljava/util/List;", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "runs", "Lcom/wangzan101/mika/record/RunStore;", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "turns", "Lcom/wangzan101/mika/core/export/ExportTurnRecord;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lcom/wangzan101/mika/core/export/ExportRunRecord;", "runId", "resolve", "Lcom/wangzan101/mika/core/export/ExportAsset;", "request", "Lcom/wangzan101/mika/core/export/AssetRequest;", "(Lcom/wangzan101/mika/core/export/AssetRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AbstractCircuitBreaker.PROPERTY_NAME, "Ljava/io/InputStream;", "asset", "(Lcom/wangzan101/mika/core/export/ExportAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gated", "file", "Lcom/wangzan101/mika/core/workspace/GatedFile;", "name", "size", "", "nameOf", "rel", "mimeOf", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConversationExportSource implements ExportSource, ExportAssetReader {
    public static final int $stable = 8;
    private final Context app;
    private final String conversationId;
    private final SandboxDirs dirs;
    private final List<Pair<Turn, List<SharedFile>>> records;
    private final RunStore runs;

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationExportSource(Context context, String conversationId, List<? extends Pair<Turn, ? extends List<SharedFile>>> records) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(records, "records");
        this.conversationId = conversationId;
        this.records = records;
        Context app = context.getApplicationContext();
        this.app = app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.runs = new RunStore(app, 0, 2, null);
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.dirs = new SandboxDirs(app);
    }

    public final List<Pair<Turn, List<SharedFile>>> getRecords$app_release() {
        return this.records;
    }

    @Override // com.wangzan101.mika.core.export.ExportSource
    public Object turns(String str, Continuation<? super List<ExportTurnRecord>> continuation) {
        if (!Intrinsics.areEqual(str, this.conversationId)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<Pair<Turn, List<SharedFile>>> list = this.records;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) next;
            Turn turn = (Turn) pair.component1();
            List list2 = (List) pair.component2();
            String userText = turn.getUserText();
            String outcome = turn.getOutcome();
            String status = turn.getStatus();
            String note = turn.getNote();
            List<String> unconfirmed = turn.getUnconfirmed();
            String runId = turn.getRunId();
            Long atMs = turn.getAtMs();
            List<String> steers = turn.getSteers();
            List<String> interruptedReplies = turn.getInterruptedReplies();
            List<String> finishedReplies = turn.getFinishedReplies();
            List list3 = list2;
            Iterator it2 = it;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, i));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                SharedFile sharedFile = (SharedFile) it3.next();
                arrayList2.add(new ExportFileRef(sharedFile.getName(), sharedFile.getSize(), new AssetRequest.ContentUri(sharedFile.getUri())));
                it3 = it3;
                interruptedReplies = interruptedReplies;
                finishedReplies = finishedReplies;
                arrayList = arrayList;
            }
            ArrayList arrayList3 = arrayList;
            arrayList3.add(new ExportTurnRecord(i2, userText, outcome, status, note, unconfirmed, runId, atMs, steers, interruptedReplies, finishedReplies, arrayList2));
            arrayList = arrayList3;
            i2 = i3;
            i = 10;
            it = it2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.export.ConversationExportSource$run$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConversationExportSource.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/export/ExportRunRecord;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.export.ConversationExportSource$run$2", f = "ConversationExportSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15272 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExportRunRecord>, Object> {
        final /* synthetic */ String $runId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15272(String str, Continuation<? super C15272> continuation) {
            super(2, continuation);
            this.$runId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConversationExportSource.this.new C15272(this.$runId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExportRunRecord> continuation) {
            return ((C15272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RunSummary runSummarySummary = ConversationExportSource.this.runs.summary(this.$runId);
                if (runSummarySummary == null) {
                    return null;
                }
                return new ExportRunRecord(runSummarySummary.getModel(), runSummarySummary.getStartedAtMs(), RunEventToolSteps.INSTANCE.of(ConversationExportSource.this.runs.events(this.$runId)));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.export.ExportSource
    public Object run(String str, Continuation<? super ExportRunRecord> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15272(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.export.ConversationExportSource$resolve$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConversationExportSource.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/export/ExportAsset;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.export.ConversationExportSource$resolve$2", f = "ConversationExportSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15262 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExportAsset>, Object> {
        final /* synthetic */ AssetRequest $request;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15262(AssetRequest assetRequest, Continuation<? super C15262> continuation) {
            super(2, continuation);
            this.$request = assetRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15262 c15262 = ConversationExportSource.this.new C15262(this.$request, continuation);
            c15262.L$0 = obj;
            return c15262;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExportAsset> continuation) {
            return ((C15262) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Unit unit;
            Object objM9749constructorimpl2;
            Object objM9749constructorimpl3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SandboxDirs sandboxDirs = ConversationExportSource.this.dirs;
                WorkspaceResolver.Companion companion = WorkspaceResolver.INSTANCE;
                Context context = ConversationExportSource.this.app;
                Intrinsics.checkNotNullExpressionValue(context, "access$getApp$p(...)");
                File fileWorkspace = sandboxDirs.workspace(companion.resolveFor(context, ConversationExportSource.this.conversationId));
                AssetRequest assetRequest = this.$request;
                if (assetRequest instanceof AssetRequest.Workspace) {
                    String strRemovePrefix = StringsKt.removePrefix(((AssetRequest.Workspace) assetRequest).getPath(), (CharSequence) WebLimitsKt.WORKSPACE_PREFIX);
                    if (!StringsKt.startsWith$default(((AssetRequest.Workspace) this.$request).getPath(), WebLimitsKt.WORKSPACE_PREFIX, false, 2, (Object) null) || strRemovePrefix.length() == 0) {
                        return null;
                    }
                    ConversationExportSource conversationExportSource = ConversationExportSource.this;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl3 = Result.m9749constructorimpl(WorkspaceFileGate.openRead$default(conversationExportSource.dirs.getGate(), fileWorkspace, strRemovePrefix, null, 4, null));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                        objM9749constructorimpl3 = null;
                    }
                    GatedFile gatedFile = (GatedFile) objM9749constructorimpl3;
                    if (gatedFile == null) {
                        return null;
                    }
                    long size = gatedFile.getSize();
                    gatedFile.close();
                    ConversationExportSource conversationExportSource2 = ConversationExportSource.this;
                    return conversationExportSource2.asset(this.$request, conversationExportSource2.nameOf(strRemovePrefix), size);
                }
                if (assetRequest instanceof AssetRequest.UserScreen) {
                    String str = "screens/" + ((AssetRequest.UserScreen) assetRequest).getScreenId() + ".jpg";
                    ConversationExportSource conversationExportSource3 = ConversationExportSource.this;
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(WorkspaceFileGate.openRead$default(conversationExportSource3.dirs.getGate(), fileWorkspace, str, null, 4, null));
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                        objM9749constructorimpl2 = null;
                    }
                    GatedFile gatedFile2 = (GatedFile) objM9749constructorimpl2;
                    if (gatedFile2 == null) {
                        return null;
                    }
                    long size2 = gatedFile2.getSize();
                    gatedFile2.close();
                    ConversationExportSource conversationExportSource4 = ConversationExportSource.this;
                    AssetRequest assetRequest2 = this.$request;
                    return conversationExportSource4.asset(assetRequest2, "screen-" + ((AssetRequest.UserScreen) assetRequest2).getScreenId() + ".jpg", size2);
                }
                if (!(assetRequest instanceof AssetRequest.ContentUri)) {
                    throw new NoWhenBranchMatchedException();
                }
                Uri uri = Uri.parse(((AssetRequest.ContentUri) assetRequest).getUri());
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                String lastPathSegment = uri.getLastPathSegment();
                T t = lastPathSegment;
                if (lastPathSegment == null) {
                    t = "file";
                }
                objectRef.element = t;
                Ref.LongRef longRef = new Ref.LongRef();
                ConversationExportSource conversationExportSource5 = ConversationExportSource.this;
                boolean z = true;
                try {
                    Result.Companion companion6 = Result.INSTANCE;
                    Cursor cursorQuery = conversationExportSource5.app.getContentResolver().query(uri, new String[]{"_display_name", "_size"}, null, null, null);
                    if (cursorQuery != null) {
                        Cursor cursor = cursorQuery;
                        try {
                            Cursor cursor2 = cursor;
                            if (cursor2.moveToFirst()) {
                                ?? string = cursor2.getString(0);
                                if (string != 0) {
                                    objectRef.element = string;
                                }
                                if (!cursor2.isNull(1)) {
                                    longRef.element = cursor2.getLong(1);
                                }
                            }
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(cursor, null);
                            unit = Unit.INSTANCE;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(cursor, th3);
                                throw th4;
                            }
                        }
                    } else {
                        unit = null;
                    }
                    Result.m9749constructorimpl(unit);
                } catch (Throwable th5) {
                    Result.Companion companion7 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th5));
                }
                ConversationExportSource conversationExportSource6 = ConversationExportSource.this;
                try {
                    Result.Companion companion8 = Result.INSTANCE;
                    InputStream inputStreamOpenInputStream = conversationExportSource6.app.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        InputStream inputStream = inputStreamOpenInputStream;
                        try {
                            CloseableKt.closeFinally(inputStream, null);
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                CloseableKt.closeFinally(inputStream, th6);
                                throw th7;
                            }
                        }
                    } else {
                        z = false;
                    }
                    objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(z));
                } catch (Throwable th8) {
                    Result.Companion companion9 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th8));
                }
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = boolBoxBoolean;
                }
                if (((Boolean) objM9749constructorimpl).booleanValue()) {
                    return ConversationExportSource.this.asset(this.$request, (String) objectRef.element, longRef.element);
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.export.ExportSource
    public Object resolve(AssetRequest assetRequest, Continuation<? super ExportAsset> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15262(assetRequest, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.export.ConversationExportSource$open$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationExportSource.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/InputStream;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.export.ConversationExportSource$open$2", f = "ConversationExportSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InputStream>, Object> {
        final /* synthetic */ ExportAsset $asset;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ExportAsset exportAsset, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$asset = exportAsset;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ConversationExportSource.this.new AnonymousClass2(this.$asset, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InputStream> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            InputStream inputStreamOpenInputStream;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ConversationExportSource conversationExportSource = ConversationExportSource.this;
            ExportAsset exportAsset = this.$asset;
            try {
                Result.Companion companion = Result.INSTANCE;
                SandboxDirs sandboxDirs = conversationExportSource.dirs;
                WorkspaceResolver.Companion companion2 = WorkspaceResolver.INSTANCE;
                Context context = conversationExportSource.app;
                Intrinsics.checkNotNullExpressionValue(context, "access$getApp$p(...)");
                File fileWorkspace = sandboxDirs.workspace(companion2.resolveFor(context, conversationExportSource.conversationId));
                AssetRequest request = exportAsset.getRequest();
                if (request instanceof AssetRequest.Workspace) {
                    inputStreamOpenInputStream = conversationExportSource.gated(WorkspaceFileGate.openRead$default(conversationExportSource.dirs.getGate(), fileWorkspace, StringsKt.removePrefix(((AssetRequest.Workspace) request).getPath(), (CharSequence) WebLimitsKt.WORKSPACE_PREFIX), null, 4, null));
                } else if (request instanceof AssetRequest.UserScreen) {
                    inputStreamOpenInputStream = conversationExportSource.gated(WorkspaceFileGate.openRead$default(conversationExportSource.dirs.getGate(), fileWorkspace, "screens/" + ((AssetRequest.UserScreen) request).getScreenId() + ".jpg", null, 4, null));
                } else if (request instanceof AssetRequest.ContentUri) {
                    inputStreamOpenInputStream = conversationExportSource.app.getContentResolver().openInputStream(Uri.parse(((AssetRequest.ContentUri) request).getUri()));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                objM9749constructorimpl = Result.m9749constructorimpl(inputStreamOpenInputStream);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                return null;
            }
            return objM9749constructorimpl;
        }
    }

    @Override // com.wangzan101.mika.core.export.ExportAssetReader
    public Object open(ExportAsset exportAsset, Continuation<? super InputStream> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(exportAsset, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream gated(final GatedFile file) {
        return new FilterInputStream(file.input()) { // from class: com.wangzan101.mika.export.ConversationExportSource.gated.1
            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                super.close();
                file.close();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExportAsset asset(AssetRequest request, String name, long size) {
        String strMimeOf = mimeOf(name);
        return new ExportAsset(request.toString(), StringsKt.startsWith$default(strMimeOf, "image/", false, 2, (Object) null) ? AssetKind.Image : AssetKind.File, name, strMimeOf, size, request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String nameOf(String rel) {
        return StringsKt.substringAfterLast$default(rel, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
    }

    private final String mimeOf(String name) {
        String lowerCase = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
        if (mimeTypeFromExtension != null) {
            return mimeTypeFromExtension;
        }
        if (Intrinsics.areEqual(lowerCase, "md")) {
            return "text/markdown";
        }
        return Intrinsics.areEqual(lowerCase, "json") ? "application/json" : "application/octet-stream";
    }
}
