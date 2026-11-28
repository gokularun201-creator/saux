package com.wangzan101.mika.browser;

import android.app.DownloadManager;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: BrowserDownloads.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0086@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020$J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150(2\u0006\u0010)\u001a\u00020\u000bH\u0002R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \t*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/browser/BrowserDownloads;", "", "context", "Landroid/content/Context;", "dir", "Ljava/io/File;", "<init>", "(Landroid/content/Context;Ljava/io/File;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "manager", "Landroid/app/DownloadManager;", "ids", "Lcom/wangzan101/mika/browser/DownloadIds;", "authenticated", "Lcom/wangzan101/mika/browser/AuthenticatedBrowserDownloads;", "getAuthenticated", "()Lcom/wangzan101/mika/browser/AuthenticatedBrowserDownloads;", "authenticated$delegate", "Lkotlin/Lazy;", "enqueue", "", ImagesContract.URL, "userAgent", "contentDisposition", "mime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "", "Lcom/wangzan101/mika/browser/BrowserDownload;", "limit", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "", "id", "", "contentUri", "Landroid/net/Uri;", "existingNames", "", "m", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserDownloads {
    private static final String DOWNLOAD = "download";
    private static final String IDS_FILE = "browser_download_ids.txt";
    public static final int LIMIT = 50;
    private final Context app;

    /* JADX INFO: renamed from: authenticated$delegate, reason: from kotlin metadata */
    private final Lazy authenticated;
    private final DownloadIds ids;
    private final DownloadManager manager;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.BrowserDownloads$enqueue$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserDownloads.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.browser.BrowserDownloads", f = "BrowserDownloads.kt", i = {0, 0, 0, 0}, l = {51}, m = "enqueue", n = {ImagesContract.URL, "userAgent", "mime", "suggested"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserDownloads.this.enqueue(null, null, null, null, this);
        }
    }

    public BrowserDownloads(Context context, File dir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Context applicationContext = context.getApplicationContext();
        this.app = applicationContext;
        this.manager = (DownloadManager) applicationContext.getSystemService(DownloadManager.class);
        this.ids = new DownloadIds(new File(dir, IDS_FILE), 0, 2, null);
        this.authenticated = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.browser.BrowserDownloads$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BrowserDownloads.authenticated_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthenticatedBrowserDownloads authenticated_delegate$lambda$0(BrowserDownloads browserDownloads) {
        Context app = browserDownloads.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new AuthenticatedBrowserDownloads(app);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthenticatedBrowserDownloads getAuthenticated() {
        return (AuthenticatedBrowserDownloads) this.authenticated.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object enqueue(String str, String str2, String str3, String str4, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        String strSanitize;
        Object objM9749constructorimpl;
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (!StringsKt.startsWith$default(str, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(str, "https://", false, 2, (Object) null)) {
                return null;
            }
            DownloadNames downloadNames = DownloadNames.INSTANCE;
            String strGuessFileName = URLUtil.guessFileName(str, str3, str4);
            Intrinsics.checkNotNullExpressionValue(strGuessFileName, "guessFileName(...)");
            strSanitize = downloadNames.sanitize(strGuessFileName);
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            BrowserDownloads$enqueue$needsCookies$1 browserDownloads$enqueue$needsCookies$1 = new BrowserDownloads$enqueue$needsCookies$1(str, null);
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = str2;
            anonymousClass1.L$2 = str4;
            anonymousClass1.L$3 = strSanitize;
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(immediate, browserDownloads$enqueue$needsCookies$1, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str5 = (String) anonymousClass1.L$3;
            str4 = (String) anonymousClass1.L$2;
            str2 = (String) anonymousClass1.L$1;
            String str6 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            strSanitize = str5;
            str = str6;
        }
        Boolean bool = (Boolean) objWithContext;
        if (bool != null) {
            if (bool.booleanValue()) {
                return getAuthenticated().enqueue(str, str2, strSanitize, str4);
            }
            DownloadManager downloadManager = this.manager;
            if (downloadManager == null) {
                return null;
            }
            String strUnique = DownloadNames.INSTANCE.unique(strSanitize, existingNames(downloadManager));
            DownloadManager.Request destinationInExternalPublicDir = new DownloadManager.Request(Uri.parse(str)).setTitle(strUnique).setNotificationVisibility(1).setAllowedOverMetered(true).setAllowedOverRoaming(false).setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strUnique);
            if (str4 != null) {
                if (StringsKt.isBlank(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    destinationInExternalPublicDir.setMimeType(str4);
                }
            }
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                destinationInExternalPublicDir.addRequestHeader("User-Agent", str2);
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                BrowserDownloads browserDownloads = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxLong(downloadManager.enqueue(destinationInExternalPublicDir)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            Long l = (Long) objM9749constructorimpl;
            if (l != null) {
                this.ids.add(l.longValue());
                return strUnique;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.BrowserDownloads$list$2, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserDownloads.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/browser/BrowserDownload;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.browser.BrowserDownloads$list$2", f = "BrowserDownloads.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends BrowserDownload>>, Object> {
        final /* synthetic */ int $limit;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$limit = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = BrowserDownloads.this.new AnonymousClass2(this.$limit, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends BrowserDownload>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<BrowserDownload>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<BrowserDownload>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<BrowserDownload> list = BrowserDownloads.this.getAuthenticated().list();
                DownloadManager downloadManager = BrowserDownloads.this.manager;
                if (downloadManager != null) {
                    long[] jArrAll = BrowserDownloads.this.ids.all();
                    if (jArrAll.length == 0) {
                        return CollectionsKt.take(CollectionsKt.sortedWith(list, new Comparator() { // from class: com.wangzan101.mika.browser.BrowserDownloads$list$2$invokeSuspend$$inlined$sortedByDescending$2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(Long.valueOf(((BrowserDownload) t2).getUpdatedAt()), Long.valueOf(((BrowserDownload) t).getUpdatedAt()));
                            }
                        }), this.$limit);
                    }
                    BrowserDownloads browserDownloads = BrowserDownloads.this;
                    int i = this.$limit;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Cursor cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(Arrays.copyOf(jArrAll, jArrAll.length)));
                        try {
                            Cursor cursor = cursorQuery;
                            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
                            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(TerminalActivity.EXTRA_TITLE);
                            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(NotificationCompat.CATEGORY_STATUS);
                            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("bytes_so_far");
                            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("total_size");
                            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("media_type");
                            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(HelperHandoff.KEY_REASON);
                            int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow("last_modified_timestamp");
                            ArrayList arrayList = new ArrayList();
                            while (cursor.moveToNext()) {
                                ArrayList arrayList2 = arrayList;
                                long j = cursor.getLong(columnIndexOrThrow);
                                String string = cursor.getString(columnIndexOrThrow2);
                                if (string == null) {
                                    string = "";
                                }
                                String str = string;
                                if (StringsKt.isBlank(str)) {
                                    str = BrowserDownloads.DOWNLOAD;
                                }
                                arrayList2.add(new BrowserDownload(j, str, cursor.getInt(columnIndexOrThrow3), RangesKt.coerceAtLeast(cursor.getLong(columnIndexOrThrow4), 0L), cursor.getLong(columnIndexOrThrow5), cursor.getString(columnIndexOrThrow6), cursor.getInt(columnIndexOrThrow7), cursor.getLong(columnIndexOrThrow8)));
                                columnIndexOrThrow = columnIndexOrThrow;
                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                columnIndexOrThrow3 = columnIndexOrThrow3;
                                columnIndexOrThrow4 = columnIndexOrThrow4;
                            }
                            DownloadIds downloadIds = browserDownloads.ids;
                            ArrayList arrayList3 = arrayList;
                            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                arrayList4.add(Boxing.boxLong(((BrowserDownload) it.next()).getId()));
                            }
                            downloadIds.pruneMissing(jArrAll, CollectionsKt.toSet(arrayList4));
                            List listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.browser.BrowserDownloads$list$2$invokeSuspend$lambda$6$lambda$5$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return ComparisonsKt.compareValues(Long.valueOf(((BrowserDownload) t2).getId()), Long.valueOf(((BrowserDownload) t).getId()));
                                }
                            }), i);
                            CloseableKt.closeFinally(cursorQuery, null);
                            objM9749constructorimpl = Result.m9749constructorimpl(listTake);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(cursorQuery, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                    }
                    List listEmptyList = CollectionsKt.emptyList();
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = listEmptyList;
                    }
                    return CollectionsKt.take(CollectionsKt.sortedWith(CollectionsKt.plus((Collection) objM9749constructorimpl, (Iterable) list), new Comparator() { // from class: com.wangzan101.mika.browser.BrowserDownloads$list$2$invokeSuspend$$inlined$sortedByDescending$3
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Long.valueOf(((BrowserDownload) t2).getUpdatedAt()), Long.valueOf(((BrowserDownload) t).getUpdatedAt()));
                        }
                    }), this.$limit);
                }
                return CollectionsKt.take(CollectionsKt.sortedWith(list, new Comparator() { // from class: com.wangzan101.mika.browser.BrowserDownloads$list$2$invokeSuspend$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((BrowserDownload) t2).getUpdatedAt()), Long.valueOf(((BrowserDownload) t).getUpdatedAt()));
                    }
                }), this.$limit);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object list$default(BrowserDownloads browserDownloads, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 50;
        }
        return browserDownloads.list(i, continuation);
    }

    public final Object list(int i, Continuation<? super List<BrowserDownload>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, null), continuation);
    }

    public final void remove(long id) {
        if (id < 0) {
            getAuthenticated().remove(id);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            BrowserDownloads browserDownloads = this;
            DownloadManager downloadManager = this.manager;
            Result.m9749constructorimpl(downloadManager != null ? Integer.valueOf(downloadManager.remove(id)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        this.ids.remove(id);
    }

    public final Uri contentUri(long id) {
        Object objM9749constructorimpl;
        if (id < 0) {
            return getAuthenticated().uri(id);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            BrowserDownloads browserDownloads = this;
            DownloadManager downloadManager = this.manager;
            objM9749constructorimpl = Result.m9749constructorimpl(downloadManager != null ? downloadManager.getUriForDownloadedFile(id) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Uri) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final Set<String> existingNames(DownloadManager m) {
        HashSet hashSet = new HashSet();
        try {
            Result.Companion companion = Result.INSTANCE;
            BrowserDownloads browserDownloads = this;
            Cursor cursorQuery = m.query(new DownloadManager.Query());
            try {
                Cursor cursor = cursorQuery;
                int columnIndex = cursor.getColumnIndex(TerminalActivity.EXTRA_TITLE);
                if (columnIndex >= 0) {
                    while (cursor.moveToNext()) {
                        String string = cursor.getString(columnIndex);
                        if (string != null) {
                            hashSet.add(string);
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        return hashSet;
    }
}
