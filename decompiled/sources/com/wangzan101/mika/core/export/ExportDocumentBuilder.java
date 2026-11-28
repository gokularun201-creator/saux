package com.wangzan101.mika.core.export;

import androidx.core.location.LocationRequestCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.agent.AttachmentLines;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ExportDocumentBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 :2\u00020\u0001:\u0002:;B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u001f\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J0\u0010*\u001a\u0004\u0018\u00010\u00102\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\u00072\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u00102\u001a\u00020.2\u0006\u00103\u001a\u00020\u0007H\u0002J\u0018\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u00106\u001a\u0004\u0018\u00010\u00072\b\u00105\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportDocumentBuilder;", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/export/ExportSource;", "labels", "Lcom/wangzan101/mika/core/export/ExportLabels;", "appVersion", "", "language", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/export/ExportSource;Lcom/wangzan101/mika/core/export/ExportLabels;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "assets", "Ljava/util/LinkedHashMap;", "Lcom/wangzan101/mika/core/export/ExportAsset;", "Lkotlin/collections/LinkedHashMap;", "usedNames", "", "warnings", "", "Lcom/wangzan101/mika/core/export/ExportWarning;", "build", "Lcom/wangzan101/mika/core/export/ExportDocument;", TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, "selection", "Lcom/wangzan101/mika/core/export/ExportSelection;", "content", "Lcom/wangzan101/mika/core/export/ExportContent;", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/ExportSelection;Lcom/wangzan101/mika/core/export/ExportContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UiStates.SELECTED, "", "id", "Lcom/wangzan101/mika/core/export/ExportBlockId;", "selected-VZ2hUHQ", "(Ljava/lang/String;Lcom/wangzan101/mika/core/export/ExportSelection;)Z", "outcomeOf", "Lcom/wangzan101/mika/core/export/AnswerOutcome;", "turn", "Lcom/wangzan101/mika/core/export/ExportTurnRecord;", "asset", "request", "Lcom/wangzan101/mika/core/export/AssetRequest;", "kind", "Lcom/wangzan101/mika/core/export/AssetKind;", "preferredName", "(Lcom/wangzan101/mika/core/export/AssetRequest;Lcom/wangzan101/mika/core/export/AssetKind;Ljava/lang/String;Lcom/wangzan101/mika/core/export/ExportContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerMarkdown", "kindFor", "path", "redact", "text", "clip", "parseMessage", "Lcom/wangzan101/mika/core/export/ExportDocumentBuilder$ParsedMessage;", "raw", "Companion", "ParsedMessage", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExportDocumentBuilder {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MAX_TOOL_TEXT = 2000;
    private final String appVersion;
    private final LinkedHashMap<String, ExportAsset> assets;
    private final ExportLabels labels;
    private final String language;
    private final Function0<Long> now;
    private final ExportSource source;
    private final Set<String> usedNames;
    private final List<ExportWarning> warnings;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.export.ExportDocumentBuilder$asset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExportDocumentBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.export.ExportDocumentBuilder", f = "ExportDocumentBuilder.kt", i = {0, 0, 0, 0}, l = {154}, m = "asset", n = {"kind", "preferredName", "content", "key"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C13591 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13591(Continuation<? super C13591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExportDocumentBuilder.this.asset(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.export.ExportDocumentBuilder$build$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExportDocumentBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.export.ExportDocumentBuilder", f = "ExportDocumentBuilder.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {40, 55, 58, 69, 70, 84, LocationRequestCompat.QUALITY_LOW_POWER}, m = "build", n = {TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, "selection", "content", TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, "selection", "content", "turns", "blocks", "turn", "parsed", "destination$iv$iv", TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, "selection", "content", "turns", "blocks", "turn", "destination$iv$iv", TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, "selection", "content", "turns", "blocks", "turn", "id", "parsed", "$this$build_u24lambda_u2412_u24lambda_u248", "index$iv", "i", TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, "selection", "content", "turns", "blocks", "turn", "id", "parsed", "$this$build_u24lambda_u2412_u24lambda_u248", "index$iv", "i", TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, "selection", "content", "turns", "blocks", "turn", "answerId", TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, "selection", "content", "turns", "blocks", "turn", "answerId", "run", "atMs", "steps", "destination$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$9", "L$10", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$9", "L$10", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12"})
    static final class C13601 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C13601(Continuation<? super C13601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExportDocumentBuilder.this.build(null, null, null, null, this);
        }
    }

    public ExportDocumentBuilder(ExportSource source, ExportLabels labels, String appVersion, String language, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(now, "now");
        this.source = source;
        this.labels = labels;
        this.appVersion = appVersion;
        this.language = language;
        this.now = now;
        this.assets = new LinkedHashMap<>();
        this.usedNames = new LinkedHashSet();
        this.warnings = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.export.ExportDocumentBuilder$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExportDocumentBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ ExportDocumentBuilder(ExportSource exportSource, ExportLabels exportLabels, String str, String str2, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(exportSource, exportLabels, str, str2, (i & 16) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: compiled from: ExportDocumentBuilder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportDocumentBuilder$Companion;", "", "<init>", "()V", "MAX_TOOL_TEXT", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:191:0x0a5a -> B:192:0x0a79). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:197:0x0ad1 -> B:198:0x0ae2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:203:0x0b15 -> B:204:0x0b2a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:213:0x0b72 -> B:23:0x02d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 30681. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object build(java.lang.String r44, java.lang.String r45, com.wangzan101.mika.core.export.ExportSelection r46, com.wangzan101.mika.core.export.ExportContent r47, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.export.ExportDocument> r48) {
        /*
            Method dump skipped, instruction units count: 3068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.export.ExportDocumentBuilder.build(java.lang.String, java.lang.String, com.wangzan101.mika.core.export.ExportSelection, com.wangzan101.mika.core.export.ExportContent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: selected-VZ2hUHQ, reason: not valid java name */
    private final boolean m7632selectedVZ2hUHQ(String id, ExportSelection selection) {
        return selection.getAllSelected() || selection.getBlocks().contains(ExportBlockId.m7625boximpl(id));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r0.equals(com.wangzan101.mika.core.agent.DeskTurn.STATUS) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        if (r0.equals("desk_report") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r0.equals("succeeded") != false) goto L26;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.wangzan101.mika.core.export.AnswerOutcome outcomeOf(com.wangzan101.mika.core.export.ExportTurnRecord r4, com.wangzan101.mika.core.export.ExportContent r5) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.export.ExportDocumentBuilder.outcomeOf(com.wangzan101.mika.core.export.ExportTurnRecord, com.wangzan101.mika.core.export.ExportContent):com.wangzan101.mika.core.export.AnswerOutcome");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object asset(AssetRequest assetRequest, AssetKind assetKind, String str, ExportContent exportContent, Continuation<? super ExportAsset> continuation) {
        C13591 c13591;
        String str2;
        AssetKind kind;
        String str3;
        ExportContent exportContent2;
        String str4;
        if (continuation instanceof C13591) {
            c13591 = (C13591) continuation;
            if ((c13591.label & Integer.MIN_VALUE) != 0) {
                c13591.label -= Integer.MIN_VALUE;
            } else {
                c13591 = new C13591(continuation);
            }
        } else {
            c13591 = new C13591(continuation);
        }
        Object obj = c13591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13591.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (assetRequest instanceof AssetRequest.Workspace) {
                str2 = "ws:" + ((AssetRequest.Workspace) assetRequest).getPath();
            } else if (assetRequest instanceof AssetRequest.UserScreen) {
                str2 = "screen:" + ((AssetRequest.UserScreen) assetRequest).getScreenId();
            } else {
                if (!(assetRequest instanceof AssetRequest.ContentUri)) {
                    throw new NoWhenBranchMatchedException();
                }
                str2 = "uri:" + ((AssetRequest.ContentUri) assetRequest).getUri();
            }
            ExportAsset exportAsset = this.assets.get(str2);
            if (exportAsset != null) {
                return exportAsset;
            }
            ExportSource exportSource = this.source;
            c13591.L$0 = assetKind;
            c13591.L$1 = str;
            c13591.L$2 = exportContent;
            c13591.L$3 = str2;
            c13591.label = 1;
            Object objResolve = exportSource.resolve(assetRequest, c13591);
            if (objResolve == coroutine_suspended) {
                return coroutine_suspended;
            }
            kind = assetKind;
            str3 = str;
            exportContent2 = exportContent;
            String str5 = str2;
            obj = objResolve;
            str4 = str5;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) c13591.L$3;
            exportContent2 = (ExportContent) c13591.L$2;
            str3 = (String) c13591.L$1;
            kind = (AssetKind) c13591.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ExportAsset exportAsset2 = (ExportAsset) obj;
        if (exportAsset2 == null) {
            this.warnings.add(new ExportWarning("asset_missing", redact(str3, exportContent2)));
            return null;
        }
        String fileName = exportAsset2.getFileName();
        if (fileName.length() != 0) {
            str3 = fileName;
        }
        String strUnique = ExportNames.INSTANCE.unique(ExportNames.safeFileName$default(ExportNames.INSTANCE, redact(str3, exportContent2), null, 2, null), this.usedNames);
        if (kind == AssetKind.File) {
            kind = exportAsset2.getKind();
        }
        ExportAsset exportAssetCopy$default = ExportAsset.copy$default(exportAsset2, str4, kind, strUnique, null, 0L, null, 56, null);
        this.assets.put(str4, exportAssetCopy$default);
        return exportAssetCopy$default;
    }

    private final String answerMarkdown(ExportTurnRecord turn) {
        String status = turn.getStatus();
        if (Intrinsics.areEqual(status, "failed") || Intrinsics.areEqual(status, RemoteStatus.CANCELLED)) {
            return "";
        }
        return turn.getOutcome();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if (r1.equals("heif") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r1.equals("heic") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r1.equals("png") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r1.equals("jpg") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        if (r1.equals("gif") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (r1.equals("bmp") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (r1.equals("webp") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        if (r1.equals("jpeg") == false) goto L30;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.wangzan101.mika.core.export.AssetKind kindFor(java.lang.String r2) {
        /*
            r1 = this;
            r1 = 46
            java.lang.String r0 = ""
            java.lang.String r1 = kotlin.text.StringsKt.substringAfterLast(r2, r1, r0)
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r2 = r1.hashCode()
            switch(r2) {
                case 97669: goto L5a;
                case 102340: goto L51;
                case 105441: goto L48;
                case 111145: goto L3f;
                case 3198679: goto L36;
                case 3198682: goto L2d;
                case 3268712: goto L24;
                case 3645340: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L66
        L1b:
            java.lang.String r2 = "webp"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L66
            goto L63
        L24:
            java.lang.String r2 = "jpeg"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L63
            goto L66
        L2d:
            java.lang.String r2 = "heif"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L63
            goto L66
        L36:
            java.lang.String r2 = "heic"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L63
            goto L66
        L3f:
            java.lang.String r2 = "png"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L63
            goto L66
        L48:
            java.lang.String r2 = "jpg"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L63
            goto L66
        L51:
            java.lang.String r2 = "gif"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L63
            goto L66
        L5a:
            java.lang.String r2 = "bmp"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L63
            goto L66
        L63:
            com.wangzan101.mika.core.export.AssetKind r1 = com.wangzan101.mika.core.export.AssetKind.Image
            goto L68
        L66:
            com.wangzan101.mika.core.export.AssetKind r1 = com.wangzan101.mika.core.export.AssetKind.File
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.export.ExportDocumentBuilder.kindFor(java.lang.String):com.wangzan101.mika.core.export.AssetKind");
    }

    private final String redact(String text, ExportContent content) {
        return ExportRedactor.INSTANCE.apply(text, content.getRedaction());
    }

    private final String clip(String text, ExportContent content) {
        String strRedact;
        if (text == null || (strRedact = redact(text, content)) == null) {
            return null;
        }
        if (strRedact.length() <= 2000) {
            return strRedact;
        }
        String strTake = StringsKt.take(strRedact, 2000);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, this.labels.getTruncated(), Arrays.copyOf(new Object[]{Integer.valueOf(strRedact.length())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return strTake + " …(" + str + ")";
    }

    /* JADX INFO: compiled from: ExportDocumentBuilder.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00050\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u001b\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00050\nHÆ\u0003Jc\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00050\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportDocumentBuilder$ParsedMessage;", "", "words", "", "quote", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/export/QuoteSource;", "page", "Lcom/wangzan101/mika/core/agent/AttachedPage$Page;", "screens", "", "attachments", "<init>", "(Ljava/lang/String;Lkotlin/Pair;Lcom/wangzan101/mika/core/agent/AttachedPage$Page;Ljava/util/List;Ljava/util/List;)V", "getWords", "()Ljava/lang/String;", "getQuote", "()Lkotlin/Pair;", "getPage", "()Lcom/wangzan101/mika/core/agent/AttachedPage$Page;", "getScreens", "()Ljava/util/List;", "getAttachments", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class ParsedMessage {
        private final List<Pair<String, String>> attachments;
        private final AttachedPage.Page page;
        private final Pair<QuoteSource, String> quote;
        private final List<String> screens;
        private final String words;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParsedMessage copy$default(ParsedMessage parsedMessage, String str, Pair pair, AttachedPage.Page page, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = parsedMessage.words;
            }
            if ((i & 2) != 0) {
                pair = parsedMessage.quote;
            }
            Pair pair2 = pair;
            if ((i & 4) != 0) {
                page = parsedMessage.page;
            }
            AttachedPage.Page page2 = page;
            if ((i & 8) != 0) {
                list = parsedMessage.screens;
            }
            List list3 = list;
            if ((i & 16) != 0) {
                list2 = parsedMessage.attachments;
            }
            return parsedMessage.copy(str, pair2, page2, list3, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWords() {
            return this.words;
        }

        public final Pair<QuoteSource, String> component2() {
            return this.quote;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final AttachedPage.Page getPage() {
            return this.page;
        }

        public final List<String> component4() {
            return this.screens;
        }

        public final List<Pair<String, String>> component5() {
            return this.attachments;
        }

        public final ParsedMessage copy(String words, Pair<? extends QuoteSource, String> quote, AttachedPage.Page page, List<String> screens, List<Pair<String, String>> attachments) {
            Intrinsics.checkNotNullParameter(words, "words");
            Intrinsics.checkNotNullParameter(screens, "screens");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            return new ParsedMessage(words, quote, page, screens, attachments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParsedMessage)) {
                return false;
            }
            ParsedMessage parsedMessage = (ParsedMessage) other;
            return Intrinsics.areEqual(this.words, parsedMessage.words) && Intrinsics.areEqual(this.quote, parsedMessage.quote) && Intrinsics.areEqual(this.page, parsedMessage.page) && Intrinsics.areEqual(this.screens, parsedMessage.screens) && Intrinsics.areEqual(this.attachments, parsedMessage.attachments);
        }

        public int hashCode() {
            int iHashCode = this.words.hashCode() * 31;
            Pair<QuoteSource, String> pair = this.quote;
            int iHashCode2 = (iHashCode + (pair == null ? 0 : pair.hashCode())) * 31;
            AttachedPage.Page page = this.page;
            return ((((iHashCode2 + (page != null ? page.hashCode() : 0)) * 31) + this.screens.hashCode()) * 31) + this.attachments.hashCode();
        }

        public String toString() {
            return "ParsedMessage(words=" + this.words + ", quote=" + this.quote + ", page=" + this.page + ", screens=" + this.screens + ", attachments=" + this.attachments + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ParsedMessage(String words, Pair<? extends QuoteSource, String> pair, AttachedPage.Page page, List<String> screens, List<Pair<String, String>> attachments) {
            Intrinsics.checkNotNullParameter(words, "words");
            Intrinsics.checkNotNullParameter(screens, "screens");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            this.words = words;
            this.quote = pair;
            this.page = page;
            this.screens = screens;
            this.attachments = attachments;
        }

        public final String getWords() {
            return this.words;
        }

        public final Pair<QuoteSource, String> getQuote() {
            return this.quote;
        }

        public final AttachedPage.Page getPage() {
            return this.page;
        }

        public final List<String> getScreens() {
            return this.screens;
        }

        public final List<Pair<String, String>> getAttachments() {
            return this.attachments;
        }
    }

    private final ParsedMessage parseMessage(String raw) {
        AttachedPage.Page page;
        AttachedPage.Parsed parsed = AttachedPage.INSTANCE.parse(raw);
        AttachedPage.Page page2 = parsed.getPage();
        Pair pair = null;
        if (page2 != null) {
            raw = parsed.getWords();
            page = page2;
        } else {
            page = null;
        }
        QuoteMessage.Parsed parsed2 = QuoteMessage.INSTANCE.parse(raw);
        QuoteMessage.Quote quote = parsed2.getQuote();
        if (quote != null) {
            raw = parsed2.getWords();
            if (quote != null) {
                pair = TuplesKt.to(quote.getFrom() == QuoteMessage.From.Mika ? QuoteSource.Mika : QuoteSource.User, quote.getText());
            }
        }
        Pair pair2 = pair;
        UserScreenMessage.Parsed parsed3 = UserScreenMessage.INSTANCE.parse(raw);
        List<String> screens = parsed3.getScreens();
        if (!screens.isEmpty()) {
            raw = parsed3.getWords();
        }
        AttachmentLines.Parsed parsed4 = AttachmentLines.INSTANCE.parse(raw);
        return new ParsedMessage(StringsKt.trim((CharSequence) parsed4.getWords()).toString(), pair2, page, screens, parsed4.getFiles());
    }
}
