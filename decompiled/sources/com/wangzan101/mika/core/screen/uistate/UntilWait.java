package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Until;
import com.wangzan101.mika.core.tool.UntilOutcome;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: UntilWait.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001e\u0010\u0004\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0004\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/UntilWait;", "", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "read", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "clock", "Lkotlin/Function0;", "", "interrupted", "", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function1;", "run", "Lcom/wangzan101/mika/core/tool/UntilOutcome;", "until", "Lcom/wangzan101/mika/core/tool/Until;", "(Lcom/wangzan101/mika/core/tool/Until;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitStable", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UntilWait {
    private final Function0<Long> clock;
    private final Function0<Boolean> interrupted;
    private final Function1<Continuation<? super ScreenSnapshot>, Object> read;
    private final ScreenPort screen;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String APPLICATION = "application";
    private static final Set<String> OVERLAY_TYPES = SetsKt.setOf((Object[]) new String[]{APPLICATION, "system"});

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.UntilWait$awaitChange$1, reason: invalid class name */
    /* JADX INFO: compiled from: UntilWait.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.UntilWait", f = "UntilWait.kt", i = {0}, l = {67, 67}, m = "awaitChange", n = {"ms"}, s = {"J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UntilWait.this.awaitChange(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.UntilWait$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UntilWait.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.UntilWait", f = "UntilWait.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {40, 55, CapsuleController.PILL_DP, 57}, m = "run", n = {"until", "base", "stableNow", "suspect", "seen", RootControl.KEY_START, "timeout", "until", "base", "stableNow", "suspect", "seen", RootControl.KEY_START, "timeout", "until", "base", "stableNow", "suspect", "seen", RootControl.KEY_START, "timeout", "until", "base", "stableNow", "suspect", "seen", RootControl.KEY_START, "timeout"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1"})
    static final class C14921 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C14921(Continuation<? super C14921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UntilWait.this.run(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.UntilWait$waitStable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UntilWait.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.UntilWait", f = "UntilWait.kt", i = {0}, l = {64, 64}, m = "waitStable", n = {"ms"}, s = {"J$0"})
    static final class C14931 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C14931(Continuation<? super C14931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UntilWait.this.waitStable(0L, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UntilWait(ScreenPort screen, Function1<? super Continuation<? super ScreenSnapshot>, ? extends Object> read, Function0<Long> clock, Function0<Boolean> interrupted) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(read, "read");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(interrupted, "interrupted");
        this.screen = screen;
        this.read = read;
        this.clock = clock;
        this.interrupted = interrupted;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0166  */
    /* JADX WARN: Code duplicated, block: B:24:0x018a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x018b  */
    /* JADX WARN: Code duplicated, block: B:28:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:30:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:33:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:41:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:57:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x0200  */
    /* JADX WARN: Code duplicated, block: B:60:0x0205  */
    /* JADX WARN: Code duplicated, block: B:64:0x0212  */
    /* JADX WARN: Code duplicated, block: B:67:0x0225  */
    /* JADX WARN: Code duplicated, block: B:69:0x022a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0241  */
    /* JADX WARN: Code duplicated, block: B:73:0x0249  */
    /* JADX WARN: Code duplicated, block: B:75:0x0251  */
    /* JADX WARN: Code duplicated, block: B:77:0x027e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x027f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x028e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [T, com.wangzan101.mika.core.screen.uistate.ScreenSnapshot] */
    /* JADX WARN: Type inference failed for: r3v15, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x028e -> B:99:0x034a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x031f -> B:96:0x0324). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x0331 -> B:97:0x032f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(com.wangzan101.mika.core.tool.Until r35, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.tool.UntilOutcome> r36) {
        /*
            Method dump skipped, instruction units count: 877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.screen.uistate.UntilWait.run(com.wangzan101.mika.core.tool.Until, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final UntilOutcome run$done(UntilWait untilWait, long j, boolean z, String str) {
        return new UntilOutcome(z, str, RangesKt.coerceAtLeast(untilWait.clock.invoke().longValue() - j, 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object waitStable(long j, Continuation<? super Boolean> continuation) {
        C14931 c14931;
        boolean zBooleanValue;
        if (continuation instanceof C14931) {
            c14931 = (C14931) continuation;
            if ((c14931.label & Integer.MIN_VALUE) != 0) {
                c14931.label -= Integer.MIN_VALUE;
            } else {
                c14931 = new C14931(continuation);
            }
        } else {
            c14931 = new C14931(continuation);
        }
        Object objWaitStable = c14931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14931.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWaitStable);
                ScreenPort screenPort = this.screen;
                c14931.J$0 = j;
                c14931.label = 1;
                objWaitStable = screenPort.waitStable(j, c14931);
                if (objWaitStable == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objWaitStable);
                    zBooleanValue = false;
                    return Boxing.boxBoolean(zBooleanValue);
                }
                j = c14931.J$0;
                ResultKt.throwOnFailure(objWaitStable);
            }
            zBooleanValue = ((Boolean) objWaitStable).booleanValue();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            c14931.label = 2;
            if (DelayKt.delay(j, c14931) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitChange(long j, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean zBooleanValue;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwaitChange = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objAwaitChange);
                ScreenPort screenPort = this.screen;
                anonymousClass1.J$0 = j;
                anonymousClass1.label = 1;
                objAwaitChange = screenPort.awaitChange(j, anonymousClass1);
                if (objAwaitChange == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objAwaitChange);
                    zBooleanValue = false;
                    return Boxing.boxBoolean(zBooleanValue);
                }
                j = anonymousClass1.J$0;
                ResultKt.throwOnFailure(objAwaitChange);
            }
            zBooleanValue = ((Boolean) objAwaitChange).booleanValue();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            anonymousClass1.label = 2;
            if (DelayKt.delay(j, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX INFO: compiled from: UntilWait.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J \u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0010\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/UntilWait$Companion;", "", "<init>", "()V", "holds", "", "until", "Lcom/wangzan101/mika/core/tool/Until;", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "inPlace", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "", "unexpected", "base", MainScreenWatch.KEY_NOW, "APPLICATION", "OVERLAY_TYPES", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean holds(Until until, ScreenSnapshot s) {
            String string;
            String string2;
            String string3;
            Intrinsics.checkNotNullParameter(until, "until");
            Intrinsics.checkNotNullParameter(s, "s");
            List<UiElement> elements = s.getElements();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                arrayList.add(((UiElement) it.next()).getName());
            }
            ArrayList arrayList2 = arrayList;
            String appears = until.getAppears();
            if (appears != null && (string3 = StringsKt.trim((CharSequence) appears).toString()) != null) {
                ArrayList arrayList3 = arrayList2;
                if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.contains((CharSequence) it2.next(), (CharSequence) string3, true)) {
                        }
                    }
                }
                return false;
            }
            String gone = until.getGone();
            if (gone != null && (string2 = StringsKt.trim((CharSequence) gone).toString()) != null) {
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList4 = arrayList2;
                    if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                        Iterator it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            if (StringsKt.contains((CharSequence) it3.next(), (CharSequence) string2, true)) {
                            }
                        }
                    }
                }
                return false;
            }
            String place = until.getPlace();
            return place == null || (string = StringsKt.trim((CharSequence) place).toString()) == null || UntilWait.INSTANCE.inPlace(s, string);
        }

        private final boolean inPlace(ScreenSnapshot s, String p) {
            String url;
            String packageName = s.getPackageName();
            if (packageName != null && StringsKt.contains((CharSequence) packageName, (CharSequence) p, true)) {
                return true;
            }
            WebInfo web = s.getWeb();
            return (web == null || (url = web.getUrl()) == null || !StringsKt.contains((CharSequence) url, (CharSequence) p, true)) ? false : true;
        }

        public final String unexpected(ScreenSnapshot base, ScreenSnapshot now, Until until) {
            String place;
            Intrinsics.checkNotNullParameter(base, "base");
            Intrinsics.checkNotNullParameter(now, "now");
            Intrinsics.checkNotNullParameter(until, "until");
            WebInfo web = now.getWeb();
            if ((web != null ? web.getDialog() : null) != null) {
                WebInfo web2 = base.getWeb();
                if ((web2 != null ? web2.getDialog() : null) == null) {
                    return UntilOutcome.POPUP;
                }
            }
            final String packageName = now.getPackageName();
            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.UntilWait$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UntilWait.Companion.unexpected$lambda$8((ScreenSnapshot) obj);
                }
            };
            if (!SetsKt.minus((Set) function1.invoke(now), (Iterable) function1.invoke(base)).isEmpty()) {
                return UntilOutcome.SYSTEM_DIALOG;
            }
            if (now.getWeb() == null && packageName != null && !Intrinsics.areEqual(packageName, base.getPackageName()) && ((place = until.getPlace()) == null || !UntilWait.INSTANCE.inPlace(now, StringsKt.trim((CharSequence) place).toString()))) {
                return UntilOutcome.APP_SWITCHED;
            }
            Function1 function2 = new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.UntilWait$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(UntilWait.Companion.unexpected$lambda$11(packageName, (ScreenSnapshot) obj));
                }
            };
            if (!Intrinsics.areEqual(packageName, base.getPackageName()) || ((Number) function2.invoke(now)).intValue() <= ((Number) function2.invoke(base)).intValue()) {
                return null;
            }
            return UntilOutcome.POPUP;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set unexpected$lambda$8(ScreenSnapshot s) {
            Intrinsics.checkNotNullParameter(s, "s");
            List<UiWindowTree> windows = s.getWindows();
            ArrayList arrayList = new ArrayList();
            for (Object obj : windows) {
                UiWindowTree uiWindowTree = (UiWindowTree) obj;
                if (UntilWait.OVERLAY_TYPES.contains(uiWindowTree.getType()) && uiWindowTree.getPackageName() != null && !Intrinsics.areEqual(uiWindowTree.getPackageName(), s.getPackageName())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(Integer.valueOf(((UiWindowTree) it.next()).getId()));
            }
            return CollectionsKt.toSet(arrayList3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int unexpected$lambda$11(String str, ScreenSnapshot s) {
            Intrinsics.checkNotNullParameter(s, "s");
            List<UiWindowTree> windows = s.getWindows();
            int i = 0;
            if (!(windows instanceof Collection) || !windows.isEmpty()) {
                for (UiWindowTree uiWindowTree : windows) {
                    if (Intrinsics.areEqual(uiWindowTree.getType(), UntilWait.APPLICATION) && Intrinsics.areEqual(uiWindowTree.getPackageName(), str) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            return i;
        }
    }
}
