package com.wangzan101.mika.frontdesk;

import android.content.Context;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.ThinkModel;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"deskModel", "Lcom/wangzan101/mika/core/model/ChatModel;", "context", "Landroid/content/Context;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeskModelKt {

    /* JADX INFO: compiled from: DeskModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ThinkModel.values().length];
            try {
                iArr[ThinkModel.Light.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThinkModel.Main.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ChatModel deskModel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ThinkModel think = VoiceModelEnvironment.INSTANCE.get(context).getCatalog().getState().getValue().getSelections().getThink();
        ProviderStore providerStore = ProviderStore.INSTANCE.get(context);
        int i = WhenMappings.$EnumSwitchMapping$0[think.ordinal()];
        if (i == 1) {
            ChatModel chatModelM8367modelForp1OjvMs$default = ProviderModelFactoryKt.m8367modelForp1OjvMs$default(providerStore, ModelRole.Light, null, 2, null);
            return chatModelM8367modelForp1OjvMs$default == null ? ProviderModelFactoryKt.m8367modelForp1OjvMs$default(providerStore, ModelRole.Main, null, 2, null) : chatModelM8367modelForp1OjvMs$default;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return ProviderModelFactoryKt.m8367modelForp1OjvMs$default(providerStore, ModelRole.Main, null, 2, null);
    }
}
