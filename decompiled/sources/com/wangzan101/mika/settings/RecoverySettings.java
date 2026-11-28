package com.wangzan101.mika.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.wangzan101.mika.core.device.shell.A11yLoss;
import com.wangzan101.mika.core.device.shell.A11yLossRecord;
import com.wangzan101.mika.core.device.shell.RecoveryCapability;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.device.shell.RecoveryConsentStore;
import com.wangzan101.mika.core.device.shell.RestoreOutcome;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RecoverySettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u000eJ\b\u0010#\u001a\u00020\bH\u0002J\n\u0010$\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/settings/RecoverySettings;", "Lcom/wangzan101/mika/core/device/shell/RecoveryConsentStore;", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "_consent", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;", "consent", "Lkotlinx/coroutines/flow/StateFlow;", "getConsent", "()Lkotlinx/coroutines/flow/StateFlow;", "_lastRestore", "Lcom/wangzan101/mika/core/device/shell/RestoreOutcome;", "lastRestore", "getLastRestore", "_lastA11yLoss", "Lcom/wangzan101/mika/core/device/shell/A11yLossRecord;", "lastA11yLoss", "getLastA11yLoss", "v", "", "accessibilitySeen", "getAccessibilitySeen", "()Z", "setAccessibilitySeen", "(Z)V", "recordA11yLoss", "", "record", "readLoss", "save", "recordRestore", "outcome", "read", "readOutcome", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoverySettings implements RecoveryConsentStore {
    private static final String A11Y_LOSS = "a11y_loss";
    private static final String A11Y_LOSS_AT = "a11y_loss_at";
    private static final String A11Y_SEEN = "a11y_seen";
    private static final String DECLINED = "_declined";
    private static final String LAST_RESTORE = "last_restore";
    private static final String PREFS = "builtin_shell_recovery";
    private final MutableStateFlow<RecoveryConsent> _consent;
    private final MutableStateFlow<A11yLossRecord> _lastA11yLoss;
    private final MutableStateFlow<RestoreOutcome> _lastRestore;
    private final StateFlow<RecoveryConsent> consent;
    private final StateFlow<A11yLossRecord> lastA11yLoss;
    private final StateFlow<RestoreOutcome> lastRestore;
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Map<RecoveryCapability, String> KEYS = MapsKt.mapOf(TuplesKt.to(RecoveryCapability.Accessibility, "accessibility"), TuplesKt.to(RecoveryCapability.BatteryWhitelist, "battery_whitelist"), TuplesKt.to(RecoveryCapability.RestoreAfterReboot, "restore_after_reboot"), TuplesKt.to(RecoveryCapability.AutoWirelessDebugging, "auto_wireless_debugging"));

    public RecoverySettings(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
        MutableStateFlow<RecoveryConsent> MutableStateFlow = StateFlowKt.MutableStateFlow(read());
        this._consent = MutableStateFlow;
        this.consent = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<RestoreOutcome> MutableStateFlow2 = StateFlowKt.MutableStateFlow(readOutcome());
        this._lastRestore = MutableStateFlow2;
        this.lastRestore = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<A11yLossRecord> MutableStateFlow3 = StateFlowKt.MutableStateFlow(readLoss());
        this._lastA11yLoss = MutableStateFlow3;
        this.lastA11yLoss = FlowKt.asStateFlow(MutableStateFlow3);
    }

    @Override // com.wangzan101.mika.core.device.shell.RecoveryConsentStore
    public StateFlow<RecoveryConsent> getConsent() {
        return this.consent;
    }

    public final StateFlow<RestoreOutcome> getLastRestore() {
        return this.lastRestore;
    }

    public final StateFlow<A11yLossRecord> getLastA11yLoss() {
        return this.lastA11yLoss;
    }

    public final boolean getAccessibilitySeen() {
        return this.prefs.getBoolean(A11Y_SEEN, false);
    }

    public final void setAccessibilitySeen(boolean z) {
        if (z != getAccessibilitySeen()) {
            this.prefs.edit().putBoolean(A11Y_SEEN, z).apply();
        }
    }

    public final void recordA11yLoss(A11yLossRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.prefs.edit().putString(A11Y_LOSS, record.getLoss().name()).putLong(A11Y_LOSS_AT, record.getAtMs()).apply();
        this._lastA11yLoss.setValue(record);
    }

    private final A11yLossRecord readLoss() {
        A11yLoss next;
        String string = this.prefs.getString(A11Y_LOSS, null);
        if (string != null) {
            Iterator<A11yLoss> it = A11yLoss.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.name(), string));
            A11yLoss a11yLoss = next;
            if (a11yLoss != null) {
                return new A11yLossRecord(a11yLoss, this.prefs.getLong(A11Y_LOSS_AT, 0L));
            }
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.device.shell.RecoveryConsentStore
    public synchronized void save(RecoveryConsent consent) {
        Intrinsics.checkNotNullParameter(consent, "consent");
        RecoveryCapability recoveryCapability = RecoveryCapability.RestoreAfterReboot;
        boolean z = consent.isApplied(recoveryCapability) != this._consent.getValue().isApplied(recoveryCapability);
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        for (Map.Entry<RecoveryCapability, String> entry : KEYS.entrySet()) {
            RecoveryCapability key = entry.getKey();
            String value = entry.getValue();
            editorEdit.putBoolean(value, consent.isApplied(key));
            editorEdit.putBoolean(value + DECLINED, !consent.wants(key));
        }
        if (z) {
            editorEdit.remove(LAST_RESTORE);
        }
        editorEdit.commit();
        this._consent.setValue(consent);
        if (z) {
            this._lastRestore.setValue(null);
        }
    }

    public final void recordRestore(RestoreOutcome outcome) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this.prefs.edit().putString(LAST_RESTORE, outcome.name()).commit();
        this._lastRestore.setValue(outcome);
    }

    private final RecoveryConsent read() {
        Map<RecoveryCapability, String> map = KEYS;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<RecoveryCapability, String> entry : map.entrySet()) {
            if (this.prefs.getBoolean(entry.getValue(), false)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        Map<RecoveryCapability, String> map2 = KEYS;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<RecoveryCapability, String> entry2 : map2.entrySet()) {
            if (this.prefs.getBoolean(entry2.getValue() + DECLINED, false)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return new RecoveryConsent(setKeySet, linkedHashMap2.keySet());
    }

    private final RestoreOutcome readOutcome() {
        RestoreOutcome restoreOutcome = null;
        String string = this.prefs.getString(LAST_RESTORE, null);
        if (string == null) {
            return null;
        }
        for (RestoreOutcome restoreOutcome2 : RestoreOutcome.getEntries()) {
            if (Intrinsics.areEqual(restoreOutcome2.name(), string)) {
                restoreOutcome = restoreOutcome2;
                break;
            }
        }
        return restoreOutcome;
    }

    /* JADX INFO: compiled from: RecoverySettings.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/RecoverySettings$Companion;", "", "<init>", "()V", "PREFS", "", "KEYS", "", "Lcom/wangzan101/mika/core/device/shell/RecoveryCapability;", "DECLINED", "LAST_RESTORE", "A11Y_SEEN", "A11Y_LOSS", "A11Y_LOSS_AT", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SharedPreferences prefs(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(RecoverySettings.PREFS, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return sharedPreferences;
        }
    }
}
