package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CommandSteer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u000eR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/CommandSteer;", "", "<init>", "()V", "refuses", "", "purpose", "Lcom/wangzan101/mika/core/cap/phone/CommandSteer$Purpose;", "steered", "INPUT", "Lkotlin/text/Regex;", "LAUNCH", "GESTURES", "", "", "SHARE", "STREAM", "command", "Purpose", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommandSteer {
    private static final String STREAM = "android.intent.extra.STREAM";
    public static final CommandSteer INSTANCE = new CommandSteer();
    private static final Regex INPUT = new Regex("(?:^|[;&|(\\s])input\\s+(?:(?:touchscreen|touchpad|keyboard|mouse|stylus|trackball|dpad|gamepad|joystick|rotaryencoder|touchnavigation)\\s+)?(?:-d\\s+\\S+\\s+)?([a-z]+)");
    private static final Regex LAUNCH = new Regex("(?:^|[;&|(\\s])(?:am\\s+(?:start|start-activity)\\b|cmd\\s+activity\\s+start(?:-activity)?\\b|monkey\\s+(?:.*\\s)?-p\\s)");
    private static final Set<String> GESTURES = SetsKt.setOf((Object[]) new String[]{"tap", "swipe", "draganddrop", "motionevent", "press", "roll"});
    private static final Regex SHARE = new Regex("(?:android\\.intent\\.action\\.SEND|-a\\s+[\"']?SEND)(?![A-Za-z_])");

    /* JADX INFO: compiled from: CommandSteer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/CommandSteer$Purpose;", "", "feedbackKey", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getFeedbackKey", "()Ljava/lang/String;", "Gesture", "Type", "Key", "Launch", "Share", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Purpose {
        Gesture("system_command.use_tap"),
        Type("system_command.use_type"),
        Key("system_command.use_key"),
        Launch("system_command.use_launch"),
        Share("system_command.use_share");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String feedbackKey;

        public static EnumEntries<Purpose> getEntries() {
            return $ENTRIES;
        }

        Purpose(String str) {
            this.feedbackKey = str;
        }

        public final String getFeedbackKey() {
            return this.feedbackKey;
        }
    }

    private CommandSteer() {
    }

    public final boolean refuses(Purpose purpose, boolean steered) {
        return purpose == Purpose.Share || !(purpose == null || purpose == Purpose.Type || !steered);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String purpose$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    public final Purpose purpose(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        String str = command;
        Set set = SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(INPUT, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.cap.phone.CommandSteer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CommandSteer.purpose$lambda$0((MatchResult) obj);
            }
        }));
        boolean zContainsMatchIn = LAUNCH.containsMatchIn(str);
        if (zContainsMatchIn && SHARE.containsMatchIn(str) && !StringsKt.contains$default((CharSequence) str, (CharSequence) STREAM, false, 2, (Object) null)) {
            return Purpose.Share;
        }
        if (set.contains("text")) {
            return Purpose.Type;
        }
        Set<String> set2 = set;
        boolean z = set2 instanceof Collection;
        if (!z || !set2.isEmpty()) {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (GESTURES.contains((String) it.next())) {
                    return Purpose.Gesture;
                }
            }
        }
        if (!z || !set2.isEmpty()) {
            for (String str2 : set2) {
                if (Intrinsics.areEqual(str2, "keyevent") || Intrinsics.areEqual(str2, "keycombination")) {
                    return Purpose.Key;
                }
            }
        }
        if (zContainsMatchIn) {
            return Purpose.Launch;
        }
        return null;
    }
}
