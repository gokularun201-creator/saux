package com.wangzan101.mika.export;

import android.content.Context;
import android.net.Uri;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.core.export.ExportBackend;
import com.wangzan101.mika.core.export.ExportBlock;
import com.wangzan101.mika.core.export.ExportContent;
import com.wangzan101.mika.core.export.ExportDocument;
import com.wangzan101.mika.core.export.ExportFormat;
import com.wangzan101.mika.core.export.ExportLabels;
import com.wangzan101.mika.core.export.ExportManifest;
import com.wangzan101.mika.core.export.ExportPhase;
import com.wangzan101.mika.core.export.ExportPresentation;
import com.wangzan101.mika.core.export.ExportProgress;
import com.wangzan101.mika.core.export.ExportRegistry;
import com.wangzan101.mika.core.export.ExportSelection;
import com.wangzan101.mika.core.export.ExportWarning;
import com.wangzan101.mika.core.export.ManifestContent;
import com.wangzan101.mika.core.export.ManifestConversation;
import com.wangzan101.mika.core.export.ManifestCounts;
import com.wangzan101.mika.core.export.ManifestEntry;
import com.wangzan101.mika.core.export.ManifestSelection;
import com.wangzan101.mika.core.export.ManifestWarning;
import com.wangzan101.mika.core.export.json.JsonExportBackend;
import com.wangzan101.mika.core.export.markdown.MarkdownExportBackend;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: ExportRuntime.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002?@B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJb\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001fH\u0086@¢\u0006\u0002\u0010\"J<\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u000bH\u0002J\u0013\u0010+\u001a\u0004\u0018\u00010,*\u00020-H\u0002¢\u0006\u0002\u0010.J2\u0010/\u001a\u00020!2\u0006\u00100\u001a\u0002012\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020!0\u001fH\u0082@¢\u0006\u0002\u00104J6\u00105\u001a\u0002032\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020!\u0018\u00010\u001fH\u0082@¢\u0006\u0002\u0010:J&\u0010;\u001a\u0002032\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010<\u001a\u000203H\u0082@¢\u0006\u0002\u0010=J\b\u0010>\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/wangzan101/mika/export/ExportRuntime;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "labels", "Lcom/wangzan101/mika/core/export/ExportLabels;", "registry", "Lcom/wangzan101/mika/core/export/ExportRegistry;", "formats", "", "Lcom/wangzan101/mika/core/export/ExportFormat;", "export", "Lcom/wangzan101/mika/export/ExportOutcome;", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/export/ConversationExportSource;", TerminalActivity.EXTRA_TITLE, "", "selection", "Lcom/wangzan101/mika/core/export/ExportSelection;", "content", "Lcom/wangzan101/mika/core/export/ExportContent;", "presentation", "Lcom/wangzan101/mika/core/export/ExportPresentation;", "formatId", "destination", "Landroid/net/Uri;", "bundle", "", "onProgress", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/export/ExportProgress;", "", "(Lcom/wangzan101/mika/export/ConversationExportSource;Ljava/lang/String;Lcom/wangzan101/mika/core/export/ExportSelection;Lcom/wangzan101/mika/core/export/ExportContent;Lcom/wangzan101/mika/core/export/ExportPresentation;Ljava/lang/String;Landroid/net/Uri;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "manifest", "Lcom/wangzan101/mika/core/export/ExportManifest;", "document", "Lcom/wangzan101/mika/core/export/ExportDocument;", "entries", "Lcom/wangzan101/mika/core/export/ManifestEntry;", "warnings", "Lcom/wangzan101/mika/core/export/ExportWarning;", "turnIndex", "", "Lcom/wangzan101/mika/core/export/ExportBlock;", "(Lcom/wangzan101/mika/core/export/ExportBlock;)Ljava/lang/Integer;", "copyToDestination", "file", "Ljava/io/File;", NotificationCompat.CATEGORY_PROGRESS, "", "(Ljava/io/File;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copy", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "(Ljava/io/InputStream;Ljava/io/OutputStream;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyLimited", "max", "(Ljava/io/InputStream;Ljava/io/OutputStream;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "language", "AssetTooLarge", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExportRuntime {

    @Deprecated
    public static final long MAX_ASSET_BYTES = 52428800;

    @Deprecated
    public static final long MAX_TOTAL_ASSETS = 209715200;
    private final Context context;
    private final ExportLabels labels;
    private final ExportRegistry registry;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ExportRuntime.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/export/ExportRuntime$AssetTooLarge;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class AssetTooLarge extends Exception {
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.export.ExportRuntime$copyToDestination$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExportRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.export.ExportRuntime", f = "ExportRuntime.kt", i = {}, l = {179}, m = "copyToDestination", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExportRuntime.this.copyToDestination(null, null, null, this);
        }
    }

    public ExportRuntime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        ExportLabels exportLabelsOf = ExportLabelsUi.INSTANCE.of(context);
        this.labels = exportLabelsOf;
        this.registry = new ExportRegistry(CollectionsKt.listOf((Object[]) new ExportFormat[]{new ExportFormat("markdown", "export_format_markdown", "text/markdown", "md", null, 16, null), new ExportFormat("json", "export_format_json", "application/json", "json", null, 16, null)}), CollectionsKt.listOf((Object[]) new ExportBackend[]{new MarkdownExportBackend(exportLabelsOf), new JsonExportBackend()}));
    }

    public final List<ExportFormat> formats() {
        return this.registry.formats();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.export.ExportRuntime$export$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExportRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/export/ExportOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.export.ExportRuntime$export$2", f = "ExportRuntime.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {77, 83, 102, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 134}, m = "invokeSuspend", n = {"backend", "staging", "temp", "staging", "temp", "document", "staging", "temp", "document", "warnings", "sink", "totalAssets", "asset", "target", "index$iv", "remaining", "staging", "temp", "document", "warnings", "sink", "totalAssets", "asset", "target", "index$iv", "staging", "temp", "warnings", "entries", "bytes"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$10", "L$11", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExportOutcome>, Object> {
        final /* synthetic */ boolean $bundle;
        final /* synthetic */ ExportContent $content;
        final /* synthetic */ Uri $destination;
        final /* synthetic */ String $formatId;
        final /* synthetic */ Function1<ExportProgress, Unit> $onProgress;
        final /* synthetic */ ExportPresentation $presentation;
        final /* synthetic */ ExportSelection $selection;
        final /* synthetic */ ConversationExportSource $source;
        final /* synthetic */ String $title;
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, Function1<? super ExportProgress, Unit> function1, ConversationExportSource conversationExportSource, ExportSelection exportSelection, String str2, ExportContent exportContent, ExportPresentation exportPresentation, boolean z, Uri uri, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$formatId = str;
            this.$onProgress = function1;
            this.$source = conversationExportSource;
            this.$selection = exportSelection;
            this.$title = str2;
            this.$content = exportContent;
            this.$presentation = exportPresentation;
            this.$bundle = z;
            this.$destination = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExportRuntime.this.new AnonymousClass2(this.$formatId, this.$onProgress, this.$source, this.$selection, this.$title, this.$content, this.$presentation, this.$bundle, this.$destination, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExportOutcome> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:112:0x04aa A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:113:0x04ab  */
        /* JADX WARN: Code duplicated, block: B:285:0x03a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:50:0x02aa A[Catch: all -> 0x0836, TryCatch #10 {all -> 0x0836, blocks: (B:48:0x02a4, B:50:0x02aa, B:52:0x02b2, B:53:0x02b5, B:55:0x02e5, B:56:0x02fa, B:58:0x030b, B:60:0x032b, B:61:0x034b, B:63:0x035d, B:65:0x036e, B:67:0x0374, B:69:0x0379, B:217:0x0784, B:219:0x078e, B:225:0x07cb, B:220:0x07b3, B:222:0x07bf, B:224:0x07c7, B:232:0x0826, B:233:0x082d, B:234:0x082e, B:235:0x0835), top: B:264:0x02a4 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x02b2 A[Catch: all -> 0x0836, TryCatch #10 {all -> 0x0836, blocks: (B:48:0x02a4, B:50:0x02aa, B:52:0x02b2, B:53:0x02b5, B:55:0x02e5, B:56:0x02fa, B:58:0x030b, B:60:0x032b, B:61:0x034b, B:63:0x035d, B:65:0x036e, B:67:0x0374, B:69:0x0379, B:217:0x0784, B:219:0x078e, B:225:0x07cb, B:220:0x07b3, B:222:0x07bf, B:224:0x07c7, B:232:0x0826, B:233:0x082d, B:234:0x082e, B:235:0x0835), top: B:264:0x02a4 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x02e5 A[Catch: all -> 0x0836, TryCatch #10 {all -> 0x0836, blocks: (B:48:0x02a4, B:50:0x02aa, B:52:0x02b2, B:53:0x02b5, B:55:0x02e5, B:56:0x02fa, B:58:0x030b, B:60:0x032b, B:61:0x034b, B:63:0x035d, B:65:0x036e, B:67:0x0374, B:69:0x0379, B:217:0x0784, B:219:0x078e, B:225:0x07cb, B:220:0x07b3, B:222:0x07bf, B:224:0x07c7, B:232:0x0826, B:233:0x082d, B:234:0x082e, B:235:0x0835), top: B:264:0x02a4 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x02fa A[Catch: all -> 0x0836, TryCatch #10 {all -> 0x0836, blocks: (B:48:0x02a4, B:50:0x02aa, B:52:0x02b2, B:53:0x02b5, B:55:0x02e5, B:56:0x02fa, B:58:0x030b, B:60:0x032b, B:61:0x034b, B:63:0x035d, B:65:0x036e, B:67:0x0374, B:69:0x0379, B:217:0x0784, B:219:0x078e, B:225:0x07cb, B:220:0x07b3, B:222:0x07bf, B:224:0x07c7, B:232:0x0826, B:233:0x082d, B:234:0x082e, B:235:0x0835), top: B:264:0x02a4 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x030b A[Catch: all -> 0x0836, TryCatch #10 {all -> 0x0836, blocks: (B:48:0x02a4, B:50:0x02aa, B:52:0x02b2, B:53:0x02b5, B:55:0x02e5, B:56:0x02fa, B:58:0x030b, B:60:0x032b, B:61:0x034b, B:63:0x035d, B:65:0x036e, B:67:0x0374, B:69:0x0379, B:217:0x0784, B:219:0x078e, B:225:0x07cb, B:220:0x07b3, B:222:0x07bf, B:224:0x07c7, B:232:0x0826, B:233:0x082d, B:234:0x082e, B:235:0x0835), top: B:264:0x02a4 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x032b A[Catch: all -> 0x0836, TRY_LEAVE, TryCatch #10 {all -> 0x0836, blocks: (B:48:0x02a4, B:50:0x02aa, B:52:0x02b2, B:53:0x02b5, B:55:0x02e5, B:56:0x02fa, B:58:0x030b, B:60:0x032b, B:61:0x034b, B:63:0x035d, B:65:0x036e, B:67:0x0374, B:69:0x0379, B:217:0x0784, B:219:0x078e, B:225:0x07cb, B:220:0x07b3, B:222:0x07bf, B:224:0x07c7, B:232:0x0826, B:233:0x082d, B:234:0x082e, B:235:0x0835), top: B:264:0x02a4 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0385 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:73:0x0386  */
        /* JADX WARN: Code duplicated, block: B:86:0x0409  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v66, types: [com.wangzan101.mika.core.export.ExportPackage] */
        /* JADX WARN: Type inference failed for: r0v74, types: [com.wangzan101.mika.core.export.ExportPackage] */
        /* JADX WARN: Type inference failed for: r14v10 */
        /* JADX WARN: Type inference failed for: r14v12 */
        /* JADX WARN: Type inference failed for: r14v14, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r14v23 */
        /* JADX WARN: Type inference failed for: r14v25 */
        /* JADX WARN: Type inference failed for: r14v3 */
        /* JADX WARN: Type inference failed for: r14v32 */
        /* JADX WARN: Type inference failed for: r14v35 */
        /* JADX WARN: Type inference failed for: r14v36 */
        /* JADX WARN: Type inference failed for: r14v37 */
        /* JADX WARN: Type inference failed for: r14v38 */
        /* JADX WARN: Type inference failed for: r14v39 */
        /* JADX WARN: Type inference failed for: r14v5 */
        /* JADX WARN: Type inference failed for: r14v7 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Type inference failed for: r1v29, types: [java.io.File, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v30 */
        /* JADX WARN: Type inference failed for: r1v32 */
        /* JADX WARN: Type inference failed for: r1v33 */
        /* JADX WARN: Type inference failed for: r1v34 */
        /* JADX WARN: Type inference failed for: r1v39 */
        /* JADX WARN: Type inference failed for: r1v40 */
        /* JADX WARN: Type inference failed for: r1v43 */
        /* JADX WARN: Type inference failed for: r1v44 */
        /* JADX WARN: Type inference failed for: r1v45 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r26v15 */
        /* JADX WARN: Type inference failed for: r26v3 */
        /* JADX WARN: Type inference failed for: r26v32 */
        /* JADX WARN: Type inference failed for: r26v35 */
        /* JADX WARN: Type inference failed for: r26v36 */
        /* JADX WARN: Type inference failed for: r26v4 */
        /* JADX WARN: Type inference failed for: r2v29, types: [com.wangzan101.mika.core.export.ExportPackage] */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r4v64 */
        /* JADX WARN: Type inference failed for: r4v77 */
        /* JADX WARN: Type inference failed for: r4v78 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r5v17 */
        /* JADX WARN: Type inference failed for: r5v20 */
        /* JADX WARN: Type inference failed for: r5v44 */
        /* JADX WARN: Type inference failed for: r5v46 */
        /* JADX WARN: Type inference failed for: r5v53 */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v66, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r5v73 */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference failed for: r5v84 */
        /* JADX WARN: Type inference failed for: r6v37, types: [com.wangzan101.mika.core.export.ExportPackage] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x04ab -> B:295:0x04b9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x03ba -> B:209:0x0770). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r41) {
            /*
                Method dump skipped, instruction units count: 2134
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.export.ExportRuntime.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(Function1 function1, long j) {
            function1.invoke(new ExportProgress(ExportPhase.Delivering, 0, 0, j));
            return Unit.INSTANCE;
        }
    }

    public final Object export(ConversationExportSource conversationExportSource, String str, ExportSelection exportSelection, ExportContent exportContent, ExportPresentation exportPresentation, String str2, Uri uri, boolean z, Function1<? super ExportProgress, Unit> function1, Continuation<? super ExportOutcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str2, function1, conversationExportSource, exportSelection, str, exportContent, exportPresentation, z, uri, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExportManifest manifest(ExportDocument document, ExportSelection selection, ExportContent content, List<ManifestEntry> entries, List<ExportWarning> warnings) {
        String string = Instant.ofEpochMilli(document.getMeta().getExportedAtMs()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ManifestConversation manifestConversation = new ManifestConversation(document.getMeta().getConversationId(), document.getMeta().getTitle());
        List<ExportBlock> blocks = document.getBlocks();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = blocks.iterator();
        while (it.hasNext()) {
            Integer numTurnIndex = turnIndex((ExportBlock) it.next());
            if (numTurnIndex != null) {
                arrayList.add(numTurnIndex);
            }
        }
        ManifestSelection manifestSelection = new ManifestSelection(CollectionsKt.distinct(arrayList).size(), document.getBlocks().size(), selection.getAllSelected());
        boolean includeToolSteps = content.getIncludeToolSteps();
        boolean includeAttachments = content.getIncludeAttachments();
        boolean includeScreens = content.getIncludeScreens();
        boolean includeTimestamps = content.getIncludeTimestamps();
        boolean includeModel = content.getIncludeModel();
        String lowerCase = content.getRedaction().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ManifestContent manifestContent = new ManifestContent(includeToolSteps, includeAttachments, includeScreens, includeTimestamps, includeModel, lowerCase);
        int size = document.getBlocks().size();
        List<ExportBlock> blocks2 = document.getBlocks();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : blocks2) {
            if (obj instanceof ExportBlock.Answer) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        int size2 = 0;
        while (it2.hasNext()) {
            size2 += ((ExportBlock.Answer) it2.next()).getToolSteps().size();
        }
        ManifestCounts manifestCounts = new ManifestCounts(size, size2, document.getAssets().size());
        List<ExportWarning> list = warnings;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ExportWarning exportWarning : list) {
            arrayList3.add(new ManifestWarning(exportWarning.getCode(), exportWarning.getDetail()));
        }
        return new ExportManifest((String) null, 0, BuildConfig.VERSION_NAME, string, manifestConversation, manifestSelection, manifestContent, manifestCounts, entries, arrayList3, 3, (DefaultConstructorMarker) null);
    }

    private final Integer turnIndex(ExportBlock exportBlock) {
        return StringsKt.toIntOrNull(StringsKt.substringBefore$default(StringsKt.drop(exportBlock.mo7615getIdEqi0ijg(), 1), Soundex.SILENT_MARKER, (String) null, 2, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.wangzan101.mika.export.ExportRuntime] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable, java.lang.Object] */
    public final Object copyToDestination(File file, Uri uri, Function1<? super Long, Unit> function1, Continuation<? super Unit> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        OutputStream outputStream;
        Throwable th;
        Closeable closeable;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objCopy = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objCopy);
                JobKt.ensureActive(anonymousClass1.get$context());
                OutputStream outputStreamOpenOutputStream = this.context.getContentResolver().openOutputStream(uri, "wt");
                if (outputStreamOpenOutputStream == null) {
                    throw new IOException("cannot open destination");
                }
                outputStream = outputStreamOpenOutputStream;
                try {
                    OutputStream outputStream2 = outputStream;
                    FileInputStream fileInputStream = new FileInputStream((File) file);
                    try {
                        anonymousClass1.L$0 = outputStream;
                        anonymousClass1.L$1 = fileInputStream;
                        anonymousClass1.label = 1;
                        objCopy = copy(fileInputStream, outputStream2, function1, anonymousClass1);
                        if (objCopy == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        closeable = fileInputStream;
                        file = outputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = fileInputStream;
                        file = outputStream;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(outputStream, th);
                        throw th4;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) anonymousClass1.L$1;
                file = (Closeable) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objCopy);
                    file = file;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th6;
                    }
                }
            }
            ((Number) objCopy).longValue();
            CloseableKt.closeFinally(closeable, null);
            CloseableKt.closeFinally(file, null);
            return Unit.INSTANCE;
        } catch (Throwable th7) {
            th = th7;
            outputStream = file;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object copy$default(ExportRuntime exportRuntime, InputStream inputStream, OutputStream outputStream, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        return exportRuntime.copy(inputStream, outputStream, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object copy(InputStream inputStream, OutputStream outputStream, Function1<? super Long, Unit> function1, Continuation<? super Long> continuation) throws IOException {
        byte[] bArr = new byte[65536];
        long j = 0;
        while (true) {
            JobKt.ensureActive(continuation.get$context());
            int i = inputStream.read(bArr);
            if (i >= 0) {
                outputStream.write(bArr, 0, i);
                j += (long) i;
                if (function1 != null) {
                    function1.invoke(Boxing.boxLong(j));
                }
            } else {
                return Boxing.boxLong(j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object copyLimited(InputStream inputStream, OutputStream outputStream, long j, Continuation<? super Long> continuation) throws AssetTooLarge, IOException {
        byte[] bArr = new byte[65536];
        long j2 = 0;
        while (true) {
            JobKt.ensureActive(continuation.get$context());
            int i = inputStream.read(bArr);
            if (i < 0) {
                return Boxing.boxLong(j2);
            }
            j2 += (long) i;
            if (j2 > j) {
                throw new AssetTooLarge();
            }
            outputStream.write(bArr, 0, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String language() {
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return language;
    }

    /* JADX INFO: compiled from: ExportRuntime.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/export/ExportRuntime$Companion;", "", "<init>", "()V", "MAX_ASSET_BYTES", "", "MAX_TOTAL_ASSETS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
