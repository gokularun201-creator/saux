package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Interfaces.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001BW\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u001e\u0010\f\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR(\u0010\f\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ActionTarget;", "", "args", "Lkotlinx/serialization/json/JsonObject;", "aimed", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "bySight", "", "seen", "", "readAgeMs", "", "look", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "<init>", "(Lkotlinx/serialization/json/JsonObject;Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;ZLjava/lang/String;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "getArgs", "()Lkotlinx/serialization/json/JsonObject;", "getAimed", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "getBySight", "()Z", "getSeen", "()Ljava/lang/String;", "getReadAgeMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "Lkotlin/jvm/functions/Function1;", MainScreenWatch.KEY_NOW, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionTarget {
    private final ScreenSnapshot aimed;
    private final JsonObject args;
    private final boolean bySight;
    private final Function1<Continuation<? super ScreenSnapshot>, Object> look;
    private final Long readAgeMs;
    private final String seen;

    /* JADX WARN: Multi-variable type inference failed */
    public ActionTarget(JsonObject args, ScreenSnapshot screenSnapshot, boolean z, String str, Long l, Function1<? super Continuation<? super ScreenSnapshot>, ? extends Object> look) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(look, "look");
        this.args = args;
        this.aimed = screenSnapshot;
        this.bySight = z;
        this.seen = str;
        this.readAgeMs = l;
        this.look = look;
    }

    public final JsonObject getArgs() {
        return this.args;
    }

    public final ScreenSnapshot getAimed() {
        return this.aimed;
    }

    public final boolean getBySight() {
        return this.bySight;
    }

    public final String getSeen() {
        return this.seen;
    }

    public final Long getReadAgeMs() {
        return this.readAgeMs;
    }

    public final Object now(Continuation<? super ScreenSnapshot> continuation) {
        return this.look.invoke(continuation);
    }
}
