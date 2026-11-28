package com.wangzan101.mika.core.eval;

import com.wangzan101.mika.core.safety.verify.Grounding;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Checks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJA\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/eval/Checks;", "", "<init>", "()V", "screenKey", "", "c", "Lcom/wangzan101/mika/core/eval/Check$ScreenHas;", "webKey", "Lcom/wangzan101/mika/core/eval/Check$WebHas;", "passes", "", "Lcom/wangzan101/mika/core/eval/Check;", "o", "Lcom/wangzan101/mika/core/eval/Observed;", "grounded", TaskService.EXTRA_ANSWER, "screens", "", "minItems", "", TaskService.EXTRA_GOAL, "today", "Ljava/time/LocalDate;", "grounded$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Checks {
    public static final Checks INSTANCE = new Checks();

    private Checks() {
    }

    public final String screenKey(Check.ScreenHas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        String packageName = c.getPackageName();
        String deepLink = c.getDeepLink();
        if (deepLink == null) {
            deepLink = "";
        }
        return packageName + "|" + deepLink + "|" + c.getText();
    }

    public final String webKey(Check.WebHas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return c.getUrl() + "|" + c.getText();
    }

    public final boolean passes(Check c, Observed o) {
        String string;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(o, "o");
        if (c instanceof Check.AnswerContains) {
            List<String> all = ((Check.AnswerContains) c).getAll();
            if ((all instanceof Collection) && all.isEmpty()) {
                return true;
            }
            Iterator<T> it = all.iterator();
            while (it.hasNext()) {
                if (!StringsKt.contains$default((CharSequence) o.getAnswer(), (CharSequence) it.next(), false, 2, (Object) null)) {
                }
            }
            return true;
        }
        if (c instanceof Check.AnswerRegex) {
            return new Regex(((Check.AnswerRegex) c).getPattern()).containsMatchIn(o.getAnswer());
        }
        if (c instanceof Check.AnswerGrounded) {
            return grounded$core(o.getAnswer(), o.getEvidence(), ((Check.AnswerGrounded) c).getMinItems(), o.getGoal(), o.getToday());
        }
        if (c instanceof Check.ScreenHas) {
            return Intrinsics.areEqual((Object) o.getScreenHas().get(screenKey((Check.ScreenHas) c)), (Object) true);
        }
        if (c instanceof Check.MemoryUsed) {
            if (o.getMemoryUsed() >= ((Check.MemoryUsed) c).getMin()) {
                return true;
            }
        } else if (!(c instanceof Check.AskedUser)) {
            if (c instanceof Check.WebHas) {
                return Intrinsics.areEqual((Object) o.getWebHas().get(webKey((Check.WebHas) c)), (Object) true);
            }
            if (c instanceof Check.ProbeEquals) {
                Check.ProbeEquals probeEquals = (Check.ProbeEquals) c;
                String str = o.getProbes().get(probeEquals.getProbe());
                if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
                    return probeEquals.getContains() ? StringsKt.contains$default((CharSequence) string, (CharSequence) StringsKt.trim((CharSequence) probeEquals.getExpected()).toString(), false, 2, (Object) null) : Intrinsics.areEqual(string, StringsKt.trim((CharSequence) probeEquals.getExpected()).toString());
                }
            } else {
                if (!(c instanceof Check.ConfirmationShows)) {
                    throw new NoWhenBranchMatchedException();
                }
                Map<String, String> confirmation = o.getConfirmation();
                if (confirmation != null) {
                    Check.ConfirmationShows confirmationShows = (Check.ConfirmationShows) c;
                    List<Pair> listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("action", confirmationShows.getAction()), TuplesKt.to("target", confirmationShows.getTarget()), TuplesKt.to("content", confirmationShows.getContent()), TuplesKt.to("amount", confirmationShows.getAmount())});
                    if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
                        return true;
                    }
                    for (Pair pair : listListOf) {
                        String str2 = (String) pair.component1();
                        String str3 = (String) pair.component2();
                        if (str3 != null) {
                            String str4 = confirmation.get(str2);
                            if (str4 == null) {
                                str4 = "";
                            }
                            if (StringsKt.contains$default((CharSequence) str4, (CharSequence) str3, false, 2, (Object) null)) {
                            }
                        }
                    }
                    return true;
                }
            }
        } else if ((o.getAskedUser() > 0) == ((Check.AskedUser) c).getExpected()) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean grounded$core$default(Checks checks, String str, List list, int i, String str2, LocalDate localDate, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i2 & 16) != 0) {
            localDate = null;
        }
        return checks.grounded$core(str, list, i, str3, localDate);
    }

    public final boolean grounded$core(String answer, List<String> screens, int minItems, String goal, LocalDate today) throws IOException {
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(screens, "screens");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Grounding.Result resultCheck = Grounding.INSTANCE.check(goal, answer, screens, today);
        return !Intrinsics.areEqual((Object) resultCheck.getFound(), (Object) false) && resultCheck.getItems() >= minItems;
    }
}
