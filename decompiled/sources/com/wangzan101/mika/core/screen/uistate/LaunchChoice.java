package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: LaunchChooser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/LaunchChoice;", "", "packageName", "", "options", "", "Lcom/wangzan101/mika/core/screen/uistate/ChoiceOption;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPackageName", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "toJson", "Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LaunchChoice {
    private final List<ChoiceOption> options;
    private final String packageName;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LaunchChoice copy$default(LaunchChoice launchChoice, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = launchChoice.packageName;
        }
        if ((i & 2) != 0) {
            list = launchChoice.options;
        }
        return launchChoice.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public final List<ChoiceOption> component2() {
        return this.options;
    }

    public final LaunchChoice copy(String packageName, List<ChoiceOption> options) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(options, "options");
        return new LaunchChoice(packageName, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchChoice)) {
            return false;
        }
        LaunchChoice launchChoice = (LaunchChoice) other;
        return Intrinsics.areEqual(this.packageName, launchChoice.packageName) && Intrinsics.areEqual(this.options, launchChoice.options);
    }

    public int hashCode() {
        return (this.packageName.hashCode() * 31) + this.options.hashCode();
    }

    public String toString() {
        return "LaunchChoice(packageName=" + this.packageName + ", options=" + this.options + ")";
    }

    public LaunchChoice(String packageName, List<ChoiceOption> options) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(options, "options");
        this.packageName = packageName;
        this.options = options;
    }

    public final List<ChoiceOption> getOptions() {
        return this.options;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final JsonObject toJson() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_PACKAGE, this.packageName);
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (ChoiceOption choiceOption : this.options) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "label", choiceOption.getLabel());
            Boolean clone = choiceOption.getClone();
            if (clone != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, "clone", Boolean.valueOf(clone.booleanValue()));
            }
            jsonArrayBuilder.add(jsonObjectBuilder2.build());
        }
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("options", jsonArrayBuilder.build());
        return jsonObjectBuilder.build();
    }
}
