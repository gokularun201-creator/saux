package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EachLoopDetector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\bJ\b\u0010\u000f\u001a\u00020\bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/agent/EachLoopDetector;", "", "<init>", "()V", "seq", "Lkotlin/collections/ArrayDeque;", "Lcom/wangzan101/mika/core/tool/Verb;", "fired", "", "disarmed", "reset", "", "feed", "verb", "ok", "repeating", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EachLoopDetector {
    public static final int MAX_MOTIF = 5;
    public static final int REPEATS = 3;
    public static final int WINDOW = 15;
    private boolean disarmed;
    private boolean fired;
    private final ArrayDeque<Verb> seq = new ArrayDeque<>();
    private static final Set<Verb> COUNTED = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Tap, Verb.TypeText, Verb.ClearText, Verb.Scroll, Verb.Swipe, Verb.Back, Verb.PressKey, Verb.Wait, Verb.WaitFor});

    public final void reset() {
        this.seq.clear();
    }

    public final boolean feed(Verb verb, boolean ok) {
        if (verb == Verb.DoEach) {
            this.disarmed = true;
        }
        if (verb == null || !ok || !COUNTED.contains(verb)) {
            reset();
            return false;
        }
        this.seq.addLast(verb);
        while (this.seq.size() > 15) {
            this.seq.removeFirst();
        }
        if (this.fired || this.disarmed || !repeating()) {
            return false;
        }
        this.fired = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0063 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private final boolean repeating() {
        List list;
        Iterator it;
        boolean z;
        int i = 2;
        while (true) {
            int i2 = 0;
            if (i >= 6) {
                return false;
            }
            int i3 = i * 3;
            if (this.seq.size() >= i3) {
                List listTakeLast = CollectionsKt.takeLast(CollectionsKt.toList(this.seq), i3);
                List listTake = CollectionsKt.take(listTakeLast, i);
                List listChunked = CollectionsKt.chunked(listTakeLast, i);
                if ((listChunked instanceof Collection) && listChunked.isEmpty()) {
                    list = listTake;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        int i4 = 0;
                        while (it.hasNext()) {
                            if (((Verb) it.next()) == Verb.Back) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                            }
                        }
                        i2 = i4;
                    } else {
                        it = list.iterator();
                        int i5 = 0;
                        while (it.hasNext()) {
                            if (((Verb) it.next()) == Verb.Back) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                            }
                        }
                        i2 = i5;
                    }
                    if (i2 == 1) {
                        continue;
                    }
                } else {
                    Iterator it2 = listChunked.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!Intrinsics.areEqual((List) it2.next(), listTake)) {
                            }
                        } else {
                            list = listTake;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                int i6 = 0;
                                while (it.hasNext()) {
                                    if (((Verb) it.next()) == Verb.Back) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (!z && (i6 = i6 + 1) < 0) {
                                        CollectionsKt.throwCountOverflow();
                                    }
                                }
                                i2 = i6;
                            }
                            if (i2 == 1 && listTake.contains(Verb.Tap)) {
                                return true;
                            }
                        }
                    }
                }
            }
            i++;
        }
    }
}
