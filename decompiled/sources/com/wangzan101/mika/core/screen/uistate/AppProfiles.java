package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LaunchChooser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\n\u001a\u00020\u000bJ2\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r0\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/AppProfiles;", "", "<init>", "()V", "USER", "Lkotlin/text/Regex;", "PACKAGE", "parseUsers", "", "Lcom/wangzan101/mika/core/screen/uistate/UserProfile;", "output", "", "parsePackages", "", "alsoIn", "", "others", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppProfiles {
    public static final AppProfiles INSTANCE = new AppProfiles();
    private static final Regex USER = new Regex("UserInfo\\{(\\d+):(.*):[0-9a-fA-F]+\\}(\\s+running)?");
    private static final Regex PACKAGE = new Regex("^package:([A-Za-z0-9_.]+)\\s*$");

    private AppProfiles() {
    }

    public final List<UserProfile> parseUsers(String output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return SequencesKt.toList(SequencesKt.mapNotNull(StringsKt.lineSequence(output), new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.AppProfiles$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppProfiles.parseUsers$lambda$0((String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserProfile parseUsers$lambda$0(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        MatchResult matchResultFind$default = Regex.find$default(USER, line, 0, 2, null);
        if (matchResultFind$default == null) {
            return null;
        }
        return new UserProfile(Integer.parseInt(matchResultFind$default.getGroupValues().get(1)), StringsKt.trim((CharSequence) matchResultFind$default.getGroupValues().get(2)).toString(), matchResultFind$default.getGroupValues().get(3).length() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parsePackages$lambda$1(String it) {
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(it, "it");
        MatchResult matchResultFind$default = Regex.find$default(PACKAGE, StringsKt.trim((CharSequence) it).toString(), 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
            return null;
        }
        return groupValues.get(1);
    }

    public final Set<String> parsePackages(String output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return SequencesKt.toSet(SequencesKt.mapNotNull(StringsKt.lineSequence(output), new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.AppProfiles$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppProfiles.parsePackages$lambda$1((String) obj);
            }
        }));
    }

    public final Map<String, List<String>> alsoIn(Map<UserProfile, ? extends Set<String>> others) {
        Intrinsics.checkNotNullParameter(others, "others");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<UserProfile, ? extends Set<String>> entry : others.entrySet()) {
            UserProfile key = entry.getKey();
            for (String str : entry.getValue()) {
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                Object obj = linkedHashMap2.get(str);
                if (obj == null) {
                    obj = (List) new ArrayList();
                    linkedHashMap2.put(str, obj);
                }
                Collection collection = (Collection) obj;
                String name = key.getName();
                if (name.length() == 0) {
                    name = "user " + key.getId();
                }
                collection.add(name);
            }
        }
        return linkedHashMap;
    }
}
