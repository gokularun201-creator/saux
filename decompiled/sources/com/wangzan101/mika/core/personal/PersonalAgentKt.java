package com.wangzan101.mika.core.personal;

import com.wangzan101.mika.core.agent.Conversation;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: PersonalAgent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u001a\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"SUMMARY_INPUT_LIMIT", "", "SUMMARY_LIMIT", "replyMetadata", "Lkotlin/text/Regex;", "stripReplyMetadata", "", "text", "decodePersonalState", "Lcom/wangzan101/mika/core/personal/PersonalState;", "json", "Lkotlinx/serialization/json/Json;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PersonalAgentKt {
    private static final int SUMMARY_INPUT_LIMIT = 50000;
    private static final int SUMMARY_LIMIT = 7000;
    private static final Regex replyMetadata = new Regex("^\\s*(?:(?:\\[发送时间[：:][^\\[\\]\\r\\n]+(?:\\[[^\\]\\r\\n]+\\])?\\]|任务(?:已受理|结果)[ \\t]*\\[[^\\]\\r\\n]+\\][：:]?|任务已受理(?:[：:，,。！!]|(?=\\r?\\n|$)))\\s*)+");

    /* JADX INFO: Access modifiers changed from: private */
    public static final String stripReplyMetadata(String str) {
        return replyMetadata.replaceFirst(str, "");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    public static final PersonalState decodePersonalState(Json json, String text) {
        String id;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(text, "text");
        JsonObject jsonObject = JsonElementKt.getJsonObject(json.parseToJsonElement(text));
        json.getSerializersModule();
        PersonalState personalState = (PersonalState) json.decodeFromJsonElement(PersonalState.INSTANCE.serializer(), jsonObject);
        Object obj = jsonObject.get((Object) "tasks");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return personalState;
        }
        Object obj2 = jsonObject.get((Object) "messages");
        JsonArray jsonArray2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray2 == null) {
            return personalState;
        }
        List<PersonalTask> tasks = personalState.getTasks();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj3 : tasks) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PersonalTask personalTask = (PersonalTask) obj3;
            Object orNull = CollectionsKt.getOrNull(jsonArray, i);
            JsonObject jsonObject2 = orNull instanceof JsonObject ? (JsonObject) orNull : null;
            if (jsonObject2 == null) {
                id = null;
            } else {
                Iterable iterableWithIndex = CollectionsKt.withIndex(personalState.getMessages());
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : iterableWithIndex) {
                    IndexedValue indexedValue = (IndexedValue) obj4;
                    if (Intrinsics.areEqual(((PersonalMessage) indexedValue.getValue()).getTaskId(), personalTask.getId()) && Intrinsics.areEqual(((PersonalMessage) indexedValue.getValue()).getRole(), "assistant")) {
                        arrayList2.add(obj4);
                    }
                }
                IndexedValue indexedValue2 = (IndexedValue) CollectionsKt.singleOrNull((List) arrayList2);
                if (indexedValue2 == null) {
                    id = null;
                } else {
                    Object orNull2 = CollectionsKt.getOrNull(jsonArray2, indexedValue2.getIndex());
                    JsonObject jsonObject3 = orNull2 instanceof JsonObject ? (JsonObject) orNull2 : null;
                    if (jsonObject3 == null) {
                        id = null;
                    } else {
                        id = personalTask.getId();
                        if (!Intrinsics.areEqual(personalTask.getStatus(), RemoteStatus.CANCELLED) || !personalTask.getDelivered() || !Intrinsics.areEqual(personalTask.getResult(), Conversation.CANCELLED_OUTCOME) || jsonObject2.containsKey((Object) "resultSystemType") || jsonObject3.containsKey((Object) "systemType") || !Intrinsics.areEqual(((PersonalMessage) indexedValue2.getValue()).getText(), personalTask.getResult())) {
                            id = null;
                        }
                    }
                }
            }
            if (id != null) {
                arrayList.add(id);
            }
            i = i2;
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.isEmpty()) {
            return personalState;
        }
        List<PersonalTask> tasks2 = personalState.getTasks();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(tasks2, 10));
        for (PersonalTask personalTaskCopy : tasks2) {
            if (set.contains(personalTaskCopy.getId())) {
                personalTaskCopy = personalTaskCopy.copy((2047 & 1) != 0 ? personalTaskCopy.id : null, (2047 & 2) != 0 ? personalTaskCopy.conversationId : null, (2047 & 4) != 0 ? personalTaskCopy.title : null, (2047 & 8) != 0 ? personalTaskCopy.goal : null, (2047 & 16) != 0 ? personalTaskCopy.sourceId : null, (2047 & 32) != 0 ? personalTaskCopy.at : 0L, (2047 & 64) != 0 ? personalTaskCopy.status : null, (2047 & 128) != 0 ? personalTaskCopy.detail : null, (2047 & 256) != 0 ? personalTaskCopy.result : null, (2047 & 512) != 0 ? personalTaskCopy.delivered : false, (2047 & 1024) != 0 ? personalTaskCopy.detailSystemType : null, (2047 & 2048) != 0 ? personalTaskCopy.resultSystemType : "task_cancelled");
            }
            arrayList3.add(personalTaskCopy);
        }
        ArrayList arrayList4 = arrayList3;
        List<PersonalMessage> messages = personalState.getMessages();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(messages, 10));
        for (PersonalMessage personalMessageCopy$default : messages) {
            if (CollectionsKt.contains(set, personalMessageCopy$default.getTaskId()) && Intrinsics.areEqual(personalMessageCopy$default.getRole(), "assistant")) {
                personalMessageCopy$default = PersonalMessage.copy$default(personalMessageCopy$default, null, null, null, 0L, null, false, false, "task_cancelled", 127, null);
            }
            arrayList5.add(personalMessageCopy$default);
        }
        return PersonalState.copy$default(personalState, arrayList5, arrayList4, null, 0, 12, null);
    }
}
