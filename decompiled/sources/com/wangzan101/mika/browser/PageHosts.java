package com.wangzan101.mika.browser;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: PageHosts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bJ\u001a\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bJ\u001a\u0010\u0010\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bJ)\u0010\u0011\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\bR \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/browser/PageHosts;", "C", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "<init>", "()V", "hosts", "", "Lcom/wangzan101/mika/browser/PageHosts$Host;", "clock", "", AbstractCircuitBreaker.PROPERTY_NAME, "", "host", AppAfterTask.CLOSE, "", "started", "setContainer", "container", "(Lcom/wangzan101/mika/browser/PageHosts$Host;Ljava/lang/Object;)V", "target", "Host", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageHosts<C, A> {
    public static final int $stable = 8;
    private long clock;
    private final List<Host<C, A>> hosts = new ArrayList();

    /* JADX INFO: compiled from: PageHosts.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u0002*\b\b\u0003\u0010\u0003*\u00020\u00022\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0004\u001a\u00028\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\u0004\u0018\u00018\u00022\b\u0010\n\u001a\u0004\u0018\u00018\u0002@@X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/browser/PageHosts$Host;", "C", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, MainScreenWatch.KEY_ACTIVITY, "<init>", "(Ljava/lang/Object;)V", "getActivity", "()Ljava/lang/Object;", "Ljava/lang/Object;", "value", "container", "getContainer", "setContainer$app_release", "startedAt", "", "getStartedAt$app_release", "()J", "setStartedAt$app_release", "(J)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Host<C, A> {
        public static final int $stable = 8;
        private final A activity;
        private C container;
        private long startedAt;

        public Host(A activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activity = activity;
        }

        public final A getActivity() {
            return this.activity;
        }

        public final C getContainer() {
            return this.container;
        }

        public final void setContainer$app_release(C c) {
            this.container = c;
        }

        /* JADX INFO: renamed from: getStartedAt$app_release, reason: from getter */
        public final long getStartedAt() {
            return this.startedAt;
        }

        public final void setStartedAt$app_release(long j) {
            this.startedAt = j;
        }
    }

    public final void open(Host<C, A> host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (this.hosts.contains(host)) {
            return;
        }
        this.hosts.add(host);
    }

    public final boolean close(Host<C, A> host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.hosts.remove(host);
        host.setContainer$app_release(null);
        return this.hosts.isEmpty();
    }

    public final void started(Host<C, A> host) {
        Intrinsics.checkNotNullParameter(host, "host");
        long j = this.clock + 1;
        this.clock = j;
        host.setStartedAt$app_release(j);
    }

    public final void setContainer(Host<C, A> host, C container) {
        Intrinsics.checkNotNullParameter(host, "host");
        host.setContainer$app_release(container);
    }

    public final Host<C, A> target() {
        Iterable iterableWithIndex = CollectionsKt.withIndex(this.hosts);
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableWithIndex) {
            if (((Host) ((IndexedValue) obj).getValue()).getContainer() != null) {
                arrayList.add(obj);
            }
        }
        IndexedValue indexedValue = (IndexedValue) CollectionsKt.maxWithOrNull(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.browser.PageHosts$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PageHosts.target$lambda$1((IndexedValue) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.browser.PageHosts$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PageHosts.target$lambda$2((IndexedValue) obj2);
            }
        }));
        if (indexedValue != null) {
            return (Host) indexedValue.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable target$lambda$1(IndexedValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(((Host) it.getValue()).getStartedAt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable target$lambda$2(IndexedValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getIndex());
    }
}
