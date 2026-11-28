package com.wangzan101.mika.calls.ui;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.browser.ui.BrowserScreenKt;
import com.wangzan101.mika.calls.CallPolicy;
import com.wangzan101.mika.core.tool.LinkPolicy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallContacts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"readCallContacts", "", "Lcom/wangzan101/mika/calls/ui/CallContact;", "resolver", "Landroid/content/ContentResolver;", "rememberCallContacts", "Lcom/wangzan101/mika/calls/ui/CallContacts;", "loadRows", "", "(ZLandroidx/compose/runtime/Composer;II)Lcom/wangzan101/mika/calls/ui/CallContacts;", "app_release", "granted", "denied", "reload", "", "result"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallContactsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final List<CallContact> readCallContacts(ContentResolver contentResolver) throws IOException {
        String strIncomingMatchKey;
        Cursor cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"contact_id", "display_name", "data1"}, null, null, "sort_key ASC");
        if (cursorQuery == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            while (cursor2.moveToNext()) {
                String strIncomingNumber = CallPolicy.INSTANCE.incomingNumber(cursor2.getString(2));
                if (strIncomingNumber != null && (strIncomingMatchKey = CallPolicy.INSTANCE.incomingMatchKey(strIncomingNumber)) != null) {
                    long j = cursor2.getLong(0);
                    String string = cursor2.getString(1);
                    if (string == null) {
                        string = "";
                    }
                    listCreateListBuilder.add(new CallContact(j, string, strIncomingNumber, strIncomingMatchKey));
                }
            }
            List listBuild = CollectionsKt.build(listCreateListBuilder);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listBuild) {
                CallContact callContact = (CallContact) obj;
                if (hashSet.add(TuplesKt.to(Long.valueOf(callContact.getId()), callContact.getKey()))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            CloseableKt.closeFinally(cursor, null);
            return arrayList2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor, th);
                throw th2;
            }
        }
    }

    public static final CallContacts rememberCallContacts(boolean z, Composer composer, int i, int i2) {
        final String str;
        Activity activityFindActivity;
        composer.startReplaceGroup(2029140332);
        boolean z2 = (i2 & 1) != 0 ? true : z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2029140332, i, -1, "com.wangzan101.mika.calls.ui.rememberCallContacts (CallContacts.kt:50)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) objConsume;
        ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume2 = composer.consume(localLifecycleOwner);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Lifecycle lifecycle = ((LifecycleOwner) objConsume2).getLifecycle();
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(rememberCallContacts$hasAccess(context, "android.permission.READ_CONTACTS")), null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        final MutableState mutableState = (MutableState) objRememberedValue;
        composer.endReplaceGroup();
        Object[] objArr = new Object[0];
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallContactsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallContactsKt.rememberCallContacts$lambda$7$lambda$6();
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        final MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue2, composer, 3072, 6);
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(0);
            composer.updateRememberedValue(objRememberedValue3);
        }
        final MutableIntState mutableIntState = (MutableIntState) objRememberedValue3;
        composer.endReplaceGroup();
        ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(mutableState2);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallContactsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CallContactsKt.rememberCallContacts$lambda$14$lambda$13(mutableState, mutableState2, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue4, composer, 0);
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(context) | composer.changed(mutableState2) | composer.changedInstance(lifecycle);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            str = "android.permission.READ_CONTACTS";
            objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallContactsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CallContactsKt.rememberCallContacts$lambda$18$lambda$17(lifecycle, context, str, mutableState, mutableState2, mutableIntState, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue5);
        } else {
            str = "android.permission.READ_CONTACTS";
        }
        composer.endReplaceGroup();
        EffectsKt.DisposableEffect(lifecycle, context, (Function1) objRememberedValue5, composer, 0);
        composer.startReplaceGroup(88740974);
        if (!rememberCallContacts$lambda$4(mutableState)) {
            final boolean z3 = (!rememberCallContacts$lambda$8(mutableState2) || (activityFindActivity = BrowserScreenKt.findActivity(context)) == null || activityFindActivity.shouldShowRequestPermissionRationale(str)) ? false : true;
            Integer numValueOf = Integer.valueOf(R.string.calls_contacts_permission);
            Integer numValueOf2 = Integer.valueOf(z3 ? R.string.chat_go_settings : R.string.proactive_open_access);
            composer.startReplaceGroup(-1224400529);
            boolean zChanged2 = composer.changed(z3) | composer.changedInstance(context) | composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallContactsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallContactsKt.rememberCallContacts$lambda$20$lambda$19(z3, context, managedActivityResultLauncherRememberLauncherForActivityResult, str);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            composer.endReplaceGroup();
            CallContacts callContacts = new CallContacts(null, false, numValueOf, numValueOf2, (Function0) objRememberedValue6, 3, null);
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return callContacts;
        }
        composer.endReplaceGroup();
        if (!z2) {
            CallContacts callContacts2 = new CallContacts(null, false, null, null, null, 31, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return callContacts2;
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue7 = composer.rememberedValue();
        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new CallContacts(null, true, null, null, null, 29, null), null, 2, null);
            composer.updateRememberedValue(objRememberedValue7);
        }
        MutableState mutableState3 = (MutableState) objRememberedValue7;
        composer.endReplaceGroup();
        Integer numValueOf3 = Integer.valueOf(rememberCallContacts$lambda$11(mutableIntState));
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance2 = composer.changedInstance(context);
        Object objRememberedValue8 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue8 = (Function2) new CallContactsKt$rememberCallContacts$3$1(context, str, mutableState, mutableIntState, mutableState3, null);
            composer.updateRememberedValue(objRememberedValue8);
        }
        composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(context, numValueOf3, (Function2) objRememberedValue8, composer, 0);
        CallContacts callContactsRememberCallContacts$lambda$22 = rememberCallContacts$lambda$22(mutableState3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return callContactsRememberCallContacts$lambda$22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberCallContacts$hasAccess(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    private static final boolean rememberCallContacts$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberCallContacts$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState rememberCallContacts$lambda$7$lambda$6() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean rememberCallContacts$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void rememberCallContacts$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int rememberCallContacts$lambda$11(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallContacts$lambda$14$lambda$13(MutableState mutableState, MutableState mutableState2, boolean z) {
        rememberCallContacts$lambda$5(mutableState, z);
        rememberCallContacts$lambda$9(mutableState2, !z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberCallContacts$lambda$18$lambda$17(final Lifecycle lifecycle, final Context context, final String str, final MutableState mutableState, final MutableState mutableState2, final MutableIntState mutableIntState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.wangzan101.mika.calls.ui.CallContactsKt$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                CallContactsKt.rememberCallContacts$lambda$18$lambda$17$lambda$15(context, str, mutableState, mutableState2, mutableIntState, lifecycleOwner, event);
            }
        };
        lifecycle.addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.calls.ui.CallContactsKt$rememberCallContacts$lambda$18$lambda$17$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycle.removeObserver(lifecycleEventObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberCallContacts$lambda$18$lambda$17$lambda$15(Context context, String str, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            rememberCallContacts$lambda$5(mutableState, rememberCallContacts$hasAccess(context, str));
            if (rememberCallContacts$lambda$4(mutableState)) {
                rememberCallContacts$lambda$9(mutableState2, false);
            }
            mutableIntState.setIntValue(rememberCallContacts$lambda$11(mutableIntState) + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallContacts$lambda$20$lambda$19(boolean z, Context context, ManagedActivityResultLauncher managedActivityResultLauncher, String str) {
        if (z) {
            context.startActivity(new Intent(LinkPolicy.APP_DETAILS, Uri.parse("package:" + context.getPackageName())));
        } else {
            managedActivityResultLauncher.launch(str);
        }
        return Unit.INSTANCE;
    }

    private static final CallContacts rememberCallContacts$lambda$22(MutableState<CallContacts> mutableState) {
        return mutableState.getValue();
    }
}
