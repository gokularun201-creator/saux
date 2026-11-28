package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000bJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportRegistry;", "", "formats", "", "Lcom/wangzan101/mika/core/export/ExportFormat;", "backends", "Lcom/wangzan101/mika/core/export/ExportBackend;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "format", "id", "", "defaultBackend", "formatId", "descriptors", "Lcom/wangzan101/mika/core/export/ExportDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExportRegistry {
    private final List<ExportBackend> backends;
    private final List<ExportFormat> formats;

    /* JADX WARN: Multi-variable type inference failed */
    public ExportRegistry(List<ExportFormat> formats, List<? extends ExportBackend> backends) {
        Intrinsics.checkNotNullParameter(formats, "formats");
        Intrinsics.checkNotNullParameter(backends, "backends");
        this.formats = formats;
        this.backends = backends;
        List<ExportFormat> list = formats;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ExportFormat) it.next()).getId());
        }
        if (CollectionsKt.toSet(arrayList).size() != this.formats.size()) {
            throw new IllegalArgumentException("duplicate format id".toString());
        }
        for (ExportFormat exportFormat : this.formats) {
            List<ExportBackend> list2 = this.backends;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!Intrinsics.areEqual(((ExportBackend) it2.next()).getDescriptor().getFormatId(), exportFormat.getId()));
            }
            throw new IllegalArgumentException(("no backend for " + exportFormat.getId()).toString());
        }
    }

    public final List<ExportFormat> formats() {
        return this.formats;
    }

    public final ExportFormat format(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this.formats.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((ExportFormat) next).getId(), id)) {
                return (ExportFormat) next;
            }
        }
        next = null;
        return (ExportFormat) next;
    }

    public final ExportBackend defaultBackend(String formatId) {
        Object next;
        Intrinsics.checkNotNullParameter(formatId, "formatId");
        Iterator<T> it = this.backends.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ExportBackend) next).getDescriptor().getFormatId(), formatId));
        ExportBackend exportBackend = (ExportBackend) next;
        if (exportBackend != null) {
            return exportBackend;
        }
        throw new IllegalStateException(("no backend for " + formatId).toString());
    }

    public final List<ExportDescriptor> descriptors() {
        List<ExportBackend> list = this.backends;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ExportBackend) it.next()).getDescriptor());
        }
        return arrayList;
    }
}
