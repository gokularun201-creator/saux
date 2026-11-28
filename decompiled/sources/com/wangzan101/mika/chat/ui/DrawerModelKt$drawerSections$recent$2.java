package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.chat.ConversationSummary;
import java.time.ZoneId;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class DrawerModelKt$drawerSections$recent$2 extends FunctionReferenceImpl implements Function1<ConversationSummary, DrawerConversation> {
    final /* synthetic */ Map<String, ConversationSummary> $byId;
    final /* synthetic */ boolean $canSwitch;
    final /* synthetic */ CurrentConversation $current;
    final /* synthetic */ long $now;
    final /* synthetic */ Map<String, String> $projectNames;
    final /* synthetic */ Set<String> $runningIds;
    final /* synthetic */ ZoneId $zone;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DrawerModelKt$drawerSections$recent$2(CurrentConversation currentConversation, boolean z, Set<String> set, Map<String, String> map, Map<String, ConversationSummary> map2, long j, ZoneId zoneId) {
        super(1, Intrinsics.Kotlin.class, "entry", "drawerSections$entry(Lcom/wangzan101/mika/chat/ui/CurrentConversation;ZLjava/util/Set;Ljava/util/Map;Ljava/util/Map;JLjava/time/ZoneId;Lcom/wangzan101/mika/chat/ConversationSummary;)Lcom/wangzan101/mika/chat/ui/DrawerConversation;", 0);
        this.$current = currentConversation;
        this.$canSwitch = z;
        this.$runningIds = set;
        this.$projectNames = map;
        this.$byId = map2;
        this.$now = j;
        this.$zone = zoneId;
    }

    @Override // kotlin.jvm.functions.Function1
    public final DrawerConversation invoke(ConversationSummary p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return DrawerModelKt.drawerSections$entry(this.$current, this.$canSwitch, this.$runningIds, this.$projectNames, this.$byId, this.$now, this.$zone, p0);
    }
}
