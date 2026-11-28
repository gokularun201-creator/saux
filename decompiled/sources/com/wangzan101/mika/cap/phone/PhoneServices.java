package com.wangzan101.mika.cap.phone;

import android.content.Context;
import com.wangzan101.mika.cap.phone.setup.BuiltinShellManager;
import com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery;
import com.wangzan101.mika.cap.phone.setup.PairingChannel;
import com.wangzan101.mika.cap.phone.setup.PairingCoordinator;
import com.wangzan101.mika.cap.phone.setup.PhoneSetupPrompt;
import com.wangzan101.mika.cap.phone.shell.BuiltinShellConnection;
import com.wangzan101.mika.cap.phone.shell.HelperHub;
import com.wangzan101.mika.cap.phone.shell.SharedShell;
import com.wangzan101.mika.cap.phone.shell.ShellBinding;
import com.wangzan101.mika.cap.phone.sms.SmsLoginRuntime;
import com.wangzan101.mika.core.device.shell.BuiltinShellControl;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.settings.RecoverySettings;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneServices.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 22\u00020\u0001:\u000212B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0011\u001a\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001b\u0010(\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0011\u001a\u0004\b*\u0010+R\u0011\u0010-\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/wangzan101/mika/cap/phone/PhoneServices;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "hub", "Lcom/wangzan101/mika/cap/phone/shell/HelperHub;", "getHub", "()Lcom/wangzan101/mika/cap/phone/shell/HelperHub;", "smsLogin", "Lcom/wangzan101/mika/cap/phone/sms/SmsLoginRuntime;", "getSmsLogin", "()Lcom/wangzan101/mika/cap/phone/sms/SmsLoginRuntime;", "smsLogin$delegate", "Lkotlin/Lazy;", "shellManager", "Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellManager;", "getShellManager", "()Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellManager;", "shellControl", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;", "getShellControl", "()Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;", "recoverySettings", "Lcom/wangzan101/mika/settings/RecoverySettings;", "getRecoverySettings", "()Lcom/wangzan101/mika/settings/RecoverySettings;", "recoverySettings$delegate", "recovery", "Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellRecovery;", "getRecovery", "()Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellRecovery;", "recovery$delegate", "sharedShell", "Lcom/wangzan101/mika/cap/phone/shell/SharedShell;", "getSharedShell", "()Lcom/wangzan101/mika/cap/phone/shell/SharedShell;", PairingChannel.LEGACY, "Lcom/wangzan101/mika/cap/phone/setup/PairingCoordinator;", "getPairing", "()Lcom/wangzan101/mika/cap/phone/setup/PairingCoordinator;", "pairing$delegate", "setupPrompt", "Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt;", "getSetupPrompt", "()Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt;", "Owner", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneServices {
    private final Context app;
    private final HelperHub hub;

    /* JADX INFO: renamed from: pairing$delegate, reason: from kotlin metadata */
    private final Lazy pairing;

    /* JADX INFO: renamed from: recovery$delegate, reason: from kotlin metadata */
    private final Lazy recovery;

    /* JADX INFO: renamed from: recoverySettings$delegate, reason: from kotlin metadata */
    private final Lazy recoverySettings;
    private final PhoneSetupPrompt setupPrompt;
    private final SharedShell sharedShell;
    private final BuiltinShellManager shellManager;

    /* JADX INFO: renamed from: smsLogin$delegate, reason: from kotlin metadata */
    private final Lazy smsLogin;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PhoneServices.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/phone/PhoneServices$Owner;", "", "phone", "Lcom/wangzan101/mika/cap/phone/PhoneServices;", "getPhone", "()Lcom/wangzan101/mika/cap/phone/PhoneServices;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Owner {
        PhoneServices getPhone();
    }

    public PhoneServices(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context app = context.getApplicationContext();
        this.app = app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        HelperHub helperHub = new HelperHub(app, null, null, 6, null);
        this.hub = helperHub;
        this.smsLogin = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.PhoneServices$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.smsLogin_delegate$lambda$0(this.f$0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.shellManager = new BuiltinShellManager(app, helperHub, new Function0() { // from class: com.wangzan101.mika.cap.phone.PhoneServices$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.shellManager$lambda$1(this.f$0);
            }
        });
        this.recoverySettings = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.PhoneServices$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.recoverySettings_delegate$lambda$2(this.f$0);
            }
        });
        this.recovery = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.PhoneServices$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.recovery_delegate$lambda$3(this.f$0);
            }
        });
        this.sharedShell = new SharedShell(new Function0() { // from class: com.wangzan101.mika.cap.phone.PhoneServices$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.sharedShell$lambda$5(this.f$0);
            }
        });
        this.pairing = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.PhoneServices$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.pairing_delegate$lambda$6(this.f$0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.setupPrompt = new PhoneSetupPrompt(app);
    }

    public final HelperHub getHub() {
        return this.hub;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmsLoginRuntime smsLogin_delegate$lambda$0(PhoneServices phoneServices) {
        Context app = phoneServices.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new SmsLoginRuntime(app);
    }

    public final SmsLoginRuntime getSmsLogin() {
        return (SmsLoginRuntime) this.smsLogin.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecoveryConsent shellManager$lambda$1(PhoneServices phoneServices) {
        return phoneServices.getRecoverySettings().getConsent().getValue();
    }

    public final BuiltinShellManager getShellManager() {
        return this.shellManager;
    }

    public final BuiltinShellControl getShellControl() {
        return this.shellManager.getEngine();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecoverySettings recoverySettings_delegate$lambda$2(PhoneServices phoneServices) {
        RecoverySettings.Companion companion = RecoverySettings.INSTANCE;
        Context app = phoneServices.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new RecoverySettings(companion.prefs(app));
    }

    public final RecoverySettings getRecoverySettings() {
        return (RecoverySettings) this.recoverySettings.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BuiltinShellRecovery recovery_delegate$lambda$3(PhoneServices phoneServices) {
        Context app = phoneServices.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new BuiltinShellRecovery(app, phoneServices.shellManager.getCommandRunner(), phoneServices.getRecoverySettings(), phoneServices.getShellControl());
    }

    public final BuiltinShellRecovery getRecovery() {
        return (BuiltinShellRecovery) this.recovery.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShellBinding sharedShell$lambda$5(final PhoneServices phoneServices) {
        return new BuiltinShellConnection(phoneServices.hub, new Function0() { // from class: com.wangzan101.mika.cap.phone.PhoneServices$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.sharedShell$lambda$5$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedShell$lambda$5$lambda$4(PhoneServices phoneServices) {
        phoneServices.shellManager.need();
        return Unit.INSTANCE;
    }

    public final SharedShell getSharedShell() {
        return this.sharedShell;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PairingCoordinator pairing_delegate$lambda$6(PhoneServices phoneServices) {
        Context app = phoneServices.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new PairingCoordinator(app, phoneServices.getShellControl());
    }

    public final PairingCoordinator getPairing() {
        return (PairingCoordinator) this.pairing.getValue();
    }

    public final PhoneSetupPrompt getSetupPrompt() {
        return this.setupPrompt;
    }

    /* JADX INFO: compiled from: PhoneServices.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/PhoneServices$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/cap/phone/PhoneServices;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PhoneServices of(Context context) {
            PhoneServices phone;
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            Owner owner = applicationContext instanceof Owner ? (Owner) applicationContext : null;
            if (owner == null || (phone = owner.getPhone()) == null) {
                throw new IllegalStateException(("the Application (" + context.getApplicationContext().getClass().getName() + ") must implement PhoneServices.Owner to give the phone's shared services").toString());
            }
            return phone;
        }
    }
}
