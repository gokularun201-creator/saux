package com.wangzan101.mika.settings;

import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: SmsLoginSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000f\u001a\u00020\nH\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\nH\u0002J\u001c\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/settings/SmsLoginSettings;", "", "file", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;)V", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/settings/SmsLoginConsent;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "read", "setEnabled", "", PocketGuardManager.ENABLED, "", "saveProfile", Scopes.PROFILE, "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;", "removeProfile", KnowledgeIndex.APP, "", "save", HelperHandoff.KEY_NEXT, "dispatch", "revision", "", "action", "Lkotlin/Function0;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsLoginSettings {
    public static final int $stable = 8;
    private final KeyCipher cipher;
    private final File file;
    private final MutableStateFlow<SmsLoginConsent> mutable;
    private final StateFlow<SmsLoginConsent> state;

    public SmsLoginSettings(File file, KeyCipher cipher) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.file = file;
        this.cipher = cipher;
        MutableStateFlow<SmsLoginConsent> MutableStateFlow = StateFlowKt.MutableStateFlow(read());
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ SmsLoginSettings(File file, KeyCipher keyCipher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? KeyCipherKt.KeystoreKeyCipher("mika-sms-login-profiles") : keyCipher);
    }

    public final StateFlow<SmsLoginConsent> getState() {
        return this.state;
    }

    private final SmsLoginConsent read() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            SmsLoginSettings smsLoginSettings = this;
            byte[] bArrDecrypt = this.cipher.decrypt(FilesKt.readBytes(this.file));
            try {
                Json.Companion companion2 = Json.INSTANCE;
                String str = new String(bArrDecrypt, Charsets.UTF_8);
                companion2.getSerializersModule();
                SmsLoginSaved smsLoginSaved = (SmsLoginSaved) companion2.decodeFromString(SmsLoginSaved.INSTANCE.serializer(), str);
                if (smsLoginSaved.getVersion() == 2 && smsLoginSaved.getProfiles().size() <= 16) {
                    List<SmsLoginProfile> profiles = smsLoginSaved.getProfiles();
                    if (!(profiles instanceof Collection) || !profiles.isEmpty()) {
                        Iterator<T> it = profiles.iterator();
                        while (it.hasNext()) {
                            if (((SmsLoginProfile) it.next()).getValid()) {
                            }
                        }
                    }
                    List<SmsLoginProfile> profiles2 = smsLoginSaved.getProfiles();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(profiles2, 10));
                    Iterator<T> it2 = profiles2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((SmsLoginProfile) it2.next()).getApp());
                    }
                    if (CollectionsKt.distinct(arrayList).size() == smsLoginSaved.getProfiles().size()) {
                        SmsLoginConsent smsLoginConsent = new SmsLoginConsent(smsLoginSaved.getEnabled(), 0L, smsLoginSaved.getProfiles(), 2, null);
                        ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                        objM9749constructorimpl = Result.m9749constructorimpl(smsLoginConsent);
                        SmsLoginConsent smsLoginConsent2 = new SmsLoginConsent(false, 0L, null, 7, null);
                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                            objM9749constructorimpl = smsLoginConsent2;
                        }
                        return (SmsLoginConsent) objM9749constructorimpl;
                    }
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            } catch (Throwable th) {
                ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                throw th;
            }
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final synchronized void setEnabled(boolean enabled) {
        save(SmsLoginConsent.copy$default(this.state.getValue(), enabled, this.state.getValue().getRevision() + 1, null, 4, null));
    }

    public final synchronized void saveProfile(SmsLoginProfile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!profile.getValid()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<SmsLoginProfile> profiles = this.state.getValue().getProfiles();
        ArrayList arrayList = new ArrayList();
        for (Object obj : profiles) {
            if (!Intrinsics.areEqual(((SmsLoginProfile) obj).getApp(), profile.getApp())) {
                arrayList.add(obj);
            }
        }
        List listPlus = CollectionsKt.plus((Collection<? extends SmsLoginProfile>) arrayList, profile);
        if (listPlus.size() > 16) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        save(SmsLoginConsent.copy$default(this.state.getValue(), false, this.state.getValue().getRevision() + 1, listPlus, 1, null));
    }

    public final synchronized void removeProfile(String app) {
        Intrinsics.checkNotNullParameter(app, "app");
        SmsLoginConsent value = this.state.getValue();
        List<SmsLoginProfile> profiles = this.state.getValue().getProfiles();
        ArrayList arrayList = new ArrayList();
        for (Object obj : profiles) {
            if (!Intrinsics.areEqual(((SmsLoginProfile) obj).getApp(), app)) {
                arrayList.add(obj);
            }
        }
        save(SmsLoginConsent.copy$default(value, false, this.state.getValue().getRevision() + 1, arrayList, 1, null));
    }

    private final void save(SmsLoginConsent next) {
        this.mutable.setValue(SmsLoginConsent.copy$default(this.state.getValue(), false, next.getRevision(), null, 4, null));
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(this.file.getPath() + ".tmp");
        Json.Companion companion = Json.INSTANCE;
        SmsLoginSaved smsLoginSaved = new SmsLoginSaved(0, next.getEnabled(), next.getProfiles(), 1, (DefaultConstructorMarker) null);
        companion.getSerializersModule();
        byte[] bytes = companion.encodeToString(SmsLoginSaved.INSTANCE.serializer(), smsLoginSaved).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        try {
            try {
                FilesKt.writeBytes(file, this.cipher.encrypt(bytes));
                Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                this.mutable.setValue(next);
                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                file.delete();
            } catch (Exception e) {
                this.file.delete();
                throw e;
            }
        } catch (Throwable th) {
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            file.delete();
            throw th;
        }
    }

    public final synchronized boolean dispatch(long revision, Function0<Boolean> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this.state.getValue().getEnabled() && this.state.getValue().getRevision() == revision && action.invoke().booleanValue();
    }
}
