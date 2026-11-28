package com.wangzan101.mika.core.safety.gate;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.core.action.ConfirmChoice;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.Hant;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.tool.Verb;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfirmationGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 J2\u00020\u0001:\u0002IJB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\fJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016J<\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0!J\u0016\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u001eH\u0002J\u001e\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0!H\u0002J\u0010\u0010.\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u000100J\u0006\u00101\u001a\u00020\u0012J\u0018\u00102\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001eH\u0002J\"\u00103\u001a\u00020\u00142\u0006\u00104\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u00105\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001eH\u0002J\"\u00106\u001a\u00020\u00142\b\u00107\u001a\u0004\u0018\u00010\f2\u0006\u0010%\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\fH\u0002J \u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020<2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0!H\u0002J\u0010\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\fH\u0002J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020:0!2\u0006\u0010A\u001a\u00020\fH\u0002J\u0010\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020<H\u0002J\u0010\u0010D\u001a\u00020\u00162\u0006\u0010C\u001a\u00020<H\u0002J\u0018\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020<H\u0002J\u0010\u0010H\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010(\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0013\u0010+\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006K"}, d2 = {"Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;", "", "<init>", "()V", "pending", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", "grant", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate$Grant;", "declined", "", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/safety/gate/IrrevAction;", "", "declare", "Lcom/wangzan101/mika/core/safety/gate/DeclareResult;", "req", "foregroundApp", "decide", "", "approved", "", "step", "", "choice", "Lcom/wangzan101/mika/core/action/ConfirmChoice;", "permits", "Lcom/wangzan101/mika/core/safety/gate/Permit;", "hit", "Lcom/wangzan101/mika/core/safety/gate/Irreversible;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "typing", "seen", "", "permitsExactly", "ask", "textless", "s", "seenShows", "r", "hasGrant", "getHasGrant", "()Z", "granted", "getGranted", "()Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", "noteWrite", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "reset", "targetShown", "contentMatches", "content", "amountBinds", "amountShown", "amount", "button", "totalOf", "Ljava/math/BigDecimal;", "label", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "shown", "currencyFree", "t", "amounts", "name", "top", "e", "centerY", "inside", "c", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "norm", "Grant", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfirmationGate {
    private static final int DISCOUNT_WINDOW = 4;
    public static final int MATCH_CHARS = 20;
    public static final int MAX_STEPS = 3;
    public static final int TITLE_BAND = 150;
    private final Set<Pair<IrrevAction, String>> declined = new LinkedHashSet();
    private Grant grant;
    private ConfirmationRequest pending;
    private static final Regex NUMBER = new Regex("\\d+(\\.\\d+)?");
    private static final Regex CURRENCY = new Regex("[¥￥$＄]\\s*(\\d+(?:\\.\\d+)?)|(\\d+(?:\\.\\d+)?)\\s*元");
    private static final Regex THOUSANDS = new Regex("(?<=\\d),(?=\\d{3}(?!\\d))");
    private static final List<String> TOTAL_LABELS = IrreversibleDetector.INSTANCE.getTOTAL_LABELS();
    private static final List<String> DISCOUNTS = CollectionsKt.listOf((Object[]) new String[]{"优惠", "减", "抵扣", "运费", "券", "红包", "已省"});
    private static final Set<Verb> KEEPS_GRANT = SetsKt.setOf((Object[]) new Verb[]{Verb.TypeText, Verb.ClearText});

    /* JADX INFO: compiled from: ConfirmationGate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IrrevAction.values().length];
            try {
                iArr[IrrevAction.order.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IrrevAction.pay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IrrevAction.other.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IrrevAction.send.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IrrevAction.submit.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IrrevAction.delete.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: ConfirmationGate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate$Grant;", "", "request", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", "step", "", "<init>", "(Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;I)V", "getRequest", "()Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", "getStep", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Grant {
        private final ConfirmationRequest request;
        private final int step;

        public Grant(ConfirmationRequest request, int i) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.request = request;
            this.step = i;
        }

        public final ConfirmationRequest getRequest() {
            return this.request;
        }

        public final int getStep() {
            return this.step;
        }
    }

    public final synchronized DeclareResult declare(ConfirmationRequest req, String foregroundApp) {
        Intrinsics.checkNotNullParameter(req, "req");
        if (req.getAction() == IrrevAction.pay) {
            return DeclareResult.Unsupported.INSTANCE;
        }
        if (this.declined.contains(TuplesKt.to(req.getAction(), req.getApp()))) {
            return DeclareResult.Declined.INSTANCE;
        }
        if (foregroundApp != null && Intrinsics.areEqual(foregroundApp, req.getApp())) {
            this.pending = req;
            return DeclareResult.Pending.INSTANCE;
        }
        return DeclareResult.Mismatch.INSTANCE;
    }

    public static /* synthetic */ void decide$default(ConfirmationGate confirmationGate, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        confirmationGate.decide(z, i);
    }

    public final void decide(boolean approved, int step) {
        decide(approved ? ConfirmChoice.Once : ConfirmChoice.Deny, step);
    }

    public final synchronized void decide(ConfirmChoice choice, int step) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        ConfirmationRequest confirmationRequest = this.pending;
        if (confirmationRequest == null) {
            return;
        }
        this.pending = null;
        if (!choice.getApproved()) {
            this.declined.add(TuplesKt.to(confirmationRequest.getAction(), confirmationRequest.getApp()));
        } else {
            this.grant = new Grant(confirmationRequest, step);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Permit permits$default(ConfirmationGate confirmationGate, Irreversible irreversible, ScreenSnapshot screenSnapshot, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i2 & 16) != 0) {
            list = CollectionsKt.emptyList();
        }
        return confirmationGate.permits(irreversible, screenSnapshot, i, str2, list);
    }

    public final synchronized Permit permits(Irreversible hit, ScreenSnapshot screen, int step, String typing, List<String> seen) {
        String packageName;
        String str;
        Intrinsics.checkNotNullParameter(hit, "hit");
        Intrinsics.checkNotNullParameter(seen, "seen");
        Grant grant = this.grant;
        if (grant == null) {
            return Permit.NoGrant.INSTANCE;
        }
        this.grant = null;
        ConfirmationRequest request = grant.getRequest();
        if (hit.getAction() == IrrevAction.pay) {
            str = "payment is never approved here";
        } else if (step - grant.getStep() > 3) {
            str = "the approval expired (3 steps)";
        } else if (hit.getAction() != request.getAction()) {
            str = "approved " + request.getAction().name() + " but this step is " + hit.getAction().name();
        } else {
            if ((screen != null ? screen.getPackageName() : null) == null || !Intrinsics.areEqual(screen.getPackageName(), request.getApp())) {
                String app = request.getApp();
                if (screen == null || (packageName = screen.getPackageName()) == null) {
                    packageName = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                str = "approved in " + app + " but the screen shows " + packageName;
            } else if (!targetShown(request, screen) && (!textless(screen) || !seenShows(request, seen))) {
                str = "the target \"" + request.getTarget() + "\" is not shown " + (request.getAction() == IrrevAction.send ? "in the title area" : "on the screen");
            } else if (request.getAction() == IrrevAction.send && !contentMatches(request.getContent(), screen, typing) && (!textless(screen) || !seenShows(request, seen))) {
                str = "the text to send is not exactly what was approved";
            } else {
                if (!amountBinds(hit, screen) || amountShown(request.getAmount(), screen, hit.getMatched())) {
                    return Permit.Allowed.INSTANCE;
                }
                String amount = request.getAmount();
                if (amount == null) {
                    amount = "(none)";
                }
                str = "the approved amount " + amount + " is not on the screen";
            }
        }
        return new Permit.Mismatch(str);
    }

    public final synchronized Permit permitsExactly(ConfirmationRequest ask, int step) {
        Permit.Allowed mismatch;
        Intrinsics.checkNotNullParameter(ask, "ask");
        Grant grant = this.grant;
        if (grant == null) {
            return Permit.NoGrant.INSTANCE;
        }
        this.grant = null;
        if (step - grant.getStep() > 3) {
            mismatch = new Permit.Mismatch("the approval expired (3 steps)");
        } else {
            mismatch = !Intrinsics.areEqual(grant.getRequest(), ask) ? new Permit.Mismatch("approved a different action than this one") : Permit.Allowed.INSTANCE;
        }
        return mismatch;
    }

    private final boolean textless(ScreenSnapshot s) {
        List<UiElement> elements = s.getElements();
        if ((elements instanceof Collection) && elements.isEmpty()) {
            return true;
        }
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            if (!StringsKt.isBlank(((UiElement) it.next()).getName())) {
                return false;
            }
        }
        return true;
    }

    private final boolean seenShows(ConfirmationRequest r, List<String> seen) {
        String strTake = StringsKt.take(norm(r.getTarget()), 20);
        if (strTake.length() < 2) {
            return false;
        }
        List<String> list = seen;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) norm((String) it.next()), (CharSequence) strTake, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean getHasGrant() {
        return this.grant != null;
    }

    public final synchronized ConfirmationRequest getGranted() {
        Grant grant;
        grant = this.grant;
        return grant != null ? grant.getRequest() : null;
    }

    public final synchronized void noteWrite(Verb verb) {
        if (!CollectionsKt.contains(KEEPS_GRANT, verb)) {
            this.grant = null;
        }
    }

    public final synchronized void reset() {
        this.pending = null;
        this.grant = null;
        this.declined.clear();
    }

    private final boolean targetShown(ConfirmationRequest r, ScreenSnapshot s) {
        String strTake = StringsKt.take(norm(r.getTarget()), 20);
        if (strTake.length() < 2) {
            return false;
        }
        List<UiElement> elements = s.getElements();
        if ((elements instanceof Collection) && elements.isEmpty()) {
            return false;
        }
        for (UiElement uiElement : elements) {
            if (!uiElement.getEditable() && StringsKt.contains$default((CharSequence) norm(uiElement.getName()), (CharSequence) strTake, false, 2, (Object) null) && (r.getAction() != IrrevAction.send || (uiElement.getBounds().size() == 4 && uiElement.getBounds().get(1).intValue() <= 150))) {
                return true;
            }
        }
        return false;
    }

    private final boolean contentMatches(String content, ScreenSnapshot s, String typing) throws IOException {
        boolean zEndsWith$default = StringsKt.endsWith$default(content, "…", false, 2, (Object) null);
        String strNorm = norm(StringsKt.removeSuffix(content, (CharSequence) "…"));
        if (typing != null) {
            return contentMatches$same(this, zEndsWith$default, strNorm, typing);
        }
        List<UiElement> elements = s.getElements();
        if ((elements instanceof Collection) && elements.isEmpty()) {
            return false;
        }
        for (UiElement uiElement : elements) {
            if (uiElement.getEditable() && !uiElement.getHint() && contentMatches$same(this, zEndsWith$default, strNorm, uiElement.getName())) {
                return true;
            }
        }
        return false;
    }

    private static final boolean contentMatches$same(ConfirmationGate confirmationGate, boolean z, String str, String str2) throws IOException {
        String strNorm = confirmationGate.norm(str2);
        return z ? StringsKt.startsWith$default(strNorm, str, false, 2, (Object) null) : Intrinsics.areEqual(strNorm, str);
    }

    private final boolean amountBinds(Irreversible hit, ScreenSnapshot s) {
        switch (WhenMappings.$EnumSwitchMapping$0[hit.getAction().ordinal()]) {
            case 1:
            case 2:
            case 3:
                return true;
            case 4:
                return false;
            case 5:
            case 6:
                return IrreversibleDetector.INSTANCE.hasPayableAmount(s);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean amountShown(String amount, ScreenSnapshot s, String button) {
        String strCurrencyFree;
        BigDecimal bigDecimalOrNull;
        Object next;
        if (amount != null && (strCurrencyFree = currencyFree(amount)) != null) {
            Object next2 = null;
            MatchResult matchResultFind$default = Regex.find$default(NUMBER, strCurrencyFree, 0, 2, null);
            String value = matchResultFind$default != null ? matchResultFind$default.getValue() : null;
            if (value != null && (bigDecimalOrNull = StringsKt.toBigDecimalOrNull(value)) != null) {
                List<UiElement> elements = s.getElements();
                ArrayList arrayList = new ArrayList();
                for (Object obj : elements) {
                    UiElement uiElement = (UiElement) obj;
                    if (!uiElement.getEditable() && !uiElement.getHint()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                List<UiElement> elements2 = s.getElements();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : elements2) {
                    if (((UiElement) obj2).getScrollable()) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                ArrayList arrayList5 = arrayList2;
                ArrayList arrayList6 = new ArrayList();
                for (Object obj3 : arrayList5) {
                    UiElement uiElement2 = (UiElement) obj3;
                    List<String> list = TOTAL_LABELS;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.contains$default((CharSequence) Hant.INSTANCE.fold(uiElement2.getName()), (CharSequence) it.next(), false, 2, (Object) null)) {
                                arrayList6.add(obj3);
                                break;
                            }
                        }
                    }
                }
                ArrayList arrayList7 = arrayList6;
                if (arrayList7.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj4 : arrayList5) {
                        if (amountShown$outside(arrayList4, this, (UiElement) obj4)) {
                            arrayList8.add(obj4);
                        }
                    }
                    ArrayList arrayList9 = new ArrayList();
                    Iterator it2 = arrayList8.iterator();
                    while (it2.hasNext()) {
                        CollectionsKt.addAll(arrayList9, amounts(((UiElement) it2.next()).getName()));
                    }
                    BigDecimal bigDecimal = (BigDecimal) CollectionsKt.maxOrNull((Iterable) arrayList9);
                    if (bigDecimal == null) {
                        return false;
                    }
                    return amountShown$same$7(bigDecimalOrNull, bigDecimal);
                }
                ArrayList<UiElement> arrayList10 = arrayList7;
                ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList10, 10));
                for (UiElement uiElement3 : arrayList10) {
                    arrayList11.add(TuplesKt.to(uiElement3, totalOf(uiElement3, arrayList2)));
                }
                ArrayList arrayList12 = arrayList11;
                if (!(arrayList12 instanceof Collection) || !arrayList12.isEmpty()) {
                    Iterator it3 = arrayList12.iterator();
                    while (it3.hasNext()) {
                        if (((Pair) it3.next()).getSecond() == null) {
                            return false;
                        }
                    }
                }
                ArrayList arrayList13 = new ArrayList();
                for (Object obj5 : arrayList12) {
                    if (amountShown$outside(arrayList4, this, (UiElement) ((Pair) obj5).getFirst())) {
                        arrayList13.add(obj5);
                    }
                }
                ArrayList arrayList14 = arrayList13;
                if (!arrayList14.isEmpty()) {
                    ArrayList arrayList15 = arrayList14;
                    if (!(arrayList15 instanceof Collection) || !arrayList15.isEmpty()) {
                        Iterator it4 = arrayList15.iterator();
                        while (it4.hasNext()) {
                            Object second = ((Pair) it4.next()).getSecond();
                            Intrinsics.checkNotNull(second);
                            if (!amountShown$same$7(bigDecimalOrNull, (BigDecimal) second)) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
                Iterator it5 = arrayList5.iterator();
                do {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                } while (!Intrinsics.areEqual(StringsKt.trim((CharSequence) ((UiElement) next).getName()).toString(), button));
                UiElement uiElement4 = (UiElement) next;
                Iterator it6 = arrayList12.iterator();
                if (it6.hasNext()) {
                    next2 = it6.next();
                    if (it6.hasNext()) {
                        UiElement uiElement5 = (UiElement) ((Pair) next2).component1();
                        int iAbs = uiElement4 == null ? -top(uiElement5) : Math.abs(centerY(uiElement5) - centerY(uiElement4));
                        do {
                            Object next3 = it6.next();
                            UiElement uiElement6 = (UiElement) ((Pair) next3).component1();
                            int iAbs2 = uiElement4 == null ? -top(uiElement6) : Math.abs(centerY(uiElement6) - centerY(uiElement4));
                            if (iAbs > iAbs2) {
                                next2 = next3;
                                iAbs = iAbs2;
                            }
                        } while (it6.hasNext());
                    }
                }
                Intrinsics.checkNotNull(next2);
                Object second2 = ((Pair) next2).getSecond();
                Intrinsics.checkNotNull(second2);
                return amountShown$same$7(bigDecimalOrNull, (BigDecimal) second2);
            }
        }
        return false;
    }

    private static final boolean amountShown$same$7(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        return bigDecimal2.compareTo(bigDecimal) == 0;
    }

    private static final boolean amountShown$outside(List<UiElement> list, ConfirmationGate confirmationGate, UiElement uiElement) {
        List<UiElement> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (confirmationGate.inside(uiElement, (UiElement) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static final BigDecimal totalOf$after(ConfirmationGate confirmationGate, String str) {
        List<String> list = TOTAL_LABELS;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            String strSubstring = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null));
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                strSubstring = str.substring(numValueOf.intValue() + str2.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            BigDecimal bigDecimal = (BigDecimal) CollectionsKt.firstOrNull((List) confirmationGate.amounts((String) it2.next()));
            if (bigDecimal != null) {
                return bigDecimal;
            }
        }
        return null;
    }

    private final BigDecimal totalOf(UiElement label, List<UiElement> shown) {
        BigDecimal bigDecimal = totalOf$after(this, Hant.INSTANCE.fold(label.getName()));
        return bigDecimal == null ? totalOf$after(this, Hant.INSTANCE.fold(IrreversibleDetector.INSTANCE.rowText$core(label, shown))) : bigDecimal;
    }

    private final String currencyFree(String t) {
        return THOUSANDS.replace(t, "");
    }

    private final List<BigDecimal> amounts(String name) {
        final String strCurrencyFree = currencyFree(Hant.INSTANCE.fold(name));
        return SequencesKt.toList(SequencesKt.mapNotNull(SequencesKt.filter(Regex.findAll$default(CURRENCY, strCurrencyFree, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.safety.gate.ConfirmationGate$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConfirmationGate.amounts$lambda$25(strCurrencyFree, (MatchResult) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.safety.gate.ConfirmationGate$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConfirmationGate.amounts$lambda$27((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean amounts$lambda$25(String str, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String strSubstring = str.substring(Math.max(0, m.getRange().getFirst() - 4), m.getRange().getFirst());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        List<String> list = DISCOUNTS;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return !StringsKt.endsWith$default(StringsKt.trimEnd((CharSequence) strSubstring).toString(), "-", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BigDecimal amounts$lambda$27(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String str = m.getGroupValues().get(1);
        if (str.length() == 0) {
            str = m.getGroupValues().get(2);
        }
        return StringsKt.toBigDecimalOrNull(str);
    }

    private final int top(UiElement e) {
        if (e.getBounds().size() == 4) {
            return e.getBounds().get(1).intValue();
        }
        return 0;
    }

    private final int centerY(UiElement e) {
        if (e.getBounds().size() == 4) {
            return (e.getBounds().get(1).intValue() + e.getBounds().get(3).intValue()) / 2;
        }
        return 0;
    }

    private final boolean inside(UiElement c, UiElement p) {
        List<Integer> bounds = c.getBounds();
        List<Integer> bounds2 = p.getBounds();
        return bounds.size() == 4 && bounds2.size() == 4 && bounds.get(0).intValue() >= bounds2.get(0).intValue() && bounds.get(1).intValue() >= bounds2.get(1).intValue() && bounds.get(2).intValue() <= bounds2.get(2).intValue() && bounds.get(3).intValue() <= bounds2.get(3).intValue();
    }

    private final String norm(String s) throws IOException {
        String str = s;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
