package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.MemberKey;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\tJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/agent/ModelHealthRegistry;", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "states", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/core/model/MemberKey;", "Lcom/wangzan101/mika/core/agent/MemberHealth;", "Lkotlin/collections/HashMap;", "snapshot", "key", "available", "", "noteSuccess", "", "latencyMs", "noteFailure", "error", "", "reset", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelHealthRegistry {
    private final Function0<Long> now;
    private final HashMap<MemberKey, MemberHealth> states;

    /* JADX WARN: Multi-variable type inference failed */
    public ModelHealthRegistry() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.ModelHealthRegistry$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public ModelHealthRegistry(Function0<Long> now) {
        Intrinsics.checkNotNullParameter(now, "now");
        this.now = now;
        this.states = new HashMap<>();
    }

    public /* synthetic */ ModelHealthRegistry(AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final synchronized MemberHealth snapshot(MemberKey key) {
        MemberHealth memberHealth;
        Intrinsics.checkNotNullParameter(key, "key");
        memberHealth = this.states.get(key);
        if (memberHealth == null) {
            memberHealth = new MemberHealth(0, 0L, 0L, 0L, 0.0d, 0, null, 127, null);
        }
        return memberHealth;
    }

    public final synchronized boolean available(MemberKey key) {
        long jLongValue;
        MemberHealth memberHealth;
        Intrinsics.checkNotNullParameter(key, "key");
        jLongValue = this.now.invoke().longValue();
        memberHealth = this.states.get(key);
        return jLongValue >= (memberHealth != null ? memberHealth.getCooldownUntilMs() : 0L);
    }

    public final synchronized void noteSuccess(MemberKey key, long latencyMs) {
        Intrinsics.checkNotNullParameter(key, "key");
        MemberHealth memberHealth = this.states.get(key);
        if (memberHealth == null) {
            memberHealth = new MemberHealth(0, 0L, 0L, 0L, 0.0d, 0, null, 127, null);
        }
        MemberHealth memberHealth2 = memberHealth;
        this.states.put(key, memberHealth2.copy((48 & 1) != 0 ? memberHealth2.consecutiveFailures : 0, (48 & 2) != 0 ? memberHealth2.calls : memberHealth2.getCalls() + 1, (48 & 4) != 0 ? memberHealth2.failures : 0L, (48 & 8) != 0 ? memberHealth2.cooldownUntilMs : 0L, (48 & 16) != 0 ? memberHealth2.ewmaLatencyMs : memberHealth2.getLatencySamples() == 0 ? latencyMs : (memberHealth2.getEwmaLatencyMs() * 0.7d) + (latencyMs * 0.3d), (48 & 32) != 0 ? memberHealth2.latencySamples : memberHealth2.getLatencySamples() + 1, (48 & 64) != 0 ? memberHealth2.lastError : null));
    }

    public final synchronized void noteFailure(MemberKey key, Throwable error) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        MemberHealth memberHealth = this.states.get(key);
        if (memberHealth == null) {
            memberHealth = new MemberHealth(0, 0L, 0L, 0L, 0.0d, 0, null, 127, null);
        }
        MemberHealth memberHealth2 = memberHealth;
        boolean zCanFailover = FailoverPolicy.INSTANCE.canFailover(error);
        int consecutiveFailures = zCanFailover ? memberHealth2.getConsecutiveFailures() + 1 : memberHealth2.getConsecutiveFailures();
        this.states.put(key, memberHealth2.copy((48 & 1) != 0 ? memberHealth2.consecutiveFailures : consecutiveFailures, (48 & 2) != 0 ? memberHealth2.calls : memberHealth2.getCalls() + 1, (48 & 4) != 0 ? memberHealth2.failures : memberHealth2.getFailures() + 1, (48 & 8) != 0 ? memberHealth2.cooldownUntilMs : zCanFailover ? this.now.invoke().longValue() + FailoverPolicy.INSTANCE.cooldownMs(error, consecutiveFailures) : memberHealth2.getCooldownUntilMs(), (48 & 16) != 0 ? memberHealth2.ewmaLatencyMs : 0.0d, (48 & 32) != 0 ? memberHealth2.latencySamples : 0, (48 & 64) != 0 ? memberHealth2.lastError : Reflection.getOrCreateKotlinClass(error.getClass()).getSimpleName()));
    }

    public final synchronized void reset() {
        this.states.clear();
    }
}
