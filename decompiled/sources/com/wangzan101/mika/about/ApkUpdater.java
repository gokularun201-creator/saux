package com.wangzan101.mika.about;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.database.Cursor;
import android.net.Network;
import android.net.Uri;
import android.os.Environment;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.net.ProxyAddress;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: ApkUpdater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u001bH\u0002J\u001a\u0010\u001f\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010#\u001a\u00020 J\u0006\u0010$\u001a\u00020 J\u000e\u0010%\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0018\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001a\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\u0012\u0010.\u001a\b\u0012\u0004\u0012\u0002000/*\u00020*H\u0002J\u0012\u00101\u001a\b\u0012\u0004\u0012\u0002000/*\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u00063"}, d2 = {"Lcom/wangzan101/mika/about/ApkUpdater;", "", "context", "Landroid/content/Context;", "net", "Lcom/wangzan101/mika/core/net/NetProxy;", "mirrorSettings", "Lkotlin/Function0;", "Lcom/wangzan101/mika/about/MirrorSettings;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/core/net/NetProxy;Lkotlin/jvm/functions/Function0;)V", "manager", "Landroid/app/DownloadManager;", "kotlin.jvm.PlatformType", "prefs", "Landroid/content/SharedPreferences;", "directory", "Ljava/io/File;", "getDirectory", "()Ljava/io/File;", "file", "getFile", "viaApp", "", "getViaApp", "()Z", "state", "Lcom/wangzan101/mika/about/ApkDownloadState;", "release", "Lcom/wangzan101/mika/about/ReleaseInfo;", "recorded", "download", "", "wifi", "Landroid/net/Network;", "cancel", "dropInstalled", "installIntent", "Landroid/content/Intent;", "verifyApk", "target", "archiveInfo", "Landroid/content/pm/PackageInfo;", "flags", "", "installedInfo", "signers", "", "", "signerHistory", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApkUpdater {

    @Deprecated
    public static final int SIGNING_FLAGS = 134217792;
    private final Context context;
    private final DownloadManager manager;
    private final Function0<MirrorSettings> mirrorSettings;
    private final NetProxy net;
    private final SharedPreferences prefs;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<ProxiedApkDownload> proxied$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.about.ApkUpdater$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ApkUpdater.proxied_delegate$lambda$9();
        }
    });

    public ApkUpdater(Context context, NetProxy net, Function0<MirrorSettings> mirrorSettings) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(net, "net");
        Intrinsics.checkNotNullParameter(mirrorSettings, "mirrorSettings");
        this.context = context;
        this.net = net;
        this.mirrorSettings = mirrorSettings;
        this.manager = (DownloadManager) context.getSystemService(DownloadManager.class);
        this.prefs = context.getSharedPreferences("apk-update", 0);
    }

    public /* synthetic */ ApkUpdater(Context context, NetProxy netProxy, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? NetProxy.INSTANCE.getShared() : netProxy, (i & 4) != 0 ? new Function0() { // from class: com.wangzan101.mika.about.ApkUpdater$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ApkUpdater._init_$lambda$0();
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MirrorSettings _init_$lambda$0() {
        return MirrorSettings.INSTANCE.getOFF();
    }

    private final File getDirectory() {
        File externalFilesDir = this.context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir != null) {
            return new File(externalFilesDir, "updates");
        }
        throw new IllegalStateException("external files unavailable".toString());
    }

    private final File getFile() {
        String string = this.prefs.getString("file", null);
        if (string != null) {
            return new File(getDirectory(), string);
        }
        return null;
    }

    private final boolean getViaApp() {
        return this.prefs.getBoolean("viaApp", false);
    }

    public final synchronized ApkDownloadState state(ReleaseInfo release) {
        Intrinsics.checkNotNullParameter(release, "release");
        return !Intrinsics.areEqual(this.prefs.getString(ImagesContract.URL, null), release.getApkUrl()) ? new ApkDownloadState(null, 0L, 0L, 7, null) : recorded();
    }

    private final ApkDownloadState recorded() throws IOException {
        DownloadPhase downloadPhase;
        File file;
        ApkDownloadState apkDownloadStateState;
        if (getViaApp()) {
            File file2 = getFile();
            return (file2 == null || (apkDownloadStateState = Companion.getProxied().state(file2)) == null) ? new ApkDownloadState(DownloadPhase.Failed, 0L, 0L, 6, null) : apkDownloadStateState;
        }
        Cursor cursorQuery = this.manager.query(new DownloadManager.Query().setFilterById(this.prefs.getLong("id", -1L)));
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    int iRecorded$lambda$2$number = (int) recorded$lambda$2$number(cursor2, NotificationCompat.CATEGORY_STATUS);
                    if (iRecorded$lambda$2$number == 1 || iRecorded$lambda$2$number == 2) {
                        downloadPhase = DownloadPhase.Downloading;
                    } else if (iRecorded$lambda$2$number != 4) {
                        downloadPhase = (iRecorded$lambda$2$number == 8 && (file = getFile()) != null && file.isFile()) ? DownloadPhase.Ready : DownloadPhase.Failed;
                    } else {
                        downloadPhase = DownloadPhase.Paused;
                    }
                    ApkDownloadState apkDownloadState = new ApkDownloadState(downloadPhase, recorded$lambda$2$number(cursor2, "bytes_so_far"), recorded$lambda$2$number(cursor2, "total_size"));
                    CloseableKt.closeFinally(cursor, null);
                    return apkDownloadState;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        return new ApkDownloadState(DownloadPhase.Failed, 0L, 0L, 6, null);
    }

    private static final long recorded$lambda$2$number(Cursor cursor, String str) {
        return cursor.getLong(cursor.getColumnIndexOrThrow(str));
    }

    public static /* synthetic */ void download$default(ApkUpdater apkUpdater, ReleaseInfo releaseInfo, Network network, int i, Object obj) {
        if ((i & 2) != 0) {
            network = null;
        }
        apkUpdater.download(releaseInfo, network);
    }

    public final synchronized void download(final ReleaseInfo release, Network wifi) {
        Intrinsics.checkNotNullParameter(release, "release");
        String apkUrl = release.getApkUrl();
        if (apkUrl == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        ApkIntegrity.INSTANCE.requireOfficialUrl(apkUrl);
        MirrorSettings mirrorSettingsInvoke = this.mirrorSettings.invoke();
        List<String> listCandidates = UpdateMirrors.INSTANCE.candidates(apkUrl, mirrorSettingsInvoke);
        Iterator<T> it = listCandidates.iterator();
        while (it.hasNext()) {
            ApkIntegrity.INSTANCE.requireTrustedDownloadUrl((String) it.next(), apkUrl, mirrorSettingsInvoke.getMirrors());
        }
        NetProxy netProxy = this.net;
        String host = Uri.parse(apkUrl).getHost();
        if (host == null) {
            host = "";
        }
        ProxyAddress proxyAddressProxyFor = netProxy.proxyFor(host);
        if (Intrinsics.areEqual(this.prefs.getString(ImagesContract.URL, null), apkUrl) && CollectionsKt.listOf((Object[]) new DownloadPhase[]{DownloadPhase.Downloading, DownloadPhase.Ready}).contains(state(release).getPhase())) {
            return;
        }
        cancel();
        File directory = getDirectory();
        if (!directory.mkdirs() && !directory.isDirectory()) {
            throw new IllegalStateException("Check failed.");
        }
        File[] fileArrListFiles = directory.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        File file2 = new File(directory, "update-" + UUID.randomUUID() + ".apk");
        if (wifi == null && proxyAddressProxyFor == null && listCandidates.size() <= 1) {
            long jEnqueue = this.manager.enqueue(new DownloadManager.Request(Uri.parse(apkUrl)).setTitle("Mika " + release.getVersion()).setMimeType("application/vnd.android.package-archive").setNotificationVisibility(0).setDestinationUri(Uri.fromFile(file2)));
            if (this.prefs.edit().putLong("id", jEnqueue).putString(ImagesContract.URL, apkUrl).putString("file", file2.getName()).commit()) {
                return;
            }
            this.manager.remove(jEnqueue);
            throw new IllegalStateException("could not save download".toString());
        }
        if (!this.prefs.edit().putBoolean("viaApp", true).putString(ImagesContract.URL, apkUrl).putString("file", file2.getName()).commit()) {
            throw new IllegalStateException("could not save download".toString());
        }
        Companion.getProxied().start(listCandidates, file2, wifi, new Function1() { // from class: com.wangzan101.mika.about.ApkUpdater$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ApkUpdater.download$lambda$6(this.f$0, release, (File) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit download$lambda$6(ApkUpdater apkUpdater, ReleaseInfo releaseInfo, File it) throws ApkRejected, PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        apkUpdater.verifyApk(it, releaseInfo);
        return Unit.INSTANCE;
    }

    public final synchronized void cancel() {
        if (getViaApp()) {
            Companion.getProxied().cancel();
        }
        long j = this.prefs.getLong("id", -1L);
        if (j != -1) {
            this.manager.remove(j);
        }
        File file = getFile();
        if (file != null && file.exists() && !file.delete()) {
            throw new IllegalStateException("Check failed.");
        }
        if (!this.prefs.edit().clear().commit()) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final synchronized void dropInstalled() {
        File file = getFile();
        if (file == null) {
            return;
        }
        if (recorded().getPhase() != DownloadPhase.Ready) {
            return;
        }
        PackageInfo packageInfoArchiveInfo = archiveInfo(file, 0);
        if (packageInfoArchiveInfo == null || packageInfoArchiveInfo.getLongVersionCode() <= installedInfo(0).getLongVersionCode()) {
            cancel();
        }
    }

    public final synchronized Intent installIntent(ReleaseInfo release) {
        Uri uriForDownloadedFile;
        Intent intentAddFlags;
        Intrinsics.checkNotNullParameter(release, "release");
        if (state(release).getPhase() != DownloadPhase.Ready) {
            throw new IllegalStateException("Check failed.");
        }
        ApkIntegrity apkIntegrity = ApkIntegrity.INSTANCE;
        String apkUrl = release.getApkUrl();
        if (apkUrl == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        apkIntegrity.requireOfficialUrl(apkUrl);
        File file = getFile();
        if (file == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        try {
            verifyApk(file, release);
            if (getViaApp()) {
                Context context = this.context;
                uriForDownloadedFile = FileProvider.getUriForFile(context, context.getPackageName() + ".updatefiles", file);
            } else {
                uriForDownloadedFile = this.manager.getUriForDownloadedFile(this.prefs.getLong("id", -1L));
                if (uriForDownloadedFile == null) {
                    throw new IllegalStateException("missing APK".toString());
                }
            }
            intentAddFlags = new Intent("android.intent.action.VIEW").setDataAndType(uriForDownloadedFile, "application/vnd.android.package-archive").addFlags(1);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        } catch (ApkRejected e) {
            cancel();
            throw e;
        }
        return intentAddFlags;
    }

    private final void verifyApk(File target, ReleaseInfo release) throws ApkRejected, PackageManager.NameNotFoundException {
        ApkIntegrity.INSTANCE.verify(target, release.getApkSize(), release.getApkDigest());
        PackageInfo packageInfoArchiveInfo = archiveInfo(target, SIGNING_FLAGS);
        if (packageInfoArchiveInfo == null) {
            throw new ApkRejected(ApkRejected.Reason.Corrupt);
        }
        PackageInfo packageInfoInstalledInfo = installedInfo(SIGNING_FLAGS);
        if (!Intrinsics.areEqual(packageInfoArchiveInfo.packageName, this.context.getPackageName()) || packageInfoArchiveInfo.getLongVersionCode() <= packageInfoInstalledInfo.getLongVersionCode()) {
            throw new ApkRejected(ApkRejected.Reason.NotNewer);
        }
        ApkIntegrity.INSTANCE.requireReleaseVersion(packageInfoArchiveInfo.versionName, release.getVersion());
        ApkIntegrity.INSTANCE.requireSameSigner(signers(packageInfoInstalledInfo), signers(packageInfoArchiveInfo), signerHistory(packageInfoArchiveInfo));
    }

    private final PackageInfo archiveInfo(File target, int flags) {
        return this.context.getPackageManager().getPackageArchiveInfo(target.getPath(), flags);
    }

    private final PackageInfo installedInfo(int flags) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), flags);
        Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
        return packageInfo;
    }

    private final Set<String> signers(PackageInfo packageInfo) {
        Signature[] apkContentsSigners;
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo == null || (apkContentsSigners = signingInfo.getApkContentsSigners()) == null) {
            apkContentsSigners = packageInfo.signatures;
        }
        if (apkContentsSigners == null) {
            apkContentsSigners = new Signature[0];
        }
        ArrayList arrayList = new ArrayList(apkContentsSigners.length);
        for (Signature signature : apkContentsSigners) {
            ApkIntegrity apkIntegrity = ApkIntegrity.INSTANCE;
            byte[] byteArray = signature.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            arrayList.add(apkIntegrity.sha256(byteArray));
        }
        return CollectionsKt.toSet(arrayList);
    }

    private final Set<String> signerHistory(PackageInfo packageInfo) {
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo != null && !signingInfo.hasMultipleSigners()) {
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            if (signingCertificateHistory == null) {
                signingCertificateHistory = new Signature[0];
            }
            ArrayList arrayList = new ArrayList(signingCertificateHistory.length);
            for (Signature signature : signingCertificateHistory) {
                ApkIntegrity apkIntegrity = ApkIntegrity.INSTANCE;
                byte[] byteArray = signature.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                arrayList.add(apkIntegrity.sha256(byteArray));
            }
            return CollectionsKt.toSet(arrayList);
        }
        return SetsKt.emptySet();
    }

    /* JADX INFO: compiled from: ApkUpdater.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/about/ApkUpdater$Companion;", "", "<init>", "()V", "proxied", "Lcom/wangzan101/mika/about/ProxiedApkDownload;", "getProxied", "()Lcom/wangzan101/mika/about/ProxiedApkDownload;", "proxied$delegate", "Lkotlin/Lazy;", "SIGNING_FLAGS", "", "getSIGNING_FLAGS$annotations", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getSIGNING_FLAGS$annotations() {
        }

        private Companion() {
        }

        public final ProxiedApkDownload getProxied() {
            return (ProxiedApkDownload) ApkUpdater.proxied$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ProxiedApkDownload proxied_delegate$lambda$9() {
        return new ProxiedApkDownload(NetProxy.INSTANCE.getShared().client(new OkHttpClient.Builder().readTimeout(60L, TimeUnit.SECONDS)), null, 2, 0 == true ? 1 : 0);
    }
}
