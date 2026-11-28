package com.wangzan101.mika.core.cap.audio;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: AudioGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/cap/audio/AudioGroup;", "", "<init>", "()V", "tools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "getTools", "()Ljava/util/List;", "forTask", "saveEnabled", "", "askBeforeSave", "speakTool", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioGroup {
    public static final AudioGroup INSTANCE = new AudioGroup();
    private static final List<AgentTool> tools = CollectionsKt.listOf((Object[]) new AgentTool[]{AudioGenerate.INSTANCE, new AudioSave(true), Speak.INSTANCE});

    private AudioGroup() {
    }

    public final List<AgentTool> getTools() {
        return tools;
    }

    public final List<AgentTool> forTask(boolean saveEnabled, boolean askBeforeSave, boolean speakTool) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(AudioGenerate.INSTANCE);
        if (speakTool) {
            listCreateListBuilder.add(Speak.INSTANCE);
        }
        if (saveEnabled) {
            listCreateListBuilder.add(new AudioSave(askBeforeSave));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }
}
