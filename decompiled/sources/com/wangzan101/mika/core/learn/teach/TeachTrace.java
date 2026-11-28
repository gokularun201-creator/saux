package com.wangzan101.mika.core.learn.teach;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.memory.SensitiveFilter;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J*\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\nJ\"\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\nH\u0002J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0002¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachTrace;", "", "<init>", "()V", "reduce", "Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "session", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/core/learn/teach/TeachObservation;", "ownPackage", "", "remove", "id", "", "redactStored", "annotate", "Lcom/wangzan101/mika/core/learn/teach/TeachEdit;", "correction", "explanation", "build", "Lcom/wangzan101/mika/core/learn/teach/TeachStep;", "pkg", "merge", "", "last", HelperHandoff.KEY_NEXT, "atMs", "", "sameField", "a", "b", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachTrace {
    public static final TeachTrace INSTANCE = new TeachTrace();

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TeachEventKind.values().length];
            try {
                iArr[TeachEventKind.Click.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TeachEventKind.LongClick.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TeachEventKind.Text.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TeachEventKind.Scroll.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TeachEventKind.Window.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TeachKind.values().length];
            try {
                iArr2[TeachKind.Type.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TeachKind.Window.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TeachKind.Click.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TeachKind.LongClick.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TeachKind.Scroll.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private TeachTrace() {
    }

    public final TeachSession reduce(TeachSession session, TeachObservation event, String ownPackage) {
        String packageName;
        String string;
        TeachObservation teachObservationCopy;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(ownPackage, "ownPackage");
        if (session.getPhase().collects() && event.getDisplayId() == 0 && (packageName = event.getPackageName()) != null && (string = StringsKt.trim((CharSequence) packageName).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null || Intrinsics.areEqual(string, ownPackage)) {
                return session;
            }
            if (event.getPassword()) {
                teachObservationCopy = event.copy((775 & 1) != 0 ? event.atMs : 0L, (775 & 2) != 0 ? event.kind : null, (775 & 4) != 0 ? event.packageName : null, (775 & 8) != 0 ? event.className : null, (775 & 16) != 0 ? event.title : null, (775 & 32) != 0 ? event.text : null, (775 & 64) != 0 ? event.description : null, (775 & 128) != 0 ? event.viewId : null, (775 & 256) != 0 ? event.password : false, (775 & 512) != 0 ? event.displayId : 0);
            } else {
                teachObservationCopy = event;
            }
            TeachStep teachStepBuild = build(session, teachObservationCopy, string);
            if (teachStepBuild == null) {
                return session;
            }
            TeachStep teachStep = (TeachStep) CollectionsKt.lastOrNull((List) session.getSteps());
            if (teachStep == null || !merge(teachStep, teachStepBuild, event.getAtMs())) {
                return session.getSteps().size() >= 24 ? session.copy((507 & 1) != 0 ? session.id : null, (507 & 2) != 0 ? session.goal : null, (507 & 4) != 0 ? session.phase : null, (507 & 8) != 0 ? session.steps : null, (507 & 16) != 0 ? session.truncated : true, (507 & 32) != 0 ? session.draftId : null, (507 & 64) != 0 ? session.updatedAt : event.getAtMs(), (507 & 128) != 0 ? session.acceptedName : null, (507 & 256) != 0 ? session.byModel : null) : session.copy((507 & 1) != 0 ? session.id : null, (507 & 2) != 0 ? session.goal : null, (507 & 4) != 0 ? session.phase : null, (507 & 8) != 0 ? session.steps : CollectionsKt.plus((Collection<? extends TeachStep>) session.getSteps(), teachStepBuild), (507 & 16) != 0 ? session.truncated : false, (507 & 32) != 0 ? session.draftId : null, (507 & 64) != 0 ? session.updatedAt : event.getAtMs(), (507 & 128) != 0 ? session.acceptedName : null, (507 & 256) != 0 ? session.byModel : null);
            }
            long atMs = event.getAtMs();
            String nodeName = teachStep.getNodeName();
            if (nodeName == null) {
                nodeName = teachStepBuild.getNodeName();
            }
            String str = nodeName;
            String viewId = teachStep.getViewId();
            if (viewId == null) {
                viewId = teachStepBuild.getViewId();
            }
            String str2 = viewId;
            String window = teachStep.getWindow();
            if (window == null) {
                window = teachStepBuild.getWindow();
            }
            return session.copy((507 & 1) != 0 ? session.id : null, (507 & 2) != 0 ? session.goal : null, (507 & 4) != 0 ? session.phase : null, (507 & 8) != 0 ? session.steps : CollectionsKt.plus((Collection<? extends TeachStep>) CollectionsKt.dropLast(session.getSteps(), 1), teachStep.copy((1023 & 1) != 0 ? teachStep.id : 0, (1023 & 2) != 0 ? teachStep.atMs : atMs, (1023 & 4) != 0 ? teachStep.packageName : null, (1023 & 8) != 0 ? teachStep.window : window, (1023 & 16) != 0 ? teachStep.kind : null, (1023 & 32) != 0 ? teachStep.nodeName : str, (1023 & 64) != 0 ? teachStep.viewId : str2, (1023 & 128) != 0 ? teachStep.insufficient : (teachStep.getNodeName() == null && teachStep.getViewId() == null) ? teachStepBuild.getInsufficient() : teachStep.getInsufficient(), (1023 & 256) != 0 ? teachStep.sensitiveOmitted : teachStep.getSensitiveOmitted() || teachStepBuild.getSensitiveOmitted(), (1023 & 512) != 0 ? teachStep.needsClarification : (teachStep.getNodeName() == null && teachStep.getViewId() == null) ? teachStepBuild.getNeedsClarification() : teachStep.getNeedsClarification(), (1023 & 1024) != 0 ? teachStep.correction : null, (1023 & 2048) != 0 ? teachStep.explanation : null)), (507 & 16) != 0 ? session.truncated : false, (507 & 32) != 0 ? session.draftId : null, (507 & 64) != 0 ? session.updatedAt : event.getAtMs(), (507 & 128) != 0 ? session.acceptedName : null, (507 & 256) != 0 ? session.byModel : null);
        }
        return session;
    }

    public final TeachSession remove(TeachSession session, int id) {
        Intrinsics.checkNotNullParameter(session, "session");
        List<TeachStep> steps = session.getSteps();
        ArrayList arrayList = new ArrayList();
        for (Object obj : steps) {
            if (((TeachStep) obj).getId() != id) {
                arrayList.add(obj);
            }
        }
        return session.copy((507 & 1) != 0 ? session.id : null, (507 & 2) != 0 ? session.goal : null, (507 & 4) != 0 ? session.phase : null, (507 & 8) != 0 ? session.steps : arrayList, (507 & 16) != 0 ? session.truncated : false, (507 & 32) != 0 ? session.draftId : null, (507 & 64) != 0 ? session.updatedAt : 0L, (507 & 128) != 0 ? session.acceptedName : null, (507 & 256) != 0 ? session.byModel : null);
    }

    public final TeachSession redactStored(TeachSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        List<TeachStep> steps = session.getSteps();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps, 10));
        for (TeachStep teachStepCopy : steps) {
            if (teachStepCopy.getSensitiveOmitted()) {
                boolean z = teachStepCopy.getKind() != TeachKind.Scroll;
                teachStepCopy = teachStepCopy.copy((1023 & 1) != 0 ? teachStepCopy.id : 0, (1023 & 2) != 0 ? teachStepCopy.atMs : 0L, (1023 & 4) != 0 ? teachStepCopy.packageName : null, (1023 & 8) != 0 ? teachStepCopy.window : null, (1023 & 16) != 0 ? teachStepCopy.kind : null, (1023 & 32) != 0 ? teachStepCopy.nodeName : null, (1023 & 64) != 0 ? teachStepCopy.viewId : null, (1023 & 128) != 0 ? teachStepCopy.insufficient : z, (1023 & 256) != 0 ? teachStepCopy.sensitiveOmitted : false, (1023 & 512) != 0 ? teachStepCopy.needsClarification : z, (1023 & 1024) != 0 ? teachStepCopy.correction : null, (1023 & 2048) != 0 ? teachStepCopy.explanation : null);
            }
            arrayList.add(teachStepCopy);
        }
        return session.copy((507 & 1) != 0 ? session.id : null, (507 & 2) != 0 ? session.goal : null, (507 & 4) != 0 ? session.phase : null, (507 & 8) != 0 ? session.steps : arrayList, (507 & 16) != 0 ? session.truncated : false, (507 & 32) != 0 ? session.draftId : null, (507 & 64) != 0 ? session.updatedAt : 0L, (507 & 128) != 0 ? session.acceptedName : null, (507 & 256) != 0 ? session.byModel : null);
    }

    public final TeachEdit annotate(TeachSession session, int id, String correction, String explanation) {
        Intrinsics.checkNotNullParameter(session, "session");
        TeachStep teachStepStep = session.step(id);
        if (teachStepStep == null) {
            return TeachEdit.Missing.INSTANCE;
        }
        Note noteCleanNote = TeachKt.cleanNote(correction);
        Note noteCleanNote2 = TeachKt.cleanNote(explanation);
        if ((noteCleanNote instanceof Note.Secret) || (noteCleanNote2 instanceof Note.Secret)) {
            return TeachEdit.Secret.INSTANCE;
        }
        Note.Ok ok = noteCleanNote instanceof Note.Ok ? (Note.Ok) noteCleanNote : null;
        String text = ok != null ? ok.getText() : null;
        Note.Ok ok2 = noteCleanNote2 instanceof Note.Ok ? (Note.Ok) noteCleanNote2 : null;
        TeachStep teachStepCopy = teachStepStep.copy((1023 & 1) != 0 ? teachStepStep.id : 0, (1023 & 2) != 0 ? teachStepStep.atMs : 0L, (1023 & 4) != 0 ? teachStepStep.packageName : null, (1023 & 8) != 0 ? teachStepStep.window : null, (1023 & 16) != 0 ? teachStepStep.kind : null, (1023 & 32) != 0 ? teachStepStep.nodeName : null, (1023 & 64) != 0 ? teachStepStep.viewId : null, (1023 & 128) != 0 ? teachStepStep.insufficient : false, (1023 & 256) != 0 ? teachStepStep.sensitiveOmitted : false, (1023 & 512) != 0 ? teachStepStep.needsClarification : false, (1023 & 1024) != 0 ? teachStepStep.correction : text, (1023 & 2048) != 0 ? teachStepStep.explanation : ok2 != null ? ok2.getText() : null);
        List<TeachStep> steps = session.getSteps();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps, 10));
        for (TeachStep teachStep : steps) {
            if (teachStep.getId() == id) {
                teachStep = teachStepCopy;
            }
            arrayList.add(teachStep);
        }
        return new TeachEdit.Ok(session.copy((507 & 1) != 0 ? session.id : null, (507 & 2) != 0 ? session.goal : null, (507 & 4) != 0 ? session.phase : null, (507 & 8) != 0 ? session.steps : arrayList, (507 & 16) != 0 ? session.truncated : false, (507 & 32) != 0 ? session.draftId : null, (507 & 64) != 0 ? session.updatedAt : 0L, (507 & 128) != 0 ? session.acceptedName : null, (507 & 256) != 0 ? session.byModel : null));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x010a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:87:0x013c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0138 A[EDGE_INSN: B:90:0x0138->B:85:0x0138 BREAK  A[LOOP:0: B:79:0x011a->B:91:?, LOOP_LABEL: LOOP:0: B:79:0x011a->B:91:?], SYNTHETIC] */
    private final TeachStep build(TeachSession session, TeachObservation event, String pkg) {
        TeachKind teachKind;
        String strKeep;
        String str;
        String text;
        String viewId;
        String strSubstringAfterLast$default;
        boolean z;
        int i;
        boolean z2;
        Iterator<T> it;
        Integer numValueOf;
        int i2 = WhenMappings.$EnumSwitchMapping$0[event.getKind().ordinal()];
        if (i2 == 1) {
            teachKind = TeachKind.Click;
        } else if (i2 == 2) {
            teachKind = TeachKind.LongClick;
        } else if (i2 == 3) {
            teachKind = TeachKind.Type;
        } else if (i2 == 4) {
            teachKind = TeachKind.Scroll;
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            teachKind = TeachKind.Window;
        }
        TeachKind teachKind2 = teachKind;
        String text2 = event.getText();
        Integer num = null;
        if (text2 == null || teachKind2 != TeachKind.Type || SensitiveFilter.INSTANCE.hit(text2) == null) {
            text2 = null;
        }
        String strKeep2 = TeachKt.keep(event.getTitle(), text2);
        if (strKeep2 == null) {
            strKeep2 = TeachKt.keep(TeachKt.specificClass(event.getClassName()), text2);
        }
        String str2 = strKeep2;
        int i3 = WhenMappings.$EnumSwitchMapping$1[teachKind2.ordinal()];
        if (i3 == 1) {
            strKeep = TeachKt.keep(event.getDescription(), text2 == null ? event.getText() : text2);
        } else {
            if (i3 != 2) {
                strKeep = TeachKt.keep(event.getDescription(), text2);
                if (strKeep == null) {
                    strKeep = TeachKt.keep(event.getText(), text2);
                }
            } else {
                str = null;
            }
            if (teachKind2 == TeachKind.Type || text2 != null) {
                text = text2;
            } else {
                text = event.getText();
            }
            viewId = event.getViewId();
            if (viewId != null) {
                strSubstringAfterLast$default = StringsKt.substringAfterLast$default(viewId, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            } else {
                strSubstringAfterLast$default = null;
            }
            String strKeep3 = TeachKt.keep(strSubstringAfterLast$default, text);
            if (event.getPassword() && text2 == null && (event.getText() == null || teachKind2 == TeachKind.Type || SensitiveFilter.INSTANCE.hit(event.getText()) == null || str != null)) {
                z = false;
            } else {
                z = true;
            }
            i = WhenMappings.$EnumSwitchMapping$1[teachKind2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 || i == 4) {
                        if (str == null) {
                        }
                    } else if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (str2 == null) {
                    z2 = true;
                }
                z2 = false;
            } else if (str == null || strKeep3 != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            it = session.getSteps().iterator();
            if (it.hasNext()) {
                numValueOf = Integer.valueOf(((TeachStep) it.next()).getId());
                loop0: while (true) {
                    num = numValueOf;
                    do {
                        if (it.hasNext()) {
                            break loop0;
                        }
                        numValueOf = Integer.valueOf(((TeachStep) it.next()).getId());
                    } while (num.compareTo(numValueOf) >= 0);
                }
            }
            Integer num2 = num;
            return new TeachStep((num2 != null ? num2.intValue() : 0) + 1, event.getAtMs(), pkg, str2, teachKind2, str, strKeep3, z2, z, z2, (String) null, (String) null, 3072, (DefaultConstructorMarker) null);
        }
        str = strKeep;
        if (teachKind2 == TeachKind.Type) {
            text = text2;
        } else {
            text = text2;
        }
        viewId = event.getViewId();
        if (viewId != null) {
            strSubstringAfterLast$default = StringsKt.substringAfterLast$default(viewId, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        } else {
            strSubstringAfterLast$default = null;
        }
        String strKeep4 = TeachKt.keep(strSubstringAfterLast$default, text);
        if (event.getPassword()) {
            z = true;
        } else {
            z = true;
        }
        i = WhenMappings.$EnumSwitchMapping$1[teachKind2.ordinal()];
        if (i != 1) {
            if (str == null) {
            }
            z2 = false;
        } else {
            if (i != 2) {
                if (i != 3) {
                    if (str == null) {
                    }
                } else if (str == null) {
                }
            } else if (str2 == null) {
                z2 = true;
            }
            z2 = false;
        }
        it = session.getSteps().iterator();
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((TeachStep) it.next()).getId());
            loop0: while (true) {
                num = numValueOf;
                do {
                    if (it.hasNext()) {
                        break loop0;
                        break loop0;
                    }
                    numValueOf = Integer.valueOf(((TeachStep) it.next()).getId());
                } while (num.compareTo(numValueOf) >= 0);
            }
        }
        Integer num3 = num;
        return new TeachStep((num3 != null ? num3.intValue() : 0) + 1, event.getAtMs(), pkg, str2, teachKind2, str, strKeep4, z2, z, z2, (String) null, (String) null, 3072, (DefaultConstructorMarker) null);
    }

    private final boolean merge(TeachStep last, TeachStep next, long atMs) {
        if (last.getKind() != next.getKind() || !Intrinsics.areEqual(last.getPackageName(), next.getPackageName())) {
            return false;
        }
        long atMs2 = atMs - last.getAtMs();
        int i = WhenMappings.$EnumSwitchMapping$1[last.getKind().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    if (0 > atMs2 || atMs2 >= 401 || !sameField(last, next)) {
                        return false;
                    }
                } else {
                    if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (0 > atMs2 || atMs2 >= 1001 || !Intrinsics.areEqual(last.getWindow(), next.getWindow())) {
                        return false;
                    }
                }
            } else if (0 > atMs2 || atMs2 >= 801 || !Intrinsics.areEqual(last.getWindow(), next.getWindow())) {
                return false;
            }
        } else if (0 > atMs2 || atMs2 >= 2001 || !sameField(last, next)) {
            return false;
        }
        return true;
    }

    private final boolean sameField(TeachStep a, TeachStep b) {
        return Intrinsics.areEqual(a.getViewId(), b.getViewId()) && Intrinsics.areEqual(a.getNodeName(), b.getNodeName());
    }
}
