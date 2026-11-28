package com.wangzan101.mika.browser;

import androidx.exifinterface.media.ExifInterface;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: BrowserPermissionRequests.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u000eR\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/browser/BrowserPermissionRequests;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "current", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/browser/BrowserPermissionRequests$Pending;", "pending", "Lkotlinx/coroutines/flow/StateFlow;", "getPending", "()Lkotlinx/coroutines/flow/StateFlow;", "replace", "origin", "", "value", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/wangzan101/mika/browser/BrowserPermissionRequests$Pending;", "take", "id", "Pending", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserPermissionRequests<T> {
    public static final int $stable = 8;
    private final MutableStateFlow<Pending<T>> current;
    private final StateFlow<Pending<T>> pending;

    /* JADX INFO: compiled from: BrowserPermissionRequests.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u0011\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/browser/BrowserPermissionRequests$Pending;", ExifInterface.GPS_DIRECTION_TRUE, "", "id", "", "origin", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getId", "()Ljava/lang/String;", "getOrigin", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/wangzan101/mika/browser/BrowserPermissionRequests$Pending;", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Pending<T> {
        public static final int $stable = 0;
        private final String id;
        private final String origin;
        private final T value;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Pending copy$default(Pending pending, String str, String str2, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = pending.id;
            }
            if ((i & 2) != 0) {
                str2 = pending.origin;
            }
            if ((i & 4) != 0) {
                obj = pending.value;
            }
            return pending.copy(str, str2, obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrigin() {
            return this.origin;
        }

        public final T component3() {
            return this.value;
        }

        public final Pending<T> copy(String id, String origin, T value) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(origin, "origin");
            return new Pending<>(id, origin, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pending)) {
                return false;
            }
            Pending pending = (Pending) other;
            return Intrinsics.areEqual(this.id, pending.id) && Intrinsics.areEqual(this.origin, pending.origin) && Intrinsics.areEqual(this.value, pending.value);
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.origin.hashCode()) * 31;
            T t = this.value;
            return iHashCode + (t == null ? 0 : t.hashCode());
        }

        public String toString() {
            return "Pending(id=" + this.id + ", origin=" + this.origin + ", value=" + this.value + ")";
        }

        public Pending(String id, String origin, T t) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.id = id;
            this.origin = origin;
            this.value = t;
        }

        public final String getId() {
            return this.id;
        }

        public final String getOrigin() {
            return this.origin;
        }

        public final T getValue() {
            return this.value;
        }
    }

    public BrowserPermissionRequests() {
        MutableStateFlow<Pending<T>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.current = MutableStateFlow;
        this.pending = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<Pending<T>> getPending() {
        return this.pending;
    }

    public final Pending<T> replace(String origin, T value) {
        Pending<T> value2;
        Pending<T> pending;
        Intrinsics.checkNotNullParameter(origin, "origin");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Pending<T> pending2 = new Pending<>(string, origin, value);
        MutableStateFlow<Pending<T>> mutableStateFlow = this.current;
        do {
            value2 = mutableStateFlow.getValue();
            pending = value2;
        } while (!mutableStateFlow.compareAndSet(value2, pending2));
        return pending;
    }

    public final Pending<T> take(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Pending<T> value = this.current.getValue();
        if (value == null) {
            return null;
        }
        if (!Intrinsics.areEqual(value.getId(), id)) {
            value = null;
        }
        if (value != null && this.current.compareAndSet(value, null)) {
            return value;
        }
        return null;
    }
}
