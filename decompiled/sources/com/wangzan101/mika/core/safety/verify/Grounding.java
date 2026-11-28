package com.wangzan101.mika.core.safety.verify;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ui.UsageCopy;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.Normalizer;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Grounding.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0006vwxyz{B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000bH\u0002J\u001c\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$J\u000e\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bJ\u0010\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0010\u0010(\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020+0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J$\u0010/\u001a\b\u0012\u0004\u0012\u00020+0$2\u0006\u0010&\u001a\u00020\u000b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b01H\u0002J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J\f\u00103\u001a\u00020\u001f*\u000204H\u0002J\f\u00105\u001a\u00020\u001f*\u000204H\u0002J \u00106\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u0018H\u0002J0\u00109\u001a\b\u0012\u0004\u0012\u00020\u0018012\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000b2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020+0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b012\u0006\u0010&\u001a\u00020\u000bH\u0002J\"\u0010B\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0$\u0012\u0004\u0012\u00020\u000b0C2\u0006\u0010&\u001a\u00020\u000bH\u0002J\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020E0$2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$H\u0002J\u001c\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$J+\u0010H\u001a\u0004\u0018\u00010\u001f2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$¢\u0006\u0002\u0010IJ\u001e\u0010N\u001a\b\u0012\u0004\u0012\u00020=0$2\u0006\u0010O\u001a\u00020-2\u0006\u0010<\u001a\u00020=H\u0002J&\u0010P\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010Q2\u0006\u0010R\u001a\u00020\u000bH\u0002J6\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000b012\u0006\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u000b2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\b\u0010<\u001a\u0004\u0018\u00010=H\u0002J\u001a\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010]\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020\u000bH\u0002J\u001a\u0010_\u001a\u0004\u0018\u00010[2\u0006\u0010]\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020\u000bH\u0002J \u0010a\u001a\u00020\u001f2\u0006\u0010b\u001a\u00020c2\u0006\u0010R\u001a\u00020c2\u0006\u0010d\u001a\u00020\u001fH\u0002J\u0012\u0010h\u001a\u0004\u0018\u00010c2\u0006\u0010&\u001a\u00020\u000bH\u0002J*\u0010i\u001a\b\u0012\u0004\u0012\u00020\u000b012\u0006\u0010T\u001a\u00020\u000b2\u0012\u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001f0kH\u0002J\u0018\u0010m\u001a\u00020\u001f2\u0006\u0010n\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020\u000bH\u0002J0\u0010t\u001a\u00020u2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010Z\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020[0C0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000¨\u0006|"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Grounding;", "", "<init>", "()V", "QUOTED", "Lkotlin/text/Regex;", "EVIDENCE", "NUMBER", "THOUSANDS", "DIGITS", "UNIT_WORDS", "", "ORDINAL", "DATE", "UNIT_AFTER", "CURRENCY_BEFORE", "ZERO_WIDTH", "MARKUP", "FRAGMENT_BREAK", "PIECE_BREAK", "REF_CITATION", "FOOTNOTE", "MAGNITUDE", "", "", "APP_HEADER", "MIN_FRAGMENT", "MIN_LINE_IN_BASIS", "CUT", "BEFORE_CUT", "isCut", "", "line", "builtOnTruncated", TaskService.EXTRA_ANSWER, "screens", "", "stripRefs", "s", "canon", "norm", "quotes", "num", "Lcom/wangzan101/mika/core/safety/verify/Grounding$Num;", "m", "Lkotlin/text/MatchResult;", "numbers", "valueNumbers", "known", "", "components", "isAsciiLetter", "", "isAsciiAlnum", "wholeToken", RootControl.KEY_START, "end", "hitLines", TaskService.EXTRA_GOAL, "text", "today", "Ljava/time/LocalDate;", "screenNumbers", "screenComponents", "ALNUM_RUN", "alnumRuns", "idTokens", "Lkotlin/Pair;", "lines", "Lcom/wangzan101/mika/core/safety/verify/Grounding$Line;", "quoteInReads", "quote", "found", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Boolean;", "RELATIVE_DAY", "WEEKDAY_CHARS", "WEEK_AHEAD", "", "resolve", "word", "dateParts", "Lkotlin/Triple;", "d", "clockDates", "body", "basis", "said", "NUM_TOKEN", "OPERAND", "EXPRESSION", "UNITS", "Lcom/wangzan101/mika/core/safety/verify/Grounding$Unit;", "unitOf", "before", "after", "operandUnit", "APPROX_BEFORE", "roundsTo", "x", "Ljava/math/BigDecimal;", "approx", "MAX_ROUND_POWER", "MAX_ROUND_ERROR", "HUNDRED", "plainValue", "computed", "grounded", "Lkotlin/Function1;", "PLACEHOLDER", "template", "q", "plain", "EMPHASIS", "LIST_MARK", "LABEL_VALUE", "MIN_ITEM", "check", "Lcom/wangzan101/mika/core/safety/verify/Grounding$Result;", "Num", "Kind", "Claim", "Result", "Line", "Unit", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Grounding {
    private static final Regex APPROX_BEFORE;
    public static final String APP_HEADER = "当前 App:";
    private static final String CUT = "...";
    private static final Regex EMPHASIS;
    private static final BigDecimal HUNDRED;
    private static final Regex LABEL_VALUE;
    private static final Regex LIST_MARK;
    private static final BigDecimal MAX_ROUND_ERROR;
    private static final int MAX_ROUND_POWER = 6;
    private static final int MIN_FRAGMENT = 4;
    private static final int MIN_ITEM = 2;
    private static final int MIN_LINE_IN_BASIS = 2;
    private static final String NUM_TOKEN = "(\\d+(?:,\\d{3})*(?:\\.\\d+)?)";
    private static final String OPERAND = "([¥$€£]?)\\s*(\\d+(?:,\\d{3})*(?:\\.\\d+)?)\\s*([\\p{L}℃°%]{0,4})\\s*(?:[(（][^()（）\\n]{1,20}[)）])?\\s*";
    private static final Regex PLACEHOLDER;
    private static final List<Pair<String, Unit>> UNITS;
    private static final String UNIT_WORDS = "公里|千米|米|厘米|毫米|公斤|千克|斤|克|吨|元|块|角|小时|分钟|秒|岁|度|分|人|次|个|条|件|万|亿|千[米克瓦卡帕焦]|[A-Za-z%℃°]";
    private static final long WEEK_AHEAD = 7;
    public static final Grounding INSTANCE = new Grounding();
    private static final Regex QUOTED = new Regex("「([^」]*)」|『([^』]*)』|“([^”]*)”|\"([^\"]*)\"|‘([^’]*)’");
    private static final Regex EVIDENCE = new Regex("依据\\**\\s*[:：]");
    private static final Regex NUMBER = new Regex("(?<!\\d)(?<!\\d[.,])\\d+(?:[.,]\\d+)*(?!\\d)([ \\t]*(?:[亿万]|千(?![米克瓦卡帕焦])))?");
    private static final Regex THOUSANDS = new Regex("^\\d{1,3}(?:,\\d{3})+(?:\\.\\d+)?$");
    private static final Regex DIGITS = new Regex("\\d+");
    private static final Regex ORDINAL = new Regex("第[ \\t]*\\d+[ \\t]*(?=[条个集页项张篇步名位行章节轮次题])|前[ \\t]*\\d+[ \\t]*(?=[个条名位项篇张])|(?i:top)[ \\t]*\\d+|(?i:no)\\.[ \\t]*\\d+|#\\d+|(?m)^[ \\t]*\\d+[ \\t]*[.、)）](?!\\d)|(?m)(?:^|(?<=[「『“\"‘]))[ \\t]*\\d{1,3}[ \\t]*[.、](?!\\d)|(?m)(?:^|(?<=[「『“\"‘]))[ \\t]*\\d{1,3}[ \\t]+(?=\\p{L})(?!公里|千米|米|厘米|毫米|公斤|千克|斤|克|吨|元|块|角|小时|分钟|秒|岁|度|分|人|次|个|条|件|万|亿|千[米克瓦卡帕焦]|[A-Za-z%℃°])");
    private static final Regex DATE = new Regex("(?<!\\d)(?:\\d{4}\\s*[-/年]\\s*\\d{1,2}(?:\\s*[-/月]\\s*\\d{1,2}\\s*[日号]?)?|\\d{4}\\.\\d{1,2}\\.\\d{1,2}|\\d{1,2}\\s*月\\s*\\d{1,2}\\s*[日号]?|\\d{1,2}\\s*:\\s*\\d{2}(?:\\s*:\\s*\\d{2})?)(?!\\d)");
    private static final Regex UNIT_AFTER = new Regex("^\\s*(?:%|‰|元|块|角|美元|欧元|日元|港元|英镑|℃|°|度|公里|千米|米|厘米|毫米|公斤|千克|斤|克|吨|小时|分钟|秒|毫秒|岁|英寸|寸|折|星|(?:km|cm|mm|kg|mAh|GB|MB|KB|TB|Hz|ms|[kKwWmgGM])(?![A-Za-z]))");
    private static final Regex CURRENCY_BEFORE = new Regex("[¥$€£]\\s*$");
    private static final Regex ZERO_WIDTH = new Regex("[\\u200B\\u200C\\u200D\\uFEFF\\u2060]");
    private static final Regex MARKUP = new Regex("\\*\\*|__|~~|`");
    private static final Regex FRAGMENT_BREAK = new Regex("[^\\p{L}]+");
    private static final Regex PIECE_BREAK = new Regex("[^\\p{L}\\p{N}]+");
    private static final Regex REF_CITATION = new Regex("[(\\[【]\\s*@[ev]\\d+(?:\\s*[,、]\\s*@[ev]\\d+)*\\s*[)\\]】]|(?<![A-Za-z0-9_])@[ev]\\d+(?!\\d)");
    private static final Regex FOOTNOTE = new Regex("\\[\\^?\\d{1,3}]|【\\d{1,3}】");
    private static final Map<String, Integer> MAGNITUDE = MapsKt.mapOf(TuplesKt.to("亿", 8), TuplesKt.to("万", 4), TuplesKt.to("千", 3));
    private static final Regex BEFORE_CUT = new Regex("([^\\n.「」『』“”\"]{2,20})\\.\\.\\.");
    private static final Regex ALNUM_RUN = new Regex("[A-Za-z0-9]+");
    private static final Regex RELATIVE_DAY = new Regex("今天|今日|明天|明日|后天|昨天|昨日|(?:周|星期|礼拜)([一二三四五六日天])");
    private static final String WEEKDAY_CHARS = "一二三四五六日";
    private static final Regex EXPRESSION = new Regex("([¥$€£]?)\\s*(\\d+(?:,\\d{3})*(?:\\.\\d+)?)\\s*([\\p{L}℃°%]{0,4})\\s*(?:[(（][^()（）\\n]{1,20}[)）])?\\s*([+\\-−×*÷/])\\s*([¥$€£]?)\\s*(\\d+(?:,\\d{3})*(?:\\.\\d+)?)\\s*([\\p{L}℃°%]{0,4})\\s*(?:[(（][^()（）\\n]{1,20}[)）])?\\s*(=|≈)\\s*(约|≈)?\\s*([¥$€£]?)\\s*(\\d+(?:,\\d{3})*(?:\\.\\d+)?)(\\s*%)?\\s*([\\p{L}℃°]{0,4})");

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Grounding$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "Quote", "Number", "Date", UsageCopy.UNIT, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        Quote,
        Number,
        Date,
        Token;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.Quote.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kind.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kind.Date.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Kind.Token.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean isAsciiLetter(char c) {
        return ('a' <= c && c < '{') || ('A' <= c && c < '[');
    }

    private Grounding() {
    }

    static {
        BigDecimal ONE = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
        BigDecimal ONE2 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE2, "ONE");
        BigDecimal ONE3 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE3, "ONE");
        BigDecimal ONE4 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE4, "ONE");
        BigDecimal ONE5 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE5, "ONE");
        BigDecimal ONE6 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE6, "ONE");
        BigDecimal ONE7 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE7, "ONE");
        BigDecimal ONE8 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE8, "ONE");
        BigDecimal ONE9 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE9, "ONE");
        BigDecimal ONE10 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE10, "ONE");
        BigDecimal ONE11 = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE11, "ONE");
        UNITS = CollectionsKt.sortedWith(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("公里", new Unit("length", new BigDecimal(1000))), TuplesKt.to("千米", new Unit("length", new BigDecimal(1000))), TuplesKt.to("km", new Unit("length", new BigDecimal(1000))), TuplesKt.to("米", new Unit("length", ONE)), TuplesKt.to("m", new Unit("length", ONE2)), TuplesKt.to("人民币", new Unit("cny", ONE3)), TuplesKt.to("RMB", new Unit("cny", ONE4)), TuplesKt.to("元", new Unit("cny", ONE5)), TuplesKt.to("块", new Unit("cny", ONE6)), TuplesKt.to("¥", new Unit("cny", ONE7)), TuplesKt.to("千克", new Unit("mass", new BigDecimal(1000))), TuplesKt.to("公斤", new Unit("mass", new BigDecimal(1000))), TuplesKt.to("kg", new Unit("mass", new BigDecimal(1000))), TuplesKt.to("克", new Unit("mass", ONE8)), TuplesKt.to("g", new Unit("mass", ONE9)), TuplesKt.to("小时", new Unit("time", new BigDecimal(3600))), TuplesKt.to("h", new Unit("time", new BigDecimal(3600))), TuplesKt.to("分钟", new Unit("time", new BigDecimal(60))), TuplesKt.to("min", new Unit("time", new BigDecimal(60))), TuplesKt.to("百分之", new Unit("percent", ONE10)), TuplesKt.to("%", new Unit("percent", ONE11))}), new Comparator() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$special$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((String) ((Pair) t2).getFirst()).length()), Integer.valueOf(((String) ((Pair) t).getFirst()).length()));
            }
        });
        APPROX_BEFORE = new Regex("(?:约|≈)\\s*[¥$€£]?\\s*$");
        MAX_ROUND_ERROR = new BigDecimal("0.05");
        HUNDRED = new BigDecimal(100);
        PLACEHOLDER = new Regex("(?<![A-Za-z])[A-Za-z](?![A-Za-z])");
        EMPHASIS = new Regex("\\*\\*|__|`");
        LIST_MARK = new Regex("^[ \\t]*(?:\\(?\\d{1,3}[.、)）:：]|（\\d{1,3}）|[①-⑳]|[-*•·])[ \\t]*");
        LABEL_VALUE = new Regex("^[^:：]{1,12}[:：]\\s*(.+)$");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0000J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Grounding$Num;", "", "value", "", "magnitude", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getMagnitude", "scaled", "getScaled", "matches", "", "screen", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Num {
        private final String magnitude;
        private final String scaled;
        private final String value;

        public static /* synthetic */ Num copy$default(Num num, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = num.value;
            }
            if ((i & 2) != 0) {
                str2 = num.magnitude;
            }
            return num.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMagnitude() {
            return this.magnitude;
        }

        public final Num copy(String value, String magnitude) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(magnitude, "magnitude");
            return new Num(value, magnitude);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Num)) {
                return false;
            }
            Num num = (Num) other;
            return Intrinsics.areEqual(this.value, num.value) && Intrinsics.areEqual(this.magnitude, num.magnitude);
        }

        public int hashCode() {
            return (this.value.hashCode() * 31) + this.magnitude.hashCode();
        }

        public String toString() {
            return "Num(value=" + this.value + ", magnitude=" + this.magnitude + ")";
        }

        public Num(String value, String magnitude) {
            String plainString;
            BigDecimal bigDecimalMovePointRight;
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(magnitude, "magnitude");
            this.value = value;
            this.magnitude = magnitude;
            BigDecimal bigDecimalOrNull = StringsKt.toBigDecimalOrNull(value);
            if (bigDecimalOrNull != null) {
                Integer num = (Integer) Grounding.MAGNITUDE.get(magnitude);
                if (num != null && (bigDecimalMovePointRight = bigDecimalOrNull.movePointRight(num.intValue())) != null) {
                    bigDecimalOrNull = bigDecimalMovePointRight;
                }
                plainString = bigDecimalOrNull.stripTrailingZeros().toPlainString();
            } else {
                plainString = null;
            }
            this.scaled = plainString;
        }

        public final String getMagnitude() {
            return this.magnitude;
        }

        public final String getValue() {
            return this.value;
        }

        public final String getScaled() {
            return this.scaled;
        }

        public final boolean matches(Num screen) {
            String str;
            Intrinsics.checkNotNullParameter(screen, "screen");
            return (Intrinsics.areEqual(this.value, screen.value) && (this.magnitude.length() == 0 || Intrinsics.areEqual(this.magnitude, screen.magnitude))) || ((str = this.scaled) != null && Intrinsics.areEqual(str, screen.scaled));
        }
    }

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Grounding$Claim;", "", "kind", "Lcom/wangzan101/mika/core/safety/verify/Grounding$Kind;", "text", "", "<init>", "(Lcom/wangzan101/mika/core/safety/verify/Grounding$Kind;Ljava/lang/String;)V", "getKind", "()Lcom/wangzan101/mika/core/safety/verify/Grounding$Kind;", "getText", "()Ljava/lang/String;", "visualOnly", "", "getVisualOnly", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Claim {
        private final Kind kind;
        private final String text;

        public static /* synthetic */ Claim copy$default(Claim claim, Kind kind, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                kind = claim.kind;
            }
            if ((i & 2) != 0) {
                str = claim.text;
            }
            return claim.copy(kind, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Claim copy(Kind kind, String text) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Claim(kind, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Claim)) {
                return false;
            }
            Claim claim = (Claim) other;
            return this.kind == claim.kind && Intrinsics.areEqual(this.text, claim.text);
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Claim(kind=" + this.kind + ", text=" + this.text + ")";
        }

        public Claim(Kind kind, String text) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            this.kind = kind;
            this.text = text;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean getVisualOnly() {
            if (this.kind != Kind.Quote) {
                return false;
            }
            String str = this.text;
            for (int i = 0; i < str.length(); i++) {
                if (Character.isDigit(str.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Grounding$Result;", "", "found", "", "claims", "", "Lcom/wangzan101/mika/core/safety/verify/Grounding$Claim;", "unmatched", "anchored", "located", "items", "", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;ZZI)V", "getFound", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getClaims", "()Ljava/util/List;", "getUnmatched", "getAnchored", "()Z", "getLocated", "getItems", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        private final boolean anchored;
        private final List<Claim> claims;
        private final Boolean found;
        private final int items;
        private final boolean located;
        private final List<Claim> unmatched;

        public Result(Boolean bool, List<Claim> claims, List<Claim> unmatched, boolean z, boolean z2, int i) {
            Intrinsics.checkNotNullParameter(claims, "claims");
            Intrinsics.checkNotNullParameter(unmatched, "unmatched");
            this.found = bool;
            this.claims = claims;
            this.unmatched = unmatched;
            this.anchored = z;
            this.located = z2;
            this.items = i;
        }

        public /* synthetic */ Result(Boolean bool, List list, List list2, boolean z, boolean z2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, list, list2, z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? 0 : i);
        }

        public final boolean getAnchored() {
            return this.anchored;
        }

        public final List<Claim> getClaims() {
            return this.claims;
        }

        public final Boolean getFound() {
            return this.found;
        }

        public final int getItems() {
            return this.items;
        }

        public final boolean getLocated() {
            return this.located;
        }

        public final List<Claim> getUnmatched() {
            return this.unmatched;
        }
    }

    private final boolean isCut(String line) {
        return StringsKt.endsWith$default(StringsKt.trimEnd((CharSequence) line).toString(), CUT, false, 2, (Object) null);
    }

    public final boolean builtOnTruncated(String answer, List<String> screens) {
        Object next;
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(screens, "screens");
        String strCanon = canon(answer);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = screens.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, StringsKt.lines(INSTANCE.canon((String) it.next())));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (!StringsKt.isBlank(str) && !StringsKt.startsWith$default(str, APP_HEADER, false, 2, (Object) null)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        List<String> listQuotes = quotes(strCanon);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQuotes, 10));
        Iterator<T> it2 = listQuotes.iterator();
        while (it2.hasNext()) {
            arrayList4.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList<String> arrayList5 = arrayList4;
        boolean z = arrayList5 instanceof Collection;
        if (!z || !arrayList5.isEmpty()) {
            for (String str2 : arrayList5) {
                if (StringsKt.endsWith$default(str2, CUT, false, 2, (Object) null) && builtOnTruncated$onlyOnCutLines(arrayList3, StringsKt.removeSuffix(str2, (CharSequence) CUT))) {
                    return true;
                }
            }
        }
        if (!z || !arrayList5.isEmpty()) {
            for (String str3 : arrayList5) {
                if (StringsKt.startsWith$default(str3, CUT, false, 2, (Object) null) && builtOnTruncated$onlyOnHeadCutLines(arrayList3, StringsKt.removeSuffix(StringsKt.removePrefix(str3, (CharSequence) CUT), (CharSequence) CUT))) {
                    return true;
                }
            }
        }
        if (!z || !arrayList5.isEmpty()) {
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                if (builtOnTruncated$onlyOnCutLines(arrayList3, (String) it3.next())) {
                    return true;
                }
            }
        }
        Iterator it4 = Regex.findAll$default(BEFORE_CUT, strCanon, 0, 2, null).iterator();
        while (it4.hasNext()) {
            String str4 = ((MatchResult) it4.next()).getGroupValues().get(1);
            IntRange indices = StringsKt.getIndices(str4);
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
            Iterator<Integer> it5 = indices.iterator();
            while (it5.hasNext()) {
                String strSubstring = str4.substring(((IntIterator) it5).nextInt());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList6.add(strSubstring);
            }
            Iterator it6 = arrayList6.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next = null;
                    break;
                }
                next = it6.next();
                String str5 = (String) next;
                if (INSTANCE.norm(str5).length() >= 2) {
                    ArrayList<String> arrayList7 = arrayList3;
                    if (!(arrayList7 instanceof Collection) || !arrayList7.isEmpty()) {
                        for (String str6 : arrayList7) {
                            Grounding grounding = INSTANCE;
                            if (StringsKt.contains$default((CharSequence) grounding.norm(str6), (CharSequence) grounding.norm(str5), false, 2, (Object) null)) {
                                break;
                            }
                        }
                    }
                }
            }
            String str7 = (String) next;
            if (str7 != null && builtOnTruncated$onlyOnCutLines(arrayList3, str7)) {
                return true;
            }
        }
        return false;
    }

    private static final boolean builtOnTruncated$onlyOnCutLines(List<String> list, String str) throws IOException {
        String strNorm = INSTANCE.norm(str);
        if (strNorm.length() < 2) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (StringsKt.contains$default((CharSequence) INSTANCE.norm((String) obj), (CharSequence) strNorm, false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return false;
        }
        ArrayList<String> arrayList3 = arrayList2;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            for (String str2 : arrayList3) {
                Grounding grounding = INSTANCE;
                if (!grounding.isCut(str2) || !StringsKt.endsWith$default(grounding.norm(StringsKt.removeSuffix(StringsKt.trimEnd((CharSequence) str2).toString(), (CharSequence) CUT)), strNorm, false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static final boolean builtOnTruncated$onlyOnHeadCutLines(List<String> list, String str) throws IOException {
        String strNorm = INSTANCE.norm(str);
        if (strNorm.length() < 2) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (StringsKt.contains$default((CharSequence) INSTANCE.norm((String) obj), (CharSequence) strNorm, false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return false;
        }
        ArrayList<String> arrayList3 = arrayList2;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            for (String str2 : arrayList3) {
                if (!StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str2).toString(), CUT, false, 2, (Object) null) || !StringsKt.startsWith$default(INSTANCE.norm(StringsKt.removePrefix(StringsKt.trimStart((CharSequence) str2).toString(), (CharSequence) CUT)), strNorm, false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final String stripRefs(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return FOOTNOTE.replace(REF_CITATION.replace(s, StringUtils.SPACE), StringUtils.SPACE);
    }

    private final String canon(String s) {
        String strNormalize = Normalizer.normalize(s, Normalizer.Form.NFKC);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        return stripRefs(MARKUP.replace(ZERO_WIDTH.replace(strNormalize, ""), ""));
    }

    private final List<String> quotes(String s) {
        return SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(QUOTED, s, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.quotes$lambda$15((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String quotes$lambda$15(MatchResult m) {
        Object next;
        Intrinsics.checkNotNullParameter(m, "m");
        Iterator it = CollectionsKt.drop(m.getGroupValues(), 1).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((String) next).length() > 0) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Num num(MatchResult m) {
        String strSubstring = m.getValue().substring(0, m.getValue().length() - m.getGroupValues().get(1).length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (THOUSANDS.matches(strSubstring)) {
            strSubstring = StringsKt.replace$default(strSubstring, ",", "", false, 4, (Object) null);
        }
        return new Num(strSubstring, StringsKt.trim((CharSequence) m.getGroupValues().get(1)).toString());
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.safety.verify.Grounding$numbers$1, reason: invalid class name */
    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<MatchResult, Num> {
        AnonymousClass1(Object obj) {
            super(1, obj, Grounding.class, "num", "num(Lkotlin/text/MatchResult;)Lcom/wangzan101/mika/core/safety/verify/Grounding$Num;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Num invoke(MatchResult p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((Grounding) this.receiver).num(p0);
        }
    }

    private final List<Num> numbers(String s) {
        return SequencesKt.toList(SequencesKt.map(Regex.findAll$default(NUMBER, s, 0, 2, null), new AnonymousClass1(this)));
    }

    private final List<Num> valueNumbers(final String s, final Set<String> known) {
        return SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(NUMBER, s, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.valueNumbers$lambda$17(known, s, (MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    public static final Num valueNumbers$lambda$17(Set set, String str, MatchResult m) {
        boolean z;
        Intrinsics.checkNotNullParameter(m, "m");
        Num num = INSTANCE.num(m);
        if (num.getScaled() != null && set.contains(num.getScaled())) {
            return null;
        }
        String strSubstring = str.substring(m.getRange().getLast() + 1, Math.min(str.length(), m.getRange().getLast() + 9));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (num.getMagnitude().length() <= 0 && !UNIT_AFTER.containsMatchIn(strSubstring)) {
            Regex regex = CURRENCY_BEFORE;
            String strSubstring2 = str.substring(0, m.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (regex.containsMatchIn(strSubstring2)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        boolean zContains$default = StringsKt.contains$default((CharSequence) num.getValue(), '.', false, 2, (Object) null);
        boolean z2 = StringsKt.substringBefore$default(StringsKt.substringBefore$default(num.getValue(), '.', (String) null, 2, (Object) null), AbstractJsonLexerKt.COMMA, (String) null, 2, (Object) null).length() >= 3;
        if (z || zContains$default || z2) {
            return num;
        }
        return null;
    }

    private final List<String> components(String s) {
        return SequencesKt.toList(SequencesKt.map(Regex.findAll$default(DIGITS, s, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.components$lambda$19((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String components$lambda$19(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strTrimStart = StringsKt.trimStart(it.getValue(), '0');
        if (strTrimStart.length() == 0) {
            strTrimStart = "0";
        }
        return strTrimStart;
    }

    private final boolean isAsciiAlnum(char c) {
        return isAsciiLetter(c) || ('0' <= c && c < ':');
    }

    private final boolean wholeToken(String s, int start, int end) {
        char cCharAt;
        Character orNull = StringsKt.getOrNull(s, start - 1);
        if (orNull != null && isAsciiAlnum(orNull.charValue())) {
            return false;
        }
        int i = end;
        while (i < s.length() && isAsciiLetter(s.charAt(i))) {
            i++;
        }
        return i == end || i == s.length() || '0' > (cCharAt = s.charAt(i)) || cCharAt >= ':';
    }

    public static /* synthetic */ Set hitLines$default(Grounding grounding, String str, String str2, String str3, LocalDate localDate, int i, Object obj) {
        if ((i & 8) != 0) {
            localDate = null;
        }
        return grounding.hitLines(str, str2, str3, localDate);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:104:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:105:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:122:0x0301  */
    /* JADX WARN: Code duplicated, block: B:123:0x0303  */
    /* JADX WARN: Code duplicated, block: B:152:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:? A[LOOP:7: B:61:0x01ce->B:163:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[LOOP:8: B:98:0x02a6->B:166:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:? A[LOOP:9: B:81:0x024e->B:169:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x02e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[LOOP:10: B:116:0x02ec->B:172:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:73:0x020f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0222  */
    /* JADX WARN: Code duplicated, block: B:80:0x024a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0254  */
    /* JADX WARN: Code duplicated, block: B:87:0x0263  */
    /* JADX WARN: Code duplicated, block: B:88:0x0265  */
    /* JADX WARN: Code duplicated, block: B:90:0x0268  */
    /* JADX WARN: Code duplicated, block: B:92:0x027e  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a2  */
    public final Set<Integer> hitLines(String goal, String answer, String text, LocalDate today) throws IOException {
        int i;
        boolean zContains;
        Num num;
        List<Num> nums;
        Iterator<T> it;
        boolean z;
        List<String> listComponents;
        boolean z2;
        List listDrop;
        boolean z3;
        List listWindowed$default;
        Iterator it2;
        boolean z4;
        List listWindowed$default2;
        Iterator it3;
        boolean z5;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(text, "text");
        Result resultCheck = check(goal, answer, CollectionsKt.listOf(text), today);
        List<Claim> claims = resultCheck.getClaims();
        ArrayList arrayList = new ArrayList();
        for (Object obj : claims) {
            if (!resultCheck.getUnmatched().contains((Claim) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return SetsKt.emptySet();
        }
        ArrayList<Claim> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (((Claim) obj2).getKind() == Kind.Quote) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            List listSplit$default = StringsKt.split$default((CharSequence) ((Claim) it4.next()).getText(), new String[]{CUT}, false, 0, 6, (Object) null);
            ArrayList arrayList6 = new ArrayList();
            Iterator it5 = listSplit$default.iterator();
            while (it5.hasNext()) {
                CollectionsKt.addAll(arrayList6, PIECE_BREAK.split((String) it5.next(), 0));
            }
            CollectionsKt.addAll(arrayList5, arrayList6);
        }
        ArrayList arrayList7 = arrayList5;
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        Iterator it6 = arrayList7.iterator();
        while (it6.hasNext()) {
            arrayList8.add(norm((String) it6.next()));
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj3 : arrayList8) {
            if (((String) obj3).length() >= 2) {
                arrayList9.add(obj3);
            }
        }
        ArrayList arrayList10 = arrayList9;
        List<String> listLines = StringsKt.lines(canon(text));
        IntRange indices = CollectionsKt.getIndices(listLines);
        ArrayList arrayList11 = new ArrayList();
        for (Integer num2 : indices) {
            String str = listLines.get(num2.intValue());
            if (!StringsKt.isBlank(str) && !StringsKt.startsWith$default(str, APP_HEADER, false, 2, (Object) null)) {
                Line line = (Line) CollectionsKt.single((List) INSTANCE.lines(CollectionsKt.listOf(str)));
                ArrayList arrayList12 = arrayList10;
                if (!(arrayList12 instanceof Collection) || !arrayList12.isEmpty()) {
                    Iterator it7 = arrayList12.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            if (StringsKt.contains$default((CharSequence) line.getText(), (CharSequence) it7.next(), false, 2, (Object) null)) {
                            }
                        } else if ((arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                            for (Claim claim : arrayList3) {
                                i = WhenMappings.$EnumSwitchMapping$0[claim.getKind().ordinal()];
                                if (i == 1) {
                                    zContains = false;
                                } else if (i != 2) {
                                    num = (Num) CollectionsKt.firstOrNull((List) INSTANCE.numbers(claim.getText()));
                                    if (num != null) {
                                        nums = line.getNums();
                                        if (!(nums instanceof Collection) && nums.isEmpty()) {
                                            z = false;
                                            break;
                                        }
                                        it = nums.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                z = false;
                                                break;
                                            }
                                            if (num.matches((Num) it.next())) {
                                                z = true;
                                                break;
                                            }
                                        }
                                        if (z) {
                                            zContains = true;
                                        }
                                    }
                                    zContains = false;
                                } else if (i != 3) {
                                    listComponents = INSTANCE.components(claim.getText());
                                    if (listComponents.isEmpty()) {
                                        z2 = false;
                                    } else {
                                        listWindowed$default2 = CollectionsKt.windowed$default(line.getDigits(), listComponents.size(), 0, false, 6, null);
                                        if (!(listWindowed$default2 instanceof Collection) && listWindowed$default2.isEmpty()) {
                                            z5 = false;
                                            break;
                                        }
                                        it3 = listWindowed$default2.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                z5 = false;
                                                break;
                                            }
                                            if (Intrinsics.areEqual((List) it3.next(), listComponents)) {
                                                z5 = true;
                                                break;
                                            }
                                        }
                                        if (z5) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                    }
                                    if (!z2) {
                                        listDrop = CollectionsKt.drop(INSTANCE.components(claim.getText()), 1);
                                        if (listDrop.size() == 2) {
                                            listWindowed$default = CollectionsKt.windowed$default(line.getDigits(), 2, 0, false, 6, null);
                                            if (!(listWindowed$default instanceof Collection) && listWindowed$default.isEmpty()) {
                                                z4 = false;
                                                break;
                                            }
                                            it2 = listWindowed$default.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    z4 = false;
                                                    break;
                                                }
                                                if (Intrinsics.areEqual((List) it2.next(), listDrop)) {
                                                    z4 = true;
                                                    break;
                                                }
                                            }
                                            if (z4) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            zContains = false;
                                        }
                                    }
                                    zContains = true;
                                } else {
                                    if (i == 4) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Set<String> tokens = line.getTokens();
                                    String lowerCase = claim.getText().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    zContains = tokens.contains(lowerCase);
                                }
                                if (zContains) {
                                }
                            }
                        }
                        arrayList11.add(num2);
                        break;
                    }
                }
                if (arrayList3 instanceof Collection) {
                }
                while (r10.hasNext()) {
                    i = WhenMappings.$EnumSwitchMapping$0[claim.getKind().ordinal()];
                    if (i == 1) {
                        zContains = false;
                    } else if (i != 2) {
                        num = (Num) CollectionsKt.firstOrNull((List) INSTANCE.numbers(claim.getText()));
                        if (num != null) {
                            nums = line.getNums();
                            if (!(nums instanceof Collection)) {
                                it = nums.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    if (num.matches((Num) it.next())) {
                                        z = true;
                                        break;
                                    }
                                }
                            } else {
                                it = nums.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    if (num.matches((Num) it.next())) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                            if (z) {
                                zContains = true;
                            }
                        }
                        zContains = false;
                    } else if (i != 3) {
                        listComponents = INSTANCE.components(claim.getText());
                        if (listComponents.isEmpty()) {
                            listWindowed$default2 = CollectionsKt.windowed$default(line.getDigits(), listComponents.size(), 0, false, 6, null);
                            if (!(listWindowed$default2 instanceof Collection)) {
                                it3 = listWindowed$default2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (Intrinsics.areEqual((List) it3.next(), listComponents)) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            } else {
                                it3 = listWindowed$default2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (Intrinsics.areEqual((List) it3.next(), listComponents)) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            }
                            if (z5) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            listDrop = CollectionsKt.drop(INSTANCE.components(claim.getText()), 1);
                            if (listDrop.size() == 2) {
                                listWindowed$default = CollectionsKt.windowed$default(line.getDigits(), 2, 0, false, 6, null);
                                if (!(listWindowed$default instanceof Collection)) {
                                    it2 = listWindowed$default.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z4 = false;
                                            break;
                                        }
                                        if (Intrinsics.areEqual((List) it2.next(), listDrop)) {
                                            z4 = true;
                                            break;
                                        }
                                    }
                                } else {
                                    it2 = listWindowed$default.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z4 = false;
                                            break;
                                        }
                                        if (Intrinsics.areEqual((List) it2.next(), listDrop)) {
                                            z4 = true;
                                            break;
                                        }
                                    }
                                }
                                if (z4) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                zContains = false;
                            }
                        }
                        zContains = true;
                    } else {
                        if (i == 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Set<String> tokens2 = line.getTokens();
                        String lowerCase2 = claim.getText().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        zContains = tokens2.contains(lowerCase2);
                    }
                    if (zContains) {
                        arrayList11.add(num2);
                        break;
                        break;
                    }
                }
            }
        }
        return CollectionsKt.toSet(arrayList11);
    }

    private final List<Num> screenNumbers(final String s) {
        return SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(NUMBER, s, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.screenNumbers$lambda$36(s, (MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Num screenNumbers$lambda$36(String str, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        Grounding grounding = INSTANCE;
        Num num = grounding.num(m);
        if (grounding.wholeToken(str, m.getRange().getFirst(), (m.getRange().getFirst() + m.getValue().length()) - m.getGroupValues().get(1).length())) {
            return num;
        }
        return null;
    }

    private final List<String> screenComponents(final String s) {
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(Regex.findAll$default(DIGITS, s, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Grounding.screenComponents$lambda$37(s, (MatchResult) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.screenComponents$lambda$39((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean screenComponents$lambda$37(String str, MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.wholeToken(str, it.getRange().getFirst(), it.getRange().getLast() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String screenComponents$lambda$39(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strTrimStart = StringsKt.trimStart(it.getValue(), '0');
        if (strTrimStart.length() == 0) {
            strTrimStart = "0";
        }
        return strTrimStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Grounding$Line;", "", "text", "", "nums", "", "Lcom/wangzan101/mika/core/safety/verify/Grounding$Num;", "digits", "tokens", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Set;)V", "getText", "()Ljava/lang/String;", "getNums", "()Ljava/util/List;", "getDigits", "getTokens", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Line {
        private final List<String> digits;
        private final List<Num> nums;
        private final String text;
        private final Set<String> tokens;

        public Line(String text, List<Num> nums, List<String> digits, Set<String> tokens) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(nums, "nums");
            Intrinsics.checkNotNullParameter(digits, "digits");
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            this.text = text;
            this.nums = nums;
            this.digits = digits;
            this.tokens = tokens;
        }

        public final List<String> getDigits() {
            return this.digits;
        }

        public final List<Num> getNums() {
            return this.nums;
        }

        public final String getText() {
            return this.text;
        }

        public final Set<String> getTokens() {
            return this.tokens;
        }
    }

    private final Set<String> alnumRuns(String s) {
        return SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(ALNUM_RUN, s, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.alnumRuns$lambda$40((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String alnumRuns$lambda$40(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String lowerCase = it.getValue().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final Pair<List<String>, String> idTokens(final String s) {
        List<IntRange> list = SequencesKt.toList(SequencesKt.distinct(SequencesKt.mapNotNull(SequencesKt.filterNot(Regex.findAll$default(NUMBER, s, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Grounding.idTokens$lambda$41(s, (MatchResult) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.idTokens$lambda$42(s, (MatchResult) obj);
            }
        })));
        String string = s;
        for (IntRange intRange : list) {
            string = StringsKt.replaceRange((CharSequence) string, intRange, (CharSequence) StringsKt.repeat(StringUtils.SPACE, (intRange.getLast() - intRange.getFirst()) + 1)).toString();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.substring(s, (IntRange) it.next()));
        }
        return TuplesKt.to(arrayList, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean idTokens$lambda$41(String str, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return INSTANCE.wholeToken(str, m.getRange().getFirst(), (m.getRange().getFirst() + m.getValue().length()) - m.getGroupValues().get(1).length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntRange idTokens$lambda$42(String str, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        int first = m.getRange().getFirst();
        int last = m.getRange().getLast() + 1;
        while (first > 0 && INSTANCE.isAsciiAlnum(str.charAt(first - 1))) {
            first--;
        }
        while (last < str.length() && INSTANCE.isAsciiAlnum(str.charAt(last))) {
            last++;
        }
        return RangesKt.until(first, last);
    }

    private final List<Line> lines(List<String> screens) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = screens.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, StringsKt.lines(INSTANCE.canon((String) it.next())));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (!StringsKt.isBlank(str) && !StringsKt.startsWith$default(str, APP_HEADER, false, 2, (Object) null)) {
                arrayList2.add(obj);
            }
        }
        ArrayList<String> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (String str2 : arrayList3) {
            Grounding grounding = INSTANCE;
            arrayList4.add(new Line(grounding.norm(str2), grounding.screenNumbers(str2), grounding.screenComponents(str2), grounding.alnumRuns(str2)));
        }
        return arrayList4;
    }

    public final boolean quoteInReads(String quote, List<String> screens) {
        Intrinsics.checkNotNullParameter(quote, "quote");
        Intrinsics.checkNotNullParameter(screens, "screens");
        List<Line> listLines = lines(screens);
        List<String> listLines2 = StringsKt.lines(canon(quote));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines2, 10));
        Iterator<T> it = listLines2.iterator();
        while (it.hasNext()) {
            arrayList.add(norm((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() >= 2) {
                arrayList2.add(obj);
            }
        }
        ArrayList<String> arrayList3 = arrayList2;
        if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
            return false;
        }
        for (String str : arrayList3) {
            List<Line> list = listLines;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) ((Line) it2.next()).getText(), (CharSequence) str, false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final Boolean found(String goal, String answer, List<String> screens) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(screens, "screens");
        return check$default(this, goal, answer, screens, null, 8, null).getFound();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x00bf A[LOOP:0: B:31:0x00b9->B:33:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r12.equals("昨天") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r12.equals("明天") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (r12.equals("今日") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r12.equals("今天") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(r14.minusDays(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(r14.plusDays(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return kotlin.collections.CollectionsKt.listOf(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r12.equals("昨日") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if (r12.equals("明日") == false) goto L30;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<java.time.LocalDate> resolve(kotlin.text.MatchResult r13, java.time.LocalDate r14) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.safety.verify.Grounding.resolve(kotlin.text.MatchResult, java.time.LocalDate):java.util.List");
    }

    private final Triple<Integer, Integer, Integer> dateParts(String d) {
        String str = d;
        if (StringsKt.contains$default((CharSequence) str, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            return null;
        }
        List list = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(DIGITS, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(Grounding.dateParts$lambda$54((MatchResult) obj));
            }
        }));
        if (list.size() == 3 && ((Number) list.get(0)).intValue() >= 1000) {
            return new Triple<>(list.get(0), list.get(1), list.get(2));
        }
        if (list.size() != 2 || new Regex("^\\d{4}").containsMatchIn(StringsKt.trim((CharSequence) str).toString())) {
            return null;
        }
        return new Triple<>(null, list.get(0), list.get(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int dateParts$lambda$54(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.parseInt(it.getValue());
    }

    private final Set<String> clockDates(String body, String basis, List<String> said, final LocalDate today) {
        if (today == null) {
            return SetsKt.emptySet();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = said.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, SequencesKt.toList(SequencesKt.flatMapIterable(Regex.findAll$default(RELATIVE_DAY, (String) it.next(), 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Grounding.clockDates$lambda$56$lambda$55(today, (MatchResult) obj);
                }
            })));
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.isEmpty()) {
            return SetsKt.emptySet();
        }
        String strReplace = QUOTED.replace(body, new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.clockDates$lambda$57((MatchResult) obj);
            }
        });
        String str = CollectionsKt.joinToString$default(quotes(body), StringUtils.LF, null, null, 0, null, null, 62, null) + StringUtils.LF + basis;
        List<String> listLines = StringsKt.lines(strReplace);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = listLines.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList2, SequencesKt.toList(Regex.findAll$default(DATE, (String) it2.next(), 0, 2, null)));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String string = StringsKt.trim((CharSequence) ((MatchResult) it3.next()).getValue()).toString();
            Triple<Integer, Integer, Integer> tripleDateParts = INSTANCE.dateParts(string);
            if (tripleDateParts != null) {
                Integer numComponent1 = tripleDateParts.component1();
                int iIntValue = tripleDateParts.component2().intValue();
                int iIntValue2 = tripleDateParts.component3().intValue();
                Iterator it4 = Regex.findAll$default(DATE, str, 0, 2, null).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        if (Intrinsics.areEqual(StringsKt.trim((CharSequence) ((MatchResult) it4.next()).getValue()).toString(), string)) {
                        }
                    } else {
                        Set set2 = set;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            Iterator it5 = set2.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    LocalDate localDate = (LocalDate) it5.next();
                                    if (localDate.getMonthValue() == iIntValue && localDate.getDayOfMonth() == iIntValue2 && (numComponent1 == null || localDate.getYear() == numComponent1.intValue())) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    string = null;
                    break;
                }
            }
            string = null;
            break;
            if (string != null) {
                arrayList3.add(string);
            }
        }
        return CollectionsKt.toSet(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable clockDates$lambda$56$lambda$55(LocalDate localDate, MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.resolve(it, localDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence clockDates$lambda$57(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.repeat(StringUtils.SPACE, it.getValue().length());
    }

    /* JADX INFO: compiled from: Grounding.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Grounding$Unit;", "", "dimension", "", "factor", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;)V", "getDimension", "()Ljava/lang/String;", "getFactor", "()Ljava/math/BigDecimal;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Unit {
        private final String dimension;
        private final BigDecimal factor;

        public Unit(String dimension, BigDecimal factor) {
            Intrinsics.checkNotNullParameter(dimension, "dimension");
            Intrinsics.checkNotNullParameter(factor, "factor");
            this.dimension = dimension;
            this.factor = factor;
        }

        public final String getDimension() {
            return this.dimension;
        }

        public final BigDecimal getFactor() {
            return this.factor;
        }
    }

    private final Unit unitOf(String before, String after) {
        Object next;
        Object next2;
        boolean z;
        Unit unit;
        Iterator<T> it = UNITS.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(before, (String) ((Pair) next).component1()));
        Pair pair = (Pair) next;
        if (pair != null && (unit = (Unit) pair.getSecond()) != null) {
            return unit;
        }
        Iterator<T> it2 = UNITS.iterator();
        loop1: while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            String str = (String) ((Pair) next2).component1();
            String str2 = str;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= str2.length()) {
                    z = true;
                    break;
                }
                if (!INSTANCE.isAsciiLetter(str2.charAt(i2))) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (StringsKt.startsWith(after, str, z)) {
                String strTake = StringsKt.take(StringsKt.drop(after, str.length()), 1);
                while (true) {
                    if (i >= strTake.length()) {
                        break loop1;
                    }
                    if (INSTANCE.isAsciiLetter(strTake.charAt(i))) {
                        break;
                    }
                    i++;
                }
            }
        }
        Pair pair2 = (Pair) next2;
        if (pair2 != null) {
            return (Unit) pair2.getSecond();
        }
        return null;
    }

    private final Unit operandUnit(String before, String after) {
        Unit unitUnitOf = unitOf(before, after);
        if (unitUnitOf != null) {
            return unitUnitOf;
        }
        String str = before + StringsKt.trim((CharSequence) after).toString();
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = "other:" + lowerCase;
        BigDecimal ONE = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
        return new Unit(str2, ONE);
    }

    private final boolean roundsTo(BigDecimal x, BigDecimal d, boolean approx) {
        int iCoerceAtLeast;
        BigDecimal bigDecimalSubtract = x.subtract(d);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        BigDecimal bigDecimalAbs = bigDecimalSubtract.abs();
        if (bigDecimalAbs.signum() == 0) {
            return true;
        }
        if (x.scale() > 0) {
            iCoerceAtLeast = -x.scale();
        } else {
            iCoerceAtLeast = approx ? RangesKt.coerceAtLeast(Math.min(-x.stripTrailingZeros().scale(), 6), 0) : 0;
        }
        if (bigDecimalAbs.compareTo(BigDecimal.ONE.scaleByPowerOfTen(iCoerceAtLeast).divide(new BigDecimal(2))) > 0) {
            return false;
        }
        if (approx) {
            return d.signum() != 0 && bigDecimalAbs.divide(d.abs(), MathContext.DECIMAL64).compareTo(MAX_ROUND_ERROR) <= 0;
        }
        return true;
    }

    private final BigDecimal plainValue(String s) {
        return StringsKt.toBigDecimalOrNull(StringsKt.replace$default(s, ",", "", false, 4, (Object) null));
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:115:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0255  */
    /* JADX WARN: Code duplicated, block: B:82:0x0278  */
    /* JADX WARN: Code duplicated, block: B:85:0x0280  */
    /* JADX WARN: Code duplicated, block: B:86:0x0287  */
    private final Set<String> computed(String body, Function1<? super String, Boolean> grounded) {
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        String strReplace$default;
        BigDecimal bigDecimalPlainValue;
        BigDecimal bigDecimalPlainValue2;
        boolean z;
        BigDecimal bigDecimalMultiply;
        Unit unit;
        List<String> listLines = StringsKt.lines(body);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listLines.iterator();
        while (true) {
            i = 2;
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            CollectionsKt.addAll(arrayList2, SequencesKt.toList(Regex.findAll$default(EXPRESSION, (String) it.next(), 0, 2, null)));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            List<String> groupValues = ((MatchResult) it2.next()).getGroupValues();
            String[] strArr = new String[4];
            strArr[i2] = groupValues.get(1);
            strArr[1] = groupValues.get(i);
            strArr[i] = groupValues.get(3);
            strArr[3] = groupValues.get(4);
            List listListOf = CollectionsKt.listOf((Object[]) strArr);
            String str = (String) listListOf.get(i2);
            String str2 = (String) listListOf.get(1);
            String str3 = (String) listListOf.get(i);
            String str4 = (String) listListOf.get(3);
            String[] strArr2 = new String[4];
            strArr2[i2] = groupValues.get(5);
            strArr2[1] = groupValues.get(6);
            strArr2[i] = groupValues.get(7);
            strArr2[3] = groupValues.get(8);
            List listListOf2 = CollectionsKt.listOf((Object[]) strArr2);
            String str5 = (String) listListOf2.get(i2);
            String str6 = (String) listListOf2.get(1);
            String str7 = (String) listListOf2.get(i);
            String str8 = (String) listListOf2.get(3);
            String[] strArr3 = new String[4];
            strArr3[i2] = groupValues.get(9);
            strArr3[1] = groupValues.get(10);
            strArr3[2] = groupValues.get(11);
            strArr3[3] = groupValues.get(12);
            List listListOf3 = CollectionsKt.listOf((Object[]) strArr3);
            String str9 = (String) listListOf3.get(i2);
            String str10 = (String) listListOf3.get(1);
            String str11 = (String) listListOf3.get(2);
            Iterator it3 = it2;
            String str12 = (String) listListOf3.get(3);
            String str13 = groupValues.get(13);
            if (grounded.invoke(str2).booleanValue() && grounded.invoke(str6).booleanValue()) {
                Grounding grounding = INSTANCE;
                BigDecimal bigDecimalPlainValue3 = grounding.plainValue(str2);
                if (bigDecimalPlainValue3 == null || (bigDecimalPlainValue = grounding.plainValue(str6)) == null || (bigDecimalPlainValue2 = grounding.plainValue(str11)) == null) {
                    arrayList = arrayList3;
                    strReplace$default = null;
                    i3 = 2;
                } else {
                    MathContext mathContext = MathContext.DECIMAL64;
                    arrayList = arrayList3;
                    if (SetsKt.setOf((Object[]) new String[]{"+", "-", "−"}).contains(str4)) {
                        Unit unitOperandUnit = grounding.operandUnit(str, str3);
                        Unit unitOperandUnit2 = grounding.operandUnit(str5, str7);
                        Unit unitUnitOf = grounding.unitOf(str10, !StringsKt.isBlank(str12) ? "%" : str13);
                        i3 = 2;
                        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new Unit[]{unitOperandUnit, unitOperandUnit2, unitUnitOf});
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOfNotNull, 10));
                        Iterator it4 = listListOfNotNull.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(((Unit) it4.next()).getDimension());
                        }
                        z = true;
                        if (CollectionsKt.distinct(arrayList4).size() <= 1) {
                            if (unitOperandUnit == null) {
                                unit = unitOperandUnit2 == null ? unitUnitOf : unitOperandUnit2;
                            } else {
                                unit = unitOperandUnit;
                            }
                            if (unit != null) {
                                bigDecimalPlainValue3 = bigDecimalPlainValue3.multiply((unitOperandUnit == null ? unit : unitOperandUnit).getFactor());
                                Intrinsics.checkNotNullExpressionValue(bigDecimalPlainValue3, "multiply(...)");
                                if (unitOperandUnit2 == null) {
                                    unitOperandUnit2 = unit;
                                }
                                bigDecimalPlainValue = bigDecimalPlainValue.multiply(unitOperandUnit2.getFactor());
                                Intrinsics.checkNotNullExpressionValue(bigDecimalPlainValue, "multiply(...)");
                                if (unitUnitOf != null) {
                                    unitOperandUnit = unitUnitOf;
                                } else if (unitOperandUnit == null) {
                                    unitOperandUnit = unit;
                                }
                                bigDecimalPlainValue2 = bigDecimalPlainValue2.multiply(unitOperandUnit.getFactor());
                                Intrinsics.checkNotNullExpressionValue(bigDecimalPlainValue2, "multiply(...)");
                            }
                        }
                    } else {
                        z = true;
                        i3 = 2;
                    }
                    int iHashCode = str4.hashCode();
                    if (iHashCode != 42) {
                        if (iHashCode != 43) {
                            if (iHashCode != 45) {
                                if (iHashCode != 215) {
                                    if (iHashCode == 8722 && str4.equals("−")) {
                                        bigDecimalMultiply = bigDecimalPlainValue3.subtract(bigDecimalPlainValue);
                                        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "subtract(...)");
                                    }
                                } else if (str4.equals("×")) {
                                    bigDecimalMultiply = bigDecimalPlainValue3.multiply(bigDecimalPlainValue);
                                    Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
                                }
                                if (bigDecimalPlainValue.signum() == 0) {
                                    bigDecimalMultiply = bigDecimalPlainValue3.divide(bigDecimalPlainValue, mathContext);
                                }
                            } else if (str4.equals("-")) {
                                bigDecimalMultiply = bigDecimalPlainValue3.subtract(bigDecimalPlainValue);
                                Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "subtract(...)");
                            } else if (bigDecimalPlainValue.signum() == 0) {
                                bigDecimalMultiply = bigDecimalPlainValue3.divide(bigDecimalPlainValue, mathContext);
                            }
                        } else if (str4.equals("+")) {
                            bigDecimalMultiply = bigDecimalPlainValue3.add(bigDecimalPlainValue);
                            Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "add(...)");
                        } else if (bigDecimalPlainValue.signum() == 0) {
                            bigDecimalMultiply = bigDecimalPlainValue3.divide(bigDecimalPlainValue, mathContext);
                        }
                    } else if (str4.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                        bigDecimalMultiply = bigDecimalPlainValue3.multiply(bigDecimalPlainValue);
                        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
                    } else if (bigDecimalPlainValue.signum() == 0) {
                        bigDecimalMultiply = bigDecimalPlainValue3.divide(bigDecimalPlainValue, mathContext);
                    }
                    if (!StringsKt.isBlank(str12) && (Intrinsics.areEqual(str4, "÷") || Intrinsics.areEqual(str4, "/"))) {
                        Intrinsics.checkNotNull(bigDecimalMultiply);
                        bigDecimalMultiply = bigDecimalMultiply.multiply(HUNDRED);
                        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
                    }
                    boolean z2 = (Intrinsics.areEqual(str8, "≈") || str9.length() > 0) ? z : false;
                    strReplace$default = StringsKt.replace$default(str11, ",", "", false, 4, (Object) null);
                    Grounding grounding2 = INSTANCE;
                    Intrinsics.checkNotNull(bigDecimalMultiply);
                    if (!grounding2.roundsTo(bigDecimalPlainValue2, bigDecimalMultiply, z2)) {
                    }
                }
                arrayList3 = arrayList;
                if (strReplace$default != null) {
                    arrayList3.add(strReplace$default);
                }
                i = i3;
                it2 = it3;
                i2 = 0;
            } else {
                arrayList = arrayList3;
                i3 = 2;
            }
            strReplace$default = null;
            arrayList3 = arrayList;
            if (strReplace$default != null) {
                arrayList3.add(strReplace$default);
            }
            i = i3;
            it2 = it3;
            i2 = 0;
        }
        return CollectionsKt.toSet(arrayList3);
    }

    private final boolean template(String q, String plain) {
        String str = q;
        if (!PLACEHOLDER.containsMatchIn(str)) {
            return false;
        }
        return new Regex(CollectionsKt.joinToString$default(new Regex("\\s+").split(StringsKt.trim((CharSequence) str).toString(), 0), "\\s*", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.template$lambda$75((String) obj);
            }
        }, 30, null)).containsMatchIn(plain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence template$lambda$75(String w) {
        Intrinsics.checkNotNullParameter(w, "w");
        return CollectionsKt.joinToString$default(Regex.split$default(PLACEHOLDER, w, 0, 2, null), "\\d+(?:[.,]\\d+)*", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.template$lambda$75$lambda$74((String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence template$lambda$75$lambda$74(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Regex.INSTANCE.escape(it);
    }

    public static /* synthetic */ Result check$default(Grounding grounding, String str, String str2, List list, LocalDate localDate, int i, Object obj) {
        if ((i & 8) != 0) {
            localDate = null;
        }
        return grounding.check(str, str2, list, localDate);
    }

    /* JADX WARN: Code duplicated, block: B:129:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:132:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:134:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:137:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:140:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:146:0x0511  */
    /* JADX WARN: Code duplicated, block: B:149:0x051b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0525  */
    /* JADX WARN: Code duplicated, block: B:213:0x0676  */
    /* JADX WARN: Code duplicated, block: B:216:0x0682  */
    /* JADX WARN: Code duplicated, block: B:224:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:227:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:232:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:324:0x054a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x0536 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x051f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x04c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x0547 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x050a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:? A[LOOP:27: B:138:0x04eb->B:334:?, LOOP_END, SYNTHETIC] */
    public final Result check(String goal, String answer, List<String> screens, LocalDate today) throws IOException {
        String strSubstring;
        ArrayList arrayList;
        Iterator it;
        String str;
        List list;
        Iterator it2;
        List list2;
        Iterator it3;
        Line line;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        Regex regex;
        String str2;
        String str3;
        String string;
        MatchResult matchResultFind$default;
        Grounding grounding;
        List<String> groupValues;
        List list3;
        String str4;
        Set set;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(screens, "screens");
        String strCanon = canon(answer);
        List<String> list4 = screens;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it4 = list4.iterator();
        while (it4.hasNext()) {
            arrayList3.add(INSTANCE.lines(CollectionsKt.listOf((String) it4.next())));
        }
        ArrayList arrayList4 = arrayList3;
        List listFlatten = CollectionsKt.flatten(arrayList4);
        String strCanon2 = canon(goal);
        List<Num> listNumbers = numbers(strCanon2);
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listNumbers, 10));
        Iterator<T> it5 = listNumbers.iterator();
        while (it5.hasNext()) {
            arrayList5.add(((Num) it5.next()).getValue());
        }
        Set set2 = CollectionsKt.toSet(arrayList5);
        List<Num> listNumbers2 = numbers(strCanon2);
        ArrayList arrayList6 = new ArrayList();
        Iterator<T> it6 = listNumbers2.iterator();
        while (it6.hasNext()) {
            String scaled = ((Num) it6.next()).getScaled();
            if (scaled != null) {
                arrayList6.add(scaled);
            }
        }
        Set set3 = CollectionsKt.toSet(arrayList6);
        String strNorm = norm(strCanon2);
        String str5 = strCanon;
        MatchResult matchResultFind$default2 = Regex.find$default(EVIDENCE, str5, 0, 2, null);
        if (matchResultFind$default2 != null) {
            strSubstring = strCanon.substring(matchResultFind$default2.getRange().getLast() + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        String str6 = "";
        if (strSubstring == null) {
            strSubstring = "";
        }
        if (matchResultFind$default2 != null) {
            String strSubstring2 = strCanon.substring(0, matchResultFind$default2.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (strSubstring2 != null) {
                strCanon = strSubstring2;
            }
        }
        Regex regex2 = QUOTED;
        String str7 = strCanon;
        String str8 = StringUtils.SPACE;
        String strReplace = regex2.replace(str7, StringUtils.SPACE);
        List<String> listQuotes = quotes(strCanon);
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : listQuotes) {
            ArrayList arrayList8 = arrayList4;
            String str9 = (String) obj;
            String str10 = str8;
            Grounding grounding2 = INSTANCE;
            String str11 = str5;
            String str12 = strCanon;
            if (grounding2.norm(str9).length() >= 2) {
                list3 = listFlatten;
                str4 = strCanon2;
                set = set2;
                if (!StringsKt.contains$default((CharSequence) strNorm, (CharSequence) grounding2.norm(str9), false, 2, (Object) null) && !grounding2.template(str9, strReplace)) {
                    arrayList7.add(obj);
                }
            } else {
                list3 = listFlatten;
                str4 = strCanon2;
                set = set2;
            }
            arrayList4 = arrayList8;
            str8 = str10;
            strCanon = str12;
            str5 = str11;
            listFlatten = list3;
            strCanon2 = str4;
            set2 = set;
        }
        String str13 = strCanon;
        List list5 = listFlatten;
        ArrayList arrayList9 = arrayList4;
        String str14 = strCanon2;
        Set set4 = set2;
        String str15 = str5;
        String str16 = str8;
        ArrayList arrayList10 = arrayList7;
        List<String> listQuotes2 = quotes(strSubstring);
        ArrayList arrayList11 = new ArrayList();
        for (Object obj2 : listQuotes2) {
            if (INSTANCE.norm((String) obj2).length() >= 2) {
                arrayList11.add(obj2);
            }
        }
        ArrayList arrayList12 = arrayList11;
        List<String> listLines = StringsKt.lines(str7);
        ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
        Iterator<T> it7 = listLines.iterator();
        while (it7.hasNext()) {
            arrayList13.add(EMPHASIS.replace((String) it7.next(), ""));
        }
        ArrayList arrayList14 = arrayList13;
        ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
        Iterator it8 = arrayList14.iterator();
        while (it8.hasNext()) {
            arrayList15.add(check$values(set3, set4, strNorm, (String) it8.next()));
        }
        ArrayList arrayList16 = arrayList15;
        ArrayList arrayList17 = arrayList10;
        ArrayList arrayList18 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList17, 10));
        Iterator it9 = arrayList17.iterator();
        while (it9.hasNext()) {
            arrayList18.add(new Claim(Kind.Quote, (String) it9.next()));
        }
        ArrayList arrayList19 = arrayList16;
        List listPlus = CollectionsKt.plus((Collection) arrayList18, (Iterable) CollectionsKt.flatten(arrayList19));
        ArrayList arrayList20 = arrayList12;
        ArrayList arrayList21 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList20, 10));
        Iterator it10 = arrayList20.iterator();
        while (it10.hasNext()) {
            arrayList21.add(new Claim(Kind.Quote, (String) it10.next()));
            it10 = it10;
            arrayList19 = arrayList19;
        }
        ArrayList arrayList22 = arrayList19;
        List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList21));
        List listListOf = CollectionsKt.listOf(str14);
        List list6 = list5;
        ArrayList arrayList23 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
        Iterator it11 = list6.iterator();
        while (it11.hasNext()) {
            arrayList23.add(((Line) it11.next()).getText());
        }
        Set<String> setClockDates = clockDates(str13, strSubstring, CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList23), today);
        List<String> listLines2 = StringsKt.lines(str15);
        ArrayList arrayList24 = new ArrayList();
        Iterator it12 = listLines2.iterator();
        while (it12.hasNext()) {
            CollectionsKt.addAll(arrayList24, INSTANCE.numbers(ORDINAL.replace(DATE.replace((String) it12.next(), str16), str16)));
            it12 = it12;
            arrayList16 = arrayList16;
            arrayList17 = arrayList17;
            strNorm = strNorm;
            str6 = str6;
        }
        ArrayList arrayList25 = arrayList16;
        String str17 = strNorm;
        ArrayList arrayList26 = arrayList17;
        String str18 = str6;
        ArrayList arrayList27 = new ArrayList();
        for (Object obj3 : arrayList24) {
            List list7 = list5;
            if (check$grounded(set3, list7, (Num) obj3)) {
                arrayList27.add(obj3);
            }
            list5 = list7;
        }
        List list8 = list5;
        ArrayList arrayList28 = new ArrayList();
        Iterator it13 = arrayList27.iterator();
        while (it13.hasNext()) {
            String scaled2 = ((Num) it13.next()).getScaled();
            BigDecimal bigDecimalOrNull = scaled2 != null ? StringsKt.toBigDecimalOrNull(scaled2) : null;
            if (bigDecimalOrNull != null) {
                arrayList28.add(bigDecimalOrNull);
            }
        }
        final ArrayList arrayList29 = arrayList28;
        Set<String> setComputed = computed(str13, new Grounding$check$derivedNums$1(set3, list8));
        List<String> listLines3 = StringsKt.lines(str7);
        ArrayList arrayList30 = new ArrayList();
        Iterator it14 = listLines3.iterator();
        while (it14.hasNext()) {
            final String str19 = (String) it14.next();
            CollectionsKt.addAll(arrayList30, SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(NUMBER, str19, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return Grounding.check$lambda$122$lambda$121(str19, arrayList29, (MatchResult) obj4);
                }
            })));
            it14 = it14;
            arrayList14 = arrayList14;
            list6 = list6;
        }
        ArrayList arrayList31 = arrayList14;
        List list9 = list6;
        Set setPlus = SetsKt.plus((Set) setComputed, (Iterable) arrayList30);
        List list10 = listDistinct;
        ArrayList arrayList32 = new ArrayList();
        for (Object obj4 : list10) {
            Claim claim = (Claim) obj4;
            ArrayList arrayList33 = arrayList9;
            if (!check$matched(setClockDates, list8, arrayList33, claim) && (claim.getKind() != Kind.Number || !setPlus.contains(claim.getText()))) {
                arrayList32.add(obj4);
            }
            arrayList9 = arrayList33;
        }
        ArrayList arrayList34 = arrayList9;
        ArrayList arrayList35 = arrayList32;
        String strNorm2 = norm(strSubstring);
        List<String> listSplit = FRAGMENT_BREAK.split(QUOTED.replace(strSubstring, str16), 0);
        ArrayList arrayList36 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit, 10));
        Iterator<T> it15 = listSplit.iterator();
        while (it15.hasNext()) {
            arrayList36.add(norm((String) it15.next()));
        }
        ArrayList arrayList37 = new ArrayList();
        for (Object obj5 : arrayList36) {
            if (((String) obj5).length() >= 4) {
                arrayList37.add(obj5);
            }
        }
        ArrayList arrayList38 = arrayList37;
        if (arrayList12.isEmpty()) {
            arrayList = arrayList38;
            if ((arrayList instanceof Collection) || !arrayList.isEmpty()) {
                it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        str = (String) it.next();
                        list = list9;
                        if ((list instanceof Collection) || !list.isEmpty()) {
                            it2 = list.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    continue;
                                } else if (StringsKt.contains$default((CharSequence) ((Line) it2.next()).getText(), (CharSequence) str, false, 2, (Object) null)) {
                                }
                            }
                        }
                        list9 = list;
                    } else {
                        list2 = list9;
                        if ((list2 instanceof Collection) || !list2.isEmpty()) {
                            it3 = list2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    line = (Line) it3.next();
                                    if (line.getText().length() >= 2 || !StringsKt.contains$default((CharSequence) strNorm2, (CharSequence) line.getText(), false, 2, (Object) null)) {
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                }
            } else {
                list2 = list9;
                if (list2 instanceof Collection) {
                    it3 = list2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            line = (Line) it3.next();
                            if (line.getText().length() >= 2) {
                            }
                        }
                    }
                } else {
                    it3 = list2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            line = (Line) it3.next();
                            if (line.getText().length() >= 2) {
                            }
                        }
                    }
                }
                z = false;
            }
        } else {
            if (!(arrayList20 instanceof Collection) || !arrayList20.isEmpty()) {
                Iterator it16 = arrayList20.iterator();
                while (true) {
                    if (it16.hasNext()) {
                        if (!check$quoteFound(arrayList34, (String) it16.next())) {
                            arrayList = arrayList38;
                            if (arrayList instanceof Collection) {
                                it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        str = (String) it.next();
                                        list = list9;
                                        if (list instanceof Collection) {
                                            it2 = list.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    continue;
                                                } else if (StringsKt.contains$default((CharSequence) ((Line) it2.next()).getText(), (CharSequence) str, false, 2, (Object) null)) {
                                                }
                                            }
                                        } else {
                                            it2 = list.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    continue;
                                                } else if (StringsKt.contains$default((CharSequence) ((Line) it2.next()).getText(), (CharSequence) str, false, 2, (Object) null)) {
                                                }
                                            }
                                        }
                                        list9 = list;
                                    } else {
                                        list2 = list9;
                                        if (list2 instanceof Collection) {
                                            it3 = list2.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    line = (Line) it3.next();
                                                    if (line.getText().length() >= 2) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = list2.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    line = (Line) it3.next();
                                                    if (line.getText().length() >= 2) {
                                                    }
                                                }
                                            }
                                        }
                                        z = false;
                                    }
                                }
                            } else {
                                it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        str = (String) it.next();
                                        list = list9;
                                        if (list instanceof Collection) {
                                            it2 = list.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    continue;
                                                } else if (StringsKt.contains$default((CharSequence) ((Line) it2.next()).getText(), (CharSequence) str, false, 2, (Object) null)) {
                                                }
                                            }
                                        } else {
                                            it2 = list.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    continue;
                                                } else if (StringsKt.contains$default((CharSequence) ((Line) it2.next()).getText(), (CharSequence) str, false, 2, (Object) null)) {
                                                }
                                            }
                                        }
                                        list9 = list;
                                    } else {
                                        list2 = list9;
                                        if (list2 instanceof Collection) {
                                            it3 = list2.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    line = (Line) it3.next();
                                                    if (line.getText().length() >= 2) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = list2.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    line = (Line) it3.next();
                                                    if (line.getText().length() >= 2) {
                                                    }
                                                }
                                            }
                                        }
                                        z = false;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            z = true;
        }
        if (!(list10 instanceof Collection) || !list10.isEmpty()) {
            Iterator it17 = list10.iterator();
            while (true) {
                if (!it17.hasNext()) {
                    z2 = false;
                    break;
                }
                Claim claim2 = (Claim) it17.next();
                if (claim2.getKind() == Kind.Quote && !arrayList35.contains(claim2)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        Boolean bool = arrayList35.isEmpty() ? (z2 || z) ? true : null : false;
        ArrayList arrayList39 = new ArrayList();
        for (Object obj6 : list10) {
            if (!arrayList35.contains((Claim) obj6)) {
                arrayList39.add(obj6);
            }
        }
        Set set5 = CollectionsKt.toSet(arrayList39);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i = 0;
        for (Object obj7 : arrayList31) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str20 = (String) obj7;
            Grounding grounding3 = INSTANCE;
            String strNorm3 = grounding3.norm(str20);
            if (strNorm3.length() == 0) {
                arrayList2 = arrayList25;
            } else {
                arrayList2 = arrayList25;
                Collection collection = (Collection) arrayList2.get(i);
                List<String> listQuotes3 = grounding3.quotes(str20);
                ArrayList arrayList40 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQuotes3, 10));
                Iterator<T> it18 = listQuotes3.iterator();
                while (it18.hasNext()) {
                    arrayList40.add(new Claim(Kind.Quote, (String) it18.next()));
                }
                List listPlus2 = CollectionsKt.plus(collection, (Iterable) arrayList40);
                List list11 = listPlus2;
                if (!(list11 instanceof Collection) || !list11.isEmpty()) {
                    Iterator it19 = list11.iterator();
                    while (true) {
                        if (it19.hasNext()) {
                            if (set5.contains((Claim) it19.next())) {
                                linkedHashSet.add(strNorm3);
                            }
                        } else if (listPlus2.isEmpty()) {
                            regex = LIST_MARK;
                            str2 = str20;
                            if (!regex.containsMatchIn(str2)) {
                                str3 = str18;
                                string = StringsKt.trim((CharSequence) regex.replace(str2, str3)).toString();
                                matchResultFind$default = Regex.find$default(LABEL_VALUE, string, 0, 2, null);
                                if (matchResultFind$default == null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                                    String str21 = groupValues.get(1);
                                    if (str21 != null) {
                                        string = str21;
                                    }
                                }
                                grounding = INSTANCE;
                                if (grounding.norm(string).length() >= 2) {
                                    if (StringsKt.contains$default((CharSequence) str17, (CharSequence) grounding.norm(string), false, 2, (Object) null) && check$textIn(string, list8)) {
                                        linkedHashSet2.add(grounding.norm(string));
                                    }
                                }
                            }
                        }
                    }
                } else if (listPlus2.isEmpty()) {
                    regex = LIST_MARK;
                    str2 = str20;
                    if (!regex.containsMatchIn(str2)) {
                        str3 = str18;
                        string = StringsKt.trim((CharSequence) regex.replace(str2, str3)).toString();
                        matchResultFind$default = Regex.find$default(LABEL_VALUE, string, 0, 2, null);
                        if (matchResultFind$default == null) {
                        }
                        grounding = INSTANCE;
                        if (grounding.norm(string).length() >= 2) {
                            if (StringsKt.contains$default((CharSequence) str17, (CharSequence) grounding.norm(string), false, 2, (Object) null)) {
                            }
                        }
                    }
                }
                i = i2;
                str18 = str3;
                arrayList25 = arrayList2;
            }
            str3 = str18;
            i = i2;
            str18 = str3;
            arrayList25 = arrayList2;
        }
        ArrayList arrayList41 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList26, 10));
        Iterator it20 = arrayList26.iterator();
        while (it20.hasNext()) {
            arrayList41.add(new Claim(Kind.Quote, (String) it20.next()));
        }
        List listPlus3 = CollectionsKt.plus((Collection) arrayList41, (Iterable) CollectionsKt.flatten(arrayList22));
        ArrayList arrayList42 = new ArrayList();
        for (Object obj8 : listPlus3) {
            if (set5.contains((Claim) obj8)) {
                arrayList42.add(obj8);
            }
        }
        return new Result(bool, listDistinct, arrayList35, z || listDistinct.size() > arrayList35.size(), z, Math.max(linkedHashSet.size(), CollectionsKt.toSet(arrayList42).size()) + linkedHashSet2.size());
    }

    private static final boolean check$numOnScreen(List<Line> list, Num num) {
        List<Line> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<Num> nums = ((Line) it.next()).getNums();
            if (!(nums instanceof Collection) || !nums.isEmpty()) {
                Iterator<T> it2 = nums.iterator();
                while (it2.hasNext()) {
                    if (num.matches((Num) it2.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0160  */
    /* JADX WARN: Code duplicated, block: B:84:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0156 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[LOOP:4: B:69:0x015a->B:91:?, LOOP_END, SYNTHETIC] */
    private static final boolean check$textIn(String str, List<Line> list) throws IOException {
        List<Num> listScreenNumbers;
        Iterator<T> it;
        List<Num> nums;
        Iterator<T> it2;
        String strNorm = INSTANCE.norm(str);
        if (strNorm.length() != 0) {
            List<Line> list2 = list;
            boolean z = list2 instanceof Collection;
            if (!z || !list2.isEmpty()) {
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) ((Line) it3.next()).getText(), (CharSequence) strNorm, false, 2, (Object) null)) {
                    }
                }
            }
            String str2 = str;
            List<String> listSplit = PIECE_BREAK.split(str2, 0);
            Grounding grounding = INSTANCE;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit, 10));
            Iterator<T> it4 = listSplit.iterator();
            while (it4.hasNext()) {
                arrayList.add(grounding.norm((String) it4.next()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            if (arrayList3.size() > 1) {
                ArrayList<String> arrayList4 = arrayList3;
                if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                    listScreenNumbers = INSTANCE.screenNumbers(ORDINAL.replace(StringsKt.trim((CharSequence) str2).toString(), StringUtils.SPACE));
                    if (!(listScreenNumbers instanceof Collection)) {
                    }
                    for (Num num : listScreenNumbers) {
                        if (z) {
                            it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    nums = ((Line) it.next()).getNums();
                                    if (nums instanceof Collection) {
                                    }
                                    it2 = nums.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (num.matches((Num) it2.next())) {
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        } else {
                            it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    nums = ((Line) it.next()).getNums();
                                    if (nums instanceof Collection) {
                                    }
                                    it2 = nums.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (num.matches((Num) it2.next())) {
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return true;
                }
                for (String str3 : arrayList4) {
                    if (!z || !list2.isEmpty()) {
                        Iterator<T> it5 = list2.iterator();
                        do {
                            if (it5.hasNext()) {
                            }
                        } while (!StringsKt.contains$default((CharSequence) ((Line) it5.next()).getText(), (CharSequence) str3, false, 2, (Object) null));
                    }
                }
                listScreenNumbers = INSTANCE.screenNumbers(ORDINAL.replace(StringsKt.trim((CharSequence) str2).toString(), StringUtils.SPACE));
                if (!(listScreenNumbers instanceof Collection) && listScreenNumbers.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (z || !list2.isEmpty()) {
                        it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                nums = ((Line) it.next()).getNums();
                                if ((nums instanceof Collection) || !nums.isEmpty()) {
                                    it2 = nums.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (num.matches((Num) it2.next())) {
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    private static final boolean check$quoteFound(List<? extends List<Line>> list, String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{CUT}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (INSTANCE.norm((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayListListOf = arrayList;
        if (arrayListListOf.isEmpty()) {
            arrayListListOf = CollectionsKt.listOf(str);
        }
        List list2 = arrayListListOf;
        List<? extends List<Line>> list3 = list;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                List list4 = (List) it.next();
                List list5 = list2;
                if ((list5 instanceof Collection) && list5.isEmpty()) {
                    return true;
                }
                Iterator it2 = list5.iterator();
                while (it2.hasNext()) {
                    if (!check$textIn((String) it2.next(), list4)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    private static final boolean check$dateOnScreen(List<Line> list, String str) {
        List<String> listComponents = INSTANCE.components(str);
        List[] listArr = new List[2];
        listArr[0] = listComponents;
        if (listComponents.size() != 3 || listComponents.get(0).length() != 4) {
            listComponents = null;
        }
        listArr[1] = listComponents != null ? CollectionsKt.drop(listComponents, 1) : null;
        List<List> listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) listArr);
        if ((listListOfNotNull instanceof Collection) && listListOfNotNull.isEmpty()) {
            return false;
        }
        for (List list2 : listListOfNotNull) {
            List<Line> list3 = list;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    List listWindowed$default = CollectionsKt.windowed$default(((Line) it.next()).getDigits(), list2.size(), 0, false, 6, null);
                    if (!(listWindowed$default instanceof Collection) || !listWindowed$default.isEmpty()) {
                        Iterator it2 = listWindowed$default.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual((List) it2.next(), list2)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private static final List<Claim> check$values(Set<String> set, final Set<String> set2, String str, String str2) {
        Regex regex = DATE;
        String str3 = str2;
        List list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(Regex.findAll$default(regex, str3, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Grounding.check$values$lambda$99((MatchResult) obj);
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Grounding$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Grounding.check$values$lambda$101(set2, (String) obj));
            }
        }));
        Pair<List<String>, String> pairIdTokens = INSTANCE.idTokens(ORDINAL.replace(regex.replace(str3, StringUtils.SPACE), StringUtils.SPACE));
        List<String> listComponent1 = pairIdTokens.component1();
        String strComponent2 = pairIdTokens.component2();
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new Claim(Kind.Date, StringsKt.trim((CharSequence) it.next()).toString()));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listComponent1) {
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) INSTANCE.norm((String) obj), false, 2, (Object) null)) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(new Claim(Kind.Token, (String) it2.next()));
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList5);
        List<Num> listValueNumbers = INSTANCE.valueNumbers(strComponent2, set);
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listValueNumbers, 10));
        for (Num num : listValueNumbers) {
            arrayList6.add(new Claim(Kind.Number, num.getValue() + num.getMagnitude()));
        }
        return CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean check$values$lambda$101(Set set, String d) {
        Intrinsics.checkNotNullParameter(d, "d");
        List<String> listComponents = INSTANCE.components(d);
        if ((listComponents instanceof Collection) && listComponents.isEmpty()) {
            return false;
        }
        Iterator<T> it = listComponents.iterator();
        while (it.hasNext()) {
            if (!set.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String check$values$lambda$99(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    private static final boolean check$matched(Set<String> set, List<Line> list, List<? extends List<Line>> list2, Claim claim) {
        int i = WhenMappings.$EnumSwitchMapping$0[claim.getKind().ordinal()];
        if (i == 1) {
            return check$quoteFound(list2, claim.getText());
        }
        if (i == 2) {
            Num num = (Num) CollectionsKt.firstOrNull((List) INSTANCE.numbers(claim.getText()));
            if (num != null) {
                return check$numOnScreen(list, num);
            }
        } else if (i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            List<Line> list3 = list;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    Set<String> tokens = ((Line) it.next()).getTokens();
                    String lowerCase = claim.getText().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (tokens.contains(lowerCase)) {
                        return true;
                    }
                }
            }
        } else if (check$dateOnScreen(list, claim.getText()) || set.contains(claim.getText())) {
            return true;
        }
        return false;
    }

    private static final boolean check$grounded(Set<String> set, List<Line> list, Num num) {
        return (num.getScaled() == null || !set.contains(num.getScaled())) && check$numOnScreen(list, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean check$groundedRaw(Set<String> set, List<Line> list, String str) {
        Num num = (Num) CollectionsKt.firstOrNull((List) INSTANCE.numbers(str));
        return num != null && check$grounded(set, list, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String check$lambda$122$lambda$121(String str, List list, MatchResult m) {
        BigDecimal bigDecimalOrNull;
        Intrinsics.checkNotNullParameter(m, "m");
        Num num = INSTANCE.num(m);
        String scaled = num.getScaled();
        if (scaled == null || (bigDecimalOrNull = StringsKt.toBigDecimalOrNull(scaled)) == null) {
            return null;
        }
        Regex regex = APPROX_BEFORE;
        String strSubstring = str.substring(0, m.getRange().getFirst());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!regex.containsMatchIn(strSubstring)) {
            return null;
        }
        String str2 = num.getValue() + num.getMagnitude();
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return null;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (INSTANCE.roundsTo(bigDecimalOrNull, (BigDecimal) it.next(), true)) {
                return str2;
            }
        }
        return null;
    }

    private final String norm(String s) throws IOException {
        String str = s;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
