package com.wangzan101.mika.core.run.record;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.tool.Verb;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Playback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000212BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBQ\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\u0006\u0010\u001c\u001a\u00020\nJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010\"\u001a\u00020\nHÆ\u0003JN\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/run/record/PlaybackMark;", "", "kind", "", "x", "", "y", "endX", "endY", "approximate", "", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKind", "()Ljava/lang/String;", "getX", "()I", "getY", "getEndX", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEndY", "getApproximate", "()Z", "valid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;Z)Lcom/wangzan101/mika/core/run/record/PlaybackMark;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class PlaybackMark {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean approximate;
    private final Integer endX;
    private final Integer endY;
    private final String kind;
    private final int x;
    private final int y;

    public static /* synthetic */ PlaybackMark copy$default(PlaybackMark playbackMark, String str, int i, int i2, Integer num, Integer num2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = playbackMark.kind;
        }
        if ((i3 & 2) != 0) {
            i = playbackMark.x;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = playbackMark.y;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            num = playbackMark.endX;
        }
        Integer num3 = num;
        if ((i3 & 16) != 0) {
            num2 = playbackMark.endY;
        }
        Integer num4 = num2;
        if ((i3 & 32) != 0) {
            z = playbackMark.approximate;
        }
        return playbackMark.copy(str, i4, i5, num3, num4, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getEndX() {
        return this.endX;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getEndY() {
        return this.endY;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getApproximate() {
        return this.approximate;
    }

    public final PlaybackMark copy(String kind, int x, int y, Integer endX, Integer endY, boolean approximate) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new PlaybackMark(kind, x, y, endX, endY, approximate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackMark)) {
            return false;
        }
        PlaybackMark playbackMark = (PlaybackMark) other;
        return Intrinsics.areEqual(this.kind, playbackMark.kind) && this.x == playbackMark.x && this.y == playbackMark.y && Intrinsics.areEqual(this.endX, playbackMark.endX) && Intrinsics.areEqual(this.endY, playbackMark.endY) && this.approximate == playbackMark.approximate;
    }

    public int hashCode() {
        int iHashCode = ((((this.kind.hashCode() * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31;
        Integer num = this.endX;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.endY;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.approximate);
    }

    public String toString() {
        return "PlaybackMark(kind=" + this.kind + ", x=" + this.x + ", y=" + this.y + ", endX=" + this.endX + ", endY=" + this.endY + ", approximate=" + this.approximate + ")";
    }

    public /* synthetic */ PlaybackMark(int i, String str, int i2, int i3, Integer num, Integer num2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, PlaybackMark$$serializer.INSTANCE.getDescriptor());
        }
        this.kind = str;
        this.x = i2;
        this.y = i3;
        if ((i & 8) == 0) {
            this.endX = null;
        } else {
            this.endX = num;
        }
        if ((i & 16) == 0) {
            this.endY = null;
        } else {
            this.endY = num2;
        }
        if ((i & 32) == 0) {
            this.approximate = false;
        } else {
            this.approximate = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(PlaybackMark self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.kind);
        output.encodeIntElement(serialDesc, 1, self.x);
        output.encodeIntElement(serialDesc, 2, self.y);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.endX != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.endX);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.endY != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.endY);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.approximate) {
            output.encodeBooleanElement(serialDesc, 5, self.approximate);
        }
    }

    public PlaybackMark(String kind, int i, int i2, Integer num, Integer num2, boolean z) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.x = i;
        this.y = i2;
        this.endX = num;
        this.endY = num2;
        this.approximate = z;
    }

    public /* synthetic */ PlaybackMark(String str, int i, int i2, Integer num, Integer num2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, (i3 & 8) != 0 ? null : num, (i3 & 16) != 0 ? null : num2, (i3 & 32) != 0 ? false : z);
    }

    public final boolean getApproximate() {
        return this.approximate;
    }

    public final Integer getEndX() {
        return this.endX;
    }

    public final Integer getEndY() {
        return this.endY;
    }

    public final String getKind() {
        return this.kind;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final boolean valid() {
        int i;
        int i2 = this.x;
        if (i2 < 0 || i2 >= 1000 || (i = this.y) < 0 || i >= 1000) {
            return false;
        }
        String str = this.kind;
        if (Intrinsics.areEqual(str, "tap")) {
            if (this.endX != null || this.endY != null) {
                return false;
            }
        } else {
            if (!Intrinsics.areEqual(str, "swipe")) {
                return false;
            }
            IntRange intRange = new IntRange(0, 999);
            Integer num = this.endX;
            if (num == null || !intRange.contains(num.intValue())) {
                return false;
            }
            IntRange intRange2 = new IntRange(0, 999);
            Integer num2 = this.endY;
            if (num2 == null || !intRange2.contains(num2.intValue())) {
                return false;
            }
            int i3 = this.x;
            Integer num3 = this.endX;
            if (num3 != null && i3 == num3.intValue()) {
                int i4 = this.y;
                Integer num4 = this.endY;
                if (num4 != null && i4 == num4.intValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: compiled from: Playback.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/run/record/PlaybackMark$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/core/run/record/PlaybackMark;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "args", "Lkotlinx/serialization/json/JsonObject;", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: Playback.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Verb.values().length];
                try {
                    iArr[Verb.Tap.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Verb.Swipe.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Verb.Scroll.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PlaybackMark> serializer() {
            return PlaybackMark$$serializer.INSTANCE;
        }

        private static final Integer of$n(JsonObject jsonObject, String str) {
            Integer intOrNull;
            int iIntValue;
            Object obj = jsonObject.get((Object) str);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null) {
                return null;
            }
            if (jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null || (iIntValue = intOrNull.intValue()) < 0 || iIntValue >= 1000) {
                return null;
            }
            return intOrNull;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0025  */
        public final PlaybackMark of(Verb verb, JsonObject args, UiElement element, ScreenSnapshot screen) {
            PlaybackMark playbackMark;
            int i;
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(verb, "verb");
            Intrinsics.checkNotNullParameter(args, "args");
            int i2 = WhenMappings.$EnumSwitchMapping$0[verb.ordinal()];
            int i3 = 0;
            if (i2 == 1) {
                Integer numOf$n = of$n(args, "x");
                if (numOf$n == null) {
                    numOf$n = (element == null || screen == null) ? null : Integer.valueOf(ScreenPortKt.normalize(element.getCenterX(), screen.getWidth()));
                }
                Integer numOf$n2 = of$n(args, "y");
                if (numOf$n2 == null) {
                    numOf$n2 = (element == null || screen == null) ? null : Integer.valueOf(ScreenPortKt.normalize(element.getCenterY(), screen.getHeight()));
                }
                if (numOf$n == null || numOf$n2 == null) {
                    playbackMark = null;
                } else {
                    playbackMark = new PlaybackMark("tap", numOf$n.intValue(), numOf$n2.intValue(), (Integer) null, (Integer) null, of$n(args, "x") == null || of$n(args, "y") == null, 24, (DefaultConstructorMarker) null);
                }
            } else if (i2 == 2) {
                Integer numOf$n3 = of$n(args, "startX");
                Integer numOf$n4 = of$n(args, "startY");
                Integer numOf$n5 = of$n(args, "endX");
                Integer numOf$n6 = of$n(args, "endY");
                if (numOf$n3 == null || numOf$n4 == null || numOf$n5 == null || numOf$n6 == null) {
                    playbackMark = null;
                } else {
                    playbackMark = new PlaybackMark("swipe", numOf$n3.intValue(), numOf$n4.intValue(), numOf$n5, numOf$n6, false, 32, (DefaultConstructorMarker) null);
                }
            } else if (i2 != 3) {
                playbackMark = null;
            } else {
                Object obj = args.get("direction");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                Object obj2 = args.get("amount");
                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                int iIntValue = (jsonPrimitive2 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) ? 3 : intOrNull.intValue();
                if (!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{"up", "down", "left", "right"}), content) || 1 > iIntValue || iIntValue >= 21) {
                    return null;
                }
                Integer numOf$n7 = of$n(args, "x");
                int iIntValue2 = numOf$n7 != null ? numOf$n7.intValue() : 500;
                Integer numOf$n8 = of$n(args, "y");
                int iIntValue3 = numOf$n8 != null ? numOf$n8.intValue() : 500;
                int iMin = Math.min(650, iIntValue * 100);
                if (Intrinsics.areEqual(content, "left")) {
                    i = iMin;
                } else {
                    i = Intrinsics.areEqual(content, "right") ? -iMin : 0;
                }
                if (Intrinsics.areEqual(content, "up")) {
                    i3 = iMin;
                } else if (Intrinsics.areEqual(content, "down")) {
                    i3 = -iMin;
                }
                double d = iIntValue2;
                double d2 = ((double) i) / 2.0d;
                double d3 = iIntValue3;
                double d4 = ((double) i3) / 2.0d;
                playbackMark = new PlaybackMark("swipe", of$bound(d - d2), of$bound(d3 - d4), Integer.valueOf(of$bound(d + d2)), Integer.valueOf(of$bound(d3 + d4)), true);
            }
            if (playbackMark == null || !playbackMark.valid()) {
                return null;
            }
            return playbackMark;
        }

        private static final int of$bound(double d) {
            return RangesKt.coerceIn(MathKt.roundToInt(d), 50, 949);
        }
    }
}
