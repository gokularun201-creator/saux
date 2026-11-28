package com.wangzan101.mika.core.run;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: Outbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0002\u0010\u000fJ&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0015J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\rJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/run/Outbox;", "", "store", "Lcom/wangzan101/mika/core/run/OutboxStore;", "<init>", "(Lcom/wangzan101/mika/core/run/OutboxStore;)V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "prepare", "", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "deliveries", "", "Lcom/wangzan101/mika/core/run/Delivery;", "(Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliver", "Lcom/wangzan101/mika/core/run/DeliveryRecord;", "channel", "Lcom/wangzan101/mika/core/run/Channel;", "delivery", "(Lcom/wangzan101/mika/core/run/Channel;Lcom/wangzan101/mika/core/run/ChannelPeer;Lcom/wangzan101/mika/core/run/Delivery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pendingRecovery", "uncertain", "get", "id", "", "records", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Outbox {
    private final Mutex lock;
    private final OutboxStore store;

    /* JADX INFO: compiled from: Outbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SendOutcome.values().length];
            try {
                iArr[SendOutcome.Delivered.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SendOutcome.Failed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SendOutcome.Uncertain.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.Outbox$deliver$1, reason: invalid class name */
    /* JADX INFO: compiled from: Outbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.Outbox", f = "Outbox.kt", i = {0, 0, 0, 0, 1, 1}, l = {78, 57}, m = "deliver", n = {"channel", "peer", "delivery", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "pending"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Outbox.this.deliver(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.Outbox$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Outbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.Outbox", f = "Outbox.kt", i = {0, 0, 0}, l = {78}, m = "prepare", n = {"peer", "deliveries", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class C14321 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14321(Continuation<? super C14321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Outbox.this.prepare(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Outbox() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Outbox(OutboxStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ Outbox(MemoryOutboxStore memoryOutboxStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new MemoryOutboxStore() : memoryOutboxStore);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepare(ChannelPeer channelPeer, List<? extends Delivery> list, Continuation<? super Unit> continuation) {
        C14321 c14321;
        Mutex mutex;
        if (continuation instanceof C14321) {
            c14321 = (C14321) continuation;
            if ((c14321.label & Integer.MIN_VALUE) != 0) {
                c14321.label -= Integer.MIN_VALUE;
            } else {
                c14321 = new C14321(continuation);
            }
        } else {
            c14321 = new C14321(continuation);
        }
        Object obj = c14321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14321.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.lock;
            c14321.L$0 = channelPeer;
            c14321.L$1 = list;
            c14321.L$2 = mutex;
            c14321.label = 1;
            if (mutex.lock(null, c14321) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c14321.L$2;
            list = (List) c14321.L$1;
            ChannelPeer channelPeer2 = (ChannelPeer) c14321.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            channelPeer = channelPeer2;
        }
        try {
            List<? extends Delivery> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Delivery) it.next()).getId());
            }
            if (CollectionsKt.distinct(arrayList).size() != list.size()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (Delivery delivery : list) {
                if (!Intrinsics.areEqual(delivery.getThreadId(), channelPeer.getThreadId())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                DeliveryRecord deliveryRecord = this.store.get(delivery.getId());
                if (deliveryRecord != null && (!Intrinsics.areEqual(deliveryRecord.getPeer(), channelPeer) || !Intrinsics.areEqual(deliveryRecord.getDelivery(), delivery))) {
                    throw new IllegalArgumentException("delivery id used for different content".toString());
                }
            }
            OutboxStore outboxStore = this.store;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (this.store.get(((Delivery) obj2).getId()) == null) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new DeliveryRecord(channelPeer, (Delivery) it2.next(), DeliveryState.Pending));
            }
            outboxStore.saveAll(arrayList4);
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return unit;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00de A[Catch: all -> 0x0178, TryCatch #2 {all -> 0x0178, blocks: (B:64:0x0159, B:23:0x007d, B:25:0x008b, B:27:0x0097, B:29:0x00a1, B:31:0x00ab, B:33:0x00b3, B:34:0x00c6, B:37:0x00d0, B:38:0x00db, B:40:0x00de, B:42:0x00ec, B:44:0x00f2, B:45:0x0105, B:72:0x016c, B:73:0x0177), top: B:78:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2 A[Catch: all -> 0x0178, TryCatch #2 {all -> 0x0178, blocks: (B:64:0x0159, B:23:0x007d, B:25:0x008b, B:27:0x0097, B:29:0x00a1, B:31:0x00ab, B:33:0x00b3, B:34:0x00c6, B:37:0x00d0, B:38:0x00db, B:40:0x00de, B:42:0x00ec, B:44:0x00f2, B:45:0x0105, B:72:0x016c, B:73:0x0177), top: B:78:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0105 A[Catch: all -> 0x0178, TRY_LEAVE, TryCatch #2 {all -> 0x0178, blocks: (B:64:0x0159, B:23:0x007d, B:25:0x008b, B:27:0x0097, B:29:0x00a1, B:31:0x00ab, B:33:0x00b3, B:34:0x00c6, B:37:0x00d0, B:38:0x00db, B:40:0x00de, B:42:0x00ec, B:44:0x00f2, B:45:0x0105, B:72:0x016c, B:73:0x0177), top: B:78:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0128  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x013c  */
    /* JADX WARN: Code duplicated, block: B:55:0x013f A[Catch: CancellationException -> 0x003b, all -> 0x0150, TryCatch #6 {CancellationException -> 0x003b, all -> 0x0150, blocks: (B:13:0x0036, B:50:0x012e, B:55:0x013f, B:56:0x0142, B:57:0x0147, B:58:0x0148, B:59:0x014b), top: B:80:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0142 A[Catch: CancellationException -> 0x003b, all -> 0x0150, TryCatch #6 {CancellationException -> 0x003b, all -> 0x0150, blocks: (B:13:0x0036, B:50:0x012e, B:55:0x013f, B:56:0x0142, B:57:0x0147, B:58:0x0148, B:59:0x014b), top: B:80:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0148 A[Catch: CancellationException -> 0x003b, all -> 0x0150, TryCatch #6 {CancellationException -> 0x003b, all -> 0x0150, blocks: (B:13:0x0036, B:50:0x012e, B:55:0x013f, B:56:0x0142, B:57:0x0147, B:58:0x0148, B:59:0x014b), top: B:80:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x014b A[Catch: CancellationException -> 0x003b, all -> 0x0150, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x003b, all -> 0x0150, blocks: (B:13:0x0036, B:50:0x012e, B:55:0x013f, B:56:0x0142, B:57:0x0147, B:58:0x0148, B:59:0x014b), top: B:80:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final Object deliver(Channel channel, ChannelPeer channelPeer, Delivery delivery, Continuation<? super DeliveryRecord> continuation) {
        AnonymousClass1 anonymousClass1;
        ?? r1;
        Channel channel2;
        ChannelPeer channelPeer2;
        Delivery delivery2;
        DeliveryRecord deliveryRecordCopy$default;
        DeliveryRecord deliveryRecord;
        ?? r2;
        DeliveryRecord deliveryRecord2;
        Object objSend;
        ?? r3;
        DeliveryState deliveryState;
        ?? r4;
        ?? r5;
        int i;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Mutex mutex = this.lock;
                    channel2 = channel;
                    anonymousClass1.L$0 = channel2;
                    channelPeer2 = channelPeer;
                    anonymousClass1.L$1 = channelPeer2;
                    delivery2 = delivery;
                    anonymousClass1.L$2 = delivery2;
                    anonymousClass1.L$3 = mutex;
                    anonymousClass1.label = 1;
                    Object objLock = mutex.lock(null, anonymousClass1);
                    r1 = mutex;
                    if (objLock == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        deliveryRecord2 = (DeliveryRecord) anonymousClass1.L$1;
                        r2 = (Mutex) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r3 = r2;
                            i = WhenMappings.$EnumSwitchMapping$0[((SendOutcome) obj).ordinal()];
                            if (i == 1) {
                                deliveryState = DeliveryState.Delivered;
                                r5 = r3;
                            } else if (i == 2) {
                                deliveryState = DeliveryState.Failed;
                                r5 = r3;
                            } else {
                                if (i != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                deliveryState = DeliveryState.Uncertain;
                                r5 = r3;
                            }
                        } catch (CancellationException e) {
                            throw e;
                        } catch (Throwable unused) {
                            deliveryState = DeliveryState.Uncertain;
                            r5 = r2;
                        }
                        DeliveryState deliveryState2 = deliveryState;
                        r4 = r5;
                        deliveryRecordCopy$default = DeliveryRecord.copy$default(deliveryRecord2, null, null, deliveryState2, 3, null);
                        this.store.save(deliveryRecordCopy$default);
                        r4.unlock(null);
                        return deliveryRecordCopy$default;
                    }
                    Mutex mutex2 = (Mutex) anonymousClass1.L$3;
                    Delivery delivery3 = (Delivery) anonymousClass1.L$2;
                    ChannelPeer channelPeer3 = (ChannelPeer) anonymousClass1.L$1;
                    Channel channel3 = (Channel) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                    r1 = mutex2;
                    channel2 = channel3;
                    delivery2 = delivery3;
                    channelPeer2 = channelPeer3;
                }
                if (!Intrinsics.areEqual(channelPeer2.getChannelId(), channel2.getId())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                deliveryRecordCopy$default = this.store.get(delivery2.getId());
                if (deliveryRecordCopy$default != null) {
                    if (!Intrinsics.areEqual(deliveryRecordCopy$default.getPeer(), channelPeer2) || !Intrinsics.areEqual(deliveryRecordCopy$default.getDelivery(), delivery2)) {
                        throw new IllegalArgumentException("delivery id used for different content".toString());
                    }
                    if (deliveryRecordCopy$default.getState() == DeliveryState.Attempting) {
                        deliveryRecordCopy$default = DeliveryRecord.copy$default(deliveryRecordCopy$default, null, null, DeliveryState.Uncertain, 3, null);
                        this.store.save(deliveryRecordCopy$default);
                        r4 = r1;
                    } else if (deliveryRecordCopy$default.getState() != DeliveryState.Pending) {
                        r4 = r1;
                    } else {
                        if (deliveryRecordCopy$default == null) {
                            deliveryRecord = new DeliveryRecord(channelPeer2, delivery2, DeliveryState.Pending);
                            this.store.save(deliveryRecord);
                        } else {
                            deliveryRecord = deliveryRecordCopy$default;
                        }
                        if (channel2.isAlive(channelPeer2)) {
                            this.store.save(DeliveryRecord.copy$default(deliveryRecord, null, null, DeliveryState.Attempting, 3, null));
                            anonymousClass1.L$0 = r1;
                            anonymousClass1.L$1 = deliveryRecord;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 2;
                            objSend = channel2.send(channelPeer2, delivery2, anonymousClass1);
                            if (objSend == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            deliveryRecord2 = deliveryRecord;
                            r3 = r1;
                            obj = objSend;
                            i = WhenMappings.$EnumSwitchMapping$0[((SendOutcome) obj).ordinal()];
                            if (i == 1) {
                                deliveryState = DeliveryState.Delivered;
                                r5 = r3;
                            } else if (i == 2) {
                                deliveryState = DeliveryState.Failed;
                                r5 = r3;
                            } else {
                                if (i != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                deliveryState = DeliveryState.Uncertain;
                                r5 = r3;
                            }
                            DeliveryState deliveryState3 = deliveryState;
                            r4 = r5;
                            deliveryRecordCopy$default = DeliveryRecord.copy$default(deliveryRecord2, null, null, deliveryState3, 3, null);
                            this.store.save(deliveryRecordCopy$default);
                        } else {
                            deliveryRecordCopy$default = DeliveryRecord.copy$default(deliveryRecord, null, null, DeliveryState.Failed, 3, null);
                            this.store.save(deliveryRecordCopy$default);
                            r4 = r1;
                        }
                    }
                } else {
                    if (deliveryRecordCopy$default == null) {
                        deliveryRecord = new DeliveryRecord(channelPeer2, delivery2, DeliveryState.Pending);
                        this.store.save(deliveryRecord);
                    } else {
                        deliveryRecord = deliveryRecordCopy$default;
                    }
                    if (channel2.isAlive(channelPeer2)) {
                        deliveryRecordCopy$default = DeliveryRecord.copy$default(deliveryRecord, null, null, DeliveryState.Failed, 3, null);
                        this.store.save(deliveryRecordCopy$default);
                        r4 = r1;
                    } else {
                        this.store.save(DeliveryRecord.copy$default(deliveryRecord, null, null, DeliveryState.Attempting, 3, null));
                        try {
                            anonymousClass1.L$0 = r1;
                            anonymousClass1.L$1 = deliveryRecord;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 2;
                            objSend = channel2.send(channelPeer2, delivery2, anonymousClass1);
                            if (objSend == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            deliveryRecord2 = deliveryRecord;
                            r3 = r1;
                            obj = objSend;
                            i = WhenMappings.$EnumSwitchMapping$0[((SendOutcome) obj).ordinal()];
                            if (i == 1) {
                                deliveryState = DeliveryState.Delivered;
                                r5 = r3;
                            } else if (i == 2) {
                                deliveryState = DeliveryState.Failed;
                                r5 = r3;
                            } else {
                                if (i != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                deliveryState = DeliveryState.Uncertain;
                                r5 = r3;
                            }
                            DeliveryState deliveryState4 = deliveryState;
                            r4 = r5;
                            deliveryRecordCopy$default = DeliveryRecord.copy$default(deliveryRecord2, null, null, deliveryState4, 3, null);
                            this.store.save(deliveryRecordCopy$default);
                        } catch (CancellationException e2) {
                            throw e2;
                        } catch (Throwable unused2) {
                            r2 = r1;
                            deliveryRecord2 = deliveryRecord;
                            deliveryState = DeliveryState.Uncertain;
                            r5 = r2;
                        }
                    }
                }
                r4.unlock(null);
                return deliveryRecordCopy$default;
            } catch (Throwable th) {
                th = th;
                r1.unlock(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r1 = anonymousClass1;
        }
    }

    public final List<DeliveryRecord> pendingRecovery() {
        List<DeliveryRecord> listAll = this.store.all();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listAll) {
            if (((DeliveryRecord) obj).getState() == DeliveryState.Pending) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<DeliveryRecord> uncertain() {
        List<DeliveryRecord> listAll = this.store.all();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listAll) {
            DeliveryRecord deliveryRecord = (DeliveryRecord) obj;
            if (deliveryRecord.getState() == DeliveryState.Attempting || deliveryRecord.getState() == DeliveryState.Uncertain) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final DeliveryRecord get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.store.get(id);
    }

    public final List<DeliveryRecord> records() {
        return this.store.all();
    }
}
