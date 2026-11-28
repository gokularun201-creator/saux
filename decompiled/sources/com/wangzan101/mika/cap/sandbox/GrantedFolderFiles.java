package com.wangzan101.mika.cap.sandbox;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriPermission;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Environment;
import android.os.OperationCanceledException;
import android.os.SystemClock;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.DocumentsContract;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.cap.web.UploadStaging;
import com.wangzan101.mika.core.cap.sandbox.FolderEntry;
import com.wangzan101.mika.core.cap.sandbox.FolderFiles;
import com.wangzan101.mika.core.cap.sandbox.FolderPage;
import com.wangzan101.mika.core.workspace.DeviceFileEntry;
import com.wangzan101.mika.core.workspace.DeviceFileSearchQuery;
import com.wangzan101.mika.core.workspace.DeviceFileSearchResult;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.LongRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: GrantedFolderFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\b\u0007\u0018\u0000 T2\u00020\u0001:\u0004QRSTB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u000fH\u0016J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u000fJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0096@¢\u0006\u0002\u0010#J \u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u001a\u0010(\u001a\u0004\u0018\u00010\u000f2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000fH\u0002J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010!\u001a\u00020\"H\u0002J*\u0010/\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u000f2\u0006\u00102\u001a\u00020,H\u0016J\u0018\u00103\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u001cH\u0002J\u0018\u00105\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00106\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u001cH\u0002J,\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f082\u0006\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010/\u001a\u00020,H\u0002J*\u00109\u001a\u00020.2\u0006\u0010:\u001a\u00020\u00142\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0002J.\u0010<\u001a\u0004\u0018\u00010.2\u0006\u0010:\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u001c\u0010=\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u0010\u0010>\u001a\u00020.2\u0006\u0010?\u001a\u00020@H\u0002J\u001b\u0010A\u001a\u0004\u0018\u00010'*\u00020@2\u0006\u0010B\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010CJ\u0016\u0010D\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010E0E0\fH\u0002J \u0010F\u001a\n \b*\u0004\u0018\u00010\u00140\u00142\u0006\u0010:\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010G\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J!\u0010H\u001a\u0002HI\"\u0004\b\u0000\u0010I2\f\u0010J\u001a\b\u0012\u0004\u0012\u0002HI0KH\u0002¢\u0006\u0002\u0010LJ\u0018\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006U"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles;", "Lcom/wangzan101/mika/core/cap/sandbox/FolderFiles;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "resolver", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "getResolver", "()Landroid/content/ContentResolver;", "grants", "", "Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles$Grant;", "volumeRoot", "", "id", "authorize", "", "uri", "Landroid/net/Uri;", "flags", "", "revoke", "list", "Lcom/wangzan101/mika/core/cap/sandbox/FolderPage;", "path", "read", "", "openForImport", "Ljava/io/InputStream;", "search", "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchResult;", SearchIntents.EXTRA_QUERY, "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;", "(Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signal", "Landroid/os/CancellationSignal;", "deadline", "", "childPath", "parent", "name", "matchesNameAndType", "", "doc", "Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles$Doc;", "write", "content", "expectedHash", "append", "writeBytes", "bytes", "readText", "checkText", "resolveGrant", "Lkotlin/Pair;", "descend", "tree", "parts", "find", "metadata", "row", "cursor", "Landroid/database/Cursor;", "optionalLong", "column", "(Landroid/database/Cursor;Ljava/lang/String;)Ljava/lang/Long;", "permissions", "Landroid/content/UriPermission;", "document", "rootPath", "guarded", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "fail", "", "code", "message", "Grant", "Doc", "SearchDirectory", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GrantedFolderFiles implements FolderFiles {
    private static final int LIST_LIMIT = 200;
    private static final int LOOKUP_LIMIT = 2000;
    private final Context context;
    public static final int $stable = 8;
    private static final Object lock = new Object();
    private static final int accessFlags = 3;
    private static final String[] columns = {"document_id", "_display_name", "mime_type", "flags", "_size", "last_modified"};

    public GrantedFolderFiles(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: compiled from: GrantedFolderFiles.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles$Grant;", "", "uri", "Landroid/net/Uri;", "path", "", "name", "writable", "", "available", "canCreate", "displayLocation", "<init>", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;)V", "getUri", "()Landroid/net/Uri;", "getPath", "()Ljava/lang/String;", "getName", "getWritable", "()Z", "getAvailable", "getCanCreate", "getDisplayLocation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Grant {
        public static final int $stable = 8;
        private final boolean available;
        private final boolean canCreate;
        private final String displayLocation;
        private final String name;
        private final String path;
        private final Uri uri;
        private final boolean writable;

        public static /* synthetic */ Grant copy$default(Grant grant, Uri uri, String str, String str2, boolean z, boolean z2, boolean z3, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                uri = grant.uri;
            }
            if ((i & 2) != 0) {
                str = grant.path;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                str2 = grant.name;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                z = grant.writable;
            }
            boolean z4 = z;
            if ((i & 16) != 0) {
                z2 = grant.available;
            }
            boolean z5 = z2;
            if ((i & 32) != 0) {
                z3 = grant.canCreate;
            }
            boolean z6 = z3;
            if ((i & 64) != 0) {
                str3 = grant.displayLocation;
            }
            return grant.copy(uri, str4, str5, z4, z5, z6, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getWritable() {
            return this.writable;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getAvailable() {
            return this.available;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getCanCreate() {
            return this.canCreate;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getDisplayLocation() {
            return this.displayLocation;
        }

        public final Grant copy(Uri uri, String path, String name, boolean writable, boolean available, boolean canCreate, String displayLocation) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Grant(uri, path, name, writable, available, canCreate, displayLocation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Grant)) {
                return false;
            }
            Grant grant = (Grant) other;
            return Intrinsics.areEqual(this.uri, grant.uri) && Intrinsics.areEqual(this.path, grant.path) && Intrinsics.areEqual(this.name, grant.name) && this.writable == grant.writable && this.available == grant.available && this.canCreate == grant.canCreate && Intrinsics.areEqual(this.displayLocation, grant.displayLocation);
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.uri.hashCode() * 31) + this.path.hashCode()) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.writable)) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.canCreate)) * 31;
            String str = this.displayLocation;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Grant(uri=" + this.uri + ", path=" + this.path + ", name=" + this.name + ", writable=" + this.writable + ", available=" + this.available + ", canCreate=" + this.canCreate + ", displayLocation=" + this.displayLocation + ")";
        }

        public Grant(Uri uri, String path, String name, boolean z, boolean z2, boolean z3, String str) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(name, "name");
            this.uri = uri;
            this.path = path;
            this.name = name;
            this.writable = z;
            this.available = z2;
            this.canCreate = z3;
            this.displayLocation = str;
        }

        public final boolean getAvailable() {
            return this.available;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPath() {
            return this.path;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final boolean getWritable() {
            return this.writable;
        }

        public final boolean getCanCreate() {
            return this.canCreate;
        }

        public final String getDisplayLocation() {
            return this.displayLocation;
        }
    }

    private final ContentResolver getResolver() {
        return this.context.getContentResolver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: GrantedFolderFiles.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014JN\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u00182\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles$Doc;", "", "id", "", "name", "mime", "flags", "", "size", "", "modified", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getName", "getMime", "getFlags", "()I", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModified", "directory", "", "getDirectory", "()Z", "writable", "getWritable", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;)Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles$Doc;", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Doc {
        private final int flags;
        private final String id;
        private final String mime;
        private final Long modified;
        private final String name;
        private final Long size;

        public static /* synthetic */ Doc copy$default(Doc doc, String str, String str2, String str3, int i, Long l, Long l2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = doc.id;
            }
            if ((i2 & 2) != 0) {
                str2 = doc.name;
            }
            String str4 = str2;
            if ((i2 & 4) != 0) {
                str3 = doc.mime;
            }
            String str5 = str3;
            if ((i2 & 8) != 0) {
                i = doc.flags;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                l = doc.size;
            }
            Long l3 = l;
            if ((i2 & 32) != 0) {
                l2 = doc.modified;
            }
            return doc.copy(str, str4, str5, i3, l3, l2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMime() {
            return this.mime;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getFlags() {
            return this.flags;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Long getModified() {
            return this.modified;
        }

        public final Doc copy(String id, String name, String mime, int flags, Long size, Long modified) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(mime, "mime");
            return new Doc(id, name, mime, flags, size, modified);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Doc)) {
                return false;
            }
            Doc doc = (Doc) other;
            return Intrinsics.areEqual(this.id, doc.id) && Intrinsics.areEqual(this.name, doc.name) && Intrinsics.areEqual(this.mime, doc.mime) && this.flags == doc.flags && Intrinsics.areEqual(this.size, doc.size) && Intrinsics.areEqual(this.modified, doc.modified);
        }

        public int hashCode() {
            int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.mime.hashCode()) * 31) + Integer.hashCode(this.flags)) * 31;
            Long l = this.size;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.modified;
            return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
        }

        public String toString() {
            return "Doc(id=" + this.id + ", name=" + this.name + ", mime=" + this.mime + ", flags=" + this.flags + ", size=" + this.size + ", modified=" + this.modified + ")";
        }

        public Doc(String id, String name, String mime, int i, Long l, Long l2) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(mime, "mime");
            this.id = id;
            this.name = name;
            this.mime = mime;
            this.flags = i;
            this.size = l;
            this.modified = l2;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getId() {
            return this.id;
        }

        public final String getMime() {
            return this.mime;
        }

        public final Long getModified() {
            return this.modified;
        }

        public final String getName() {
            return this.name;
        }

        public final Long getSize() {
            return this.size;
        }

        public final boolean getDirectory() {
            return Intrinsics.areEqual(this.mime, "vnd.android.document/directory");
        }

        public final boolean getWritable() {
            return ((getDirectory() ? 8 : 2) & this.flags) != 0;
        }
    }

    public final List<Grant> grants() {
        ArrayList arrayList;
        Doc docMetadata$default;
        String lastPathSegment;
        synchronized (lock) {
            List<UriPermission> listPermissions = permissions();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPermissions, 10));
            for (UriPermission uriPermission : listPermissions) {
                Uri uri = uriPermission.getUri();
                String strGrantedFolderLocation = null;
                try {
                    Intrinsics.checkNotNull(uri);
                    String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
                    Intrinsics.checkNotNullExpressionValue(treeDocumentId, "getTreeDocumentId(...)");
                    Uri uriDocument = document(uri, treeDocumentId);
                    Intrinsics.checkNotNullExpressionValue(uriDocument, "document(...)");
                    docMetadata$default = metadata$default(this, uriDocument, null, 2, null);
                } catch (Exception unused) {
                    docMetadata$default = null;
                }
                boolean z = docMetadata$default != null && docMetadata$default.getDirectory();
                Intrinsics.checkNotNull(uri);
                String strRootPath = rootPath(uri);
                if ((docMetadata$default == null || (lastPathSegment = docMetadata$default.getName()) == null) && (lastPathSegment = uri.getLastPathSegment()) == null) {
                    lastPathSegment = "";
                }
                boolean zIsWritePermission = uriPermission.isWritePermission();
                boolean z2 = z && uriPermission.isWritePermission() && docMetadata$default != null && docMetadata$default.getWritable();
                if (docMetadata$default != null) {
                    if (!docMetadata$default.getDirectory()) {
                        docMetadata$default = null;
                    }
                    if (docMetadata$default != null) {
                        strGrantedFolderLocation = GrantedFolderFilesKt.grantedFolderLocation(uri.getAuthority(), docMetadata$default.getId(), new GrantedFolderFiles$grants$1$1$2$1(this));
                    }
                }
                arrayList2.add(new Grant(uri, strRootPath, lastPathSegment, zIsWritePermission, z, z2, strGrantedFolderLocation));
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String volumeRoot(String id) {
        List<StorageVolume> storageVolumes;
        Object next;
        File directory;
        if (Intrinsics.areEqual(id, "primary")) {
            return Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        try {
            StorageManager storageManager = (StorageManager) this.context.getSystemService(StorageManager.class);
            if (storageManager == null || (storageVolumes = storageManager.getStorageVolumes()) == null) {
                return null;
            }
            Iterator<T> it = storageVolumes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String uuid = ((StorageVolume) next).getUuid();
                if (uuid != null && StringsKt.equals(uuid, id, true)) {
                    break;
                }
            }
            StorageVolume storageVolume = (StorageVolume) next;
            if (storageVolume == null || (directory = storageVolume.getDirectory()) == null) {
                return null;
            }
            return directory.getAbsolutePath();
        } catch (SecurityException unused) {
            return null;
        }
    }

    public final void authorize(final Uri uri, final int flags) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        guarded(new Function0() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GrantedFolderFiles.authorize$lambda$6(uri, this, flags);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit authorize$lambda$6(Uri uri, GrantedFolderFiles grantedFolderFiles, int i) throws SandboxError {
        if (!DocumentsContract.isTreeUri(uri)) {
            grantedFolderFiles.fail("invalid_folder", "Choose a folder using the system picker.");
            throw new KotlinNothingValueException();
        }
        int i2 = i & accessFlags;
        if ((i2 & 1) == 0) {
            grantedFolderFiles.fail("folder_access_denied", "The provider did not grant read access.");
            throw new KotlinNothingValueException();
        }
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        Intrinsics.checkNotNullExpressionValue(treeDocumentId, "getTreeDocumentId(...)");
        Uri uriDocument = grantedFolderFiles.document(uri, treeDocumentId);
        Intrinsics.checkNotNullExpressionValue(uriDocument, "document(...)");
        if (!metadata$default(grantedFolderFiles, uriDocument, null, 2, null).getDirectory()) {
            grantedFolderFiles.fail("invalid_folder", "Choose a folder.");
            throw new KotlinNothingValueException();
        }
        grantedFolderFiles.getResolver().takePersistableUriPermission(uri, i2);
        if ((i2 & 2) == 0) {
            List<UriPermission> listPermissions = grantedFolderFiles.permissions();
            if (!(listPermissions instanceof Collection) || !listPermissions.isEmpty()) {
                for (UriPermission uriPermission : listPermissions) {
                    if (Intrinsics.areEqual(uriPermission.getUri(), uri) && uriPermission.isWritePermission()) {
                        grantedFolderFiles.getResolver().releasePersistableUriPermission(uri, 2);
                        break;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void revoke(Uri uri) {
        Object next;
        Intrinsics.checkNotNullParameter(uri, "uri");
        synchronized (lock) {
            Iterator<T> it = permissions().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((UriPermission) next).getUri(), uri));
            UriPermission uriPermission = (UriPermission) next;
            if (uriPermission != null) {
                getResolver().releasePersistableUriPermission(uri, (uriPermission.isReadPermission() ? 1 : 0) | (uriPermission.isWritePermission() ? 2 : 0));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.FolderFiles
    public FolderPage list(final String path) {
        return (FolderPage) guarded(new Function0() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GrantedFolderFiles.list$lambda$15(path, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FolderPage list$lambda$15(String str, GrantedFolderFiles grantedFolderFiles) throws IOException, SandboxError {
        boolean z;
        FolderEntry folderEntry;
        if (str == null || Intrinsics.areEqual(str, "/folders")) {
            List<Grant> listGrants = grantedFolderFiles.grants();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listGrants, 10));
            for (Grant grant : listGrants) {
                arrayList.add(new FolderEntry(grant.getPath(), grant.getName(), true, grant.getCanCreate(), null, grant.getDisplayLocation(), 16, null));
            }
            return new FolderPage(arrayList, false, 2, null);
        }
        Pair pairResolveGrant$default = resolveGrant$default(grantedFolderFiles, str, false, 2, null);
        Uri uri = (Uri) pairResolveGrant$default.component1();
        Doc docDescend$default = descend$default(grantedFolderFiles, uri, (List) pairResolveGrant$default.component2(), null, 4, null);
        if (!docDescend$default.getDirectory()) {
            grantedFolderFiles.fail("not_a_directory", "The selected path is not a folder.");
            throw new KotlinNothingValueException();
        }
        List<UriPermission> listPermissions = grantedFolderFiles.permissions();
        if (!(listPermissions instanceof Collection) || !listPermissions.isEmpty()) {
            Iterator<T> it = listPermissions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                UriPermission uriPermission = (UriPermission) it.next();
                if (Intrinsics.areEqual(uriPermission.getUri(), uri) && uriPermission.isWritePermission()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        Cursor cursorQuery = grantedFolderFiles.getResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, docDescend$default.getId()), columns, null, null, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                List listCreateListBuilder = CollectionsKt.createListBuilder();
                while (listCreateListBuilder.size() <= 200 && cursor2.moveToNext()) {
                    listCreateListBuilder.add(grantedFolderFiles.row(cursor2));
                }
                List listBuild = CollectionsKt.build(listCreateListBuilder);
                final List list = listBuild;
                Map mapEachCount = GroupingKt.eachCount(new Grouping<Doc, String>() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$list$lambda$15$lambda$14$$inlined$groupingBy$1
                    @Override // kotlin.collections.Grouping
                    public Iterator<GrantedFolderFiles.Doc> sourceIterator() {
                        return list.iterator();
                    }

                    @Override // kotlin.collections.Grouping
                    public String keyOf(GrantedFolderFiles.Doc element) {
                        return element.getName();
                    }
                });
                List<Doc> listTake = CollectionsKt.take(listBuild, 200);
                ArrayList arrayList2 = new ArrayList();
                for (Doc doc : listTake) {
                    String strChildPath = grantedFolderFiles.childPath(str, doc.getName());
                    if (strChildPath != null) {
                        Integer num = (Integer) mapEachCount.get(doc.getName());
                        if (num != null && num.intValue() == 1) {
                            folderEntry = new FolderEntry(strChildPath, doc.getName(), doc.getDirectory(), z && doc.getWritable(), doc.getSize(), null, 32, null);
                        } else {
                            folderEntry = null;
                        }
                    } else {
                        folderEntry = null;
                    }
                    if (folderEntry != null) {
                        arrayList2.add(folderEntry);
                    }
                }
                ArrayList arrayList3 = arrayList2;
                FolderPage folderPage = new FolderPage(arrayList3, cursor2.getExtras().getBoolean("loading") || listBuild.size() > arrayList3.size());
                CloseableKt.closeFinally(cursor, null);
                return folderPage;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        throw new IOException("Cannot list folder");
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.FolderFiles
    public byte[] read(final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return (byte[]) guarded(new Function0() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GrantedFolderFiles.read$lambda$16(this.f$0, path);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] read$lambda$16(GrantedFolderFiles grantedFolderFiles, String str) {
        Pair pairResolveGrant$default = resolveGrant$default(grantedFolderFiles, str, false, 2, null);
        Uri uri = (Uri) pairResolveGrant$default.component1();
        Doc docDescend$default = descend$default(grantedFolderFiles, uri, (List) pairResolveGrant$default.component2(), null, 4, null);
        Uri uriDocument = grantedFolderFiles.document(uri, docDescend$default.getId());
        Intrinsics.checkNotNullExpressionValue(uriDocument, "document(...)");
        return grantedFolderFiles.readText(uriDocument, docDescend$default);
    }

    public final InputStream openForImport(final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return (InputStream) guarded(new Function0() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GrantedFolderFiles.openForImport$lambda$17(this.f$0, path);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream openForImport$lambda$17(GrantedFolderFiles grantedFolderFiles, String str) throws IOException, SandboxError {
        Pair pairResolveGrant$default = resolveGrant$default(grantedFolderFiles, str, false, 2, null);
        Uri uri = (Uri) pairResolveGrant$default.component1();
        Doc docDescend$default = descend$default(grantedFolderFiles, uri, (List) pairResolveGrant$default.component2(), null, 4, null);
        if (docDescend$default.getDirectory()) {
            grantedFolderFiles.fail(WorkspaceFileGate.NOT_A_FILE, "Choose a file inside the granted folder.");
            throw new KotlinNothingValueException();
        }
        if ((docDescend$default.getFlags() & 512) != 0) {
            grantedFolderFiles.fail("virtual_document", "This document has no original byte stream. Export it as a file first.");
            throw new KotlinNothingValueException();
        }
        InputStream inputStreamOpenInputStream = grantedFolderFiles.getResolver().openInputStream(grantedFolderFiles.document(uri, docDescend$default.getId()));
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        throw new IOException("Cannot open document");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$search$2, reason: invalid class name */
    /* JADX INFO: compiled from: GrantedFolderFiles.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$search$2", f = "GrantedFolderFiles.kt", i = {0, 0, 0, 0}, l = {384}, m = "invokeSuspend", n = {"$this$withContext", "signal", "timer", "deadline"}, s = {"L$0", "L$1", "L$2", "J$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeviceFileSearchResult>, Object> {
        final /* synthetic */ DeviceFileSearchQuery $query;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ GrantedFolderFiles this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(DeviceFileSearchQuery deviceFileSearchQuery, GrantedFolderFiles grantedFolderFiles, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$query = deviceFileSearchQuery;
            this.this$0 = grantedFolderFiles;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$query, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DeviceFileSearchResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            int maxEntries;
            int timeoutMs;
            Job job;
            CancellableContinuationImpl cancellableContinuationImpl;
            Object objM9749constructorimpl;
            Object result;
            CancellationException cancellationException;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Long modifiedAfter = this.$query.getModifiedAfter();
                Long modifiedBefore = this.$query.getModifiedBefore();
                int maxDepth = this.$query.getMaxDepth();
                if (maxDepth < 0 || maxDepth >= 11 || 1 > (maxEntries = this.$query.getMaxEntries()) || maxEntries >= 5001 || 1 > (timeoutMs = this.$query.getTimeoutMs()) || timeoutMs >= 5001 || ((modifiedAfter != null && modifiedAfter.longValue() < 0) || ((modifiedBefore != null && modifiedBefore.longValue() < 0) || (modifiedAfter != null && modifiedBefore != null && modifiedAfter.longValue() > modifiedBefore.longValue())))) {
                    this.this$0.fail("invalid", "Invalid search limits or modification time range.");
                    throw new KotlinNothingValueException();
                }
                final CancellationSignal cancellationSignal = new CancellationSignal();
                final long jElapsedRealtime = SystemClock.elapsedRealtime() + ((long) this.$query.getTimeoutMs());
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getDefault(), null, new GrantedFolderFiles$search$2$timer$1(this.$query, cancellationSignal, null), 2, null);
                try {
                    final GrantedFolderFiles grantedFolderFiles = this.this$0;
                    final DeviceFileSearchQuery deviceFileSearchQuery = this.$query;
                    this.L$0 = coroutineScope;
                    this.L$1 = cancellationSignal;
                    this.L$2 = jobLaunch$default;
                    this.L$3 = grantedFolderFiles;
                    this.L$4 = deviceFileSearchQuery;
                    this.J$0 = jElapsedRealtime;
                    this.label = 1;
                    CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                    cancellableContinuationImpl2.initCancellability();
                    CancellableContinuationImpl cancellableContinuationImpl3 = cancellableContinuationImpl2;
                    cancellableContinuationImpl3.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$search$2$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable th) {
                            cancellationSignal.cancel();
                        }
                    });
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuationImpl = cancellableContinuationImpl3;
                        try {
                            objM9749constructorimpl = Result.m9749constructorimpl((DeviceFileSearchResult) grantedFolderFiles.guarded(new Function0<DeviceFileSearchResult>() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$search$2$1$2$1
                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final DeviceFileSearchResult invoke() {
                                    return grantedFolderFiles.search(deviceFileSearchQuery, cancellationSignal, jElapsedRealtime);
                                }
                            }));
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cancellableContinuationImpl = cancellableContinuationImpl3;
                    }
                    cancellableContinuationImpl.resumeWith(objM9749constructorimpl);
                    result = cancellableContinuationImpl2.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    job = jobLaunch$default;
                } catch (Throwable th3) {
                    th = th3;
                    job = jobLaunch$default;
                    cancellationException = null;
                    Job.DefaultImpls.cancel$default(job, cancellationException, 1, (Object) cancellationException);
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                job = (Job) this.L$2;
                try {
                    ResultKt.throwOnFailure(obj);
                    result = obj;
                } catch (Throwable th4) {
                    th = th4;
                    cancellationException = null;
                    Job.DefaultImpls.cancel$default(job, cancellationException, 1, (Object) cancellationException);
                    throw th;
                }
            }
            try {
                DeviceFileSearchResult deviceFileSearchResult = (DeviceFileSearchResult) result;
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                return deviceFileSearchResult;
            } catch (Throwable th5) {
                th = th5;
                cancellationException = null;
                Job.DefaultImpls.cancel$default(job, cancellationException, 1, (Object) cancellationException);
                throw th;
            }
        }
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.FolderFiles
    public Object search(DeviceFileSearchQuery deviceFileSearchQuery, Continuation<? super DeviceFileSearchResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(deviceFileSearchQuery, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: GrantedFolderFiles.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles$SearchDirectory;", "", "id", "", "path", "level", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getPath", "getLevel", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class SearchDirectory {
        private final String id;
        private final int level;
        private final String path;

        public static /* synthetic */ SearchDirectory copy$default(SearchDirectory searchDirectory, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = searchDirectory.id;
            }
            if ((i2 & 2) != 0) {
                str2 = searchDirectory.path;
            }
            if ((i2 & 4) != 0) {
                i = searchDirectory.level;
            }
            return searchDirectory.copy(str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        public final SearchDirectory copy(String id, String path, int level) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(path, "path");
            return new SearchDirectory(id, path, level);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchDirectory)) {
                return false;
            }
            SearchDirectory searchDirectory = (SearchDirectory) other;
            return Intrinsics.areEqual(this.id, searchDirectory.id) && Intrinsics.areEqual(this.path, searchDirectory.path) && this.level == searchDirectory.level;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.path.hashCode()) * 31) + Integer.hashCode(this.level);
        }

        public String toString() {
            return "SearchDirectory(id=" + this.id + ", path=" + this.path + ", level=" + this.level + ")";
        }

        public SearchDirectory(String id, String path, int i) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(path, "path");
            this.id = id;
            this.path = path;
            this.level = i;
        }

        public final String getId() {
            return this.id;
        }

        public final int getLevel() {
            return this.level;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:124:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x018a A[Catch: all -> 0x0215, PHI: r20
  0x018a: PHI (r20v5 ??) = (r20v10 ??), (r20v11 ??) binds: [B:57:0x0171, B:59:0x0188] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0215, blocks: (B:29:0x00dd, B:31:0x00e2, B:32:0x00e9, B:34:0x00ef, B:36:0x00fa, B:41:0x0106, B:43:0x011e, B:44:0x0123, B:46:0x012d, B:47:0x014a, B:49:0x0156, B:51:0x015c, B:53:0x0162, B:55:0x0168, B:56:0x016d, B:58:0x0173, B:60:0x018a, B:62:0x01b1, B:66:0x01bc, B:68:0x01c2, B:70:0x01cc, B:72:0x01d6, B:73:0x01e9, B:75:0x01ed, B:78:0x01fb), top: B:109:0x00dd }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r12v9, types: [kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.wangzan101.mika.cap.sandbox.GrantedFolderFiles] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r4v9, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r8v11, types: [long] */
    public final DeviceFileSearchResult search(DeviceFileSearchQuery query, CancellationSignal signal, long deadline) throws IOException, SandboxError {
        ?? r4;
        ?? r5;
        ArrayDeque arrayDeque;
        CancellationSignal cancellationSignal = signal;
        long j = deadline;
        ArrayList arrayList = new ArrayList();
        Long modifiedAfter = query.getModifiedAfter();
        ?? LongValue = modifiedAfter != null ? modifiedAfter.longValue() : Long.MIN_VALUE;
        Long modifiedBefore = query.getModifiedBefore();
        long jLongValue = modifiedBefore != null ? modifiedBefore.longValue() : Long.MAX_VALUE;
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            search$checkTime(j, cancellationSignal);
            Pair pairResolveGrant$default = resolveGrant$default(this, query.getPath(), false, 2, null);
            r4 = (Uri) pairResolveGrant$default.component1();
            Doc docDescend = descend(r4, (List) pairResolveGrant$default.component2(), cancellationSignal);
            try {
                if (!docDescend.getDirectory()) {
                    fail("not_a_directory", "Choose a directory to search.");
                    throw new KotlinNothingValueException();
                }
                ArrayDeque arrayDeque2 = new ArrayDeque();
                ?? r18 = objectRef;
                try {
                    ?? r19 = intRef;
                    try {
                        arrayDeque2.add(new SearchDirectory(docDescend.getId(), query.getPath(), 0));
                        boolean z = true;
                        Set setMutableSetOf = SetsKt.mutableSetOf(docDescend.getId());
                        ?? r6 = r4;
                        ?? r12 = LongValue;
                        r18 = r18;
                        r19 = r19;
                        while (!arrayDeque2.isEmpty()) {
                            search$checkTime(j, cancellationSignal);
                            SearchDirectory searchDirectory = (SearchDirectory) arrayDeque2.removeFirst();
                            ArrayDeque arrayDeque3 = arrayDeque2;
                            ?? r24 = r6;
                            boolean z2 = z;
                            ?? r25 = r18;
                            ?? r20 = r12;
                            LongValue = r19;
                            Set set = setMutableSetOf;
                            try {
                                Cursor cursorQuery = getResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(r6, searchDirectory.getId()), columns, null, null, null, signal);
                                if (cursorQuery != null) {
                                    Cursor cursor = cursorQuery;
                                    try {
                                        Cursor cursor2 = cursor;
                                        if (cursor2.getExtras().getBoolean("loading")) {
                                            r4 = r25;
                                            try {
                                                r4.element = "provider_loading";
                                                r5 = r4;
                                            } catch (Throwable th) {
                                                th = th;
                                                Throwable th2 = th;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    CloseableKt.closeFinally(cursor, th2);
                                                    throw th3;
                                                }
                                            }
                                        } else {
                                            r5 = r25;
                                        }
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        while (cursor2.moveToNext()) {
                                            search$checkTime(j, cancellationSignal);
                                            if (LongValue.element >= query.getMaxEntries()) {
                                                DeviceFileSearchResult deviceFileSearchResultSearch$result = search$result(r5, arrayList, LongValue, "max_entries");
                                                CloseableKt.closeFinally(cursor, null);
                                                return deviceFileSearchResultSearch$result;
                                            }
                                            LongValue.element++;
                                            Doc docRow = row(cursor2);
                                            final String strChildPath = childPath(searchDirectory.getPath(), docRow.getName());
                                            if (strChildPath == null) {
                                                r5.element = "invalid_entry_name";
                                            } else {
                                                if (!linkedHashSet.add(docRow.getName())) {
                                                    CollectionsKt.removeAll((List) arrayList, new Function1() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$$ExternalSyntheticLambda1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(GrantedFolderFiles.search$lambda$20$lambda$18(strChildPath, (DeviceFileEntry) obj));
                                                        }
                                                    });
                                                    arrayDeque = arrayDeque3;
                                                    CollectionsKt.removeAll((List) arrayDeque, new Function1() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$$ExternalSyntheticLambda2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(GrantedFolderFiles.search$lambda$20$lambda$19(strChildPath, (GrantedFolderFiles.SearchDirectory) obj));
                                                        }
                                                    });
                                                    r5.element = "ambiguous_file";
                                                    r20 = r20;
                                                } else {
                                                    arrayDeque = arrayDeque3;
                                                    ?? r21 = r20;
                                                    if (matchesNameAndType(docRow, query)) {
                                                        if (docRow.getModified() == null && (query.getModifiedAfter() != null || query.getModifiedBefore() != null)) {
                                                            r5.element = "modified_time_unavailable";
                                                            r21 = r20;
                                                        } else {
                                                            ?? r22 = r20;
                                                            if (docRow.getModified() != null) {
                                                                ?? r8 = r20;
                                                                ?? r23 = r8;
                                                                r22 = r23;
                                                                r21 = r23;
                                                                if (new LongRange(r8, jLongValue).contains(docRow.getModified().longValue())) {
                                                                    arrayList.add(new DeviceFileEntry(docRow.getName(), strChildPath, docRow.getDirectory(), docRow.getSize(), docRow.getModified()));
                                                                    r21 = r22;
                                                                    if (arrayList.size() >= 100) {
                                                                        DeviceFileSearchResult deviceFileSearchResultSearch$result2 = search$result(r5, arrayList, LongValue, "max_results");
                                                                        CloseableKt.closeFinally(cursor, null);
                                                                        return deviceFileSearchResultSearch$result2;
                                                                    }
                                                                }
                                                            } else {
                                                                arrayList.add(new DeviceFileEntry(docRow.getName(), strChildPath, docRow.getDirectory(), docRow.getSize(), docRow.getModified()));
                                                                r21 = r22;
                                                                if (arrayList.size() >= 100) {
                                                                    DeviceFileSearchResult deviceFileSearchResultSearch$result3 = search$result(r5, arrayList, LongValue, "max_results");
                                                                    CloseableKt.closeFinally(cursor, null);
                                                                    return deviceFileSearchResultSearch$result3;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (docRow.getDirectory() && set.add(docRow.getId())) {
                                                        if (searchDirectory.getLevel() < query.getMaxDepth()) {
                                                            arrayDeque.addLast(new SearchDirectory(docRow.getId(), strChildPath, searchDirectory.getLevel() + 1));
                                                        } else if (r5.element == null) {
                                                            r5.element = "max_depth";
                                                        }
                                                    }
                                                    cancellationSignal = signal;
                                                    j = deadline;
                                                    r20 = r21;
                                                }
                                                arrayDeque3 = arrayDeque;
                                                cursor2 = cursor2;
                                            }
                                        }
                                        ArrayDeque arrayDeque4 = arrayDeque3;
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(cursor, null);
                                        cancellationSignal = signal;
                                        j = deadline;
                                        r18 = r5;
                                        arrayDeque2 = arrayDeque4;
                                        r19 = LongValue;
                                        setMutableSetOf = set;
                                        z = z2;
                                        r12 = r20;
                                        r6 = r24;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r4 = r25;
                                    }
                                } else {
                                    throw new IOException("Cannot search folder");
                                }
                            } catch (OperationCanceledException unused) {
                                r4 = r25;
                            }
                        }
                        ?? r7 = r18;
                        ?? r13 = r19;
                        search$checkTime(j, cancellationSignal);
                        return search$result$default(r7, arrayList, r13, null, 8, null);
                    } catch (OperationCanceledException unused2) {
                        r4 = r18;
                        LongValue = r19;
                    }
                } catch (OperationCanceledException unused3) {
                    LongValue = intRef;
                    r4 = r18;
                }
            } catch (OperationCanceledException unused4) {
            }
        } catch (OperationCanceledException unused5) {
            r4 = objectRef;
            LongValue = intRef;
        }
        return search$result(r4, arrayList, LongValue, "timeout");
    }

    private static final DeviceFileSearchResult search$result(Ref.ObjectRef<String> objectRef, List<DeviceFileEntry> list, Ref.IntRef intRef, String str) {
        return new DeviceFileSearchResult(list, intRef.element, str != null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ DeviceFileSearchResult search$result$default(Ref.ObjectRef objectRef, List list, Ref.IntRef intRef, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            str = (String) objectRef.element;
        }
        return search$result(objectRef, list, intRef, str);
    }

    private static final void search$checkTime(long j, CancellationSignal cancellationSignal) {
        if (SystemClock.elapsedRealtime() >= j) {
            throw new OperationCanceledException();
        }
        cancellationSignal.throwIfCanceled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean search$lambda$20$lambda$18(String str, DeviceFileEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getPath(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean search$lambda$20$lambda$19(String str, SearchDirectory it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getPath(), str);
    }

    private final String childPath(String parent, String name) {
        if (StringsKt.contains$default((CharSequence) name, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            return null;
        }
        String str = parent + "/" + name;
        try {
            FolderFiles.INSTANCE.parts(str);
            return str;
        } catch (SandboxError unused) {
            return null;
        }
    }

    private final boolean matchesNameAndType(Doc doc, DeviceFileSearchQuery query) {
        if (doc.getDirectory() && !query.getIncludeDirectories()) {
            return false;
        }
        String name = query.getName();
        if (name != null && (!StringsKt.contains((CharSequence) doc.getName(), (CharSequence) name, true))) {
            return false;
        }
        String extension = query.getExtension();
        String str = extension;
        return str == null || str.length() == 0 || StringsKt.endsWith(doc.getName(), new StringBuilder(".").append(StringsKt.trimStart(extension, '.')).toString(), true);
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.FolderFiles
    public byte[] write(final String path, final byte[] content, final String expectedHash, final boolean append) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(content, "content");
        return (byte[]) guarded(new Function0() { // from class: com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GrantedFolderFiles.write$lambda$24(this.f$0, content, path, expectedHash, append);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    public static final byte[] write$lambda$24(GrantedFolderFiles grantedFolderFiles, byte[] bArr, String str, String str2, boolean z) throws IOException, SandboxError {
        byte[] text;
        Uri uriCreateDocument;
        boolean zEquals;
        String str3;
        grantedFolderFiles.checkText(bArr);
        Pair<Uri, List<String>> pairResolveGrant = grantedFolderFiles.resolveGrant(str, true);
        Uri uriComponent1 = pairResolveGrant.component1();
        List<String> listComponent2 = pairResolveGrant.component2();
        if (listComponent2.isEmpty()) {
            grantedFolderFiles.fail(WorkspaceFileGate.NOT_A_FILE, "Choose a file inside the granted folder.");
            throw new KotlinNothingValueException();
        }
        Doc docDescend$default = descend$default(grantedFolderFiles, uriComponent1, CollectionsKt.dropLast(listComponent2, 1), null, 4, null);
        if (!docDescend$default.getDirectory()) {
            grantedFolderFiles.fail("not_a_directory", "The parent must be an existing folder.");
            throw new KotlinNothingValueException();
        }
        String str4 = (String) CollectionsKt.last((List) listComponent2);
        Doc docFind$default = find$default(grantedFolderFiles, uriComponent1, docDescend$default.getId(), str4, null, 8, null);
        if (docFind$default == null) {
            text = null;
        } else {
            if (!docFind$default.getWritable() || docFind$default.getDirectory()) {
                grantedFolderFiles.fail("folder_access_denied", "This file cannot be changed.");
                throw new KotlinNothingValueException();
            }
            Uri uriDocument = grantedFolderFiles.document(uriComponent1, docFind$default.getId());
            Intrinsics.checkNotNullExpressionValue(uriDocument, "document(...)");
            text = grantedFolderFiles.readText(uriDocument, docFind$default);
        }
        if (text != null && (str2 == null || !Intrinsics.areEqual(FolderFiles.INSTANCE.hash(text), str2))) {
            grantedFolderFiles.fail("file_changed", "Read the current file and use its sha256 before updating it. Nothing was written.");
            throw new KotlinNothingValueException();
        }
        if (text == null && str2 != null) {
            grantedFolderFiles.fail("file_changed", "The previously read file no longer exists. Nothing was written.");
            throw new KotlinNothingValueException();
        }
        if (z && text != null) {
            bArr = ArraysKt.plus(text, bArr);
        }
        grantedFolderFiles.checkText(bArr);
        if (docFind$default == null && !docDescend$default.getWritable()) {
            grantedFolderFiles.fail("folder_access_denied", "This folder cannot create files.");
            throw new KotlinNothingValueException();
        }
        grantedFolderFiles.resolveGrant(str, true);
        if (docFind$default == null || (uriCreateDocument = grantedFolderFiles.document(uriComponent1, docFind$default.getId())) == null) {
            uriCreateDocument = DocumentsContract.createDocument(grantedFolderFiles.getResolver(), grantedFolderFiles.document(uriComponent1, docDescend$default.getId()), StringsKt.endsWith(str4, ".md", true) ? "text/markdown" : "text/plain", str4);
            if (uriCreateDocument == null) {
                grantedFolderFiles.fail("folder_write_failed", "The file could not be created.");
                throw new KotlinNothingValueException();
            }
        }
        try {
            try {
                if (!Intrinsics.areEqual(metadata$default(grantedFolderFiles, uriCreateDocument, null, 2, null).getName(), str4)) {
                    grantedFolderFiles.fail("folder_name_changed", "The provider changed the requested file name.");
                    throw new KotlinNothingValueException();
                }
                grantedFolderFiles.writeBytes(uriCreateDocument, bArr);
                if (Arrays.equals(grantedFolderFiles.readText(uriCreateDocument, metadata$default(grantedFolderFiles, uriCreateDocument, null, 2, null)), bArr)) {
                    return bArr;
                }
                throw new IOException("Read-back mismatch");
            } catch (Exception unused) {
                zEquals = false;
                if (zEquals) {
                    str3 = "Saving failed; the previous contents were preserved.";
                } else {
                    str3 = "Saving failed and the file may have changed. Read it before trying again.";
                }
                grantedFolderFiles.fail("folder_write_failed", str3);
                throw new KotlinNothingValueException();
            }
        } catch (Exception unused2) {
            if (text == null) {
                zEquals = DocumentsContract.deleteDocument(grantedFolderFiles.getResolver(), uriCreateDocument);
            } else {
                grantedFolderFiles.writeBytes(uriCreateDocument, text);
                zEquals = Arrays.equals(grantedFolderFiles.readText(uriCreateDocument, metadata$default(grantedFolderFiles, uriCreateDocument, null, 2, null)), text);
            }
            if (zEquals) {
                str3 = "Saving failed; the previous contents were preserved.";
            } else {
                str3 = "Saving failed and the file may have changed. Read it before trying again.";
            }
            grantedFolderFiles.fail("folder_write_failed", str3);
            throw new KotlinNothingValueException();
        }
    }

    private final void writeBytes(Uri uri, byte[] bytes) throws IOException {
        OutputStream outputStreamOpenOutputStream = getResolver().openOutputStream(uri, "wt");
        if (outputStreamOpenOutputStream == null) {
            throw new IOException("No output stream");
        }
        OutputStream outputStream = outputStreamOpenOutputStream;
        try {
            OutputStream outputStream2 = outputStream;
            outputStream2.write(bytes);
            outputStream2.flush();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(outputStream, th);
                throw th2;
            }
        }
    }

    private final byte[] readText(Uri uri, Doc doc) throws IOException, SandboxError {
        if (doc.getDirectory()) {
            fail(WorkspaceFileGate.NOT_A_FILE, "List this folder instead of reading it as a file.");
            throw new KotlinNothingValueException();
        }
        Long size = doc.getSize();
        if ((size != null ? size.longValue() : 0L) > 1048576) {
            fail(UploadStaging.FILE_TOO_LARGE, "Granted-folder text files are limited to 1 MiB.");
            throw new KotlinNothingValueException();
        }
        InputStream inputStreamOpenInputStream = getResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            InputStream inputStream = inputStreamOpenInputStream;
            try {
                InputStream inputStream2 = inputStream;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStream2.read(bArr);
                    if (i >= 0) {
                        if (byteArrayOutputStream.size() + i > 1048576) {
                            fail(UploadStaging.FILE_TOO_LARGE, "Granted-folder text files are limited to 1 MiB.");
                            throw new KotlinNothingValueException();
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(inputStream, null);
                        if (byteArray != null) {
                            checkText(byteArray);
                            return byteArray;
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        }
        throw new IOException("No input stream");
    }

    private final void checkText(byte[] bytes) throws SandboxError {
        if (bytes.length > 1048576) {
            fail(UploadStaging.FILE_TOO_LARGE, "Granted-folder text files are limited to 1 MiB.");
            throw new KotlinNothingValueException();
        }
        for (byte b : bytes) {
            if (b == 0) {
                fail("not_text", "Only UTF-8 text files are supported in granted folders.");
                throw new KotlinNothingValueException();
            }
        }
        try {
            Charsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bytes));
        } catch (CharacterCodingException unused) {
            fail("not_text", "Only UTF-8 text files are supported in granted folders.");
            throw new KotlinNothingValueException();
        }
    }

    static /* synthetic */ Pair resolveGrant$default(GrantedFolderFiles grantedFolderFiles, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return grantedFolderFiles.resolveGrant(str, z);
    }

    private final Pair<Uri, List<String>> resolveGrant(String path, boolean write) throws SandboxError {
        Object next;
        Uri uri;
        List<String> listParts = FolderFiles.INSTANCE.parts(path);
        Iterator<T> it = permissions().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            uri = ((UriPermission) next).getUri();
            Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
        } while (!Intrinsics.areEqual(rootPath(uri), "/folders/" + CollectionsKt.first((List) listParts)));
        UriPermission uriPermission = (UriPermission) next;
        if (uriPermission == null) {
            fail("folder_access_denied", "Folder access was removed. Ask the user to choose the folder again in Mika settings.");
            throw new KotlinNothingValueException();
        }
        if (!uriPermission.isReadPermission() || (write && !uriPermission.isWritePermission())) {
            fail("folder_access_denied", "The folder is not authorized for this operation.");
            throw new KotlinNothingValueException();
        }
        return TuplesKt.to(uriPermission.getUri(), CollectionsKt.drop(listParts, 1));
    }

    static /* synthetic */ Doc descend$default(GrantedFolderFiles grantedFolderFiles, Uri uri, List list, CancellationSignal cancellationSignal, int i, Object obj) {
        if ((i & 4) != 0) {
            cancellationSignal = null;
        }
        return grantedFolderFiles.descend(uri, list, cancellationSignal);
    }

    private final Doc descend(Uri tree, List<String> parts, CancellationSignal signal) throws IOException, SandboxError {
        String treeDocumentId = DocumentsContract.getTreeDocumentId(tree);
        Intrinsics.checkNotNullExpressionValue(treeDocumentId, "getTreeDocumentId(...)");
        Uri uriDocument = document(tree, treeDocumentId);
        Intrinsics.checkNotNullExpressionValue(uriDocument, "document(...)");
        Doc docMetadata = metadata(uriDocument, signal);
        for (String str : parts) {
            if (!docMetadata.getDirectory()) {
                fail("not_a_directory", "A path segment is not a folder.");
                throw new KotlinNothingValueException();
            }
            docMetadata = find(tree, docMetadata.getId(), str, signal);
            if (docMetadata == null) {
                fail(WorkspaceFileGate.FILE_NOT_FOUND, "The file or folder does not exist.");
                throw new KotlinNothingValueException();
            }
        }
        return docMetadata;
    }

    static /* synthetic */ Doc find$default(GrantedFolderFiles grantedFolderFiles, Uri uri, String str, String str2, CancellationSignal cancellationSignal, int i, Object obj) {
        if ((i & 8) != 0) {
            cancellationSignal = null;
        }
        return grantedFolderFiles.find(uri, str, str2, cancellationSignal);
    }

    private final Doc find(Uri tree, String parent, String name, CancellationSignal signal) throws IOException {
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(tree, parent);
        Bundle bundle = new Bundle();
        bundle.putString("android:query-arg-display-name", name);
        Cursor cursorQuery = getResolver().query(uriBuildChildDocumentsUriUsingTree, columns, bundle, signal);
        if (cursorQuery == null) {
            throw new IOException("Cannot list folder");
        }
        Cursor cursor = cursorQuery;
        try {
            int i = 0;
            Doc doc = null;
            while (cursorQuery.moveToNext()) {
                if (signal != null) {
                    signal.throwIfCanceled();
                }
                i++;
                if (i > 2000) {
                    fail("folder_too_large", "This folder has too many entries; choose a smaller subfolder.");
                    throw new KotlinNothingValueException();
                }
                Doc docRow = row(cursorQuery);
                if (Intrinsics.areEqual(docRow.getName(), name)) {
                    if (doc != null) {
                        fail("ambiguous_file", "Several files have this name; rename them in the file manager first.");
                        throw new KotlinNothingValueException();
                    }
                    doc = docRow;
                }
            }
            if (cursorQuery.getExtras().getBoolean("loading")) {
                fail("provider_loading", "The folder is still loading. Try again.");
                throw new KotlinNothingValueException();
            }
            CloseableKt.closeFinally(cursor, null);
            return doc;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor, th);
                throw th2;
            }
        }
    }

    private final Doc metadata(Uri uri, CancellationSignal signal) throws IOException {
        Cursor cursorQuery = getResolver().query(uri, columns, null, null, null, signal);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (!cursor2.moveToFirst()) {
                    throw new IOException("Missing document");
                }
                Doc docRow = row(cursor2);
                CloseableKt.closeFinally(cursor, null);
                if (docRow != null) {
                    return docRow;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        throw new IOException("Cannot read metadata");
    }

    static /* synthetic */ Doc metadata$default(GrantedFolderFiles grantedFolderFiles, Uri uri, CancellationSignal cancellationSignal, int i, Object obj) {
        if ((i & 2) != 0) {
            cancellationSignal = null;
        }
        return grantedFolderFiles.metadata(uri, cancellationSignal);
    }

    private final Doc row(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndexOrThrow("document_id"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("_display_name"));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return new Doc(string, string2, string3, cursor.getInt(cursor.getColumnIndexOrThrow("flags")), optionalLong(cursor, "_size"), optionalLong(cursor, "last_modified"));
    }

    private final Long optionalLong(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0 || cursor.isNull(columnIndex)) {
            return null;
        }
        Long lValueOf = Long.valueOf(cursor.getLong(columnIndex));
        if (lValueOf.longValue() >= 0) {
            return lValueOf;
        }
        return null;
    }

    private final List<UriPermission> permissions() {
        List<UriPermission> persistedUriPermissions = getResolver().getPersistedUriPermissions();
        Intrinsics.checkNotNullExpressionValue(persistedUriPermissions, "getPersistedUriPermissions(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : persistedUriPermissions) {
            UriPermission uriPermission = (UriPermission) obj;
            if (DocumentsContract.isTreeUri(uriPermission.getUri()) && uriPermission.isReadPermission()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final Uri document(Uri tree, String id) {
        return DocumentsContract.buildDocumentUriUsingTree(tree, id);
    }

    private final String rootPath(Uri uri) {
        FolderFiles.Companion companion = FolderFiles.INSTANCE;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return "/folders/" + StringsKt.take(companion.hash(bytes), 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T guarded(Function0<? extends T> block) {
        T tInvoke;
        synchronized (lock) {
            try {
                try {
                    tInvoke = block.invoke();
                } catch (IOException unused) {
                    fail("folder_io", "The folder could not be accessed. Check that it is still available.");
                    throw new KotlinNothingValueException();
                }
            } catch (SandboxError e) {
                throw e;
            } catch (SecurityException unused2) {
                fail("folder_access_denied", "The folder permission was removed or the provider denied access.");
                throw new KotlinNothingValueException();
            }
        }
        return tInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Void fail(String code, String message) throws SandboxError {
        throw new SandboxError(code, message, true);
    }
}
