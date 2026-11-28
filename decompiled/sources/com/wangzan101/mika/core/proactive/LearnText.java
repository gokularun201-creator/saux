package com.wangzan101.mika.core.proactive;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.learn.memory.SensitiveFilter;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.text.Normalizer;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: LearnText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0005J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u000e\u0010#\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010$\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0010H\u0002J\u0018\u0010&\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0010H\u0002J \u0010(\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0010H\u0002J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010.\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020-H\u0002J\u0018\u0010/\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0010H\u0002J \u00100\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u00102\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u0010\u00103\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnText;", "", "<init>", "()V", "TLDS", "", "URL_LIKE", "Lkotlin/text/Regex;", "nfkc", "s", "urlLike", "", "longDigits", "URL_SPAN", "maskLinksAndLongNumbers", "maxDigits", "", "sensitive", "full", TaskService.EXTRA_BRIEF, "raw", "mostlyCjk", "CODE", "GAP", "SECRET", "AUTH_WORDS", "PASSWORD_WORDS", "AUTH_THEN_CODE", "PASSWORD_THEN_SECRET", "CODE_THEN_AUTH", "SPACES", "ENGLISH_CODE", "CODE_IS_YOUR", "NOT_AUTH", "", "authCode", "wordBefore", "index", "digitsEnd", "i", "digitCount", MainScreenWatch.KEY_FROM, "to", "hyphen", "c", "", "joiner", "dateEnd", "groupedEnd", "GROUPED_DIGITS_MIN", "hasGrouped", "longestDigitRun", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LearnText {
    private static final String AUTH_WORDS = "登录码|登陆码|登入码|确认码|认证码|授权码|短信码|随机码|注册码|绑定码|核验码|交易码|提现码|驗證碼|校驗碼|動態碼|安全碼|登錄碼|登入碼|確認碼|認證碼|授權碼|簡訊碼|隨機碼|註冊碼|綁定碼|認証コード|確認コード|認証番号|暗証番号|セキュリティコード|인증번호|인증 ?코드|보안 ?코드|확인 ?코드|c[oó]digo de (?:verificaci[oó]n|verificação|seguridad|segurança|confirmaci[oó]n|confirmação|acceso|acesso)|код (?:подтверждения|проверки|доступа|авторизации|для входа)|проверочный код|kode (?:verifikasi|otp|keamanan|konfirmasi|login|masuk)|رمز التحقق|رمز التأكيد|رمز الدخول|کد تایید|کد تأیید|کد ورود";
    private static final String CODE = "(?:[a-z]{1,3}-)?\\p{Nd}{4,}|\\p{Nd}{3}[ -]\\p{Nd}{3,4}";
    private static final String GAP = "[ \t:：=,，是为為叫(（\\[【「『《“\"]{0,4}(?:(?:is|was|are|es|é)[ \t]*[：:]?[ \t]*)?";
    private static final int GROUPED_DIGITS_MIN = 10;
    private static final String PASSWORD_WORDS = "密碼|ワンタイムパスワード|パスワード|パスコード|비밀번호|contraseña|senha|пароль|kata sandi|كلمة المرور|رمز عبور";
    private static final String SECRET = "(?=[a-z0-9]*\\p{Nd})[a-z0-9]{4,}";
    private static final String TLDS = "com|cn|net|org|io|co|me|app|top|xyz|info|cc|tv|ly|gl|link|site|shop|vip|ink|ai|dev|edu|gov|mil|int|tech|club|online|store|live|pro|mobi|biz|cloud|work|fun|icu|red|asia|wiki|news|email|uk|hk|tw|jp|kr|fr|ru|eu|ca|br|mx|sg";
    public static final LearnText INSTANCE = new LearnText();
    private static final Regex URL_LIKE = new Regex("(?:[a-z][a-z0-9+.-]*://|www\\.|[a-z0-9-]+\\.(?:com|cn|net|org|io|co|me|app|top|xyz|info|cc|tv|ly|gl|link|site|shop|vip|ink|ai|dev|edu|gov|mil|int|tech|club|online|store|live|pro|mobi|biz|cloud|work|fun|icu|red|asia|wiki|news|email|uk|hk|tw|jp|kr|fr|ru|eu|ca|br|mx|sg)(?![a-z0-9]))", RegexOption.IGNORE_CASE);
    private static final Regex URL_SPAN = new Regex("(?:[a-z][a-z0-9+.-]*://\\S+|www\\.\\S+|[a-z0-9-]+(?:\\.[a-z0-9-]+)*\\.(?:com|cn|net|org|io|co|me|app|top|xyz|info|cc|tv|ly|gl|link|site|shop|vip|ink|ai|dev|edu|gov|mil|int|tech|club|online|store|live|pro|mobi|biz|cloud|work|fun|icu|red|asia|wiki|news|email|uk|hk|tw|jp|kr|fr|ru|eu|ca|br|mx|sg)(?![a-z0-9])(?:/\\S*)?)", RegexOption.IGNORE_CASE);
    private static final Regex AUTH_THEN_CODE = new Regex("(?:登录码|登陆码|登入码|确认码|认证码|授权码|短信码|随机码|注册码|绑定码|核验码|交易码|提现码|驗證碼|校驗碼|動態碼|安全碼|登錄碼|登入碼|確認碼|認證碼|授權碼|簡訊碼|隨機碼|註冊碼|綁定碼|認証コード|確認コード|認証番号|暗証番号|セキュリティコード|인증번호|인증 ?코드|보안 ?코드|확인 ?코드|c[oó]digo de (?:verificaci[oó]n|verificação|seguridad|segurança|confirmaci[oó]n|confirmação|acceso|acesso)|код (?:подтверждения|проверки|доступа|авторизации|для входа)|проверочный код|kode (?:verifikasi|otp|keamanan|konfirmasi|login|masuk)|رمز التحقق|رمز التأكيد|رمز الدخول|کد تایید|کد تأیید|کد ورود)[ \t:：=,，是为為叫(（\\[【「『《“\"]{0,4}(?:(?:is|was|are|es|é)[ \t]*[：:]?[ \t]*)?(?:(?:[a-z]{1,3}-)?\\p{Nd}{4,}|\\p{Nd}{3}[ -]\\p{Nd}{3,4})");
    private static final Regex PASSWORD_THEN_SECRET = new Regex("(?:密碼|ワンタイムパスワード|パスワード|パスコード|비밀번호|contraseña|senha|пароль|kata sandi|كلمة المرور|رمز عبور)[ \t:：=,，是为為叫(（\\[【「『《“\"]{0,4}(?:(?:is|was|are|es|é)[ \t]*[：:]?[ \t]*)?(?=[a-z0-9]*\\p{Nd})[a-z0-9]{4,}");
    private static final Regex CODE_THEN_AUTH = new Regex("(?<!\\p{Nd})\\p{Nd}{4,}[ \t]*(?:就是|是|为|為)(?:你的|您的|我的)?[ \t]*(?:登录码|登陆码|登入码|确认码|认证码|授权码|短信码|随机码|注册码|绑定码|核验码|交易码|提现码|驗證碼|校驗碼|動態碼|安全碼|登錄碼|登入碼|確認碼|認證碼|授權碼|簡訊碼|隨機碼|註冊碼|綁定碼|認証コード|確認コード|認証番号|暗証番号|セキュリティコード|인증번호|인증 ?코드|보안 ?코드|확인 ?코드|c[oó]digo de (?:verificaci[oó]n|verificação|seguridad|segurança|confirmaci[oó]n|confirmação|acceso|acesso)|код (?:подтверждения|проверки|доступа|авторизации|для входа)|проверочный код|kode (?:verifikasi|otp|keamanan|konfirmasi|login|masuk)|رمز التحقق|رمز التأكيد|رمز الدخول|کد تایید|کد تأیید|کد ورود|密碼|ワンタイムパスワード|パスワード|パスコード|비밀번호|contraseña|senha|пароль|kata sandi|كلمة المرور|رمز عبور)");
    private static final Regex SPACES = new Regex("[ \t]+");
    private static final Regex ENGLISH_CODE = new Regex("(?<![a-z])codes?(?![a-z])(?:[ \t]*(?:[：:=]|(?:is|was)(?![a-z])[ \t]*[：:]?)[ \t]*(?:(?:[a-z]{1,3}-)?\\p{Nd}{4,}|\\p{Nd}{3}[ -]\\p{Nd}{3,4})|[ \t]{1,2}(?:(?:[a-z]{1,3}-)?\\p{Nd}{5,}|\\p{Nd}{3}[ -]\\p{Nd}{3,4}))");
    private static final Regex CODE_IS_YOUR = new Regex("(?<!\\p{Nd})\\p{Nd}{4,} is (?:your|the) (?:[a-z-]+ ){0,3}?code(?![a-z])");
    private static final Set<String> NOT_AUTH = SetsKt.setOf((Object[]) new String[]{ArchiveStreamFactory.ZIP, "postal", "post", "area", "country", "dial", "error", NotificationCompat.CATEGORY_STATUS, "exit", "return", "response", ProxyConfig.MATCH_HTTP, NotificationCompat.CATEGORY_PROMO, "promotion", "coupon", "discount", "voucher", "invite", "invitation", "referral", "pickup", "collection", "tracking", "booking", "reservation", "order", "product", "item", ProviderStore.USE_MODEL, "qr", "bar", TaskService.EXTRA_SOURCE, "color", "colour", "dress", "course", "class", "room", "gate", "door"});

    private final boolean hyphen(char c) {
        return c == '-' || c == 8208 || c == 8209 || c == 8211;
    }

    private LearnText() {
    }

    public final String nfkc(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String strNormalize = Normalizer.normalize(s, Normalizer.Form.NFKC);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        return strNormalize;
    }

    public final boolean urlLike(String nfkc) {
        Intrinsics.checkNotNullParameter(nfkc, "nfkc");
        return URL_LIKE.containsMatchIn(nfkc);
    }

    public final boolean longDigits(String nfkc) {
        Intrinsics.checkNotNullParameter(nfkc, "nfkc");
        return longestDigitRun(nfkc) > 5 || hasGrouped(nfkc);
    }

    public final String maskLinksAndLongNumbers(String s, int maxDigits) {
        Intrinsics.checkNotNullParameter(s, "s");
        String strReplace = URL_SPAN.replace(nfkc(s), "…");
        StringBuilder sb = new StringBuilder(strReplace.length());
        int iCharCount = 0;
        while (iCharCount < strReplace.length()) {
            int iCodePointAt = strReplace.codePointAt(iCharCount);
            if (!Character.isDigit(iCodePointAt)) {
                sb.appendCodePoint(iCodePointAt);
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                int iDateEnd = dateEnd(strReplace, iCharCount);
                if (iDateEnd > 0) {
                    sb.append((CharSequence) strReplace, iCharCount, iDateEnd);
                } else {
                    iDateEnd = groupedEnd(strReplace, iCharCount, maxDigits);
                    if (iDateEnd > 0) {
                        sb.append(Typography.ellipsis);
                    } else {
                        int i = 0;
                        iDateEnd = iCharCount;
                        while (iDateEnd < strReplace.length() && Character.isDigit(strReplace.codePointAt(iDateEnd))) {
                            iDateEnd += Character.charCount(strReplace.codePointAt(iDateEnd));
                            i++;
                        }
                        if (i > maxDigits) {
                            sb.append(Typography.ellipsis);
                        } else {
                            sb.append((CharSequence) strReplace, iCharCount, iDateEnd);
                        }
                    }
                }
                iCharCount = iDateEnd;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean sensitive(String full) {
        Intrinsics.checkNotNullParameter(full, "full");
        return SensitiveFilter.INSTANCE.hit(full) != null || authCode(nfkc(full));
    }

    public final String brief(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strClean$core = NoticeFilter.INSTANCE.clean$core(raw, 1000);
        if (strClean$core.length() == 0 || sensitive(strClean$core)) {
            return null;
        }
        String strMaskLinksAndLongNumbers = maskLinksAndLongNumbers(strClean$core, 6);
        int i = mostlyCjk(strMaskLinksAndLongNumbers) ? 50 : 120;
        String strSubstring = strMaskLinksAndLongNumbers.substring(0, strMaskLinksAndLongNumbers.codePointCount(0, strMaskLinksAndLongNumbers.length()) <= i ? strMaskLinksAndLongNumbers.length() : strMaskLinksAndLongNumbers.offsetByCodePoints(0, i));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trim((CharSequence) strSubstring).toString();
        return string.length() != 0 ? string : null;
    }

    private final boolean mostlyCjk(String s) {
        int iCharCount = 0;
        int i = 0;
        int i2 = 0;
        while (iCharCount < s.length()) {
            int iCodePointAt = s.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                i++;
                Character.UnicodeScript unicodeScriptOf = Character.UnicodeScript.of(iCodePointAt);
                if (unicodeScriptOf == Character.UnicodeScript.HAN || unicodeScriptOf == Character.UnicodeScript.HIRAGANA || unicodeScriptOf == Character.UnicodeScript.KATAKANA || unicodeScriptOf == Character.UnicodeScript.HANGUL) {
                    i2++;
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return i > 0 && i2 * 10 >= i * 3;
    }

    public final boolean authCode(String nfkc) {
        Intrinsics.checkNotNullParameter(nfkc, "nfkc");
        String lowerCase = nfkc.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Regex regex = AUTH_THEN_CODE;
        String str = lowerCase;
        if (regex.containsMatchIn(str) || PASSWORD_THEN_SECRET.containsMatchIn(str) || CODE_THEN_AUTH.containsMatchIn(str) || regex.containsMatchIn(SPACES.replace(str, ""))) {
            return true;
        }
        Iterator it = Regex.findAll$default(ENGLISH_CODE, str, 0, 2, null).iterator();
        while (it.hasNext()) {
            if (!NOT_AUTH.contains(INSTANCE.wordBefore(lowerCase, ((MatchResult) it.next()).getRange().getFirst()))) {
                return true;
            }
        }
        for (MatchResult matchResult : Regex.findAll$default(CODE_IS_YOUR, str, 0, 2, null)) {
            if (!NOT_AUTH.contains(INSTANCE.wordBefore(lowerCase, matchResult.getRange().getFirst() + StringsKt.lastIndexOf$default((CharSequence) matchResult.getValue(), "code", 0, false, 6, (Object) null)))) {
                return true;
            }
        }
        return false;
    }

    private final String wordBefore(String s, int index) {
        while (index > 0) {
            int i = index - 1;
            if (s.charAt(i) != ' ' && s.charAt(i) != '-' && s.charAt(i) != '\t') {
                break;
            }
            index--;
        }
        int i2 = index;
        while (i2 > 0) {
            char cCharAt = s.charAt(i2 - 1);
            if ('a' > cCharAt || cCharAt >= '{') {
                break;
            }
            i2--;
        }
        String strSubstring = s.substring(i2, index);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final int digitsEnd(String s, int i) {
        while (i < s.length() && Character.isDigit(s.codePointAt(i))) {
            i += Character.charCount(s.codePointAt(i));
        }
        return i;
    }

    private final int digitCount(String s, int from, int to) {
        return s.codePointCount(from, to);
    }

    private final boolean joiner(char c) {
        return c == ' ' || hyphen(c);
    }

    private final int dateEnd(String s, int i) {
        int i2;
        int iDigitsEnd;
        if (i > 0) {
            int i3 = i - 1;
            if (Character.isDigit(s.charAt(i3)) || hyphen(s.charAt(i3))) {
                return -1;
            }
        }
        int iDigitsEnd2 = digitsEnd(s, i);
        if (iDigitsEnd2 < s.length() && hyphen(s.charAt(iDigitsEnd2)) && (iDigitsEnd = digitsEnd(s, (i2 = iDigitsEnd2 + 1))) < s.length() && hyphen(s.charAt(iDigitsEnd))) {
            int i4 = iDigitsEnd + 1;
            int iDigitsEnd3 = digitsEnd(s, i4);
            int iDigitCount = digitCount(s, i, iDigitsEnd2);
            int iDigitCount2 = digitCount(s, i2, iDigitsEnd);
            int iDigitCount3 = digitCount(s, i4, iDigitsEnd3);
            if (1 <= iDigitCount2 && iDigitCount2 < 3 && ((iDigitCount == 4 && 1 <= iDigitCount3 && iDigitCount3 < 3) || (1 <= iDigitCount && iDigitCount < 3 && iDigitCount3 == 4))) {
                int i5 = iDigitsEnd3 + 1;
                if (i5 < s.length() && hyphen(s.charAt(iDigitsEnd3)) && Character.isDigit(s.charAt(i5))) {
                    return -1;
                }
                return iDigitsEnd3;
            }
        }
        return -1;
    }

    private final int groupedEnd(String s, int i, int maxDigits) {
        int iDigitsEnd = digitsEnd(s, i);
        int iDigitCount = digitCount(s, i, iDigitsEnd);
        int i2 = 1;
        int iDigitsEnd2 = iDigitsEnd;
        int i3 = iDigitCount;
        while (true) {
            int i4 = iDigitsEnd2 + 1;
            if (i4 >= s.length() || !joiner(s.charAt(iDigitsEnd2)) || !Character.isDigit(s.codePointAt(i4)) || dateEnd(s, i4) >= 0) {
                break;
            }
            iDigitsEnd2 = digitsEnd(s, i4);
            int iDigitCount2 = digitCount(s, i4, iDigitsEnd2);
            iDigitCount += iDigitCount2;
            if (iDigitCount2 > i3) {
                i3 = iDigitCount2;
            }
            i2++;
        }
        if ((i2 >= 3 || (i2 == 2 && i3 > maxDigits)) && iDigitCount >= 10 && i3 >= 3) {
            return iDigitsEnd2;
        }
        return -1;
    }

    private final boolean hasGrouped(String s) {
        int iCharCount = 0;
        while (iCharCount < s.length()) {
            int iCodePointAt = s.codePointAt(iCharCount);
            if (Character.isDigit(iCodePointAt)) {
                int iDateEnd = dateEnd(s, iCharCount);
                if (iDateEnd > 0) {
                    iCharCount = iDateEnd;
                } else {
                    if (groupedEnd(s, iCharCount, 5) > 0) {
                        return true;
                    }
                    iCharCount = digitsEnd(s, iCharCount);
                }
            } else {
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        return false;
    }

    private final int longestDigitRun(String s) {
        int iCharCount = 0;
        int i = 0;
        int i2 = 0;
        while (iCharCount < s.length()) {
            int iCodePointAt = s.codePointAt(iCharCount);
            i2 = Character.isDigit(iCodePointAt) ? i2 + 1 : 0;
            if (i2 > i) {
                i = i2;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return i;
    }
}
