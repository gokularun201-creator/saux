package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0005\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/task/StartResult;", "R", "", "Started", "Queued", "DuplicateChannelMessage", "DuplicateFollowUp", "AlreadyRunningInConversation", "Lcom/wangzan101/mika/task/StartResult$AlreadyRunningInConversation;", "Lcom/wangzan101/mika/task/StartResult$DuplicateChannelMessage;", "Lcom/wangzan101/mika/task/StartResult$DuplicateFollowUp;", "Lcom/wangzan101/mika/task/StartResult$Queued;", "Lcom/wangzan101/mika/task/StartResult$Started;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StartResult<R> {

    /* JADX INFO: compiled from: TaskRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/task/StartResult$Started;", "R", "Lcom/wangzan101/mika/task/StartResult;", "run", "<init>", "(Ljava/lang/Object;)V", "getRun", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/wangzan101/mika/task/StartResult$Started;", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Started<R> implements StartResult<R> {
        public static final int $stable = 0;
        private final R run;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Started copy$default(Started started, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = started.run;
            }
            return started.copy(obj);
        }

        public final R component1() {
            return this.run;
        }

        public final Started<R> copy(R run) {
            return new Started<>(run);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Started) && Intrinsics.areEqual(this.run, ((Started) other).run);
        }

        public int hashCode() {
            R r = this.run;
            if (r == null) {
                return 0;
            }
            return r.hashCode();
        }

        public String toString() {
            return "Started(run=" + this.run + ")";
        }

        public Started(R r) {
            this.run = r;
        }

        public final R getRun() {
            return this.run;
        }
    }

    /* JADX INFO: compiled from: TaskRegistry.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/task/StartResult$Queued;", "R", "Lcom/wangzan101/mika/task/StartResult;", "run", "position", "", "<init>", "(Ljava/lang/Object;I)V", "getRun", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getPosition", "()I", "component1", "component2", "copy", "(Ljava/lang/Object;I)Lcom/wangzan101/mika/task/StartResult$Queued;", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Queued<R> implements StartResult<R> {
        public static final int $stable = 0;
        private final int position;
        private final R run;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Queued copy$default(Queued queued, Object obj, int i, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = queued.run;
            }
            if ((i2 & 2) != 0) {
                i = queued.position;
            }
            return queued.copy(obj, i);
        }

        public final R component1() {
            return this.run;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public final Queued<R> copy(R run, int position) {
            return new Queued<>(run, position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Queued)) {
                return false;
            }
            Queued queued = (Queued) other;
            return Intrinsics.areEqual(this.run, queued.run) && this.position == queued.position;
        }

        public int hashCode() {
            R r = this.run;
            return ((r == null ? 0 : r.hashCode()) * 31) + Integer.hashCode(this.position);
        }

        public String toString() {
            return "Queued(run=" + this.run + ", position=" + this.position + ")";
        }

        public Queued(R r, int i) {
            this.run = r;
            this.position = i;
        }

        public final int getPosition() {
            return this.position;
        }

        public final R getRun() {
            return this.run;
        }
    }

    /* JADX INFO: compiled from: TaskRegistry.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/task/StartResult$DuplicateChannelMessage;", "Lcom/wangzan101/mika/task/StartResult;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DuplicateChannelMessage implements StartResult {
        public static final int $stable = 0;
        public static final DuplicateChannelMessage INSTANCE = new DuplicateChannelMessage();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DuplicateChannelMessage)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 357512192;
        }

        public String toString() {
            return "DuplicateChannelMessage";
        }

        private DuplicateChannelMessage() {
        }
    }

    /* JADX INFO: compiled from: TaskRegistry.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/task/StartResult$DuplicateFollowUp;", "Lcom/wangzan101/mika/task/StartResult;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DuplicateFollowUp implements StartResult {
        public static final int $stable = 0;
        public static final DuplicateFollowUp INSTANCE = new DuplicateFollowUp();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DuplicateFollowUp)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1968037288;
        }

        public String toString() {
            return "DuplicateFollowUp";
        }

        private DuplicateFollowUp() {
        }
    }

    /* JADX INFO: compiled from: TaskRegistry.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/task/StartResult$AlreadyRunningInConversation;", "Lcom/wangzan101/mika/task/StartResult;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AlreadyRunningInConversation implements StartResult {
        public static final int $stable = 0;
        public static final AlreadyRunningInConversation INSTANCE = new AlreadyRunningInConversation();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AlreadyRunningInConversation)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -487307650;
        }

        public String toString() {
            return "AlreadyRunningInConversation";
        }

        private AlreadyRunningInConversation() {
        }
    }
}
