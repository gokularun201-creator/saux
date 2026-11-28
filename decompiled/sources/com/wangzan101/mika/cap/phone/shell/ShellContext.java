package com.wangzan101.mika.cap.phone.shell;

import android.app.Application;
import android.app.Instrumentation;
import android.content.AttributionSource;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellContext;", "Landroid/content/ContextWrapper;", "base", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getPackageName", "", "getOpPackageName", "getAttributionSource", "Landroid/content/AttributionSource;", "getApplicationContext", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellContext extends ContextWrapper {
    public static final String SHELL_PACKAGE = "com.android.shell";
    public static final int SHELL_UID = 2000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ShellContext(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private ShellContext(Context context) {
        super(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getPackageName() {
        return SHELL_PACKAGE;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getOpPackageName() {
        return SHELL_PACKAGE;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AttributionSource getAttributionSource() {
        AttributionSource attributionSourceBuild = new AttributionSource.Builder(2000).setPackageName(SHELL_PACKAGE).build();
        Intrinsics.checkNotNullExpressionValue(attributionSourceBuild, "build(...)");
        return attributionSourceBuild;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this;
    }

    /* JADX INFO: compiled from: ShellContext.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0007J\u0014\u0010\n\u001a\u00020\u00012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellContext$Companion;", "", "<init>", "()V", "SHELL_PACKAGE", "", "SHELL_UID", "", "create", "Landroid/content/Context;", "newActivityThread", MainScreenWatch.KEY_AT, "Ljava/lang/Class;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Context create() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, ClassNotFoundException, InvocationTargetException {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke == null) {
                Intrinsics.checkNotNull(cls);
                objInvoke = newActivityThread(cls);
            }
            Object objInvoke2 = cls.getDeclaredMethod("getSystemContext", new Class[0]).invoke(objInvoke, new Object[0]);
            Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type android.content.Context");
            ShellContext shellContext = new ShellContext((Context) objInvoke2, defaultConstructorMarker);
            Field declaredField = cls.getDeclaredField("mInitialApplication");
            declaredField.setAccessible(true);
            if (declaredField.get(objInvoke) == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    Application applicationNewApplication = Instrumentation.newApplication(Application.class, shellContext);
                    Field declaredField2 = cls.getDeclaredField("mInitialApplication");
                    declaredField2.setAccessible(true);
                    declaredField2.set(objInvoke, applicationNewApplication);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
            return shellContext;
        }

        private final Object newActivityThread(Class<?> at) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, InvocationTargetException {
            Constructor<?> declaredConstructor = at.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            Field declaredField = at.getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            declaredField.set(null, objNewInstance);
            Field declaredField2 = at.getDeclaredField("mSystemThread");
            declaredField2.setAccessible(true);
            declaredField2.setBoolean(objNewInstance, true);
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    Constructor<?> declaredConstructor2 = Class.forName("android.app.ConfigurationController").getDeclaredConstructor(Class.forName("android.app.ActivityThreadInternal"));
                    declaredConstructor2.setAccessible(true);
                    Object objNewInstance2 = declaredConstructor2.newInstance(objNewInstance);
                    Field declaredField3 = at.getDeclaredField("mConfigurationController");
                    declaredField3.setAccessible(true);
                    declaredField3.set(objNewInstance, objNewInstance2);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                Class<?> cls = Class.forName("android.app.ActivityThread$AppBindData");
                Constructor<?> declaredConstructor3 = cls.getDeclaredConstructor(new Class[0]);
                declaredConstructor3.setAccessible(true);
                Object objNewInstance3 = declaredConstructor3.newInstance(new Object[0]);
                Field declaredField4 = cls.getDeclaredField("appInfo");
                declaredField4.setAccessible(true);
                ApplicationInfo applicationInfo = new ApplicationInfo();
                applicationInfo.packageName = ShellContext.SHELL_PACKAGE;
                Unit unit = Unit.INSTANCE;
                declaredField4.set(objNewInstance3, applicationInfo);
                Field declaredField5 = at.getDeclaredField("mBoundApplication");
                declaredField5.setAccessible(true);
                declaredField5.set(objNewInstance, objNewInstance3);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            Intrinsics.checkNotNull(objNewInstance);
            return objNewInstance;
        }
    }
}
