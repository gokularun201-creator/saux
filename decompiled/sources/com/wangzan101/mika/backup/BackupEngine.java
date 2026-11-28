package com.wangzan101.mika.backup;

import android.content.Context;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.chat.SavedChecklistStore;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.proactive.ContactPoolFile;
import com.wangzan101.mika.proactive.DigestFile;
import com.wangzan101.mika.proactive.NoticeJournalFile;
import com.wangzan101.mika.proactive.TopicPoolFile;
import com.wangzan101.mika.settings.KeyCipher;
import com.wangzan101.mika.settings.KeyCipherKt;
import com.wangzan101.mika.workflow.WorkflowStore;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: BackupEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0017J\u001a\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\"0\u0015H\u0002J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0007H\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H\u0002J\"\u0010*\u001a\u0014\u0012\u0004\u0012\u00020)\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00150\"2\u0006\u0010(\u001a\u00020)H\u0002J\u0018\u0010+\u001a\u00020)2\u0006\u0010(\u001a\u00020)2\u0006\u0010,\u001a\u00020\u0007H\u0002J.\u0010-\u001a \u0012\u0004\u0012\u00020\u0019\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020)0\"0\u00150\"2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/backup/BackupEngine;", "", "filesDir", "Ljava/io/File;", "sharedPrefsDir", "cipherFor", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/settings/KeyCipher;", "clock", "Lkotlin/Function0;", "", "appVersionName", "appVersionCode", "<init>", "(Ljava/io/File;Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;J)V", "json", "Lkotlinx/serialization/json/Json;", "encryptedFiles", "", "excludedDirs", "", "hasExistingData", "", "export", "Lcom/wangzan101/mika/backup/BackupManifest;", "output", "Ljava/io/OutputStream;", "inspect", "input", "Ljava/io/InputStream;", "import", "replace", "collectFiles", "Lkotlin/Pair;", "targetFile", "zipPath", "writeAtomically", "", "file", "bytes", "", "decryptProviderKeys", "encryptProviderKeys", "alias", "readBackup", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupEngine {
    private static final String MANIFEST_PATH = "manifest.json";
    public static final long MAX_BACKUP_BYTES = 134217728;
    private static final String PROVIDER_KEYS_ALIAS = "mika-provider-keys";
    private static final String PROVIDER_KEYS_PATH = "settings/provider-keys.json";
    private final long appVersionCode;
    private final String appVersionName;
    private final Function1<String, KeyCipher> cipherFor;
    private final Function0<Long> clock;
    private final Map<String, String> encryptedFiles;
    private final List<String> excludedDirs;
    private final File filesDir;
    private final Json json;
    private final File sharedPrefsDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public BackupEngine(File filesDir, File sharedPrefsDir, Function1<? super String, ? extends KeyCipher> cipherFor, Function0<Long> clock, String appVersionName, long j) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(sharedPrefsDir, "sharedPrefsDir");
        Intrinsics.checkNotNullParameter(cipherFor, "cipherFor");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(appVersionName, "appVersionName");
        this.filesDir = filesDir;
        this.sharedPrefsDir = sharedPrefsDir;
        this.cipherFor = cipherFor;
        this.clock = clock;
        this.appVersionName = appVersionName;
        this.appVersionCode = j;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.backup.BackupEngine$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupEngine.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.encryptedFiles = MapsKt.mapOf(TuplesKt.to("settings/net-proxy.bin", "mika-net-proxy"), TuplesKt.to("settings/container-proxy.bin", "mika-container-proxy"), TuplesKt.to("settings/mcp-token.bin", "mika-mcp-token"), TuplesKt.to("settings/remote-relay.bin", "mika-remote-relay"), TuplesKt.to("settings/device-access.bin", "mika-device-access"), TuplesKt.to("settings/mcp-server-secrets.bin", "mika-mcp-servers"), TuplesKt.to("settings/decision-model.bin", "mika-decision-key"), TuplesKt.to("memory/memory.bin", MemoryRuntime.KEY_ALIAS), TuplesKt.to("memory/profile.bin", MemoryRuntime.KEY_ALIAS), TuplesKt.to("memory/task_memory/task_memory.bin", MemoryRuntime.KEY_ALIAS), TuplesKt.to("proactive/topics.bin", TopicPoolFile.KEY_ALIAS), TuplesKt.to("proactive/contacts.bin", ContactPoolFile.KEY_ALIAS), TuplesKt.to("proactive/digest.bin", DigestFile.KEY_ALIAS), TuplesKt.to("proactive/journal.bin", NoticeJournalFile.KEY_ALIAS), TuplesKt.to("call-history-v2.enc", "mika-call-history"), TuplesKt.to("wechat/account.enc", "mika-wechat-account"), TuplesKt.to(WorkflowStore.FILE, "mika-workflows"), TuplesKt.to(SavedChecklistStore.FILE, "mika-saved-checklists"), TuplesKt.to("sms-login-consent.txt", "mika-sms-login-profiles"));
        this.excludedDirs = CollectionsKt.listOf((Object[]) new String[]{SandboxGroupKt.SANDBOX, "library-attachments"});
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.backup.BackupEngine$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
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

    public /* synthetic */ BackupEngine(File file, File file2, Function1 function1, Function0 function0, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, file2, function1, (i & 8) != 0 ? AnonymousClass1.INSTANCE : function0, (i & 16) != 0 ? "" : str, (i & 32) != 0 ? 0L : j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: BackupEngine.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/backup/BackupEngine$Companion;", "", "<init>", "()V", "MAX_BACKUP_BYTES", "", "MANIFEST_PATH", "", "PROVIDER_KEYS_PATH", "PROVIDER_KEYS_ALIAS", "create", "Lcom/wangzan101/mika/backup/BackupEngine;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BackupEngine create(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            File filesDir = applicationContext.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            return new BackupEngine(filesDir, new File(applicationContext.getApplicationInfo().dataDir, "shared_prefs"), new Function1() { // from class: com.wangzan101.mika.backup.BackupEngine$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BackupEngine.Companion.create$lambda$0((String) obj);
                }
            }, null, BuildConfig.VERSION_NAME, 52L, 8, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final KeyCipher create$lambda$0(String alias) {
            Intrinsics.checkNotNullParameter(alias, "alias");
            return KeyCipherKt.KeystoreKeyCipher(alias);
        }
    }

    public final boolean hasExistingData() {
        File[] fileArrListFiles;
        File file = new File(this.filesDir, "conversations");
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            if (!(fileArrListFiles.length == 0)) {
                return true;
            }
        }
        return new File(this.filesDir, "settings/providers.json").isFile();
    }

    public final BackupManifest export(OutputStream output) throws BackupException, IOException {
        ArrayList arrayList;
        File[] fileArr;
        int i;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(output, "output");
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList<Pair> arrayList5 = new ArrayList();
        Ref.LongRef longRef = new Ref.LongRef();
        Iterator<T> it = collectFiles().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.component1();
            File file = (File) pair.component2();
            String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "files/");
            export$refuseOversize(longRef, file, str);
            try {
                byte[] bytes = FilesKt.readBytes(file);
                if (Intrinsics.areEqual(strRemovePrefix, PROVIDER_KEYS_PATH)) {
                    Pair<byte[], List<String>> pairDecryptProviderKeys = decryptProviderKeys(bytes);
                    byte[] bArrComponent1 = pairDecryptProviderKeys.component1();
                    CollectionsKt.addAll(arrayList4, pairDecryptProviderKeys.component2());
                    arrayList5.add(TuplesKt.to(str, bArrComponent1));
                    export$charge(longRef, bArrComponent1.length, str);
                    arrayList3.add(new BackupEntryInfo(str, true, PROVIDER_KEYS_ALIAS));
                } else if (this.encryptedFiles.containsKey(strRemovePrefix)) {
                    String str2 = (String) MapsKt.getValue(this.encryptedFiles, strRemovePrefix);
                    try {
                        byte[] bArrDecrypt = this.cipherFor.invoke(str2).decrypt(bytes);
                        arrayList5.add(TuplesKt.to(str, bArrDecrypt));
                        export$charge(longRef, bArrDecrypt.length, str);
                        arrayList3.add(new BackupEntryInfo(str, true, str2));
                    } catch (Exception unused) {
                        throw new BackupException("Could not decrypt " + strRemovePrefix + ": the backup cannot be completed");
                    }
                } else {
                    arrayList5.add(TuplesKt.to(str, bytes));
                    export$charge(longRef, bytes.length, str);
                    arrayList3.add(new BackupEntryInfo(str, false, (String) null, 4, (DefaultConstructorMarker) null));
                }
            } catch (Exception e) {
                throw new BackupException("Could not read " + file.getName() + ": " + e.getMessage());
            }
        }
        File[] fileArrListFiles = this.sharedPrefsDir.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList6 = new ArrayList();
            int length = fileArrListFiles.length;
            int i2 = 0;
            while (i2 < length) {
                File file2 = fileArrListFiles[i2];
                if (file2.isFile()) {
                    fileArr = fileArrListFiles;
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    i = length;
                    arrayList2 = arrayList4;
                    if (StringsKt.endsWith$default(name, ".xml", false, 2, (Object) null)) {
                        arrayList6.add(file2);
                    }
                } else {
                    fileArr = fileArrListFiles;
                    i = length;
                    arrayList2 = arrayList4;
                }
                i2++;
                arrayList4 = arrayList2;
                fileArrListFiles = fileArr;
                length = i;
            }
            arrayList = arrayList4;
            List listSortedWith = CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: com.wangzan101.mika.backup.BackupEngine$export$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
                }
            });
            if (listSortedWith != null) {
                for (Iterator it2 = listSortedWith.iterator(); it2.hasNext(); it2 = it2) {
                    File file3 = (File) it2.next();
                    String str3 = "shared_prefs/" + file3.getName();
                    Intrinsics.checkNotNull(file3);
                    export$refuseOversize(longRef, file3, str3);
                    try {
                        byte[] bytes2 = FilesKt.readBytes(file3);
                        BackupPrefs backupPrefs = BackupPrefs.INSTANCE;
                        String name2 = file3.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        Triple<byte[], Map<String, String>, List<String>> tripleTransformForExport = backupPrefs.transformForExport(bytes2, name2, this.cipherFor);
                        byte[] bArrComponent2 = tripleTransformForExport.component1();
                        Map<String, String> mapComponent2 = tripleTransformForExport.component2();
                        List<String> listComponent3 = tripleTransformForExport.component3();
                        if (!mapComponent2.isEmpty()) {
                            linkedHashMap.put(file3.getName(), mapComponent2);
                        }
                        if (!listComponent3.isEmpty()) {
                            linkedHashMap2.put(file3.getName(), listComponent3);
                        }
                        arrayList5.add(TuplesKt.to(str3, bArrComponent2));
                        export$charge(longRef, bArrComponent2.length, str3);
                        arrayList3.add(new BackupEntryInfo(str3, !mapComponent2.isEmpty(), (String) null, 4, (DefaultConstructorMarker) null));
                    } catch (Exception e2) {
                        throw new BackupException("Could not read " + file3.getName() + ": " + e2.getMessage());
                    }
                }
            }
        } else {
            arrayList = arrayList4;
        }
        String str4 = this.appVersionName;
        long j = this.appVersionCode;
        long jLongValue = this.clock.invoke().longValue();
        List<String> list = this.excludedDirs;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList7.add(((String) it3.next()) + "/ (large, not included)");
        }
        BackupManifest backupManifest = new BackupManifest(0, str4, j, jLongValue, arrayList3, linkedHashMap, arrayList, linkedHashMap2, CollectionsKt.plus((Collection) arrayList7, (Iterable) CollectionsKt.listOf("noBackupFilesDir/adb/ (wireless-debugging key, must re-pair)")), 1, (DefaultConstructorMarker) null);
        ZipOutputStream zipOutputStream = new ZipOutputStream(output);
        try {
            ZipOutputStream zipOutputStream2 = zipOutputStream;
            zipOutputStream2.putNextEntry(new ZipEntry("manifest.json"));
            Json json = this.json;
            json.getSerializersModule();
            byte[] bytes3 = json.encodeToString(BackupManifest.INSTANCE.serializer(), backupManifest).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            zipOutputStream2.write(bytes3);
            zipOutputStream2.closeEntry();
            for (Pair pair2 : arrayList5) {
                String str5 = (String) pair2.component1();
                byte[] bArr = (byte[]) pair2.component2();
                zipOutputStream2.putNextEntry(new ZipEntry(str5));
                zipOutputStream2.write(bArr);
                zipOutputStream2.closeEntry();
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, null);
            return backupManifest;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipOutputStream, th);
                throw th2;
            }
        }
    }

    private static final void export$charge(Ref.LongRef longRef, long j, String str) throws BackupException {
        longRef.element += j;
        if (longRef.element > MAX_BACKUP_BYTES) {
            throw new BackupException("Backup would be too large (over 128 MB): " + str);
        }
    }

    private static final void export$refuseOversize(Ref.LongRef longRef, File file, String str) throws BackupException {
        if (longRef.element + file.length() > MAX_BACKUP_BYTES) {
            throw new BackupException("Backup would be too large (over 128 MB): " + str);
        }
    }

    public final BackupManifest inspect(InputStream input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return readBackup(input).getFirst();
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final BackupManifest m6689import(InputStream input, boolean replace) throws Exception {
        List<File> listEmptyList;
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(input, "input");
        Pair<BackupManifest, List<Pair<String, byte[]>>> backup = readBackup(input);
        BackupManifest backupManifestComponent1 = backup.component1();
        List<Pair<String, byte[]>> listComponent2 = backup.component2();
        if (!replace && hasExistingData()) {
            throw new BackupException("This install already has chats and providers; import needs Replace all");
        }
        Map map = MapsKt.toMap(listComponent2);
        List<BackupEntryInfo> entries = backupManifestComponent1.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        for (BackupEntryInfo backupEntryInfo : entries) {
            Pair pair = TuplesKt.to(backupEntryInfo.getPath(), targetFile(backupEntryInfo.getPath()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        int i = 2;
        if (replace) {
            Set set = CollectionsKt.toSet(linkedHashMap.values());
            File[] fileArrListFiles = this.sharedPrefsDir.listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.endsWith$default(name, ".xml", false, 2, (Object) null)) {
                            arrayList.add(file);
                        }
                    }
                }
                arrayListEmptyList = arrayList;
            } else {
                arrayListEmptyList = null;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            List<Pair<String, File>> listCollectFiles = collectFiles();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listCollectFiles, 10));
            Iterator<T> it = listCollectFiles.iterator();
            while (it.hasNext()) {
                arrayList2.add((File) ((Pair) it.next()).getSecond());
            }
            List listPlus = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayListEmptyList);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listPlus) {
                if (!set.contains(((File) obj).getCanonicalFile())) {
                    arrayList3.add(obj);
                }
            }
            listEmptyList = arrayList3;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList<Pair> arrayList4 = new ArrayList();
        try {
            for (BackupEntryInfo backupEntryInfo2 : backupManifestComponent1.getEntries()) {
                byte[] bArrEncrypt = (byte[]) map.get(backupEntryInfo2.getPath());
                if (bArrEncrypt == null) {
                    throw new BackupException("Backup is missing " + backupEntryInfo2.getPath());
                }
                File file2 = (File) MapsKt.getValue(linkedHashMap, backupEntryInfo2.getPath());
                if (Intrinsics.areEqual(StringsKt.removePrefix(backupEntryInfo2.getPath(), (CharSequence) "files/"), PROVIDER_KEYS_PATH)) {
                    String alias = backupEntryInfo2.getAlias();
                    if (alias == null) {
                        alias = PROVIDER_KEYS_ALIAS;
                    }
                    bArrEncrypt = encryptProviderKeys(bArrEncrypt, alias);
                } else if (StringsKt.startsWith$default(backupEntryInfo2.getPath(), "shared_prefs/", false, i, (Object) null)) {
                    String strRemovePrefix = StringsKt.removePrefix(backupEntryInfo2.getPath(), (CharSequence) "shared_prefs/");
                    Map<String, String> mapEmptyMap = backupManifestComponent1.getDecryptedPrefs().get(strRemovePrefix);
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    if (!mapEmptyMap.isEmpty()) {
                        bArrEncrypt = BackupPrefs.INSTANCE.transformForImport(bArrEncrypt, strRemovePrefix, mapEmptyMap, this.cipherFor);
                    }
                } else if (backupEntryInfo2.getEncrypted()) {
                    String alias2 = backupEntryInfo2.getAlias();
                    if (alias2 == null) {
                        throw new BackupException("Backup entry " + backupEntryInfo2.getPath() + " has no KeyStore alias");
                    }
                    try {
                        bArrEncrypt = this.cipherFor.invoke(alias2).encrypt(bArrEncrypt);
                    } catch (Exception e) {
                        throw new BackupException("Could not encrypt " + backupEntryInfo2.getPath() + ": " + e.getMessage());
                    }
                }
                File parentFile = file2.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                File file3 = new File(file2.getParentFile(), file2.getName() + ".import-tmp");
                FilesKt.writeBytes(file3, bArrEncrypt);
                arrayList4.add(TuplesKt.to(file3, file2));
                i = 2;
            }
            for (Pair pair2 : arrayList4) {
                File file4 = (File) pair2.component1();
                File file5 = (File) pair2.component2();
                if (file5.exists() && !file5.delete()) {
                    throw new BackupException("Could not replace " + file5.getName());
                }
                if (!file4.renameTo(file5)) {
                    throw new BackupException("Could not write " + file5.getName());
                }
            }
            for (File file6 : listEmptyList) {
                if (file6.exists() && !file6.delete()) {
                    throw new BackupException("Could not remove " + file6.getName());
                }
            }
            return backupManifestComponent1;
        } catch (Exception e2) {
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                ((File) ((Pair) it2.next()).component1()).delete();
            }
            if (e2 instanceof BackupException) {
                throw e2;
            }
            throw new BackupException("Import failed: " + e2.getMessage());
        }
    }

    private final List<Pair<String, File>> collectFiles() {
        return !this.filesDir.isDirectory() ? CollectionsKt.emptyList() : SequencesKt.toList(SequencesKt.sortedWith(SequencesKt.map(SequencesKt.filter(FilesKt.walkTopDown(this.filesDir).onEnter(new Function1() { // from class: com.wangzan101.mika.backup.BackupEngine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BackupEngine.collectFiles$lambda$16(this.f$0, (File) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.backup.BackupEngine$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BackupEngine.collectFiles$lambda$17((File) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.backup.BackupEngine$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupEngine.collectFiles$lambda$18(this.f$0, (File) obj);
            }
        }), new Comparator() { // from class: com.wangzan101.mika.backup.BackupEngine$collectFiles$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((String) ((Pair) t).getFirst(), (String) ((Pair) t2).getFirst());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean collectFiles$lambda$16(BackupEngine backupEngine, File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return Intrinsics.areEqual(dir, backupEngine.filesDir) || !backupEngine.excludedDirs.contains(dir.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean collectFiles$lambda$17(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isFile()) {
            return false;
        }
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return !StringsKt.endsWith$default(name, ".tmp", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair collectFiles$lambda$18(BackupEngine backupEngine, File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return TuplesKt.to("files/" + FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(file, backupEngine.filesDir)), file);
    }

    private final File targetFile(String zipPath) throws BackupException, IOException {
        File file;
        if (StringsKt.startsWith$default(zipPath, "files/", false, 2, (Object) null)) {
            file = this.filesDir;
        } else {
            if (!StringsKt.startsWith$default(zipPath, "shared_prefs/", false, 2, (Object) null)) {
                throw new BackupException("Backup entry has an unexpected path: " + zipPath);
            }
            file = this.sharedPrefsDir;
        }
        File file2 = new File(file, StringsKt.substringAfter$default(zipPath, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null));
        File canonicalFile = file.getCanonicalFile();
        File canonicalFile2 = file2.getCanonicalFile();
        String path = canonicalFile2.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        if (!StringsKt.startsWith$default(path, canonicalFile.getPath() + File.separator, false, 2, (Object) null)) {
            throw new BackupException("Backup entry escapes its directory: " + zipPath);
        }
        Intrinsics.checkNotNull(canonicalFile2);
        return canonicalFile2;
    }

    private final void writeAtomically(File file, byte[] bytes) throws BackupException {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        try {
            FilesKt.writeBytes(file2, bytes);
            if (file2.renameTo(file)) {
                return;
            }
            file.delete();
            if (file2.renameTo(file)) {
                return;
            }
            throw new IllegalStateException(("cannot write " + file.getName()).toString());
        } catch (Exception e) {
            file2.delete();
            throw new BackupException("Could not write " + file.getName() + ": " + e.getMessage());
        }
    }

    private final Pair<byte[], List<String>> decryptProviderKeys(byte[] bytes) throws BackupException {
        Object objM9749constructorimpl;
        try {
            Json json = this.json;
            String str = new String(bytes, Charsets.UTF_8);
            json.getSerializersModule();
            JsonObject jsonObject = (JsonObject) json.decodeFromString(JsonObject.INSTANCE.serializer(), str);
            KeyCipher keyCipherInvoke = this.cipherFor.invoke(PROVIDER_KEYS_ALIAS);
            ArrayList arrayList = new ArrayList();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            Iterator<T> it = jsonObject.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    byte[] bArrDecode = Base64.getDecoder().decode(JsonElementKt.getJsonPrimitive(jsonElement).getContent());
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    objM9749constructorimpl = Result.m9749constructorimpl(new String(keyCipherInvoke.decrypt(bArrDecode), Charsets.UTF_8));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                String str3 = (String) objM9749constructorimpl;
                if (str3 == null) {
                    arrayList.add(str2);
                } else {
                    JsonElementBuildersKt.put(jsonObjectBuilder, str2, str3);
                }
            }
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            Json json2 = this.json;
            json2.getSerializersModule();
            byte[] bytes2 = json2.encodeToString(JsonObject.INSTANCE.serializer(), jsonObjectBuild).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return TuplesKt.to(bytes2, arrayList);
        } catch (Exception e) {
            throw new BackupException("provider-keys.json is not valid JSON: " + e.getMessage());
        }
    }

    private final byte[] encryptProviderKeys(byte[] bytes, String alias) throws BackupException {
        try {
            Json json = this.json;
            String str = new String(bytes, Charsets.UTF_8);
            json.getSerializersModule();
            JsonObject jsonObject = (JsonObject) json.decodeFromString(JsonObject.INSTANCE.serializer(), str);
            KeyCipher keyCipherInvoke = this.cipherFor.invoke(alias);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            Iterator<T> it = jsonObject.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                byte[] bytes2 = JsonElementKt.getJsonPrimitive((JsonElement) entry.getValue()).getContent().getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                JsonElementBuildersKt.put(jsonObjectBuilder, str2, Base64.getEncoder().encodeToString(keyCipherInvoke.encrypt(bytes2)));
            }
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            Json json2 = this.json;
            json2.getSerializersModule();
            byte[] bytes3 = json2.encodeToString(JsonObject.INSTANCE.serializer(), jsonObjectBuild).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            return bytes3;
        } catch (Exception e) {
            throw new BackupException("provider-keys.json in the backup is not valid JSON: " + e.getMessage());
        }
    }

    private final Pair<BackupManifest, List<Pair<String, byte[]>>> readBackup(InputStream input) throws BackupException {
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            ZipInputStream zipInputStream = new ZipInputStream(input);
            try {
                ZipInputStream zipInputStream2 = zipInputStream;
                long length = 0;
                byte[] bArr = null;
                while (true) {
                    ZipEntry nextEntry = zipInputStream2.getNextEntry();
                    if (nextEntry != null) {
                        String name = nextEntry.getName();
                        Intrinsics.checkNotNull(name);
                        if (StringsKt.isBlank(name) || StringsKt.contains$default((CharSequence) name, (CharSequence) "..", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, '\\', false, 2, (Object) null) || StringsKt.startsWith$default(name, "/", false, 2, (Object) null) || StringsKt.endsWith$default(name, "/", false, 2, (Object) null)) {
                            throw new BackupException("Backup has an unsafe entry name: " + name);
                        }
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        ByteStreamsKt.copyTo$default(zipInputStream2, byteArrayOutputStream, 0, 2, null);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        length += (long) byteArray.length;
                        if (length > MAX_BACKUP_BYTES) {
                            throw new BackupException("Backup is too large (over 128 MB)");
                        }
                        if (Intrinsics.areEqual(name, "manifest.json")) {
                            bArr = byteArray;
                        } else {
                            arrayList.add(TuplesKt.to(name, byteArray));
                        }
                        zipInputStream2.closeEntry();
                    } else {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipInputStream, null);
                        try {
                            Json json = this.json;
                            if (bArr == null) {
                                throw new BackupException("Backup has no manifest.json");
                            }
                            String str2 = new String(bArr, Charsets.UTF_8);
                            json.getSerializersModule();
                            BackupManifest backupManifest = (BackupManifest) json.decodeFromString(BackupManifest.INSTANCE.serializer(), str2);
                            if (backupManifest.getFormatVersion() != 1) {
                                throw new BackupException("This backup is format version " + backupManifest.getFormatVersion() + ", this build only understands version 1");
                            }
                            List<BackupEntryInfo> entries = backupManifest.getEntries();
                            if (!(entries instanceof Collection) || !entries.isEmpty()) {
                                Iterator<T> it = entries.iterator();
                                while (it.hasNext()) {
                                    if (Intrinsics.areEqual(((BackupEntryInfo) it.next()).getPath(), "manifest.json")) {
                                        throw new BackupException("Backup manifest lists manifest.json as data");
                                    }
                                }
                            }
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            for (BackupEntryInfo backupEntryInfo : backupManifest.getEntries()) {
                                if (!linkedHashSet.add(backupEntryInfo.getPath())) {
                                    throw new BackupException("Backup lists " + backupEntryInfo.getPath() + " twice");
                                }
                                if (!StringsKt.startsWith$default(backupEntryInfo.getPath(), "files/", false, 2, (Object) null) && !StringsKt.startsWith$default(backupEntryInfo.getPath(), "shared_prefs/", false, 2, (Object) null)) {
                                    throw new BackupException("Backup entry has an unexpected path: " + backupEntryInfo.getPath());
                                }
                                if (backupEntryInfo.getEncrypted() && backupEntryInfo.getAlias() == null && !StringsKt.startsWith$default(backupEntryInfo.getPath(), "shared_prefs/", false, 2, (Object) null)) {
                                    throw new BackupException("Backup entry " + backupEntryInfo.getPath() + " is marked encrypted but has no KeyStore alias");
                                }
                            }
                            ArrayList arrayList2 = arrayList;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add((String) ((Pair) it2.next()).getFirst());
                            }
                            Set set = CollectionsKt.toSet(arrayList3);
                            List<BackupEntryInfo> entries2 = backupManifest.getEntries();
                            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
                            Iterator<T> it3 = entries2.iterator();
                            while (it3.hasNext()) {
                                arrayList4.add(((BackupEntryInfo) it3.next()).getPath());
                            }
                            Set set2 = CollectionsKt.toSet(arrayList4);
                            if (!Intrinsics.areEqual(set, set2)) {
                                String str3 = (String) CollectionsKt.firstOrNull(SetsKt.minus(set2, (Iterable) set));
                                String str4 = (String) CollectionsKt.firstOrNull(SetsKt.minus(set, (Iterable) set2));
                                if (str3 == null || (str = ": missing " + str3) == null) {
                                    str = str4 != null ? ": unexpected " + str4 : "";
                                }
                                throw new BackupException("Backup file list does not match its manifest" + str);
                            }
                            return TuplesKt.to(backupManifest, arrayList);
                        } catch (BackupException e) {
                            throw e;
                        } catch (Exception e2) {
                            throw new BackupException("Backup manifest is not valid: " + e2.getMessage());
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(zipInputStream, th);
                    throw th2;
                }
            }
        } catch (BackupException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new BackupException("Could not read the backup file: " + e4.getMessage());
        }
    }
}
