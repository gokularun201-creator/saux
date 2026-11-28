package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.screen.observation.ObsForm;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.ReadTag;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: HistoryPruner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002=>B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ*\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001aJ4\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0018\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0004\u0012\u00020(0'J\"\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010*\u001a\u00020\tJ:\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(0\u000eH\u0002J.\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u00132\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(0\u000eH\u0002J\u0018\u00103\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u00104\u001a\u00020\u0005H\u0002J\u0010\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0002J,\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J\"\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(0\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0010\u00108\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0002J\u0010\u00109\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0002J\u0012\u0010:\u001a\u0004\u0018\u00010;2\u0006\u00104\u001a\u00020\u0005H\u0002J\u0010\u0010<\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006?"}, d2 = {"Lcom/wangzan101/mika/core/agent/HistoryPruner;", "", "<init>", "()V", "OMITTED", "", "OMITTED_IMAGE", "olderImage", "imageId", "", "OMITTED_READ", "OBS_IDS", "BIG_RESULT_TOKENS", "BY_FORM", "", "Lcom/wangzan101/mika/core/screen/observation/ObsForm;", "Lcom/wangzan101/mika/core/agent/HistoryPruner$Shrink;", "REFERENCE_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "INTERFACE_VERBS", "LONG_TEXT", "FULL_VERBS", "SCREEN", "OUTCOME", "LAST", "Lcom/wangzan101/mika/core/agent/HistoryPruner$Cut;", "getLAST", "()Lcom/wangzan101/mika/core/agent/HistoryPruner$Cut;", "prune", "", "Lcom/wangzan101/mika/core/model/Message;", "input", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "cut", "shrinkOversized", "messages", "fits", "Lkotlin/Function1;", "", "limitImages", "maxImages", "shrinkMessage", "m", "names", "screens", "shrinkResult", "Lcom/wangzan101/mika/core/model/Part$ToolResult;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "verb", "withObsIds", "content", "shrinkRead", "callVerbs", "screenResults", "shrinkRecall", "shrinkScreen", "parse", "Lkotlinx/serialization/json/JsonObject;", "shrinkInterface", "Shrink", "Cut", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HistoryPruner {
    public static final int BIG_RESULT_TOKENS = 1000;
    private static final int LONG_TEXT = 300;
    public static final String OBS_IDS = "obsIds";
    public static final String OMITTED = "(screen read earlier, omitted; read it again if needed)";
    public static final String OMITTED_IMAGE = "(old image omitted)";
    public static final String OMITTED_READ = "(content read earlier, omitted; read it again with nextOffset, path and so on if needed)";
    private static final String SCREEN = "screen";
    public static final HistoryPruner INSTANCE = new HistoryPruner();
    private static final Map<ObsForm, Shrink> BY_FORM = MapsKt.mapOf(TuplesKt.to(ObsForm.Interface, Shrink.Interface), TuplesKt.to(ObsForm.Page, Shrink.IfBig), TuplesKt.to(ObsForm.Command, Shrink.IfBig), TuplesKt.to(ObsForm.File, Shrink.IfBig), TuplesKt.to(ObsForm.Reply, Shrink.IfBig), TuplesKt.to(ObsForm.Fact, Shrink.IfBig), TuplesKt.to(ObsForm.Image, Shrink.IfBig), TuplesKt.to(ObsForm.UserSaid, Shrink.Never));
    private static final Set<Verb> REFERENCE_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.KnowledgeSearch, Verb.KnowledgeRead, Verb.SkillSearch, Verb.SkillRead, Verb.MemorySearch});
    private static final Set<Verb> INTERFACE_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Diagnose});
    private static final Set<Verb> FULL_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements});
    private static final Set<String> OUTCOME = SetsKt.setOf((Object[]) new String[]{"ok", "error", "message", "recoverable", "exitCode"});
    private static final Cut LAST = new Cut(1);

    /* JADX INFO: compiled from: HistoryPruner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/agent/HistoryPruner$Shrink;", "", "<init>", "(Ljava/lang/String;I)V", "Interface", "IfBig", "Never", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum Shrink {
        Interface,
        IfBig,
        Never;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Shrink> getEntries() {
            return $ENTRIES;
        }
    }

    private HistoryPruner() {
    }

    public final String olderImage(int imageId) {
        return "(earlier screen image omitted; to see it again use view_past_screens with ids [" + imageId + "])";
    }

    /* JADX INFO: compiled from: HistoryPruner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/agent/HistoryPruner$Cut;", "", "window", "", "<init>", "(I)V", "getWindow", "()I", "before", "rounds", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cut {
        private final int window;

        public static /* synthetic */ Cut copy$default(Cut cut, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = cut.window;
            }
            return cut.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWindow() {
            return this.window;
        }

        public final Cut copy(int window) {
            return new Cut(window);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cut) && this.window == ((Cut) other).window;
        }

        public int hashCode() {
            return Integer.hashCode(this.window);
        }

        public String toString() {
            return "Cut(window=" + this.window + ")";
        }

        public Cut(int i) {
            this.window = i;
            if (i < 1) {
                throw new IllegalArgumentException("need window >= 1".toString());
            }
        }

        public final int getWindow() {
            return this.window;
        }

        public final int before(int rounds) {
            return RangesKt.coerceAtLeast(rounds - this.window, 0);
        }
    }

    public final Cut getLAST() {
        return LAST;
    }

    public final List<Message> prune(List<Message> input, ToolIndex tools, Cut cut) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(cut, "cut");
        IntRange indices = CollectionsKt.getIndices(input);
        ArrayList arrayList = new ArrayList();
        for (Integer num : indices) {
            int iIntValue = num.intValue();
            if (input.get(iIntValue).getRole() == Role.Assistant) {
                List<Part> parts = input.get(iIntValue).getParts();
                if (!(parts instanceof Collection) || !parts.isEmpty()) {
                    Iterator<T> it = parts.iterator();
                    while (it.hasNext()) {
                        if (((Part) it.next()) instanceof Part.ToolCall) {
                            arrayList.add(num);
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        int iBefore = cut.before(arrayList2.size());
        if (iBefore == 0) {
            return input;
        }
        int iIntValue2 = ((Number) arrayList2.get(iBefore)).intValue();
        Map<String, Verb> mapCallVerbs = callVerbs(input, tools);
        Map<String, Boolean> mapScreenResults = screenResults(input);
        int i = 0;
        Integer num2 = null;
        for (Integer num3 : RangesKt.until(0, iIntValue2)) {
            List<Part> parts2 = input.get(num3.intValue()).getParts();
            if (!(parts2 instanceof Collection) || !parts2.isEmpty()) {
                for (Part part : parts2) {
                    if (part instanceof Part.ToolResult) {
                        Part.ToolResult toolResult = (Part.ToolResult) part;
                        if (CollectionsKt.contains(FULL_VERBS, mapCallVerbs.get(toolResult.getCallId())) || Intrinsics.areEqual((Object) mapScreenResults.get(toolResult.getCallId()), (Object) true)) {
                            num2 = num3;
                            break;
                        }
                    }
                }
            }
        }
        Integer num4 = num2;
        List<Message> list = input;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Message messageShrinkMessage = (Message) obj;
            if (i < iIntValue2 && ((num4 == null || i != num4.intValue()) && messageShrinkMessage.getAuthor() != Author.User)) {
                messageShrinkMessage = INSTANCE.shrinkMessage(messageShrinkMessage, mapCallVerbs, mapScreenResults);
            }
            arrayList3.add(messageShrinkMessage);
            i = i2;
        }
        return arrayList3;
    }

    public final List<Message> shrinkOversized(List<Message> messages, Function1<? super List<Message>, Boolean> fits) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(fits, "fits");
        List<Message> mutableList = CollectionsKt.toMutableList((Collection) messages);
        int size = mutableList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (fits.invoke(mutableList).booleanValue()) {
                    break;
                }
                Message message = mutableList.get(size);
                if (message.getAuthor() != Author.User) {
                    List<Part> parts = message.getParts();
                    if (!(parts instanceof Collection) || !parts.isEmpty()) {
                        for (Part part : parts) {
                            if ((part instanceof Part.ToolResult) && TokenEstimate.INSTANCE.of(((Part.ToolResult) part).getContent()) > 1000) {
                                List<Part> parts2 = message.getParts();
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(parts2, 10));
                                for (Part.ToolResult toolResultWithObsIds : parts2) {
                                    if (toolResultWithObsIds instanceof Part.ToolResult) {
                                        Part.ToolResult toolResult = (Part.ToolResult) toolResultWithObsIds;
                                        if (TokenEstimate.INSTANCE.of(toolResult.getContent()) > 1000) {
                                            HistoryPruner historyPruner = INSTANCE;
                                            toolResultWithObsIds = historyPruner.withObsIds(toolResult, historyPruner.shrinkRead(toolResult.getContent()));
                                        }
                                    }
                                    arrayList.add(toolResultWithObsIds);
                                }
                                mutableList.set(size, Message.copy$default(message, null, arrayList, null, false, 13, null));
                                break;
                            }
                        }
                    }
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return mutableList;
    }

    public final List<Message> limitImages(List<Message> messages, int maxImages) {
        String strOlderImage;
        int i;
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (maxImages < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<Message> list = messages;
        Iterator<T> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            List<Part> parts = ((Message) it.next()).getParts();
            if ((parts instanceof Collection) && parts.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it2 = parts.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if ((((Part) it2.next()) instanceof Part.Image) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i2 += i;
        }
        int i3 = i2 - maxImages;
        if (i3 <= 0) {
            return messages;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Message messageCopy$default : list) {
            if (messageCopy$default.getAuthor() != Author.User && i3 > 0) {
                List<Part> parts2 = messageCopy$default.getParts();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(parts2, 10));
                for (Part.Text text : parts2) {
                    if ((text instanceof Part.Image) && i3 > 0) {
                        i3--;
                        Integer screenshotId = ((Part.Image) text).getScreenshotId();
                        if (screenshotId == null || (strOlderImage = INSTANCE.olderImage(screenshotId.intValue())) == null) {
                            strOlderImage = OMITTED_IMAGE;
                        }
                        text = new Part.Text(strOlderImage);
                    }
                    arrayList2.add(text);
                }
                ArrayList arrayList3 = arrayList2;
                if (!Intrinsics.areEqual(arrayList3, messageCopy$default.getParts())) {
                    messageCopy$default = Message.copy$default(messageCopy$default, null, arrayList3, null, false, 13, null);
                }
            }
            arrayList.add(messageCopy$default);
        }
        return arrayList;
    }

    private final Message shrinkMessage(Message m, Map<String, ? extends Verb> names, Map<String, Boolean> screens) {
        String strOlderImage;
        List<Part> parts = m.getParts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(parts, 10));
        for (Part.ToolResult toolResultShrinkResult : parts) {
            if (toolResultShrinkResult instanceof Part.Image) {
                Integer screenshotId = ((Part.Image) toolResultShrinkResult).getScreenshotId();
                if (screenshotId == null || (strOlderImage = INSTANCE.olderImage(screenshotId.intValue())) == null) {
                    strOlderImage = OMITTED_IMAGE;
                }
                toolResultShrinkResult = new Part.Text(strOlderImage);
            } else if (toolResultShrinkResult instanceof Part.ToolResult) {
                Part.ToolResult toolResult = (Part.ToolResult) toolResultShrinkResult;
                toolResultShrinkResult = INSTANCE.shrinkResult(toolResult, names.get(toolResult.getCallId()), screens);
            }
            arrayList.add(toolResultShrinkResult);
        }
        ArrayList arrayList2 = arrayList;
        return Intrinsics.areEqual(arrayList2, m.getParts()) ? m : Message.copy$default(m, null, arrayList2, null, false, 13, null);
    }

    private final Part.ToolResult shrinkResult(Part.ToolResult p, Verb verb, Map<String, Boolean> screens) {
        String content;
        List<ReadTag> reads = p.getReads();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = reads.iterator();
        while (it.hasNext()) {
            Shrink shrink = BY_FORM.get(((ReadTag) it.next()).getForm());
            if (shrink != null) {
                arrayList.add(shrink);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.contains(Shrink.Never) || CollectionsKt.contains(REFERENCE_VERBS, verb)) {
            content = p.getContent();
        } else if (screens.containsKey(p.getCallId())) {
            content = shrinkScreen(p.getContent());
        } else if (set.contains(Shrink.Interface) || CollectionsKt.contains(INTERFACE_VERBS, verb)) {
            content = shrinkInterface(p.getContent());
        } else if (verb == Verb.ViewPastScreens) {
            content = shrinkRecall(p.getContent());
        } else {
            content = TokenEstimate.INSTANCE.of(p.getContent()) > 1000 ? shrinkRead(p.getContent()) : p.getContent();
        }
        return Intrinsics.areEqual(content, p.getContent()) ? p : withObsIds(p, content);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008a  */
    private final Part.ToolResult withObsIds(Part.ToolResult p, String content) {
        String str;
        JsonObject jsonObject;
        List<ReadTag> reads = p.getReads();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reads, 10));
        Iterator<T> it = reads.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((ReadTag) it.next()).getObsId()));
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        if (listDistinct.isEmpty() || (jsonObject = parse(content)) == null) {
            str = content;
        } else {
            JsonObject jsonObject2 = jsonObject;
            List list = listDistinct;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(JsonElementKt.JsonPrimitive((Number) it2.next()));
            }
            String string = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to(OBS_IDS, new JsonArray(arrayList2)))).toString();
            if (string == null) {
                str = content;
            } else {
                str = string;
            }
        }
        return Part.ToolResult.copy$default(p, null, str, false, null, 13, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072 A[SYNTHETIC] */
    private final String shrinkRead(String content) {
        JsonObject jsonObject = parse(content);
        if (jsonObject == null) {
            return OMITTED_READ;
        }
        JsonObject jsonObject2 = jsonObject;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject2.size()));
        Iterator<T> it = jsonObject2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            JsonPrimitive JsonPrimitive = (JsonElement) entry.getValue();
            if (JsonPrimitive instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) JsonPrimitive;
                if (jsonPrimitive.getIsString() && jsonPrimitive.getContent().length() > 300) {
                    if (!OUTCOME.contains(str)) {
                        JsonPrimitive = JsonElementKt.JsonPrimitive(OMITTED_READ);
                    }
                }
            } else if (JsonPrimitive.toString().length() > 300) {
                if (!OUTCOME.contains(str)) {
                    JsonPrimitive = JsonElementKt.JsonPrimitive(OMITTED_READ);
                }
            }
            linkedHashMap.put(key, JsonPrimitive);
        }
        return new JsonObject(linkedHashMap).toString();
    }

    private final Map<String, Verb> callVerbs(List<Message> messages, ToolIndex tools) {
        HashMap map = new HashMap();
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            List<Part> parts = ((Message) it.next()).getParts();
            ArrayList<Part.ToolCall> arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.ToolCall) {
                    arrayList.add(obj);
                }
            }
            for (Part.ToolCall toolCall : arrayList) {
                map.put(toolCall.getId(), tools.verb(toolCall.getName()));
            }
        }
        return map;
    }

    private final Map<String, Boolean> screenResults(List<Message> messages) {
        HashMap map = new HashMap();
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            List<Part> parts = ((Message) it.next()).getParts();
            ArrayList arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.ToolResult) {
                    arrayList.add(obj);
                }
            }
            ArrayList<Part.ToolResult> arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (StringsKt.contains$default((CharSequence) ((Part.ToolResult) obj2).getContent(), (CharSequence) "\"screen\":{", false, 2, (Object) null)) {
                    arrayList2.add(obj2);
                }
            }
            for (Part.ToolResult toolResult : arrayList2) {
                JsonObject jsonObject = INSTANCE.parse(toolResult.getContent());
                JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) SCREEN) : null;
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject2 != null) {
                    map.put(toolResult.getCallId(), Boolean.valueOf(Intrinsics.areEqual(jsonObject2.get((Object) "full"), JsonElementKt.JsonPrimitive((Boolean) true))));
                }
            }
        }
        return map;
    }

    private final String shrinkRecall(String content) {
        JsonObject jsonObject = parse(content);
        if (jsonObject == null) {
            return content;
        }
        Object obj = jsonObject.get("screenshots");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return content;
        }
        JsonArray jsonArray2 = jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
        for (JsonObject jsonObject2 : jsonArray2) {
            JsonObject jsonObject3 = jsonObject2 instanceof JsonObject ? (JsonObject) jsonObject2 : null;
            if (jsonObject3 != null) {
                JsonObject jsonObject4 = jsonObject3;
                if (jsonObject4.containsKey((Object) "elementsText")) {
                    jsonObject2 = new JsonObject(MapsKt.plus(jsonObject4, TuplesKt.to("elementsText", JsonElementKt.JsonPrimitive(OMITTED))));
                }
            }
            arrayList.add(jsonObject2);
        }
        return new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("screenshots", new JsonArray(arrayList)))).toString();
    }

    private final String shrinkScreen(String content) {
        JsonObject jsonObject = parse(content);
        return jsonObject == null ? content : new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to(SCREEN, JsonElementKt.JsonPrimitive(OMITTED)))).toString();
    }

    private final JsonObject parse(String content) {
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(content);
            if (toJsonElement instanceof JsonObject) {
                return (JsonObject) toJsonElement;
            }
            return null;
        } catch (SerializationException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    private final String shrinkInterface(String content) {
        JsonObject jsonObject = parse(content);
        if (jsonObject == null) {
            return content;
        }
        JsonObject jsonObject2 = jsonObject;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject2.size()));
        Iterator<T> it = jsonObject2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            JsonPrimitive JsonPrimitive = (JsonElement) entry.getValue();
            boolean z = true;
            if (JsonPrimitive instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) JsonPrimitive;
                if (!jsonPrimitive.getIsString() || jsonPrimitive.getContent().length() <= 300) {
                    z = false;
                }
            } else if (JsonPrimitive.toString().length() <= 300) {
                z = false;
            }
            if (Intrinsics.areEqual(str, "elements") || Intrinsics.areEqual(str, ScreenElementTable.KEY) || Intrinsics.areEqual(str, "tree") || (z && !OUTCOME.contains(str))) {
                JsonPrimitive = JsonElementKt.JsonPrimitive(OMITTED);
            }
            linkedHashMap.put(key, JsonPrimitive);
        }
        return new JsonObject(linkedHashMap).toString();
    }
}
