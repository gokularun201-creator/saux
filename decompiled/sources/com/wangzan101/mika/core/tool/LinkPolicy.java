package com.wangzan101.mika.core.tool;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LinkPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/tool/LinkPolicy;", "", "<init>", "()V", "APP_DETAILS", "", "SETTINGS_ACTIONS", "", "getSETTINGS_ACTIONS", "()Ljava/util/Set;", "BLOCKED_SCHEMES", "SCHEME", "Lkotlin/text/Regex;", "PACKAGE", "getPACKAGE", "()Lkotlin/text/Regex;", "MAX_URI", "", "check", "action", "uri", "pkg", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LinkPolicy {
    private static final int MAX_URI = 2000;
    public static final LinkPolicy INSTANCE = new LinkPolicy();
    public static final String APP_DETAILS = "android.settings.APPLICATION_DETAILS_SETTINGS";
    private static final Set<String> SETTINGS_ACTIONS = SetsKt.setOf((Object[]) new String[]{"android.settings.SETTINGS", "android.settings.WIFI_SETTINGS", "android.settings.BLUETOOTH_SETTINGS", "android.settings.DISPLAY_SETTINGS", "android.settings.SOUND_SETTINGS", "android.settings.BATTERY_SAVER_SETTINGS", APP_DETAILS, "android.settings.APPLICATION_SETTINGS", "android.settings.DATE_SETTINGS", "android.settings.LOCALE_SETTINGS", "android.settings.DEVICE_INFO_SETTINGS", "android.settings.LOCATION_SOURCE_SETTINGS", "android.settings.INTERNAL_STORAGE_SETTINGS", "android.settings.ACCESSIBILITY_SETTINGS"});
    private static final Set<String> BLOCKED_SCHEMES = SetsKt.setOf((Object[]) new String[]{"intent", "file", "content", "javascript", McpCategory.DATA, "about", "blob"});
    private static final Regex SCHEME = new Regex("^([A-Za-z][A-Za-z0-9+.-]*):");
    private static final Regex PACKAGE = new Regex("^[A-Za-z0-9_]+(?:\\.[A-Za-z0-9_]+)+$");

    private LinkPolicy() {
    }

    public final Set<String> getSETTINGS_ACTIONS() {
        return SETTINGS_ACTIONS;
    }

    public final Regex getPACKAGE() {
        return PACKAGE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    public final String check(String action, String uri, String pkg) {
        List<String> groupValues;
        String str;
        String strRemovePrefix;
        String str2 = uri;
        if (action == null && str2 == null) {
            return "Give uri, or action for an Android settings page.";
        }
        if (pkg != null && !PACKAGE.matches(pkg)) {
            return "package must be an Android package name.";
        }
        if (str2 != null) {
            if (uri.length() > 2000) {
                return "uri must be at most 2000 characters without spaces.";
            }
            String str3 = str2;
            for (int i = 0; i < str3.length(); i++) {
                char cCharAt = str3.charAt(i);
                if (CharsKt.isWhitespace(cCharAt) || Character.isISOControl(cCharAt)) {
                    return "uri must be at most 2000 characters without spaces.";
                }
            }
        }
        if (action != null) {
            Set<String> set = SETTINGS_ACTIONS;
            if (!set.contains(action)) {
                return "action must be one of the Android settings actions: " + CollectionsKt.joinToString$default(set, null, null, null, 0, null, null, 63, null) + ".";
            }
            if (pkg != null) {
                return "package is not used with action.";
            }
            if (Intrinsics.areEqual(action, APP_DETAILS)) {
                if (str2 == null) {
                    strRemovePrefix = null;
                } else {
                    if (!StringsKt.startsWith$default(str2, "package:", false, 2, (Object) null)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        strRemovePrefix = StringsKt.removePrefix(str2, (CharSequence) "package:");
                    } else {
                        strRemovePrefix = null;
                    }
                }
                if (strRemovePrefix == null || !PACKAGE.matches(strRemovePrefix)) {
                    return "android.settings.APPLICATION_DETAILS_SETTINGS needs uri package:<package name>, e.g. package:com.example.app.";
                }
            } else if (str2 != null) {
                return "Only android.settings.APPLICATION_DETAILS_SETTINGS takes a uri; open other settings pages with action alone.";
            }
            return null;
        }
        Regex regex = SCHEME;
        Intrinsics.checkNotNull(uri);
        MatchResult matchResultFind$default = Regex.find$default(regex, str2, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
            return "uri must start with a scheme, e.g. https:// or app://.";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return "uri must start with a scheme, e.g. https:// or app://.";
        }
        if (BLOCKED_SCHEMES.contains(lowerCase)) {
            return lowerCase + ": links are not supported by phone_open_link.";
        }
        if (Intrinsics.areEqual(lowerCase, MainScreenWatch.KEY_PACKAGE)) {
            return "package: uris are only for action android.settings.APPLICATION_DETAILS_SETTINGS.";
        }
        if ((Intrinsics.areEqual(lowerCase, ProxyConfig.MATCH_HTTP) || Intrinsics.areEqual(lowerCase, ProxyConfig.MATCH_HTTPS)) && pkg == null) {
            return "A web link needs package (the app that should open it); otherwise it would open in a browser.";
        }
        return null;
    }
}
