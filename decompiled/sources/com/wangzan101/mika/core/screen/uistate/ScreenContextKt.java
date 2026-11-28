package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.capability.CapabilityKey;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.vision.LocateRegistry;
import com.wangzan101.mika.core.screen.vision.Locator;
import com.wangzan101.mika.core.tool.Outcome;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.UntilOutcome;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\f\u00107\u001a\u000208*\u00020\u0006H\u0000\u001a\u0014\u00109\u001a\u00020:*\u00020\u00062\u0006\u0010;\u001a\u00020<H\u0000\u001a\u0010\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020?H\u0000\u001aZ\u0010@\u001a\u00020:*\u00020\u00062\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010B20\u0010C\u001a,\b\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010B\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0E\u0012\u0006\u0012\u0004\u0018\u00010F0DH\u0080@¢\u0006\u0002\u0010G\u001a\u0012\u0010H\u001a\u00020!*\u00020\u0006H\u0080@¢\u0006\u0002\u0010I\u001a\u0014\u0010J\u001a\u00020\r*\u00020\u00062\u0006\u0010K\u001a\u00020\rH\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0002*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0018\u0010\u0005\u001a\u00020\u0002*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\n\"$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0011\u001a\u00020\u0012*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0018\u0010\u0015\u001a\u00020\u000e*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u0018\u001a\u00020\u0019*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u001c\u001a\u00020\u001d*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010 \u001a\u0004\u0018\u00010!*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u0018\u0010$\u001a\u00020%*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\"$\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*0)*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0010\"(\u0010.\u001a\u00020-*\u00020\u00062\u0006\u0010,\u001a\u00020-8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102\"\u001a\u00103\u001a\u0004\u0018\u000104*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006L"}, d2 = {"INTERFACES", "Lcom/wangzan101/mika/core/capability/CapabilityKey;", "Lcom/wangzan101/mika/core/screen/uistate/Interfaces;", "getINTERFACES", "()Lcom/wangzan101/mika/core/capability/CapabilityKey;", "interfaces", "Lcom/wangzan101/mika/core/tool/ToolContext;", "getInterfaces", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/screen/uistate/Interfaces;", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "(Lcom/wangzan101/mika/core/tool/ToolDispatcher;)Lcom/wangzan101/mika/core/screen/uistate/Interfaces;", "sessions", "", "", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;", "getSessions", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Ljava/util/Map;", "focus", "Lcom/wangzan101/mika/core/screen/uistate/SurfaceFocus;", "getFocus", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/screen/uistate/SurfaceFocus;", "session", "getSession", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "getScreen", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "surface", "Lcom/wangzan101/mika/core/screen/uistate/Surface;", "getSurface", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/screen/uistate/Surface;", "lastSnapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "getLastSnapshot", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "located", "Lcom/wangzan101/mika/core/screen/vision/LocateRegistry;", "getLocated", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/screen/vision/LocateRegistry;", "locatedInfo", "", "Lcom/wangzan101/mika/core/screen/uistate/Located;", "getLocatedInfo", "v", "", "described", "getDescribed", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Z", "setDescribed", "(Lcom/wangzan101/mika/core/tool/ToolContext;Z)V", "locator", "Lcom/wangzan101/mika/core/screen/vision/Locator;", "getLocator", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/screen/vision/Locator;", "clearLocated", "", "action", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "r", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "openedHint", "o", "Lcom/wangzan101/mika/core/screen/uistate/OpenedElsewhere;", "withPortRef", "ref", "Lkotlin/Pair;", "act", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/Pair;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastOrSnapshot", "(Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmTarget", KnowledgeIndex.APP, ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScreenContextKt {
    private static final CapabilityKey<Interfaces> INTERFACES = new CapabilityKey<>("interfaces");

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenContextKt$withPortRef$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenContext.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenContextKt", f = "ScreenContext.kt", i = {1}, l = {133, 138}, m = "withPortRef", n = {"r"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenContextKt.withPortRef(null, null, null, this);
        }
    }

    public static final CapabilityKey<Interfaces> getINTERFACES() {
        return INTERFACES;
    }

    public static final Interfaces getInterfaces(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        Interfaces interfaces = (Interfaces) toolContext.get(INTERFACES);
        if (interfaces != null) {
            return interfaces;
        }
        throw new IllegalStateException("interfaces not attached".toString());
    }

    public static final Interfaces getInterfaces(ToolDispatcher toolDispatcher) {
        Intrinsics.checkNotNullParameter(toolDispatcher, "<this>");
        return getInterfaces(toolDispatcher.getCtx());
    }

    public static final Map<String, ScreenSession> getSessions(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return getInterfaces(toolContext).getSessions();
    }

    public static final SurfaceFocus getFocus(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return getInterfaces(toolContext).getFocus();
    }

    public static final ScreenSession getSession(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return (ScreenSession) MapsKt.getValue(getSessions(toolContext), getFocus(toolContext).getCurrent().getId());
    }

    public static final ScreenPort getScreen(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return getSession(toolContext).getScreen();
    }

    public static final Surface getSurface(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return getFocus(toolContext).getCurrent();
    }

    public static final ScreenSnapshot getLastSnapshot(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return getSession(toolContext).getLastSnapshot();
    }

    public static final LocateRegistry getLocated(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return getSession(toolContext).getLocated();
    }

    public static final Map<String, Located> getLocatedInfo(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return getSession(toolContext).getLocatedInfo();
    }

    public static final boolean getDescribed(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return getSession(toolContext).getDescribed();
    }

    public static final void setDescribed(ToolContext toolContext, boolean z) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        getSession(toolContext).setDescribed(z);
    }

    public static final Locator getLocator(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        return getSession(toolContext).getLocator();
    }

    public static final void clearLocated(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        getSession(toolContext).clearLocated();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:66:0x0109  */
    public static final ToolExecution action(ToolContext toolContext, final ActionResult r) {
        String str;
        String strSwitchHint;
        String str2;
        String inProfile;
        String str3;
        Integer profileUser;
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        Intrinsics.checkNotNullParameter(r, "r");
        String str4 = null;
        if (r instanceof ActionResult.Ok) {
            ActionResult.Ok ok = (ActionResult.Ok) r;
            if (ok.getAppSwitched() != null && !ok.getSwitchedByTarget()) {
                toolContext.setRefusedPay(null);
            }
            String[] strArr = new String[9];
            String hint_tap_unchanged = ToolResultsKt.getHINT_TAP_UNCHANGED();
            if (!Intrinsics.areEqual((Object) ok.getChanged(), (Object) false) || toolContext.getReportsEffect() || ok.getOpened() != null) {
                hint_tap_unchanged = null;
            }
            strArr[0] = hint_tap_unchanged;
            String appSwitched = ok.getAppSwitched();
            if (appSwitched == null) {
                strSwitchHint = null;
            } else {
                if (ok.getOpened() != null) {
                    appSwitched = null;
                }
                if (appSwitched != null) {
                    strSwitchHint = ToolResultsKt.switchHint(appSwitched, ok.getSwitchedByTarget());
                } else {
                    strSwitchHint = null;
                }
            }
            strArr[1] = strSwitchHint;
            String hint_not_settled = ToolResultsKt.getHINT_NOT_SETTLED();
            if (!Intrinsics.areEqual((Object) ok.getSettled(), (Object) false)) {
                hint_not_settled = null;
            }
            strArr[2] = hint_not_settled;
            String coveredBy = ok.getCoveredBy();
            strArr[3] = coveredBy != null ? Feedback.INSTANCE.format("covered_by", TuplesKt.to("pkg", coveredBy)) : null;
            OpenedElsewhere opened = ok.getOpened();
            strArr[4] = opened != null ? openedHint(opened) : null;
            LaunchChoice chooser = ok.getChooser();
            if (chooser == null) {
                str2 = null;
            } else {
                OpenedElsewhere opened2 = ok.getOpened();
                if (opened2 != null && opened2.getPicker()) {
                    chooser = null;
                }
                if (chooser != null) {
                    str2 = Feedback.INSTANCE.format("launch.chooser", TuplesKt.to("pkg", chooser.getPackageName()));
                } else {
                    str2 = null;
                }
            }
            strArr[5] = str2;
            OpenedElsewhere opened3 = ok.getOpened();
            if (opened3 == null || (inProfile = opened3.getInProfile()) == null) {
                inProfile = ok.getInProfile();
            }
            if (inProfile == null) {
                str3 = null;
            } else {
                if (!Intrinsics.areEqual(inProfile, "other") || ok.getRequestedUser() != null) {
                    inProfile = null;
                }
                if (inProfile != null) {
                    str3 = Feedback.INSTANCE.get("profile.other");
                } else {
                    str3 = null;
                }
            }
            strArr[6] = str3;
            Integer requestedUser = ok.getRequestedUser();
            if (requestedUser != null) {
                int iIntValue = requestedUser.intValue();
                if (ok.getProfileUser() == null || ((profileUser = ok.getProfileUser()) != null && profileUser.intValue() == iIntValue)) {
                    requestedUser = null;
                }
                if (requestedUser != null) {
                    str4 = Intrinsics.areEqual(ok.getInProfile(), "main") ? Feedback.INSTANCE.get("profile.main_not_requested") : Feedback.INSTANCE.format("profile.copy_not_requested", TuplesKt.to("user", String.valueOf(ok.getProfileUser())), TuplesKt.to("wanted", String.valueOf(requestedUser.intValue())));
                }
            }
            strArr[7] = str4;
            strArr[8] = ok.getHint();
            final List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.ScreenContextKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScreenContextKt.action$lambda$23(r, listListOfNotNull, (JsonObjectBuilder) obj);
                }
            }), null, ok.getChanged(), null, null, null, null, null, null, null, null, 0L, null, null, 16378, null);
        }
        if (!(r instanceof ActionResult.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        ActionResult.Failed failed = (ActionResult.Failed) r;
        if (Intrinsics.areEqual(failed.getReason(), "ref_expired")) {
            return ToolResultsKt.refExpired(Feedback.INSTANCE.get("ref_expired"), "element_lost");
        }
        String reason = failed.getReason();
        if (!new Regex("^[a-z][a-z0-9_]*$").matches(reason)) {
            reason = null;
        }
        if (reason == null) {
            reason = "action_failed";
        }
        String str5 = ToolResultsKt.getFAILURE_MESSAGES().get(reason);
        if (str5 == null) {
            str5 = Feedback.INSTANCE.format("action_failed", TuplesKt.to(HelperHandoff.KEY_REASON, failed.getReason()));
        }
        String hint = failed.getHint();
        if (hint != null && (str = str5 + StringUtils.SPACE + hint) != null) {
            str5 = str;
        }
        return ToolResultsKt.fail$default(reason, str5, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit action$lambda$23(ActionResult actionResult, List list, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        ActionResult.Ok ok = (ActionResult.Ok) actionResult;
        Boolean changed = ok.getChanged();
        if (changed != null) {
            JsonElementBuildersKt.put(okObj, "changed", Boolean.valueOf(changed.booleanValue()));
        }
        String appSwitched = ok.getAppSwitched();
        if (appSwitched != null) {
            JsonElementBuildersKt.put(okObj, UntilOutcome.APP_SWITCHED, appSwitched);
        }
        if (ok.getAppSwitched() != null && ok.getSwitchedByTarget()) {
            JsonElementBuildersKt.put(okObj, "opened_by_target", (Boolean) true);
        }
        if (ok.getRelocated()) {
            JsonElementBuildersKt.put(okObj, "relocated", (Boolean) true);
        }
        String relocatedTo = ok.getRelocatedTo();
        if (relocatedTo != null) {
            if (!ok.getRelocated()) {
                relocatedTo = null;
            }
            if (relocatedTo != null) {
                JsonElementBuildersKt.put(okObj, "relocatedTo", relocatedTo);
            }
        }
        if (Intrinsics.areEqual((Object) ok.getSettled(), (Object) false)) {
            JsonElementBuildersKt.put(okObj, "settled", (Boolean) false);
        }
        String coveredBy = ok.getCoveredBy();
        if (coveredBy != null) {
            JsonElementBuildersKt.put(okObj, "coveredBy", coveredBy);
        }
        LaunchChoice chooser = ok.getChooser();
        if (chooser != null) {
            okObj.put("chooser", chooser.toJson());
        }
        OpenedElsewhere opened = ok.getOpened();
        if (opened != null) {
            okObj.put("opened", opened.toJson());
        }
        String inProfile = ok.getInProfile();
        if (inProfile != null) {
            JsonElementBuildersKt.put(okObj, "inProfile", inProfile);
        }
        Integer profileUser = ok.getProfileUser();
        if (profileUser != null) {
            JsonElementBuildersKt.put(okObj, "profileUser", Integer.valueOf(profileUser.intValue()));
        }
        Integer requestedUser = ok.getRequestedUser();
        if (requestedUser != null) {
            int iIntValue = requestedUser.intValue();
            Integer profileUser2 = ok.getProfileUser();
            if (profileUser2 != null) {
                JsonElementBuildersKt.put(okObj, "requestedCopy", Boolean.valueOf(profileUser2.intValue() == iIntValue));
            }
        }
        if (!list.isEmpty()) {
            JsonElementBuildersKt.put(okObj, "hint", CollectionsKt.joinToString$default(list, StringUtils.SPACE, null, null, 0, null, null, 62, null));
        }
        return Unit.INSTANCE;
    }

    public static final String openedHint(OpenedElsewhere o) {
        Intrinsics.checkNotNullParameter(o, "o");
        String app = o.getApp();
        if (app == null) {
            app = o.getPackageName();
        }
        if (o.getClosed()) {
            return Feedback.INSTANCE.get("spill.picker_closed");
        }
        if (o.getByUser()) {
            return Feedback.INSTANCE.format("spill.user_done", TuplesKt.to(KnowledgeIndex.APP, app));
        }
        if (o.getPicker() && o.getOnUserScreen()) {
            return Feedback.INSTANCE.format("spill.user_picking", TuplesKt.to(KnowledgeIndex.APP, app));
        }
        if (o.getNeedsUser() && o.getOnUserScreen()) {
            return Feedback.INSTANCE.format("spill.user_popup", TuplesKt.to(KnowledgeIndex.APP, app));
        }
        return o.getOnUserScreen() ? Feedback.INSTANCE.format("spill.in_use", TuplesKt.to(KnowledgeIndex.APP, app)) : Feedback.INSTANCE.format("spill.pulled_back", TuplesKt.to(KnowledgeIndex.APP, app));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object withPortRef(ToolContext toolContext, Pair<String, String> pair, Function2<? super Pair<String, String>, ? super Continuation<? super ToolExecution>, ? extends Object> function2, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Resolved.Current current;
        ToolExecution toolExecution;
        JsonObject content;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objInvoke);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            current = (Resolved.Current) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            toolExecution = (ToolExecution) objInvoke;
            if (current.getRelocated() || !Intrinsics.areEqual(toolExecution.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                content = toolExecution.getContent();
            } else {
                content = new JsonObject(MapsKt.plus(toolExecution.getContent(), TuplesKt.to("relocated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))));
            }
            JsonObject jsonObject = content;
            Boolean changed = toolExecution.getChanged();
            Outcome outcome = toolExecution.getOutcome();
            byte[] frame = toolExecution.getFrame();
            List<byte[]> images = toolExecution.getImages();
            JsonObject record = toolExecution.getRecord();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "portRef", current.getPortRef());
            JsonElementBuildersKt.put(jsonObjectBuilder, "portSnapshotId", current.getPortSnapshotId());
            Unit unit = Unit.INSTANCE;
            return new ToolExecution(jsonObject, null, changed, outcome, frame, images, new JsonObject(MapsKt.plus(record, jsonObjectBuilder.build())), null, null, null, null, 0L, null, null, 16258, null);
        }
        ResultKt.throwOnFailure(objInvoke);
        RefStabilizer stabilizer = getSession(toolContext).getStabilizer();
        if (stabilizer == null || pair == null) {
            anonymousClass1.label = 1;
            objInvoke = function2.invoke(pair, anonymousClass1);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
        Resolved resolvedResolve = stabilizer.resolve(pair.getFirst(), pair.getSecond());
        if (!(resolvedResolve instanceof Resolved.Current)) {
            if (resolvedResolve instanceof Resolved.Stale) {
                return ToolResultsKt.refExpired(Feedback.INSTANCE.get("ref_expired"), ((Resolved.Stale) resolvedResolve).getCause().getWire());
            }
            throw new NoWhenBranchMatchedException();
        }
        current = (Resolved.Current) resolvedResolve;
        Pair pair2 = TuplesKt.to(current.getPortRef(), current.getPortSnapshotId());
        anonymousClass1.L$0 = current;
        anonymousClass1.label = 2;
        objInvoke = function2.invoke(pair2, anonymousClass1);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        toolExecution = (ToolExecution) objInvoke;
        if (current.getRelocated()) {
            content = toolExecution.getContent();
        } else {
            content = toolExecution.getContent();
        }
        JsonObject jsonObject2 = content;
        Boolean changed2 = toolExecution.getChanged();
        Outcome outcome2 = toolExecution.getOutcome();
        byte[] frame2 = toolExecution.getFrame();
        List<byte[]> images2 = toolExecution.getImages();
        JsonObject record2 = toolExecution.getRecord();
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "portRef", current.getPortRef());
        JsonElementBuildersKt.put(jsonObjectBuilder2, "portSnapshotId", current.getPortSnapshotId());
        Unit unit2 = Unit.INSTANCE;
        return new ToolExecution(jsonObject2, null, changed2, outcome2, frame2, images2, new JsonObject(MapsKt.plus(record2, jsonObjectBuilder2.build())), null, null, null, null, 0L, null, null, 16258, null);
    }

    public static final Object lastOrSnapshot(ToolContext toolContext, Continuation<? super ScreenSnapshot> continuation) {
        ScreenSnapshot lastSnapshot = getSession(toolContext).getLastSnapshot();
        return lastSnapshot == null ? ScreenSession.snapshot$default(getSession(toolContext), false, continuation, 1, null) : lastSnapshot;
    }

    public static final String confirmTarget(ToolContext toolContext, String app) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        return getSurface(toolContext).getDeclaredTarget().invoke(app);
    }
}
