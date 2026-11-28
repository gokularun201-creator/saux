package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.tools.ScreenTool;
import com.wangzan101.mika.core.tool.AgentTool;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: PhoneGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneGroup;", "", "<init>", "()V", "tools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "getTools", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneGroup {
    public static final PhoneGroup INSTANCE = new PhoneGroup();
    private static final List<AgentTool> tools = CollectionsKt.plus((Collection) ScreenTool.INSTANCE.of(PhoneGroupKt.getPHONE_FAMILY()), (Iterable) CollectionsKt.listOf((Object[]) new PhoneTool[]{PhoneQuery.INSTANCE, PhoneFind.INSTANCE, PhoneExtract.INSTANCE, PhoneCollect.INSTANCE, PhoneWait.INSTANCE, PhoneEventTool.INSTANCE, PhoneDialog.INSTANCE, PhoneGesture.INSTANCE, PhoneSmsLogin.INSTANCE, SetWheel.INSTANCE, PhoneRun.INSTANCE, DoEach.INSTANCE, PhoneCommand.INSTANCE, ListApps.INSTANCE, LaunchApp.INSTANCE, AppAfterTask.INSTANCE, ShareText.INSTANCE, ShareAudio.INSTANCE, ShareImage.INSTANCE, OpenLink.INSTANCE, SetAlarm.INSTANCE, SetTimer.INSTANCE, ShowAlarms.INSTANCE, AddCalendarEvent.INSTANCE, BulkAddCalendarEvents.INSTANCE}));

    private PhoneGroup() {
    }

    public final List<AgentTool> getTools() {
        return tools;
    }
}
