package com.wangzan101.mika.ui.theme;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tokens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/ui/theme/MikaShapes;", "", "<init>", "()V", "Micro", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getMicro", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "Card", "getCard", "Chip", "getChip", "Sheet", "getSheet", "SheetTop", "getSheetTop", "UserBubble", "getUserBubble", "AnswerBubble", "getAnswerBubble", "AnswerBubbleJoined", "getAnswerBubbleJoined", "Button", "getButton", "Tile", "getTile", "Composer", "getComposer", "Pill", "getPill", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaShapes {
    public static final int $stable = 0;
    public static final MikaShapes INSTANCE = new MikaShapes();
    private static final RoundedCornerShape Micro = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9234getMicroD9Ej5fM());
    private static final RoundedCornerShape Card = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9231getCardD9Ej5fM());
    private static final RoundedCornerShape Chip = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9233getChipD9Ej5fM());
    private static final RoundedCornerShape Sheet = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9235getSheetD9Ej5fM());
    private static final RoundedCornerShape SheetTop = RoundedCornerShapeKt.m968RoundedCornerShapea9UjIt4$default(MikaRadius.INSTANCE.m9228getBubbleD9Ej5fM(), MikaRadius.INSTANCE.m9228getBubbleD9Ej5fM(), 0.0f, 0.0f, 12, null);
    private static final RoundedCornerShape UserBubble = RoundedCornerShapeKt.m967RoundedCornerShapea9UjIt4(MikaRadius.INSTANCE.m9232getChatBubbleD9Ej5fM(), MikaRadius.INSTANCE.m9232getChatBubbleD9Ej5fM(), MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM(), MikaRadius.INSTANCE.m9232getChatBubbleD9Ej5fM());
    private static final RoundedCornerShape AnswerBubble = RoundedCornerShapeKt.m967RoundedCornerShapea9UjIt4(MikaRadius.INSTANCE.m9232getChatBubbleD9Ej5fM(), MikaRadius.INSTANCE.m9232getChatBubbleD9Ej5fM(), MikaRadius.INSTANCE.m9232getChatBubbleD9Ej5fM(), MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM());
    private static final RoundedCornerShape AnswerBubbleJoined = RoundedCornerShapeKt.m967RoundedCornerShapea9UjIt4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM(), MikaRadius.INSTANCE.m9232getChatBubbleD9Ej5fM(), MikaRadius.INSTANCE.m9232getChatBubbleD9Ej5fM(), MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM());
    private static final RoundedCornerShape Button = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9230getButtonD9Ej5fM());
    private static final RoundedCornerShape Tile = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9236getTileD9Ej5fM());
    private static final RoundedCornerShape Composer = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9235getSheetD9Ej5fM());
    private static final RoundedCornerShape Pill = RoundedCornerShapeKt.getCircleShape();

    private MikaShapes() {
    }

    public final RoundedCornerShape getMicro() {
        return Micro;
    }

    public final RoundedCornerShape getCard() {
        return Card;
    }

    public final RoundedCornerShape getChip() {
        return Chip;
    }

    public final RoundedCornerShape getSheet() {
        return Sheet;
    }

    public final RoundedCornerShape getSheetTop() {
        return SheetTop;
    }

    public final RoundedCornerShape getUserBubble() {
        return UserBubble;
    }

    public final RoundedCornerShape getAnswerBubble() {
        return AnswerBubble;
    }

    public final RoundedCornerShape getAnswerBubbleJoined() {
        return AnswerBubbleJoined;
    }

    public final RoundedCornerShape getButton() {
        return Button;
    }

    public final RoundedCornerShape getTile() {
        return Tile;
    }

    public final RoundedCornerShape getComposer() {
        return Composer;
    }

    public final RoundedCornerShape getPill() {
        return Pill;
    }
}
