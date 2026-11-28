package com.wangzan101.mika.about.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.about.CheckStatus;
import com.wangzan101.mika.about.MikaLinks;
import com.wangzan101.mika.about.UpdateState;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AboutCopy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bh\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001wB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010e\u001a\u00020\u00052\u0006\u0010f\u001a\u00020\u0005J\u000e\u0010g\u001a\u00020\u00052\u0006\u0010h\u001a\u00020\u0005J\u000e\u0010i\u001a\u00020\u00052\u0006\u0010e\u001a\u00020\u0005J\u000e\u0010j\u001a\u00020\u00052\u0006\u0010e\u001a\u00020\u0005J \u0010k\u001a\u00020\u00052\u0006\u0010l\u001a\u00020\u00052\u0006\u0010m\u001a\u00020n2\b\u0010o\u001a\u0004\u0018\u00010\u0005J\u000e\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020sJ\u0018\u0010t\u001a\u00020q2\b\u0010u\u001a\u0004\u0018\u00010\u00052\u0006\u0010f\u001a\u00020\u0005J\u000e\u0010v\u001a\u00020n2\u0006\u0010r\u001a\u00020sR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0011\u0010\r\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0011\u0010\u0011\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007R\u0011\u0010\u0013\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0011\u0010\u0015\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0007R\u0011\u0010\u0017\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0007R\u0011\u0010\u0019\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0007R\u0011\u0010\u001b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0007R\u0011\u0010\u001d\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0007R\u0011\u0010\u001f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b \u0010\u0007R\u0011\u0010!\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0007R\u0011\u0010#\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010\u0007R\u0011\u0010%\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010\u0007R\u0011\u0010'\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b(\u0010\u0007R\u0011\u0010)\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b*\u0010\u0007R\u0011\u0010+\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b,\u0010\u0007R\u0011\u0010-\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b.\u0010\u0007R\u0011\u0010/\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b0\u0010\u0007R\u0011\u00101\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b2\u0010\u0007R\u0011\u00103\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b4\u0010\u0007R\u0011\u00105\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b6\u0010\u0007R\u0011\u00107\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b8\u0010\u0007R\u0011\u00109\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b:\u0010\u0007R\u0011\u0010;\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b<\u0010\u0007R\u0011\u0010=\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b>\u0010\u0007R\u0011\u0010?\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b@\u0010\u0007R\u0011\u0010A\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bB\u0010\u0007R\u0011\u0010C\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bD\u0010\u0007R\u0011\u0010E\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bF\u0010\u0007R\u0011\u0010G\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bH\u0010\u0007R\u0011\u0010I\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bJ\u0010\u0007R\u0011\u0010K\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bL\u0010\u0007R\u0011\u0010M\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bN\u0010\u0007R\u0011\u0010O\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bP\u0010\u0007R\u0011\u0010Q\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bR\u0010\u0007R\u0011\u0010S\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bT\u0010\u0007R\u0011\u0010U\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bV\u0010\u0007R\u0011\u0010W\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bX\u0010\u0007R\u0011\u0010Y\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bZ\u0010\u0007R\u0011\u0010[\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\\\u0010\u0007R\u0011\u0010]\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b^\u0010\u0007R\u0011\u0010_\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b`\u0010\u0007R\u0011\u0010a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bb\u0010\u0007R\u0011\u0010c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bd\u0010\u0007¨\u0006x"}, d2 = {"Lcom/wangzan101/mika/about/ui/AboutCopy;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", "TAGLINE", "getTAGLINE", "BETA", "CHECK", "getCHECK", "CHECK_SUB", "getCHECK_SUB", "CHECK_SUB_NEW", "getCHECK_SUB_NEW", "UP_TO_DATE", "getUP_TO_DATE", "UP_TO_DATE_TOAST", "getUP_TO_DATE_TOAST", "OFFLINE", "getOFFLINE", "OFFLINE_TOAST", "getOFFLINE_TOAST", "CHANGELOG", "getCHANGELOG", "CHANGELOG_SUB", "getCHANGELOG_SUB", "CHANGELOG_EMPTY", "getCHANGELOG_EMPTY", "CHANGELOG_ALL", "getCHANGELOG_ALL", "FEEDBACK", "getFEEDBACK", "FEEDBACK_SUB", "getFEEDBACK_SUB", "FEEDBACK_SHEET_SUB", "getFEEDBACK_SHEET_SUB", "FEEDBACK_GITHUB", "getFEEDBACK_GITHUB", "FEEDBACK_GITHUB_SUB", "getFEEDBACK_GITHUB_SUB", "GROUP", "getGROUP", "GROUP_SUB", "getGROUP_SUB", "GROUP_SHEET_TITLE", "getGROUP_SHEET_TITLE", "GROUP_SHEET_SUB", "getGROUP_SHEET_SUB", "GROUP_HINT", "getGROUP_HINT", "SAVE_QR", "getSAVE_QR", "QR_SAVED", "getQR_SAVED", "QR_SAVE_FAILED", "getQR_SAVE_FAILED", "FOLLOW", "getFOLLOW", "FOLLOW_SUB", "getFOLLOW_SUB", "DIAGNOSTICS", "getDIAGNOSTICS", "DIAGNOSTICS_SUB", "getDIAGNOSTICS_SUB", "DIAGNOSTICS_TITLE", "getDIAGNOSTICS_TITLE", "DIAGNOSTICS_NOTE", "getDIAGNOSTICS_NOTE", "DIAGNOSTICS_COPY", "getDIAGNOSTICS_COPY", "DIAGNOSTICS_SHARE", "getDIAGNOSTICS_SHARE", "DIAGNOSTICS_COPIED", "getDIAGNOSTICS_COPIED", "DIAGNOSTICS_LOADING", "getDIAGNOSTICS_LOADING", "REPO", "getREPO", "REPO_SUB", "getREPO_SUB", "GUIDE", "getGUIDE", "GUIDE_SUB", "getGUIDE_SUB", "DATA_NOTE", "getDATA_NOTE", "LICENSE_LINK", "getLICENSE_LINK", "AUTHOR", "getAUTHOR", "LICENSE_TITLE", "getLICENSE_TITLE", "UPDATE_DOWNLOAD", "getUPDATE_DOWNLOAD", "UPDATE_LATER", "getUPDATE_LATER", "NO_BROWSER", "getNO_BROWSER", "version", "versionName", "buildLabel", "build", "available", "updateTitle", "updateSub", "current", "beta", "", "date", "checkValue", "Lcom/wangzan101/mika/about/ui/AboutCopy$CheckValue;", "s", "Lcom/wangzan101/mika/about/UpdateState;", "settingsValue", "updateVersion", "drawerDot", "CheckValue", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AboutCopy {
    public static final int $stable = 0;
    public static final String BETA = "Beta";
    public static final AboutCopy INSTANCE = new AboutCopy();

    private AboutCopy() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.settings_about, new Object[0]);
    }

    public final String getTAGLINE() {
        return UiTextKt.tr(R.string.about_tagline, new Object[0]);
    }

    public final String getCHECK() {
        return UiTextKt.tr(R.string.about_check, new Object[0]);
    }

    public final String getCHECK_SUB() {
        return UiTextKt.tr(R.string.about_check_sub, new Object[0]);
    }

    public final String getCHECK_SUB_NEW() {
        return UiTextKt.tr(R.string.about_check_sub_new, new Object[0]);
    }

    public final String getUP_TO_DATE() {
        return UiTextKt.tr(R.string.about_up_to_date, new Object[0]);
    }

    public final String getUP_TO_DATE_TOAST() {
        return UiTextKt.tr(R.string.about_up_to_date_toast, new Object[0]);
    }

    public final String getOFFLINE() {
        return UiTextKt.tr(R.string.about_offline, new Object[0]);
    }

    public final String getOFFLINE_TOAST() {
        return UiTextKt.tr(R.string.about_offline_toast, new Object[0]);
    }

    public final String getCHANGELOG() {
        return UiTextKt.tr(R.string.about_changelog, new Object[0]);
    }

    public final String getCHANGELOG_SUB() {
        return UiTextKt.tr(R.string.about_changelog_sub, new Object[0]);
    }

    public final String getCHANGELOG_EMPTY() {
        return UiTextKt.tr(R.string.about_changelog_empty, new Object[0]);
    }

    public final String getCHANGELOG_ALL() {
        return UiTextKt.tr(R.string.about_changelog_all, new Object[0]);
    }

    public final String getFEEDBACK() {
        return UiTextKt.tr(R.string.about_feedback, new Object[0]);
    }

    public final String getFEEDBACK_SUB() {
        return UiTextKt.tr(R.string.about_feedback_sub, new Object[0]);
    }

    public final String getFEEDBACK_SHEET_SUB() {
        return UiTextKt.tr(R.string.about_feedback_sheet_sub, new Object[0]);
    }

    public final String getFEEDBACK_GITHUB() {
        return UiTextKt.tr(R.string.about_feedback_github, new Object[0]);
    }

    public final String getFEEDBACK_GITHUB_SUB() {
        return UiTextKt.tr(R.string.about_feedback_github_sub, new Object[0]);
    }

    public final String getGROUP() {
        return UiTextKt.tr(R.string.about_group, new Object[0]);
    }

    public final String getGROUP_SUB() {
        return UiTextKt.tr(R.string.about_group_sub, new Object[0]);
    }

    public final String getGROUP_SHEET_TITLE() {
        return UiTextKt.tr(R.string.about_group_sheet_title, new Object[0]);
    }

    public final String getGROUP_SHEET_SUB() {
        return UiTextKt.tr(R.string.about_group_sheet_sub, new Object[0]);
    }

    public final String getGROUP_HINT() {
        return UiTextKt.tr(R.string.about_group_hint, new Object[0]);
    }

    public final String getSAVE_QR() {
        return UiTextKt.tr(R.string.about_save_qr, new Object[0]);
    }

    public final String getQR_SAVED() {
        return UiTextKt.tr(R.string.about_qr_saved, new Object[0]);
    }

    public final String getQR_SAVE_FAILED() {
        return UiTextKt.tr(R.string.about_qr_save_failed, new Object[0]);
    }

    public final String getFOLLOW() {
        return UiTextKt.tr(R.string.about_follow, new Object[0]);
    }

    public final String getFOLLOW_SUB() {
        return UiTextKt.tr(R.string.about_follow_sub, MikaLinks.X_HANDLE);
    }

    public final String getDIAGNOSTICS() {
        return UiTextKt.tr(R.string.diagnostics_copy, new Object[0]);
    }

    public final String getDIAGNOSTICS_SUB() {
        return UiTextKt.tr(R.string.diagnostics_copy_sub, new Object[0]);
    }

    public final String getDIAGNOSTICS_TITLE() {
        return UiTextKt.tr(R.string.diagnostics_title, new Object[0]);
    }

    public final String getDIAGNOSTICS_NOTE() {
        return UiTextKt.tr(R.string.diagnostics_note, new Object[0]);
    }

    public final String getDIAGNOSTICS_COPY() {
        return UiTextKt.tr(R.string.diagnostics_copy_button, new Object[0]);
    }

    public final String getDIAGNOSTICS_SHARE() {
        return UiTextKt.tr(R.string.diagnostics_share, new Object[0]);
    }

    public final String getDIAGNOSTICS_COPIED() {
        return UiTextKt.tr(R.string.diagnostics_copied, new Object[0]);
    }

    public final String getDIAGNOSTICS_LOADING() {
        return UiTextKt.tr(R.string.diagnostics_loading, new Object[0]);
    }

    public final String getREPO() {
        return UiTextKt.tr(R.string.about_repo, new Object[0]);
    }

    public final String getREPO_SUB() {
        return UiTextKt.tr(R.string.about_repo_sub, MikaLinks.REPO_LABEL);
    }

    public final String getGUIDE() {
        return UiTextKt.tr(R.string.about_guide, new Object[0]);
    }

    public final String getGUIDE_SUB() {
        return UiTextKt.tr(R.string.about_guide_sub, new Object[0]);
    }

    public final String getDATA_NOTE() {
        return UiTextKt.tr(R.string.about_data_note, new Object[0]);
    }

    public final String getLICENSE_LINK() {
        return UiTextKt.tr(R.string.about_license_link, new Object[0]);
    }

    public final String getAUTHOR() {
        return UiTextKt.tr(R.string.about_author, new Object[0]);
    }

    public final String getLICENSE_TITLE() {
        return UiTextKt.tr(R.string.about_license_title, new Object[0]);
    }

    public final String getUPDATE_DOWNLOAD() {
        return UiTextKt.tr(R.string.about_update_download, new Object[0]);
    }

    public final String getUPDATE_LATER() {
        return UiTextKt.tr(R.string.about_update_later, new Object[0]);
    }

    public final String getNO_BROWSER() {
        return UiTextKt.tr(R.string.about_no_browser, new Object[0]);
    }

    public final String version(String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        return UiTextKt.tr(R.string.about_version, versionName);
    }

    public final String buildLabel(String build) {
        Intrinsics.checkNotNullParameter(build, "build");
        return UiTextKt.tr(R.string.about_build, build);
    }

    public final String available(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return UiTextKt.tr(R.string.about_available, version);
    }

    public final String updateTitle(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return UiTextKt.tr(R.string.about_update_title, version);
    }

    public final String updateSub(String current, boolean beta, String date) {
        String strTr;
        Intrinsics.checkNotNullParameter(current, "current");
        String str = "";
        String strTr2 = UiTextKt.tr(R.string.about_current, current + (beta ? " Beta" : ""));
        if (date != null && (strTr = UiTextKt.tr(R.string.about_released_on, date)) != null) {
            str = strTr;
        }
        return strTr2 + str;
    }

    /* JADX INFO: compiled from: AboutCopy.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/about/ui/AboutCopy$CheckValue;", "", "text", "", "dot", "", "spinner", "highlight", "<init>", "(Ljava/lang/String;ZZZ)V", "getText", "()Ljava/lang/String;", "getDot", "()Z", "getSpinner", "getHighlight", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CheckValue {
        public static final int $stable = 0;
        private final boolean dot;
        private final boolean highlight;
        private final boolean spinner;
        private final String text;

        public static /* synthetic */ CheckValue copy$default(CheckValue checkValue, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = checkValue.text;
            }
            if ((i & 2) != 0) {
                z = checkValue.dot;
            }
            if ((i & 4) != 0) {
                z2 = checkValue.spinner;
            }
            if ((i & 8) != 0) {
                z3 = checkValue.highlight;
            }
            return checkValue.copy(str, z, z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getDot() {
            return this.dot;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getSpinner() {
            return this.spinner;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getHighlight() {
            return this.highlight;
        }

        public final CheckValue copy(String text, boolean dot, boolean spinner, boolean highlight) {
            return new CheckValue(text, dot, spinner, highlight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckValue)) {
                return false;
            }
            CheckValue checkValue = (CheckValue) other;
            return Intrinsics.areEqual(this.text, checkValue.text) && this.dot == checkValue.dot && this.spinner == checkValue.spinner && this.highlight == checkValue.highlight;
        }

        public int hashCode() {
            String str = this.text;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.dot)) * 31) + Boolean.hashCode(this.spinner)) * 31) + Boolean.hashCode(this.highlight);
        }

        public String toString() {
            return "CheckValue(text=" + this.text + ", dot=" + this.dot + ", spinner=" + this.spinner + ", highlight=" + this.highlight + ")";
        }

        public CheckValue(String str, boolean z, boolean z2, boolean z3) {
            this.text = str;
            this.dot = z;
            this.spinner = z2;
            this.highlight = z3;
        }

        public /* synthetic */ CheckValue(String str, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
        }

        public final boolean getDot() {
            return this.dot;
        }

        public final boolean getHighlight() {
            return this.highlight;
        }

        public final boolean getSpinner() {
            return this.spinner;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final CheckValue checkValue(UpdateState s) {
        CheckValue checkValue;
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getStatus() == CheckStatus.Checking) {
            return new CheckValue(null, false, true, false, 10, null);
        }
        if (s.getUpdate() != null) {
            return new CheckValue(available(s.getUpdate().getVersion()), true, false, true, 4, null);
        }
        if (s.getStatus() == CheckStatus.Failed) {
            checkValue = new CheckValue(getOFFLINE(), false, false, false, 14, null);
        } else {
            if (s.getLatest() == null) {
                return new CheckValue(null, false, false, false, 14, null);
            }
            checkValue = new CheckValue(getUP_TO_DATE(), false, false, false, 14, null);
        }
        return checkValue;
    }

    public final CheckValue settingsValue(String updateVersion, String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        if (updateVersion != null) {
            return new CheckValue(available(updateVersion), true, false, true, 4, null);
        }
        if (versionName.length() <= 0) {
            versionName = null;
        }
        return new CheckValue(versionName, false, false, false, 14, null);
    }

    public final boolean drawerDot(UpdateState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getHasUpdate();
    }
}
