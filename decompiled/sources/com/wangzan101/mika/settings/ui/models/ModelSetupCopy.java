package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.ModelOptions;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderPreset;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020;J\u000e\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020>J\u000e\u0010?\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u0005J\u000e\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0005J*\u0010E\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020H0G0F2\u0006\u0010I\u001a\u00020J2\b\b\u0002\u0010K\u001a\u00020HR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0007R\u0011\u0010\u0019\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0007R\u0011\u0010\u001b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0007R\u0011\u0010\u001d\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0007R\u0011\u0010\u001f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b \u0010\u0007R\u0011\u0010!\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0007R\u0011\u0010#\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010\u0007R\u0011\u0010%\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010\u0007R\u0011\u0010'\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b(\u0010\u0007R\u0011\u0010)\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b*\u0010\u0007R\u0011\u0010+\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b,\u0010\u0007R\u0011\u0010-\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b.\u0010\u0007R\u0011\u0010/\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b0\u0010\u0007R\u0011\u00101\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b2\u0010\u0007R\u0011\u00103\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b4\u0010\u0007R\u0011\u00105\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b6\u0010\u0007R\u0011\u00107\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b8\u0010\u0007R\u0011\u0010A\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bB\u0010\u0007¨\u0006L"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSetupCopy;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", "LEAD", "getLEAD", "ONBOARDING_NOTE", "getONBOARDING_NOTE", "CANCEL", "getCANCEL", "KIND", "getKIND", "BASE_URL", "getBASE_URL", "NAME", "getNAME", "NAME_HINT", "getNAME_HINT", "API_KEY", "KEY_HINT", "getKEY_HINT", "KEY_OPTIONAL", "getKEY_OPTIONAL", "KEY_POOL_HINT", "getKEY_POOL_HINT", "KEY_INVISIBLE_REMOVED", "getKEY_INVISIBLE_REMOVED", "KEY_ILLEGAL", "getKEY_ILLEGAL", "KEY_WEBSITE", "getKEY_WEBSITE", "TEST_AND_SAVE", "getTEST_AND_SAVE", "TESTING", "getTESTING", "PICK_MAIN", "getPICK_MAIN", "SELF_HOSTED_NOTE", "getSELF_HOSTED_NOTE", "MODEL_NAME", "getMODEL_NAME", "MANUAL_ON", "getMANUAL_ON", "MANUAL_OFF", "getMANUAL_OFF", "SAVE_UNTESTED", "getSAVE_UNTESTED", "SAVE_UNTESTED_TITLE", "getSAVE_UNTESTED_TITLE", "SAVE_UNTESTED_BODY", "getSAVE_UNTESTED_BODY", "SAVE_UNTESTED_CONFIRM", "getSAVE_UNTESTED_CONFIRM", "modelExample", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "presetSuggestion", "f", "Lcom/wangzan101/mika/settings/ui/models/AddForm;", "usePreset", "label", "NEXT", "getNEXT", "failed", HelperHandoff.KEY_REASON, "tags", "", "Lkotlin/Pair;", "", "o", "Lcom/wangzan101/mika/settings/ModelOption;", "forVision", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelSetupCopy {
    public static final int $stable = 0;
    public static final String API_KEY = "API Key";
    public static final ModelSetupCopy INSTANCE = new ModelSetupCopy();

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderConfig.Kind.values().length];
            try {
                iArr[ProviderConfig.Kind.Gemini.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProviderConfig.Kind.Anthropic.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProviderConfig.Kind.OpenAiResponses.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProviderConfig.Kind.ChatGpt.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProviderConfig.Kind.Xai.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProviderConfig.Kind.OpenAiCompat.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ModelSetupCopy() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.model_setup_title, new Object[0]);
    }

    public final String getLEAD() {
        return UiTextKt.tr(R.string.model_setup_lead, new Object[0]);
    }

    public final String getONBOARDING_NOTE() {
        return UiTextKt.tr(R.string.model_setup_onboarding_note, new Object[0]);
    }

    public final String getCANCEL() {
        return UiTextKt.tr(R.string.cancel, new Object[0]);
    }

    public final String getKIND() {
        return UiTextKt.tr(R.string.model_kind, new Object[0]);
    }

    public final String getBASE_URL() {
        return UiTextKt.tr(R.string.model_base_url, new Object[0]);
    }

    public final String getNAME() {
        return UiTextKt.tr(R.string.model_provider_name, new Object[0]);
    }

    public final String getNAME_HINT() {
        return UiTextKt.tr(R.string.model_provider_name_hint, new Object[0]);
    }

    public final String getKEY_HINT() {
        return UiTextKt.tr(R.string.model_key_hint, new Object[0]);
    }

    public final String getKEY_OPTIONAL() {
        return UiTextKt.tr(R.string.model_key_optional, new Object[0]);
    }

    public final String getKEY_POOL_HINT() {
        return UiTextKt.tr(R.string.model_key_pool_hint, new Object[0]);
    }

    public final String getKEY_INVISIBLE_REMOVED() {
        return UiTextKt.tr(R.string.model_key_invisible_removed, new Object[0]);
    }

    public final String getKEY_ILLEGAL() {
        return UiTextKt.tr(R.string.model_key_illegal_chars, new Object[0]);
    }

    public final String getKEY_WEBSITE() {
        return UiTextKt.tr(R.string.model_key_website, new Object[0]);
    }

    public final String getTEST_AND_SAVE() {
        return UiTextKt.tr(R.string.model_test_save, new Object[0]);
    }

    public final String getTESTING() {
        return UiTextKt.tr(R.string.model_testing, new Object[0]);
    }

    public final String getPICK_MAIN() {
        return UiTextKt.tr(R.string.model_pick_main, new Object[0]);
    }

    public final String getSELF_HOSTED_NOTE() {
        return UiTextKt.tr(R.string.model_self_hosted_note, new Object[0]);
    }

    public final String getMODEL_NAME() {
        return UiTextKt.tr(R.string.model_manual_name, new Object[0]);
    }

    public final String getMANUAL_ON() {
        return UiTextKt.tr(R.string.model_manual_on, new Object[0]);
    }

    public final String getMANUAL_OFF() {
        return UiTextKt.tr(R.string.model_manual_off, new Object[0]);
    }

    public final String getSAVE_UNTESTED() {
        return UiTextKt.tr(R.string.model_save_untested, new Object[0]);
    }

    public final String getSAVE_UNTESTED_TITLE() {
        return UiTextKt.tr(R.string.model_save_untested_title, new Object[0]);
    }

    public final String getSAVE_UNTESTED_BODY() {
        return UiTextKt.tr(R.string.model_save_untested_body, new Object[0]);
    }

    public final String getSAVE_UNTESTED_CONFIRM() {
        return UiTextKt.tr(R.string.model_save_untested_confirm, new Object[0]);
    }

    public final String modelExample(ProviderConfig.Kind kind) {
        int i;
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                i = R.string.model_example_gemini;
                break;
            case 2:
                i = R.string.model_example_anthropic;
                break;
            case 3:
            case 4:
                i = R.string.model_example_openai;
                break;
            case 5:
                i = R.string.model_example_grok;
                break;
            case 6:
                i = R.string.model_example_compat;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public final String presetSuggestion(AddForm f) {
        Intrinsics.checkNotNullParameter(f, "f");
        ProviderPreset suggestedPreset = f.getSuggestedPreset();
        if (suggestedPreset == null) {
            return "";
        }
        String strTr = UiTextKt.tr(R.string.model_preset_match, suggestedPreset.getLabel());
        if (!f.getPresetKindMismatch()) {
            return strTr;
        }
        return strTr + UiTextKt.tr(R.string.sentence_sep, new Object[0]) + UiTextKt.tr(R.string.model_preset_kind_mismatch, suggestedPreset.getLabel(), ModelsCopy.INSTANCE.kindLabel(suggestedPreset.getKind()), ModelsCopy.INSTANCE.kindLabel(f.getKind()));
    }

    public final String usePreset(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return UiTextKt.tr(R.string.model_use_preset, label);
    }

    public final String getNEXT() {
        return UiTextKt.tr(R.string.next, new Object[0]);
    }

    public final String failed(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return UiTextKt.tr(R.string.model_failed, reason);
    }

    public static /* synthetic */ List tags$default(ModelSetupCopy modelSetupCopy, ModelOption modelOption, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return modelSetupCopy.tags(modelOption, z);
    }

    public final List<Pair<String, Boolean>> tags(ModelOption o, boolean forVision) {
        Intrinsics.checkNotNullParameter(o, "o");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Capabilities capabilities = o.getCapabilities();
        boolean z = o.getVisionKnown() || o.getVisionByUser() != null;
        if (o.getTyped()) {
            listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.cap_typed, new Object[0]), false));
        }
        if (forVision) {
            listCreateListBuilder.add(TuplesKt.to(z ? UiTextKt.tr(R.string.cap_vision, new Object[0]) : UiTextKt.tr(R.string.cap_vision_unconfirmed, new Object[0]), false));
        } else {
            if (!capabilities.getToolCalls()) {
                listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.cap_no_tools, new Object[0]), false));
            } else if (o.getToolCallsKnown()) {
                listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.cap_tools, new Object[0]), true));
            } else {
                listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.cap_tools_unconfirmed, new Object[0]), false));
            }
            if (capabilities.getVision() && z) {
                listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.cap_vision, new Object[0]), false));
            }
        }
        if (capabilities.getReasoning()) {
            listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.cap_reasoning, new Object[0]), false));
        }
        if (o.getContextKnown()) {
            listCreateListBuilder.add(TuplesKt.to(ModelOptions.INSTANCE.contextLabel(capabilities.getContextTokens()), false));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }
}
