package com.wangzan101.mika.about;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: UpdateProbe.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u000278B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0016J@\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u00102\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001fJ(\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010$\u001a\u00020\u0010H\u0002J.\u0010%\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010&\u001a\u00020'H\u0082@¢\u0006\u0002\u0010(J\f\u0010)\u001a\u00020\u0010*\u00020*H\u0002J8\u0010+\u001a\u0002H,\"\u0004\b\u0000\u0010,2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020.2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u0002H,00H\u0082@¢\u0006\u0002\u00101J&\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00142\u0006\u00104\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019¨\u00069"}, d2 = {"Lcom/wangzan101/mika/about/UpdateProbe;", "", "<init>", "()V", "MAX_METADATA_BYTES", "", "TAG", "Lkotlin/text/Regex;", "APK", "DIGEST", "ROW", "fetch", "Lcom/wangzan101/mika/about/ReleaseInfo;", "client", "Lokhttp3/OkHttpClient;", TaskService.EXTRA_SOURCE, "", "apiUrl", "releasesUrl", "deviceAbis", "", "userAgent", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testClient", "getTestClient", "()Lokhttp3/OkHttpClient;", "testClient$delegate", "Lkotlin/Lazy;", "test", "prefix", "timeoutMs", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "latestTag", ImagesContract.URL, "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tagIn", "text", "get", "json", "", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readMetadata", "Lokhttp3/Response;", "execute", ExifInterface.GPS_DIRECTION_TRUE, "request", "Lokhttp3/Request;", "read", "Lkotlin/Function1;", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseAssets", "Lcom/wangzan101/mika/about/Releases$ReleaseAsset;", "html", "tag", "base", "HttpFailure", "MetadataTooLarge", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateProbe {
    private static final long MAX_METADATA_BYTES = 2097152;
    public static final UpdateProbe INSTANCE = new UpdateProbe();
    private static final Regex TAG = new Regex("releases/tag/([A-Za-z0-9._+-]+)");
    private static final Regex APK = new Regex("releases/download/[^\"'\\s<>]+?/([^\"'/\\s<>]+\\.apk)", RegexOption.IGNORE_CASE);
    private static final Regex DIGEST = new Regex("sha256:[0-9a-fA-F]{64}");
    private static final Regex ROW = new Regex("<li\\b", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: testClient$delegate, reason: from kotlin metadata */
    private static final Lazy testClient = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.about.UpdateProbe$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpdateProbe.testClient_delegate$lambda$2();
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.about.UpdateProbe$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.UpdateProbe", f = "UpdateProbe.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_15, 70, 77}, m = "fetch", n = {"client", TaskService.EXTRA_SOURCE, "releasesUrl", "deviceAbis", "userAgent", "client", TaskService.EXTRA_SOURCE, "deviceAbis", "userAgent", "base", "deviceAbis", "base", "tag"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateProbe.this.fetch(null, null, null, null, null, null, this);
        }
    }

    private UpdateProbe() {
    }

    /* JADX WARN: Code duplicated, block: B:113:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0139  */
    /* JADX WARN: Code duplicated, block: B:70:0x0147 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0180 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x0181  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x018d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0197  */
    /* JADX WARN: Code duplicated, block: B:85:0x019a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Object fetch(OkHttpClient okHttpClient, String str, String str2, String str3, List<String> list, String str4, Continuation<? super ReleaseInfo> continuation) {
        AnonymousClass1 anonymousClass1;
        OkHttpClient okHttpClient2;
        String str5;
        List<String> list2;
        String str6;
        String str7;
        OkHttpClient okHttpClient3;
        List<String> list3;
        String str8;
        Exception exc;
        String str9;
        ReleaseInfo releaseInfoFromGitHub;
        String strTrimEnd;
        String str10;
        String str11;
        String str12;
        String str13;
        Object obj;
        String str14;
        String str15 = str;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objLatestTag = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        List<Releases.ReleaseAsset> assets = null;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(objLatestTag);
                        try {
                            String str16 = str15 + str2;
                            okHttpClient2 = okHttpClient;
                            try {
                                anonymousClass2.L$0 = okHttpClient2;
                                anonymousClass2.L$1 = str15;
                                anonymousClass2.L$2 = str3;
                                anonymousClass2.L$3 = list;
                                anonymousClass2.L$4 = str4;
                                anonymousClass2.label = 1;
                                objLatestTag = get(okHttpClient, str16, str4, true, anonymousClass2);
                                if (objLatestTag == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str5 = str3;
                                list2 = list;
                                str6 = str4;
                                str9 = (String) objLatestTag;
                                str7 = str5;
                                okHttpClient3 = okHttpClient2;
                                list3 = list2;
                                str8 = str6;
                                exc = null;
                                if (str9 != null) {
                                    releaseInfoFromGitHub = Releases.INSTANCE.fromGitHub(str9, list3);
                                    if (releaseInfoFromGitHub != null) {
                                        return releaseInfoFromGitHub;
                                    }
                                }
                                if (str15.length() != 0) {
                                }
                                strTrimEnd = StringsKt.trimEnd(str7, IOUtils.DIR_SEPARATOR_UNIX);
                                anonymousClass2.L$0 = okHttpClient3;
                                anonymousClass2.L$1 = str15;
                                anonymousClass2.L$2 = list3;
                                anonymousClass2.L$3 = str8;
                                anonymousClass2.L$4 = strTrimEnd;
                                anonymousClass2.label = 2;
                                objLatestTag = latestTag(okHttpClient3, str15 + strTrimEnd + "/latest", str8, anonymousClass2);
                                if (objLatestTag == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str10 = str15;
                                String str17 = strTrimEnd;
                                str12 = (String) objLatestTag;
                                str11 = str17;
                                if (str12 == null) {
                                    return null;
                                }
                                anonymousClass2.L$0 = list3;
                                anonymousClass2.L$1 = str11;
                                anonymousClass2.L$2 = str12;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 3;
                                obj = get(okHttpClient3, str10 + str11 + "/expanded_assets/" + str12, str8, false, anonymousClass2);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str13 = str11;
                                objLatestTag = obj;
                                str14 = (String) objLatestTag;
                            } catch (Exception e) {
                                e = e;
                                str5 = str3;
                                list2 = list;
                                str6 = str4;
                                str7 = str5;
                                okHttpClient3 = okHttpClient2;
                                list3 = list2;
                                str8 = str6;
                                exc = e;
                                str9 = null;
                                if (str9 != null) {
                                    releaseInfoFromGitHub = Releases.INSTANCE.fromGitHub(str9, list3);
                                    if (releaseInfoFromGitHub != null) {
                                        return releaseInfoFromGitHub;
                                    }
                                }
                                if (str15.length() != 0) {
                                }
                                strTrimEnd = StringsKt.trimEnd(str7, IOUtils.DIR_SEPARATOR_UNIX);
                                anonymousClass2.L$0 = okHttpClient3;
                                anonymousClass2.L$1 = str15;
                                anonymousClass2.L$2 = list3;
                                anonymousClass2.L$3 = str8;
                                anonymousClass2.L$4 = strTrimEnd;
                                anonymousClass2.label = 2;
                                objLatestTag = latestTag(okHttpClient3, str15 + strTrimEnd + "/latest", str8, anonymousClass2);
                                if (objLatestTag == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str10 = str15;
                                String str18 = strTrimEnd;
                                str12 = (String) objLatestTag;
                                str11 = str18;
                                if (str12 == null) {
                                    return null;
                                }
                                anonymousClass2.L$0 = list3;
                                anonymousClass2.L$1 = str11;
                                anonymousClass2.L$2 = str12;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 3;
                                obj = get(okHttpClient3, str10 + str11 + "/expanded_assets/" + str12, str8, false, anonymousClass2);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str13 = str11;
                                objLatestTag = obj;
                                str14 = (String) objLatestTag;
                                if (str14 != null) {
                                    if (StringsKt.isBlank(str14)) {
                                        str14 = null;
                                    }
                                    if (str14 != null) {
                                        assets = INSTANCE.parseAssets(str14, str12, str13);
                                    }
                                }
                                return Releases.INSTANCE.fromPage$app_release(str12, assets, list3, str13);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            okHttpClient2 = okHttpClient;
                        }
                    } else if (i == 1) {
                        str6 = (String) anonymousClass2.L$4;
                        list2 = (List) anonymousClass2.L$3;
                        str5 = (String) anonymousClass2.L$2;
                        String str19 = (String) anonymousClass2.L$1;
                        OkHttpClient okHttpClient4 = (OkHttpClient) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure(objLatestTag);
                            str15 = str19;
                            okHttpClient2 = okHttpClient4;
                            try {
                                str9 = (String) objLatestTag;
                                str7 = str5;
                                okHttpClient3 = okHttpClient2;
                                list3 = list2;
                                str8 = str6;
                                exc = null;
                            } catch (Exception e3) {
                                e = e3;
                                str7 = str5;
                                okHttpClient3 = okHttpClient2;
                                list3 = list2;
                                str8 = str6;
                                exc = e;
                                str9 = null;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str15 = str19;
                            okHttpClient2 = okHttpClient4;
                            str7 = str5;
                            okHttpClient3 = okHttpClient2;
                            list3 = list2;
                            str8 = str6;
                            exc = e;
                            str9 = null;
                            if (str9 != null) {
                                try {
                                    releaseInfoFromGitHub = Releases.INSTANCE.fromGitHub(str9, list3);
                                } catch (CancellationException e5) {
                                    throw e5;
                                } catch (Exception unused) {
                                    releaseInfoFromGitHub = null;
                                }
                                if (releaseInfoFromGitHub != null) {
                                    return releaseInfoFromGitHub;
                                }
                            }
                            if (str15.length() != 0) {
                            }
                            strTrimEnd = StringsKt.trimEnd(str7, IOUtils.DIR_SEPARATOR_UNIX);
                            try {
                                anonymousClass2.L$0 = okHttpClient3;
                                anonymousClass2.L$1 = str15;
                                anonymousClass2.L$2 = list3;
                                anonymousClass2.L$3 = str8;
                                anonymousClass2.L$4 = strTrimEnd;
                                anonymousClass2.label = 2;
                                objLatestTag = latestTag(okHttpClient3, str15 + strTrimEnd + "/latest", str8, anonymousClass2);
                                if (objLatestTag == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str10 = str15;
                                String str110 = strTrimEnd;
                                str12 = (String) objLatestTag;
                                str11 = str110;
                                if (str12 == null) {
                                    return null;
                                }
                                anonymousClass2.L$0 = list3;
                                anonymousClass2.L$1 = str11;
                                anonymousClass2.L$2 = str12;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 3;
                                obj = get(okHttpClient3, str10 + str11 + "/expanded_assets/" + str12, str8, false, anonymousClass2);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str13 = str11;
                                objLatestTag = obj;
                                str14 = (String) objLatestTag;
                                if (str14 != null) {
                                    if (StringsKt.isBlank(str14)) {
                                        str14 = null;
                                    }
                                    if (str14 != null) {
                                        assets = INSTANCE.parseAssets(str14, str12, str13);
                                    }
                                }
                                return Releases.INSTANCE.fromPage$app_release(str12, assets, list3, str13);
                            } catch (Exception unused2) {
                                str10 = str15;
                                str11 = strTrimEnd;
                                str12 = null;
                            }
                        }
                        if (str9 != null) {
                            releaseInfoFromGitHub = Releases.INSTANCE.fromGitHub(str9, list3);
                            if (releaseInfoFromGitHub != null) {
                                return releaseInfoFromGitHub;
                            }
                        }
                        if (str15.length() != 0 && (exc instanceof HttpFailure)) {
                            return null;
                        }
                        strTrimEnd = StringsKt.trimEnd(str7, IOUtils.DIR_SEPARATOR_UNIX);
                        anonymousClass2.L$0 = okHttpClient3;
                        anonymousClass2.L$1 = str15;
                        anonymousClass2.L$2 = list3;
                        anonymousClass2.L$3 = str8;
                        anonymousClass2.L$4 = strTrimEnd;
                        anonymousClass2.label = 2;
                        objLatestTag = latestTag(okHttpClient3, str15 + strTrimEnd + "/latest", str8, anonymousClass2);
                        if (objLatestTag == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str10 = str15;
                        String str111 = strTrimEnd;
                        str12 = (String) objLatestTag;
                        str11 = str111;
                        if (str12 == null) {
                            return null;
                        }
                        anonymousClass2.L$0 = list3;
                        anonymousClass2.L$1 = str11;
                        anonymousClass2.L$2 = str12;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.label = 3;
                        obj = get(okHttpClient3, str10 + str11 + "/expanded_assets/" + str12, str8, false, anonymousClass2);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str13 = str11;
                        objLatestTag = obj;
                        str14 = (String) objLatestTag;
                    } else if (i == 2) {
                        strTrimEnd = (String) anonymousClass2.L$4;
                        str8 = (String) anonymousClass2.L$3;
                        list3 = (List) anonymousClass2.L$2;
                        str10 = (String) anonymousClass2.L$1;
                        okHttpClient3 = (OkHttpClient) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure(objLatestTag);
                            String str112 = strTrimEnd;
                            str12 = (String) objLatestTag;
                            str11 = str112;
                        } catch (Exception unused3) {
                            str11 = strTrimEnd;
                            str12 = null;
                        }
                        if (str12 == null) {
                            return null;
                        }
                        try {
                            anonymousClass2.L$0 = list3;
                            anonymousClass2.L$1 = str11;
                            anonymousClass2.L$2 = str12;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.label = 3;
                            obj = get(okHttpClient3, str10 + str11 + "/expanded_assets/" + str12, str8, false, anonymousClass2);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str13 = str11;
                            objLatestTag = obj;
                            str14 = (String) objLatestTag;
                        } catch (Exception unused4) {
                            str13 = str11;
                            str14 = null;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str12 = (String) anonymousClass2.L$2;
                        str13 = (String) anonymousClass2.L$1;
                        list3 = (List) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure(objLatestTag);
                            str14 = (String) objLatestTag;
                        } catch (Exception unused5) {
                            str14 = null;
                        }
                    }
                    if (str14 != null) {
                        if (StringsKt.isBlank(str14)) {
                            str14 = null;
                        }
                        if (str14 != null) {
                            assets = INSTANCE.parseAssets(str14, str12, str13);
                        }
                    }
                    return Releases.INSTANCE.fromPage$app_release(str12, assets, list3, str13);
                } catch (CancellationException e6) {
                    throw e6;
                }
            } catch (MetadataTooLarge unused6) {
                return null;
            } catch (CancellationException e7) {
                throw e7;
            }
        } catch (MetadataTooLarge unused7) {
            return null;
        } catch (CancellationException e8) {
            throw e8;
        }
    }

    private final OkHttpClient getTestClient() {
        return (OkHttpClient) testClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient testClient_delegate$lambda$2() {
        return UpdateChecker.INSTANCE.defaultClient();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.UpdateProbe$test$2, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateProbe.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/about/ReleaseInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.UpdateProbe$test$2", f = "UpdateProbe.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReleaseInfo>, Object> {
        final /* synthetic */ String $apiUrl;
        final /* synthetic */ OkHttpClient $client;
        final /* synthetic */ String $prefix;
        final /* synthetic */ String $releasesUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OkHttpClient okHttpClient, String str, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$client = okHttpClient;
            this.$prefix = str;
            this.$apiUrl = str2;
            this.$releasesUrl = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$client, this.$prefix, this.$apiUrl, this.$releasesUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReleaseInfo> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = UpdateProbe.INSTANCE.fetch(this.$client, this.$prefix, this.$apiUrl, this.$releasesUrl, CollectionsKt.emptyList(), "Saux", this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (ReleaseInfo) obj;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public final Object test(String str, OkHttpClient okHttpClient, String str2, String str3, long j, Continuation<? super ReleaseInfo> continuation) {
        return TimeoutKt.withTimeoutOrNull(j, new AnonymousClass2(okHttpClient, str, str2, str3, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object latestTag(OkHttpClient okHttpClient, String str, String str2, Continuation<? super String> continuation) {
        return execute(okHttpClient.newBuilder().followRedirects(false).build(), new Request.Builder().url(str).header("User-Agent", str2).build(), new Function1() { // from class: com.wangzan101.mika.about.UpdateProbe$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpdateProbe.latestTag$lambda$4((Response) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String latestTag$lambda$4(Response resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        int iCode = resp.code();
        if (300 > iCode || iCode >= 400) {
            if (!resp.isSuccessful()) {
                return null;
            }
            UpdateProbe updateProbe = INSTANCE;
            return updateProbe.tagIn(updateProbe.readMetadata(resp));
        }
        String strHeader$default = Response.header$default(resp, "Location", null, 2, null);
        if (strHeader$default != null) {
            return INSTANCE.tagIn(strHeader$default);
        }
        return null;
    }

    private final String tagIn(String text) {
        List<String> groupValues;
        MatchResult matchResultFind$default = Regex.find$default(TAG, text, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
            return null;
        }
        return groupValues.get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object get(OkHttpClient okHttpClient, String str, String str2, boolean z, Continuation<? super String> continuation) {
        Request.Builder builderHeader = new Request.Builder().url(str).header("User-Agent", str2);
        if (z) {
            builderHeader.header("Accept", "application/vnd.github+json").header("X-GitHub-Api-Version", "2022-11-28");
        }
        return execute(okHttpClient, builderHeader.build(), new Function1() { // from class: com.wangzan101.mika.about.UpdateProbe$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpdateProbe.get$lambda$5((Response) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String get$lambda$5(Response resp) throws HttpFailure {
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.code() == 404 && ReleaseHttpPolicy.classifyResponse(404, false) == ReleaseHttpPolicy.Status.UP_TO_DATE) {
            return null;
        }
        if (!resp.isSuccessful()) {
            throw new HttpFailure(resp.code());
        }
        return INSTANCE.readMetadata(resp);
    }

    private final String readMetadata(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            throw new IOException("empty body");
        }
        if (responseBodyBody.getContentLength() > MAX_METADATA_BYTES || responseBodyBody.getBodySource().request(2097153L)) {
            throw new MetadataTooLarge();
        }
        return responseBodyBody.string();
    }

    private final List<Releases.ReleaseAsset> parseAssets(String html, String tag, String base) {
        List<String> groupValues;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = html;
        for (String str3 : CollectionsKt.drop(Regex.split$default(ROW, str2, 0, 2, null), 1)) {
            MatchResult matchResultFind$default = Regex.find$default(APK, str3, 0, 2, null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null) {
                List list = SequencesKt.toList(SequencesKt.distinct(SequencesKt.map(Regex.findAll$default(DIGEST, str3, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.about.UpdateProbe$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateProbe.parseAssets$lambda$7((MatchResult) obj);
                    }
                })));
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                if (!linkedHashMap2.containsKey(str)) {
                    linkedHashMap2.put(str, CollectionsKt.singleOrNull(list));
                }
                if (linkedHashMap.size() >= 32) {
                    break;
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            Iterator it = Regex.findAll$default(APK, str2, 0, 2, null).iterator();
            while (it.hasNext()) {
                String str4 = ((MatchResult) it.next()).getGroupValues().get(1);
                LinkedHashMap linkedHashMap3 = linkedHashMap;
                if (!linkedHashMap3.containsKey(str4)) {
                    linkedHashMap3.put(str4, null);
                }
            }
        }
        LinkedHashMap linkedHashMap4 = linkedHashMap;
        ArrayList arrayList = new ArrayList(linkedHashMap4.size());
        for (Map.Entry entry : linkedHashMap4.entrySet()) {
            String str5 = (String) entry.getKey();
            arrayList.add(new Releases.ReleaseAsset(str5, base + "/download/" + tag + "/" + str5, null, (String) entry.getValue()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseAssets$lambda$7(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: compiled from: UpdateProbe.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/about/UpdateProbe$HttpFailure;", "Ljava/io/IOException;", "code", "", "<init>", "(I)V", "getCode", "()I", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class HttpFailure extends IOException {
        private final int code;

        public HttpFailure(int i) {
            super("HTTP " + i);
            this.code = i;
        }

        public final int getCode() {
            return this.code;
        }
    }

    /* JADX INFO: compiled from: UpdateProbe.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/about/UpdateProbe$MetadataTooLarge;", "Ljava/io/IOException;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class MetadataTooLarge extends IOException {
        public MetadataTooLarge() {
            super("update metadata exceeds 2097152 bytes");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object execute(OkHttpClient okHttpClient, Request request, final Function1<? super Response, ? extends T> function1, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Call callNewCall = okHttpClient.newCall(request);
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.wangzan101.mika.about.UpdateProbe$execute$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                callNewCall.cancel();
            }
        });
        callNewCall.enqueue(new Callback() { // from class: com.wangzan101.mika.about.UpdateProbe$execute$2$2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                Continuation continuation2 = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(e)));
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                try {
                    Response response2 = response;
                    try {
                        Object objInvoke = function1.invoke(response2);
                        CloseableKt.closeFinally(response2, null);
                        Continuation continuation2 = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m9749constructorimpl(objInvoke));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(response2, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    Continuation continuation3 = cancellableContinuationImpl2;
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation3.resumeWith(Result.m9749constructorimpl(ResultKt.createFailure(e)));
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
