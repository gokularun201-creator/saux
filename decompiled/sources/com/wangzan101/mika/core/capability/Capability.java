package com.wangzan101.mika.core.capability;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.Verb;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Capability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0018\u0010&\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0003H\u0016J \u0010(\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\tH\u0016J(\u0010*\u001a\u00020+2\u0006\u0010#\u001a\u00020$2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010/J\"\u00100\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u00101\u001a\u000202H\u0016J\n\u00103\u001a\u0004\u0018\u000104H\u0016J \u00105\u001a\u0004\u0018\u0001062\u0006\u0010#\u001a\u00020$2\u0006\u00107\u001a\u00020\tH\u0096@¢\u0006\u0002\u00108R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u00069"}, d2 = {"Lcom/wangzan101/mika/core/capability/Capability;", "Lcom/wangzan101/mika/core/capability/PromptSections;", "id", "", "getId", "()Ljava/lang/String;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/capability/CapabilityStatus;", "folds", "", "getFolds", "()Z", "dynamicAvailability", "getDynamicAvailability", "preload", "task", "userWords", "text", "tools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "family", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "getFamily", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "surface", "Lcom/wangzan101/mika/core/screen/uistate/Surface;", "getSurface", "()Lcom/wangzan101/mika/core/screen/uistate/Surface;", "scripts", "Lcom/wangzan101/mika/core/learn/knowledge/BundledScripts;", "getScripts", "()Lcom/wangzan101/mika/core/learn/knowledge/BundledScripts;", "onTaskStart", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "onUserAnswered", "onOutwardStart", KnowledgeIndex.SITE, "onOutwardEnd", "done", "beforeWrite", "Lcom/wangzan101/mika/core/capability/Paced;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "outward", "(Lcom/wangzan101/mika/core/tool/ToolContext;Lcom/wangzan101/mika/core/tool/Verb;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterWrite", "result", "Lkotlinx/serialization/json/JsonObject;", "guard", "Lcom/wangzan101/mika/core/safety/guard/OffScreenGuard;", "freshLook", "Lcom/wangzan101/mika/core/screen/observation/Look;", "withImage", "(Lcom/wangzan101/mika/core/tool/ToolContext;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Capability extends PromptSections {
    void afterWrite(ToolContext ctx, Verb verb, JsonObject result);

    Object beforeWrite(ToolContext toolContext, Verb verb, boolean z, Continuation<? super Paced> continuation);

    Object freshLook(ToolContext toolContext, boolean z, Continuation<? super Look> continuation);

    boolean getDynamicAvailability();

    ScreenFamily getFamily();

    boolean getFolds();

    String getId();

    BundledScripts getScripts();

    Surface getSurface();

    OffScreenGuard guard();

    void onOutwardEnd(ToolContext ctx, String site, boolean done);

    void onOutwardStart(ToolContext ctx, String site);

    void onTaskStart(ToolContext ctx);

    void onUserAnswered(ToolContext ctx);

    boolean preload(String task);

    CapabilityStatus status();

    List<AgentTool> tools();

    String userWords(String text);

    /* JADX INFO: compiled from: Capability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void afterWrite(Capability capability, ToolContext ctx, Verb verb, JsonObject result) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(result, "result");
        }

        public static Object freshLook(Capability capability, ToolContext toolContext, boolean z, Continuation<? super Look> continuation) {
            return null;
        }

        public static boolean getDynamicAvailability(Capability capability) {
            return false;
        }

        public static ScreenFamily getFamily(Capability capability) {
            return null;
        }

        public static boolean getFolds(Capability capability) {
            return false;
        }

        public static BundledScripts getScripts(Capability capability) {
            return null;
        }

        public static Surface getSurface(Capability capability) {
            return null;
        }

        public static OffScreenGuard guard(Capability capability) {
            return null;
        }

        public static void onOutwardEnd(Capability capability, ToolContext ctx, String site, boolean z) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(site, "site");
        }

        public static void onOutwardStart(Capability capability, ToolContext ctx, String site) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(site, "site");
        }

        public static void onTaskStart(Capability capability, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
        }

        public static void onUserAnswered(Capability capability, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
        }

        public static boolean preload(Capability capability, String task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return false;
        }

        public static String userWords(Capability capability, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return text;
        }

        public static Object beforeWrite(Capability capability, ToolContext toolContext, Verb verb, boolean z, Continuation<? super Paced> continuation) {
            return Paced.INSTANCE.getNONE();
        }
    }
}
