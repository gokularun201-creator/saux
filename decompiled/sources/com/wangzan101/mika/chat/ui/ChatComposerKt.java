package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.input.TextFieldValue;
import com.wangzan101.mika.cap.sandbox.AttachmentFailureReason;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.task.QueuedFollowUp;
import com.wangzan101.mika.ui.components.GlassBackdrop;
import com.wangzan101.mika.voice.VoiceSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatComposer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a¯\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010$\u001a\u00020\u001e2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010'\u001a\u00020\u000b2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\u0014\b\u0002\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010/\u001a\u00020\u000b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002020\u00102\u0014\b\u0002\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u00105¨\u00066²\u0006\n\u00107\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u008e\u0002"}, d2 = {"Composer", "", "modifier", "Landroidx/compose/ui/Modifier;", "text", "", "onText", "Lkotlin/Function1;", "mode", "Lcom/wangzan101/mika/chat/ui/ComposerMode;", "hasHistory", "", "onSend", "Lkotlin/Function0;", "onStop", "queued", "", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "onQueueActions", "onCancelQueued", "onEditQueued", "onStartQueued", "onPlus", "attachBlocked", "attachments", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "importing", "rejected", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "overLimit", "", "onRemove", "onDismissRejected", "quote", "Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;", "onRemoveQuote", "editRequest", "backdrop", "Lcom/wangzan101/mika/ui/components/GlassBackdrop;", "reduceMotion", "voice", "Lcom/wangzan101/mika/voice/VoiceSource;", "onVoiceText", "onVoiceSend", "onPickSpeech", "steerTarget", "onVoiceHolding", "sendFromIme", "draftKey", "deskTasks", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "onStopTask", "onTaskDetail", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/chat/ui/ComposerMode;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLjava/util/List;ZLjava/util/List;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;Lkotlin/jvm/functions/Function0;ILcom/wangzan101/mika/ui/components/GlassBackdrop;ZLcom/wangzan101/mika/voice/VoiceSource;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;IIIIII)V", "app_release", "fieldFocused", "fieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatComposerKt {

    /* JADX INFO: compiled from: ChatComposer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentFailureReason.values().length];
            try {
                iArr[AttachmentFailureReason.TOO_LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentFailureReason.LOW_DEVICE_SPACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AttachmentFailureReason.WORKSPACE_LIMIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AttachmentFailureReason.IO_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$48(Modifier modifier, String str, Function1 function1, ComposerMode composerMode, boolean z, Function0 function0, Function0 function2, List list, Function1 function3, Function1 function4, Function1 function5, Function0 function6, Function0 function7, boolean z2, List list2, boolean z3, List list3, int i, Function1 function8, Function0 function9, QuoteMessage.Quote quote, Function0 function10, int i2, GlassBackdrop glassBackdrop, boolean z4, VoiceSource voiceSource, Function1 function11, Function1 function12, Function0 function13, String str2, Function1 function14, boolean z5, String str3, List list4, Function1 function15, Function1 function16, int i3, int i4, int i5, int i6, int i7, int i8, Composer composer, int i9) {
        Composer(modifier, str, function1, composerMode, z, function0, function2, list, function3, function4, function5, function6, function7, z2, list2, z3, list3, i, function8, function9, quote, function10, i2, glassBackdrop, z4, voiceSource, function11, function12, function13, str2, function14, z5, str3, list4, function15, function16, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), RecomposeScopeImplKt.updateChangedFlags(i5), RecomposeScopeImplKt.updateChangedFlags(i6), i7, i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$1$lambda$0(QueuedFollowUp it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$5$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$9$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$15$lambda$14(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$19$lambda$18(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$21$lambda$20(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$23$lambda$22(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:152:0x01da  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:163:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:165:0x0204  */
    /* JADX WARN: Code duplicated, block: B:166:0x0207  */
    /* JADX WARN: Code duplicated, block: B:170:0x0211  */
    /* JADX WARN: Code duplicated, block: B:171:0x0216  */
    /* JADX WARN: Code duplicated, block: B:173:0x021c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0222  */
    /* JADX WARN: Code duplicated, block: B:176:0x0225  */
    /* JADX WARN: Code duplicated, block: B:180:0x022f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0234  */
    /* JADX WARN: Code duplicated, block: B:183:0x023a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0240  */
    /* JADX WARN: Code duplicated, block: B:186:0x0243  */
    /* JADX WARN: Code duplicated, block: B:190:0x024d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0252  */
    /* JADX WARN: Code duplicated, block: B:193:0x0258  */
    /* JADX WARN: Code duplicated, block: B:195:0x025e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0261  */
    /* JADX WARN: Code duplicated, block: B:200:0x026b  */
    /* JADX WARN: Code duplicated, block: B:201:0x0270  */
    /* JADX WARN: Code duplicated, block: B:203:0x0276  */
    /* JADX WARN: Code duplicated, block: B:205:0x027c  */
    /* JADX WARN: Code duplicated, block: B:206:0x027f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0289  */
    /* JADX WARN: Code duplicated, block: B:211:0x028e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0294  */
    /* JADX WARN: Code duplicated, block: B:215:0x029a  */
    /* JADX WARN: Code duplicated, block: B:216:0x029d  */
    /* JADX WARN: Code duplicated, block: B:218:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:221:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:222:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:224:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:226:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:227:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:231:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:232:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:234:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:236:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:237:0x02da  */
    /* JADX WARN: Code duplicated, block: B:242:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:243:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:245:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:247:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:248:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:253:0x0306  */
    /* JADX WARN: Code duplicated, block: B:254:0x0309  */
    /* JADX WARN: Code duplicated, block: B:256:0x030d  */
    /* JADX WARN: Code duplicated, block: B:258:0x0315  */
    /* JADX WARN: Code duplicated, block: B:259:0x0318  */
    /* JADX WARN: Code duplicated, block: B:264:0x0325  */
    /* JADX WARN: Code duplicated, block: B:265:0x0328  */
    /* JADX WARN: Code duplicated, block: B:267:0x032c  */
    /* JADX WARN: Code duplicated, block: B:269:0x0332  */
    /* JADX WARN: Code duplicated, block: B:270:0x0337  */
    /* JADX WARN: Code duplicated, block: B:272:0x033d  */
    /* JADX WARN: Code duplicated, block: B:273:0x0340  */
    /* JADX WARN: Code duplicated, block: B:277:0x034a  */
    /* JADX WARN: Code duplicated, block: B:278:0x034f  */
    /* JADX WARN: Code duplicated, block: B:280:0x0355  */
    /* JADX WARN: Code duplicated, block: B:282:0x035b  */
    /* JADX WARN: Code duplicated, block: B:283:0x035e  */
    /* JADX WARN: Code duplicated, block: B:287:0x0368  */
    /* JADX WARN: Code duplicated, block: B:288:0x036d  */
    /* JADX WARN: Code duplicated, block: B:290:0x0373  */
    /* JADX WARN: Code duplicated, block: B:292:0x0379  */
    /* JADX WARN: Code duplicated, block: B:293:0x037c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0386  */
    /* JADX WARN: Code duplicated, block: B:298:0x038b  */
    /* JADX WARN: Code duplicated, block: B:300:0x0391  */
    /* JADX WARN: Code duplicated, block: B:302:0x0397  */
    /* JADX WARN: Code duplicated, block: B:303:0x039a  */
    /* JADX WARN: Code duplicated, block: B:307:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:308:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:310:0x03af  */
    /* JADX WARN: Code duplicated, block: B:312:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:313:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:317:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:318:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:320:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:322:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:323:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:325:0x03db  */
    /* JADX WARN: Code duplicated, block: B:328:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:329:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:331:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:334:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:338:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:339:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:341:0x0402  */
    /* JADX WARN: Code duplicated, block: B:343:0x040a  */
    /* JADX WARN: Code duplicated, block: B:348:0x0415  */
    /* JADX WARN: Code duplicated, block: B:349:0x0418  */
    /* JADX WARN: Code duplicated, block: B:351:0x041c  */
    /* JADX WARN: Code duplicated, block: B:353:0x0424  */
    /* JADX WARN: Code duplicated, block: B:358:0x042f  */
    /* JADX WARN: Code duplicated, block: B:359:0x0432  */
    /* JADX WARN: Code duplicated, block: B:361:0x0436  */
    /* JADX WARN: Code duplicated, block: B:363:0x043e  */
    /* JADX WARN: Code duplicated, block: B:364:0x0441  */
    /* JADX WARN: Code duplicated, block: B:369:0x044c  */
    /* JADX WARN: Code duplicated, block: B:370:0x0451  */
    /* JADX WARN: Code duplicated, block: B:372:0x0457  */
    /* JADX WARN: Code duplicated, block: B:374:0x045d  */
    /* JADX WARN: Code duplicated, block: B:375:0x0460  */
    /* JADX WARN: Code duplicated, block: B:379:0x046e  */
    /* JADX WARN: Code duplicated, block: B:389:0x04d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:390:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:391:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:394:0x04df  */
    /* JADX WARN: Code duplicated, block: B:396:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:398:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:400:0x0500  */
    /* JADX WARN: Code duplicated, block: B:402:0x050f  */
    /* JADX WARN: Code duplicated, block: B:404:0x051d  */
    /* JADX WARN: Code duplicated, block: B:406:0x0521  */
    /* JADX WARN: Code duplicated, block: B:408:0x0530  */
    /* JADX WARN: Code duplicated, block: B:410:0x053e  */
    /* JADX WARN: Code duplicated, block: B:412:0x0542  */
    /* JADX WARN: Code duplicated, block: B:414:0x0551  */
    /* JADX WARN: Code duplicated, block: B:416:0x055f  */
    /* JADX WARN: Code duplicated, block: B:418:0x0563  */
    /* JADX WARN: Code duplicated, block: B:419:0x0565  */
    /* JADX WARN: Code duplicated, block: B:421:0x0569  */
    /* JADX WARN: Code duplicated, block: B:422:0x056b  */
    /* JADX WARN: Code duplicated, block: B:424:0x056f  */
    /* JADX WARN: Code duplicated, block: B:425:0x0574  */
    /* JADX WARN: Code duplicated, block: B:427:0x0578  */
    /* JADX WARN: Code duplicated, block: B:428:0x057b  */
    /* JADX WARN: Code duplicated, block: B:430:0x057f  */
    /* JADX WARN: Code duplicated, block: B:431:0x0584  */
    /* JADX WARN: Code duplicated, block: B:433:0x0588  */
    /* JADX WARN: Code duplicated, block: B:434:0x058b  */
    /* JADX WARN: Code duplicated, block: B:436:0x058f  */
    /* JADX WARN: Code duplicated, block: B:438:0x059e  */
    /* JADX WARN: Code duplicated, block: B:440:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:442:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:444:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:446:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:448:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:449:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:451:0x05db  */
    /* JADX WARN: Code duplicated, block: B:453:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:455:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:457:0x0604  */
    /* JADX WARN: Code duplicated, block: B:458:0x0606  */
    /* JADX WARN: Code duplicated, block: B:460:0x060a  */
    /* JADX WARN: Code duplicated, block: B:461:0x060d  */
    /* JADX WARN: Code duplicated, block: B:463:0x0611  */
    /* JADX WARN: Code duplicated, block: B:464:0x0614  */
    /* JADX WARN: Code duplicated, block: B:466:0x0618  */
    /* JADX WARN: Code duplicated, block: B:467:0x061b  */
    /* JADX WARN: Code duplicated, block: B:470:0x0621  */
    /* JADX WARN: Code duplicated, block: B:472:0x0635  */
    /* JADX WARN: Code duplicated, block: B:474:0x0643  */
    /* JADX WARN: Code duplicated, block: B:476:0x0649  */
    /* JADX WARN: Code duplicated, block: B:477:0x064b  */
    /* JADX WARN: Code duplicated, block: B:479:0x064f  */
    /* JADX WARN: Code duplicated, block: B:481:0x0665  */
    /* JADX WARN: Code duplicated, block: B:483:0x0674  */
    /* JADX WARN: Code duplicated, block: B:485:0x067c  */
    /* JADX WARN: Code duplicated, block: B:486:0x067e  */
    /* JADX WARN: Code duplicated, block: B:489:0x0684  */
    /* JADX WARN: Code duplicated, block: B:491:0x0698  */
    /* JADX WARN: Code duplicated, block: B:493:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:495:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:496:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:498:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:499:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:501:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:502:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:504:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:506:0x06db  */
    /* JADX WARN: Code duplicated, block: B:508:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:510:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:512:0x0706  */
    /* JADX WARN: Code duplicated, block: B:514:0x0715  */
    /* JADX WARN: Code duplicated, block: B:517:0x071f  */
    /* JADX WARN: Code duplicated, block: B:518:0x072a  */
    /* JADX WARN: Code duplicated, block: B:521:0x0747  */
    /* JADX WARN: Code duplicated, block: B:522:0x0758  */
    /* JADX WARN: Code duplicated, block: B:525:0x0772  */
    /* JADX WARN: Code duplicated, block: B:529:0x077f  */
    /* JADX WARN: Code duplicated, block: B:532:0x080c  */
    /* JADX WARN: Code duplicated, block: B:533:0x080e  */
    /* JADX WARN: Code duplicated, block: B:536:0x082a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:539:0x082f  */
    /* JADX WARN: Code duplicated, block: B:542:0x088c  */
    /* JADX WARN: Code duplicated, block: B:545:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:546:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:548:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:550:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:554:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:556:0x0901  */
    /* JADX WARN: Code duplicated, block: B:557:0x0903  */
    /* JADX WARN: Code duplicated, block: B:561:0x0919  */
    /* JADX WARN: Code duplicated, block: B:562:0x091b  */
    /* JADX WARN: Code duplicated, block: B:565:0x0927  */
    /* JADX WARN: Code duplicated, block: B:567:0x092f  */
    /* JADX WARN: Code duplicated, block: B:570:0x0954  */
    /* JADX WARN: Code duplicated, block: B:571:0x0956  */
    /* JADX WARN: Code duplicated, block: B:574:0x0962  */
    /* JADX WARN: Code duplicated, block: B:576:0x096a  */
    /* JADX WARN: Code duplicated, block: B:579:0x0986  */
    /* JADX WARN: Code duplicated, block: B:583:0x0990  */
    /* JADX WARN: Code duplicated, block: B:585:0x0993  */
    /* JADX WARN: Code duplicated, block: B:586:0x0995  */
    /* JADX WARN: Code duplicated, block: B:589:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:591:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:594:0x0a03  */
    /* JADX WARN: Code duplicated, block: B:597:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:598:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:601:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:604:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:605:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:608:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:610:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:613:0x0b99  */
    /* JADX WARN: Code duplicated, block: B:616:0x0ba5  */
    /* JADX WARN: Code duplicated, block: B:617:0x0ba9  */
    /* JADX WARN: Code duplicated, block: B:620:0x0bce  */
    /* JADX WARN: Code duplicated, block: B:622:0x0bdc  */
    /* JADX WARN: Code duplicated, block: B:625:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:626:0x0c30  */
    /* JADX WARN: Code duplicated, block: B:630:0x0c6b  */
    /* JADX WARN: Code duplicated, block: B:633:0x0cb5  */
    /* JADX WARN: Code duplicated, block: B:636:0x0cff  */
    /* JADX WARN: Code duplicated, block: B:641:0x0d10  */
    /* JADX WARN: Code duplicated, block: B:643:0x0d85  */
    /* JADX WARN: Code duplicated, block: B:646:0x0d91  */
    /* JADX WARN: Code duplicated, block: B:647:0x0d95  */
    /* JADX WARN: Code duplicated, block: B:650:0x0dba  */
    /* JADX WARN: Code duplicated, block: B:652:0x0dc8  */
    /* JADX WARN: Code duplicated, block: B:655:0x0df3  */
    /* JADX WARN: Code duplicated, block: B:658:0x0e54 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:661:0x0e5b  */
    /* JADX WARN: Code duplicated, block: B:663:0x0e82  */
    /* JADX WARN: Code duplicated, block: B:665:0x0e8a  */
    /* JADX WARN: Code duplicated, block: B:668:0x0eae  */
    /* JADX WARN: Code duplicated, block: B:669:0x0eb1  */
    /* JADX WARN: Code duplicated, block: B:672:0x0eba  */
    /* JADX WARN: Code duplicated, block: B:673:0x0ebd  */
    /* JADX WARN: Code duplicated, block: B:676:0x0ed6  */
    /* JADX WARN: Code duplicated, block: B:678:0x0eeb  */
    /* JADX WARN: Code duplicated, block: B:680:0x0eee  */
    /* JADX WARN: Code duplicated, block: B:682:0x0ef1  */
    /* JADX WARN: Code duplicated, block: B:684:0x0ef4  */
    /* JADX WARN: Code duplicated, block: B:687:0x0f1c  */
    /* JADX WARN: Code duplicated, block: B:688:0x0f36  */
    /* JADX WARN: Code duplicated, block: B:689:0x0f50  */
    /* JADX WARN: Code duplicated, block: B:694:0x0f76  */
    /* JADX WARN: Code duplicated, block: B:695:0x0f9d  */
    /* JADX WARN: Code duplicated, block: B:698:0x0fae  */
    /* JADX WARN: Code duplicated, block: B:699:0x0fb0  */
    /* JADX WARN: Code duplicated, block: B:702:0x0fb4  */
    /* JADX WARN: Code duplicated, block: B:704:0x0fb7  */
    /* JADX WARN: Code duplicated, block: B:705:0x0fc4  */
    /* JADX WARN: Code duplicated, block: B:708:0x103a  */
    /* JADX WARN: Code duplicated, block: B:711:0x1046  */
    /* JADX WARN: Code duplicated, block: B:712:0x104a  */
    /* JADX WARN: Code duplicated, block: B:715:0x106f  */
    /* JADX WARN: Code duplicated, block: B:717:0x107d  */
    /* JADX WARN: Code duplicated, block: B:722:0x1137  */
    /* JADX WARN: Code duplicated, block: B:723:0x1139  */
    /* JADX WARN: Code duplicated, block: B:725:0x113f  */
    /* JADX WARN: Code duplicated, block: B:729:0x1148  */
    /* JADX WARN: Code duplicated, block: B:731:0x114b  */
    /* JADX WARN: Code duplicated, block: B:732:0x1160  */
    /* JADX WARN: Code duplicated, block: B:736:0x11d0  */
    /* JADX WARN: Code duplicated, block: B:739:0x11dc  */
    /* JADX WARN: Code duplicated, block: B:740:0x11e0  */
    /* JADX WARN: Code duplicated, block: B:743:0x1205  */
    /* JADX WARN: Code duplicated, block: B:745:0x1213  */
    /* JADX WARN: Code duplicated, block: B:748:0x12a5  */
    /* JADX WARN: Code duplicated, block: B:751:0x12dd  */
    /* JADX WARN: Code duplicated, block: B:752:0x12e7  */
    /* JADX WARN: Code duplicated, block: B:755:0x1310  */
    /* JADX WARN: Code duplicated, block: B:759:0x134d  */
    /* JADX WARN: Code duplicated, block: B:762:0x0f0d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:767:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:585:0x0993
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final void Composer(final androidx.compose.ui.Modifier r59, final java.lang.String r60, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r61, final com.wangzan101.mika.chat.ui.ComposerMode r62, final boolean r63, final kotlin.jvm.functions.Function0<kotlin.Unit> r64, final kotlin.jvm.functions.Function0<kotlin.Unit> r65, java.util.List<com.wangzan101.mika.task.QueuedFollowUp> r66, kotlin.jvm.functions.Function1<? super com.wangzan101.mika.task.QueuedFollowUp, kotlin.Unit> r67, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r68, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r69, kotlin.jvm.functions.Function0<kotlin.Unit> r70, kotlin.jvm.functions.Function0<kotlin.Unit> r71, boolean r72, java.util.List<com.wangzan101.mika.chat.ui.PendingAttachment> r73, boolean r74, java.util.List<com.wangzan101.mika.cap.sandbox.AttachmentFailure> r75, int r76, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r77, kotlin.jvm.functions.Function0<kotlin.Unit> r78, com.wangzan101.mika.core.agent.QuoteMessage.Quote r79, kotlin.jvm.functions.Function0<kotlin.Unit> r80, int r81, com.wangzan101.mika.ui.components.GlassBackdrop r82, boolean r83, com.wangzan101.mika.voice.VoiceSource r84, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r85, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r86, kotlin.jvm.functions.Function0<kotlin.Unit> r87, java.lang.String r88, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r89, boolean r90, java.lang.String r91, java.util.List<com.wangzan101.mika.core.frontdesk.DeskTaskView> r92, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r93, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r94, androidx.compose.runtime.Composer r95, final int r96, final int r97, final int r98, final int r99, final int r100, final int r101) {
        /*
            Method dump skipped, instruction units count: 4994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.ChatComposerKt.Composer(androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function1, com.wangzan101.mika.chat.ui.ComposerMode, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, java.util.List, boolean, java.util.List, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, com.wangzan101.mika.core.agent.QuoteMessage$Quote, kotlin.jvm.functions.Function0, int, com.wangzan101.mika.ui.components.GlassBackdrop, boolean, com.wangzan101.mika.voice.VoiceSource, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, boolean, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Composer$lambda$25(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Composer$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composer$lambda$31$lambda$30$lambda$29(Function1 function1, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        function1.invoke(text);
        return Unit.INSTANCE;
    }

    private static final TextFieldValue Composer$lambda$36(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }
}
