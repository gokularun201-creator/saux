package com.wangzan101.mika.chat.ui;

import android.content.Intent;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyIdeas.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/chat/ui/Seed;", "", "id", "", "text", "", "intent", "Lkotlin/Function0;", "Landroid/content/Intent;", "fallback", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;ILkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getId", "()Ljava/lang/String;", "getText", "()I", "getIntent", "()Lkotlin/jvm/functions/Function0;", "getFallback", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class Seed {
    private final ImageVector fallback;
    private final String id;
    private final Function0<Intent> intent;
    private final int text;

    /* JADX WARN: Multi-variable type inference failed */
    public Seed(String id, int i, Function0<? extends Intent> intent, ImageVector fallback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        this.id = id;
        this.text = i;
        this.intent = intent;
        this.fallback = fallback;
    }

    public final ImageVector getFallback() {
        return this.fallback;
    }

    public final String getId() {
        return this.id;
    }

    public final Function0<Intent> getIntent() {
        return this.intent;
    }

    public final int getText() {
        return this.text;
    }
}
