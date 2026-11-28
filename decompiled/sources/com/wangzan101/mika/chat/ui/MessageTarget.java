package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.geometry.Rect;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.QuoteMessage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageMenu.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B:\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/chat/ui/MessageTarget;", "", "key", "", MainScreenWatch.KEY_FROM, "Lcom/wangzan101/mika/core/agent/QuoteMessage$From;", "text", "bounds", "Landroidx/compose/ui/geometry/Rect;", "lifted", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/agent/QuoteMessage$From;Ljava/lang/String;Landroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function2;)V", "getKey", "()Ljava/lang/String;", "getFrom", "()Lcom/wangzan101/mika/core/agent/QuoteMessage$From;", "getText", "getBounds", "()Landroidx/compose/ui/geometry/Rect;", "getLifted", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageTarget {
    public static final int $stable = 0;
    private final Rect bounds;
    private final QuoteMessage.From from;
    private final String key;
    private final Function2<Composer, Integer, Unit> lifted;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public MessageTarget(String key, QuoteMessage.From from, String text, Rect bounds, Function2<? super Composer, ? super Integer, Unit> lifted) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(lifted, "lifted");
        this.key = key;
        this.from = from;
        this.text = text;
        this.bounds = bounds;
        this.lifted = lifted;
    }

    public final String getKey() {
        return this.key;
    }

    public final QuoteMessage.From getFrom() {
        return this.from;
    }

    public final String getText() {
        return this.text;
    }

    public final Rect getBounds() {
        return this.bounds;
    }

    public final Function2<Composer, Integer, Unit> getLifted() {
        return this.lifted;
    }
}
