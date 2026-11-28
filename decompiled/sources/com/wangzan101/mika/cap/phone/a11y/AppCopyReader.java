package com.wangzan101.mika.cap.phone.a11y;

import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.screen.uistate.AppCopies;
import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.core.screen.uistate.AppProfiles;
import com.wangzan101.mika.core.screen.uistate.UserProfile;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppCopyReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\tR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AppCopyReader;", "", "<init>", "()V", "myUser", "", "getMyUser", "()I", "read", "", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "apps", "Lkotlin/Pair;", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppCopyReader {
    public static final int $stable = 0;
    public static final AppCopyReader INSTANCE = new AppCopyReader();

    private AppCopyReader() {
    }

    public final int getMyUser() {
        return Process.myUid() / 100000;
    }

    public final List<AppCopy> read(IMikaShell shell, List<Pair<String, String>> apps) throws RemoteException {
        int[] intArray;
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Bundle bundleAppCopyUsers = shell.appCopyUsers();
        if (bundleAppCopyUsers == null || (intArray = bundleAppCopyUsers.getIntArray(ShellService.KEY_COPY_USERS)) == null) {
            return null;
        }
        if (intArray.length == 0) {
            return CollectionsKt.emptyList();
        }
        AppProfiles appProfiles = AppProfiles.INSTANCE;
        String strListUsers = shell.listUsers();
        if (strListUsers == null) {
            strListUsers = "";
        }
        List<UserProfile> users = appProfiles.parseUsers(strListUsers);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(users, 10)), 16));
        for (UserProfile userProfile : users) {
            Pair pair = TuplesKt.to(Integer.valueOf(userProfile.getId()), userProfile.getName());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(intArray.length), 16));
        for (int i : intArray) {
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            Integer numValueOf = Integer.valueOf(i);
            AppProfiles appProfiles2 = AppProfiles.INSTANCE;
            String strListPackages = shell.listPackages(i);
            if (strListPackages == null) {
                return null;
            }
            linkedHashMap3.put(numValueOf, appProfiles2.parsePackages(strListPackages));
        }
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        AppCopies appCopies = AppCopies.INSTANCE;
        ArrayList arrayList = new ArrayList(intArray.length);
        for (int i2 : intArray) {
            String str = (String) linkedHashMap.get(Integer.valueOf(i2));
            if (str == null) {
                str = "";
            }
            arrayList.add(new UserProfile(i2, str, true));
        }
        return appCopies.copies(apps, arrayList, linkedHashMap4);
    }
}
