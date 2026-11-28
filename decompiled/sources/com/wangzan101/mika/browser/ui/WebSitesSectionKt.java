package com.wangzan101.mika.browser.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.web.SiteEntry;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: WebSitesSection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\u0010\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\"\u0011\u0010\u0000\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0011\u0010\u0006\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\u0012²\u0006\f\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002"}, d2 = {"WEB_LOGOUT_PARTIAL", "", "getWEB_LOGOUT_PARTIAL", "()Ljava/lang/String;", "WEB_CHALLENGED_NOTE", "getWEB_CHALLENGED_NOTE", "WEB_DATA_NOTE", "getWEB_DATA_NOTE", "WebSitesSection", "", "state", "Lcom/wangzan101/mika/browser/ui/WebSitesState;", "labeled", "", "(Lcom/wangzan101/mika/browser/ui/WebSitesState;ZLandroidx/compose/runtime/Composer;II)V", "day", "ms", "", "app_release", "picked", "Lcom/wangzan101/mika/cap/web/SiteEntry;", "confirmAll", HistoryRead.NOTICE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebSitesSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebSitesSection$lambda$17(WebSitesState webSitesState, boolean z, int i, int i2, Composer composer, int i3) {
        WebSitesSection(webSitesState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final String getWEB_LOGOUT_PARTIAL() {
        return UiTextKt.tr(R.string.web_logout_partial, new Object[0]);
    }

    public static final String getWEB_CHALLENGED_NOTE() {
        return UiTextKt.tr(R.string.web_challenged_note, new Object[0]);
    }

    public static final String getWEB_DATA_NOTE() {
        return UiTextKt.tr(R.string.web_data_note, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x0111  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0195  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x01af  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:68:0x0206  */
    /* JADX WARN: Code duplicated, block: B:72:0x0223  */
    /* JADX WARN: Code duplicated, block: B:76:0x022e  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void WebSitesSection(final WebSitesState state, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z2;
        boolean z3;
        Object objRememberedValue;
        final MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        Object objRememberedValue3;
        final MutableState mutableState3;
        final SiteEntry siteEntryWebSitesSection$lambda$1;
        Object objRememberedValue4;
        int i4;
        String strWebSitesSection$lambda$7;
        Object objRememberedValue5;
        Object objRememberedValue6;
        final MutableState mutableState4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1099174850);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1099174850, i3, -1, "com.wangzan101.mika.browser.ui.WebSitesSection (WebSitesSection.kt:47)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(254932599);
                if (z3) {
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.settings_web_logins, new Object[0]), null, composerStartRestartGroup, 0, 2);
                }
                composerStartRestartGroup.endReplaceGroup();
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1061917999, true, new AnonymousClass1(state, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                RowsKt.m9157FooterNoteFNF3uiM(getWEB_DATA_NOTE(), null, 0L, composerStartRestartGroup, 0, 6);
                siteEntryWebSitesSection$lambda$1 = WebSitesSection$lambda$1(mutableState);
                composerStartRestartGroup.startReplaceGroup(254968623);
                if (siteEntryWebSitesSection$lambda$1 == null) {
                    i4 = 5004770;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WebSitesSectionKt.WebSitesSection$lambda$11$lambda$10$lambda$9(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i4 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableLambdaKt.rememberComposableLambda(-1275140115, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i6) {
                            if ((i6 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1275140115, i6, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous>.<anonymous> (WebSitesSection.kt:80)");
                            }
                            TextKt.m2375Text4IGK_g(siteEntryWebSitesSection$lambda$1.getHost(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1683163730, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i6) {
                            if ((i6 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1683163730, i6, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous>.<anonymous> (WebSitesSection.kt:82)");
                            }
                            String strTr = siteEntryWebSitesSection$lambda$1.getLoggedInByUser() ? UiTextKt.tr(R.string.web_you_signed_in, new Object[0]) : UiTextKt.tr(R.string.web_mika_visited, new Object[0]);
                            if (siteEntryWebSitesSection$lambda$1.challenged(System.currentTimeMillis())) {
                                strTr = strTr + "\n\n" + WebSitesSectionKt.getWEB_CHALLENGED_NOTE();
                            }
                            TextKt.m2375Text4IGK_g(strTr, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2091187345, true, new WebSitesSectionKt$WebSitesSection$2$4(state, siteEntryWebSitesSection$lambda$1, mutableState, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1795756336, true, new WebSitesSectionKt$WebSitesSection$2$5(mutableState), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(255007631);
                if (WebSitesSection$lambda$4(mutableState2)) {
                    composerStartRestartGroup.startReplaceGroup(i4);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        mutableState4 = mutableState2;
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WebSitesSectionKt.WebSitesSection$lambda$13$lambda$12(mutableState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        mutableState4 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$WebSitesSectionKt.INSTANCE.getLambda$1961964729$app_release(), ComposableSingletons$WebSitesSectionKt.INSTANCE.getLambda$513957882$app_release(), ComposableLambdaKt.rememberComposableLambda(-934048965, true, new AnonymousClass4(state, mutableState4, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1912911484, true, new AnonymousClass5(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                composerStartRestartGroup.endReplaceGroup();
                strWebSitesSection$lambda$7 = WebSitesSection$lambda$7(mutableState3);
                if (strWebSitesSection$lambda$7 != null) {
                    composerStartRestartGroup.startReplaceGroup(i4);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WebSitesSectionKt.WebSitesSection$lambda$16$lambda$15$lambda$14(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaNoticeDialog(strWebSitesSection$lambda$7, (Function0) objRememberedValue5, null, null, composerStartRestartGroup, 48, 12);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WebSitesSectionKt.WebSitesSection$lambda$17(state, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i3 & 19) == 18) {
            if (i5 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1099174850, i3, -1, "com.wangzan101.mika.browser.ui.WebSitesSection (WebSitesSection.kt:47)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(254932599);
            if (z3) {
                RowsKt.GroupLabel(UiTextKt.tr(R.string.settings_web_logins, new Object[0]), null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1061917999, true, new AnonymousClass1(state, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(getWEB_DATA_NOTE(), null, 0L, composerStartRestartGroup, 0, 6);
            siteEntryWebSitesSection$lambda$1 = WebSitesSection$lambda$1(mutableState);
            composerStartRestartGroup.startReplaceGroup(254968623);
            if (siteEntryWebSitesSection$lambda$1 == null) {
                i4 = 5004770;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WebSitesSectionKt.WebSitesSection$lambda$11$lambda$10$lambda$9(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                i4 = 5004770;
                DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableLambdaKt.rememberComposableLambda(-1275140115, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1275140115, i6, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous>.<anonymous> (WebSitesSection.kt:80)");
                        }
                        TextKt.m2375Text4IGK_g(siteEntryWebSitesSection$lambda$1.getHost(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1683163730, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1683163730, i6, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous>.<anonymous> (WebSitesSection.kt:82)");
                        }
                        String strTr = siteEntryWebSitesSection$lambda$1.getLoggedInByUser() ? UiTextKt.tr(R.string.web_you_signed_in, new Object[0]) : UiTextKt.tr(R.string.web_mika_visited, new Object[0]);
                        if (siteEntryWebSitesSection$lambda$1.challenged(System.currentTimeMillis())) {
                            strTr = strTr + "\n\n" + WebSitesSectionKt.getWEB_CHALLENGED_NOTE();
                        }
                        TextKt.m2375Text4IGK_g(strTr, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2091187345, true, new WebSitesSectionKt$WebSitesSection$2$4(state, siteEntryWebSitesSection$lambda$1, mutableState, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1795756336, true, new WebSitesSectionKt$WebSitesSection$2$5(mutableState), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                Unit unit2 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(255007631);
            if (WebSitesSection$lambda$4(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(i4);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState2;
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WebSitesSectionKt.WebSitesSection$lambda$13$lambda$12(mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    mutableState4 = mutableState2;
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$WebSitesSectionKt.INSTANCE.getLambda$1961964729$app_release(), ComposableSingletons$WebSitesSectionKt.INSTANCE.getLambda$513957882$app_release(), ComposableLambdaKt.rememberComposableLambda(-934048965, true, new AnonymousClass4(state, mutableState4, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1912911484, true, new AnonymousClass5(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            composerStartRestartGroup.endReplaceGroup();
            strWebSitesSection$lambda$7 = WebSitesSection$lambda$7(mutableState3);
            if (strWebSitesSection$lambda$7 != null) {
                composerStartRestartGroup.startReplaceGroup(i4);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WebSitesSectionKt.WebSitesSection$lambda$16$lambda$15$lambda$14(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaNoticeDialog(strWebSitesSection$lambda$7, (Function0) objRememberedValue5, null, null, composerStartRestartGroup, 48, 12);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        } else {
            if (i5 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1099174850, i3, -1, "com.wangzan101.mika.browser.ui.WebSitesSection (WebSitesSection.kt:47)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(254932599);
            if (z3) {
                RowsKt.GroupLabel(UiTextKt.tr(R.string.settings_web_logins, new Object[0]), null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1061917999, true, new AnonymousClass1(state, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(getWEB_DATA_NOTE(), null, 0L, composerStartRestartGroup, 0, 6);
            siteEntryWebSitesSection$lambda$1 = WebSitesSection$lambda$1(mutableState);
            composerStartRestartGroup.startReplaceGroup(254968623);
            if (siteEntryWebSitesSection$lambda$1 == null) {
                i4 = 5004770;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WebSitesSectionKt.WebSitesSection$lambda$11$lambda$10$lambda$9(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                i4 = 5004770;
                DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableLambdaKt.rememberComposableLambda(-1275140115, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1275140115, i6, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous>.<anonymous> (WebSitesSection.kt:80)");
                        }
                        TextKt.m2375Text4IGK_g(siteEntryWebSitesSection$lambda$1.getHost(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1683163730, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1683163730, i6, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous>.<anonymous> (WebSitesSection.kt:82)");
                        }
                        String strTr = siteEntryWebSitesSection$lambda$1.getLoggedInByUser() ? UiTextKt.tr(R.string.web_you_signed_in, new Object[0]) : UiTextKt.tr(R.string.web_mika_visited, new Object[0]);
                        if (siteEntryWebSitesSection$lambda$1.challenged(System.currentTimeMillis())) {
                            strTr = strTr + "\n\n" + WebSitesSectionKt.getWEB_CHALLENGED_NOTE();
                        }
                        TextKt.m2375Text4IGK_g(strTr, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2091187345, true, new WebSitesSectionKt$WebSitesSection$2$4(state, siteEntryWebSitesSection$lambda$1, mutableState, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1795756336, true, new WebSitesSectionKt$WebSitesSection$2$5(mutableState), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                Unit unit3 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(255007631);
            if (WebSitesSection$lambda$4(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(i4);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState2;
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WebSitesSectionKt.WebSitesSection$lambda$13$lambda$12(mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    mutableState4 = mutableState2;
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$WebSitesSectionKt.INSTANCE.getLambda$1961964729$app_release(), ComposableSingletons$WebSitesSectionKt.INSTANCE.getLambda$513957882$app_release(), ComposableLambdaKt.rememberComposableLambda(-934048965, true, new AnonymousClass4(state, mutableState4, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1912911484, true, new AnonymousClass5(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            composerStartRestartGroup.endReplaceGroup();
            strWebSitesSection$lambda$7 = WebSitesSection$lambda$7(mutableState3);
            if (strWebSitesSection$lambda$7 != null) {
                composerStartRestartGroup.startReplaceGroup(i4);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WebSitesSectionKt.WebSitesSection$lambda$16$lambda$15$lambda$14(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaNoticeDialog(strWebSitesSection$lambda$7, (Function0) objRememberedValue5, null, null, composerStartRestartGroup, 48, 12);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WebSitesSectionKt.WebSitesSection$lambda$17(state, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final SiteEntry WebSitesSection$lambda$1(MutableState<SiteEntry> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean WebSitesSection$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebSitesSection$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String WebSitesSection$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebSitesSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmAll$delegate;
        final /* synthetic */ MutableState<SiteEntry> $picked$delegate;
        final /* synthetic */ WebSitesState $state;

        AnonymousClass1(WebSitesState webSitesState, MutableState<SiteEntry> mutableState, MutableState<Boolean> mutableState2) {
            this.$state = webSitesState;
            this.$picked$delegate = mutableState;
            this.$confirmAll$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(SiteEntry siteEntry, MutableState mutableState) {
            WebSitesSectionKt.WebSitesSection$lambda$2(mutableState, siteEntry);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1061917999, i, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous> (WebSitesSection.kt:54)");
            }
            composer.startReplaceGroup(1699019879);
            if (this.$state.getSites().isEmpty()) {
                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getGlobe(), UiTextKt.tr(R.string.web_none, new Object[0]), UiTextKt.tr(R.string.web_none_sub, new Object[0]), true, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 3078, 0, 16368);
            }
            composer.endReplaceGroup();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Composer composer2 = composer;
            composer2.startReplaceGroup(1699027190);
            List<SiteEntry> sites = this.$state.getSites();
            final MutableState<SiteEntry> mutableState = this.$picked$delegate;
            int i2 = 0;
            for (Object obj : sites) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final SiteEntry siteEntry = (SiteEntry) obj;
                ImageVector globe = MikaIcons.INSTANCE.getGlobe();
                String host = siteEntry.getHost();
                String[] strArr = new String[3];
                String strTr = UiTextKt.tr(R.string.web_signed_in_by_you, new Object[0]);
                if (!siteEntry.getLoggedInByUser()) {
                    strTr = null;
                }
                strArr[0] = strTr;
                strArr[1] = siteEntry.challenged(jCurrentTimeMillis) ? UiTextKt.tr(R.string.web_challenged, new Object[0]) : null;
                strArr[2] = UiTextKt.tr(R.string.web_last_visit, WebSitesSectionKt.day(siteEntry.getLastVisitMs()));
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
                boolean z = i2 == 0;
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged = composer2.changed(siteEntry);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WebSitesSectionKt.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$2(siteEntry, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(globe, host, strJoinToString$default, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$WebSitesSectionKt.INSTANCE.getLambda$66254484$app_release(), composer, 6, 3072, 7664);
                composer2 = composer;
                i2 = i3;
                mutableState = mutableState;
                jCurrentTimeMillis = jCurrentTimeMillis;
            }
            composer.endReplaceGroup();
            ImageVector close = MikaIcons.INSTANCE.getClose();
            String strTr2 = UiTextKt.tr(R.string.web_logout_all_title, new Object[0]);
            long bad = MikaTheme.INSTANCE.getColors(composer, 6).getBad();
            TileTone tileTone = TileTone.Bad;
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState2 = this.$confirmAll$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebSitesSectionKt.AnonymousClass1.invoke$lambda$6$lambda$5(mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(close, strTr2, null, false, bad, tileTone, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, null, composer, 805502982, 0, 15820);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(MutableState mutableState) {
            WebSitesSectionKt.WebSitesSection$lambda$5(mutableState, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebSitesSection$lambda$11$lambda$10$lambda$9(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebSitesSection$lambda$13$lambda$12(MutableState mutableState) {
        WebSitesSection$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$4, reason: invalid class name */
    /* JADX INFO: compiled from: WebSitesSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmAll$delegate;
        final /* synthetic */ MutableState<String> $notice$delegate;
        final /* synthetic */ WebSitesState $state;

        AnonymousClass4(WebSitesState webSitesState, MutableState<Boolean> mutableState, MutableState<String> mutableState2) {
            this.$state = webSitesState;
            this.$confirmAll$delegate = mutableState;
            this.$notice$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(WebSitesState webSitesState, MutableState mutableState, MutableState mutableState2) {
            WebSitesSectionKt.WebSitesSection$lambda$5(mutableState, false);
            webSitesState.getOnLogoutAll().invoke();
            WebSitesSectionKt.WebSitesSection$lambda$8(mutableState2, UiTextKt.tr(R.string.web_logged_out_all, new Object[0]));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-934048965, i, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous> (WebSitesSection.kt:108)");
            }
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composer.changedInstance(this.$state);
            final WebSitesState webSitesState = this.$state;
            final MutableState<Boolean> mutableState = this.$confirmAll$delegate;
            final MutableState<String> mutableState2 = this.$notice$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebSitesSectionKt.AnonymousClass4.invoke$lambda$1$lambda$0(webSitesState, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WebSitesSectionKt.INSTANCE.m6807getLambda$1806435080$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$5, reason: invalid class name */
    /* JADX INFO: compiled from: WebSitesSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmAll$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$confirmAll$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            WebSitesSectionKt.WebSitesSection$lambda$5(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1912911484, i, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous> (WebSitesSection.kt:112)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmAll$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebSitesSectionKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WebSitesSectionKt.INSTANCE.getLambda$1040525369$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebSitesSection$lambda$16$lambda$15$lambda$14(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String day(long j) {
        String str = new SimpleDateFormat(UiTextKt.tr(R.string.date_pattern_md_compact, new Object[0]), UiTextKt.uiLocale()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebSitesSection$lambda$2(MutableState<SiteEntry> mutableState, SiteEntry siteEntry) {
        mutableState.setValue(siteEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebSitesSection$lambda$8(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
