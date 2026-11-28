package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.GroupMember;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.ModelOptions;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.RoleChoice;
import com.wangzan101.mika.settings.RoleChoices;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SystemCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelSetupUiState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bé\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u0013\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0011\u0012\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0013\u0012 \b\u0002\u0010$\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110%\u0012\u0004\u0012\u00020\u00150\u0013\u0012\b\b\u0002\u0010&\u001a\u00020'\u0012\b\b\u0002\u0010(\u001a\u00020)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b-\u0010.J\u0010\u0010Z\u001a\u0004\u0018\u00010\n2\u0006\u0010[\u001a\u00020\\J\u0010\u0010]\u001a\u0004\u0018\u00010\n2\u0006\u0010^\u001a\u00020\u0011J\u0016\u0010_\u001a\u00020\u00052\u0006\u0010`\u001a\u00020\u000e2\u0006\u0010[\u001a\u00020\\J\u0010\u0010a\u001a\u0004\u0018\u00010\b2\u0006\u0010b\u001a\u00020\nJ\u0014\u0010c\u001a\b\u0012\u0004\u0012\u00020d0\u00072\u0006\u0010e\u001a\u00020\bJ\u0014\u0010f\u001a\b\u0012\u0004\u0012\u00020d0\u00072\u0006\u0010e\u001a\u00020\bJ\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020\\0\u00072\u0006\u0010h\u001a\u00020\u00112\u0006\u0010i\u001a\u00020\u0011J\u0014\u0010g\u001a\b\u0012\u0004\u0012\u00020\\0\u00072\u0006\u0010e\u001a\u00020\bJ\u0014\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\u0006\u0010e\u001a\u00020\bJ\u0014\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\u0006\u0010e\u001a\u00020\bJ\u000e\u0010l\u001a\u00020\u00052\u0006\u0010e\u001a\u00020\bJ\u000e\u0010m\u001a\u00020\u00052\u0006\u0010e\u001a\u00020\bJ\u001e\u0010n\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\\2\u0006\u0010h\u001a\u00020\u00112\u0006\u0010i\u001a\u00020\u0011J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0005HÆ\u0003J\u000f\u0010q\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010r\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\t\u0010s\u001a\u00020\fHÆ\u0003J\u000f\u0010t\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003J\u000f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u001b\u0010v\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u0013HÆ\u0003J\u0015\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0013HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u0010y\u001a\u00020\u0015HÆ\u0003J\t\u0010z\u001a\u00020\u0005HÆ\u0003J\t\u0010{\u001a\u00020\u0005HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\t\u0010~\u001a\u00020\u001fHÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0016\u0010\u0082\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0013HÆ\u0003J\"\u0010\u0083\u0001\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110%\u0012\u0004\u0012\u00020\u00150\u0013HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020'HÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020)HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jî\u0002\u0010\u0088\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u00132\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00112\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u00132 \b\u0002\u0010$\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110%\u0012\u0004\u0012\u00020\u00150\u00132\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0015\u0010\u0089\u0001\u001a\u00020\u00052\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u008b\u0001\u001a\u00030\u008c\u0001HÖ\u0001J\n\u0010\u008d\u0001\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00104R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R#\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u0013¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\b\n\u0000\u001a\u0004\b=\u0010<R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010\u0018\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u00102R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u00102R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bF\u0010ER\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0013\u0010 \u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010!\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\bK\u0010JR\u0013\u0010\"\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\bL\u0010JR\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\b\n\u0000\u001a\u0004\bM\u0010<R)\u0010$\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110%\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\b\n\u0000\u001a\u0004\bN\u0010<R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0013\u0010,\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\bU\u0010JR\u0011\u0010V\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bW\u00102R\u0011\u0010X\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bY\u00102¨\u0006\u008e\u0001"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "", "form", "Lcom/wangzan101/mika/settings/ui/models/AddForm;", "formOpen", "", "providers", "", "Lcom/wangzan101/mika/settings/Provider;", "configs", "Lcom/wangzan101/mika/settings/ProviderConfig;", "roles", "Lcom/wangzan101/mika/settings/RoleChoices;", "groups", "Lcom/wangzan101/mika/core/model/ModelGroup;", "keyed", "", "", "providerKeyMap", "", "listing", "Lcom/wangzan101/mika/settings/ui/models/ListState;", "chatGptAccount", "Lcom/wangzan101/mika/settings/ui/models/ChatGptAccount;", "chatGptSignIn", "chatGptWelcome", "chatGptRevokeUnconfirmed", "xaiAccount", "Lcom/wangzan101/mika/settings/ui/models/SubscriptionAccount;", "openRouterAccount", "accountSignIn", "Lcom/wangzan101/mika/settings/ui/models/AccountSignInUi;", "signedInProvider", "probeNote", "pickToProbe", "manualPick", "retest", "Lkotlin/Pair;", "speech", "Lcom/wangzan101/mika/voice/SpeechChoice;", "systemSpeech", "Lcom/wangzan101/mika/voice/SystemCapability;", "sttCatalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "speechTesting", "<init>", "(Lcom/wangzan101/mika/settings/ui/models/AddForm;ZLjava/util/List;Ljava/util/List;Lcom/wangzan101/mika/settings/RoleChoices;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;Lcom/wangzan101/mika/settings/ui/models/ChatGptAccount;Lcom/wangzan101/mika/settings/ui/models/ListState;ZZLcom/wangzan101/mika/settings/ui/models/SubscriptionAccount;Lcom/wangzan101/mika/settings/ui/models/SubscriptionAccount;Lcom/wangzan101/mika/settings/ui/models/AccountSignInUi;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/wangzan101/mika/voice/SpeechChoice;Lcom/wangzan101/mika/voice/SystemCapability;Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Ljava/lang/String;)V", "getForm", "()Lcom/wangzan101/mika/settings/ui/models/AddForm;", "getFormOpen", "()Z", "getProviders", "()Ljava/util/List;", "getConfigs", "getRoles", "()Lcom/wangzan101/mika/settings/RoleChoices;", "getGroups", "getKeyed", "()Ljava/util/Set;", "getProviderKeyMap", "()Ljava/util/Map;", "getListing", "getChatGptAccount", "()Lcom/wangzan101/mika/settings/ui/models/ChatGptAccount;", "getChatGptSignIn", "()Lcom/wangzan101/mika/settings/ui/models/ListState;", "getChatGptWelcome", "getChatGptRevokeUnconfirmed", "getXaiAccount", "()Lcom/wangzan101/mika/settings/ui/models/SubscriptionAccount;", "getOpenRouterAccount", "getAccountSignIn", "()Lcom/wangzan101/mika/settings/ui/models/AccountSignInUi;", "getSignedInProvider", "()Ljava/lang/String;", "getProbeNote", "getPickToProbe", "getManualPick", "getRetest", "getSpeech", "()Lcom/wangzan101/mika/voice/SpeechChoice;", "getSystemSpeech", "()Lcom/wangzan101/mika/voice/SystemCapability;", "getSttCatalog", "()Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "getSpeechTesting", "showForm", "getShowForm", "canNext", "getCanNext", "configFor", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "configOf", "id", "usable", ProviderStore.USE_GROUP, "providerOf", "cfg", "options", "Lcom/wangzan101/mika/settings/ModelOption;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "sortedOptions", "rolesOf", "providerId", ProviderStore.USE_MODEL, "usedChatModels", "unverified", "untested", "signedOut", "picked", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelSetupUi {
    public static final int $stable = 8;
    private final AccountSignInUi accountSignIn;
    private final ChatGptAccount chatGptAccount;
    private final boolean chatGptRevokeUnconfirmed;
    private final ListState chatGptSignIn;
    private final boolean chatGptWelcome;
    private final List<ProviderConfig> configs;
    private final AddForm form;
    private final boolean formOpen;
    private final List<ModelGroup> groups;
    private final Set<String> keyed;
    private final Map<String, ListState> listing;
    private final Map<String, ListState> manualPick;
    private final SubscriptionAccount openRouterAccount;
    private final String pickToProbe;
    private final String probeNote;
    private final Map<String, List<String>> providerKeyMap;
    private final List<Provider> providers;
    private final Map<Pair<String, String>, ListState> retest;
    private final RoleChoices roles;
    private final String signedInProvider;
    private final SpeechChoice speech;
    private final String speechTesting;
    private final VoiceCatalogSnapshot sttCatalog;
    private final SystemCapability systemSpeech;
    private final SubscriptionAccount xaiAccount;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AddForm getForm() {
        return this.form;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ChatGptAccount getChatGptAccount() {
        return this.chatGptAccount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ListState getChatGptSignIn() {
        return this.chatGptSignIn;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getChatGptWelcome() {
        return this.chatGptWelcome;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getChatGptRevokeUnconfirmed() {
        return this.chatGptRevokeUnconfirmed;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final SubscriptionAccount getXaiAccount() {
        return this.xaiAccount;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final SubscriptionAccount getOpenRouterAccount() {
        return this.openRouterAccount;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final AccountSignInUi getAccountSignIn() {
        return this.accountSignIn;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSignedInProvider() {
        return this.signedInProvider;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getProbeNote() {
        return this.probeNote;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPickToProbe() {
        return this.pickToProbe;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFormOpen() {
        return this.formOpen;
    }

    public final Map<String, ListState> component20() {
        return this.manualPick;
    }

    public final Map<Pair<String, String>, ListState> component21() {
        return this.retest;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final SpeechChoice getSpeech() {
        return this.speech;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final SystemCapability getSystemSpeech() {
        return this.systemSpeech;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final VoiceCatalogSnapshot getSttCatalog() {
        return this.sttCatalog;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getSpeechTesting() {
        return this.speechTesting;
    }

    public final List<Provider> component3() {
        return this.providers;
    }

    public final List<ProviderConfig> component4() {
        return this.configs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RoleChoices getRoles() {
        return this.roles;
    }

    public final List<ModelGroup> component6() {
        return this.groups;
    }

    public final Set<String> component7() {
        return this.keyed;
    }

    public final Map<String, List<String>> component8() {
        return this.providerKeyMap;
    }

    public final Map<String, ListState> component9() {
        return this.listing;
    }

    public final ModelSetupUi copy(AddForm form, boolean formOpen, List<Provider> providers, List<ProviderConfig> configs, RoleChoices roles, List<ModelGroup> groups, Set<String> keyed, Map<String, ? extends List<String>> providerKeyMap, Map<String, ? extends ListState> listing, ChatGptAccount chatGptAccount, ListState chatGptSignIn, boolean chatGptWelcome, boolean chatGptRevokeUnconfirmed, SubscriptionAccount xaiAccount, SubscriptionAccount openRouterAccount, AccountSignInUi accountSignIn, String signedInProvider, String probeNote, String pickToProbe, Map<String, ? extends ListState> manualPick, Map<Pair<String, String>, ? extends ListState> retest, SpeechChoice speech, SystemCapability systemSpeech, VoiceCatalogSnapshot sttCatalog, String speechTesting) {
        Intrinsics.checkNotNullParameter(form, "form");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(configs, "configs");
        Intrinsics.checkNotNullParameter(roles, "roles");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(keyed, "keyed");
        Intrinsics.checkNotNullParameter(providerKeyMap, "providerKeyMap");
        Intrinsics.checkNotNullParameter(listing, "listing");
        Intrinsics.checkNotNullParameter(chatGptSignIn, "chatGptSignIn");
        Intrinsics.checkNotNullParameter(accountSignIn, "accountSignIn");
        Intrinsics.checkNotNullParameter(manualPick, "manualPick");
        Intrinsics.checkNotNullParameter(retest, "retest");
        Intrinsics.checkNotNullParameter(speech, "speech");
        Intrinsics.checkNotNullParameter(systemSpeech, "systemSpeech");
        return new ModelSetupUi(form, formOpen, providers, configs, roles, groups, keyed, providerKeyMap, listing, chatGptAccount, chatGptSignIn, chatGptWelcome, chatGptRevokeUnconfirmed, xaiAccount, openRouterAccount, accountSignIn, signedInProvider, probeNote, pickToProbe, manualPick, retest, speech, systemSpeech, sttCatalog, speechTesting);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelSetupUi)) {
            return false;
        }
        ModelSetupUi modelSetupUi = (ModelSetupUi) other;
        return Intrinsics.areEqual(this.form, modelSetupUi.form) && this.formOpen == modelSetupUi.formOpen && Intrinsics.areEqual(this.providers, modelSetupUi.providers) && Intrinsics.areEqual(this.configs, modelSetupUi.configs) && Intrinsics.areEqual(this.roles, modelSetupUi.roles) && Intrinsics.areEqual(this.groups, modelSetupUi.groups) && Intrinsics.areEqual(this.keyed, modelSetupUi.keyed) && Intrinsics.areEqual(this.providerKeyMap, modelSetupUi.providerKeyMap) && Intrinsics.areEqual(this.listing, modelSetupUi.listing) && Intrinsics.areEqual(this.chatGptAccount, modelSetupUi.chatGptAccount) && Intrinsics.areEqual(this.chatGptSignIn, modelSetupUi.chatGptSignIn) && this.chatGptWelcome == modelSetupUi.chatGptWelcome && this.chatGptRevokeUnconfirmed == modelSetupUi.chatGptRevokeUnconfirmed && Intrinsics.areEqual(this.xaiAccount, modelSetupUi.xaiAccount) && Intrinsics.areEqual(this.openRouterAccount, modelSetupUi.openRouterAccount) && Intrinsics.areEqual(this.accountSignIn, modelSetupUi.accountSignIn) && Intrinsics.areEqual(this.signedInProvider, modelSetupUi.signedInProvider) && Intrinsics.areEqual(this.probeNote, modelSetupUi.probeNote) && Intrinsics.areEqual(this.pickToProbe, modelSetupUi.pickToProbe) && Intrinsics.areEqual(this.manualPick, modelSetupUi.manualPick) && Intrinsics.areEqual(this.retest, modelSetupUi.retest) && Intrinsics.areEqual(this.speech, modelSetupUi.speech) && Intrinsics.areEqual(this.systemSpeech, modelSetupUi.systemSpeech) && Intrinsics.areEqual(this.sttCatalog, modelSetupUi.sttCatalog) && Intrinsics.areEqual(this.speechTesting, modelSetupUi.speechTesting);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.form.hashCode() * 31) + Boolean.hashCode(this.formOpen)) * 31) + this.providers.hashCode()) * 31) + this.configs.hashCode()) * 31) + this.roles.hashCode()) * 31) + this.groups.hashCode()) * 31) + this.keyed.hashCode()) * 31) + this.providerKeyMap.hashCode()) * 31) + this.listing.hashCode()) * 31;
        ChatGptAccount chatGptAccount = this.chatGptAccount;
        int iHashCode2 = (((((((iHashCode + (chatGptAccount == null ? 0 : chatGptAccount.hashCode())) * 31) + this.chatGptSignIn.hashCode()) * 31) + Boolean.hashCode(this.chatGptWelcome)) * 31) + Boolean.hashCode(this.chatGptRevokeUnconfirmed)) * 31;
        SubscriptionAccount subscriptionAccount = this.xaiAccount;
        int iHashCode3 = (iHashCode2 + (subscriptionAccount == null ? 0 : subscriptionAccount.hashCode())) * 31;
        SubscriptionAccount subscriptionAccount2 = this.openRouterAccount;
        int iHashCode4 = (((iHashCode3 + (subscriptionAccount2 == null ? 0 : subscriptionAccount2.hashCode())) * 31) + this.accountSignIn.hashCode()) * 31;
        String str = this.signedInProvider;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.probeNote;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pickToProbe;
        int iHashCode7 = (((((((((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.manualPick.hashCode()) * 31) + this.retest.hashCode()) * 31) + this.speech.hashCode()) * 31) + this.systemSpeech.hashCode()) * 31;
        VoiceCatalogSnapshot voiceCatalogSnapshot = this.sttCatalog;
        int iHashCode8 = (iHashCode7 + (voiceCatalogSnapshot == null ? 0 : voiceCatalogSnapshot.hashCode())) * 31;
        String str4 = this.speechTesting;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ModelSetupUi(form=" + this.form + ", formOpen=" + this.formOpen + ", providers=" + this.providers + ", configs=" + this.configs + ", roles=" + this.roles + ", groups=" + this.groups + ", keyed=" + this.keyed + ", providerKeyMap=" + this.providerKeyMap + ", listing=" + this.listing + ", chatGptAccount=" + this.chatGptAccount + ", chatGptSignIn=" + this.chatGptSignIn + ", chatGptWelcome=" + this.chatGptWelcome + ", chatGptRevokeUnconfirmed=" + this.chatGptRevokeUnconfirmed + ", xaiAccount=" + this.xaiAccount + ", openRouterAccount=" + this.openRouterAccount + ", accountSignIn=" + this.accountSignIn + ", signedInProvider=" + this.signedInProvider + ", probeNote=" + this.probeNote + ", pickToProbe=" + this.pickToProbe + ", manualPick=" + this.manualPick + ", retest=" + this.retest + ", speech=" + this.speech + ", systemSpeech=" + this.systemSpeech + ", sttCatalog=" + this.sttCatalog + ", speechTesting=" + this.speechTesting + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModelSetupUi(AddForm form, boolean z, List<Provider> providers, List<ProviderConfig> configs, RoleChoices roles, List<ModelGroup> groups, Set<String> keyed, Map<String, ? extends List<String>> providerKeyMap, Map<String, ? extends ListState> listing, ChatGptAccount chatGptAccount, ListState chatGptSignIn, boolean z2, boolean z3, SubscriptionAccount subscriptionAccount, SubscriptionAccount subscriptionAccount2, AccountSignInUi accountSignIn, String str, String str2, String str3, Map<String, ? extends ListState> manualPick, Map<Pair<String, String>, ? extends ListState> retest, SpeechChoice speech, SystemCapability systemSpeech, VoiceCatalogSnapshot voiceCatalogSnapshot, String str4) {
        Intrinsics.checkNotNullParameter(form, "form");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(configs, "configs");
        Intrinsics.checkNotNullParameter(roles, "roles");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(keyed, "keyed");
        Intrinsics.checkNotNullParameter(providerKeyMap, "providerKeyMap");
        Intrinsics.checkNotNullParameter(listing, "listing");
        Intrinsics.checkNotNullParameter(chatGptSignIn, "chatGptSignIn");
        Intrinsics.checkNotNullParameter(accountSignIn, "accountSignIn");
        Intrinsics.checkNotNullParameter(manualPick, "manualPick");
        Intrinsics.checkNotNullParameter(retest, "retest");
        Intrinsics.checkNotNullParameter(speech, "speech");
        Intrinsics.checkNotNullParameter(systemSpeech, "systemSpeech");
        this.form = form;
        this.formOpen = z;
        this.providers = providers;
        this.configs = configs;
        this.roles = roles;
        this.groups = groups;
        this.keyed = keyed;
        this.providerKeyMap = providerKeyMap;
        this.listing = listing;
        this.chatGptAccount = chatGptAccount;
        this.chatGptSignIn = chatGptSignIn;
        this.chatGptWelcome = z2;
        this.chatGptRevokeUnconfirmed = z3;
        this.xaiAccount = subscriptionAccount;
        this.openRouterAccount = subscriptionAccount2;
        this.accountSignIn = accountSignIn;
        this.signedInProvider = str;
        this.probeNote = str2;
        this.pickToProbe = str3;
        this.manualPick = manualPick;
        this.retest = retest;
        this.speech = speech;
        this.systemSpeech = systemSpeech;
        this.sttCatalog = voiceCatalogSnapshot;
        this.speechTesting = str4;
    }

    public final AddForm getForm() {
        return this.form;
    }

    public final boolean getFormOpen() {
        return this.formOpen;
    }

    public /* synthetic */ ModelSetupUi(AddForm addForm, boolean z, List list, List list2, RoleChoices roleChoices, List list3, Set set, Map map, Map map2, ChatGptAccount chatGptAccount, ListState listState, boolean z2, boolean z3, SubscriptionAccount subscriptionAccount, SubscriptionAccount subscriptionAccount2, AccountSignInUi accountSignInUi, String str, String str2, String str3, Map map3, Map map4, SpeechChoice speechChoice, SystemCapability systemCapability, VoiceCatalogSnapshot voiceCatalogSnapshot, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        RoleChoices roleChoices2;
        boolean z4 = (i & 2) != 0 ? false : z;
        List listEmptyList = (i & 4) != 0 ? CollectionsKt.emptyList() : list;
        List listEmptyList2 = (i & 8) != 0 ? CollectionsKt.emptyList() : list2;
        if ((i & 16) != 0) {
            roleChoices2 = new RoleChoices(null, null, null, null, null, null, null, null, 255, null);
        } else {
            roleChoices2 = roleChoices;
        }
        this(addForm, z4, listEmptyList, listEmptyList2, roleChoices2, (i & 32) != 0 ? CollectionsKt.emptyList() : list3, (i & 64) != 0 ? SetsKt.emptySet() : set, (i & 128) != 0 ? MapsKt.emptyMap() : map, (i & 256) != 0 ? MapsKt.emptyMap() : map2, (i & 512) != 0 ? null : chatGptAccount, (i & 1024) != 0 ? ListState.Idle.INSTANCE : listState, (i & 2048) != 0 ? false : z2, (i & 4096) == 0 ? z3 : false, (i & 8192) != 0 ? null : subscriptionAccount, (i & 16384) != 0 ? null : subscriptionAccount2, (i & 32768) != 0 ? new AccountSignInUi(null, false, null, null, 0L, null, 63, null) : accountSignInUi, (i & 65536) != 0 ? null : str, (i & 131072) != 0 ? null : str2, (i & 262144) != 0 ? null : str3, (i & 524288) != 0 ? MapsKt.emptyMap() : map3, (i & 1048576) != 0 ? MapsKt.emptyMap() : map4, (i & 2097152) != 0 ? SpeechChoice.Auto.INSTANCE : speechChoice, (i & 4194304) != 0 ? new SystemCapability(false, false, false, 4, null) : systemCapability, (i & 8388608) != 0 ? null : voiceCatalogSnapshot, (i & 16777216) == 0 ? str4 : null);
    }

    public final List<Provider> getProviders() {
        return this.providers;
    }

    public final List<ProviderConfig> getConfigs() {
        return this.configs;
    }

    public final RoleChoices getRoles() {
        return this.roles;
    }

    public final List<ModelGroup> getGroups() {
        return this.groups;
    }

    public final Set<String> getKeyed() {
        return this.keyed;
    }

    public final Map<String, List<String>> getProviderKeyMap() {
        return this.providerKeyMap;
    }

    public final Map<String, ListState> getListing() {
        return this.listing;
    }

    public final ChatGptAccount getChatGptAccount() {
        return this.chatGptAccount;
    }

    public final ListState getChatGptSignIn() {
        return this.chatGptSignIn;
    }

    public final boolean getChatGptWelcome() {
        return this.chatGptWelcome;
    }

    public final boolean getChatGptRevokeUnconfirmed() {
        return this.chatGptRevokeUnconfirmed;
    }

    public final SubscriptionAccount getXaiAccount() {
        return this.xaiAccount;
    }

    public final SubscriptionAccount getOpenRouterAccount() {
        return this.openRouterAccount;
    }

    public final AccountSignInUi getAccountSignIn() {
        return this.accountSignIn;
    }

    public final String getSignedInProvider() {
        return this.signedInProvider;
    }

    public final String getProbeNote() {
        return this.probeNote;
    }

    public final String getPickToProbe() {
        return this.pickToProbe;
    }

    public final Map<String, ListState> getManualPick() {
        return this.manualPick;
    }

    public final Map<Pair<String, String>, ListState> getRetest() {
        return this.retest;
    }

    public final SpeechChoice getSpeech() {
        return this.speech;
    }

    public final SystemCapability getSystemSpeech() {
        return this.systemSpeech;
    }

    public final VoiceCatalogSnapshot getSttCatalog() {
        return this.sttCatalog;
    }

    public final String getSpeechTesting() {
        return this.speechTesting;
    }

    public final boolean getShowForm() {
        return this.formOpen || this.providers.isEmpty();
    }

    public final boolean getCanNext() {
        return this.roles.getHasMain();
    }

    public final ProviderConfig configFor(ModelRole role) {
        Object next;
        List<GroupMember> enabledMembers;
        GroupMember groupMember;
        Intrinsics.checkNotNullParameter(role, "role");
        String strResolveConfig = this.roles.resolveConfig(role);
        Object obj = null;
        if (strResolveConfig == null) {
            Iterator<T> it = this.groups.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ModelGroup) next).getId(), this.roles.resolveGroup(role)));
            ModelGroup modelGroup = (ModelGroup) next;
            strResolveConfig = (modelGroup == null || (enabledMembers = modelGroup.getEnabledMembers()) == null || (groupMember = (GroupMember) CollectionsKt.firstOrNull((List) enabledMembers)) == null) ? null : groupMember.getConfigId();
        }
        if (strResolveConfig == null) {
            return null;
        }
        for (Object obj2 : this.configs) {
            if (Intrinsics.areEqual(((ProviderConfig) obj2).getId(), strResolveConfig)) {
                obj = obj2;
                break;
            }
        }
        return (ProviderConfig) obj;
    }

    public final ProviderConfig configOf(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this.configs.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((ProviderConfig) next).getId(), id)) {
                return (ProviderConfig) next;
            }
        }
        next = null;
        return (ProviderConfig) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Capabilities usable$lambda$4(ModelSetupUi modelSetupUi, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ProviderConfig providerConfigConfigOf = modelSetupUi.configOf(id);
        if (providerConfigConfigOf != null) {
            return providerConfigConfigOf.getCapabilities();
        }
        return null;
    }

    public final boolean usable(ModelGroup group, ModelRole role) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(role, "role");
        return group.usableFor(role, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupUi$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupUi.usable$lambda$4(this.f$0, (String) obj);
            }
        });
    }

    public final Provider providerOf(ProviderConfig cfg) {
        Object next;
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        Iterator<T> it = this.providers.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((Provider) next).getId(), cfg.getProviderId())) {
                return (Provider) next;
            }
        }
        next = null;
        return (Provider) next;
    }

    public final List<ModelOption> options(Provider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return ModelOptions.ofProvider$default(ModelOptions.INSTANCE, p, this.configs, false, 4, null);
    }

    public final List<ModelOption> sortedOptions(final Provider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return CollectionsKt.sortedWith(ModelOptions.INSTANCE.ofProvider(p, this.configs, true), new Comparator() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupUi$sortedOptions$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(this.this$0.rolesOf(p.getId(), ((ModelOption) t).getId()).isEmpty() ? 1 : 0), Integer.valueOf(this.this$0.rolesOf(p.getId(), ((ModelOption) t2).getId()).isEmpty() ? 1 : 0));
            }
        });
    }

    public final List<ModelRole> rolesOf(String providerId, String model) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        EnumEntries<ModelRole> entries = ModelRole.getEntries();
        ArrayList arrayList = new ArrayList();
        for (ModelRole modelRole : entries) {
            ProviderConfig providerConfigConfigFor = configFor(modelRole);
            if (providerConfigConfigFor != null && Intrinsics.areEqual(providerConfigConfigFor.getProviderId(), providerId) && Intrinsics.areEqual(providerConfigConfigFor.getModel(), model)) {
                arrayList.add(modelRole);
            }
        }
        return arrayList;
    }

    public final List<ModelRole> rolesOf(Provider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        EnumEntries<ModelRole> entries = ModelRole.getEntries();
        ArrayList arrayList = new ArrayList();
        for (ModelRole modelRole : entries) {
            ProviderConfig providerConfigConfigFor = configFor(modelRole);
            if (Intrinsics.areEqual(providerConfigConfigFor != null ? providerConfigConfigFor.getProviderId() : null, p.getId())) {
                arrayList.add(modelRole);
            }
        }
        return arrayList;
    }

    public final List<String> usedChatModels(Provider p) {
        Object next;
        Intrinsics.checkNotNullParameter(p, "p");
        Set<String> referenced = this.roles.getReferenced();
        ArrayList arrayList = new ArrayList();
        for (String str : referenced) {
            Iterator<T> it = this.configs.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ProviderConfig providerConfig = (ProviderConfig) next;
                if (Intrinsics.areEqual(providerConfig.getId(), str) && Intrinsics.areEqual(providerConfig.getProviderId(), p.getId())) {
                    break;
                }
            }
            ProviderConfig providerConfig2 = (ProviderConfig) next;
            String model = providerConfig2 != null ? providerConfig2.getModel() : null;
            if (model != null) {
                arrayList.add(model);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listDistinct) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List<String> unverified(Provider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        List<String> listUsedChatModels = usedChatModels(p);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listUsedChatModels) {
            if (p.untested((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean untested(Provider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return p.getSavedUntested();
    }

    public final boolean signedOut(Provider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (p.getKind() == ProviderConfig.Kind.ChatGpt) {
            ChatGptAccount chatGptAccount = this.chatGptAccount;
            if (chatGptAccount != null && chatGptAccount.getSignedIn()) {
                return false;
            }
        } else if (p.getKind() == ProviderConfig.Kind.Xai) {
            SubscriptionAccount subscriptionAccount = this.xaiAccount;
            if (subscriptionAccount != null && subscriptionAccount.getSignedIn()) {
                return false;
            }
        } else if (p.getSignIn() == null || this.keyed.contains(p.getId())) {
            return false;
        }
        return true;
    }

    public final boolean picked(ModelRole role, String providerId, String model) {
        String configId;
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        RoleChoice roleChoice = this.roles.get(role);
        Object obj = null;
        RoleChoice.Model model2 = roleChoice instanceof RoleChoice.Model ? (RoleChoice.Model) roleChoice : null;
        if (model2 == null || (configId = model2.getConfigId()) == null) {
            return false;
        }
        for (Object obj2 : this.configs) {
            if (Intrinsics.areEqual(((ProviderConfig) obj2).getId(), configId)) {
                obj = obj2;
                break;
            }
        }
        ProviderConfig providerConfig = (ProviderConfig) obj;
        return providerConfig != null && Intrinsics.areEqual(providerConfig.getProviderId(), providerId) && Intrinsics.areEqual(providerConfig.getModel(), model);
    }
}
