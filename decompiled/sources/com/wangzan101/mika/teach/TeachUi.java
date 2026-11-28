package com.wangzan101.mika.teach;

import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.teach.TeachSession;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J_\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/teach/TeachUi;", "", "session", "Lcom/wangzan101/mika/core/learn/teach/TeachSession;", HistoryRead.NOTICE, "Lcom/wangzan101/mika/teach/TeachNotice;", "hint", "", "draft", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "folded", "", "basic", "", "acceptedName", "<init>", "(Lcom/wangzan101/mika/core/learn/teach/TeachSession;Lcom/wangzan101/mika/teach/TeachNotice;Ljava/lang/String;Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;Ljava/util/List;ZLjava/lang/String;)V", "getSession", "()Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "getNotice", "()Lcom/wangzan101/mika/teach/TeachNotice;", "getHint", "()Ljava/lang/String;", "getDraft", "()Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "getFolded", "()Ljava/util/List;", "getBasic", "()Z", "getAcceptedName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TeachUi {
    public static final int $stable = 8;
    private final String acceptedName;
    private final boolean basic;
    private final PersonalSkill draft;
    private final List<String> folded;
    private final String hint;
    private final TeachNotice notice;
    private final TeachSession session;

    public TeachUi() {
        this(null, null, null, null, null, false, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TeachUi copy$default(TeachUi teachUi, TeachSession teachSession, TeachNotice teachNotice, String str, PersonalSkill personalSkill, List list, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            teachSession = teachUi.session;
        }
        if ((i & 2) != 0) {
            teachNotice = teachUi.notice;
        }
        TeachNotice teachNotice2 = teachNotice;
        if ((i & 4) != 0) {
            str = teachUi.hint;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            personalSkill = teachUi.draft;
        }
        PersonalSkill personalSkill2 = personalSkill;
        if ((i & 16) != 0) {
            list = teachUi.folded;
        }
        List list2 = list;
        if ((i & 32) != 0) {
            z = teachUi.basic;
        }
        boolean z2 = z;
        if ((i & 64) != 0) {
            str2 = teachUi.acceptedName;
        }
        return teachUi.copy(teachSession, teachNotice2, str3, personalSkill2, list2, z2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TeachSession getSession() {
        return this.session;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TeachNotice getNotice() {
        return this.notice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHint() {
        return this.hint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PersonalSkill getDraft() {
        return this.draft;
    }

    public final List<String> component5() {
        return this.folded;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getBasic() {
        return this.basic;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAcceptedName() {
        return this.acceptedName;
    }

    public final TeachUi copy(TeachSession session, TeachNotice notice, String hint, PersonalSkill draft, List<String> folded, boolean basic, String acceptedName) {
        Intrinsics.checkNotNullParameter(folded, "folded");
        return new TeachUi(session, notice, hint, draft, folded, basic, acceptedName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeachUi)) {
            return false;
        }
        TeachUi teachUi = (TeachUi) other;
        return Intrinsics.areEqual(this.session, teachUi.session) && this.notice == teachUi.notice && Intrinsics.areEqual(this.hint, teachUi.hint) && Intrinsics.areEqual(this.draft, teachUi.draft) && Intrinsics.areEqual(this.folded, teachUi.folded) && this.basic == teachUi.basic && Intrinsics.areEqual(this.acceptedName, teachUi.acceptedName);
    }

    public int hashCode() {
        TeachSession teachSession = this.session;
        int iHashCode = (teachSession == null ? 0 : teachSession.hashCode()) * 31;
        TeachNotice teachNotice = this.notice;
        int iHashCode2 = (iHashCode + (teachNotice == null ? 0 : teachNotice.hashCode())) * 31;
        String str = this.hint;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        PersonalSkill personalSkill = this.draft;
        int iHashCode4 = (((((iHashCode3 + (personalSkill == null ? 0 : personalSkill.hashCode())) * 31) + this.folded.hashCode()) * 31) + Boolean.hashCode(this.basic)) * 31;
        String str2 = this.acceptedName;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TeachUi(session=" + this.session + ", notice=" + this.notice + ", hint=" + this.hint + ", draft=" + this.draft + ", folded=" + this.folded + ", basic=" + this.basic + ", acceptedName=" + this.acceptedName + ")";
    }

    public TeachUi(TeachSession teachSession, TeachNotice teachNotice, String str, PersonalSkill personalSkill, List<String> folded, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(folded, "folded");
        this.session = teachSession;
        this.notice = teachNotice;
        this.hint = str;
        this.draft = personalSkill;
        this.folded = folded;
        this.basic = z;
        this.acceptedName = str2;
    }

    public final TeachSession getSession() {
        return this.session;
    }

    public final TeachNotice getNotice() {
        return this.notice;
    }

    public final String getHint() {
        return this.hint;
    }

    public final PersonalSkill getDraft() {
        return this.draft;
    }

    public /* synthetic */ TeachUi(TeachSession teachSession, TeachNotice teachNotice, String str, PersonalSkill personalSkill, List list, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : teachSession, (i & 2) != 0 ? null : teachNotice, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : personalSkill, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : str2);
    }

    public final List<String> getFolded() {
        return this.folded;
    }

    public final boolean getBasic() {
        return this.basic;
    }

    public final String getAcceptedName() {
        return this.acceptedName;
    }
}
