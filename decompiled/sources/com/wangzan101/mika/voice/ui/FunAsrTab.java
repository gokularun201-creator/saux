package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.voice.BailianRegion;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LiveSpeechSetup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/ui/FunAsrTab;", "", "<init>", "(Ljava/lang/String;I)V", "Local", "Beijing", "Singapore", VoiceVendors.F_REGION, "Lcom/wangzan101/mika/voice/BailianRegion;", "getRegion", "()Lcom/wangzan101/mika/voice/BailianRegion;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum FunAsrTab {
    Local,
    Beijing,
    Singapore;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: LiveSpeechSetup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FunAsrTab.values().length];
            try {
                iArr[FunAsrTab.Local.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FunAsrTab.Beijing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FunAsrTab.Singapore.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<FunAsrTab> getEntries() {
        return $ENTRIES;
    }

    public final BailianRegion getRegion() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            return BailianRegion.Beijing;
        }
        if (i == 3) {
            return BailianRegion.Singapore;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: compiled from: LiveSpeechSetup.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/voice/ui/FunAsrTab$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/voice/ui/FunAsrTab;", "choice", "Lcom/wangzan101/mika/voice/SpeechChoice;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FunAsrTab of(SpeechChoice choice) {
            if (choice instanceof SpeechChoice.Bailian) {
                return ((SpeechChoice.Bailian) choice).getRegion() == BailianRegion.Singapore ? FunAsrTab.Singapore : FunAsrTab.Beijing;
            }
            return FunAsrTab.Local;
        }
    }
}
