package com.wangzan101.mika.setup.ui;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Onboarding.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/setup/ui/Onboarding;", "", "<init>", "()V", RootControl.KEY_START, "Lcom/wangzan101/mika/setup/ui/OnboardingStep;", "i", "Lcom/wangzan101/mika/setup/ui/Onboarding$Inputs;", HelperHandoff.KEY_NEXT, "step", "dot", "", "DOTS", "Inputs", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Onboarding {
    public static final int $stable = 0;
    public static final int DOTS = 3;
    public static final Onboarding INSTANCE = new Onboarding();

    /* JADX INFO: compiled from: Onboarding.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            try {
                iArr[OnboardingStep.Welcome.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OnboardingStep.Model.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OnboardingStep.Phone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: Onboarding.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/setup/ui/Onboarding$Inputs;", "", "hasMainModel", "", "modelSetupDone", "phoneNeeded", "phoneGuideSeen", "<init>", "(ZZZZ)V", "getHasMainModel", "()Z", "getModelSetupDone", "getPhoneNeeded", "getPhoneGuideSeen", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Inputs {
        public static final int $stable = 0;
        private final boolean hasMainModel;
        private final boolean modelSetupDone;
        private final boolean phoneGuideSeen;
        private final boolean phoneNeeded;

        public static /* synthetic */ Inputs copy$default(Inputs inputs, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
            if ((i & 1) != 0) {
                z = inputs.hasMainModel;
            }
            if ((i & 2) != 0) {
                z2 = inputs.modelSetupDone;
            }
            if ((i & 4) != 0) {
                z3 = inputs.phoneNeeded;
            }
            if ((i & 8) != 0) {
                z4 = inputs.phoneGuideSeen;
            }
            return inputs.copy(z, z2, z3, z4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getHasMainModel() {
            return this.hasMainModel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getModelSetupDone() {
            return this.modelSetupDone;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPhoneNeeded() {
            return this.phoneNeeded;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getPhoneGuideSeen() {
            return this.phoneGuideSeen;
        }

        public final Inputs copy(boolean hasMainModel, boolean modelSetupDone, boolean phoneNeeded, boolean phoneGuideSeen) {
            return new Inputs(hasMainModel, modelSetupDone, phoneNeeded, phoneGuideSeen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Inputs)) {
                return false;
            }
            Inputs inputs = (Inputs) other;
            return this.hasMainModel == inputs.hasMainModel && this.modelSetupDone == inputs.modelSetupDone && this.phoneNeeded == inputs.phoneNeeded && this.phoneGuideSeen == inputs.phoneGuideSeen;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.hasMainModel) * 31) + Boolean.hashCode(this.modelSetupDone)) * 31) + Boolean.hashCode(this.phoneNeeded)) * 31) + Boolean.hashCode(this.phoneGuideSeen);
        }

        public String toString() {
            return "Inputs(hasMainModel=" + this.hasMainModel + ", modelSetupDone=" + this.modelSetupDone + ", phoneNeeded=" + this.phoneNeeded + ", phoneGuideSeen=" + this.phoneGuideSeen + ")";
        }

        public Inputs(boolean z, boolean z2, boolean z3, boolean z4) {
            this.hasMainModel = z;
            this.modelSetupDone = z2;
            this.phoneNeeded = z3;
            this.phoneGuideSeen = z4;
        }

        public final boolean getHasMainModel() {
            return this.hasMainModel;
        }

        public final boolean getModelSetupDone() {
            return this.modelSetupDone;
        }

        public final boolean getPhoneNeeded() {
            return this.phoneNeeded;
        }

        public final boolean getPhoneGuideSeen() {
            return this.phoneGuideSeen;
        }
    }

    private Onboarding() {
    }

    public final OnboardingStep start(Inputs i) {
        Intrinsics.checkNotNullParameter(i, "i");
        if (!i.getHasMainModel() && !i.getModelSetupDone()) {
            return OnboardingStep.Welcome;
        }
        if (!i.getPhoneNeeded() || i.getPhoneGuideSeen()) {
            return null;
        }
        return OnboardingStep.Phone;
    }

    public final OnboardingStep next(OnboardingStep step, Inputs i) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(i, "i");
        int i2 = WhenMappings.$EnumSwitchMapping$0[step.ordinal()];
        if (i2 == 1) {
            return OnboardingStep.Model;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!i.getPhoneNeeded() || i.getPhoneGuideSeen()) {
            return null;
        }
        return OnboardingStep.Phone;
    }

    public final int dot(OnboardingStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        return step.ordinal();
    }
}
