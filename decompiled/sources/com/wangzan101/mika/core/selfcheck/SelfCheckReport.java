package com.wangzan101.mika.core.selfcheck;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SelfCheckReport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/selfcheck/SelfCheckReport;", "", "<init>", "()V", "HEADER", "", "MAX_DETAIL", "", "render", "state", "Lcom/wangzan101/mika/core/selfcheck/SelfCheckState;", "sanitize", "Lkotlin/Function1;", "line", "r", "Lcom/wangzan101/mika/core/selfcheck/CheckResult;", "label", "s", "Lcom/wangzan101/mika/core/selfcheck/CheckStatus;", ShellService.KEY_COPY_SUMMARY, "oneLine", "gb", "bytes", "", "issueTitle", "f", "Lcom/wangzan101/mika/core/selfcheck/DeviceFacts;", "issueUrl", "newIssue", "ISSUE_TEMPLATE", "encode", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfCheckReport {
    public static final String HEADER = "Mika self-check";
    public static final SelfCheckReport INSTANCE = new SelfCheckReport();
    public static final String ISSUE_TEMPLATE = "device-report.yml";
    private static final int MAX_DETAIL = 200;

    /* JADX INFO: compiled from: SelfCheckReport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckStatus.values().length];
            try {
                iArr[CheckStatus.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckStatus.Running.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckStatus.Pass.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CheckStatus.Partial.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CheckStatus.Fail.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CheckStatus.Skipped.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String render$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    private SelfCheckReport() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String render$default(SelfCheckReport selfCheckReport, SelfCheckState selfCheckState, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.core.selfcheck.SelfCheckReport$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SelfCheckReport.render$lambda$0((String) obj2);
                }
            };
        }
        return selfCheckReport.render(selfCheckState, function1);
    }

    public final String render(SelfCheckState state, Function1<? super String, String> sanitize) {
        String appVersion;
        String str;
        String appBuild;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sanitize, "sanitize");
        StringBuilder sb = new StringBuilder();
        DeviceFacts facts = state.getFacts();
        String str2 = "?";
        if (facts == null || (appVersion = facts.getAppVersion()) == null) {
            appVersion = "?";
        }
        if (facts != null && (appBuild = facts.getAppBuild()) != null) {
            str2 = appBuild;
        }
        sb.append("Mika self-check " + appVersion + " (build " + str2 + ")").append('\n');
        if (facts != null) {
            String modelName = facts.getModelName();
            String androidRelease = facts.getAndroidRelease();
            int sdk = facts.getSdk();
            String str3 = (String) CollectionsKt.firstOrNull((List) facts.getAbis());
            if (str3 == null) {
                str3 = "unknown ABI";
            }
            sb.append("Device: " + modelName + ", Android " + androidRelease + " (SDK " + sdk + "), " + str3 + ", RAM " + INSTANCE.gb(facts.getRamBytes()) + ", " + facts.getScreenWidth() + "x" + facts.getScreenHeight()).append('\n');
            Boolean wirelessDebugging = facts.getWirelessDebugging();
            if (Intrinsics.areEqual((Object) wirelessDebugging, (Object) true)) {
                str = "present";
            } else if (Intrinsics.areEqual((Object) wirelessDebugging, (Object) false)) {
                str = "missing";
            } else {
                if (wirelessDebugging != null) {
                    throw new NoWhenBranchMatchedException();
                }
                str = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            sb.append("Wireless debugging: ".concat(str)).append('\n');
            Boolean developerOptionsPage = facts.getDeveloperOptionsPage();
            if (developerOptionsPage != null) {
                sb.append("Developer options page: ".concat(developerOptionsPage.booleanValue() ? "present" : "missing")).append('\n');
            }
            if (facts.getPhoneControlUnavailable()) {
                sb.append("Phone control: unavailable in this environment\n");
            }
        } else {
            sb.append("Device: unknown\n");
        }
        sb.append(INSTANCE.summary(state)).append("\n\n");
        Iterator<CheckResult> it = state.getResults().iterator();
        while (it.hasNext()) {
            sb.append(INSTANCE.line(it.next())).append('\n');
        }
        return sanitize.invoke(StringsKt.trimEnd((CharSequence) sb.toString()).toString() + StringUtils.LF);
    }

    public final String line(CheckResult r) {
        Intrinsics.checkNotNullParameter(r, "r");
        String strOneLine = oneLine(r.getDetail());
        return r.getCheck().getNumber() + StringUtils.SPACE + r.getCheck().getKey() + ": " + label(r.getStatus()) + (strOneLine.length() == 0 ? "" : " — " + strOneLine);
    }

    public final String label(CheckStatus s) {
        Intrinsics.checkNotNullParameter(s, "s");
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                return "PENDING";
            case 2:
                return DebugCoroutineInfoImplKt.RUNNING;
            case 3:
                return "PASS";
            case 4:
                return "PARTIAL";
            case 5:
                return "FAIL";
            case 6:
                return "SKIPPED";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String summary(SelfCheckState s) {
        final List<CheckResult> results = s.getResults();
        Map mapEachCount = GroupingKt.eachCount(new Grouping<CheckResult, CheckStatus>() { // from class: com.wangzan101.mika.core.selfcheck.SelfCheckReport$summary$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<CheckResult> sourceIterator() {
                return results.iterator();
            }

            @Override // kotlin.collections.Grouping
            public CheckStatus keyOf(CheckResult element) {
                return element.getStatus();
            }
        });
        String str = summary$c(mapEachCount, CheckStatus.Pass) + " pass, " + summary$c(mapEachCount, CheckStatus.Partial) + " partial, " + summary$c(mapEachCount, CheckStatus.Fail) + " fail, " + summary$c(mapEachCount, CheckStatus.Skipped) + " skipped";
        long elapsedMs = (s.getElapsedMs() + ((long) 500)) / ((long) 1000);
        return (s.getPhase() == SelfCheckState.Phase.Cancelled ? new StringBuilder("Result: cancelled after ").append(elapsedMs).append(" s; ").append(str) : new StringBuilder("Result: ").append(str).append(" in ").append(elapsedMs).append(" s")).toString();
    }

    private static final int summary$c(Map<CheckStatus, Integer> map, CheckStatus checkStatus) {
        Integer num = map.get(checkStatus);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final String oneLine(String s) {
        String string = StringsKt.trim((CharSequence) new Regex("\\s+").replace(s, StringUtils.SPACE)).toString();
        if (string.length() <= 200) {
            return string;
        }
        return StringsKt.take(string, 199) + "…";
    }

    private final String gb(long bytes) {
        if (bytes <= 0) {
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1.073741824E9d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String issueTitle(DeviceFacts f) {
        if (f == null) {
            return "[兼容性]";
        }
        return StringsKt.trim((CharSequence) ("[兼容性] Android " + f.getAndroidRelease() + StringUtils.SPACE + StringsKt.trim((CharSequence) f.getModel()).toString())).toString();
    }

    public final String issueUrl(String newIssue, DeviceFacts f) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(newIssue, "newIssue");
        return newIssue + "?template=device-report.yml&title=" + encode(issueTitle(f));
    }

    private final String encode(String s) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(s, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }
}
