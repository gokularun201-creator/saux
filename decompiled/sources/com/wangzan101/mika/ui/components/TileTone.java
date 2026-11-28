package com.wangzan101.mika.ui.components;

import androidx.compose.ui.graphics.Color;
import com.wangzan101.mika.ui.theme.MikaColors;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Rows.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/ui/components/TileTone;", "", "<init>", "(Ljava/lang/String;I)V", "Neutral", "Accent", "Ok", "Warn", "Bad", "colors", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "c", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TileTone {
    Neutral,
    Accent,
    Ok,
    Warn,
    Bad;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: Rows.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TileTone.values().length];
            try {
                iArr[TileTone.Neutral.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TileTone.Accent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TileTone.Ok.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TileTone.Warn.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TileTone.Bad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<TileTone> getEntries() {
        return $ENTRIES;
    }

    public final Pair<Color, Color> colors(MikaColors c) {
        Intrinsics.checkNotNullParameter(c, "c");
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return TuplesKt.to(Color.m3832boximpl(c.getNeutralSoft()), Color.m3832boximpl(c.getInk()));
        }
        if (i == 2) {
            return TuplesKt.to(Color.m3832boximpl(c.getAccentSoft()), Color.m3832boximpl(c.getAccent()));
        }
        if (i == 3) {
            return TuplesKt.to(Color.m3832boximpl(c.getOkSoft()), Color.m3832boximpl(c.getOk()));
        }
        if (i == 4) {
            return TuplesKt.to(Color.m3832boximpl(c.getWarnSoft()), Color.m3832boximpl(c.getWarn()));
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return TuplesKt.to(Color.m3832boximpl(c.getBadSoft()), Color.m3832boximpl(c.getBad()));
    }
}
