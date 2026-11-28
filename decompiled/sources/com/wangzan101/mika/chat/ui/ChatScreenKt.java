package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Toast;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.display.PipInput;
import com.wangzan101.mika.cap.phone.setup.PhoneSetupPrompt;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.chat.ChecklistSource;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.chat.Project;
import com.wangzan101.mika.chat.SavedChecklistStore;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.core.frontdesk.DeskTaskView;
import com.wangzan101.mika.settings.Prerequisites;
import com.wangzan101.mika.settings.Problem;
import com.wangzan101.mika.settings.RecommendedTask;
import com.wangzan101.mika.settings.RecommendedTaskStore;
import com.wangzan101.mika.settings.TaskTemplate;
import com.wangzan101.mika.settings.ui.PhoneSetupScreenKt;
import com.wangzan101.mika.task.QueuedFollowUp;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.ui.AdaptiveLayout;
import com.wangzan101.mika.ui.components.GlassBackdrop;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.voice.HoldToTalk;
import com.wangzan101.mika.voice.VoiceSource;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\u001a¥\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00072\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\b\b\u0002\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00182\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001428\b\u0002\u0010(\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110-¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u00010)2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0007¢\u0006\u0002\u00100\u001a\u0014\u00101\u001a\u00020\n*\u0002022\u0006\u00103\u001a\u000204H\u0002¨\u00065²\u0006\u0010\u00106\u001a\b\u0012\u0004\u0012\u00020807X\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020:X\u008a\u0084\u0002²\u0006\u0010\u0010;\u001a\b\u0012\u0004\u0012\u00020<07X\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\f\u0010>\u001a\u0004\u0018\u00010?X\u008a\u0084\u0002²\u0006\u0010\u0010@\u001a\b\u0012\u0004\u0012\u00020A07X\u008a\u0084\u0002²\u0006\u0010\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000f07X\u008a\u0084\u0002²\u0006\f\u0010C\u001a\u0004\u0018\u00010DX\u008a\u0084\u0002²\u0006\f\u0010E\u001a\u0004\u0018\u00010\bX\u008a\u0084\u0002²\u0006\n\u0010F\u001a\u00020\nX\u008a\u0084\u0002²\u0006\f\u0010G\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002²\u0006\f\u0010H\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\nX\u008a\u008e\u0002²\u0006\u0010\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u008a\u0084\u0002²\u0006\f\u0010K\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\u0010\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u008a\u008e\u0002²\u0006\f\u0010M\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010Q\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010R\u001a\u0004\u0018\u00010SX\u008a\u008e\u0002²\u0006\f\u0010T\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010W\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\f\u0010X\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\u0018\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010[X\u008a\u008e\u0002²\u0006\n\u0010\\\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010]\u001a\u000204X\u008a\u008e\u0002²\u0006\n\u0010^\u001a\u000204X\u008a\u008e\u0002²\u0006\n\u0010_\u001a\u000204X\u008a\u008e\u0002²\u0006\f\u0010`\u001a\u0004\u0018\u00010?X\u008a\u008e\u0002²\u0006\f\u0010a\u001a\u0004\u0018\u00010bX\u008a\u008e\u0002²\u0006\n\u0010c\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010d\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010e\u001a\u0004\u0018\u00010fX\u008a\u008e\u0002²\u0006\f\u0010g\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\f\u0010h\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010i\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010j\u001a\u000204X\u008a\u008e\u0002²\u0006\f\u0010k\u001a\u0004\u0018\u00010lX\u008a\u008e\u0002²\u0006\f\u0010m\u001a\u0004\u0018\u00010nX\u008a\u008e\u0002²\u0006\f\u0010o\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\u0016\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0qX\u008a\u0084\u0002"}, d2 = {"ChatScreen", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "check", "Lcom/wangzan101/mika/settings/Prerequisites$Check;", "frames", "Lkotlinx/coroutines/flow/StateFlow;", "Landroid/graphics/Bitmap;", "webOpen", "", "pipInput", "Lcom/wangzan101/mika/cap/phone/display/PipInput;", "screens", "", "", "pipSoundOn", "pipOperateEnabled", "reduceMotion", "onOpenDrawer", "Lkotlin/Function0;", "openSettings", "onOpenBrowser", "openRun", "Lkotlin/Function1;", "phoneSetupNeed", "Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt$Need;", "openPhoneSetup", "voice", "Lcom/wangzan101/mika/voice/VoiceSource;", "openSpeechModel", "onOpenTeach", "recommendations", "Lcom/wangzan101/mika/settings/RecommendedTaskStore;", "checklists", "Lcom/wangzan101/mika/chat/SavedChecklistStore;", "workflows", "Lcom/wangzan101/mika/workflow/WorkflowRuntime;", "onOpenPersonas", "onVoiceCall", "openDeskRun", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "taskId", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", "phase", "openCallSettings", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/settings/Prerequisites$Check;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt$Need;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/voice/VoiceSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/settings/RecommendedTaskStore;Lcom/wangzan101/mika/chat/SavedChecklistStore;Lcom/wangzan101/mika/workflow/WorkflowRuntime;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;IIII)V", "nearTail", "Landroidx/compose/foundation/lazy/LazyListState;", "thresholdPx", "", "app_release", "recommendedTasks", "", "Lcom/wangzan101/mika/settings/RecommendedTask;", "ui", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "projects", "Lcom/wangzan101/mika/chat/Project;", "deviceBrowserConversation", "pendingJump", "Lcom/wangzan101/mika/chat/ui/ChatJump;", "callLog", "Lcom/wangzan101/mika/chat/ConversationCall;", "others", "keptAny", "Lcom/wangzan101/mika/cap/web/KeptPage;", "live", "webLive", "pipInputLive", "lastFrame", "lastFrameWasWeb", "screenTasks", "deskPipExpanded", "deskPipClosed", "pendingExample", "showUsage", "showRecords", "showTasks", "showChecklists", "checklistIncoming", "Lcom/wangzan101/mika/chat/ChecklistSource;", "pendingChecklistDraft", "showWorkflows", "showPlus", "saveTaskPrompt", "fillTaskPrompt", "fillTaskTitle", "retryFailures", "Lkotlin/Pair;", "voiceHolding", "editRequest", "composerHeight", "topHeight", "jumpHighlight", "cardFlash", "Lcom/wangzan101/mika/chat/ui/CardFlash;", "followingTail", "scrollingToBottom", "scrollToBottomJob", "Lkotlinx/coroutines/Job;", "previousScrollMarker", "previousConversation", "canScrollForward", "lastComposerHeight", "menu", "Lcom/wangzan101/mika/chat/ui/MessageTarget;", "queueActions", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "selecting", "titles", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$227(ChatViewModel chatViewModel, Prerequisites.Check check, StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, StateFlow stateFlow4, StateFlow stateFlow5, boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function1 function3, PhoneSetupPrompt.Need need, Function0 function4, VoiceSource voiceSource, Function0 function5, Function1 function6, RecommendedTaskStore recommendedTaskStore, SavedChecklistStore savedChecklistStore, WorkflowRuntime workflowRuntime, Function0 function7, Function0 function8, Function2 function9, Function0 function10, int i, int i2, int i3, int i4, Composer composer, int i5) {
        ChatScreen(chatViewModel, check, stateFlow, stateFlow2, stateFlow3, stateFlow4, stateFlow5, z, z2, function0, function1, function2, function3, need, function4, voiceSource, function5, function6, recommendedTaskStore, savedChecklistStore, workflowRuntime, function7, function8, function9, function10, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatViewModel ChatScreen$lambda$71$lambda$70(ChatViewModel chatViewModel) {
        return chatViewModel;
    }

    public static final /* synthetic */ boolean access$ChatScreen$lambda$103(MutableState mutableState) {
        return ChatScreen$lambda$103(mutableState);
    }

    public static final /* synthetic */ boolean access$ChatScreen$lambda$126(MutableState mutableState) {
        return ChatScreen$lambda$126(mutableState);
    }

    public static final /* synthetic */ int access$ChatScreen$lambda$129(MutableIntState mutableIntState) {
        return ChatScreen$lambda$129(mutableIntState);
    }

    public static final /* synthetic */ int access$ChatScreen$lambda$133(MutableIntState mutableIntState) {
        return ChatScreen$lambda$133(mutableIntState);
    }

    public static final /* synthetic */ int access$ChatScreen$lambda$137(MutableIntState mutableIntState) {
        return ChatScreen$lambda$137(mutableIntState);
    }

    public static final /* synthetic */ MessageTarget access$ChatScreen$lambda$188(MutableState mutableState) {
        return ChatScreen$lambda$188(mutableState);
    }

    public static final /* synthetic */ QueuedFollowUp access$ChatScreen$lambda$191(MutableState mutableState) {
        return ChatScreen$lambda$191(mutableState);
    }

    public static final /* synthetic */ List access$ChatScreen$lambda$20(State state) {
        return ChatScreen$lambda$20(state);
    }

    public static final /* synthetic */ ChatUi access$ChatScreen$lambda$21(State state) {
        return ChatScreen$lambda$21(state);
    }

    public static final /* synthetic */ List access$ChatScreen$lambda$36(State state) {
        return ChatScreen$lambda$36(state);
    }

    public static final /* synthetic */ PipInput access$ChatScreen$lambda$43(State state) {
        return ChatScreen$lambda$43(state);
    }

    public static final /* synthetic */ boolean access$ChatScreen$lambda$78(MutableState mutableState) {
        return ChatScreen$lambda$78(mutableState);
    }

    public static final /* synthetic */ boolean access$ChatScreen$lambda$82(MutableState mutableState) {
        return ChatScreen$lambda$82(mutableState);
    }

    public static final /* synthetic */ boolean access$ChatScreen$lambda$86(MutableState mutableState) {
        return ChatScreen$lambda$86(mutableState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$9$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$13$lambda$12(String str, DeskTaskPhase deskTaskPhase) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(deskTaskPhase, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0144  */
    /* JADX WARN: Code duplicated, block: B:107:0x0147  */
    /* JADX WARN: Code duplicated, block: B:109:0x014b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0151  */
    /* JADX WARN: Code duplicated, block: B:112:0x0153  */
    /* JADX WARN: Code duplicated, block: B:114:0x0156  */
    /* JADX WARN: Code duplicated, block: B:117:0x015b  */
    /* JADX WARN: Code duplicated, block: B:118:0x015e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0162  */
    /* JADX WARN: Code duplicated, block: B:122:0x016a  */
    /* JADX WARN: Code duplicated, block: B:123:0x016d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0178  */
    /* JADX WARN: Code duplicated, block: B:129:0x017b  */
    /* JADX WARN: Code duplicated, block: B:131:0x017f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0187  */
    /* JADX WARN: Code duplicated, block: B:134:0x018a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0195  */
    /* JADX WARN: Code duplicated, block: B:140:0x0198  */
    /* JADX WARN: Code duplicated, block: B:142:0x019c  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b7 A[PHI: r20
  0x01b7: PHI (r20v23 int) = (r20v0 int), (r20v6 int), (r20v7 int) binds: [B:149:0x01b5, B:159:0x01d2, B:158:0x01cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:151:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:153:0x01be  */
    /* JADX WARN: Code duplicated, block: B:155:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:156:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:162:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:172:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:173:0x0202  */
    /* JADX WARN: Code duplicated, block: B:175:0x0208  */
    /* JADX WARN: Code duplicated, block: B:177:0x020e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0211  */
    /* JADX WARN: Code duplicated, block: B:182:0x021d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0222  */
    /* JADX WARN: Code duplicated, block: B:185:0x0228  */
    /* JADX WARN: Code duplicated, block: B:187:0x022e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0231  */
    /* JADX WARN: Code duplicated, block: B:192:0x023d  */
    /* JADX WARN: Code duplicated, block: B:193:0x0242  */
    /* JADX WARN: Code duplicated, block: B:195:0x0248  */
    /* JADX WARN: Code duplicated, block: B:197:0x024e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0251  */
    /* JADX WARN: Code duplicated, block: B:202:0x025b  */
    /* JADX WARN: Code duplicated, block: B:204:0x0260  */
    /* JADX WARN: Code duplicated, block: B:206:0x0266  */
    /* JADX WARN: Code duplicated, block: B:208:0x026c  */
    /* JADX WARN: Code duplicated, block: B:209:0x026f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0274  */
    /* JADX WARN: Code duplicated, block: B:214:0x027b  */
    /* JADX WARN: Code duplicated, block: B:215:0x027e  */
    /* JADX WARN: Code duplicated, block: B:217:0x0282  */
    /* JADX WARN: Code duplicated, block: B:219:0x028a  */
    /* JADX WARN: Code duplicated, block: B:220:0x028d  */
    /* JADX WARN: Code duplicated, block: B:225:0x029a  */
    /* JADX WARN: Code duplicated, block: B:226:0x029d  */
    /* JADX WARN: Code duplicated, block: B:228:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:230:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:231:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:236:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:237:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:239:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:241:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:242:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:247:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:255:0x031f  */
    /* JADX WARN: Code duplicated, block: B:257:0x0327  */
    /* JADX WARN: Code duplicated, block: B:270:0x036f  */
    /* JADX WARN: Code duplicated, block: B:272:0x0373  */
    /* JADX WARN: Code duplicated, block: B:273:0x037f  */
    /* JADX WARN: Code duplicated, block: B:276:0x0385  */
    /* JADX WARN: Code duplicated, block: B:277:0x0395  */
    /* JADX WARN: Code duplicated, block: B:280:0x039b  */
    /* JADX WARN: Code duplicated, block: B:281:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:283:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:284:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:287:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:289:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:291:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:293:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:295:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:297:0x0402  */
    /* JADX WARN: Code duplicated, block: B:299:0x0406  */
    /* JADX WARN: Code duplicated, block: B:300:0x0408  */
    /* JADX WARN: Code duplicated, block: B:302:0x040c  */
    /* JADX WARN: Code duplicated, block: B:304:0x041e  */
    /* JADX WARN: Code duplicated, block: B:306:0x042c  */
    /* JADX WARN: Code duplicated, block: B:308:0x042f  */
    /* JADX WARN: Code duplicated, block: B:309:0x0431  */
    /* JADX WARN: Code duplicated, block: B:311:0x0435  */
    /* JADX WARN: Code duplicated, block: B:313:0x0449  */
    /* JADX WARN: Code duplicated, block: B:315:0x0458  */
    /* JADX WARN: Code duplicated, block: B:317:0x045e  */
    /* JADX WARN: Code duplicated, block: B:319:0x0472  */
    /* JADX WARN: Code duplicated, block: B:321:0x0481  */
    /* JADX WARN: Code duplicated, block: B:323:0x0487  */
    /* JADX WARN: Code duplicated, block: B:324:0x0489  */
    /* JADX WARN: Code duplicated, block: B:326:0x048d  */
    /* JADX WARN: Code duplicated, block: B:327:0x0490  */
    /* JADX WARN: Code duplicated, block: B:329:0x0494  */
    /* JADX WARN: Code duplicated, block: B:330:0x0497  */
    /* JADX WARN: Code duplicated, block: B:333:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:335:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:337:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:339:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:340:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:343:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:345:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:347:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:349:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:351:0x050d  */
    /* JADX WARN: Code duplicated, block: B:353:0x053c  */
    /* JADX WARN: Code duplicated, block: B:357:0x056b  */
    /* JADX WARN: Code duplicated, block: B:360:0x0580  */
    /* JADX WARN: Code duplicated, block: B:362:0x059a  */
    /* JADX WARN: Code duplicated, block: B:363:0x059d  */
    /* JADX WARN: Code duplicated, block: B:365:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:366:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:367:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:370:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:372:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:373:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:375:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:376:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:377:0x05df  */
    /* JADX WARN: Code duplicated, block: B:380:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:382:0x0606  */
    /* JADX WARN: Code duplicated, block: B:383:0x0609  */
    /* JADX WARN: Code duplicated, block: B:385:0x060c  */
    /* JADX WARN: Code duplicated, block: B:386:0x0612  */
    /* JADX WARN: Code duplicated, block: B:387:0x0614  */
    /* JADX WARN: Code duplicated, block: B:390:0x0644  */
    /* JADX WARN: Code duplicated, block: B:392:0x064c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:393:0x064e  */
    /* JADX WARN: Code duplicated, block: B:395:0x0661  */
    /* JADX WARN: Code duplicated, block: B:399:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:401:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:403:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:406:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:412:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:416:0x070a  */
    /* JADX WARN: Code duplicated, block: B:419:0x0737  */
    /* JADX WARN: Code duplicated, block: B:421:0x073f  */
    /* JADX WARN: Code duplicated, block: B:424:0x075a  */
    /* JADX WARN: Code duplicated, block: B:427:0x0769  */
    /* JADX WARN: Code duplicated, block: B:431:0x0773  */
    /* JADX WARN: Code duplicated, block: B:433:0x0785  */
    /* JADX WARN: Code duplicated, block: B:437:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:439:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:442:0x081b  */
    /* JADX WARN: Code duplicated, block: B:444:0x0823  */
    /* JADX WARN: Code duplicated, block: B:447:0x0859  */
    /* JADX WARN: Code duplicated, block: B:450:0x086d  */
    /* JADX WARN: Code duplicated, block: B:453:0x089a  */
    /* JADX WARN: Code duplicated, block: B:456:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:457:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:460:0x0907  */
    /* JADX WARN: Code duplicated, block: B:463:0x0912  */
    /* JADX WARN: Code duplicated, block: B:467:0x0948  */
    /* JADX WARN: Code duplicated, block: B:469:0x095a  */
    /* JADX WARN: Code duplicated, block: B:472:0x096c  */
    /* JADX WARN: Code duplicated, block: B:475:0x0970  */
    /* JADX WARN: Code duplicated, block: B:476:0x0973 A[PHI: r0
  0x0973: PHI (r0v20 android.graphics.Bitmap) = (r0v19 android.graphics.Bitmap), (r0v278 android.graphics.Bitmap) binds: [B:466:0x0946, B:473:0x096d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:479:0x0985  */
    /* JADX WARN: Code duplicated, block: B:480:0x098a  */
    /* JADX WARN: Code duplicated, block: B:483:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:484:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:487:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:489:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:491:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:499:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:500:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:503:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:505:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:508:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a6a  */
    /* JADX WARN: Code duplicated, block: B:513:0x0a93  */
    /* JADX WARN: Code duplicated, block: B:515:0x0a9b  */
    /* JADX WARN: Code duplicated, block: B:518:0x0ab2  */
    /* JADX WARN: Code duplicated, block: B:520:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:521:0x0abf  */
    /* JADX WARN: Code duplicated, block: B:524:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:527:0x0adf  */
    /* JADX WARN: Code duplicated, block: B:529:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:532:0x0afd  */
    /* JADX WARN: Code duplicated, block: B:540:0x0b1e  */
    /* JADX WARN: Code duplicated, block: B:544:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:547:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:549:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:552:0x0b7d  */
    /* JADX WARN: Code duplicated, block: B:554:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:557:0x0bcd  */
    /* JADX WARN: Code duplicated, block: B:560:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:563:0x0c59  */
    /* JADX WARN: Code duplicated, block: B:566:0x0ca0  */
    /* JADX WARN: Code duplicated, block: B:569:0x0ce1  */
    /* JADX WARN: Code duplicated, block: B:571:0x0ce9  */
    /* JADX WARN: Code duplicated, block: B:574:0x0d15  */
    /* JADX WARN: Code duplicated, block: B:576:0x0d1d  */
    /* JADX WARN: Code duplicated, block: B:579:0x0d45  */
    /* JADX WARN: Code duplicated, block: B:581:0x0d4d  */
    /* JADX WARN: Code duplicated, block: B:584:0x0d72  */
    /* JADX WARN: Code duplicated, block: B:587:0x0db3  */
    /* JADX WARN: Code duplicated, block: B:590:0x0e21  */
    /* JADX WARN: Code duplicated, block: B:592:0x0e29  */
    /* JADX WARN: Code duplicated, block: B:595:0x0e59  */
    /* JADX WARN: Code duplicated, block: B:598:0x0ea3  */
    /* JADX WARN: Code duplicated, block: B:601:0x0ee2  */
    /* JADX WARN: Code duplicated, block: B:603:0x0eea  */
    /* JADX WARN: Code duplicated, block: B:606:0x0f15  */
    /* JADX WARN: Code duplicated, block: B:608:0x0f1d  */
    /* JADX WARN: Code duplicated, block: B:611:0x0f4e  */
    /* JADX WARN: Code duplicated, block: B:613:0x0f56  */
    /* JADX WARN: Code duplicated, block: B:616:0x0f77  */
    /* JADX WARN: Code duplicated, block: B:617:0x0f83  */
    /* JADX WARN: Code duplicated, block: B:620:0x0f9c  */
    /* JADX WARN: Code duplicated, block: B:621:0x0fad  */
    /* JADX WARN: Code duplicated, block: B:624:0x0fc8  */
    /* JADX WARN: Code duplicated, block: B:625:0x0fd1  */
    /* JADX WARN: Code duplicated, block: B:628:0x0fed  */
    /* JADX WARN: Code duplicated, block: B:631:0x102e  */
    /* JADX WARN: Code duplicated, block: B:634:0x1093  */
    /* JADX WARN: Code duplicated, block: B:637:0x10c4  */
    /* JADX WARN: Code duplicated, block: B:638:0x10d1  */
    /* JADX WARN: Code duplicated, block: B:641:0x10f3  */
    /* JADX WARN: Code duplicated, block: B:644:0x1119  */
    /* JADX WARN: Code duplicated, block: B:647:0x113f  */
    /* JADX WARN: Code duplicated, block: B:650:0x1167  */
    /* JADX WARN: Code duplicated, block: B:653:0x11a9  */
    /* JADX WARN: Code duplicated, block: B:657:0x11b5  */
    /* JADX WARN: Code duplicated, block: B:660:0x11e3  */
    /* JADX WARN: Code duplicated, block: B:664:0x11f0  */
    /* JADX WARN: Code duplicated, block: B:667:0x1213  */
    /* JADX WARN: Code duplicated, block: B:670:0x1254  */
    /* JADX WARN: Code duplicated, block: B:673:0x12b3  */
    /* JADX WARN: Code duplicated, block: B:675:0x12bb  */
    /* JADX WARN: Code duplicated, block: B:679:0x131e  */
    /* JADX WARN: Code duplicated, block: B:681:0x132e  */
    /* JADX WARN: Code duplicated, block: B:682:0x1331  */
    /* JADX WARN: Code duplicated, block: B:684:0x1335  */
    /* JADX WARN: Code duplicated, block: B:689:0x1358 A[LOOP:1: B:687:0x1352->B:689:0x1358, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:692:0x137b  */
    /* JADX WARN: Code duplicated, block: B:693:0x137d  */
    /* JADX WARN: Code duplicated, block: B:696:0x13a2  */
    /* JADX WARN: Code duplicated, block: B:699:0x13c3  */
    /* JADX WARN: Code duplicated, block: B:704:0x13d2  */
    /* JADX WARN: Code duplicated, block: B:707:0x13ea  */
    /* JADX WARN: Code duplicated, block: B:710:0x13ff  */
    /* JADX WARN: Code duplicated, block: B:712:0x1404  */
    /* JADX WARN: Code duplicated, block: B:715:0x1419  */
    /* JADX WARN: Code duplicated, block: B:717:0x141e  */
    /* JADX WARN: Code duplicated, block: B:720:0x1433  */
    /* JADX WARN: Code duplicated, block: B:723:0x1440  */
    /* JADX WARN: Code duplicated, block: B:724:0x144f  */
    /* JADX WARN: Code duplicated, block: B:727:0x1468  */
    /* JADX WARN: Code duplicated, block: B:728:0x1475  */
    /* JADX WARN: Code duplicated, block: B:731:0x14c7  */
    /* JADX WARN: Code duplicated, block: B:734:0x14db  */
    /* JADX WARN: Code duplicated, block: B:737:0x14e2  */
    /* JADX WARN: Code duplicated, block: B:740:0x14f5  */
    /* JADX WARN: Code duplicated, block: B:742:0x14f8  */
    /* JADX WARN: Code duplicated, block: B:746:0x1505  */
    /* JADX WARN: Code duplicated, block: B:748:0x150b  */
    /* JADX WARN: Code duplicated, block: B:751:0x151e  */
    /* JADX WARN: Code duplicated, block: B:753:0x1521  */
    /* JADX WARN: Code duplicated, block: B:757:0x1546  */
    /* JADX WARN: Code duplicated, block: B:758:0x1548  */
    /* JADX WARN: Code duplicated, block: B:761:0x1550  */
    /* JADX WARN: Code duplicated, block: B:765:0x155c  */
    /* JADX WARN: Code duplicated, block: B:768:0x15ad  */
    /* JADX WARN: Code duplicated, block: B:769:0x15af  */
    /* JADX WARN: Code duplicated, block: B:772:0x15c1  */
    /* JADX WARN: Code duplicated, block: B:774:0x15c9  */
    /* JADX WARN: Code duplicated, block: B:777:0x1651  */
    /* JADX WARN: Code duplicated, block: B:778:0x1654  */
    /* JADX WARN: Code duplicated, block: B:781:0x165e  */
    /* JADX WARN: Code duplicated, block: B:785:0x16b2  */
    /* JADX WARN: Code duplicated, block: B:788:0x1754  */
    /* JADX WARN: Code duplicated, block: B:791:0x1766  */
    /* JADX WARN: Code duplicated, block: B:794:0x178c  */
    /* JADX WARN: Code duplicated, block: B:796:0x1794  */
    /* JADX WARN: Code duplicated, block: B:799:0x17c6  */
    /* JADX WARN: Code duplicated, block: B:802:0x17f7  */
    /* JADX WARN: Code duplicated, block: B:804:0x17ff  */
    /* JADX WARN: Code duplicated, block: B:807:0x1851  */
    /* JADX WARN: Code duplicated, block: B:808:0x185b  */
    /* JADX WARN: Code duplicated, block: B:811:0x187b  */
    /* JADX WARN: Code duplicated, block: B:813:0x1883  */
    /* JADX WARN: Code duplicated, block: B:816:0x18a6  */
    /* JADX WARN: Code duplicated, block: B:818:0x18ae  */
    /* JADX WARN: Code duplicated, block: B:821:0x18cb  */
    /* JADX WARN: Code duplicated, block: B:824:0x1913  */
    /* JADX WARN: Code duplicated, block: B:826:0x191b  */
    /* JADX WARN: Code duplicated, block: B:829:0x193f  */
    /* JADX WARN: Code duplicated, block: B:830:0x1941  */
    /* JADX WARN: Code duplicated, block: B:833:0x194d  */
    /* JADX WARN: Code duplicated, block: B:837:0x195a  */
    /* JADX WARN: Code duplicated, block: B:840:0x19c7  */
    /* JADX WARN: Code duplicated, block: B:842:0x19cf  */
    /* JADX WARN: Code duplicated, block: B:845:0x1a0c  */
    /* JADX WARN: Code duplicated, block: B:847:0x1a14  */
    /* JADX WARN: Code duplicated, block: B:850:0x1a31  */
    /* JADX WARN: Code duplicated, block: B:851:0x1a33  */
    /* JADX WARN: Code duplicated, block: B:854:0x1a42  */
    /* JADX WARN: Code duplicated, block: B:859:0x1a55  */
    /* JADX WARN: Code duplicated, block: B:862:0x1afa  */
    /* JADX WARN: Code duplicated, block: B:865:0x1b0d  */
    /* JADX WARN: Code duplicated, block: B:868:0x1b16  */
    /* JADX WARN: Code duplicated, block: B:869:0x1b1b  */
    /* JADX WARN: Code duplicated, block: B:871:0x1b33  */
    /* JADX WARN: Code duplicated, block: B:872:0x1b3e  */
    /* JADX WARN: Code duplicated, block: B:876:0x1b98 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:883:0x1c0c  */
    /* JADX WARN: Code duplicated, block: B:886:0x1c1e  */
    /* JADX WARN: Code duplicated, block: B:887:0x1c22  */
    /* JADX WARN: Code duplicated, block: B:889:0x1c31  */
    /* JADX WARN: Code duplicated, block: B:891:0x1c39  */
    /* JADX WARN: Code duplicated, block: B:895:0x1ca2  */
    /* JADX WARN: Code duplicated, block: B:903:0x1d04  */
    /* JADX WARN: Code duplicated, block: B:907:0x1d16  */
    /* JADX WARN: Code duplicated, block: B:910:0x1d1f  */
    /* JADX WARN: Code duplicated, block: B:912:0x1d2e  */
    /* JADX WARN: Code duplicated, block: B:914:0x1d36  */
    /* JADX WARN: Code duplicated, block: B:920:0x1d70  */
    /* JADX WARN: Code duplicated, block: B:922:0x1d83  */
    /* JADX WARN: Code duplicated, block: B:924:0x1d8b  */
    /* JADX WARN: Code duplicated, block: B:927:0x1dad  */
    /* JADX WARN: Code duplicated, block: B:929:0x1db5  */
    /* JADX WARN: Code duplicated, block: B:934:0x1de7  */
    /* JADX WARN: Code duplicated, block: B:936:0x1df4  */
    /* JADX WARN: Code duplicated, block: B:938:0x1dfc  */
    /* JADX WARN: Code duplicated, block: B:942:0x1e61  */
    /* JADX WARN: Code duplicated, block: B:944:0x1e6e  */
    /* JADX WARN: Code duplicated, block: B:946:0x1e76  */
    /* JADX WARN: Code duplicated, block: B:950:0x1ed7  */
    /* JADX WARN: Code duplicated, block: B:954:0x1f04  */
    /* JADX WARN: Code duplicated, block: B:958:0x1338 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:961:0x09ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:963:0x09bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:965:0x06e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:967:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v61 */
    /* JADX WARN: Type inference failed for: r9v62, types: [androidx.compose.runtime.SnapshotMutationPolicy, java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v97 */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:442:0x081b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final void ChatScreen(final com.wangzan101.mika.chat.ui.ChatViewModel r120, final com.wangzan101.mika.settings.Prerequisites.Check r121, final kotlinx.coroutines.flow.StateFlow<android.graphics.Bitmap> r122, final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> r123, kotlinx.coroutines.flow.StateFlow<? extends com.wangzan101.mika.cap.phone.display.PipInput> r124, kotlinx.coroutines.flow.StateFlow<? extends java.util.Set<java.lang.String>> r125, kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> r126, boolean r127, final boolean r128, final kotlin.jvm.functions.Function0<kotlin.Unit> r129, final kotlin.jvm.functions.Function0<kotlin.Unit> r130, kotlin.jvm.functions.Function0<kotlin.Unit> r131, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r132, com.wangzan101.mika.cap.phone.setup.PhoneSetupPrompt.Need r133, kotlin.jvm.functions.Function0<kotlin.Unit> r134, com.wangzan101.mika.voice.VoiceSource r135, kotlin.jvm.functions.Function0<kotlin.Unit> r136, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r137, com.wangzan101.mika.settings.RecommendedTaskStore r138, com.wangzan101.mika.chat.SavedChecklistStore r139, com.wangzan101.mika.workflow.WorkflowRuntime r140, kotlin.jvm.functions.Function0<kotlin.Unit> r141, kotlin.jvm.functions.Function0<kotlin.Unit> r142, kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.wangzan101.mika.core.frontdesk.DeskTaskPhase, kotlin.Unit> r143, kotlin.jvm.functions.Function0<kotlin.Unit> r144, androidx.compose.runtime.Composer r145, final int r146, final int r147, final int r148, final int r149) {
        /*
            Method dump skipped, instruction units count: 7981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.ChatScreenKt.ChatScreen(com.wangzan101.mika.chat.ui.ChatViewModel, com.wangzan101.mika.settings.Prerequisites$Check, kotlinx.coroutines.flow.StateFlow, kotlinx.coroutines.flow.StateFlow, kotlinx.coroutines.flow.StateFlow, kotlinx.coroutines.flow.StateFlow, kotlinx.coroutines.flow.StateFlow, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, com.wangzan101.mika.cap.phone.setup.PhoneSetupPrompt$Need, kotlin.jvm.functions.Function0, com.wangzan101.mika.voice.VoiceSource, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, com.wangzan101.mika.settings.RecommendedTaskStore, com.wangzan101.mika.chat.SavedChecklistStore, com.wangzan101.mika.workflow.WorkflowRuntime, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ChatScreen$lambda$19$lambda$18$lambda$16(Context context) {
        ChatCopy chatCopy = ChatCopy.INSTANCE;
        Intrinsics.checkNotNull(context);
        return chatCopy.retiredRecommendationSeeds(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ChatScreen$lambda$19$lambda$18$lambda$17() {
        return ChatCopy.INSTANCE.recommendationSeeds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$27(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$33$lambda$32$lambda$31(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    private static final Bitmap ChatScreen$lambda$45(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ChatScreen$lambda$48(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$49(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ChatScreen$lambda$58(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> ChatScreen$lambda$61(MutableState<Set<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ChatScreen$lambda$66$lambda$65(SaverScope listSaver, ChatViewModel model) {
        Intrinsics.checkNotNullParameter(listSaver, "$this$listSaver");
        Intrinsics.checkNotNullParameter(model, "model");
        return model.saveDraftTexts$app_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatViewModel ChatScreen$lambda$69$lambda$68(ChatViewModel chatViewModel, List saved) {
        Intrinsics.checkNotNullParameter(saved, "saved");
        chatViewModel.restoreDraftTexts$app_release(saved);
        return chatViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$73$lambda$72() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String ChatScreen$lambda$74(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$77$lambda$76() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$78(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$79(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$81$lambda$80() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$82(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$83(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$85$lambda$84() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$86(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$87(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ChatScreen$lambda$89(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$90(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChecklistSource ChatScreen$lambda$92(MutableState<ChecklistSource> mutableState) {
        return mutableState.getValue();
    }

    private static final String ChatScreen$lambda$95(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$100(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$98$lambda$97() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean ChatScreen$lambda$99(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$102$lambda$101() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$103(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$104(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ChatScreen$lambda$106(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$109$lambda$108() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String ChatScreen$lambda$110(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$113$lambda$112() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    private static final String ChatScreen$lambda$114(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$117$lambda$116(ChatViewModel chatViewModel, MutableState mutableState, String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        if (chatViewModel.getUi().getValue().getInput().length() == 0) {
            chatViewModel.input(prompt);
        } else {
            mutableState.setValue(prompt);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$119$lambda$118(Function1 function1, MutableState mutableState, MutableState mutableState2, RecommendedTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.getFillIn() || TaskTemplate.INSTANCE.fields(task.getPrompt()).isEmpty()) {
            function1.invoke(task.getPrompt());
        } else {
            mutableState.setValue(task.getTitle());
            mutableState2.setValue(task.getPrompt());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$121$lambda$120(ChatViewModel chatViewModel, Prerequisites.Check check, Function1 function1, RecommendedTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ChatUi value = chatViewModel.getUi().getValue();
        if (value.getInput().length() != 0 || !value.getAttachments().isEmpty() || value.getQuote() != null || !chatViewModel.send(task.getPrompt(), check)) {
            function1.invoke(task);
        }
        return Unit.INSTANCE;
    }

    private static final Pair<String, String> ChatScreen$lambda$123(MutableState<Pair<String, String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$126(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$127(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ChatScreen$lambda$129(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState ChatScreen$lambda$132$lambda$131() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ChatScreen$lambda$133(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState ChatScreen$lambda$136$lambda$135() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ChatScreen$lambda$137(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatJump ChatScreen$lambda$140(MutableState<ChatJump> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CardFlash ChatScreen$lambda$144(MutableState<CardFlash> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$148$lambda$147() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$149(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$150(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$152(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$153(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job ChatScreen$lambda$155(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$158$lambda$157() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$159(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChatScreen$lambda$162$lambda$161() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$163(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$178$lambda$177(Function2 function2, State state, String id) {
        Object next;
        DeskTaskPhase state2;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = ChatScreen$lambda$21(state).getDeskTasks().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DeskTaskView) next).getTaskId(), id));
        DeskTaskView deskTaskView = (DeskTaskView) next;
        if (deskTaskView == null || (state2 = deskTaskView.getState()) == null) {
            state2 = DeskTaskPhase.Done;
        }
        function2.invoke(id, state2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$180$lambda$179(KeptPage keptPage, Integer num, CallMarks callMarks, List list, CoroutineScope coroutineScope, State state, MutableState mutableState, MutableState mutableState2, boolean z, LazyListState lazyListState, MutableState mutableState3, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        String strNeedCardKey = ChatRowsKt.needCardKey(taskId);
        int iIndexOf = ChatRowsKt.chatItemKeys(ChatScreen$lambda$21(state).getExchanges(), keptPage, num, ChatScreen$lambda$21(state).getBlocked() != null, callMarks, list).indexOf(strNeedCardKey);
        if (iIndexOf < 0) {
            return false;
        }
        Job jobChatScreen$lambda$155 = ChatScreen$lambda$155(mutableState);
        if (jobChatScreen$lambda$155 != null) {
            Job.DefaultImpls.cancel$default(jobChatScreen$lambda$155, (CancellationException) null, 1, (Object) null);
        }
        ChatScreen$lambda$150(mutableState2, false);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatScreenKt$ChatScreen$jumpToNeed$1$1$1(z, lazyListState, iIndexOf, null), 3, null);
        mutableState3.setValue(new CardFlash(ChatScreen$lambda$21(state).getConversationId(), strNeedCardKey, System.nanoTime()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ChatScreen$lambda$184(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MessageTarget ChatScreen$lambda$188(MutableState<MessageTarget> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QueuedFollowUp ChatScreen$lambda$191(MutableState<QueuedFollowUp> mutableState) {
        return mutableState.getValue();
    }

    private static final String ChatScreen$lambda$194(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static /* synthetic */ void ChatScreen$closeMenu$default(CoroutineScope coroutineScope, boolean z, Animatable animatable, MutableState mutableState, Function0 function0, int i, Object obj) {
        if ((i & 16) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$closeMenu(CoroutineScope coroutineScope, boolean z, Animatable<Float, AnimationVector1D> animatable, MutableState<MessageTarget> mutableState, Function0<Unit> function0) {
        function0.invoke();
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatScreenKt$ChatScreen$closeMenu$2(z, animatable, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$202$lambda$201(MutableState mutableState, MessageTarget it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass26 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ AdaptiveLayout $adaptive;
        final /* synthetic */ GlassBackdrop $backdrop;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ State<List<ConversationCall>> $callLog$delegate;
        final /* synthetic */ CallMarks $calls;
        final /* synthetic */ Prerequisites.Check $check;
        final /* synthetic */ MutableState<ChecklistSource> $checklistIncoming$delegate;
        final /* synthetic */ SavedChecklistStore $checklistStore;
        final /* synthetic */ MutableIntState $composerHeight$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ Project $currentProject;
        final /* synthetic */ Density $density;
        final /* synthetic */ DeskTaskView $deskPip;
        final /* synthetic */ MutableState<Set<String>> $deskPipClosed$delegate;
        final /* synthetic */ MutableState<String> $deskPipExpanded$delegate;
        final /* synthetic */ MutableState<String> $deviceBrowserConversation$delegate;
        final /* synthetic */ MutableIntState $editRequest$delegate;
        final /* synthetic */ boolean $emptyConversation;
        final /* synthetic */ FocusManager $focusManager;
        final /* synthetic */ MutableState<Boolean> $followingTail$delegate;
        final /* synthetic */ Bitmap $frame;
        final /* synthetic */ String $highlightKey;
        final /* synthetic */ String $input;
        final /* synthetic */ Function1<String, Boolean> $jumpToNeed;
        final /* synthetic */ KeptPage $kept;
        final /* synthetic */ SoftwareKeyboardController $keyboardController;
        final /* synthetic */ Exchange $last;
        final /* synthetic */ Animatable<Float, AnimationVector1D> $lift;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ MutableState<MessageTarget> $menu$delegate;
        final /* synthetic */ MessageMenuHost $menuHost;
        final /* synthetic */ boolean $menuOpen;
        final /* synthetic */ Function0<Unit> $onOpenDrawer;
        final /* synthetic */ Function1<String, Unit> $onOpenTeach;
        final /* synthetic */ Function0<Unit> $onVoiceCall;
        final /* synthetic */ Function0<Unit> $openCallSettings;
        final /* synthetic */ Function1<String, Unit> $openDeskTask;
        final /* synthetic */ Function0<Unit> $openPhoneSetup;
        final /* synthetic */ Function1<String, Unit> $openRun;
        final /* synthetic */ Function0<Unit> $openSettings;
        final /* synthetic */ Function0<Unit> $openSpeechModel;
        final /* synthetic */ State<List<String>> $others$delegate;
        final /* synthetic */ Function1<RecommendedTask, Unit> $pickTask;
        final /* synthetic */ PipUi $pip;
        final /* synthetic */ State<PipInput> $pipInputLive$delegate;
        final /* synthetic */ String $pipLabel;
        final /* synthetic */ boolean $pipOperateEnabled;
        final /* synthetic */ StateFlow<Boolean> $pipSoundOn;
        final /* synthetic */ MutableState<QueuedFollowUp> $queueActions$delegate;
        final /* synthetic */ RecommendedTaskStore $recommendationStore;
        final /* synthetic */ State<List<RecommendedTask>> $recommendedTasks$delegate;
        final /* synthetic */ boolean $reduceMotion;
        final /* synthetic */ MutableState<Pair<String, String>> $retryFailures$delegate;
        final /* synthetic */ int $rowCount;
        final /* synthetic */ MutableState<String> $saveTaskPrompt$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ boolean $screenDocked;
        final /* synthetic */ MutableState<Job> $scrollToBottomJob$delegate;
        final /* synthetic */ MutableState<Boolean> $scrollingToBottom$delegate;
        final /* synthetic */ MutableState<String> $selecting$delegate;
        final /* synthetic */ Function1<RecommendedTask, Unit> $sendTask;
        final /* synthetic */ Integer $setupRow;
        final /* synthetic */ MutableState<Boolean> $showChecklists$delegate;
        final /* synthetic */ MutableState<Boolean> $showPlus$delegate;
        final /* synthetic */ MutableState<Boolean> $showRecords$delegate;
        final /* synthetic */ boolean $showScrollToBottom;
        final /* synthetic */ MutableState<Boolean> $showTasks$delegate;
        final /* synthetic */ MutableState<Boolean> $showUsage$delegate;
        final /* synthetic */ MutableState<Boolean> $showWorkflows$delegate;
        final /* synthetic */ int $tailThresholdPx;
        final /* synthetic */ MutableIntState $topHeight$delegate;
        final /* synthetic */ State<ChatUi> $ui$delegate;
        final /* synthetic */ ChatViewModel $vm;
        final /* synthetic */ VoiceSource $voice;
        final /* synthetic */ MutableState<Boolean> $voiceHolding$delegate;
        final /* synthetic */ boolean $webContent;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass26(MessageMenuHost messageMenuHost, boolean z, Animatable<Float, AnimationVector1D> animatable, MutableIntState mutableIntState, MutableIntState mutableIntState2, ChatViewModel chatViewModel, FocusManager focusManager, SoftwareKeyboardController softwareKeyboardController, MutableState<Boolean> mutableState, String str, Prerequisites.Check check, MutableState<QueuedFollowUp> mutableState2, Context context, GlassBackdrop glassBackdrop, boolean z2, VoiceSource voiceSource, Function0<Unit> function0, Function1<? super String, Unit> function1, boolean z3, PipUi pipUi, Density density, boolean z4, int i, MutableState<Job> mutableState3, MutableState<Boolean> mutableState4, CoroutineScope coroutineScope, MutableState<Boolean> mutableState5, LazyListState lazyListState, int i2, State<ChatUi> state, Function1<? super String, Unit> function2, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, Function1<? super RecommendedTask, Unit> function3, MutableState<Boolean> mutableState8, MutableState<Boolean> mutableState9, MutableState<Boolean> mutableState10, StateFlow<Boolean> stateFlow, Bitmap bitmap, boolean z5, boolean z6, DeskTaskView deskTaskView, MutableState<String> mutableState11, Function1<? super String, Boolean> function4, Exchange exchange, Integer num, MutableState<Set<String>> mutableState12, String str2, boolean z7, Function1<? super RecommendedTask, Unit> function5, CallMarks callMarks, String str3, Function1<? super String, Unit> function6, KeptPage keptPage, Function0<Unit> function7, Function0<Unit> function8, MutableState<Boolean> mutableState13, Project project, AdaptiveLayout adaptiveLayout, Function0<Unit> function9, State<? extends List<String>> state2, MikaColors mikaColors, Function0<Unit> function10, Function0<Unit> function11, MutableIntState mutableIntState3, MutableState<String> mutableState14, State<? extends List<RecommendedTask>> state3, State<? extends List<ConversationCall>> state4, State<? extends PipInput> state5, MutableState<MessageTarget> mutableState15, RecommendedTaskStore recommendedTaskStore, MutableState<String> mutableState16, SavedChecklistStore savedChecklistStore, MutableState<ChecklistSource> mutableState17, MutableState<String> mutableState18, MutableState<Pair<String, String>> mutableState19) {
            this.$menuHost = messageMenuHost;
            this.$menuOpen = z;
            this.$lift = animatable;
            this.$topHeight$delegate = mutableIntState;
            this.$composerHeight$delegate = mutableIntState2;
            this.$vm = chatViewModel;
            this.$focusManager = focusManager;
            this.$keyboardController = softwareKeyboardController;
            this.$showPlus$delegate = mutableState;
            this.$input = str;
            this.$check = check;
            this.$queueActions$delegate = mutableState2;
            this.$context = context;
            this.$backdrop = glassBackdrop;
            this.$reduceMotion = z2;
            this.$voice = voiceSource;
            this.$openSpeechModel = function0;
            this.$openDeskTask = function1;
            this.$screenDocked = z3;
            this.$pip = pipUi;
            this.$density = density;
            this.$showScrollToBottom = z4;
            this.$rowCount = i;
            this.$scrollToBottomJob$delegate = mutableState3;
            this.$followingTail$delegate = mutableState4;
            this.$scope = coroutineScope;
            this.$scrollingToBottom$delegate = mutableState5;
            this.$listState = lazyListState;
            this.$tailThresholdPx = i2;
            this.$ui$delegate = state;
            this.$onOpenTeach = function2;
            this.$showChecklists$delegate = mutableState6;
            this.$showWorkflows$delegate = mutableState7;
            this.$pickTask = function3;
            this.$showUsage$delegate = mutableState8;
            this.$showRecords$delegate = mutableState9;
            this.$showTasks$delegate = mutableState10;
            this.$pipSoundOn = stateFlow;
            this.$frame = bitmap;
            this.$webContent = z5;
            this.$pipOperateEnabled = z6;
            this.$deskPip = deskTaskView;
            this.$deskPipExpanded$delegate = mutableState11;
            this.$jumpToNeed = function4;
            this.$last = exchange;
            this.$setupRow = num;
            this.$deskPipClosed$delegate = mutableState12;
            this.$pipLabel = str2;
            this.$emptyConversation = z7;
            this.$sendTask = function5;
            this.$calls = callMarks;
            this.$highlightKey = str3;
            this.$openRun = function6;
            this.$kept = keptPage;
            this.$openPhoneSetup = function7;
            this.$openSettings = function8;
            this.$voiceHolding$delegate = mutableState13;
            this.$currentProject = project;
            this.$adaptive = adaptiveLayout;
            this.$onOpenDrawer = function9;
            this.$others$delegate = state2;
            this.$c = mikaColors;
            this.$onVoiceCall = function10;
            this.$openCallSettings = function11;
            this.$editRequest$delegate = mutableIntState3;
            this.$deviceBrowserConversation$delegate = mutableState14;
            this.$recommendedTasks$delegate = state3;
            this.$callLog$delegate = state4;
            this.$pipInputLive$delegate = state5;
            this.$menu$delegate = mutableState15;
            this.$recommendationStore = recommendedTaskStore;
            this.$saveTaskPrompt$delegate = mutableState16;
            this.$checklistStore = savedChecklistStore;
            this.$checklistIncoming$delegate = mutableState17;
            this.$selecting$delegate = mutableState18;
            this.$retryFailures$delegate = mutableState19;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$1, reason: invalid class name */
        /* JADX INFO: compiled from: ChatScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ GlassBackdrop $backdrop;
            final /* synthetic */ CallMarks $calls;
            final /* synthetic */ Prerequisites.Check $check;
            final /* synthetic */ MutableIntState $composerHeight$delegate;
            final /* synthetic */ Context $context;
            final /* synthetic */ Density $density;
            final /* synthetic */ boolean $emptyConversation;
            final /* synthetic */ String $highlightKey;
            final /* synthetic */ KeptPage $kept;
            final /* synthetic */ Animatable<Float, AnimationVector1D> $lift;
            final /* synthetic */ LazyListState $listState;
            final /* synthetic */ boolean $menuOpen;
            final /* synthetic */ Function0<Unit> $openPhoneSetup;
            final /* synthetic */ Function1<String, Unit> $openRun;
            final /* synthetic */ Function0<Unit> $openSettings;
            final /* synthetic */ Function1<RecommendedTask, Unit> $pickTask;
            final /* synthetic */ boolean $reduceMotion;
            final /* synthetic */ boolean $screenDocked;
            final /* synthetic */ Function1<RecommendedTask, Unit> $sendTask;
            final /* synthetic */ Integer $setupRow;
            final /* synthetic */ MutableIntState $topHeight$delegate;
            final /* synthetic */ State<ChatUi> $ui$delegate;
            final /* synthetic */ ChatViewModel $vm;
            final /* synthetic */ MutableState<Boolean> $voiceHolding$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(boolean z, Animatable<Float, AnimationVector1D> animatable, boolean z2, GlassBackdrop glassBackdrop, LazyListState lazyListState, Density density, boolean z3, State<ChatUi> state, Function1<? super RecommendedTask, Unit> function1, Function1<? super RecommendedTask, Unit> function2, CallMarks callMarks, String str, boolean z4, ChatViewModel chatViewModel, Function1<? super String, Unit> function3, KeptPage keptPage, Context context, Prerequisites.Check check, Integer num, Function0<Unit> function0, Function0<Unit> function4, MutableState<Boolean> mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
                this.$menuOpen = z;
                this.$lift = animatable;
                this.$reduceMotion = z2;
                this.$backdrop = glassBackdrop;
                this.$listState = lazyListState;
                this.$density = density;
                this.$emptyConversation = z3;
                this.$ui$delegate = state;
                this.$pickTask = function1;
                this.$sendTask = function2;
                this.$calls = callMarks;
                this.$highlightKey = str;
                this.$screenDocked = z4;
                this.$vm = chatViewModel;
                this.$openRun = function3;
                this.$kept = keptPage;
                this.$context = context;
                this.$check = check;
                this.$setupRow = num;
                this.$openPhoneSetup = function0;
                this.$openSettings = function4;
                this.$voiceHolding$delegate = mutableState;
                this.$topHeight$delegate = mutableIntState;
                this.$composerHeight$delegate = mutableIntState2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v24 ??, still in use, count: 1, list:
                  (r4v24 ?? I:java.lang.Object) from 0x018f: INVOKE (r30v0 ?? I:androidx.compose.runtime.Composer), (r4v24 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:931)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                */
            public final void invoke(
            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v24 ??, still in use, count: 1, list:
                  (r4v24 ?? I:java.lang.Object) from 0x018f: INVOKE (r30v0 ?? I:androidx.compose.runtime.Composer), (r4v24 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:931)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                */
            /*  JADX ERROR: Method generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */

            /* JADX INFO: Access modifiers changed from: private */
            public static final float invoke$lambda$1$lambda$0(Animatable animatable) {
                return ((Number) animatable.getValue()).floatValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7(boolean z, CallMarks callMarks, String str, boolean z2, final ChatViewModel chatViewModel, Integer num, final Function1 function1, final Function1 function2, final State state, boolean z3, Function1 function3, KeptPage keptPage, final Context context, final Prerequisites.Check check, Function0 function0, Function0 function4, LazyListScope lazyListScope) {
                boolean z4;
                final boolean z5 = z2;
                Function0 function5 = function0;
                LazyListScope LazyColumn = lazyListScope;
                Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                boolean z6 = true;
                if (z) {
                    LazyListScope.item$default(lazyListScope, "empty", null, ComposableLambdaKt.composableLambdaInstance(1460660372, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$1$3$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num2) {
                            invoke(lazyItemScope, composer, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope item, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(item, "$this$item");
                            if ((i & 6) == 0) {
                                i |= composer.changed(item) ? 4 : 2;
                            }
                            if ((i & 19) == 18 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1460660372, i, -1, "com.wangzan101.mika.chat.ui.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:437)");
                            }
                            ChatEmptyStateKt.EmptyState(ChatScreenKt.ChatScreen$lambda$21(state).getConversationId(), LazyItemScope.fillParentMaxHeight$default(item, Modifier.INSTANCE, 0.0f, 1, null), z5, function1, function2, composer, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 2, null);
                }
                final int i = 0;
                for (Object obj : ChatScreenKt.ChatScreen$lambda$21(state).getExchanges()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final Exchange exchange = (Exchange) obj;
                    ChatCallLinesKt.callMarkRows(LazyColumn, callMarks.before(i), str, z5);
                    Long lTimeMarkAt = ChatRowsKt.timeMarkAt(ChatScreenKt.ChatScreen$lambda$21(state).getExchanges(), i, callMarks);
                    if (lTimeMarkAt != null) {
                        final long jLongValue = lTimeMarkAt.longValue();
                        LazyListScope.item$default(lazyListScope, ChatRowsKt.timeMarkKey(i), null, ComposableLambdaKt.composableLambdaInstance(-104032936, z6, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$1$3$1$2$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num2) {
                                invoke(lazyItemScope, composer, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope item, Composer composer, int i3) {
                                Intrinsics.checkNotNullParameter(item, "$this$item");
                                if ((i3 & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-104032936, i3, -1, "com.wangzan101.mika.chat.ui.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:442)");
                                }
                                ChatTimeMarkKt.TimeMarkLine(jLongValue, ChatRowsKt.timeMarkKey(i), composer, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), 2, null);
                    }
                    int i3 = i;
                    final Function0 function6 = function5;
                    ChatTurnKt.exchange(lazyListScope, i, exchange, ChatScreenKt.ChatScreen$lambda$21(state).getConversationId(), ChatScreenKt.ChatScreen$lambda$21(state).getTakeoverStage(), chatViewModel, z2, i == CollectionsKt.getLastIndex(ChatScreenKt.ChatScreen$lambda$21(state).getExchanges()) && ChatScreenKt.ChatScreen$lambda$21(state).getOperatingPhone() && !z3, function3, keptPage, str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.AnonymousClass26.AnonymousClass1.invoke$lambda$8$lambda$7$lambda$5$lambda$4(chatViewModel, context, exchange, check, ((Boolean) obj2).booleanValue());
                        }
                    }, ChatTurnKt.replyJoinsAbove(ChatScreenKt.ChatScreen$lambda$21(state).getExchanges(), i, callMarks), ChatTurnKt.replyJoinsAbove(ChatScreenKt.ChatScreen$lambda$21(state).getExchanges(), i2, callMarks));
                    if (num != null && num.intValue() == i3) {
                        z4 = true;
                        LazyListScope.item$default(lazyListScope, "ps" + i3, null, ComposableLambdaKt.composableLambdaInstance(-2102531032, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$1$3$1$2$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num2) {
                                invoke(lazyItemScope, composer, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope item, Composer composer, int i4) {
                                Intrinsics.checkNotNullParameter(item, "$this$item");
                                if ((i4 & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2102531032, i4, -1, "com.wangzan101.mika.chat.ui.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:455)");
                                }
                                PhoneSetupScreenKt.PhoneSetupLine(function6, composer, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), 2, null);
                    } else {
                        z4 = true;
                    }
                    z5 = z2;
                    LazyColumn = lazyListScope;
                    z6 = z4;
                    function5 = function6;
                    i = i2;
                }
                boolean z7 = z6;
                final Function0 function7 = function5;
                ChatCallLinesKt.callMarkRows(lazyListScope, callMarks.getTail(), str, z2);
                DeskNeedCardKt.deskNeedRows(lazyListScope, ChatScreenKt.ChatScreen$lambda$21(state).getDeskTasks(), str, z2, new ChatScreenKt$ChatScreen$26$1$3$1$3(chatViewModel), new ChatScreenKt$ChatScreen$26$1$3$1$4(chatViewModel), chatViewModel);
                if (num != null && num.intValue() == -1) {
                    LazyListScope.item$default(lazyListScope, "phone-setup", null, ComposableLambdaKt.composableLambdaInstance(845190987, z7, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$1$3$1$5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num2) {
                            invoke(lazyItemScope, composer, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope item, Composer composer, int i4) {
                            Intrinsics.checkNotNullParameter(item, "$this$item");
                            if ((i4 & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(845190987, i4, -1, "com.wangzan101.mika.chat.ui.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:459)");
                            }
                            PhoneSetupScreenKt.PhoneSetupLine(function7, composer, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 2, null);
                }
                List<Problem> blocked = ChatScreenKt.ChatScreen$lambda$21(state).getBlocked();
                if (blocked != null) {
                    LazyListScope.item$default(lazyListScope, "blocked", null, ComposableLambdaKt.composableLambdaInstance(-1981391898, z7, new ChatScreenKt$ChatScreen$26$1$3$1$6$1(blocked, chatViewModel, function4)), 2, null);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7$lambda$5$lambda$4(ChatViewModel chatViewModel, Context context, Exchange exchange, Prerequisites.Check check, boolean z) {
                String string = context.getString(z ? R.string.chat_resume_request : R.string.chat_restart_request, exchange.getGoal());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                chatViewModel.send(string, check);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$3$lambda$2(Animatable animatable) {
            return ((Number) animatable.getValue()).floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableIntState mutableIntState, IntSize intSize) {
            ChatScreenKt.ChatScreen$lambda$138(mutableIntState, IntSize.m6471getHeightimpl(intSize.getPackedValue()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$11$lambda$10(Animatable animatable) {
            return ((Number) animatable.getValue()).floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12(MutableIntState mutableIntState, IntSize intSize) {
            ChatScreenKt.ChatScreen$lambda$134(mutableIntState, IntSize.m6471getHeightimpl(intSize.getPackedValue()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$24$lambda$23(ChatViewModel chatViewModel, String str, Prerequisites.Check check) {
            chatViewModel.send(str, check);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$25(MutableState mutableState, QueuedFollowUp it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ChatScreenKt.ChatScreen$lambda$192(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$28$lambda$27(ChatViewModel chatViewModel, Context context, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            if (!chatViewModel.cancelQueued(id)) {
                Toast.makeText(context, context.getString(R.string.follow_up_already_started), 0).show();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$30(ChatViewModel chatViewModel, MutableIntState mutableIntState, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            if (chatViewModel.editQueued(id) != null) {
                ChatScreenKt.ChatScreen$lambda$130(mutableIntState, ChatScreenKt.ChatScreen$lambda$129(mutableIntState) + 1);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17(FocusManager focusManager, SoftwareKeyboardController softwareKeyboardController, MutableState mutableState) {
            FocusManager.clearFocus$default(focusManager, false, 1, null);
            if (softwareKeyboardController != null) {
                softwareKeyboardController.hide();
            }
            ChatScreenKt.ChatScreen$lambda$104(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$32(ChatViewModel chatViewModel, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            chatViewModel.input(HoldToTalk.INSTANCE.join(chatViewModel.getUi().getValue().getInput(), it));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$35$lambda$34(ChatViewModel chatViewModel, Prerequisites.Check check, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String strJoin = HoldToTalk.INSTANCE.join(chatViewModel.getUi().getValue().getInput(), it);
            chatViewModel.input(strJoin);
            chatViewModel.send(strJoin, check);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$36(MutableState mutableState, boolean z) {
            ChatScreenKt.ChatScreen$lambda$127(mutableState, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$39(int i, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, LazyListState lazyListState, Density density, boolean z, int i2, MutableState mutableState3) {
            if (i > 0) {
                Job jobChatScreen$lambda$155 = ChatScreenKt.ChatScreen$lambda$155(mutableState);
                if (jobChatScreen$lambda$155 != null) {
                    Job.DefaultImpls.cancel$default(jobChatScreen$lambda$155, (CancellationException) null, 1, (Object) null);
                }
                ChatScreenKt.ChatScreen$lambda$150(mutableState2, true);
                ChatScreenKt.ChatScreen$lambda$156(mutableState, BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatScreenKt$ChatScreen$26$22$1$1(lazyListState, density, z, i2, mutableState3, mutableState2, null), 3, null));
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$42$lambda$41(Animatable animatable) {
            return ((Number) animatable.getValue()).floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$44$lambda$43(MutableState mutableState) {
            ChatScreenKt.ChatScreen$lambda$104(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$46$lambda$45(ChatViewModel chatViewModel, State state, MutableState mutableState, List uris) {
            Intrinsics.checkNotNullParameter(uris, "uris");
            chatViewModel.attach(uris, ChatScreenKt.ChatScreen$lambda$21(state).getConversationId());
            ChatScreenKt.ChatScreen$lambda$104(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$49$lambda$48(Context context) {
            Toast.makeText(context, AttachCopy.INSTANCE.getFULL(), 0).show();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$51$lambda$50(ChatViewModel chatViewModel, MutableState mutableState, MutableState mutableState2) {
            ChatScreenKt.ChatScreen$lambda$104(mutableState, false);
            ChatScreenKt.ChatScreen$lambda$28(mutableState2, chatViewModel.libraryTargetConversation());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$53$lambda$52(Context context, ChatViewModel chatViewModel, MutableState mutableState, MutableIntState mutableIntState) {
            String clipboardText = ChatPlusSheetKt.readClipboardText(context);
            String str = clipboardText;
            if (str != null && !StringsKt.isBlank(str)) {
                ChatScreenKt.ChatScreen$lambda$104(mutableState, false);
                String input = chatViewModel.getUi().getValue().getInput();
                if (input.length() != 0) {
                    clipboardText = StringsKt.trimEnd((CharSequence) input).toString() + StringUtils.LF + clipboardText;
                }
                chatViewModel.input(clipboardText);
                ChatScreenKt.ChatScreen$lambda$130(mutableIntState, ChatScreenKt.ChatScreen$lambda$129(mutableIntState) + 1);
            } else {
                Toast.makeText(context, context.getString(R.string.plus_clipboard_empty), 0).show();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$55$lambda$54(Function1 function1, ChatViewModel chatViewModel, MutableState mutableState) {
            ChatScreenKt.ChatScreen$lambda$104(mutableState, false);
            function1.invoke(StringsKt.trim((CharSequence) chatViewModel.getUi().getValue().getInput()).toString());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$57$lambda$56(MutableState mutableState, MutableState mutableState2) {
            ChatScreenKt.ChatScreen$lambda$104(mutableState, false);
            ChatScreenKt.ChatScreen$lambda$90(mutableState2, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$59$lambda$58(MutableState mutableState, MutableState mutableState2) {
            ChatScreenKt.ChatScreen$lambda$104(mutableState, false);
            ChatScreenKt.ChatScreen$lambda$100(mutableState2, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$61$lambda$60(Function1 function1, MutableState mutableState, RecommendedTask it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ChatScreenKt.ChatScreen$lambda$104(mutableState, false);
            function1.invoke(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$63$lambda$62(Context context, ChatViewModel chatViewModel, MutableState mutableState, MutableIntState mutableIntState, PlusSkill skill) {
            Intrinsics.checkNotNullParameter(skill, "skill");
            ChatScreenKt.ChatScreen$lambda$104(mutableState, false);
            String string = context.getString(R.string.plus_skill_directive, skill.getDisplay());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            chatViewModel.input(string + chatViewModel.getUi().getValue().getInput());
            ChatScreenKt.ChatScreen$lambda$130(mutableIntState, ChatScreenKt.ChatScreen$lambda$129(mutableIntState) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$65$lambda$64(MutableState mutableState) {
            ChatScreenKt.ChatScreen$lambda$79(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$69$lambda$68(MutableState mutableState, State state, ChatViewModel chatViewModel, String call) {
            Intrinsics.checkNotNullParameter(call, "call");
            ChatScreenKt.ChatScreen$lambda$83(mutableState, false);
            String conversationId = ChatScreenKt.ChatScreen$lambda$21(state).getConversationId();
            if (conversationId != null) {
                chatViewModel.openConversationAt(conversationId, new ChatTarget.Call(call));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$71$lambda$70(MutableState mutableState) {
            ChatScreenKt.ChatScreen$lambda$83(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$76$lambda$75(Function1 function1, MutableState mutableState, DeskTaskItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ChatScreenKt.ChatScreen$lambda$87(mutableState, false);
            function1.invoke(it.getTaskId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$78$lambda$77(MutableState mutableState) {
            ChatScreenKt.ChatScreen$lambda$87(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$80$lambda$79(DeskTaskView deskTaskView, ChatViewModel chatViewModel, MutableState mutableState) {
            if (deskTaskView != null) {
                ChatScreenKt.ChatScreen$lambda$59(mutableState, deskTaskView.getTaskId());
            } else {
                chatViewModel.expandPip();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$82$lambda$81(DeskTaskView deskTaskView, ChatViewModel chatViewModel, MutableState mutableState) {
            if (deskTaskView != null) {
                ChatScreenKt.ChatScreen$lambda$59(mutableState, null);
            } else {
                chatViewModel.collapsePip();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$86$lambda$85(DeskTaskView deskTaskView, ChatViewModel chatViewModel, Context context, MutableState mutableState, MutableState mutableState2) {
            if (deskTaskView != null) {
                ChatScreenKt.ChatScreen$lambda$62(mutableState, SetsKt.plus((Set<? extends String>) ChatScreenKt.ChatScreen$lambda$61(mutableState), deskTaskView.getTaskId()));
                ChatScreenKt.ChatScreen$lambda$59(mutableState2, null);
            } else {
                chatViewModel.closePip();
            }
            Toast.makeText(context, context.getString(R.string.pip_closed_hint), 0).show();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$88$lambda$87(DeskTaskView deskTaskView, ChatViewModel chatViewModel, MutableState mutableState) {
            if (deskTaskView != null) {
                ChatScreenKt.ChatScreen$lambda$62(mutableState, SetsKt.minus((Set<? extends String>) ChatScreenKt.ChatScreen$lambda$61(mutableState), deskTaskView.getTaskId()));
            } else {
                chatViewModel.reopenPip();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$90$lambda$89(DeskTaskView deskTaskView, ChatViewModel chatViewModel) {
            if (deskTaskView != null) {
                chatViewModel.togglePipSoundIn(deskTaskView.getTaskId());
            } else {
                chatViewModel.togglePipSound();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$84$lambda$83(DeskTaskView deskTaskView, Function1 function1, Function1 function2, ChatViewModel chatViewModel, LazyListState lazyListState, Exchange exchange, Integer num, CoroutineScope coroutineScope, MutableState mutableState, State state, boolean z) {
            List<SharedFile> files;
            if (deskTaskView != null) {
                ChatScreenKt.ChatScreen$lambda$59(mutableState, null);
                if (!((Boolean) function1.invoke(deskTaskView.getTaskId())).booleanValue()) {
                    function2.invoke(deskTaskView.getTaskId());
                }
            } else {
                chatViewModel.attendPip();
                int totalItemsCount = lazyListState.getLayoutInfo().getTotalItemsCount();
                int i = 0;
                int i2 = (exchange == null || (files = exchange.getFiles()) == null || !(files.isEmpty() ^ true)) ? 0 : 1;
                int lastIndex = CollectionsKt.getLastIndex(ChatScreenKt.ChatScreen$lambda$21(state).getExchanges());
                if ((num != null && num.intValue() == lastIndex) || (num != null && num.intValue() == -1)) {
                    i = 1;
                }
                int i3 = (totalItemsCount - 1) - (i2 + i);
                if (i3 >= 0) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatScreenKt$ChatScreen$26$43$1$1(z, lazyListState, i3, null), 3, null);
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$99$lambda$96$lambda$93$lambda$92(ChatViewModel chatViewModel, QueuedFollowUp queuedFollowUp, MutableIntState mutableIntState) {
            if (chatViewModel.editQueued(queuedFollowUp.getId()) != null) {
                ChatScreenKt.ChatScreen$lambda$130(mutableIntState, ChatScreenKt.ChatScreen$lambda$129(mutableIntState) + 1);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$99$lambda$96$lambda$95$lambda$94(ChatViewModel chatViewModel, QueuedFollowUp queuedFollowUp, Context context) {
            if (!chatViewModel.cancelQueued(queuedFollowUp.getId())) {
                Toast.makeText(context, context.getString(R.string.follow_up_already_started), 0).show();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$99$lambda$98$lambda$97(MutableState mutableState) {
            ChatScreenKt.ChatScreen$lambda$192(mutableState, null);
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v92 ??, still in use, count: 1, list:
              (r0v92 ?? I:java.lang.Object) from 0x11cb: INVOKE (r58v0 ?? I:androidx.compose.runtime.Composer), (r0v92 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:1333)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        public final void invoke(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v92 ??, still in use, count: 1, list:
              (r0v92 ?? I:java.lang.Object) from 0x11cb: INVOKE (r58v0 ?? I:androidx.compose.runtime.Composer), (r0v92 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:1333)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r57v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$135$lambda$123$lambda$122(Animatable animatable) {
            return ((Number) animatable.getValue()).floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$102$lambda$101(final MessageTarget messageTarget, final MutableState mutableState, CoroutineScope coroutineScope, boolean z, Animatable animatable, MutableState mutableState2) {
            ChatScreenKt.ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState2, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt.AnonymousClass26.invoke$lambda$135$lambda$102$lambda$101$lambda$100(messageTarget, mutableState);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$102$lambda$101$lambda$100(MessageTarget messageTarget, MutableState mutableState) {
            ChatScreenKt.ChatScreen$lambda$107(mutableState, messageTarget.getText());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$105$lambda$104(final MessageTarget messageTarget, final State state, final MutableState mutableState, final MutableState mutableState2, CoroutineScope coroutineScope, boolean z, Animatable animatable, MutableState mutableState3) {
            ChatScreenKt.ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState3, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt.AnonymousClass26.invoke$lambda$135$lambda$105$lambda$104$lambda$103(messageTarget, state, mutableState, mutableState2);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$105$lambda$104$lambda$103(MessageTarget messageTarget, State state, MutableState mutableState, MutableState mutableState2) {
            String conversationId = ChatScreenKt.ChatScreen$lambda$21(state).getConversationId();
            Intrinsics.checkNotNull(conversationId);
            ChatScreenKt.ChatScreen$lambda$93(mutableState, new ChecklistSource(conversationId, messageTarget.getKey(), messageTarget.getText()));
            ChatScreenKt.ChatScreen$lambda$90(mutableState2, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$126$lambda$125(final Context context, final MessageTarget messageTarget, CoroutineScope coroutineScope, boolean z, Animatable animatable, MutableState mutableState) {
            ChatScreenKt.ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt.AnonymousClass26.invoke$lambda$135$lambda$126$lambda$125$lambda$124(context, messageTarget);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$126$lambda$125$lambda$124(Context context, MessageTarget messageTarget) {
            MessageMenuKt.copyMessage(context, messageTarget.getText());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$129$lambda$128(final ChatViewModel chatViewModel, final MessageTarget messageTarget, CoroutineScope coroutineScope, boolean z, Animatable animatable, MutableState mutableState) {
            ChatScreenKt.ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt.AnonymousClass26.invoke$lambda$135$lambda$129$lambda$128$lambda$127(chatViewModel, messageTarget);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$129$lambda$128$lambda$127(ChatViewModel chatViewModel, MessageTarget messageTarget) {
            chatViewModel.quote(messageTarget.getFrom(), messageTarget.getText());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$132$lambda$131(final MessageTarget messageTarget, final Context context, final MutableState mutableState, CoroutineScope coroutineScope, boolean z, Animatable animatable, MutableState mutableState2) {
            ChatScreenKt.ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState2, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$$ExternalSyntheticLambda47
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt.AnonymousClass26.invoke$lambda$135$lambda$132$lambda$131$lambda$130(messageTarget, context, mutableState);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$132$lambda$131$lambda$130(MessageTarget messageTarget, Context context, MutableState mutableState) {
            ChatScreenKt.ChatScreen$lambda$195(mutableState, messageTarget.getKey());
            Toast.makeText(context, context.getString(R.string.chat_select_hint), 0).show();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$134$lambda$133(CoroutineScope coroutineScope, boolean z, Animatable animatable, MutableState mutableState) {
            ChatScreenKt.ChatScreen$closeMenu$default(coroutineScope, z, animatable, mutableState, null, 16, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$109$lambda$108$lambda$107(final CoroutineScope coroutineScope, final ChatViewModel chatViewModel, final int i, final Context context, boolean z, Animatable animatable, MutableState mutableState) {
            ChatScreenKt.ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt.AnonymousClass26.invoke$lambda$135$lambda$109$lambda$108$lambda$107$lambda$106(coroutineScope, chatViewModel, i, context);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$109$lambda$108$lambda$107$lambda$106(CoroutineScope coroutineScope, ChatViewModel chatViewModel, int i, Context context) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatScreenKt$ChatScreen$26$48$3$1$1$1$1(chatViewModel, i, context, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$113$lambda$112$lambda$111(final CoroutineScope coroutineScope, final ChatViewModel chatViewModel, final int i, final Context context, final MutableState mutableState, boolean z, Animatable animatable, MutableState mutableState2) {
            ChatScreenKt.ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState2, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt.AnonymousClass26.invoke$lambda$135$lambda$113$lambda$112$lambda$111$lambda$110(coroutineScope, chatViewModel, i, context, mutableState);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$113$lambda$112$lambda$111$lambda$110(CoroutineScope coroutineScope, ChatViewModel chatViewModel, int i, Context context, MutableState mutableState) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatScreenKt$ChatScreen$26$48$4$1$1$1$1(chatViewModel, i, context, mutableState, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$117$lambda$116(final ChatViewModel chatViewModel, final SteerNote steerNote, final MutableIntState mutableIntState, CoroutineScope coroutineScope, boolean z, Animatable animatable, MutableState mutableState) {
            ChatScreenKt.ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt.AnonymousClass26.invoke$lambda$135$lambda$117$lambda$116$lambda$115(chatViewModel, steerNote, mutableIntState);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$117$lambda$116$lambda$115(ChatViewModel chatViewModel, SteerNote steerNote, MutableIntState mutableIntState) {
            if (chatViewModel.editSteer(steerNote.getId()) != null) {
                ChatScreenKt.ChatScreen$lambda$130(mutableIntState, ChatScreenKt.ChatScreen$lambda$129(mutableIntState) + 1);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$121$lambda$120$lambda$119(final ChatViewModel chatViewModel, final SteerNote steerNote, CoroutineScope coroutineScope, boolean z, Animatable animatable, MutableState mutableState) {
            ChatScreenKt.ChatScreen$closeMenu(coroutineScope, z, animatable, mutableState, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt.AnonymousClass26.invoke$lambda$135$lambda$121$lambda$120$lambda$119$lambda$118(chatViewModel, steerNote);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$135$lambda$121$lambda$120$lambda$119$lambda$118(ChatViewModel chatViewModel, SteerNote steerNote) {
            chatViewModel.withdrawSteer(steerNote.getId());
            return Unit.INSTANCE;
        }

        private static final Map<String, String> invoke$lambda$74(State<? extends Map<String, String>> state) {
            return state.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$206$lambda$205$lambda$204(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$208$lambda$207(MutableState mutableState, MutableState mutableState2) {
        ChatScreen$lambda$90(mutableState, false);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$211$lambda$210$lambda$209(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$213$lambda$212(MutableState mutableState) {
        ChatScreen$lambda$100(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$217$lambda$216$lambda$215$lambda$214(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$222$lambda$219$lambda$218(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$222$lambda$221$lambda$220(Function1 function1, MutableState mutableState, String filled) {
        Intrinsics.checkNotNullParameter(filled, "filled");
        mutableState.setValue(null);
        function1.invoke(filled);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$225$lambda$224$lambda$223(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$38, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass38 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ChatViewModel $vm;

        AnonymousClass38(ChatViewModel chatViewModel, Context context) {
            this.$vm = chatViewModel;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2039234281, i, -1, "com.wangzan101.mika.chat.ui.ChatScreen.<anonymous> (ChatScreen.kt:886)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$vm) | composer.changedInstance(this.$context);
            final ChatViewModel chatViewModel = this.$vm;
            final Context context = this.$context;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$38$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.AnonymousClass38.invoke$lambda$1$lambda$0(chatViewModel, context);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "confirm-replace-shared-draft"), false, null, null, null, null, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.m7403getLambda$1376702196$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ChatViewModel chatViewModel, Context context) {
            if (!chatViewModel.confirmPendingSharedDraft()) {
                Toast.makeText(context, R.string.share_draft_failed, 0).show();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean nearTail(LazyListState lazyListState, int i) {
        Object next;
        LazyListLayoutInfo layoutInfo = lazyListState.getLayoutInfo();
        int totalItemsCount = layoutInfo.getTotalItemsCount() - 1;
        Iterator<T> it = layoutInfo.getVisibleItemsInfo().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((LazyListItemInfo) next).getIndex() != totalItemsCount);
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) next;
        return lazyListItemInfo != null && (lazyListItemInfo.getOffset() + lazyListItemInfo.getSize()) - layoutInfo.getViewportEndOffset() <= i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<RecommendedTask> ChatScreen$lambda$20(State<? extends List<RecommendedTask>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatUi ChatScreen$lambda$21(State<ChatUi> state) {
        return state.getValue();
    }

    private static final List<Project> ChatScreen$lambda$22(State<? extends List<Project>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$28(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final ChatJump ChatScreen$lambda$34(State<ChatJump> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ConversationCall> ChatScreen$lambda$36(State<? extends List<ConversationCall>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> ChatScreen$lambda$38(State<? extends List<String>> state) {
        return state.getValue();
    }

    private static final KeptPage ChatScreen$lambda$39(State<KeptPage> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap ChatScreen$lambda$41(State<Bitmap> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$42(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PipInput ChatScreen$lambda$43(State<? extends PipInput> state) {
        return state.getValue();
    }

    private static final Set<String> ChatScreen$lambda$52(State<? extends Set<String>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$59(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$62(MutableState<Set<String>> mutableState, Set<String> set) {
        mutableState.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$75(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$93(MutableState<ChecklistSource> mutableState, ChecklistSource checklistSource) {
        mutableState.setValue(checklistSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$96(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$107(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$130(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$134(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$138(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$156(MutableState<Job> mutableState, Job job) {
        mutableState.setValue(job);
    }

    private static final boolean ChatScreen$lambda$171(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$192(MutableState<QueuedFollowUp> mutableState, QueuedFollowUp queuedFollowUp) {
        mutableState.setValue(queuedFollowUp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$195(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
