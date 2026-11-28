package com.wangzan101.mika.i18n;

import android.app.Activity;
import android.app.LocaleManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.LocaleList;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: AppLanguage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u001d\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/i18n/AppLanguage;", "", AppLanguage.KEY_TAG, "", "speechTag", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getSpeechTag", "System", "SimplifiedChinese", "TraditionalChinese", "Arabic", "Persian", "English", "Japanese", "Korean", "Spanish", "Portuguese", "Russian", "Indonesian", "Turkish", "language", "getLanguage", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AppLanguage {
    System(null, null),
    SimplifiedChinese("zh-Hans", "zh-CN"),
    TraditionalChinese("zh-Hant", "zh-TW"),
    Arabic(ArchiveStreamFactory.AR, "ar-MA"),
    Persian("fa", "fa-IR"),
    English("en", "en-US"),
    Japanese("ja", "ja-JP"),
    Korean("ko", "ko-KR"),
    Spanish("es", "es-ES"),
    Portuguese("pt", "pt-BR"),
    Russian("ru", "ru-RU"),
    Indonesian("id", "id-ID"),
    Turkish("tr", "tr-TR");

    private static final String KEY_PROMPTED = "language_prompted";
    private static final String KEY_TAG = "tag";
    private static final String PREFS = "app_language";
    private static volatile Pair<String, ? extends Resources> cached;
    private static volatile boolean legacyLoaded;
    private static volatile String legacyTag;
    private final String speechTag;
    private final String tag;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<AppLanguage> getEntries() {
        return $ENTRIES;
    }

    AppLanguage(String str, String str2) {
        this.tag = str;
        this.speechTag = str2;
    }

    public final String getSpeechTag() {
        return this.speechTag;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getLanguage() {
        String str = this.tag;
        if (str == null) {
            return null;
        }
        return INSTANCE.modernCode$app_release(Locale.forLanguageTag(str).getLanguage());
    }

    /* JADX INFO: compiled from: AppLanguage.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J+\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001cH\u0000¢\u0006\u0002\b\u001dJ\u0015\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0000¢\u0006\u0002\b J\u0016\u0010!\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0017J\u000e\u0010\"\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000bJ\u000e\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u000bJ\u0012\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010*\u001a\u0004\u0018\u00010+*\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/i18n/AppLanguage$Companion;", "", "<init>", "()V", "PREFS", "", "KEY_TAG", "KEY_PROMPTED", "hasPrompted", "", "context", "Landroid/content/Context;", "markPrompted", "", "legacyTag", "legacyLoaded", "cached", "Lkotlin/Pair;", "Landroid/content/res/Resources;", "systemManaged", "getSystemManaged", "()Z", "current", "Lcom/wangzan101/mika/i18n/AppLanguage;", "resolved", "fromTag", AppLanguage.KEY_TAG, "likelyScript", "Lkotlin/Function1;", "fromTag$app_release", "modernCode", "language", "modernCode$app_release", "set", "applyDefaultLocale", "wrap", "base", "resources", KnowledgeIndex.APP, "legacyLocales", "Landroid/os/LocaleList;", "legacy", MainScreenWatch.KEY_ACTIVITY, "Landroid/app/Activity;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean hasPrompted(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getApplicationContext().getSharedPreferences(AppLanguage.PREFS, 0).getBoolean(AppLanguage.KEY_PROMPTED, false);
        }

        public final void markPrompted(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.getApplicationContext().getSharedPreferences(AppLanguage.PREFS, 0).edit().putBoolean(AppLanguage.KEY_PROMPTED, true).apply();
        }

        private final boolean getSystemManaged() {
            return Build.VERSION.SDK_INT >= 33;
        }

        public final AppLanguage current(Context context) {
            String strLegacy;
            Locale locale;
            Intrinsics.checkNotNullParameter(context, "context");
            if (getSystemManaged()) {
                LocaleList applicationLocales = ((LocaleManager) context.getSystemService(LocaleManager.class)).getApplicationLocales();
                strLegacy = null;
                if (applicationLocales.isEmpty()) {
                    applicationLocales = null;
                }
                if (applicationLocales != null && (locale = applicationLocales.get(0)) != null) {
                    strLegacy = locale.toLanguageTag();
                }
            } else {
                strLegacy = legacy(context);
            }
            return fromTag(strLegacy);
        }

        public final AppLanguage resolved(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AppLanguage appLanguageCurrent = current(context);
            return appLanguageCurrent != AppLanguage.System ? appLanguageCurrent : fromTag(Locale.getDefault().toLanguageTag());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromTag$lambda$1(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String script = ULocale.addLikelySubtags(ULocale.forLanguageTag(it)).getScript();
            Intrinsics.checkNotNullExpressionValue(script, "getScript(...)");
            return script;
        }

        public final AppLanguage fromTag(String tag) {
            return fromTag$app_release(tag, new Function1() { // from class: com.wangzan101.mika.i18n.AppLanguage$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppLanguage.Companion.fromTag$lambda$1((String) obj);
                }
            });
        }

        public final AppLanguage fromTag$app_release(String tag, Function1<? super String, String> likelyScript) {
            AppLanguage next;
            Intrinsics.checkNotNullParameter(likelyScript, "likelyScript");
            String str = tag;
            if (str == null || str.length() == 0) {
                return AppLanguage.System;
            }
            Locale localeForLanguageTag = Locale.forLanguageTag(tag);
            String language = localeForLanguageTag.getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
            String strModernCode$app_release = modernCode$app_release(language);
            if (Intrinsics.areEqual(strModernCode$app_release, "zh")) {
                String script = localeForLanguageTag.getScript();
                if (script.length() == 0) {
                    script = likelyScript.invoke(tag);
                }
                return Intrinsics.areEqual(script, "Hant") ? AppLanguage.TraditionalChinese : AppLanguage.SimplifiedChinese;
            }
            Iterator<AppLanguage> it = AppLanguage.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AppLanguage appLanguage = next;
                if (appLanguage.getTag() != null && Intrinsics.areEqual(appLanguage.getLanguage(), strModernCode$app_release)) {
                    break;
                }
            }
            AppLanguage appLanguage2 = next;
            return appLanguage2 == null ? AppLanguage.English : appLanguage2;
        }

        public final String modernCode$app_release(String language) {
            Intrinsics.checkNotNullParameter(language, "language");
            int iHashCode = language.hashCode();
            if (iHashCode == 3365) {
                return !language.equals("in") ? language : "id";
            }
            if (iHashCode != 3374) {
                return (iHashCode == 3391 && language.equals("ji")) ? "yi" : language;
            }
            return !language.equals("iw") ? language : "he";
        }

        public final void set(Context context, AppLanguage language) {
            LocaleList emptyLocaleList;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(language, "language");
            markPrompted(context);
            if (getSystemManaged()) {
                LocaleManager localeManager = (LocaleManager) context.getSystemService(LocaleManager.class);
                String tag = language.getTag();
                if (tag == null || (emptyLocaleList = LocaleList.forLanguageTags(tag)) == null) {
                    emptyLocaleList = LocaleList.getEmptyLocaleList();
                }
                localeManager.setApplicationLocales(emptyLocaleList);
                return;
            }
            context.getApplicationContext().getSharedPreferences(AppLanguage.PREFS, 0).edit().putString(AppLanguage.KEY_TAG, language.getTag()).commit();
            AppLanguage.legacyTag = language.getTag();
            AppLanguage.legacyLoaded = true;
            AppLanguage.cached = null;
            applyDefaultLocale(context);
            Activity activity = activity(context);
            if (activity != null) {
                activity.recreate();
            }
        }

        public final void applyDefaultLocale(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (getSystemManaged()) {
                return;
            }
            LocaleList localeListLegacyLocales = legacyLocales(context);
            if (localeListLegacyLocales == null) {
                localeListLegacyLocales = Resources.getSystem().getConfiguration().getLocales();
                Intrinsics.checkNotNullExpressionValue(localeListLegacyLocales, "getLocales(...)");
            }
            Locale.setDefault(localeListLegacyLocales.get(0));
        }

        public final Context wrap(Context base) {
            Intrinsics.checkNotNullParameter(base, "base");
            LocaleList localeListLegacyLocales = legacyLocales(base);
            if (localeListLegacyLocales == null) {
                return base;
            }
            Configuration configuration = new Configuration();
            configuration.setLocales(localeListLegacyLocales);
            Context contextCreateConfigurationContext = base.createConfigurationContext(configuration);
            Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
            return contextCreateConfigurationContext;
        }

        public final Resources resources(Context app) {
            String strLegacy;
            Intrinsics.checkNotNullParameter(app, "app");
            if (getSystemManaged()) {
                LocaleList applicationLocales = ((LocaleManager) app.getSystemService(LocaleManager.class)).getApplicationLocales();
                if (applicationLocales.isEmpty()) {
                    applicationLocales = null;
                }
                strLegacy = applicationLocales != null ? applicationLocales.toLanguageTags() : null;
            } else {
                strLegacy = legacy(app);
            }
            if (strLegacy != null) {
                Pair pair = AppLanguage.cached;
                if (pair != null) {
                    Pair pair2 = Intrinsics.areEqual(pair.getFirst(), strLegacy) ? pair : null;
                    if (pair2 != null) {
                        return (Resources) pair2.getSecond();
                    }
                }
                Configuration configuration = new Configuration();
                configuration.setLocales(LocaleList.forLanguageTags(strLegacy));
                Resources resources = app.createConfigurationContext(configuration).getResources();
                AppLanguage.cached = TuplesKt.to(strLegacy, resources);
                Intrinsics.checkNotNull(resources);
                return resources;
            }
            Resources resources2 = app.getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            return resources2;
        }

        private final LocaleList legacyLocales(Context context) {
            String strLegacy;
            if (getSystemManaged() || (strLegacy = legacy(context)) == null) {
                return null;
            }
            return LocaleList.forLanguageTags(strLegacy);
        }

        private final String legacy(Context context) {
            if (!AppLanguage.legacyLoaded) {
                AppLanguage.legacyTag = context.getApplicationContext().getSharedPreferences(AppLanguage.PREFS, 0).getString(AppLanguage.KEY_TAG, null);
                AppLanguage.legacyLoaded = true;
            }
            return AppLanguage.legacyTag;
        }

        private final Activity activity(Context context) {
            while (context instanceof ContextWrapper) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            return null;
        }
    }
}
