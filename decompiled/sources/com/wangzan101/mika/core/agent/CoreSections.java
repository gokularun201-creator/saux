package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.capability.PromptEnv;
import com.wangzan101.mika.core.capability.PromptSections;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SystemPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/agent/CoreSections;", "Lcom/wangzan101/mika/core/capability/PromptSections;", "<init>", "()V", "sections", "", "", "env", "Lcom/wangzan101/mika/core/capability/PromptEnv;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoreSections implements PromptSections {
    public static final CoreSections INSTANCE = new CoreSections();

    private CoreSections() {
    }

    @Override // com.wangzan101.mika.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        String[] strArr = new String[5];
        String strGate = env.gate(SystemPrompt.INSTANCE.read$core("groups"));
        if (StringsKt.lines(strGate).size() <= 1) {
            strGate = null;
        }
        strArr[0] = strGate;
        String str = SystemPrompt.INSTANCE.read$core("channels");
        if (env.getScreens() < 2) {
            str = null;
        }
        strArr[1] = str;
        String str2 = SystemPrompt.INSTANCE.read$core("handover");
        if (env.getOpenScreens() < 1) {
            str2 = null;
        }
        strArr[2] = str2;
        String str3 = SystemPrompt.INSTANCE.read$core("inline-screen");
        if (!env.getInlineScreen() || env.getOpenScreens() < 1) {
            str3 = null;
        }
        strArr[3] = str3;
        strArr[4] = env.getOffered().contains(BatchRunnerKt.DO_STEPS_TOOL) ? SystemPrompt.INSTANCE.read$core("batch") : null;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOfNotNull, 10));
        Iterator it = listListOfNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(env.gate((String) it.next()));
        }
        return arrayList;
    }
}
