package com.wangzan101.mika.settings.ui.models;

import androidx.core.view.PointerIconCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.ApiKeyText;
import com.wangzan101.mika.core.net.LocalHosts;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ModelOptions;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderConnection;
import com.wangzan101.mika.settings.ProviderPreset;
import com.wangzan101.mika.settings.ProviderPresets;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelSetupUiState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 [2\u00020\u0001:\u0001[Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\tHÆ\u0003J\t\u0010P\u001a\u00020\u000bHÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u000eHÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u000eHÆ\u0003Jm\u0010U\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000eHÆ\u0001J\u0013\u0010V\u001a\u00020\u000e2\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020YHÖ\u0001J\t\u0010Z\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\"\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001fR\u0011\u0010$\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b%\u0010\u0014R\u0011\u0010&\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b&\u0010\u001fR\u0011\u0010'\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010\u0014R\u0011\u0010)\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b)\u0010\u001fR\u0011\u0010*\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b*\u0010\u001fR\u0011\u0010+\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b,\u0010\u001fR\u0013\u0010-\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b.\u0010\u0014R\u0013\u0010/\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b0\u0010\u0014R\u0011\u00101\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b2\u0010\u001fR\u0011\u00103\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b4\u0010\u001fR\u0011\u00105\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b6\u0010\u001fR\u0011\u00107\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b8\u0010\u001fR\u0013\u00109\u001a\u0004\u0018\u00010:8F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0011\u0010=\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b>\u0010\u001fR\u0011\u0010?\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b@\u0010\u0016R\u0011\u0010A\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bB\u0010\u0014R\u0011\u0010C\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bD\u0010\u0014R\u0013\u0010E\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\bF\u0010\u0014R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00030H8F¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006\\"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/AddForm;", "", "preset", "", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "baseUrl", VoiceVendors.F_API_KEY, "keyNotice", "Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;", "test", "Lcom/wangzan101/mika/settings/ui/models/ListState;", ProviderStore.USE_MODEL, "noList", "", "name", "manual", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;Lcom/wangzan101/mika/settings/ui/models/ListState;Ljava/lang/String;ZLjava/lang/String;Z)V", "getPreset", "()Ljava/lang/String;", "getKind", "()Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "getBaseUrl", "getApiKey", "getKeyNotice", "()Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;", "getTest", "()Lcom/wangzan101/mika/settings/ui/models/ListState;", "getModel", "getNoList", "()Z", "getName", "getManual", "showModel", "getShowModel", "typedModel", "getTypedModel", "isCloudflare", "accountId", "getAccountId", "isCustom", "isSelfHosted", "urlEditable", "getUrlEditable", "urlProblem", "getUrlProblem", "unencryptedWarning", "getUnencryptedWarning", "keyRequired", "getKeyRequired", "keyRejected", "getKeyRejected", "canTest", "getCanTest", "canSaveUntested", "getCanSaveUntested", "suggestedPreset", "Lcom/wangzan101/mika/settings/ProviderPreset;", "getSuggestedPreset", "()Lcom/wangzan101/mika/settings/ProviderPreset;", "presetKindMismatch", "getPresetKindMismatch", "exampleKind", "getExampleKind", "defaultName", "getDefaultName", "providerName", "getProviderName", "sessionHeader", "getSessionHeader", "familyTokens", "", "getFamilyTokens", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AddForm {
    private final String apiKey;
    private final String baseUrl;
    private final ApiKeyText.Notice keyNotice;
    private final ProviderConfig.Kind kind;
    private final boolean manual;
    private final String model;
    private final String name;
    private final boolean noList;
    private final String preset;
    private final ListState test;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreset() {
        return this.preset;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getManual() {
        return this.manual;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProviderConfig.Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ApiKeyText.Notice getKeyNotice() {
        return this.keyNotice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ListState getTest() {
        return this.test;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getNoList() {
        return this.noList;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final AddForm copy(String preset, ProviderConfig.Kind kind, String baseUrl, String apiKey, ApiKeyText.Notice keyNotice, ListState test, String model, boolean noList, String name, boolean manual) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(keyNotice, "keyNotice");
        Intrinsics.checkNotNullParameter(test, "test");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(name, "name");
        return new AddForm(preset, kind, baseUrl, apiKey, keyNotice, test, model, noList, name, manual);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddForm)) {
            return false;
        }
        AddForm addForm = (AddForm) other;
        return Intrinsics.areEqual(this.preset, addForm.preset) && this.kind == addForm.kind && Intrinsics.areEqual(this.baseUrl, addForm.baseUrl) && Intrinsics.areEqual(this.apiKey, addForm.apiKey) && this.keyNotice == addForm.keyNotice && Intrinsics.areEqual(this.test, addForm.test) && Intrinsics.areEqual(this.model, addForm.model) && this.noList == addForm.noList && Intrinsics.areEqual(this.name, addForm.name) && this.manual == addForm.manual;
    }

    public int hashCode() {
        return (((((((((((((((((this.preset.hashCode() * 31) + this.kind.hashCode()) * 31) + this.baseUrl.hashCode()) * 31) + this.apiKey.hashCode()) * 31) + this.keyNotice.hashCode()) * 31) + this.test.hashCode()) * 31) + this.model.hashCode()) * 31) + Boolean.hashCode(this.noList)) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.manual);
    }

    public String toString() {
        return "AddForm(preset=" + this.preset + ", kind=" + this.kind + ", baseUrl=" + this.baseUrl + ", apiKey=" + this.apiKey + ", keyNotice=" + this.keyNotice + ", test=" + this.test + ", model=" + this.model + ", noList=" + this.noList + ", name=" + this.name + ", manual=" + this.manual + ")";
    }

    public AddForm(String preset, ProviderConfig.Kind kind, String baseUrl, String apiKey, ApiKeyText.Notice keyNotice, ListState test, String model, boolean z, String name, boolean z2) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(keyNotice, "keyNotice");
        Intrinsics.checkNotNullParameter(test, "test");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(name, "name");
        this.preset = preset;
        this.kind = kind;
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
        this.keyNotice = keyNotice;
        this.test = test;
        this.model = model;
        this.noList = z;
        this.name = name;
        this.manual = z2;
    }

    public final String getPreset() {
        return this.preset;
    }

    public final ProviderConfig.Kind getKind() {
        return this.kind;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public /* synthetic */ AddForm(String str, ProviderConfig.Kind kind, String str2, String str3, ApiKeyText.Notice notice, ListState listState, String str4, boolean z, String str5, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kind, str2, str3, (i & 16) != 0 ? ApiKeyText.Notice.None : notice, (i & 32) != 0 ? ListState.Idle.INSTANCE : listState, (i & 64) != 0 ? "" : str4, (i & 128) != 0 ? false : z, (i & 256) != 0 ? "" : str5, (i & 512) != 0 ? false : z2);
    }

    public final ApiKeyText.Notice getKeyNotice() {
        return this.keyNotice;
    }

    public final ListState getTest() {
        return this.test;
    }

    public final String getModel() {
        return this.model;
    }

    public final boolean getNoList() {
        return this.noList;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getManual() {
        return this.manual;
    }

    public final boolean getShowModel() {
        return this.noList || this.manual;
    }

    public final String getTypedModel() {
        return getShowModel() ? StringsKt.trim((CharSequence) this.model).toString() : "";
    }

    public final boolean isCloudflare() {
        return Intrinsics.areEqual(this.preset, "Cloudflare Workers AI");
    }

    public final String getAccountId() {
        if (StringsKt.contains$default((CharSequence) this.baseUrl, (CharSequence) "/accounts/", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) this.baseUrl, (CharSequence) "{account_id}", false, 2, (Object) null)) {
            return StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.substringAfter$default(this.baseUrl, "/accounts/", (String) null, 2, (Object) null), "/", (String) null, 2, (Object) null)).toString();
        }
        return "";
    }

    public final boolean isCustom() {
        return Intrinsics.areEqual(this.preset, ProviderPresets.INSTANCE.getCustom().getLabel());
    }

    public final boolean isSelfHosted() {
        return INSTANCE.presetFor(this.preset).getSelfHosted();
    }

    public final boolean getUrlEditable() {
        return (isCustom() || isSelfHosted() || INSTANCE.presetFor(this.preset).getUrlEditable()) && !isCloudflare();
    }

    public final String getUrlProblem() {
        if (StringsKt.isBlank(this.baseUrl)) {
            return UiTextKt.tr(R.string.model_need_url, new Object[0]);
        }
        if (!StringsKt.startsWith$default(StringsKt.trim((CharSequence) this.baseUrl).toString(), "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(StringsKt.trim((CharSequence) this.baseUrl).toString(), "https://", false, 2, (Object) null)) {
            return UiTextKt.tr(R.string.model_url_scheme, new Object[0]);
        }
        if (StringsKt.contains$default((CharSequence) this.baseUrl, (CharSequence) "{account_id}", false, 2, (Object) null)) {
            return UiTextKt.tr(R.string.model_url_account_id, new Object[0]);
        }
        return null;
    }

    public final String getUnencryptedWarning() {
        if (getUrlProblem() == null && LocalHosts.INSTANCE.unencryptedRemote(this.baseUrl)) {
            return UiTextKt.tr(R.string.model_url_unencrypted, new Object[0]);
        }
        return null;
    }

    public final boolean getKeyRequired() {
        return (isSelfHosted() || (isCustom() && this.kind == ProviderConfig.Kind.OpenAiCompat)) ? false : true;
    }

    public final boolean getKeyRejected() {
        return this.keyNotice == ApiKeyText.Notice.IllegalCharacters;
    }

    public final boolean getCanTest() {
        return (getUrlProblem() != null || getKeyRejected() || (getKeyRequired() && StringsKt.isBlank(this.apiKey)) || Intrinsics.areEqual(this.test, ListState.Running.INSTANCE) || (this.noList && StringsKt.isBlank(this.model))) ? false : true;
    }

    public final boolean getCanSaveUntested() {
        return (getUrlProblem() != null || getKeyRejected() || (getKeyRequired() && StringsKt.isBlank(this.apiKey)) || Intrinsics.areEqual(this.test, ListState.Running.INSTANCE)) ? false : true;
    }

    public final ProviderPreset getSuggestedPreset() {
        if (isCustom() && getUrlProblem() == null) {
            return ProviderPresets.INSTANCE.forHost(this.baseUrl);
        }
        return null;
    }

    public final boolean getPresetKindMismatch() {
        ProviderPreset suggestedPreset = getSuggestedPreset();
        return (suggestedPreset == null || !Intrinsics.areEqual(ProviderPresets.INSTANCE.forBaseUrl(StringsKt.trim((CharSequence) this.baseUrl).toString()), suggestedPreset) || this.kind == suggestedPreset.getKind()) ? false : true;
    }

    public final ProviderConfig.Kind getExampleKind() {
        ProviderConfig.Kind kind;
        ProviderPreset suggestedPreset = getSuggestedPreset();
        return (suggestedPreset == null || (kind = suggestedPreset.getKind()) == null) ? this.kind : kind;
    }

    public final String getDefaultName() {
        String accountId;
        if (isCloudflare() && !StringsKt.isBlank(getAccountId())) {
            if (getAccountId().length() >= 8) {
                accountId = StringsKt.take(getAccountId(), 4) + "…" + StringsKt.takeLast(getAccountId(), 4);
            } else {
                accountId = getAccountId();
            }
            return this.preset + " (" + accountId + ")";
        }
        return ProviderConnection.INSTANCE.nameForUrl(this.baseUrl);
    }

    public final String getProviderName() {
        if (isCustom()) {
            String string = StringsKt.trim((CharSequence) this.name).toString();
            if (string.length() == 0) {
                string = getDefaultName();
            }
            return string;
        }
        if (!isCloudflare()) {
            return this.preset;
        }
        String string2 = StringsKt.trim((CharSequence) this.name).toString();
        if (string2.length() == 0) {
            string2 = getDefaultName();
        }
        return string2;
    }

    public final String getSessionHeader() {
        String sessionHeader = INSTANCE.presetFor(this.preset).getSessionHeader();
        if (sessionHeader != null) {
            return sessionHeader;
        }
        ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(StringsKt.trim((CharSequence) this.baseUrl).toString());
        if (providerPresetForBaseUrl != null) {
            return providerPresetForBaseUrl.getSessionHeader();
        }
        return null;
    }

    public final List<String> getFamilyTokens() {
        List<String> familyTokens = INSTANCE.presetFor(this.preset).getFamilyTokens();
        if (familyTokens.isEmpty()) {
            familyTokens = ModelOptions.INSTANCE.familyOf(this.baseUrl);
        }
        return familyTokens;
    }

    /* JADX INFO: compiled from: ModelSetupUiState.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/AddForm$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/settings/ui/models/AddForm;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/ProviderPreset;", "presetFor", "label", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AddForm of(ProviderPreset p) {
            Intrinsics.checkNotNullParameter(p, "p");
            return new AddForm(p.getLabel(), p.getKind(), p.getBaseUrl(), "", null, null, null, false, null, false, PointerIconCompat.TYPE_TEXT, null);
        }

        public final ProviderPreset presetFor(String label) {
            Object next;
            Intrinsics.checkNotNullParameter(label, "label");
            Iterator<T> it = ProviderPresets.INSTANCE.getAll().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ProviderPreset) next).getLabel(), label));
            ProviderPreset providerPreset = (ProviderPreset) next;
            return providerPreset == null ? ProviderPresets.INSTANCE.getCustom() : providerPreset;
        }
    }
}
