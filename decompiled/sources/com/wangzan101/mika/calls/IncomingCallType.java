package com.wangzan101.mika.calls;

import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IncomingCallType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B%\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/calls/IncomingCallType;", "", TerminalActivity.EXTRA_TITLE, "", "labels", "", "", "<init>", "(Ljava/lang/String;II[Ljava/lang/String;)V", "getTitle", "()I", "[Ljava/lang/String;", "TAKEOUT", "PARCEL", "DELIVERY", "SALES", "BROKER", "FINANCIAL_SALES", "SPAM", "FRAUD", "HIGH_RISK", "BUSINESS", "TRANSPORT", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum IncomingCallType {
    TAKEOUT(R.string.calls_type_takeout, "外卖", "外卖配送", "外卖送餐", "外卖骑手", "餐饮外卖", "送餐服务", "送餐"),
    PARCEL(R.string.calls_type_parcel, "快递", "快递物流", "物流快递", "快递配送", "快递服务", "快递员"),
    DELIVERY(R.string.calls_type_delivery, "配送", "物流", "物流电话", "快递送餐", "快递外卖", "快递/外卖", "快递／外卖", "快递/送餐", "快递、外卖", "快递或外卖", "Delivery"),
    SALES(R.string.calls_type_sales, "广告", "广告推销", "广告推销电话", "电话推销", "营销电话", "推销电话", "广告营销", "推销"),
    BROKER(R.string.calls_type_broker, "房产中介", "房产中介电话", "房地产中介", "中介", "中介电话"),
    FINANCIAL_SALES(R.string.calls_type_financial_sales, "保险理财", "保险推销", "理财推销"),
    SPAM(R.string.calls_type_spam, "骚扰", "骚扰电话", "Spam", "Suspected spam"),
    FRAUD(R.string.calls_type_fraud, "诈骗", "诈骗电话", "欺诈电话", "钓鱼", "钓鱼电话"),
    HIGH_RISK(R.string.calls_type_high_risk, "高风险", "高风险电话", "高风险来电"),
    BUSINESS(R.string.calls_type_business, "银行", "银行客服", "银行服务", "运营商", "运营商客服", "运营商服务", "客服热线", "客服电话", "客服来电", "企业来电", "商家来电", "企业号码"),
    TRANSPORT(R.string.calls_type_transport, "出租车", "网约车");

    private static final Regex bareSource;
    private static final Map<String, IncomingCallType> byLabel;
    private static final String count = "[0-9]{1,5}(?:位用户|个用户|人|次)";
    private static final Regex prefix;
    private static final Regex suffix;
    private final String[] labels;
    private final int title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<IncomingCallType> getEntries() {
        return $ENTRIES;
    }

    IncomingCallType(int i, String... strArr) {
        this.title = i;
        this.labels = strArr;
    }

    public final int getTitle() {
        return this.title;
    }

    static {
        EnumEntries<IncomingCallType> entries = getEntries();
        ArrayList arrayList = new ArrayList();
        for (IncomingCallType incomingCallType : entries) {
            String[] strArr = incomingCallType.labels;
            ArrayList arrayList2 = new ArrayList(strArr.length);
            for (String str : strArr) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList2.add(TuplesKt.to(lowerCase, incomingCallType));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        byLabel = MapsKt.toMap(arrayList);
        prefix = new Regex("^(?:(?:该号码|此号码)?(?:已被|被|已有|已)?[0-9]{1,5}(?:位用户|个用户|人|次)(?:标记|标注)(?:为|成)?|(?:号码标记|来电标记)[：:])\\s*[：:]?\\s*");
        suffix = new Regex("\\s*(?:[（(]\\s*(?:[0-9]{1,5}(?:位用户|个用户|人|次)(?:标记|标注)|[^（）()]{1,10}(?:标记|标注))\\s*[）)]|[0-9]{1,5}(?:位用户|个用户|人|次)(?:标记|标注))$");
        bareSource = new Regex("\\s*[（(][^（）()]{1,10}[）)]$");
    }

    /* JADX INFO: compiled from: IncomingCallType.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/calls/IncomingCallType$Companion;", "", "<init>", "()V", "byLabel", "", "", "Lcom/wangzan101/mika/calls/IncomingCallType;", "count", "prefix", "Lkotlin/text/Regex;", "suffix", "bareSource", "fromLabel", "text", "requireMark", "", "fromLabel$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ IncomingCallType fromLabel$app_release$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.fromLabel$app_release(str, z);
        }

        public final IncomingCallType fromLabel$app_release(String text, boolean requireMark) {
            Intrinsics.checkNotNullParameter(text, "text");
            int length = text.length();
            if (2 > length || length >= 81) {
                return null;
            }
            String string = StringsKt.trim((CharSequence) text).toString();
            String strReplaceFirst = IncomingCallType.prefix.replaceFirst(string, "");
            for (int i = 0; i < 2; i++) {
                strReplaceFirst = StringsKt.trim((CharSequence) IncomingCallType.suffix.replaceFirst(strReplaceFirst, "")).toString();
                String str = strReplaceFirst;
                if (new Regex("标记|标注").containsMatchIn(str)) {
                    strReplaceFirst = StringsKt.trim((CharSequence) IncomingCallType.bareSource.replaceFirst(str, "")).toString();
                }
            }
            if (requireMark && Intrinsics.areEqual(strReplaceFirst, string)) {
                return null;
            }
            String strRemovePrefix = StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) StringsKt.removeSurrounding(StringsKt.removeSurrounding(StringsKt.removeSurrounding(StringsKt.removeSurrounding(strReplaceFirst, (CharSequence) "“", (CharSequence) "”"), (CharSequence) "「", (CharSequence) "」"), (CharSequence) "【", (CharSequence) "】"), (CharSequence) "\"")).toString(), (CharSequence) "疑似"), (CharSequence) "涉嫌");
            Map map = IncomingCallType.byLabel;
            String lowerCase = strRemovePrefix.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return (IncomingCallType) map.get(lowerCase);
        }
    }
}
