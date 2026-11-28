package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.workspace.SandboxPaths;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.MarkdownModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkspaceRef.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"outputRefsParsed", "Lcom/wangzan101/mika/chat/ui/AttachmentMessage$Parsed;", TaskService.EXTRA_ANSWER, "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WorkspaceRefKt {
    public static final AttachmentMessage.Parsed outputRefsParsed(String answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        List<String> listWorkspaceRefs = MarkdownModel.INSTANCE.workspaceRefs(answer);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listWorkspaceRefs) {
            if (SandboxPaths.normalize$default(SandboxPaths.INSTANCE, (String) obj, null, 2, null) != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new AttachmentMessage.Item((String) it.next(), ""));
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (((AttachmentMessage.Item) obj2).getPhoto()) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList4) {
            if (!((AttachmentMessage.Item) obj3).getPhoto()) {
                arrayList7.add(obj3);
            }
        }
        return new AttachmentMessage.Parsed(arrayList6, arrayList7, "");
    }
}
