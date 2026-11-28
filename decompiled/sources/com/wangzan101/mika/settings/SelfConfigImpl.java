package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.agent.ModelCaller;
import com.wangzan101.mika.core.self.SelfConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfConfigImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/settings/SelfConfigImpl;", "Lcom/wangzan101/mika/core/self/SelfConfig;", "flags", "Lcom/wangzan101/mika/settings/FeatureFlags;", "<init>", "(Lcom/wangzan101/mika/settings/FeatureFlags;)V", "options", "", "Lcom/wangzan101/mika/core/self/SelfConfig$Option;", "set", "", "key", "value", "onOff", "b", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfConfigImpl implements SelfConfig {
    private static final List<String> ACCENTS;

    @Deprecated
    public static final String KEY_ACCENT = "accent_color";

    @Deprecated
    public static final String KEY_CAPSULE = "capsule";

    @Deprecated
    public static final String KEY_KEEP_ON = "keep_screen_on";

    @Deprecated
    public static final String KEY_MUTE = "mute_apps";

    @Deprecated
    public static final String KEY_PACE = "operating_pace";

    @Deprecated
    public static final String KEY_THEME = "appearance";

    @Deprecated
    public static final String ON_OFF_HINT = "value is on or off";
    private final FeatureFlags flags;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> ON_OFF = CollectionsKt.listOf((Object[]) new String[]{"on", "off"});

    public SelfConfigImpl(FeatureFlags flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.flags = flags;
    }

    @Override // com.wangzan101.mika.core.self.SelfConfig
    public List<SelfConfig.Option> options() {
        String lowerCase = this.flags.operatingPace().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strOnOff = onOff(this.flags.muteTarget());
        List<String> list = ON_OFF;
        String lowerCase2 = this.flags.themeMode().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        String[] strArr = {"system", ModelCaller.ROLE_LIGHT, "dark"};
        String lowerCase3 = this.flags.themeAccent().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        String lowerCase4 = this.flags.capsuleMode().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        return CollectionsKt.listOf((Object[]) new SelfConfig.Option[]{new SelfConfig.Option(KEY_PACE, "操作节奏", lowerCase, CollectionsKt.listOf((Object[]) new String[]{"fast", "standard", "human"})), new SelfConfig.Option(KEY_MUTE, "干活时把被操作的 App 静音", strOnOff, list), new SelfConfig.Option(KEY_THEME, "外观", lowerCase2, CollectionsKt.listOf((Object[]) strArr)), new SelfConfig.Option(KEY_ACCENT, "强调色", lowerCase3, ACCENTS), new SelfConfig.Option(KEY_CAPSULE, "悬浮胶囊", lowerCase4, CollectionsKt.listOf((Object[]) new String[]{"off", "duringtasks", "always"})), new SelfConfig.Option(KEY_KEEP_ON, "干活时屏幕常亮", onOff(this.flags.keepScreenOn()), list)});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:69:0x0134  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v12 com.wangzan101.mika.settings.ThemeAccent, still in use, count: 2, list:
          (r0v12 com.wangzan101.mika.settings.ThemeAccent) from 0x0130: PHI (r0 I:??) = (r0v7 com.wangzan101.mika.settings.ThemeAccent), (r0v12 com.wangzan101.mika.settings.ThemeAccent) binds: [B:66:0x012f, B:83:0x0130] A[DONT_GENERATE, DONT_INLINE]
          (r0v12 com.wangzan101.mika.settings.ThemeAccent) from 0x0124: INVOKE (r0v12 com.wangzan101.mika.settings.ThemeAccent) VIRTUAL call: com.wangzan101.mika.settings.ThemeAccent.name():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:52)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // com.wangzan101.mika.core.self.SelfConfig
    public java.lang.String set(java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.settings.SelfConfigImpl.set(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r1.equals(org.apache.commons.lang3.BooleanUtils.YES) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (r1.equals("off") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if (r1.equals("on") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r1.equals(org.apache.commons.lang3.BooleanUtils.NO) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r1.equals("false") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r1.equals("true") == false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.lang.Boolean set$onOff(java.lang.String r1) {
        /*
            int r0 = r1.hashCode()
            switch(r0) {
                case 3521: goto L3c;
                case 3551: goto L2e;
                case 109935: goto L25;
                case 119527: goto L1b;
                case 3569038: goto L11;
                case 97196323: goto L8;
                default: goto L7;
            }
        L7:
            goto L4b
        L8:
            java.lang.String r0 = "false"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L45
            goto L4b
        L11:
            java.lang.String r0 = "true"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L36
            goto L4b
        L1b:
            java.lang.String r0 = "yes"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L36
            goto L4b
        L25:
            java.lang.String r0 = "off"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L45
            goto L4b
        L2e:
            java.lang.String r0 = "on"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L4b
        L36:
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L4c
        L3c:
            java.lang.String r0 = "no"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L45
            goto L4b
        L45:
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L4c
        L4b:
            r1 = 0
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.settings.SelfConfigImpl.set$onOff(java.lang.String):java.lang.Boolean");
    }

    private static final String set$bool(String str, Function1<? super Boolean, Unit> function1) {
        Boolean bool = set$onOff(str);
        if (bool == null) {
            return ON_OFF_HINT;
        }
        function1.invoke(Boolean.valueOf(bool.booleanValue()));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit set$lambda$1(SelfConfigImpl selfConfigImpl, boolean z) {
        selfConfigImpl.flags.setMuteTarget(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit set$lambda$5(SelfConfigImpl selfConfigImpl, boolean z) {
        selfConfigImpl.flags.setKeepScreenOn(z);
        return Unit.INSTANCE;
    }

    private final String onOff(boolean b) {
        return b ? "on" : "off";
    }

    /* JADX INFO: compiled from: SelfConfigImpl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u000e\u0010\u0010\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/SelfConfigImpl$Companion;", "", "<init>", "()V", "ON_OFF", "", "", "getON_OFF", "()Ljava/util/List;", "ON_OFF_HINT", "KEY_PACE", "KEY_MUTE", "KEY_THEME", "KEY_ACCENT", "ACCENTS", "getACCENTS", "KEY_CAPSULE", "KEY_KEEP_ON", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getON_OFF() {
            return SelfConfigImpl.ON_OFF;
        }

        public final List<String> getACCENTS() {
            return SelfConfigImpl.ACCENTS;
        }
    }

    static {
        EnumEntries<ThemeAccent> entries = ThemeAccent.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator<ThemeAccent> it = entries.iterator();
        while (it.hasNext()) {
            String lowerCase = it.next().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        ACCENTS = arrayList;
    }
}
