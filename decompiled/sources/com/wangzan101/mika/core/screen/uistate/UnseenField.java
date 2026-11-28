package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UnseenField.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fJ \u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0005J6\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ*\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000bJ\u0016\u0010\u001e\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0018\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/UnseenField;", "", "<init>", "()V", "NO_FOCUS", "", "POINT_NOT_TYPED", "typed", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "text", "before", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "after", "changed", "", "keyboardUp", "atPoint", "cleared", "r", "tapSwitched", "pkg", "LONG", "", "PROBE", "verify", "Lcom/wangzan101/mika/core/screen/uistate/Verification;", "outside", "lines", "box", "joined", "key", "s", "count", "hay", "needle", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnseenField {
    public static final UnseenField INSTANCE = new UnseenField();
    private static final int LONG = 16;
    private static final String NO_FOCUS = "no_focus";
    public static final String POINT_NOT_TYPED = "point_not_typed";
    private static final int PROBE = 6;

    private UnseenField() {
    }

    public static /* synthetic */ ActionResult typed$default(UnseenField unseenField, String str, List list, List list2, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 32) != 0) {
            z3 = false;
        }
        return unseenField.typed(str, list, list2, z, z2, z3);
    }

    public final ActionResult typed(String text, List<VisibleTextLine> before, List<VisibleTextLine> after, boolean changed, boolean keyboardUp, boolean atPoint) {
        Intrinsics.checkNotNullParameter(text, "text");
        Verification verificationVerify = verify(text, before, after, changed);
        if (verificationVerify == Verification.MISMATCH && atPoint) {
            return new ActionResult.Failed(POINT_NOT_TYPED, Feedback.INSTANCE.get("type.point_not_typed"));
        }
        return (verificationVerify != Verification.MISMATCH || keyboardUp) ? new ActionResult.Ok(Boolean.valueOf(changed), null, false, null, false, verificationVerify, Feedback.INSTANCE.get("type.unseen_pasted"), false, null, null, null, null, null, null, null, 32670, null) : new ActionResult.Failed("no_focus", Feedback.INSTANCE.get("type.unseen_not_focused"));
    }

    public static /* synthetic */ ActionResult cleared$default(UnseenField unseenField, ActionResult actionResult, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        return unseenField.cleared(actionResult, z, z2);
    }

    public final ActionResult cleared(ActionResult r, boolean keyboardUp, boolean atPoint) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (!(r instanceof ActionResult.Ok)) {
            return r;
        }
        ActionResult.Ok ok = (ActionResult.Ok) r;
        if (Intrinsics.areEqual((Object) ok.getChanged(), (Object) false) && atPoint) {
            return new ActionResult.Failed(POINT_NOT_TYPED, Feedback.INSTANCE.get("clear.point_not_cleared"));
        }
        return (!Intrinsics.areEqual((Object) ok.getChanged(), (Object) false) || keyboardUp) ? ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : Feedback.INSTANCE.get("clear.unseen_cleared"), (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : null, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null) : new ActionResult.Failed("no_focus", Feedback.INSTANCE.get("clear.unseen_not_focused"));
    }

    public final ActionResult tapSwitched(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return new ActionResult.Failed(POINT_NOT_TYPED, Feedback.INSTANCE.format("type.point_switched", TuplesKt.to("pkg", pkg)));
    }

    public final Verification verify(String typed, List<VisibleTextLine> before, List<VisibleTextLine> after, boolean changed) {
        String str;
        UnseenField unseenField;
        Intrinsics.checkNotNullParameter(typed, "typed");
        String strKey = key(typed);
        if (after != null && before != null && strKey.length() > 0) {
            List listListOf = strKey.length() <= 16 ? CollectionsKt.listOf(strKey) : CollectionsKt.listOf((Object[]) new String[]{StringsKt.take(strKey, 6), StringsKt.takeLast(strKey, 6)});
            String strJoined = joined(after);
            String strJoined2 = joined(before);
            List list = listListOf;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (it.hasNext()) {
                        str = (String) it.next();
                        unseenField = INSTANCE;
                    }
                } while (unseenField.count(strJoined, str) > unseenField.count(strJoined2, str));
            }
            return Verification.MATCH;
        }
        return (changed || after == null || before == null || !Intrinsics.areEqual(joined(after), joined(before))) ? Verification.UNKNOWN : Verification.MISMATCH;
    }

    public final List<VisibleTextLine> outside(List<VisibleTextLine> lines, List<Integer> box) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        if (box == null || box.size() != 4) {
            return lines;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : lines) {
            VisibleTextLine visibleTextLine = (VisibleTextLine) obj;
            if (visibleTextLine.getBounds().size() == 4) {
                int iIntValue = box.get(0).intValue();
                int iIntValue2 = box.get(2).intValue();
                int iIntValue3 = (visibleTextLine.getBounds().get(0).intValue() + visibleTextLine.getBounds().get(2).intValue()) / 2;
                if (iIntValue <= iIntValue3 && iIntValue3 <= iIntValue2) {
                    int iIntValue4 = box.get(1).intValue();
                    int iIntValue5 = box.get(3).intValue();
                    int iIntValue6 = (visibleTextLine.getBounds().get(1).intValue() + visibleTextLine.getBounds().get(3).intValue()) / 2;
                    if (iIntValue4 > iIntValue6 || iIntValue6 > iIntValue5) {
                    }
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    private final String joined(List<VisibleTextLine> lines) {
        return CollectionsKt.joinToString$default(CollectionsKt.sortedWith(lines, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.UnseenField$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UnseenField.joined$lambda$3((VisibleTextLine) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.UnseenField$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UnseenField.joined$lambda$5((VisibleTextLine) obj);
            }
        })), "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.UnseenField$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UnseenField.joined$lambda$6((VisibleTextLine) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable joined$lambda$3(VisibleTextLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<Integer> bounds = it.getBounds();
        return 1 < bounds.size() ? bounds.get(1) : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable joined$lambda$5(VisibleTextLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<Integer> bounds = it.getBounds();
        return bounds.size() > 0 ? bounds.get(0) : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence joined$lambda$6(VisibleTextLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.key(it.getText());
    }

    private final String key(String s) throws IOException {
        String lowerCase = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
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

    private final int count(String hay, String needle) {
        String str = hay;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, needle, 0, false, 6, (Object) null);
        int i = 0;
        while (iIndexOf$default >= 0) {
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, needle, iIndexOf$default + needle.length(), false, 4, (Object) null);
            i++;
        }
        return i;
    }
}
