package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.StillFrameRead;
import com.wangzan101.mika.core.run.record.PlaybackMark;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSummary;
import com.wangzan101.mika.core.safety.verify.Grounding;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.task.TaskService;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: TaskReportViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/task/ui/TaskReportViewModel;", "", "store", "Lcom/wangzan101/mika/record/RunStore;", "runId", "", "<init>", "(Lcom/wangzan101/mika/record/RunStore;Ljava/lang/String;)V", "getRunId", "()Ljava/lang/String;", "load", "Lcom/wangzan101/mika/task/ui/TaskReport;", "screen", "Ljava/io/File;", "id", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskReportViewModel {
    public static final long FRAME_DURATION_MS = 2400;
    public static final int TRANSITION_MS = 360;
    private final String runId;
    private final RunStore store;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public TaskReportViewModel(RunStore store, String runId) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(runId, "runId");
        this.store = store;
        this.runId = runId;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final TaskReport load() throws IOException {
        String answerOrReason;
        TimelineUi timelineUiLoad = new RunTimelineViewModel(this.store, this.runId, null, null, null, 28, null).load();
        TimelineUi.Ready ready = timelineUiLoad instanceof TimelineUi.Ready ? (TimelineUi.Ready) timelineUiLoad : null;
        if (ready == null) {
            return null;
        }
        List<RunEvent> listEvents = this.store.events(this.runId);
        RunSummary runSummarySummary = this.store.summary(this.runId);
        if (runSummarySummary == null || (answerOrReason = runSummarySummary.getAnswerOrReason()) == null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listEvents) {
                if (obj instanceof RunEvent.TaskEnded) {
                    arrayList.add(obj);
                }
            }
            RunEvent.TaskEnded taskEnded = (RunEvent.TaskEnded) CollectionsKt.lastOrNull((List) arrayList);
            answerOrReason = taskEnded != null ? taskEnded.getAnswerOrReason() : null;
            if (answerOrReason == null) {
                answerOrReason = "";
            }
        }
        String str = answerOrReason;
        List<PlaybackStep> listPlaybackSteps$app_release = INSTANCE.playbackSteps$app_release(listEvents);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listPlaybackSteps$app_release.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PlaybackStep playbackStep = (PlaybackStep) next;
            List<PlaybackFrame> frames = playbackStep.getFrames();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(frames, 10));
            for (PlaybackFrame playbackFrame : frames) {
                PlaybackMark mark = playbackStep.getMark();
                Iterator it2 = it;
                if (!Intrinsics.areEqual((Object) playbackFrame.getAfter(), (Object) false)) {
                    mark = null;
                }
                arrayList3.add(new ReplayFrame(i, playbackFrame, mark));
                it = it2;
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
            i = i2;
        }
        ArrayList arrayList4 = arrayList2;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            File fileScreen = screen(((ReplayFrame) obj2).getFrame().getScreenshotId());
            if (fileScreen != null && fileScreen.length() > 0) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = arrayList5;
        Companion companion = INSTANCE;
        List<ReportPage> listKeyPages$app_release = companion.keyPages$app_release(listEvents, str, listPlaybackSteps$app_release, arrayList6);
        return new TaskReport(ready.getHeader(), str, listPlaybackSteps$app_release, arrayList6, listKeyPages$app_release, companion.stages$app_release(listPlaybackSteps$app_release, arrayList6, listKeyPages$app_release), arrayList4.size() - arrayList6.size());
    }

    public final File screen(int id) {
        return this.store.screen(this.runId, id);
    }

    /* JADX INFO: compiled from: TaskReportViewModel.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0000¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J1\u0010\u0012\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u001bJE\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\u001e\u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\tH\u0000¢\u0006\u0002\b J=\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\tH\u0000¢\u0006\u0002\b$J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0011H\u0002J\u0015\u0010'\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0011H\u0000¢\u0006\u0002\b(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/task/ui/TaskReportViewModel$Companion;", "", "<init>", "()V", "FRAME_DURATION_MS", "", "TRANSITION_MS", "", "playbackSteps", "", "Lcom/wangzan101/mika/task/ui/PlaybackStep;", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "playbackSteps$app_release", "isElementClick", "", "args", "", "framePosition", "frames", "Lcom/wangzan101/mika/task/ui/ReplayFrame;", "screenshotId", "stepIndex", "framePosition$app_release", "(Ljava/util/List;Ljava/lang/Integer;I)I", "frameDuration", "frame", "frameDuration$app_release", "keyPages", "Lcom/wangzan101/mika/task/ui/ReportPage;", TaskService.EXTRA_ANSWER, "steps", "keyPages$app_release", "stages", "Lcom/wangzan101/mika/task/ui/PlaybackStage;", "pages", "stages$app_release", "normalize", "s", "excerpt", "excerpt$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<PlaybackStep> playbackSteps$app_release(List<? extends RunEvent> events) {
            PlaybackMark playbackMarkCopy$default;
            Object objPrevious;
            Object objPrevious2;
            String strTr;
            String str;
            Intrinsics.checkNotNullParameter(events, "events");
            List<? extends RunEvent> list = events;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof RunEvent.TaskPlayback) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof RunEvent.ToolResult) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof RunEvent.ActionTarget) {
                    arrayList5.add(obj3);
                }
            }
            ArrayList arrayList6 = arrayList5;
            if (!arrayList2.isEmpty()) {
                ArrayList<RunEvent.TaskPlayback> arrayList7 = arrayList2;
                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
                for (RunEvent.TaskPlayback taskPlayback : arrayList7) {
                    ListIterator listIterator = arrayList4.listIterator(arrayList4.size());
                    while (true) {
                        playbackMarkCopy$default = null;
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                        RunEvent.ToolResult toolResult = (RunEvent.ToolResult) objPrevious;
                        if (toolResult.getStep() == taskPlayback.getStep() && Intrinsics.areEqual(toolResult.getTool(), taskPlayback.getTool()) && Intrinsics.areEqual(toolResult.getCallId(), taskPlayback.getCallId())) {
                            break;
                        }
                    }
                    RunEvent.ToolResult toolResult2 = (RunEvent.ToolResult) objPrevious;
                    ListIterator listIterator2 = arrayList6.listIterator(arrayList6.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator2.previous();
                        RunEvent.ActionTarget actionTarget = (RunEvent.ActionTarget) objPrevious2;
                        if (actionTarget.getStep() == taskPlayback.getStep() && Intrinsics.areEqual(actionTarget.getTool(), taskPlayback.getTool()) && Intrinsics.areEqual(actionTarget.getCallId(), taskPlayback.getCallId())) {
                            break;
                        }
                    }
                    RunEvent.ActionTarget actionTarget2 = (RunEvent.ActionTarget) objPrevious2;
                    boolean z = SetsKt.setOf((Object[]) new String[]{"phone_tap", "web_tap"}).contains(taskPlayback.getTool()) && actionTarget2 != null && TaskReportViewModel.INSTANCE.isElementClick(actionTarget2.getArgsJson());
                    if (taskPlayback.getSucceeded()) {
                        str = null;
                    } else {
                        if (toolResult2 == null || (strTr = RunTimelineViewModel.INSTANCE.failureLabel$app_release(toolResult2.getResultJson())) == null) {
                            strTr = UiTextKt.tr(R.string.playback_error_unknown, new Object[0]);
                        }
                        str = strTr;
                    }
                    int step = taskPlayback.getStep();
                    String tool = taskPlayback.getTool();
                    Integer beforeId = taskPlayback.getBeforeId();
                    Integer afterId = taskPlayback.getAfterId();
                    PlaybackMark mark = taskPlayback.getMark();
                    if (mark != null) {
                        PlaybackMark playbackMark = (taskPlayback.getSucceeded() && mark.valid() && taskPlayback.getBeforeId() != null) ? mark : null;
                        if (playbackMark != null) {
                            playbackMarkCopy$default = z ? PlaybackMark.copy$default(playbackMark, null, 0, 0, null, null, true, 31, null) : playbackMark;
                        }
                    }
                    arrayList8.add(new PlaybackStep(step, tool, beforeId, afterId, playbackMarkCopy$default, taskPlayback.getSucceeded(), false, taskPlayback.getCallId(), str, z, 64, null));
                }
                return arrayList8;
            }
            ArrayList arrayList9 = new ArrayList();
            for (Object obj4 : list) {
                if (obj4 instanceof RunEvent.Media) {
                    arrayList9.add(obj4);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList10 = new ArrayList();
            for (Object obj5 : arrayList9) {
                if (hashSet.add(Integer.valueOf(((RunEvent.Media) obj5).getMediaId()))) {
                    arrayList10.add(obj5);
                }
            }
            ArrayList arrayList11 = arrayList10;
            ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList11, 10));
            for (Iterator it = arrayList11.iterator(); it.hasNext(); it = it) {
                RunEvent.Media media = (RunEvent.Media) it.next();
                arrayList12.add(new PlaybackStep(media.getStep(), null, Integer.valueOf(media.getMediaId()), null, null, false, true, null, null, false, 944, null));
            }
            return arrayList12;
        }

        private final boolean isElementClick(String args) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(args);
                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
            if (jsonObject == null) {
                return false;
            }
            Object obj = jsonObject.get((Object) "ref");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
            return contentOrNull != null ? !new Regex("^@v[1-9]\\d*$").matches(contentOrNull) : jsonObject.containsKey((Object) InterfacesKt.DESCRIBED_ELEMENT);
        }

        public static /* synthetic */ int framePosition$app_release$default(Companion companion, List list, Integer num, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 0;
            }
            return companion.framePosition$app_release(list, num, i);
        }

        public final long frameDuration$app_release(ReplayFrame frame) {
            Intrinsics.checkNotNullParameter(frame, "frame");
            return Intrinsics.areEqual((Object) frame.getFrame().getAfter(), (Object) false) ? StillFrameRead.STILL_CAP_MS : TaskReportViewModel.FRAME_DURATION_MS;
        }

        public final List<ReportPage> keyPages$app_release(List<? extends RunEvent> events, String answer, List<PlaybackStep> steps, List<ReplayFrame> frames) throws IOException {
            Object next;
            ReplayFrame replayFramePrevious;
            Object next2;
            List<ReplayFrame> frames2 = frames;
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(steps, "steps");
            Intrinsics.checkNotNullParameter(frames2, "frames");
            String strNormalize = normalize(answer);
            List<? extends RunEvent> list = events;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof RunEvent.Activity) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof RunEvent.Observed) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            while (true) {
                reportPage = null;
                reportPage = null;
                reportPage = null;
                ReportPage reportPage = null;
                if (!it.hasNext()) {
                    break;
                }
                RunEvent.Observed observed = (RunEvent.Observed) it.next();
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    RunEvent.Activity activity = (RunEvent.Activity) next;
                    if (observed.getId() > 0 && activity.getObsIds().contains(Integer.valueOf(observed.getId())) && activity.getCallId() != null) {
                        break;
                    }
                }
                RunEvent.Activity activity2 = (RunEvent.Activity) next;
                if (activity2 != null) {
                    Iterator<PlaybackStep> it3 = steps.iterator();
                    int i = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i = -1;
                            break;
                        }
                        if (Intrinsics.areEqual(it3.next().getCallId(), activity2.getCallId())) {
                            break;
                        }
                        i++;
                    }
                    if (i >= 0) {
                        ListIterator<ReplayFrame> listIterator = frames2.listIterator(frames.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                replayFramePrevious = null;
                                break;
                            }
                            replayFramePrevious = listIterator.previous();
                            ReplayFrame replayFrame = replayFramePrevious;
                            if (replayFrame.getStepIndex() == i && Intrinsics.areEqual((Object) replayFrame.getFrame().getAfter(), (Object) true)) {
                                break;
                            }
                        }
                        ReplayFrame replayFrame2 = replayFramePrevious;
                        if (replayFrame2 != null) {
                            List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(observed.getTitle()), (Iterable) SequencesKt.toList(StringsKt.lineSequence(observed.getText())));
                            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
                            Iterator it4 = listPlus.iterator();
                            while (it4.hasNext()) {
                                arrayList5.add(StringsKt.trim((CharSequence) it4.next()).toString());
                            }
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj3 : arrayList5) {
                                String str = (String) obj3;
                                int length = str.length();
                                if (8 <= length && length < 91 && !StringsKt.contains$default((CharSequence) str, '\t', false, 2, (Object) null) && !StringsKt.startsWith$default(str, Grounding.APP_HEADER, false, 2, (Object) null)) {
                                    arrayList6.add(obj3);
                                }
                            }
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj4 : arrayList6) {
                                String str2 = (String) obj4;
                                if (TaskReportViewModel.INSTANCE.normalize(str2).length() >= 8 && StringsKt.contains$default((CharSequence) strNormalize, (CharSequence) TaskReportViewModel.INSTANCE.normalize(str2), false, 2, (Object) null)) {
                                    arrayList7.add(obj4);
                                }
                            }
                            Iterator it5 = arrayList7.iterator();
                            if (it5.hasNext()) {
                                next2 = it5.next();
                                if (it5.hasNext()) {
                                    int length2 = TaskReportViewModel.INSTANCE.normalize((String) next2).length();
                                    do {
                                        Object next3 = it5.next();
                                        int length3 = TaskReportViewModel.INSTANCE.normalize((String) next3).length();
                                        if (length2 < length3) {
                                            next2 = next3;
                                            length2 = length3;
                                        }
                                    } while (it5.hasNext());
                                }
                            } else {
                                next2 = null;
                            }
                            String str3 = (String) next2;
                            if (str3 != null) {
                                reportPage = new ReportPage(str3, i, replayFrame2.getFrame().getScreenshotId());
                            }
                        }
                    }
                }
                if (reportPage != null) {
                    arrayList4.add(reportPage);
                }
                frames2 = frames;
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList8 = new ArrayList();
            for (Object obj5 : arrayList4) {
                if (hashSet.add(TaskReportViewModel.INSTANCE.normalize(((ReportPage) obj5).getTitle()))) {
                    arrayList8.add(obj5);
                }
            }
            List<ReportPage> listTakeLast = CollectionsKt.takeLast(arrayList8, 4);
            if (!listTakeLast.isEmpty()) {
                return listTakeLast;
            }
            ReplayFrame replayFrame3 = (ReplayFrame) CollectionsKt.lastOrNull((List) frames);
            List<ReportPage> listListOf = replayFrame3 != null ? CollectionsKt.listOf(new ReportPage(UiTextKt.tr(R.string.report_final_page, new Object[0]), replayFrame3.getStepIndex(), replayFrame3.getFrame().getScreenshotId())) : null;
            return listListOf == null ? CollectionsKt.emptyList() : listListOf;
        }

        public final List<PlaybackStage> stages$app_release(List<PlaybackStep> steps, List<ReplayFrame> frames, List<ReportPage> pages) {
            Object next;
            Intrinsics.checkNotNullParameter(steps, "steps");
            Intrinsics.checkNotNullParameter(frames, "frames");
            Intrinsics.checkNotNullParameter(pages, "pages");
            List<ReplayFrame> list = frames;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((ReplayFrame) it.next()).getStepIndex()));
            }
            List listDistinct = CollectionsKt.distinct(arrayList);
            if (listDistinct.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            List listMutableListOf = CollectionsKt.mutableListOf(new PlaybackStage(((Number) CollectionsKt.first(listDistinct)).intValue(), UiTextKt.tr(R.string.playback_stage_start, new Object[0]), null, 4, null));
            Iterator it2 = listDistinct.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!CollectionsKt.contains(SetsKt.setOf((Object[]) new String[]{"phone_type_text", "phone_clear_text", "web_type"}), steps.get(((Number) next).intValue()).getTool()));
            Integer num = (Integer) next;
            if (num != null) {
                listMutableListOf.add(new PlaybackStage(num.intValue(), UiTextKt.tr(R.string.playback_stage_input, new Object[0]), null, 4, null));
            }
            List list2 = listMutableListOf;
            List<ReportPage> list3 = pages;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (ReportPage reportPage : list3) {
                arrayList2.add(new PlaybackStage(reportPage.getStepIndex(), reportPage.getTitle(), Integer.valueOf(reportPage.getScreenshotId())));
            }
            CollectionsKt.addAll(list2, arrayList2);
            List listAsReversedMutable = CollectionsKt.asReversedMutable(listMutableListOf);
            HashSet hashSet = new HashSet();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listAsReversedMutable) {
                if (hashSet.add(Integer.valueOf(((PlaybackStage) obj).getStepIndex()))) {
                    arrayList3.add(obj);
                }
            }
            return CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.task.ui.TaskReportViewModel$Companion$stages$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((PlaybackStage) t).getStepIndex()), Integer.valueOf(((PlaybackStage) t2).getStepIndex()));
                }
            });
        }

        public final String excerpt$app_release(String answer) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            String string = StringsKt.trim((CharSequence) answer).toString();
            if (string.length() <= 240) {
                return string;
            }
            return StringsKt.trimEnd((CharSequence) StringsKt.take(string, 240)).toString() + "…";
        }

        public final int framePosition$app_release(List<ReplayFrame> frames, Integer screenshotId, int stepIndex) {
            int i;
            Intrinsics.checkNotNullParameter(frames, "frames");
            Iterator<ReplayFrame> it = frames.iterator();
            int i2 = 0;
            while (true) {
                i = -1;
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                int screenshotId2 = it.next().getFrame().getScreenshotId();
                if (screenshotId != null && screenshotId2 == screenshotId.intValue()) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                return i2;
            }
            Iterator<ReplayFrame> it2 = frames.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                if (it2.next().getStepIndex() >= stepIndex) {
                    i = i3;
                    break;
                }
                i3++;
            }
            return RangesKt.coerceAtLeast(i, 0);
        }

        private final String normalize(String s) throws IOException {
            String str = s;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
    }
}
