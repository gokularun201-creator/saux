package com.wangzan101.mika.voice;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.speech.SpeechRecognizer;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.plugin.PluginManifest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SystemSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u00015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\tJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0006\u001a\u00020\u0007J0\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\tJ$\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u001a2\b\b\u0002\u0010 \u001a\u00020\rJ\u0015\u0010\"\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b#J\u0018\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020(H\u0002J\u001e\u0010+\u001a\u0004\u0018\u00010\u001a2\u0006\u0010,\u001a\u00020\u001a2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017J\u001c\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0/2\u0006\u0010,\u001a\u00020\u001aH\u0002J\u000e\u00100\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001aR\u000e\u0010!\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/wangzan101/mika/voice/SystemSpeech;", "", "<init>", "()V", PluginManifest.KIND_CAPABILITY, "Lcom/wangzan101/mika/voice/SystemCapability;", "context", "Landroid/content/Context;", NotificationCompat.GROUP_KEY_SILENT, "", "failureOf", "Lcom/wangzan101/mika/voice/SpeechFailure;", "code", "", "afterError", "Lcom/wangzan101/mika/voice/SystemSpeech$Outcome;", "holding", "heard", "canTryNext", "afterSilence", "answered", "afterReleaseWait", "services", "", "Lcom/wangzan101/mika/voice/RecognizerService;", "attempts", "", "remembered", "compatibility", "serviceCompatibility", "manufacturer", "incremental", "sdk", "MAX_ATTEMPTS", "languageMissing", "languageMissing$app_release", "speechTag", "language", "Lcom/wangzan101/mika/i18n/AppLanguage;", "system", "Ljava/util/Locale;", "languageRegion", "locale", "installedTag", "tag", "installed", "languageAndRegion", "Lkotlin/Pair;", "isoCode", "ERROR_TOO_MANY_REQUESTS", "ERROR_SERVER_DISCONNECTED", "ERROR_LANGUAGE_NOT_SUPPORTED", "ERROR_LANGUAGE_UNAVAILABLE", "Outcome", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemSpeech {
    public static final int $stable = 0;
    private static final int ERROR_LANGUAGE_NOT_SUPPORTED = 12;
    private static final int ERROR_LANGUAGE_UNAVAILABLE = 13;
    private static final int ERROR_SERVER_DISCONNECTED = 11;
    private static final int ERROR_TOO_MANY_REQUESTS = 10;
    public static final SystemSpeech INSTANCE = new SystemSpeech();
    public static final int MAX_ATTEMPTS = 3;

    public final boolean languageMissing$app_release(int code) {
        return code == 12 || code == 13;
    }

    private SystemSpeech() {
    }

    public static /* synthetic */ SystemCapability capability$default(SystemSpeech systemSpeech, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return systemSpeech.capability(context, z);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    public final SystemCapability capability(Context context, boolean silent) {
        Object objM9749constructorimpl;
        boolean z;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = false;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                Result.Companion companion = Result.INSTANCE;
                SystemSpeech systemSpeech = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(SpeechRecognizer.isOnDeviceRecognitionAvailable(context)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = obj;
            }
            if (((Boolean) objM9749constructorimpl).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            SystemSpeech systemSpeech2 = this;
            objM9749constructorimpl2 = Result.m9749constructorimpl(Boolean.valueOf(SpeechRecognizer.isRecognitionAvailable(context)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        return new SystemCapability(((Boolean) (Result.m9755isFailureimpl(objM9749constructorimpl2) ? false : objM9749constructorimpl2)).booleanValue() || z, z, !silent);
    }

    public final SpeechFailure failureOf(int code) {
        switch (code) {
            case 1:
            case 2:
            case 4:
            case 11:
                return SpeechFailure.Network.INSTANCE;
            case 3:
                return SpeechFailure.AudioError.INSTANCE;
            case 5:
                return new SpeechFailure.Unavailable(SpeechEngineSpec.Why.SystemFailed);
            case 6:
            case 7:
                return null;
            case 8:
            case 10:
                return SpeechFailure.Busy.INSTANCE;
            case 9:
                return SpeechFailure.NoPermission.INSTANCE;
            default:
                return new SpeechFailure.Unavailable(SpeechEngineSpec.Why.SystemGone);
        }
    }

    /* JADX INFO: compiled from: SystemSpeech.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/voice/SystemSpeech$Outcome;", "", "Retry", "NextService", "Finish", "Fail", "Lcom/wangzan101/mika/voice/SystemSpeech$Outcome$Fail;", "Lcom/wangzan101/mika/voice/SystemSpeech$Outcome$Finish;", "Lcom/wangzan101/mika/voice/SystemSpeech$Outcome$NextService;", "Lcom/wangzan101/mika/voice/SystemSpeech$Outcome$Retry;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Outcome {

        /* JADX INFO: compiled from: SystemSpeech.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SystemSpeech$Outcome$Retry;", "Lcom/wangzan101/mika/voice/SystemSpeech$Outcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Retry implements Outcome {
            public static final int $stable = 0;
            public static final Retry INSTANCE = new Retry();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Retry)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1545046900;
            }

            public String toString() {
                return "Retry";
            }

            private Retry() {
            }
        }

        /* JADX INFO: compiled from: SystemSpeech.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SystemSpeech$Outcome$NextService;", "Lcom/wangzan101/mika/voice/SystemSpeech$Outcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NextService implements Outcome {
            public static final int $stable = 0;
            public static final NextService INSTANCE = new NextService();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NextService)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1329712142;
            }

            public String toString() {
                return "NextService";
            }

            private NextService() {
            }
        }

        /* JADX INFO: compiled from: SystemSpeech.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SystemSpeech$Outcome$Finish;", "Lcom/wangzan101/mika/voice/SystemSpeech$Outcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Finish implements Outcome {
            public static final int $stable = 0;
            public static final Finish INSTANCE = new Finish();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Finish)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 311770439;
            }

            public String toString() {
                return "Finish";
            }

            private Finish() {
            }
        }

        /* JADX INFO: compiled from: SystemSpeech.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/SystemSpeech$Outcome$Fail;", "Lcom/wangzan101/mika/voice/SystemSpeech$Outcome;", "why", "Lcom/wangzan101/mika/voice/SpeechFailure;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechFailure;)V", "getWhy", "()Lcom/wangzan101/mika/voice/SpeechFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Fail implements Outcome {
            public static final int $stable = 8;
            private final SpeechFailure why;

            public static /* synthetic */ Fail copy$default(Fail fail, SpeechFailure speechFailure, int i, Object obj) {
                if ((i & 1) != 0) {
                    speechFailure = fail.why;
                }
                return fail.copy(speechFailure);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SpeechFailure getWhy() {
                return this.why;
            }

            public final Fail copy(SpeechFailure why) {
                Intrinsics.checkNotNullParameter(why, "why");
                return new Fail(why);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Fail) && Intrinsics.areEqual(this.why, ((Fail) other).why);
            }

            public int hashCode() {
                return this.why.hashCode();
            }

            public String toString() {
                return "Fail(why=" + this.why + ")";
            }

            public Fail(SpeechFailure why) {
                Intrinsics.checkNotNullParameter(why, "why");
                this.why = why;
            }

            public final SpeechFailure getWhy() {
                return this.why;
            }
        }
    }

    public static /* synthetic */ Outcome afterError$default(SystemSpeech systemSpeech, int i, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z3 = false;
        }
        return systemSpeech.afterError(i, z, z2, z3);
    }

    public final Outcome afterError(int code, boolean holding, boolean heard, boolean canTryNext) {
        SpeechFailure speechFailureFailureOf = failureOf(code);
        if (speechFailureFailureOf == null && holding) {
            return Outcome.Retry.INSTANCE;
        }
        if (speechFailureFailureOf == null || heard) {
            return Outcome.Finish.INSTANCE;
        }
        if (!holding && code == 5) {
            return Outcome.Finish.INSTANCE;
        }
        if (code == 5 && canTryNext) {
            return Outcome.NextService.INSTANCE;
        }
        return new Outcome.Fail(speechFailureFailureOf);
    }

    public final Outcome afterSilence(boolean answered) {
        return answered ? Outcome.Finish.INSTANCE : new Outcome.Fail(new SpeechFailure.Unavailable(SpeechEngineSpec.Why.SystemNoResponse));
    }

    public final Outcome afterReleaseWait(boolean answered) {
        return afterSilence(answered);
    }

    public final List<RecognizerService> services(Context context) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            SystemSpeech systemSpeech = this;
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("android.speech.RecognitionService"), 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "queryIntentServices(...)");
            List<ResolveInfo> list = listQueryIntentServices;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = ((ResolveInfo) it.next()).serviceInfo;
                String strFlattenToShortString = new ComponentName(serviceInfo.packageName, serviceInfo.name).flattenToShortString();
                Intrinsics.checkNotNullExpressionValue(strFlattenToShortString, "flattenToShortString(...)");
                arrayList.add(new RecognizerService(strFlattenToShortString, serviceInfo.exported, serviceInfo.permission));
            }
            objM9749constructorimpl = Result.m9749constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        return (List) objM9749constructorimpl;
    }

    public static /* synthetic */ List attempts$default(SystemSpeech systemSpeech, List list, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return systemSpeech.attempts(list, str, z);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034 A[EDGE_INSN: B:15:0x0034->B:16:0x0035 BREAK  A[LOOP:0: B:10:0x001d->B:35:?]] */
    public final List<String> attempts(List<RecognizerService> services, String remembered, boolean compatibility) {
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(services, "services");
        if (remembered == null) {
            remembered = null;
            break;
        }
        List<RecognizerService> list = services;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    remembered = null;
                    break;
                }
            } while (!Intrinsics.areEqual(((RecognizerService) it.next()).getComponent(), remembered));
        } else {
            remembered = null;
            break;
        }
        if (services.size() >= 2 || compatibility) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : services) {
                if (!Intrinsics.areEqual(((RecognizerService) obj).getComponent(), remembered)) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.voice.SystemSpeech$attempts$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(!((RecognizerService) t).getOpen()), Boolean.valueOf(!((RecognizerService) t2).getOpen()));
                }
            });
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            Iterator it2 = listSortedWith.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((RecognizerService) it2.next()).getComponent());
            }
            arrayListEmptyList = arrayList2;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.take(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(remembered), (Iterable) CollectionsKt.listOf((Object) null)), arrayListEmptyList), 3);
    }

    public static /* synthetic */ boolean serviceCompatibility$default(SystemSpeech systemSpeech, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = Build.MANUFACTURER;
        }
        if ((i2 & 2) != 0) {
            str2 = Build.VERSION.INCREMENTAL;
        }
        if ((i2 & 4) != 0) {
            i = Build.VERSION.SDK_INT;
        }
        return systemSpeech.serviceCompatibility(str, str2, i);
    }

    public final boolean serviceCompatibility(String manufacturer, String incremental, int sdk) {
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(incremental, "incremental");
        if (sdk < 34) {
            return false;
        }
        Set of = SetsKt.setOf((Object[]) new String[]{"xiaomi", "redmi", "poco"});
        String string = StringsKt.trim((CharSequence) manufacturer).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = string.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase) && new Regex("^OS[0-9]+\\..*").matches(StringsKt.trim((CharSequence) incremental).toString());
    }

    public static /* synthetic */ String speechTag$default(SystemSpeech systemSpeech, AppLanguage appLanguage, Locale locale, int i, Object obj) {
        if ((i & 2) != 0) {
            locale = Locale.getDefault();
        }
        return systemSpeech.speechTag(appLanguage, locale);
    }

    public final String speechTag(AppLanguage language, Locale system) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(system, "system");
        if (language == AppLanguage.System) {
            return languageRegion(system);
        }
        if (Intrinsics.areEqual(language.getLanguage(), "zh")) {
            String speechTag = language.getSpeechTag();
            Intrinsics.checkNotNull(speechTag);
            return speechTag;
        }
        AppLanguage.Companion companion = AppLanguage.INSTANCE;
        String language2 = system.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language2, "getLanguage(...)");
        if (Intrinsics.areEqual(companion.modernCode$app_release(language2), language.getLanguage())) {
            String country = system.getCountry();
            Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
            if (country.length() > 0) {
                return languageRegion(system);
            }
        }
        String speechTag2 = language.getSpeechTag();
        Intrinsics.checkNotNull(speechTag2);
        return speechTag2;
    }

    private final String languageRegion(Locale locale) {
        String languageTag = new Locale.Builder().setLanguage(locale.getLanguage()).setRegion(locale.getCountry()).build().toLanguageTag();
        Intrinsics.checkNotNullExpressionValue(languageTag, "toLanguageTag(...)");
        return languageTag;
    }

    public final String installedTag(String tag, List<String> installed) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(installed, "installed");
        if (installed.contains(tag)) {
            return tag;
        }
        Pair<String, String> pairLanguageAndRegion = languageAndRegion(tag);
        String strComponent1 = pairLanguageAndRegion.component1();
        String strComponent2 = pairLanguageAndRegion.component2();
        List<String> list = installed;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(INSTANCE.languageAndRegion((String) next), TuplesKt.to(strComponent1, strComponent2)));
        String str = (String) next;
        if (str != null) {
            return str;
        }
        for (Object obj2 : list) {
            String str2 = (String) obj2;
            if (strComponent2.length() == 0 && Intrinsics.areEqual(INSTANCE.languageAndRegion(str2).getFirst(), strComponent1)) {
                obj = obj2;
                break;
            }
        }
        return (String) obj;
    }

    private final Pair<String, String> languageAndRegion(String tag) {
        Locale localeForLanguageTag = Locale.forLanguageTag(tag);
        AppLanguage.Companion companion = AppLanguage.INSTANCE;
        String language = localeForLanguageTag.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        String strModernCode$app_release = companion.modernCode$app_release(language);
        if (Intrinsics.areEqual(strModernCode$app_release, "cmn")) {
            strModernCode$app_release = "zh";
        }
        return TuplesKt.to(strModernCode$app_release, localeForLanguageTag.getCountry());
    }

    public final String isoCode(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        String language = Locale.forLanguageTag(tag).getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return language;
    }
}
