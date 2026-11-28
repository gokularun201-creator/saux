package com.wangzan101.mika.browser;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.net.NetProxy;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: AuthenticatedBrowserDownloads.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000 /2\u00020\u0001:\u0002./B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\nJ\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"J\u000e\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0013J\u000e\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0013J\u0010\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0014H\u0002J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\fH\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019¨\u00060"}, d2 = {"Lcom/wangzan101/mika/browser/AuthenticatedBrowserDownloads;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "resolver", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "packageName", "", "collection", "Landroid/net/Uri;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "client", "Lokhttp3/OkHttpClient;", "transfers", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/wangzan101/mika/browser/AuthenticatedBrowserDownloads$Transfer;", "cleanInterrupted", "Lkotlin/Result;", "", "getCleanInterrupted-d1pmJ48", "()Ljava/lang/Object;", "cleanInterrupted$delegate", "Lkotlin/Lazy;", "enqueue", ImagesContract.URL, "userAgent", "name", "mime", "list", "", "Lcom/wangzan101/mika/browser/BrowserDownload;", "remove", "id", "uri", "download", "transfer", "delete", "queryArgs", "Landroid/os/Bundle;", "pending", "", "Transfer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticatedBrowserDownloads {

    /* JADX INFO: renamed from: cleanInterrupted$delegate, reason: from kotlin metadata */
    private final Lazy cleanInterrupted;
    private final OkHttpClient client;
    private final Uri collection;
    private final String packageName;
    private final ContentResolver resolver;
    private final CoroutineScope scope;
    private final ConcurrentHashMap<Long, Transfer> transfers;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final String DIRECTORY = Environment.DIRECTORY_DOWNLOADS + "/Mika Browser/";
    private static final String[] COLUMNS = {"_id", "_display_name", "_size", "mime_type", "date_added"};

    public AuthenticatedBrowserDownloads(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.resolver = context.getContentResolver();
        this.packageName = context.getPackageName();
        Uri contentUri = MediaStore.Downloads.getContentUri("external_primary");
        Intrinsics.checkNotNullExpressionValue(contentUri, "getContentUri(...)");
        this.collection = contentUri;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.client = BrowserDownloadHttpKt.browserDownloadClient(NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null), new Function1() { // from class: com.wangzan101.mika.browser.AuthenticatedBrowserDownloads$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthenticatedBrowserDownloads.client$lambda$0((String) obj);
            }
        });
        this.transfers = new ConcurrentHashMap<>();
        this.cleanInterrupted = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.browser.AuthenticatedBrowserDownloads$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AuthenticatedBrowserDownloads.cleanInterrupted_delegate$lambda$5(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String client$lambda$0(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return (String) BuildersKt.runBlocking(Dispatchers.getMain().getImmediate(), new AuthenticatedBrowserDownloads$client$1$1(url, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AuthenticatedBrowserDownloads.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/browser/AuthenticatedBrowserDownloads$Transfer;", "", "uri", "Landroid/net/Uri;", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "initial", "Lcom/wangzan101/mika/browser/BrowserDownload;", "<init>", "(Landroid/net/Uri;Lokhttp3/Call;Lcom/wangzan101/mika/browser/BrowserDownload;)V", "getUri", "()Landroid/net/Uri;", "getCall", "()Lokhttp3/Call;", "item", "getItem", "()Lcom/wangzan101/mika/browser/BrowserDownload;", "setItem", "(Lcom/wangzan101/mika/browser/BrowserDownload;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Transfer {
        private final Call call;
        private volatile BrowserDownload item;
        private final Uri uri;

        public Transfer(Uri uri, Call call, BrowserDownload initial) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(initial, "initial");
            this.uri = uri;
            this.call = call;
            this.item = initial;
        }

        public final Call getCall() {
            return this.call;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final BrowserDownload getItem() {
            return this.item;
        }

        public final void setItem(BrowserDownload browserDownload) {
            Intrinsics.checkNotNullParameter(browserDownload, "<set-?>");
            this.item = browserDownload;
        }
    }

    /* JADX INFO: renamed from: getCleanInterrupted-d1pmJ48, reason: not valid java name */
    private final Object m6705getCleanInterruptedd1pmJ48() {
        return ((Result) this.cleanInterrupted.getValue()).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result cleanInterrupted_delegate$lambda$5(AuthenticatedBrowserDownloads authenticatedBrowserDownloads) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            List listEmptyList = null;
            Cursor cursorQuery = authenticatedBrowserDownloads.resolver.query(authenticatedBrowserDownloads.collection, new String[]{"_id"}, authenticatedBrowserDownloads.queryArgs(true), null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    List listCreateListBuilder = CollectionsKt.createListBuilder();
                    while (cursor2.moveToNext()) {
                        listCreateListBuilder.add(Long.valueOf(cursor2.getLong(0)));
                    }
                    List listBuild = CollectionsKt.build(listCreateListBuilder);
                    CloseableKt.closeFinally(cursor, null);
                    listEmptyList = listBuild;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                Uri uriWithAppendedId = ContentUris.withAppendedId(authenticatedBrowserDownloads.collection, ((Number) it.next()).longValue());
                Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                authenticatedBrowserDownloads.delete(uriWithAppendedId);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        return Result.m9748boximpl(objM9749constructorimpl);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e8  */
    public final String enqueue(String url, String userAgent, String name, String mime) {
        Object obj;
        Object objM9749constructorimpl;
        Object obj2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            AuthenticatedBrowserDownloads authenticatedBrowserDownloads = this;
            m6705getCleanInterruptedd1pmJ48();
            OkHttpClient okHttpClient = this.client;
            Request.Builder builderUrl = new Request.Builder().url(url);
            if (!StringsKt.isBlank(userAgent)) {
                builderUrl.header("User-Agent", userAgent);
            }
            Call callNewCall = okHttpClient.newCall(builderUrl.build());
            ContentResolver contentResolver = this.resolver;
            Uri uri = this.collection;
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", name);
            contentValues.put("relative_path", DIRECTORY);
            contentValues.put("is_pending", (Integer) 1);
            if (mime != null) {
                String str = !StringsKt.isBlank(mime) ? mime : null;
                if (str != null) {
                    contentValues.put("mime_type", str);
                }
            }
            Unit unit = Unit.INSTANCE;
            Uri uriInsert = contentResolver.insert(uri, contentValues);
            if (uriInsert == null) {
                return null;
            }
            long j = -ContentUris.parseId(uriInsert);
            try {
                Transfer transfer = new Transfer(uriInsert, callNewCall, new BrowserDownload(j, name, 2, 0L, -1L, mime, 0, System.currentTimeMillis()));
                this.transfers.put(Long.valueOf(j), transfer);
                obj = null;
                try {
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AuthenticatedBrowserDownloads$enqueue$1$1(this, transfer, null), 3, null);
                    objM9749constructorimpl = Result.m9749constructorimpl(name);
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                obj = null;
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                obj2 = obj;
            } else {
                obj2 = objM9749constructorimpl;
            }
            return (String) obj2;
        } catch (Throwable th3) {
            th = th3;
            obj = null;
        }
        Result.Companion companion3 = Result.INSTANCE;
        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj2 = obj;
        } else {
            obj2 = objM9749constructorimpl;
        }
        return (String) obj2;
    }

    public final List<BrowserDownload> list() {
        Object objM9749constructorimpl;
        m6705getCleanInterruptedd1pmJ48();
        Collection<Transfer> collectionValues = this.transfers.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<Transfer> collection = collectionValues;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((Transfer) it.next()).getItem());
        }
        ArrayList arrayList2 = arrayList;
        try {
            Result.Companion companion = Result.INSTANCE;
            AuthenticatedBrowserDownloads authenticatedBrowserDownloads = this;
            int i = 0;
            List listEmptyList = null;
            Cursor cursorQuery = this.resolver.query(this.collection, COLUMNS, queryArgs(false), null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    List listCreateListBuilder = CollectionsKt.createListBuilder();
                    while (cursor2.moveToNext()) {
                        long j = cursor2.getLong(2);
                        long j2 = -cursor2.getLong(i);
                        String string = cursor2.getString(1);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        listCreateListBuilder.add(new BrowserDownload(j2, string, 8, j, j, cursor2.getString(3), 0, cursor2.getLong(4) * ((long) 1000)));
                        i = 0;
                    }
                    List listBuild = CollectionsKt.build(listCreateListBuilder);
                    CloseableKt.closeFinally(cursor, null);
                    listEmptyList = listBuild;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            objM9749constructorimpl = Result.m9749constructorimpl(listEmptyList);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        List listEmptyList2 = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList2;
        }
        List listPlus = CollectionsKt.plus((Collection) objM9749constructorimpl, (Iterable) arrayList2);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listPlus) {
            if (hashSet.add(Long.valueOf(((BrowserDownload) obj).getId()))) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    public final void remove(long id) {
        Transfer transfer = this.transfers.get(Long.valueOf(id));
        if (transfer == null) {
            delete(uri(id));
            return;
        }
        synchronized (transfer) {
            transfer.getCall().cancel();
            this.transfers.remove(Long.valueOf(id), transfer);
            delete(transfer.getUri());
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Uri uri(long id) {
        Uri uriWithAppendedId = ContentUris.withAppendedId(this.collection, -id);
        Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
        return uriWithAppendedId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:64:0x0130 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0131 A[Catch: all -> 0x01c7, TRY_ENTER, TryCatch #3 {, blocks: (B:61:0x0123, B:65:0x0131, B:66:0x016d, B:68:0x0173, B:70:0x0184, B:71:0x0188, B:72:0x01a5, B:74:0x01ab, B:75:0x01c3), top: B:85:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0173 A[Catch: all -> 0x01c7, TryCatch #3 {, blocks: (B:61:0x0123, B:65:0x0131, B:66:0x016d, B:68:0x0173, B:70:0x0184, B:71:0x0188, B:72:0x01a5, B:74:0x01ab, B:75:0x01c3), top: B:85:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ab A[Catch: all -> 0x01c7, LOOP:2: B:72:0x01a5->B:74:0x01ab, LOOP_END, TryCatch #3 {, blocks: (B:61:0x0123, B:65:0x0131, B:66:0x016d, B:68:0x0173, B:70:0x0184, B:71:0x0188, B:72:0x01a5, B:74:0x01ab, B:75:0x01c3), top: B:85:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x016d A[SYNTHETIC] */
    public final void download(Transfer transfer) {
        ArrayList arrayList;
        long id = transfer.getItem().getId();
        try {
            Response responseExecute = transfer.getCall().execute();
            try {
                Response response = responseExecute;
                ResponseBody responseBodyBody = response.body();
                if (!response.isSuccessful() || responseBodyBody == null) {
                    throw new IOException("Download HTTP " + response.code());
                }
                BrowserDownload item = transfer.getItem();
                transfer.setItem(item.copy((239 & 1) != 0 ? item.id : 0L, (239 & 2) != 0 ? item.title : null, (239 & 4) != 0 ? item.status : 0, (239 & 8) != 0 ? item.soFar : 0L, (239 & 16) != 0 ? item.total : responseBodyBody.getContentLength(), (239 & 32) != 0 ? item.mime : null, (239 & 64) != 0 ? item.reason : 0, (239 & 128) != 0 ? item.updatedAt : 0L));
                OutputStream outputStreamOpenOutputStream = this.resolver.openOutputStream(transfer.getUri());
                if (outputStreamOpenOutputStream != null) {
                    OutputStream outputStream = outputStreamOpenOutputStream;
                    try {
                        OutputStream outputStream2 = outputStream;
                        InputStream inputStreamByteStream = responseBodyBody.byteStream();
                        try {
                            InputStream inputStream = inputStreamByteStream;
                            byte[] bArr = new byte[65536];
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i < 0) {
                                    break;
                                }
                                outputStream2.write(bArr, 0, i);
                                BrowserDownload item2 = transfer.getItem();
                                transfer.setItem(item2.copy((239 & 1) != 0 ? item2.id : 0L, (239 & 2) != 0 ? item2.title : null, (239 & 4) != 0 ? item2.status : 0, (239 & 8) != 0 ? item2.soFar : transfer.getItem().getSoFar() + ((long) i), (239 & 16) != 0 ? item2.total : 0L, (239 & 32) != 0 ? item2.mime : null, (239 & 64) != 0 ? item2.reason : 0, (239 & 128) != 0 ? item2.updatedAt : 0L));
                                try {
                                    throw th;
                                } catch (Throwable th) {
                                    CloseableKt.closeFinally(outputStream, th);
                                    throw th;
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStreamByteStream, null);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(outputStream, null);
                            Unit unit3 = Unit.INSTANCE;
                            CloseableKt.closeFinally(responseExecute, null);
                            synchronized (transfer) {
                                if (transfer.getCall().getCanceled()) {
                                    return;
                                }
                                ContentResolver contentResolver = this.resolver;
                                Uri uri = transfer.getUri();
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("is_pending", (Integer) 0);
                                Unit unit4 = Unit.INSTANCE;
                                if (contentResolver.update(uri, contentValues, null, null) != 1) {
                                    throw new IOException("Cannot publish download");
                                }
                                this.transfers.remove(Long.valueOf(id), transfer);
                                return;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(inputStreamByteStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                throw new IOException("Cannot open download");
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    CloseableKt.closeFinally(responseExecute, th5);
                    throw th6;
                }
            }
        } catch (Exception unused) {
            synchronized (transfer) {
                if (this.transfers.get(Long.valueOf(id)) != transfer) {
                    return;
                }
                delete(transfer.getUri());
                BrowserDownload item3 = transfer.getItem();
                transfer.setItem(item3.copy((239 & 1) != 0 ? item3.id : 0L, (239 & 2) != 0 ? item3.title : null, (239 & 4) != 0 ? item3.status : 16, (239 & 8) != 0 ? item3.soFar : 0L, (239 & 16) != 0 ? item3.total : 0L, (239 & 32) != 0 ? item3.mime : null, (239 & 64) != 0 ? item3.reason : PointerIconCompat.TYPE_WAIT, (239 & 128) != 0 ? item3.updatedAt : 0L));
                Collection<Transfer> collectionValues = this.transfers.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    if (((Transfer) obj).getItem().getFailed()) {
                        arrayList.add(obj);
                    }
                }
                for (Transfer transfer2 : CollectionsKt.drop(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.browser.AuthenticatedBrowserDownloads$download$lambda$25$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((AuthenticatedBrowserDownloads.Transfer) t2).getItem().getUpdatedAt()), Long.valueOf(((AuthenticatedBrowserDownloads.Transfer) t).getItem().getUpdatedAt()));
                    }
                }), 50)) {
                    this.transfers.remove(Long.valueOf(transfer2.getItem().getId()), transfer2);
                }
                Unit unit5 = Unit.INSTANCE;
            }
        }
        synchronized (transfer) {
            if (this.transfers.get(Long.valueOf(id)) != transfer) {
                return;
            }
            delete(transfer.getUri());
            BrowserDownload item4 = transfer.getItem();
            transfer.setItem(item4.copy((239 & 1) != 0 ? item4.id : 0L, (239 & 2) != 0 ? item4.title : null, (239 & 4) != 0 ? item4.status : 16, (239 & 8) != 0 ? item4.soFar : 0L, (239 & 16) != 0 ? item4.total : 0L, (239 & 32) != 0 ? item4.mime : null, (239 & 64) != 0 ? item4.reason : PointerIconCompat.TYPE_WAIT, (239 & 128) != 0 ? item4.updatedAt : 0L));
            Collection<Transfer> collectionValues2 = this.transfers.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (((Transfer) obj).getItem().getFailed()) {
                    arrayList.add(obj);
                }
            }
            while (r0.hasNext()) {
                this.transfers.remove(Long.valueOf(transfer2.getItem().getId()), transfer2);
            }
            Unit unit6 = Unit.INSTANCE;
        }
    }

    private final void delete(Uri uri) {
        try {
            Result.Companion companion = Result.INSTANCE;
            AuthenticatedBrowserDownloads authenticatedBrowserDownloads = this;
            Result.m9749constructorimpl(Integer.valueOf(this.resolver.delete(uri, null, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final Bundle queryArgs(boolean pending) {
        Bundle bundle = new Bundle();
        bundle.putString("android:query-arg-sql-selection", "relative_path=? AND owner_package_name=? AND is_pending=?");
        String[] strArr = new String[3];
        strArr[0] = DIRECTORY;
        strArr[1] = this.packageName;
        strArr[2] = pending ? "1" : "0";
        bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
        if (pending) {
            bundle.putInt("android:query-arg-match-pending", 1);
        }
        return bundle;
    }

    /* JADX INFO: compiled from: AuthenticatedBrowserDownloads.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/browser/AuthenticatedBrowserDownloads$Companion;", "", "<init>", "()V", "DIRECTORY", "", "getDIRECTORY", "()Ljava/lang/String;", "COLUMNS", "", "getCOLUMNS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getDIRECTORY() {
            return AuthenticatedBrowserDownloads.DIRECTORY;
        }

        public final String[] getCOLUMNS() {
            return AuthenticatedBrowserDownloads.COLUMNS;
        }
    }
}
