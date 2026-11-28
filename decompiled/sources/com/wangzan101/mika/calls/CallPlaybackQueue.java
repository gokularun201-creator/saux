package com.wangzan101.mika.calls;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: CallPcmBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\u000bJ\u0006\u0010\u001d\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/calls/CallPlaybackQueue;", "", "capacityBytes", "", "<init>", "(I)V", "lock", "pcm", "", "signal", "Lkotlinx/coroutines/channels/Channel;", "", "head", "pending", "writing", "generation", AppsAfterTask.KEY_CLOSED, "", "offer", "bytes", "([B)Ljava/lang/Integer;", "take", "Lcom/wangzan101/mika/calls/CallPlaybackQueue$Block;", "into", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCurrent", "block", "release", "invalidate", AppAfterTask.CLOSE, "Block", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallPlaybackQueue {
    private static final int BYTES_PER_SECOND = 48000;
    public static final int MAX_PENDING_BYTES = 960000;
    public static final int WRITE_BYTES = 960;
    private boolean closed;
    private volatile int generation;
    private int head;
    private final Object lock;
    private final byte[] pcm;
    private int pending;
    private final Channel<Unit> signal;
    private int writing;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallPlaybackQueue$take$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallPcmBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallPlaybackQueue", f = "CallPcmBridge.kt", i = {0}, l = {299}, m = "take", n = {"into"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallPlaybackQueue.this.take(null, this);
        }
    }

    public CallPlaybackQueue() {
        this(0, 1, null);
    }

    /* JADX INFO: compiled from: CallPcmBridge.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/calls/CallPlaybackQueue$Block;", "", "generation", "", "byteCount", "<init>", "(II)V", "getGeneration", "()I", "getByteCount", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Block {
        public static final int $stable = 0;
        private final int byteCount;
        private final int generation;

        public static /* synthetic */ Block copy$default(Block block, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = block.generation;
            }
            if ((i3 & 2) != 0) {
                i2 = block.byteCount;
            }
            return block.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getGeneration() {
            return this.generation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getByteCount() {
            return this.byteCount;
        }

        public final Block copy(int generation, int byteCount) {
            return new Block(generation, byteCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Block)) {
                return false;
            }
            Block block = (Block) other;
            return this.generation == block.generation && this.byteCount == block.byteCount;
        }

        public int hashCode() {
            return (Integer.hashCode(this.generation) * 31) + Integer.hashCode(this.byteCount);
        }

        public String toString() {
            return "Block(generation=" + this.generation + ", byteCount=" + this.byteCount + ")";
        }

        public Block(int i, int i2) {
            this.generation = i;
            this.byteCount = i2;
        }

        public final int getByteCount() {
            return this.byteCount;
        }

        public final int getGeneration() {
            return this.generation;
        }
    }

    public CallPlaybackQueue(int i) {
        this.lock = new Object();
        this.pcm = new byte[i];
        this.signal = ChannelKt.Channel$default(-1, null, null, 6, null);
        if (i <= 0 || i % 2 != 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ CallPlaybackQueue(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MAX_PENDING_BYTES : i);
    }

    public final Integer offer(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        synchronized (this.lock) {
            if (!this.closed && bytes.length % 2 == 0) {
                int length = bytes.length;
                byte[] bArr = this.pcm;
                int length2 = bArr.length;
                int i = this.pending;
                int i2 = this.writing;
                if (length <= (length2 - i) - i2) {
                    if (bytes.length == 0) {
                        return Integer.valueOf(i + i2);
                    }
                    int length3 = (this.head + i) % bArr.length;
                    int iMin = Math.min(bArr.length - length3, bytes.length);
                    ArraysKt.copyInto(bytes, this.pcm, length3, 0, iMin);
                    if (iMin < bytes.length) {
                        ArraysKt.copyInto$default(bytes, this.pcm, 0, iMin, 0, 8, (Object) null);
                    }
                    this.pending += bytes.length;
                    this.signal.mo11252trySendJP2dKIU(Unit.INSTANCE);
                    return Integer.valueOf(this.pending + this.writing);
                }
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #0 {, blocks: (B:23:0x0052, B:27:0x0058, B:29:0x005c, B:31:0x0060, B:33:0x0080, B:34:0x0087, B:37:0x00a0, B:45:0x00b7, B:46:0x00be), top: B:52:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x005c A[Catch: all -> 0x00bf, TryCatch #0 {, blocks: (B:23:0x0052, B:27:0x0058, B:29:0x005c, B:31:0x0060, B:33:0x0080, B:34:0x0087, B:37:0x00a0, B:45:0x00b7, B:46:0x00be), top: B:52:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[Catch: all -> 0x00bf, TryCatch #0 {, blocks: (B:23:0x0052, B:27:0x0058, B:29:0x005c, B:31:0x0060, B:33:0x0080, B:34:0x0087, B:37:0x00a0, B:45:0x00b7, B:46:0x00be), top: B:52:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0080 A[Catch: all -> 0x00bf, TryCatch #0 {, blocks: (B:23:0x0052, B:27:0x0058, B:29:0x005c, B:31:0x0060, B:33:0x0080, B:34:0x0087, B:37:0x00a0, B:45:0x00b7, B:46:0x00be), top: B:52:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:23:0x0052, B:27:0x0058, B:29:0x005c, B:31:0x0060, B:33:0x0080, B:34:0x0087, B:37:0x00a0, B:45:0x00b7, B:46:0x00be), top: B:52:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #0 {, blocks: (B:23:0x0052, B:27:0x0058, B:29:0x005c, B:31:0x0060, B:33:0x0080, B:34:0x0087, B:37:0x00a0, B:45:0x00b7, B:46:0x00be), top: B:52:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00ad -> B:42:0x00b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object take(byte[] r7, kotlin.coroutines.Continuation<? super com.wangzan101.mika.calls.CallPlaybackQueue.Block> r8) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.CallPlaybackQueue.take(byte[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean isCurrent(Block block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.generation == block.getGeneration();
    }

    public final void release(Block block) {
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this.lock) {
            if (isCurrent(block)) {
                this.writing = 0;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void invalidate() {
        synchronized (this.lock) {
            this.generation++;
            this.head = 0;
            this.pending = 0;
            this.writing = 0;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void close() {
        synchronized (this.lock) {
            this.closed = true;
            invalidate();
            SendChannel.DefaultImpls.close$default(this.signal, null, 1, null);
            Unit unit = Unit.INSTANCE;
        }
    }
}
