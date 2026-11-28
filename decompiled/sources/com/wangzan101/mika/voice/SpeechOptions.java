package com.wangzan101.mika.voice;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechOptions;", "", "<init>", "()V", "groups", "", "Lcom/wangzan101/mika/voice/SpeechOptions$Group;", "providers", "Lcom/wangzan101/mika/settings/Provider;", ShellService.KEY_COPY_SUMMARY, "Lcom/wangzan101/mika/voice/SpeechOptions$Summary;", "choice", "Lcom/wangzan101/mika/voice/SpeechChoice;", "system", "Lcom/wangzan101/mika/voice/SystemCapability;", "probeFailure", "", "e", "", "systemSummary", "Group", "Summary", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechOptions {
    public static final int $stable = 0;
    public static final SpeechOptions INSTANCE = new SpeechOptions();

    private SpeechOptions() {
    }

    /* JADX INFO: compiled from: SpeechOptions.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechOptions$Group;", "", "provider", "Lcom/wangzan101/mika/settings/Provider;", "models", "", "", "<init>", "(Lcom/wangzan101/mika/settings/Provider;Ljava/util/List;)V", "getProvider", "()Lcom/wangzan101/mika/settings/Provider;", "getModels", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Group {
        public static final int $stable = 8;
        private final List<String> models;
        private final Provider provider;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Group copy$default(Group group, Provider provider, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                provider = group.provider;
            }
            if ((i & 2) != 0) {
                list = group.models;
            }
            return group.copy(provider, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Provider getProvider() {
            return this.provider;
        }

        public final List<String> component2() {
            return this.models;
        }

        public final Group copy(Provider provider, List<String> models) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(models, "models");
            return new Group(provider, models);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Group)) {
                return false;
            }
            Group group = (Group) other;
            return Intrinsics.areEqual(this.provider, group.provider) && Intrinsics.areEqual(this.models, group.models);
        }

        public int hashCode() {
            return (this.provider.hashCode() * 31) + this.models.hashCode();
        }

        public String toString() {
            return "Group(provider=" + this.provider + ", models=" + this.models + ")";
        }

        public Group(Provider provider, List<String> models) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(models, "models");
            this.provider = provider;
            this.models = models;
        }

        public final List<String> getModels() {
            return this.models;
        }

        public final Provider getProvider() {
            return this.provider;
        }
    }

    public final List<Group> groups(List<Provider> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Transcriber.Companion companion = Transcriber.INSTANCE;
        ArrayList arrayList = new ArrayList();
        for (Object obj : providers) {
            if (companion.supports((Provider) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList<Provider> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Provider provider : arrayList2) {
            List<ListedModel> models = provider.getModels();
            if (models == null) {
                models = CollectionsKt.emptyList();
            }
            List<ListedModel> list = models;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList4.add(((ListedModel) it.next()).getId());
            }
            arrayList3.add(new Group(provider, arrayList4));
        }
        return arrayList3;
    }

    /* JADX INFO: compiled from: SpeechOptions.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechOptions$Summary;", "", TerminalActivity.EXTRA_TITLE, "", "sub", "subOk", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getSub", "getSubOk", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Summary {
        public static final int $stable = 0;
        private final String sub;
        private final boolean subOk;
        private final String title;

        public static /* synthetic */ Summary copy$default(Summary summary, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = summary.title;
            }
            if ((i & 2) != 0) {
                str2 = summary.sub;
            }
            if ((i & 4) != 0) {
                z = summary.subOk;
            }
            return summary.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSub() {
            return this.sub;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getSubOk() {
            return this.subOk;
        }

        public final Summary copy(String title, String sub, boolean subOk) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new Summary(title, sub, subOk);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.areEqual(this.title, summary.title) && Intrinsics.areEqual(this.sub, summary.sub) && this.subOk == summary.subOk;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.sub;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.subOk);
        }

        public String toString() {
            return "Summary(title=" + this.title + ", sub=" + this.sub + ", subOk=" + this.subOk + ")";
        }

        public Summary(String title, String str, boolean z) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.sub = str;
            this.subOk = z;
        }

        public final String getSub() {
            return this.sub;
        }

        public final boolean getSubOk() {
            return this.subOk;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final Summary summary(SpeechChoice choice, SystemCapability system, List<Provider> providers) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Object obj = null;
        Summary summary = new Summary(UiTextKt.tr(R.string.settings_not_set, new Object[0]), null, false);
        Summary summary2 = new Summary(UiTextKt.tr(R.string.speech_system, new Object[0]), UiTextKt.tr(R.string.speech_system_silent, new Object[0]), false);
        if (Intrinsics.areEqual(choice, SpeechChoice.Off.INSTANCE)) {
            return new Summary(UiTextKt.tr(R.string.models_off, new Object[0]), null, false);
        }
        if (choice instanceof SpeechChoice.Doubao) {
            return new Summary(UiTextKt.tr(R.string.speech_doubao_model, new Object[0]), UiTextKt.tr(R.string.speech_doubao_provider, new Object[0]), false);
        }
        if (choice instanceof SpeechChoice.FunAsr) {
            return new Summary(UiTextKt.tr(R.string.speech_funasr_model, new Object[0]), FunAsrProtocol.INSTANCE.hostOf(((SpeechChoice.FunAsr) choice).getUrl()), false);
        }
        if (choice instanceof SpeechChoice.Bailian) {
            SpeechChoice.Bailian bailian = (SpeechChoice.Bailian) choice;
            return new Summary(bailian.getModel(), UiTextKt.tr(R.string.speech_bailian_provider, new Object[0]) + " · " + UiTextKt.tr(bailian.getRegion() == BailianRegion.Singapore ? R.string.speech_bailian_singapore : R.string.speech_bailian_beijing, new Object[0]), false);
        }
        if (Intrinsics.areEqual(choice, SpeechChoice.Auto.INSTANCE)) {
            if (system.getUsable()) {
                return systemSummary(system);
            }
            if (!system.getAvailable()) {
                return summary;
            }
        } else if (Intrinsics.areEqual(choice, SpeechChoice.System.INSTANCE)) {
            if (system.getUsable()) {
                return systemSummary(system);
            }
            if (!system.getAvailable()) {
                return new Summary(UiTextKt.tr(R.string.speech_system, new Object[0]), UiTextKt.tr(R.string.speech_system_gone, new Object[0]), false);
            }
        } else {
            if (!(choice instanceof SpeechChoice.Provider)) {
                throw new NoWhenBranchMatchedException();
            }
            for (Object obj2 : providers) {
                if (Intrinsics.areEqual(((Provider) obj2).getId(), ((SpeechChoice.Provider) choice).getProviderId())) {
                    obj = obj2;
                    break;
                }
            }
            Provider provider = (Provider) obj;
            return provider == null ? summary : new Summary(((SpeechChoice.Provider) choice).getModel(), provider.getName(), false);
        }
        return summary2;
    }

    public final String probeFailure(Throwable e) {
        boolean z;
        Intrinsics.checkNotNullParameter(e, "e");
        if ((e instanceof ModelError.Auth) || (((z = e instanceof LiveAsrError)) && ((LiveAsrError) e).getAuth())) {
            return UiTextKt.tr(R.string.speech_live_auth, new Object[0]);
        }
        if (z) {
            return UiTextKt.tr(R.string.speech_live_refused, ((LiveAsrError) e).getCode());
        }
        return e instanceof ModelError.RateLimited ? UiTextKt.tr(R.string.speech_live_refused, "429") : UiTextKt.tr(R.string.speech_live_unreachable, new Object[0]);
    }

    private final Summary systemSummary(SystemCapability system) {
        return new Summary(UiTextKt.tr(R.string.speech_system, new Object[0]), UiTextKt.tr(system.getOnDevice() ? R.string.speech_system_offline : R.string.speech_system_online, new Object[0]), system.getOnDevice());
    }
}
