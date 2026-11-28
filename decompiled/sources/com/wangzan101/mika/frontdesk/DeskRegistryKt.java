package com.wangzan101.mika.frontdesk;

import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.SteerState;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\\\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000326\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0000¨\u0006\u000f"}, d2 = {"steerLocally", "", "words", "", "steer", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "text", "messageId", "", "notes", "Lkotlin/Function0;", "", "Lcom/wangzan101/mika/task/SteerNote;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeskRegistryKt {

    /* JADX INFO: compiled from: DeskRegistry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SteerState.values().length];
            try {
                iArr[SteerState.Cancelled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SteerState.Withdrawn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean steerLocally(String words, Function2<? super String, ? super String, Unit> steer, Function0<? extends List<SteerNote>> notes) {
        Object next;
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(steer, "steer");
        Intrinsics.checkNotNullParameter(notes, "notes");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        steer.invoke(words, string);
        Iterator<T> it = notes.invoke().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SteerNote) next).getId(), string));
        SteerNote steerNote = (SteerNote) next;
        SteerState state = steerNote != null ? steerNote.getState() : null;
        int i = state == null ? -1 : WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        return (i == -1 || i == 1 || i == 2) ? false : true;
    }
}
