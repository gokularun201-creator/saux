package com.wangzan101.mika.voicecall;

import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceCallTaskLink.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallTaskLink;", "", "<init>", "()V", "runFor", "", "phase", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", "liveRun", "savedTurns", "Lkotlin/Function0;", "", "Lcom/wangzan101/mika/core/agent/Turn;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallTaskLink {
    public static final int $stable = 0;
    public static final VoiceCallTaskLink INSTANCE = new VoiceCallTaskLink();

    /* JADX INFO: compiled from: VoiceCallTaskLink.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeskTaskPhase.values().length];
            try {
                iArr[DeskTaskPhase.Queued.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeskTaskPhase.Running.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeskTaskPhase.NeedsYou.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeskTaskPhase.Done.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeskTaskPhase.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DeskTaskPhase.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private VoiceCallTaskLink() {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v8 com.wangzan101.mika.core.agent.Turn, still in use, count: 2, list:
          (r2v8 com.wangzan101.mika.core.agent.Turn) from 0x0041: PHI (r2 I:??) = (r2v4 com.wangzan101.mika.core.agent.Turn), (r2v8 com.wangzan101.mika.core.agent.Turn) binds: [B:13:0x0040, B:20:0x0041] A[DONT_GENERATE, DONT_INLINE]
          (r2v8 com.wangzan101.mika.core.agent.Turn) from 0x0039: INVOKE (r2v8 com.wangzan101.mika.core.agent.Turn) VIRTUAL call: com.wangzan101.mika.core.agent.Turn.getRunId():java.lang.String A[MD:():java.lang.String (m), WRAPPED] (LINE:17)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.String runFor(com.wangzan101.mika.core.frontdesk.DeskTaskPhase r1, java.lang.String r2, kotlin.jvm.functions.Function0<? extends java.util.List<com.wangzan101.mika.core.agent.Turn>> r3) {
        /*
            r0 = this;
            java.lang.String r0 = "phase"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "savedTurns"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int[] r0 = com.wangzan101.mika.voicecall.VoiceCallTaskLink.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 0
            switch(r0) {
                case 1: goto L4a;
                case 2: goto L4b;
                case 3: goto L4b;
                case 4: goto L1c;
                case 5: goto L1c;
                case 6: goto L1c;
                default: goto L16;
            }
        L16:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L1c:
            if (r2 != 0) goto L4b
            java.lang.Object r0 = r3.invoke()
            java.util.List r0 = (java.util.List) r0
            int r2 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r2)
        L2c:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L40
            java.lang.Object r2 = r0.previous()
            r3 = r2
            com.wangzan101.mika.core.agent.Turn r3 = (com.wangzan101.mika.core.agent.Turn) r3
            java.lang.String r3 = r3.getRunId()
            if (r3 == 0) goto L2c
            goto L41
        L40:
            r2 = r1
        L41:
            com.wangzan101.mika.core.agent.Turn r2 = (com.wangzan101.mika.core.agent.Turn) r2
            if (r2 == 0) goto L4a
            java.lang.String r2 = r2.getRunId()
            goto L4b
        L4a:
            r2 = r1
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voicecall.VoiceCallTaskLink.runFor(com.wangzan101.mika.core.frontdesk.DeskTaskPhase, java.lang.String, kotlin.jvm.functions.Function0):java.lang.String");
    }
}
