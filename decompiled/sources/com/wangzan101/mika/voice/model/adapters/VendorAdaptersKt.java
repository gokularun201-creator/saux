package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.voice.model.VoiceCredentials;
import com.wangzan101.mika.voice.model.VoiceModelError;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VendorAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0005H\u0082\b\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0007"}, d2 = {"need", "", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "field", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "needRegion", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VendorAdaptersKt {
    private static final String need(VoiceCredentials voiceCredentials, Function1<? super VoiceCredentials, String> function1) throws VoiceModelError.MissingCredentials {
        String strInvoke = function1.invoke(voiceCredentials);
        if (StringsKt.isBlank(strInvoke)) {
            throw new VoiceModelError.MissingCredentials(null, 1, null);
        }
        return strInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String needRegion(String str) throws VoiceModelError.IncompleteConfig {
        String str2 = str;
        if (StringsKt.isBlank(str2)) {
            throw new VoiceModelError.IncompleteConfig("Region is missing");
        }
        return str2;
    }
}
