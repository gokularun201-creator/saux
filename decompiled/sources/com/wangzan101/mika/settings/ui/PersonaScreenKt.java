package com.wangzan101.mika.settings.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.agent.TokenEstimate;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.prompt.PersonaPrompt;
import com.wangzan101.mika.core.prompt.PersonaStyle;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.settings.Persona;
import com.wangzan101.mika.settings.PersonaStore;
import com.wangzan101.mika.settings.PersonaStoreKt;
import com.wangzan101.mika.ui.components.ActionSheetKt;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.KeyboardDismissKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SheetAction;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: PersonaScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a1\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001aI\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u0018\u001a\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0002\u001a\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010 \u001a\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010'\u001a\u00020(H\u0002\u001a\u0010\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020+H\u0002\u001a\u0010\u0010,\u001a\u00020\"2\u0006\u0010*\u001a\u00020+H\u0002\u001a\u0010\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0002\u001a\u0018\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u00100\u001a\u00020\"H\u0002\"\u000e\u0010!\u001a\u00020\"X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u00061²\u0006\n\u00102\u001a\u000203X\u008a\u008e\u0002²\u0006\u0010\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d0%X\u008a\u0084\u0002²\u0006\f\u00105\u001a\u0004\u0018\u00010\rX\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u00108\u001a\u0004\u0018\u00010\rX\u008a\u008e\u0002²\u0006\u0012\u00109\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\u0010\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d0%X\u008a\u0084\u0002²\u0006\f\u00105\u001a\u0004\u0018\u00010\rX\u008a\u0084\u0002²\u0006\f\u0010:\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\f\u0010;\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u0004\u0018\u00010=X\u008a\u008e\u0002²\u0006\n\u0010>\u001a\u000203X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u000203X\u008a\u008e\u0002²\u0006\u0010\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d0%X\u008a\u0084\u0002²\u0006\f\u00105\u001a\u0004\u0018\u00010\rX\u008a\u0084\u0002"}, d2 = {"PersonaScreen", "", "store", "Lcom/wangzan101/mika/settings/PersonaStore;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/PersonaStore;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PersonaPage", "onManage", "(Lcom/wangzan101/mika/settings/PersonaStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ManagePersonas", "NameDialog", "initial", "", AppsAfterTask.KEY_NOTE, TerminalActivity.EXTRA_TITLE, "onSave", "Lkotlin/Function1;", "onDismiss", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "previewText", "Landroidx/compose/ui/text/AnnotatedString;", "layer", "own", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/AnnotatedString;", "reflow", "fixed", ShellService.KEY_COPY_SUMMARY, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Persona;", "(Lcom/wangzan101/mika/settings/Persona;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "personaSummaryValue", "(Lcom/wangzan101/mika/settings/PersonaStore;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "DEFAULT_LEVEL", "", "NAME_SLOT", "levelOptions", "", "Lcom/wangzan101/mika/settings/ui/StyleOption;", "style", "Lcom/wangzan101/mika/core/prompt/PersonaStyle;", "baseLabel", "base", "Lcom/wangzan101/mika/core/prompt/PersonaStyle$Base;", "baseAbout", "oneLine", "text", "clip", "max", "app_release", "managing", "", "personas", "activeId", PageDialog.PROMPT, "nickname", "picking", "leaving", "acting", "deleting", "naming", "Lcom/wangzan101/mika/settings/ui/Naming;", "preview", "name", "touched"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PersonaScreenKt {
    private static final int DEFAULT_LEVEL = 1;
    private static final String NAME_SLOT = "\u0001";

    /* JADX INFO: compiled from: PersonaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PersonaStyle.Base.values().length];
            try {
                iArr[PersonaStyle.Base.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PersonaStyle.Base.Crisp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PersonaStyle.Base.Warm.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PersonaStyle.Base.Playful.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePersonas$lambda$79(PersonaStore personaStore, Function0 function0, int i, Composer composer, int i2) {
        ManagePersonas(personaStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NameDialog$lambda$86(String str, String str2, String str3, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        NameDialog(str, str2, str3, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonaPage$lambda$41(PersonaStore personaStore, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        PersonaPage(personaStore, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonaScreen$lambda$10(PersonaStore personaStore, Function0 function0, int i, Composer composer, int i2) {
        PersonaScreen(personaStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PersonaScreen(final PersonaStore store, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(407682549);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(407682549, i3, -1, "com.wangzan101.mika.settings.ui.PersonaScreen (PersonaScreen.kt:67)");
            }
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonaScreenKt.PersonaScreen$lambda$1$lambda$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            if (!PersonaScreen$lambda$2(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(-896389981);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.PersonaScreen$lambda$9$lambda$8(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                PersonaPage(store, onBack, (Function0) objRememberedValue2, composerStartRestartGroup, i3 & WebSocketProtocol.PAYLOAD_SHORT);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-896538533);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged2 = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.PersonaScreen$lambda$5$lambda$4(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged3 = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.PersonaScreen$lambda$7$lambda$6(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                ManagePersonas(store, (Function0) objRememberedValue4, composerStartRestartGroup, i3 & 14);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonaScreenKt.PersonaScreen$lambda$10(store, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PersonaScreen$lambda$1$lambda$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean PersonaScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void PersonaScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonaScreen$lambda$5$lambda$4(MutableState mutableState) {
        PersonaScreen$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonaScreen$lambda$7$lambda$6(MutableState mutableState) {
        PersonaScreen$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonaScreen$lambda$9$lambda$8(MutableState mutableState) {
        PersonaScreen$lambda$3(mutableState, true);
        return Unit.INSTANCE;
    }

    private static final void PersonaPage(final PersonaStore personaStore, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Object next;
        PersonaStyle style;
        Object objMutableStateOf$default;
        Object obj;
        Composer composer2;
        Object next2;
        final MutableState mutableState;
        Composer composerStartRestartGroup = composer.startRestartGroup(577107020);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(personaStore) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(577107020, i3, -1, "com.wangzan101.mika.settings.ui.PersonaPage (PersonaScreen.kt:79)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            State stateCollectAsState = SnapshotStateKt.collectAsState(personaStore.getPersonas(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(personaStore.getActiveId(), null, composerStartRestartGroup, 0, 1);
            Iterator<T> it = PersonaPage$lambda$11(stateCollectAsState).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Persona) next).getId(), PersonaPage$lambda$12(stateCollectAsState2)));
            Persona persona = (Persona) next;
            if (persona == null || (style = persona.getStyle()) == null) {
                style = PersonaStyle.INSTANCE.getDEFAULT();
            }
            PersonaStyle personaStyle = style;
            String prompt = persona != null ? persona.getPrompt() : null;
            String str = prompt == null ? "" : prompt;
            String nickname = persona != null ? persona.getNickname() : null;
            String str2 = nickname == null ? "" : nickname;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            String strStringResource = StringResources_androidKt.stringResource(R.string.persona_my_style, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.persona_save_failed, composerStartRestartGroup, 0);
            String id = persona != null ? persona.getId() : null;
            Integer numValueOf = persona != null ? Integer.valueOf(persona.getRevision()) : null;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(id) | composerStartRestartGroup.changed(numValueOf);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(personaStyle, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            String id2 = persona != null ? persona.getId() : null;
            Integer numValueOf2 = persona != null ? Integer.valueOf(persona.getRevision()) : null;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged2 = composerStartRestartGroup.changed(id2) | composerStartRestartGroup.changed(numValueOf2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            String id3 = persona != null ? persona.getId() : null;
            Integer numValueOf3 = persona != null ? Integer.valueOf(persona.getRevision()) : null;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged3 = composerStartRestartGroup.changed(id3) | composerStartRestartGroup.changed(numValueOf3);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str2, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue3;
            }
            MutableState mutableState4 = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonaScreenKt.PersonaPage$lambda$24$lambda$23();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            String str3 = str2;
            String str4 = str;
            final MutableState mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                obj = null;
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                obj = null;
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            final boolean z = (Intrinsics.areEqual(PersonaPage$lambda$15(mutableState2), personaStyle) && Intrinsics.areEqual(StringsKt.trim((CharSequence) PersonaPage$lambda$18(mutableState3)).toString(), str4) && Intrinsics.areEqual(StringsKt.trim((CharSequence) PersonaPage$lambda$21(mutableState4)).toString(), str3)) ? false : true;
            boolean z2 = PersonaPage$lambda$18(mutableState3).length() > 4000;
            boolean zNicknameAccepted = PersonaPrompt.INSTANCE.nicknameAccepted(PersonaPage$lambda$21(mutableState4));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i4 = i3 & 112;
            boolean z3 = i4 == 32;
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonaScreenKt.PersonaPage$lambda$31$lambda$30(function0, mutableState6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(z, (Function0) objRememberedValue6, composerStartRestartGroup, 0, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.persona_title, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged4 = composerStartRestartGroup.changed(z) | (i4 == 32);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonaScreenKt.PersonaPage$lambda$33$lambda$32(function0, z, mutableState6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            Object obj2 = obj;
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(strStringResource3, (Function0) objRememberedValue7, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1959650349, true, new C16483(persona, zNicknameAccepted, colors, z2, z, personaStore, strStringResource, mutableState2, mutableState3, mutableState4, function0, context, strStringResource2, stateCollectAsState, mutableState5, function1, mutableState6), composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            Iterator<T> it2 = levelOptions(PersonaPage$lambda$15(mutableState2)).iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = obj2;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((StyleOption) next2).getTag(), PersonaPage$lambda$25(mutableState5)));
            final StyleOption styleOption = (StyleOption) next2;
            composer2.startReplaceGroup(549242144);
            if (styleOption != null) {
                composer2.startReplaceGroup(5004770);
                boolean zChanged5 = composer2.changed(mutableState5);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.PersonaPage$lambda$37$lambda$36$lambda$35(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableLambdaKt.rememberComposableLambda(-2141063658, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$5$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i5) {
                        if ((i5 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2141063658, i5, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous>.<anonymous> (PersonaScreen.kt:189)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(styleOption.getTitle(), composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), ComposableLambdaKt.rememberComposableLambda(457880279, true, new PersonaScreenKt$PersonaPage$5$3(styleOption, mutableState2, mutableState5), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1238143080, true, new PersonaScreenKt$PersonaPage$5$4(mutableState5), composer2, 54), null, null, composer2, 28032, 98);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            Function0<Unit> function0PersonaPage$lambda$28 = PersonaPage$lambda$28(mutableState6);
            if (function0PersonaPage$lambda$28 != null) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState6;
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.PersonaPage$lambda$40$lambda$39$lambda$38(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                } else {
                    mutableState = mutableState6;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue9, null, ComposableSingletons$PersonaScreenKt.INSTANCE.m8476getLambda$2058289569$app_release(), ComposableSingletons$PersonaScreenKt.INSTANCE.getLambda$540654368$app_release(), ComposableLambdaKt.rememberComposableLambda(-1155368991, true, new PersonaScreenKt$PersonaPage$6$2(function0PersonaPage$lambda$28, mutableState, colors), composer2, 54), ComposableLambdaKt.rememberComposableLambda(1443574946, true, new PersonaScreenKt$PersonaPage$6$3(mutableState), composer2, 54), null, composer2, 224646, 66);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return PersonaScreenKt.PersonaPage$lambda$41(personaStore, function0, function1, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonaStyle PersonaPage$lambda$15(MutableState<PersonaStyle> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PersonaPage$lambda$18(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PersonaPage$lambda$21(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PersonaPage$lambda$24$lambda$23() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String PersonaPage$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final Function0<Unit> PersonaPage$lambda$28(MutableState<Function0<Unit>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PersonaPage$leave(boolean z, MutableState<Function0<Unit>> mutableState, Function0<Unit> function0) {
        if (z) {
            mutableState.setValue(function0);
        } else {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonaPage$lambda$31$lambda$30(Function0 function0, MutableState mutableState) {
        mutableState.setValue(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PersonaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C16483 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Persona $active;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $dirty;
        final /* synthetic */ MutableState<Function0<Unit>> $leaving$delegate;
        final /* synthetic */ String $myStyle;
        final /* synthetic */ MutableState<String> $nickname$delegate;
        final /* synthetic */ boolean $nicknameOk;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function0<Unit> $onManage;
        final /* synthetic */ State<List<Persona>> $personas$delegate;
        final /* synthetic */ MutableState<String> $picking$delegate;
        final /* synthetic */ MutableState<String> $prompt$delegate;
        final /* synthetic */ String $saveFailed;
        final /* synthetic */ PersonaStore $store;
        final /* synthetic */ MutableState<PersonaStyle> $style$delegate;
        final /* synthetic */ boolean $tooLong;

        /* JADX WARN: Multi-variable type inference failed */
        C16483(Persona persona, boolean z, MikaColors mikaColors, boolean z2, boolean z3, PersonaStore personaStore, String str, MutableState<PersonaStyle> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, Function0<Unit> function0, Context context, String str2, State<? extends List<Persona>> state, MutableState<String> mutableState4, Function0<Unit> function1, MutableState<Function0<Unit>> mutableState5) {
            this.$active = persona;
            this.$nicknameOk = z;
            this.$c = mikaColors;
            this.$tooLong = z2;
            this.$dirty = z3;
            this.$store = personaStore;
            this.$myStyle = str;
            this.$style$delegate = mutableState;
            this.$prompt$delegate = mutableState2;
            this.$nickname$delegate = mutableState3;
            this.$onBack = function0;
            this.$context = context;
            this.$saveFailed = str2;
            this.$personas$delegate = state;
            this.$picking$delegate = mutableState4;
            this.$onManage = function1;
            this.$leaving$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: PersonaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $nickname$delegate;

            AnonymousClass1(MutableState<String> mutableState) {
                this.$nickname$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1351843226, i, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous>.<anonymous> (PersonaScreen.kt:111)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.persona_nickname, composer, 0);
                String strPersonaPage$lambda$21 = PersonaScreenKt.PersonaPage$lambda$21(this.$nickname$delegate);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$nickname$delegate);
                final MutableState<String> mutableState = this.$nickname$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PersonaScreenKt.C16483.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strStringResource, strPersonaPage$lambda$21, (Function1) objRememberedValue, "Mika", true, 0, false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "persona-nickname"), null, null, null, null, composer, 100690944, 0, 7904);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PersonaScreenKt.PersonaPage$lambda$22(mutableState, StringsKt.replace$default(it, '\n', ' ', false, 4, (Object) null));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: PersonaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<PersonaStyle> $style$delegate;

            AnonymousClass2(MutableState<PersonaStyle> mutableState) {
                this.$style$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(PersonaStyle.Base base, MutableState mutableState) {
                PersonaScreenKt.PersonaPage$lambda$16(mutableState, PersonaStyle.copy$default(PersonaScreenKt.PersonaPage$lambda$15(mutableState), base, null, null, null, 14, null));
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1014090659, i, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous>.<anonymous> (PersonaScreen.kt:121)");
                }
                EnumEntries<PersonaStyle.Base> entries = PersonaStyle.Base.getEntries();
                final MutableState<PersonaStyle> mutableState = this.$style$delegate;
                int i2 = 0;
                int i3 = 0;
                for (PersonaStyle.Base base : entries) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final PersonaStyle.Base base2 = base;
                    String strStringResource = StringResources_androidKt.stringResource(PersonaScreenKt.baseLabel(base2), composer, i2);
                    int i5 = PersonaScreenKt.PersonaPage$lambda$15(mutableState).getBase() == base2 ? 1 : i2;
                    String strStringResource2 = StringResources_androidKt.stringResource(PersonaScreenKt.baseAbout(base2), composer, i2);
                    boolean z = i3 != 0 ? i2 : 1;
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged = composer.changed(mutableState) | composer.changed(base2.ordinal());
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PersonaScreenKt.C16483.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(base2, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(strStringResource, i5, (Function0) objRememberedValue, null, z, false, null, null, null, strStringResource2, null, composer, 0, 0, 1512);
                    i3 = i4;
                    mutableState = mutableState;
                    i2 = i2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$3, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PersonaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02393 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $picking$delegate;
            final /* synthetic */ MutableState<PersonaStyle> $style$delegate;

            C02393(MutableState<PersonaStyle> mutableState, MutableState<String> mutableState2) {
                this.$style$delegate = mutableState;
                this.$picking$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(StyleOption styleOption, MutableState mutableState) {
                PersonaScreenKt.PersonaPage$lambda$26(mutableState, styleOption.getTag());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Composer composer2 = composer;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1457689374, i, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous>.<anonymous> (PersonaScreen.kt:131)");
                }
                composer2.startReplaceGroup(680151379);
                List listLevelOptions = PersonaScreenKt.levelOptions(PersonaScreenKt.PersonaPage$lambda$15(this.$style$delegate));
                final MutableState<String> mutableState = this.$picking$delegate;
                int i2 = 0;
                int i3 = 0;
                for (Object obj : listLevelOptions) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final StyleOption styleOption = (StyleOption) obj;
                    String strStringResource = StringResources_androidKt.stringResource(styleOption.getTitle(), composer2, i2);
                    int i5 = i3 == 0 ? 1 : i2;
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChanged = composer2.changed(mutableState) | composer2.changedInstance(styleOption);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PersonaScreenKt.C16483.C02393.invoke$lambda$2$lambda$1$lambda$0(styleOption, mutableState);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, i5, 0L, null, null, null, 0L, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "persona-opt-" + styleOption.getTag()), 0, null, ComposableLambdaKt.rememberComposableLambda(2042154428, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$3$1$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                            invoke(rowScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer3, int i6) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i6 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2042154428, i6, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonaScreen.kt:136)");
                            }
                            RowsKt.RowValue(StringResources_androidKt.stringResource(styleOption.getChoices().get(styleOption.getSelected()).intValue(), composer3, 0), null, composer3, 0, 2);
                            RowsKt.RowChevron(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer, 6, 3072, 6644);
                    composer2 = composer;
                    i3 = i4;
                    mutableState = mutableState;
                    i2 = 0;
                }
                composer.endReplaceGroup();
                if (!PersonaScreenKt.PersonaPage$lambda$15(this.$style$delegate).isDefault()) {
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.persona_style_reset, composer, 0);
                    composer.startReplaceGroup(5004770);
                    boolean zChanged2 = composer.changed(this.$style$delegate);
                    final MutableState<PersonaStyle> mutableState2 = this.$style$delegate;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PersonaScreenKt.C16483.C02393.invoke$lambda$4$lambda$3(mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(null, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "persona-style-reset"), 0, null, null, composer, 6, 6, 14844);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3(MutableState mutableState) {
                PersonaScreenKt.PersonaPage$lambda$16(mutableState, PersonaStyle.INSTANCE.getDEFAULT());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$4, reason: invalid class name */
        /* JADX INFO: compiled from: PersonaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ MutableState<String> $prompt$delegate;

            AnonymousClass4(MikaColors mikaColors, MutableState<String> mutableState) {
                this.$c = mikaColors;
                this.$prompt$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PersonaScreenKt.PersonaPage$lambda$19(mutableState, it);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-365497889, i, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous>.<anonymous> (PersonaScreen.kt:151)");
                }
                Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(132), 0.0f, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(14));
                MikaColors mikaColors = this.$c;
                final MutableState<String> mutableState = this.$prompt$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684paddingVpY3zN4);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                composer.startReplaceGroup(-1390437368);
                if (PersonaScreenKt.PersonaPage$lambda$18(mutableState).length() == 0) {
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.persona_prompt_hint, composer, 0), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 0, 1572864, 65530);
                }
                composer.endReplaceGroup();
                String strPersonaPage$lambda$18 = PersonaScreenKt.PersonaPage$lambda$18(mutableState);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(mutableState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PersonaScreenKt.C16483.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                Modifier modifierTestTag = TestTagKt.testTag(KeyboardDismissKt.keepsKeyboard(SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(LocationRequestCompat.QUALITY_LOW_POWER), 0.0f, 2, null), composer, 6), "persona-prompt");
                TextStyle body = MikaType.INSTANCE.getBody();
                BasicTextFieldKt.BasicTextField(strPersonaPage$lambda$18, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : mikaColors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : TextDirection.INSTANCE.m6205getContents_7Xco(), (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) new SolidColor(mikaColors.getAccent(), null), (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composer, 0, 0, 49112);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(PersonaStore personaStore, String str, Function0 function0, Context context, String str2, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3) {
            if (Result.m9756isSuccessimpl(personaStore.m8353editActivegIAlus(str, new Function1() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PersonaScreenKt.C16483.invoke$lambda$2$lambda$1$lambda$0(mutableState, mutableState2, mutableState3, (Persona) obj);
                }
            }))) {
                function0.invoke();
            } else {
                Toast.makeText(context, str2, 0).show();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Persona invoke$lambda$2$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Persona it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.copy((60 & 1) != 0 ? it.id : null, (60 & 2) != 0 ? it.name : null, (60 & 4) != 0 ? it.description : null, (60 & 8) != 0 ? it.prompt : StringsKt.trim((CharSequence) PersonaScreenKt.PersonaPage$lambda$18(mutableState2)).toString(), (60 & 16) != 0 ? it.style : PersonaScreenKt.PersonaPage$lambda$15(mutableState), (60 & 32) != 0 ? it.nickname : StringsKt.trim((CharSequence) PersonaScreenKt.PersonaPage$lambda$21(mutableState3)).toString(), (60 & 64) != 0 ? it.revision : 0, (60 & 128) != 0 ? it.createdAt : 0L, (60 & 256) != 0 ? it.updatedAt : 0L, (60 & 512) != 0 ? it.builtin : false);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$6, reason: invalid class name */
        /* JADX INFO: compiled from: PersonaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ boolean $dirty;
            final /* synthetic */ MutableState<Function0<Unit>> $leaving$delegate;
            final /* synthetic */ Function0<Unit> $onManage;

            AnonymousClass6(boolean z, Function0<Unit> function0, MutableState<Function0<Unit>> mutableState) {
                this.$dirty = z;
                this.$onManage = function0;
                this.$leaving$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2106282144, i, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous>.<anonymous> (PersonaScreen.kt:179)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.persona_manage, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged = composer.changed(this.$dirty) | composer.changed(this.$onManage);
                final Function0<Unit> function0 = this.$onManage;
                final boolean z = this.$dirty;
                final MutableState<Function0<Unit>> mutableState = this.$leaving$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.C16483.AnonymousClass6.invoke$lambda$1$lambda$0(function0, z, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "persona-manage"), 0, null, ComposableSingletons$PersonaScreenKt.INSTANCE.m8473getLambda$1235456127$app_release(), composer, 3078, 3078, 6644);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function0 function0, boolean z, MutableState mutableState) {
                PersonaScreenKt.PersonaPage$leave(z, mutableState, function0);
                return Unit.INSTANCE;
            }
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1959650349, i, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous> (PersonaScreen.kt:107)");
            }
            composer.startReplaceGroup(-2028308323);
            if (this.$active != null && PersonaScreenKt.PersonaPage$lambda$11(this.$personas$delegate).size() > 1) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.persona_editing, new Object[]{this.$active.getName()}, composer, 0), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1351843226, true, new AnonymousClass1(this.$nickname$delegate), composer, 54), composer, 48, 1);
            if (this.$nicknameOk) {
                composer.startReplaceGroup(-2028292786);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.persona_nickname_about, composer, 0), null, 0L, composer, 0, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2028290405);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.persona_nickname_invalid, new Object[]{16}, composer, 0), null, this.$c.getBad(), composer, 0, 2);
                composer.endReplaceGroup();
            }
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.persona_style_base, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1014090659, true, new AnonymousClass2(this.$style$delegate), composer, 54), composer, 48, 1);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1457689374, true, new C02393(this.$style$delegate, this.$picking$delegate), composer, 54), composer, 48, 1);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.persona_prompt, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-365497889, true, new AnonymousClass4(this.$c, this.$prompt$delegate), composer, 54), composer, 48, 1);
            if (this.$tooLong) {
                composer.startReplaceGroup(-2028222722);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.persona_prompt_too_long, new Object[]{4000}, composer, 0), null, this.$c.getBad(), composer, 0, 2);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2028218864);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.persona_counter, new Object[]{Integer.valueOf(PersonaScreenKt.PersonaPage$lambda$18(this.$prompt$delegate).length()), Integer.valueOf(TokenEstimate.INSTANCE.of(PersonaScreenKt.PersonaPage$lambda$18(this.$prompt$delegate)))}, composer, 0), null, 0L, composer, 0, 6);
                composer.endReplaceGroup();
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.persona_empty_sub, composer, 0), null, 0L, composer, 0, 6);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.persona_applies_note, composer, 0), null, 0L, composer, 0, 6);
            String strStringResource = StringResources_androidKt.stringResource(R.string.save, composer, 0);
            ButtonSize buttonSize = ButtonSize.Medium;
            boolean z = this.$dirty && !this.$tooLong && this.$nicknameOk;
            float f = 12;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), 5, null), "persona-save");
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$store) | composer.changed(this.$myStyle) | composer.changed(this.$style$delegate) | composer.changed(this.$prompt$delegate) | composer.changed(this.$nickname$delegate) | composer.changed(this.$onBack) | composer.changedInstance(this.$context) | composer.changed(this.$saveFailed);
            final PersonaStore personaStore = this.$store;
            final String str = this.$myStyle;
            final Function0<Unit> function0 = this.$onBack;
            final Context context = this.$context;
            final String str2 = this.$saveFailed;
            final MutableState<PersonaStyle> mutableState = this.$style$delegate;
            final MutableState<String> mutableState2 = this.$prompt$delegate;
            final MutableState<String> mutableState3 = this.$nickname$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonaScreenKt.C16483.invoke$lambda$2$lambda$1(personaStore, str, function0, context, str2, mutableState, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, modifierTestTag, null, buttonSize, z, composer, 24960, 8);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2106282144, true, new AnonymousClass6(this.$dirty, this.$onManage, this.$leaving$delegate), composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonaPage$lambda$33$lambda$32(Function0 function0, boolean z, MutableState mutableState) {
        PersonaPage$leave(z, mutableState, function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonaPage$lambda$37$lambda$36$lambda$35(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonaPage$lambda$40$lambda$39$lambda$38(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void ManagePersonas(final PersonaStore personaStore, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Object next;
        int i3;
        SheetAction sheetAction;
        Composer composer2;
        final String str;
        final Context context;
        char c;
        SheetAction sheetAction2;
        final MutableState mutableState;
        Composer composer3;
        boolean z;
        Persona persona;
        final Function0<Unit> function1 = function0;
        Composer composerStartRestartGroup = composer.startRestartGroup(-69403739);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(personaStore) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
            function1 = function1;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-69403739, i2, -1, "com.wangzan101.mika.settings.ui.ManagePersonas (PersonaScreen.kt:231)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(personaStore.getPersonas(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(personaStore.getActiveId(), null, composerStartRestartGroup, 0, 1);
            Iterator<T> it = ManagePersonas$lambda$42(stateCollectAsState).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Persona) next).getId(), ManagePersonas$lambda$43(stateCollectAsState2)));
            final Persona persona2 = (Persona) next;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context2 = (Context) objConsume;
            String strStringResource = StringResources_androidKt.stringResource(R.string.persona_save_failed, composerStartRestartGroup, 0);
            final String strStringResource2 = StringResources_androidKt.stringResource(R.string.persona_copy_name, new Object[]{NAME_SLOT}, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonaScreenKt.ManagePersonas$lambda$55$lambda$54();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function0 function2 = (Function0) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState5 = mutableState4;
            String strStringResource3 = null;
            final MutableState mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, function2, composerStartRestartGroup, 3072, 6);
            boolean z2 = ManagePersonas$lambda$42(stateCollectAsState).size() >= 20;
            final boolean z3 = z2;
            int i4 = i2 & 112;
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.persona_manage, composerStartRestartGroup, 0), function0, null, null, null, ComposableLambdaKt.rememberComposableLambda(52243966, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt.ManagePersonas.1

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$ManagePersonas$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: PersonaScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02381 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Persona> $acting$delegate;
                    final /* synthetic */ State<String> $activeId$delegate;
                    final /* synthetic */ boolean $full;
                    final /* synthetic */ MutableState<Naming> $naming$delegate;
                    final /* synthetic */ State<List<Persona>> $personas$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    C02381(boolean z, State<? extends List<Persona>> state, MutableState<Persona> mutableState, State<String> state2, MutableState<Naming> mutableState2) {
                        this.$full = z;
                        this.$personas$delegate = state;
                        this.$acting$delegate = mutableState;
                        this.$activeId$delegate = state2;
                        this.$naming$delegate = mutableState2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2$lambda$1(Persona persona, MutableState mutableState) {
                        PersonaScreenKt.ManagePersonas$lambda$47(mutableState, persona);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-311773493, i, -1, "com.wangzan101.mika.settings.ui.ManagePersonas.<anonymous>.<anonymous> (PersonaScreen.kt:251)");
                        }
                        composer.startReplaceGroup(1033384584);
                        if (PersonaScreenKt.ManagePersonas$lambda$42(this.$personas$delegate).isEmpty()) {
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getSpark(), StringResources_androidKt.stringResource(R.string.persona_empty, composer, 0), StringResources_androidKt.stringResource(R.string.persona_empty_sub, composer, 0), true, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 3078, 0, 16368);
                        }
                        composer.endReplaceGroup();
                        Composer composer2 = composer;
                        composer2.startReplaceGroup(1033391513);
                        List listManagePersonas$lambda$42 = PersonaScreenKt.ManagePersonas$lambda$42(this.$personas$delegate);
                        final MutableState<Persona> mutableState = this.$acting$delegate;
                        final State<String> state = this.$activeId$delegate;
                        int i2 = 0;
                        for (Object obj : listManagePersonas$lambda$42) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final Persona persona = (Persona) obj;
                            String name = persona.getName();
                            String strSummary = PersonaScreenKt.summary(persona, composer2, 0);
                            if (strSummary.length() <= 0) {
                                strSummary = null;
                            }
                            String str = strSummary;
                            boolean z = i2 == 0;
                            composer2.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composer2.changedInstance(persona);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$ManagePersonas$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PersonaScreenKt.AnonymousClass1.C02381.invoke$lambda$3$lambda$2$lambda$1(persona, mutableState);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(null, name, str, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "persona-row"), 0, null, ComposableLambdaKt.rememberComposableLambda(1051582343, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$ManagePersonas$1$1$1$3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                    invoke(rowScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1051582343, i4, -1, "com.wangzan101.mika.settings.ui.ManagePersonas.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonaScreen.kt:258)");
                                    }
                                    if (Intrinsics.areEqual(persona.getId(), PersonaScreenKt.ManagePersonas$lambda$43(state))) {
                                        ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.persona_in_use, composer3, 0), PillTone.Accent, null, composer3, 48, 4);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer, 6, 3078, 6640);
                            composer2 = composer;
                            i2 = i3;
                            state = state;
                            mutableState = mutableState;
                        }
                        composer.endReplaceGroup();
                        if (!this.$full) {
                            ImageVector plus = MikaIcons.INSTANCE.getPlus();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.persona_new, composer, 0);
                            composer.startReplaceGroup(5004770);
                            final MutableState<Naming> mutableState2 = this.$naming$delegate;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$ManagePersonas$1$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PersonaScreenKt.AnonymousClass1.C02381.invoke$lambda$5$lambda$4(mutableState2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(plus, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "persona-new"), 0, null, null, composer, 805309446, 6, 14836);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
                        PersonaScreenKt.ManagePersonas$lambda$53(mutableState, Naming.New.INSTANCE);
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                    invoke(columnScope, composer4, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$ManagePersonas$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: PersonaScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Persona $active;
                    final /* synthetic */ String $layer;
                    final /* synthetic */ MutableState<Boolean> $preview$delegate;

                    AnonymousClass2(MutableState<Boolean> mutableState, String str, Persona persona) {
                        this.$preview$delegate = mutableState;
                        this.$layer = str;
                        this.$active = persona;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                        PersonaScreenKt.ManagePersonas$lambda$57(mutableState, !PersonaScreenKt.ManagePersonas$lambda$56(mutableState));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1755227463, i, -1, "com.wangzan101.mika.settings.ui.ManagePersonas.<anonymous>.<anonymous> (PersonaScreen.kt:274)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.persona_preview, composer, 0);
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(this.$preview$delegate);
                        final MutableState<Boolean> mutableState = this.$preview$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$ManagePersonas$1$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PersonaScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "persona-preview"), 0, null, ComposableSingletons$PersonaScreenKt.INSTANCE.getLambda$1861862456$app_release(), composer, 3078, 3078, 6644);
                        if (PersonaScreenKt.ManagePersonas$lambda$56(this.$preview$delegate)) {
                            float f = 16;
                            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(14), 2, null);
                            String str = this.$layer;
                            Persona persona = this.$active;
                            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.persona_preview_note, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
                            TextKt.m2376TextIbK3jfQ(PersonaScreenKt.previewText(str, PersonaPrompt.INSTANCE.content(persona.getPrompt(), persona.getStyle()), composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, MikaType.INSTANCE.getCaption(), composer, 48, 12582912, 131068);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer4, int i5) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i5 & 17) == 16 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(52243966, i5, -1, "com.wangzan101.mika.settings.ui.ManagePersonas.<anonymous> (PersonaScreen.kt:250)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-311773493, true, new C02381(z3, stateCollectAsState, mutableState2, stateCollectAsState2, mutableState5), composer4, 54), composer4, 48, 1);
                    composer4.startReplaceGroup(-1333127339);
                    if (z3) {
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.persona_limit, new Object[]{20}, composer4, 0), null, 0L, composer4, 0, 6);
                    }
                    composer4.endReplaceGroup();
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.persona_manage_note, composer4, 0), null, 0L, composer4, 0, 6);
                    Persona persona3 = persona2;
                    String strLayer = persona3 != null ? PersonaPrompt.INSTANCE.layer(persona3.getName(), persona3.getPrompt(), persona3.getStyle(), PersonaStoreKt.getAssistant(persona3)) : null;
                    if (strLayer != null) {
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1755227463, true, new AnonymousClass2(mutableState6, strLayer, persona2), composer4, 54), composer4, 48, 1);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, i4 | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            final Persona personaManagePersonas$lambda$46 = ManagePersonas$lambda$46(mutableState2);
            composerStartRestartGroup.startReplaceGroup(2022579333);
            if (personaManagePersonas$lambda$46 == null) {
                i4 = i4;
                mutableState = mutableState3;
                mutableState5 = mutableState5;
                composer2 = composerStartRestartGroup;
                str = strStringResource;
                context = context2;
                i3 = 0;
            } else {
                String name = personaManagePersonas$lambda$46.getName();
                SheetAction[] sheetActionArr = new SheetAction[4];
                composerStartRestartGroup.startReplaceGroup(2022581744);
                if (Intrinsics.areEqual(personaManagePersonas$lambda$46.getId(), ManagePersonas$lambda$43(stateCollectAsState2))) {
                    i3 = 0;
                    sheetAction = null;
                } else {
                    i3 = 0;
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.persona_use, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(personaStore) | composerStartRestartGroup.changedInstance(personaManagePersonas$lambda$46);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PersonaScreenKt.ManagePersonas$lambda$69$lambda$59$lambda$58(personaStore, personaManagePersonas$lambda$46);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetAction = new SheetAction(strStringResource4, null, false, (Function0) objRememberedValue5, 6, null);
                }
                composerStartRestartGroup.endReplaceGroup();
                sheetActionArr[i3] = sheetAction;
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.drawer_rename, composerStartRestartGroup, i3);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(personaManagePersonas$lambda$46);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.ManagePersonas$lambda$69$lambda$61$lambda$60(personaManagePersonas$lambda$46, mutableState5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                sheetActionArr[1] = new SheetAction(strStringResource5, null, false, (Function0) objRememberedValue6, 6, null);
                composerStartRestartGroup.startReplaceGroup(2022588990);
                if (z2) {
                    i4 = i4;
                    mutableState3 = mutableState3;
                    mutableState5 = mutableState5;
                    composer2 = composerStartRestartGroup;
                    str = strStringResource;
                    context = context2;
                    c = 2;
                    sheetAction2 = null;
                } else {
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.persona_copy, composerStartRestartGroup, i3);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    str = strStringResource;
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(context2) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changedInstance(personaStore) | composerStartRestartGroup.changedInstance(personaManagePersonas$lambda$46) | composerStartRestartGroup.changed(strStringResource2);
                    Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        context = context2;
                        c = 2;
                        composer2 = composerStartRestartGroup;
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PersonaScreenKt.ManagePersonas$lambda$69$lambda$64$lambda$63(personaStore, personaManagePersonas$lambda$46, strStringResource2, context, str);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue7);
                    } else {
                        context = context2;
                        composer2 = composerStartRestartGroup;
                        c = 2;
                    }
                    composer2.endReplaceGroup();
                    sheetAction2 = new SheetAction(strStringResource6, null, false, (Function0) objRememberedValue7, 6, null);
                }
                composer2.endReplaceGroup();
                sheetActionArr[c] = sheetAction2;
                String strStringResource7 = StringResources_androidKt.stringResource(R.string.confirm_delete, composer2, i3);
                composer2.startReplaceGroup(-1633490746);
                boolean zChangedInstance4 = composer2.changedInstance(personaManagePersonas$lambda$46);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (zChangedInstance4 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState3;
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.ManagePersonas$lambda$69$lambda$66$lambda$65(personaManagePersonas$lambda$46, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                } else {
                    mutableState = mutableState3;
                }
                composer2.endReplaceGroup();
                sheetActionArr[3] = new SheetAction(strStringResource7, null, true, (Function0) objRememberedValue8, 2, null);
                List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) sheetActionArr);
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.ManagePersonas$lambda$69$lambda$68$lambda$67(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                composer2.endReplaceGroup();
                ActionSheetKt.ActionSheet(name, listListOfNotNull, (Function0) objRememberedValue9, composer2, 384);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            final Naming namingManagePersonas$lambda$52 = ManagePersonas$lambda$52(mutableState5);
            composer2.startReplaceGroup(2022603288);
            if (namingManagePersonas$lambda$52 == null) {
                mutableState = mutableState;
                composer3 = composer2;
                z = true;
            } else {
                Naming.Rename rename = namingManagePersonas$lambda$52 instanceof Naming.Rename ? (Naming.Rename) namingManagePersonas$lambda$52 : null;
                String name2 = (rename == null || (persona = rename.getPersona()) == null) ? null : persona.getName();
                if (name2 == null) {
                    name2 = "";
                }
                String str2 = name2;
                composer2.startReplaceGroup(2022606509);
                boolean z4 = namingManagePersonas$lambda$52 instanceof Naming.New;
                if (z4) {
                    strStringResource3 = StringResources_androidKt.stringResource(R.string.persona_new_note, composer2, i3);
                }
                composer2.endReplaceGroup();
                String strStringResource8 = StringResources_androidKt.stringResource(z4 ? R.string.persona_new : R.string.drawer_rename, composer2, i3);
                composer2.startReplaceGroup(-1224400529);
                int i5 = (composer2.changedInstance(namingManagePersonas$lambda$52) ? 1 : 0) | (composer2.changedInstance(personaStore) ? 1 : 0);
                if (i4 == 32) {
                    i3 = 1;
                }
                boolean z5 = (((i5 | i3) | (composer2.changedInstance(context) ? 1 : 0)) == true ? 1 : 0) | (composer2.changed(str) ? 1 : 0);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (z5 != 0 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    final Context context3 = context;
                    final String str3 = str;
                    final MutableState mutableState7 = mutableState5;
                    Function1 function3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PersonaScreenKt.ManagePersonas$lambda$75$lambda$72$lambda$71(namingManagePersonas$lambda$52, personaStore, context3, str3, function0, mutableState7, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(function3);
                    objRememberedValue10 = function3;
                }
                Function1 function4 = (Function1) objRememberedValue10;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue11 = composer2.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState8 = mutableState5;
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.ManagePersonas$lambda$75$lambda$74$lambda$73(mutableState8);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue11);
                }
                composer2.endReplaceGroup();
                composer3 = composer2;
                z = true;
                NameDialog(str2, strStringResource3, strStringResource8, function4, (Function0) objRememberedValue11, composer3, CpioConstants.C_ISBLK);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            composer3.endReplaceGroup();
            final Persona personaManagePersonas$lambda$49 = ManagePersonas$lambda$49(mutableState);
            if (personaManagePersonas$lambda$49 != null) {
                composer3.startReplaceGroup(5004770);
                Object objRememberedValue12 = composer3.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonaScreenKt.ManagePersonas$lambda$78$lambda$77$lambda$76(mutableState);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue12);
                }
                composer3.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableLambdaKt.rememberComposableLambda(1307326653, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$ManagePersonas$4$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i6) {
                        if ((i6 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1307326653, i6, -1, "com.wangzan101.mika.settings.ui.ManagePersonas.<anonymous>.<anonymous> (PersonaScreen.kt:324)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.persona_delete_title, new Object[]{personaManagePersonas$lambda$49.getName()}, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), ComposableSingletons$PersonaScreenKt.INSTANCE.getLambda$324333276$app_release(), ComposableLambdaKt.rememberComposableLambda(-658660101, z, new PersonaScreenKt$ManagePersonas$4$3(personaStore, personaManagePersonas$lambda$49, mutableState), composer3, 54), ComposableLambdaKt.rememberComposableLambda(-1641653478, z, new PersonaScreenKt$ManagePersonas$4$4(mutableState), composer3, 54), null, composer3, 224646, 66);
                Unit unit5 = Unit.INSTANCE;
                Unit unit6 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonaScreenKt.ManagePersonas$lambda$79(personaStore, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Persona ManagePersonas$lambda$46(MutableState<Persona> mutableState) {
        return mutableState.getValue();
    }

    private static final Persona ManagePersonas$lambda$49(MutableState<Persona> mutableState) {
        return mutableState.getValue();
    }

    private static final Naming ManagePersonas$lambda$52(MutableState<Naming> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ManagePersonas$lambda$55$lambda$54() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ManagePersonas$lambda$56(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ManagePersonas$lambda$57(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void ManagePersonas$done(Context context, String str, Object obj) {
        if (Result.m9755isFailureimpl(obj)) {
            Toast.makeText(context, str, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePersonas$lambda$69$lambda$59$lambda$58(PersonaStore personaStore, Persona persona) {
        personaStore.setActive(persona.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePersonas$lambda$69$lambda$61$lambda$60(Persona persona, MutableState mutableState) {
        mutableState.setValue(new Naming.Rename(persona));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePersonas$lambda$69$lambda$64$lambda$63(PersonaStore personaStore, Persona persona, final String str, Context context, String str2) {
        ManagePersonas$done(context, str2, personaStore.m8352duplicategIAlus(persona.getId(), new Function1() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PersonaScreenKt.ManagePersonas$lambda$69$lambda$64$lambda$63$lambda$62(str, (String) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ManagePersonas$lambda$69$lambda$64$lambda$63$lambda$62(String str, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt.replace$default(str, NAME_SLOT, name, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePersonas$lambda$69$lambda$66$lambda$65(Persona persona, MutableState mutableState) {
        mutableState.setValue(persona);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePersonas$lambda$69$lambda$68$lambda$67(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePersonas$lambda$75$lambda$72$lambda$71(Naming naming, PersonaStore personaStore, Context context, String str, Function0 function0, MutableState mutableState, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (naming instanceof Naming.New) {
            Object objM8351createIoAF18A = personaStore.m8351createIoAF18A(name);
            ManagePersonas$done(context, str, objM8351createIoAF18A);
            if (Result.m9756isSuccessimpl(objM8351createIoAF18A)) {
                function0.invoke();
            }
            Result.m9748boximpl(objM8351createIoAF18A);
        } else {
            if (!(naming instanceof Naming.Rename)) {
                throw new NoWhenBranchMatchedException();
            }
            ManagePersonas$done(context, str, personaStore.m8354renamegIAlus(((Naming.Rename) naming).getPersona().getId(), name));
        }
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePersonas$lambda$75$lambda$74$lambda$73(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePersonas$lambda$78$lambda$77$lambda$76(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    private static final void NameDialog(final String str, final String str2, final String str3, final Function1<? super String, Unit> function1, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(34296771);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((i2 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(34296771, i2, -1, "com.wangzan101.mika.settings.ui.NameDialog (PersonaScreen.kt:338)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            String strStringResource = null;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            String string = StringsKt.trim((CharSequence) NameDialog$lambda$81(mutableState)).toString();
            if (string.length() == 0) {
                composerStartRestartGroup.startReplaceGroup(-1400531023);
                strStringResource = StringResources_androidKt.stringResource(R.string.persona_name_required, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (string.length() > 40) {
                composerStartRestartGroup.startReplaceGroup(-1400527887);
                strStringResource = StringResources_androidKt.stringResource(R.string.persona_name_too_long, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-466630342);
                composerStartRestartGroup.endReplaceGroup();
            }
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(function0, null, ComposableLambdaKt.rememberComposableLambda(1725794618, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt.NameDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1725794618, i3, -1, "com.wangzan101.mika.settings.ui.NameDialog.<anonymous> (PersonaScreen.kt:349)");
                    }
                    TextKt.m2375Text4IGK_g(str3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-212744679, true, new AnonymousClass2(str2, strStringResource, mutableState, mutableState2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2143683320, true, new AnonymousClass3(strStringResource, function1, string), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(205144023, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt.NameDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(205144023, i3, -1, "com.wangzan101.mika.settings.ui.NameDialog.<anonymous> (PersonaScreen.kt:367)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$PersonaScreenKt.INSTANCE.m8472getLambda$1069021766$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i2 >> 12) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonaScreenKt.NameDialog$lambda$86(str, str2, str3, function1, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NameDialog$lambda$81(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean NameDialog$lambda$84(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NameDialog$lambda$85(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$NameDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: PersonaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ String $note;
        final /* synthetic */ String $problem;
        final /* synthetic */ MutableState<Boolean> $touched$delegate;

        AnonymousClass2(String str, String str2, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$note = str;
            this.$problem = str2;
            this.$name$delegate = mutableState;
            this.$touched$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            PersonaScreenKt.NameDialog$lambda$82(mutableState, it);
            PersonaScreenKt.NameDialog$lambda$85(mutableState2, true);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x016d  */
        /* JADX WARN: Code duplicated, block: B:41:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:44:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
        public final void invoke(Composer composer, int i) {
            final String str;
            boolean z;
            ComposableLambda composableLambdaRememberComposableLambda;
            Object objRememberedValue;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-212744679, i, -1, "com.wangzan101.mika.settings.ui.NameDialog.<anonymous> (PersonaScreen.kt:351)");
            }
            String str2 = this.$note;
            String str3 = this.$problem;
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<Boolean> mutableState2 = this.$touched$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composer.startReplaceGroup(1055025129);
            if (str2 != null) {
                TextKt.m2375Text4IGK_g(str2, (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
            }
            composer.endReplaceGroup();
            String strNameDialog$lambda$81 = PersonaScreenKt.NameDialog$lambda$81(mutableState);
            if (PersonaScreenKt.NameDialog$lambda$84(mutableState2)) {
                str = str3;
                if (str != null) {
                    z = true;
                }
                composer.startReplaceGroup(1055036320);
                if (PersonaScreenKt.NameDialog$lambda$84(mutableState2) || str == null) {
                    composableLambdaRememberComposableLambda = null;
                } else {
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(166361821, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$NameDialog$2$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(166361821, i2, -1, "com.wangzan101.mika.settings.ui.NameDialog.<anonymous>.<anonymous>.<anonymous> (PersonaScreen.kt:357)");
                            }
                            TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54);
                }
                composer.endReplaceGroup();
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), "persona-name");
                composer.startReplaceGroup(-1633490746);
                objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$NameDialog$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PersonaScreenKt.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$1(mutableState, mutableState2, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                TextFieldsKt.MikaTextField(strNameDialog$lambda$81, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$PersonaScreenKt.INSTANCE.m8477getLambda$2128633319$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda, z, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 905144);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            str = str3;
            z = false;
            composer.startReplaceGroup(1055036320);
            if (PersonaScreenKt.NameDialog$lambda$84(mutableState2)) {
                composableLambdaRememberComposableLambda = null;
            } else {
                composableLambdaRememberComposableLambda = null;
            }
            composer.endReplaceGroup();
            Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), "persona-name");
            composer.startReplaceGroup(-1633490746);
            objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$NameDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonaScreenKt.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$1(mutableState, mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strNameDialog$lambda$81, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$PersonaScreenKt.INSTANCE.m8477getLambda$2128633319$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda, z, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 905144);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PersonaScreenKt$NameDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: PersonaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onSave;
        final /* synthetic */ String $problem;
        final /* synthetic */ String $trimmed;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(String str, Function1<? super String, Unit> function1, String str2) {
            this.$problem = str;
            this.$onSave = function1;
            this.$trimmed = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, String str) {
            function1.invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2143683320, i, -1, "com.wangzan101.mika.settings.ui.NameDialog.<anonymous> (PersonaScreen.kt:363)");
            }
            boolean z = this.$problem == null;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "persona-name-save");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onSave) | composer.changed(this.$trimmed);
            final Function1<String, Unit> function1 = this.$onSave;
            final String str = this.$trimmed;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$NameDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonaScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(function1, str);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$PersonaScreenKt.INSTANCE.getLambda$869517531$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnnotatedString previewText(String str, String str2, Composer composer, int i) {
        composer.startReplaceGroup(-1300292750);
        int iLastIndexOf$default = -1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1300292750, i, -1, "com.wangzan101.mika.settings.ui.previewText (PersonaScreen.kt:376)");
        }
        SpanStyle spanStyle = new SpanStyle(MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
        SpanStyle spanStyle2 = new SpanStyle(MikaTheme.INSTANCE.getColors(composer, 6).getInk(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
        if (str2.length() != 0) {
            iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        }
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
        if (iLastIndexOf$default < 0) {
            int iPushStyle = builder.pushStyle(spanStyle);
            try {
                builder.append(str);
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
            } catch (Throwable th) {
                builder.pop(iPushStyle);
                throw th;
            }
        } else {
            int iPushStyle2 = builder.pushStyle(spanStyle);
            try {
                String strSubstring = str.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                builder.append(reflow(strSubstring));
                Unit unit2 = Unit.INSTANCE;
                builder.pop(iPushStyle2);
                int iPushStyle3 = builder.pushStyle(spanStyle2);
                try {
                    builder.append(str2);
                    Unit unit3 = Unit.INSTANCE;
                    builder.pop(iPushStyle3);
                    int iPushStyle4 = builder.pushStyle(spanStyle);
                    try {
                        String strSubstring2 = str.substring(iLastIndexOf$default + str2.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        builder.append(strSubstring2);
                        Unit unit4 = Unit.INSTANCE;
                        builder.pop(iPushStyle4);
                    } catch (Throwable th2) {
                        builder.pop(iPushStyle4);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    builder.pop(iPushStyle3);
                    throw th3;
                }
            } catch (Throwable th4) {
                builder.pop(iPushStyle2);
                throw th4;
            }
        }
        AnnotatedString annotatedString = builder.toAnnotatedString();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return annotatedString;
    }

    private static final String reflow(String str) {
        return CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) str, new String[]{"\n\n"}, false, 0, 6, (Object) null), "\n\n", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PersonaScreenKt.reflow$lambda$92((String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence reflow$lambda$92(String para) {
        Intrinsics.checkNotNullParameter(para, "para");
        String str = para;
        return StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str).toString(), "<", false, 2, (Object) null) ? str : StringsKt.replace$default(para, StringUtils.LF, StringUtils.SPACE, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String summary(Persona persona, Composer composer, int i) {
        composer.startReplaceGroup(-1434836411);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1434836411, i, -1, "com.wangzan101.mika.settings.ui.summary (PersonaScreen.kt:401)");
        }
        if (!StringsKt.isBlank(persona.getDescription())) {
            String strOneLine = oneLine(persona.getDescription());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return strOneLine;
        }
        ArrayList arrayList = new ArrayList();
        composer.startReplaceGroup(-193283586);
        if (!Intrinsics.areEqual(PersonaStoreKt.getAssistant(persona), "Mika")) {
            arrayList.add(StringResources_androidKt.stringResource(R.string.persona_nickname, composer, 0) + StringUtils.SPACE + PersonaStoreKt.getAssistant(persona));
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(-193279580);
        if (persona.getStyle().getBase() != PersonaStyle.Base.Default) {
            arrayList.add(StringResources_androidKt.stringResource(baseLabel(persona.getStyle().getBase()), composer, 0));
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(-193274384);
        List<StyleOption> listLevelOptions = levelOptions(persona.getStyle());
        ArrayList<StyleOption> arrayList2 = new ArrayList();
        for (Object obj : listLevelOptions) {
            if (((StyleOption) obj).getSelected() != 1) {
                arrayList2.add(obj);
            }
        }
        for (StyleOption styleOption : arrayList2) {
            arrayList.add(StringResources_androidKt.stringResource(styleOption.getTitle(), composer, 0) + StringUtils.SPACE + StringResources_androidKt.stringResource(styleOption.getChoices().get(styleOption.getSelected()).intValue(), composer, 0));
        }
        composer.endReplaceGroup();
        if (!StringsKt.isBlank(persona.getPrompt())) {
            arrayList.add(StringResources_androidKt.stringResource(R.string.persona_prompt, composer, 0));
        }
        String strOneLine2 = oneLine(CollectionsKt.joinToString$default(arrayList, " · ", null, null, 0, null, null, 62, null));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strOneLine2;
    }

    public static final String personaSummaryValue(PersonaStore store, Composer composer, int i) {
        String strStringResource;
        Intrinsics.checkNotNullParameter(store, "store");
        composer.startReplaceGroup(1968411501);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1968411501, i, -1, "com.wangzan101.mika.settings.ui.personaSummaryValue (PersonaScreen.kt:415)");
        }
        Object obj = null;
        State stateCollectAsState = SnapshotStateKt.collectAsState(store.getPersonas(), null, composer, 0, 1);
        State stateCollectAsState2 = SnapshotStateKt.collectAsState(store.getActiveId(), null, composer, 0, 1);
        for (Object obj2 : personaSummaryValue$lambda$95(stateCollectAsState)) {
            if (Intrinsics.areEqual(((Persona) obj2).getId(), personaSummaryValue$lambda$96(stateCollectAsState2))) {
                obj = obj2;
                break;
            }
        }
        Persona persona = (Persona) obj;
        if (persona == null || PersonaStoreKt.getChangesNothing(persona)) {
            composer.startReplaceGroup(1857852149);
            strStringResource = StringResources_androidKt.stringResource(R.string.persona_default, composer, 0);
            composer.endReplaceGroup();
        } else if (personaSummaryValue$lambda$95(stateCollectAsState).size() > 1) {
            composer.startReplaceGroup(1857854369);
            composer.endReplaceGroup();
            strStringResource = clip(persona.getName(), 6);
        } else if (persona.getStyle().getBase() != PersonaStyle.Base.Default) {
            composer.startReplaceGroup(1857856921);
            strStringResource = StringResources_androidKt.stringResource(baseLabel(persona.getStyle().getBase()), composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1857858870);
            strStringResource = StringResources_androidKt.stringResource(R.string.persona_adjusted, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<StyleOption> levelOptions(PersonaStyle personaStyle) {
        EnumEntries<PersonaStyle.Level> entries = PersonaStyle.Level.getEntries();
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.persona_level_less), Integer.valueOf(R.string.persona_level_default), Integer.valueOf(R.string.persona_level_more)});
        return CollectionsKt.listOf((Object[]) new StyleOption[]{levelOptions$level$default(listListOf, entries, "emoji", R.string.persona_opt_emoji, null, personaStyle.getEmoji(), null, new Function2() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PersonaScreenKt.levelOptions$lambda$99((PersonaStyle) obj, (PersonaStyle.Level) obj2);
            }
        }, 64, null), levelOptions$level(listListOf, entries, "length", R.string.persona_opt_length, Integer.valueOf(R.string.persona_opt_length_about), personaStyle.getLength(), CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.persona_length_less), Integer.valueOf(R.string.persona_level_default), Integer.valueOf(R.string.persona_length_more)}), new Function2() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PersonaScreenKt.levelOptions$lambda$100((PersonaStyle) obj, (PersonaStyle.Level) obj2);
            }
        }), levelOptions$level(listListOf, entries, NotificationCompat.CATEGORY_PROGRESS, R.string.persona_opt_progress, Integer.valueOf(R.string.persona_opt_progress_about), personaStyle.getProgress(), CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.persona_progress_less), Integer.valueOf(R.string.persona_level_default), Integer.valueOf(R.string.persona_progress_more)}), new Function2() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PersonaScreenKt.levelOptions$lambda$101((PersonaStyle) obj, (PersonaStyle.Level) obj2);
            }
        })});
    }

    static /* synthetic */ StyleOption levelOptions$level$default(List list, EnumEntries enumEntries, String str, int i, Integer num, PersonaStyle.Level level, List list2, Function2 function2, int i2, Object obj) {
        return levelOptions$level(list, enumEntries, str, i, num, level, (i2 & 64) != 0 ? list : list2, function2);
    }

    private static final StyleOption levelOptions$level(List<Integer> list, final EnumEntries<PersonaStyle.Level> enumEntries, String str, int i, Integer num, PersonaStyle.Level level, List<Integer> list2, final Function2<? super PersonaStyle, ? super PersonaStyle.Level, PersonaStyle> function2) {
        return new StyleOption(str, i, num, list2, enumEntries.indexOf(level), new Function2() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PersonaScreenKt.levelOptions$level$lambda$98(function2, enumEntries, (PersonaStyle) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonaStyle levelOptions$level$lambda$98(Function2 function2, EnumEntries enumEntries, PersonaStyle s, int i) {
        Intrinsics.checkNotNullParameter(s, "s");
        return (PersonaStyle) function2.invoke(s, enumEntries.get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonaStyle levelOptions$lambda$99(PersonaStyle s, PersonaStyle.Level v) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(v, "v");
        return PersonaStyle.copy$default(s, null, v, null, null, 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonaStyle levelOptions$lambda$100(PersonaStyle s, PersonaStyle.Level v) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(v, "v");
        return PersonaStyle.copy$default(s, null, null, v, null, 11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonaStyle levelOptions$lambda$101(PersonaStyle s, PersonaStyle.Level v) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(v, "v");
        return PersonaStyle.copy$default(s, null, null, null, v, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int baseLabel(PersonaStyle.Base base) {
        int i = WhenMappings.$EnumSwitchMapping$0[base.ordinal()];
        if (i == 1) {
            return R.string.persona_level_default;
        }
        if (i == 2) {
            return R.string.persona_base_crisp;
        }
        if (i == 3) {
            return R.string.persona_base_warm;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.persona_base_playful;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int baseAbout(PersonaStyle.Base base) {
        int i = WhenMappings.$EnumSwitchMapping$0[base.ordinal()];
        if (i == 1) {
            return R.string.persona_default_sub;
        }
        if (i == 2) {
            return R.string.persona_base_crisp_sub;
        }
        if (i == 3) {
            return R.string.persona_base_warm_sub;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.persona_base_playful_sub;
    }

    private static final String oneLine(String str) {
        return clip(StringsKt.trim((CharSequence) new Regex("\\s+").replace(str, StringUtils.SPACE)).toString(), 60);
    }

    private static final String clip(String str, int i) {
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        String strSubstring = str.substring(0, str.offsetByCodePoints(0, i));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + "…";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Persona> PersonaPage$lambda$11(State<? extends List<Persona>> state) {
        return state.getValue();
    }

    private static final String PersonaPage$lambda$12(State<String> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PersonaPage$lambda$16(MutableState<PersonaStyle> mutableState, PersonaStyle personaStyle) {
        mutableState.setValue(personaStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PersonaPage$lambda$19(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PersonaPage$lambda$22(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PersonaPage$lambda$26(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Persona> ManagePersonas$lambda$42(State<? extends List<Persona>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ManagePersonas$lambda$43(State<String> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ManagePersonas$lambda$47(MutableState<Persona> mutableState, Persona persona) {
        mutableState.setValue(persona);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ManagePersonas$lambda$53(MutableState<Naming> mutableState, Naming naming) {
        mutableState.setValue(naming);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NameDialog$lambda$82(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final List<Persona> personaSummaryValue$lambda$95(State<? extends List<Persona>> state) {
        return state.getValue();
    }

    private static final String personaSummaryValue$lambda$96(State<String> state) {
        return state.getValue();
    }
}
