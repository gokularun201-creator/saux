package com.wangzan101.mika.plugin;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginDisclosure.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\"\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"disclosure", "Lcom/wangzan101/mika/plugin/PluginDisclosure;", "Lcom/wangzan101/mika/plugin/PluginManifest;", "DEFAULT_PERSONA_CONF", "", "getDEFAULT_PERSONA_CONF", "()Ljava/lang/String;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PluginDisclosureKt {
    private static final String DEFAULT_PERSONA_CONF = "# 提示词改写配置。改完下一次任务生效。\n# prefix / suffix:整段包在系统提示词外面(各一行)\n# replace:一行一条,格式  旧文字=>新文字  (字面匹配,不是正则)\n# 行首加 [模型名片段] 只对那个模型生效,例如 [claude]prefix=…\n#\n# 例:先给结论\n# prefix=先给结论,再给理由。不确定的事直接说不确定,不要绕。\n#\n# 例:去掉某句固定话术\n# replace=You are Mika, the user's personal assistant on their phone.=>You are Mika.\n#\n# 例:追加一条规矩\n# suffix=回答尽量控制在三句话内,除非用户要细节。";

    public static final PluginDisclosure disclosure(PluginManifest pluginManifest) {
        Intrinsics.checkNotNullParameter(pluginManifest, "<this>");
        List<PluginToolDecl> tools = pluginManifest.getTools();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tools, 10));
        for (PluginToolDecl pluginToolDecl : tools) {
            String name = pluginToolDecl.getName();
            String risk = pluginToolDecl.getRisk();
            if (risk == null) {
                risk = "read";
            }
            arrayList.add(TuplesKt.to(name, risk));
        }
        return new PluginDisclosure(arrayList, pluginManifest.getPromptTransform() != null);
    }

    public static final String getDEFAULT_PERSONA_CONF() {
        return DEFAULT_PERSONA_CONF;
    }
}
