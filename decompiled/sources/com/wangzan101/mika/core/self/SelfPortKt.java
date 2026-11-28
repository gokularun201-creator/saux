package com.wangzan101.mika.core.self;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: SelfPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"toJson", "Lkotlinx/serialization/json/JsonObject;", "Lcom/wangzan101/mika/core/self/SelfResult;", "Lcom/wangzan101/mika/core/self/SelfStatus;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SelfPortKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$2(SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "version", selfStatus.getAppVersion());
        JsonElementBuildersKt.put(putJsonObject, "build", selfStatus.getAppBuild());
        JsonElementBuildersKt.put(putJsonObject, "beta", Boolean.valueOf(selfStatus.getBeta()));
        JsonElementBuildersKt.put(putJsonObject, "sdk", Integer.valueOf(selfStatus.getSdk()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$3(SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "operate", Boolean.valueOf(selfStatus.getSelfOperate()));
        JsonElementBuildersKt.put(putJsonObject, "configure", Boolean.valueOf(selfStatus.getSelfConfigure()));
        JsonElementBuildersKt.put(putJsonObject, "foreground", Boolean.valueOf(selfStatus.getForeground()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$5(SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        String mainModel = selfStatus.getMainModel();
        if (mainModel != null) {
            JsonElementBuildersKt.put(putJsonObject, "main", mainModel);
        }
        JsonElementBuildersKt.put(putJsonObject, "configured", Boolean.valueOf(selfStatus.getMainModel() != null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$7(SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "accessibility", selfStatus.getAccessibility());
        JsonElementBuildersKt.put(putJsonObject, "builtinShell", selfStatus.getBuiltinShell());
        JsonElementBuildersKt.put(putJsonObject, "notifications", Boolean.valueOf(selfStatus.getNotificationsAllowed()));
        Boolean batteryUnrestricted = selfStatus.getBatteryUnrestricted();
        if (batteryUnrestricted != null) {
            JsonElementBuildersKt.put(putJsonObject, "batteryUnrestricted", Boolean.valueOf(batteryUnrestricted.booleanValue()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$10(final SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, LazyWebPort.UNAVAILABLE, Boolean.valueOf(selfStatus.getBrowserAvailable()));
        JsonElementBuildersKt.put(putJsonObject, "webSearch", Boolean.valueOf(selfStatus.getWebSearchConfigured()));
        final String userPageHost = selfStatus.getUserPageHost();
        if (userPageHost != null) {
            JsonElementBuildersKt.putJsonObject(putJsonObject, "userPage", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SelfPortKt.toJson$lambda$22$lambda$10$lambda$9$lambda$8(userPageHost, selfStatus, (JsonObjectBuilder) obj);
                }
            });
        }
        JsonElementBuildersKt.put(putJsonObject, "keptPages", Integer.valueOf(selfStatus.getKeptPages()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$10$lambda$9$lambda$8(String str, SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "host", str);
        String userPageTitle = selfStatus.getUserPageTitle();
        if (userPageTitle == null) {
            userPageTitle = "";
        }
        JsonElementBuildersKt.put(putJsonObject, TerminalActivity.EXTRA_TITLE, userPageTitle);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$11(SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, NotificationCompat.CATEGORY_STATUS, selfStatus.getSandbox());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$14(final SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "inbound", Boolean.valueOf(selfStatus.getMcpInbound()));
        JsonElementBuildersKt.putJsonArray(putJsonObject, "servers", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$14$lambda$13(selfStatus, (JsonArrayBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$14$lambda$13(SelfStatus selfStatus, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = selfStatus.getMcpServers().iterator();
        while (it.hasNext()) {
            putJsonArray.add(JsonElementKt.JsonPrimitive((String) it.next()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$15(SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, PocketGuardManager.ENABLED, Boolean.valueOf(selfStatus.getRelayEnabled()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$18(SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        String taskState = selfStatus.getTaskState();
        if (taskState != null) {
            JsonElementBuildersKt.put(putJsonObject, "thisConversation", taskState);
        }
        Integer taskStep = selfStatus.getTaskStep();
        if (taskStep != null) {
            JsonElementBuildersKt.put(putJsonObject, "step", Integer.valueOf(taskStep.intValue()));
        }
        JsonElementBuildersKt.put(putJsonObject, "otherConversations", Integer.valueOf(selfStatus.getOtherRuns()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$19(SelfStatus selfStatus, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "thisConversation", Integer.valueOf(selfStatus.getPlans()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$22$lambda$21$lambda$20(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "available", str);
        return Unit.INSTANCE;
    }

    public static final JsonObject toJson(SelfResult selfResult) {
        Intrinsics.checkNotNullParameter(selfResult, "<this>");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boolean.valueOf(selfResult.getOk()));
        if (selfResult.getOpened()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "opened", (Boolean) true);
        }
        if (selfResult.getRequested()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "requested", (Boolean) true);
        }
        if (selfResult.getNotified()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "notified", (Boolean) true);
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "foreground", Boolean.valueOf(selfResult.getForeground()));
        String reason = selfResult.getReason();
        if (reason != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, reason);
        }
        return jsonObjectBuilder.build();
    }

    public static final JsonObject toJson(final SelfStatus selfStatus) {
        Intrinsics.checkNotNullParameter(selfStatus, "<this>");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, KnowledgeIndex.APP, new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$2(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "self", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$3(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, ProviderStore.USE_MODEL, new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$5(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "phone", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$7(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "web", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$10(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, SandboxGroupKt.SANDBOX, new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$11(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "mcp", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$14(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "relay", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$15(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "tasks", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$18(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "plans", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelfPortKt.toJson$lambda$22$lambda$19(selfStatus, (JsonObjectBuilder) obj);
            }
        });
        final String updateVersion = selfStatus.getUpdateVersion();
        if (updateVersion != null) {
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "update", new Function1() { // from class: com.wangzan101.mika.core.self.SelfPortKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SelfPortKt.toJson$lambda$22$lambda$21$lambda$20(updateVersion, (JsonObjectBuilder) obj);
                }
            });
        }
        return jsonObjectBuilder.build();
    }
}
