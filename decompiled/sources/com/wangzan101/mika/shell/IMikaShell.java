package com.wangzan101.mika.shell;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.view.Surface;

/* JADX INFO: loaded from: classes4.dex */
public interface IMikaShell extends IInterface {
    public static final String DESCRIPTOR = "com.wangzan101.mika.shell.IMikaShell";

    public static class Default implements IMikaShell {
        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle appCopyUsers() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle callAudioStats(IBinder iBinder) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int createDisplay(Surface surface, int i, int i2, int i3) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public void destroy() throws RemoteException {
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean dismissDeviceKeyguard() throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int displayOfPackage(String str) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int displayOfPackageInUser(String str, int i) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int displayOfTask(int i) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean enterDeviceCredential(int i, byte[] bArr, int i2) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle finishDisplay(int i, String[] strArr, String[] strArr2) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean flushCallAudio(IBinder iBinder) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public String getAudioMode(String str) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public String getAudioModeInUser(String str, int i) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int[] identity() throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int injectAsciiText(int i, int i2, String str, String str2) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int injectCtrlKey(int i, int i2) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean injectKey(int i, int i2) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean injectStroke(int i, int[] iArr, int[] iArr2, long[] jArr) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean injectTap(int i, int i2, int i3) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean isSystemPackage(String str) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle listFiles(String str, String str2, int i) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public String listPackages(int i) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public String listUsers() throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle mainArrivals(long j) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean moveTask(int i, int i2) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle openCallAudio(int i, IBinder iBinder) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public ParcelFileDescriptor openDevtoolsSocket(String str) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle openFile(String str) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public String packageOfTask(int i) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle probeCallAudio(int i) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public void releaseAll() throws RemoteException {
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public void releaseDisplay(int i) throws RemoteException {
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean resizeDisplay(int i, Surface surface, int i2, int i3, int i4) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int restartApp(int i, String str) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean restoreClip() throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean restoreClipText(String str, String str2) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean revealDeviceCredential() throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean revealDeviceCredentialTap(int i, int i2) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle runCommand(String str) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle runSystemCommand(int i, String str) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public String savedClipText() throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle searchFiles(String str, String str2, String str3, long j, long j2, int i, int i2, int i3) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean setAudioMode(String str, String str2) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean setAudioModeInUser(String str, int i, String str2) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean setAudioMuted(String str, boolean z) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean setAudioMutedInUser(String str, int i, boolean z) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int setClipText(String str) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public Bundle setDeviceFilePolicy(int i, String str, long j, String[] strArr, boolean[] zArr) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public void setRestoreWish(int i) throws RemoteException {
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int startApp(int i, String str) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int startAppInUser(int i, String str, int i2, boolean z) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int startShare(int i, String str, String str2) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int startShareFile(int i, String str, String str2, String str3, String str4) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int startSystemAction(int i, Intent intent, PendingIntent pendingIntent) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int startView(int i, String str, String str2, String str3) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public void stopCallAudio(IBinder iBinder) throws RemoteException {
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public String topActivity(int i) throws RemoteException {
            return null;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int topTaskId(int i) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int userOfTask(int i) throws RemoteException {
            return 0;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean visibleOnMainScreen(String str, int i) throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public boolean wakeDevice() throws RemoteException {
            return false;
        }

        @Override // com.wangzan101.mika.shell.IMikaShell
        public int watchMainScreen(int i) throws RemoteException {
            return 0;
        }
    }

    Bundle appCopyUsers() throws RemoteException;

    Bundle callAudioStats(IBinder iBinder) throws RemoteException;

    int createDisplay(Surface surface, int i, int i2, int i3) throws RemoteException;

    void destroy() throws RemoteException;

    boolean dismissDeviceKeyguard() throws RemoteException;

    int displayOfPackage(String str) throws RemoteException;

    int displayOfPackageInUser(String str, int i) throws RemoteException;

    int displayOfTask(int i) throws RemoteException;

    boolean enterDeviceCredential(int i, byte[] bArr, int i2) throws RemoteException;

    Bundle finishDisplay(int i, String[] strArr, String[] strArr2) throws RemoteException;

    boolean flushCallAudio(IBinder iBinder) throws RemoteException;

    String getAudioMode(String str) throws RemoteException;

    String getAudioModeInUser(String str, int i) throws RemoteException;

    int[] identity() throws RemoteException;

    int injectAsciiText(int i, int i2, String str, String str2) throws RemoteException;

    int injectCtrlKey(int i, int i2) throws RemoteException;

    boolean injectKey(int i, int i2) throws RemoteException;

    boolean injectStroke(int i, int[] iArr, int[] iArr2, long[] jArr) throws RemoteException;

    boolean injectTap(int i, int i2, int i3) throws RemoteException;

    boolean isSystemPackage(String str) throws RemoteException;

    Bundle listFiles(String str, String str2, int i) throws RemoteException;

    String listPackages(int i) throws RemoteException;

    String listUsers() throws RemoteException;

    Bundle mainArrivals(long j) throws RemoteException;

    boolean moveTask(int i, int i2) throws RemoteException;

    Bundle openCallAudio(int i, IBinder iBinder) throws RemoteException;

    ParcelFileDescriptor openDevtoolsSocket(String str) throws RemoteException;

    Bundle openFile(String str) throws RemoteException;

    String packageOfTask(int i) throws RemoteException;

    Bundle probeCallAudio(int i) throws RemoteException;

    void releaseAll() throws RemoteException;

    void releaseDisplay(int i) throws RemoteException;

    boolean resizeDisplay(int i, Surface surface, int i2, int i3, int i4) throws RemoteException;

    int restartApp(int i, String str) throws RemoteException;

    boolean restoreClip() throws RemoteException;

    boolean restoreClipText(String str, String str2) throws RemoteException;

    boolean revealDeviceCredential() throws RemoteException;

    boolean revealDeviceCredentialTap(int i, int i2) throws RemoteException;

    Bundle runCommand(String str) throws RemoteException;

    Bundle runSystemCommand(int i, String str) throws RemoteException;

    String savedClipText() throws RemoteException;

    Bundle searchFiles(String str, String str2, String str3, long j, long j2, int i, int i2, int i3) throws RemoteException;

    boolean setAudioMode(String str, String str2) throws RemoteException;

    boolean setAudioModeInUser(String str, int i, String str2) throws RemoteException;

    boolean setAudioMuted(String str, boolean z) throws RemoteException;

    boolean setAudioMutedInUser(String str, int i, boolean z) throws RemoteException;

    int setClipText(String str) throws RemoteException;

    Bundle setDeviceFilePolicy(int i, String str, long j, String[] strArr, boolean[] zArr) throws RemoteException;

    void setRestoreWish(int i) throws RemoteException;

    int startApp(int i, String str) throws RemoteException;

    int startAppInUser(int i, String str, int i2, boolean z) throws RemoteException;

    int startShare(int i, String str, String str2) throws RemoteException;

    int startShareFile(int i, String str, String str2, String str3, String str4) throws RemoteException;

    int startSystemAction(int i, Intent intent, PendingIntent pendingIntent) throws RemoteException;

    int startView(int i, String str, String str2, String str3) throws RemoteException;

    void stopCallAudio(IBinder iBinder) throws RemoteException;

    String topActivity(int i) throws RemoteException;

    int topTaskId(int i) throws RemoteException;

    int userOfTask(int i) throws RemoteException;

    boolean visibleOnMainScreen(String str, int i) throws RemoteException;

    boolean wakeDevice() throws RemoteException;

    int watchMainScreen(int i) throws RemoteException;

    public static abstract class Stub extends Binder implements IMikaShell {
        static final int TRANSACTION_appCopyUsers = 39;
        static final int TRANSACTION_callAudioStats = 57;
        static final int TRANSACTION_createDisplay = 2;
        static final int TRANSACTION_destroy = 16777115;
        static final int TRANSACTION_dismissDeviceKeyguard = 43;
        static final int TRANSACTION_displayOfPackage = 19;
        static final int TRANSACTION_displayOfPackageInUser = 41;
        static final int TRANSACTION_displayOfTask = 13;
        static final int TRANSACTION_enterDeviceCredential = 44;
        static final int TRANSACTION_finishDisplay = 49;
        static final int TRANSACTION_flushCallAudio = 56;
        static final int TRANSACTION_getAudioMode = 11;
        static final int TRANSACTION_getAudioModeInUser = 45;
        static final int TRANSACTION_identity = 22;
        static final int TRANSACTION_injectAsciiText = 51;
        static final int TRANSACTION_injectCtrlKey = 27;
        static final int TRANSACTION_injectKey = 7;
        static final int TRANSACTION_injectStroke = 35;
        static final int TRANSACTION_injectTap = 8;
        static final int TRANSACTION_isSystemPackage = 30;
        static final int TRANSACTION_listFiles = 58;
        static final int TRANSACTION_listPackages = 29;
        static final int TRANSACTION_listUsers = 28;
        static final int TRANSACTION_mainArrivals = 33;
        static final int TRANSACTION_moveTask = 6;
        static final int TRANSACTION_openCallAudio = 54;
        static final int TRANSACTION_openDevtoolsSocket = 24;
        static final int TRANSACTION_openFile = 59;
        static final int TRANSACTION_packageOfTask = 14;
        static final int TRANSACTION_probeCallAudio = 53;
        static final int TRANSACTION_releaseAll = 23;
        static final int TRANSACTION_releaseDisplay = 3;
        static final int TRANSACTION_resizeDisplay = 63;
        static final int TRANSACTION_restartApp = 10;
        static final int TRANSACTION_restoreClip = 16;
        static final int TRANSACTION_restoreClipText = 21;
        static final int TRANSACTION_revealDeviceCredential = 50;
        static final int TRANSACTION_revealDeviceCredentialTap = 52;
        static final int TRANSACTION_runCommand = 37;
        static final int TRANSACTION_runSystemCommand = 25;
        static final int TRANSACTION_savedClipText = 20;
        static final int TRANSACTION_searchFiles = 60;
        static final int TRANSACTION_setAudioMode = 12;
        static final int TRANSACTION_setAudioModeInUser = 47;
        static final int TRANSACTION_setAudioMuted = 9;
        static final int TRANSACTION_setAudioMutedInUser = 46;
        static final int TRANSACTION_setClipText = 15;
        static final int TRANSACTION_setDeviceFilePolicy = 61;
        static final int TRANSACTION_setRestoreWish = 38;
        static final int TRANSACTION_startApp = 4;
        static final int TRANSACTION_startAppInUser = 40;
        static final int TRANSACTION_startShare = 31;
        static final int TRANSACTION_startShareFile = 62;
        static final int TRANSACTION_startSystemAction = 36;
        static final int TRANSACTION_startView = 18;
        static final int TRANSACTION_stopCallAudio = 55;
        static final int TRANSACTION_topActivity = 26;
        static final int TRANSACTION_topTaskId = 5;
        static final int TRANSACTION_userOfTask = 34;
        static final int TRANSACTION_visibleOnMainScreen = 48;
        static final int TRANSACTION_wakeDevice = 42;
        static final int TRANSACTION_watchMainScreen = 32;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IMikaShell.DESCRIPTOR);
        }

        public static IMikaShell asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IMikaShell.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMikaShell)) {
                return (IMikaShell) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IMikaShell.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMikaShell.DESCRIPTOR);
                return true;
            }
            if (i != 16777115) {
                switch (i) {
                    case 2:
                        int iCreateDisplay = createDisplay((Surface) _Parcel.readTypedObject(parcel, Surface.CREATOR), parcel.readInt(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(iCreateDisplay);
                        break;
                    case 3:
                        releaseDisplay(parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int iStartApp = startApp(parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(iStartApp);
                        break;
                    case 5:
                        int i3 = topTaskId(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(i3);
                        break;
                    case 6:
                        boolean zMoveTask = moveTask(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(zMoveTask ? 1 : 0);
                        break;
                    case 7:
                        boolean zInjectKey = injectKey(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(zInjectKey ? 1 : 0);
                        break;
                    case 8:
                        boolean zInjectTap = injectTap(parcel.readInt(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(zInjectTap ? 1 : 0);
                        break;
                    case 9:
                        boolean audioMuted = setAudioMuted(parcel.readString(), parcel.readInt() != 0);
                        parcel2.writeNoException();
                        parcel2.writeInt(audioMuted ? 1 : 0);
                        break;
                    case 10:
                        int iRestartApp = restartApp(parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(iRestartApp);
                        break;
                    case 11:
                        String audioMode = getAudioMode(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(audioMode);
                        break;
                    case 12:
                        boolean audioMode2 = setAudioMode(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(audioMode2 ? 1 : 0);
                        break;
                    case 13:
                        int iDisplayOfTask = displayOfTask(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(iDisplayOfTask);
                        break;
                    case 14:
                        String strPackageOfTask = packageOfTask(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeString(strPackageOfTask);
                        break;
                    case 15:
                        int clipText = setClipText(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(clipText);
                        break;
                    case 16:
                        boolean zRestoreClip = restoreClip();
                        parcel2.writeNoException();
                        parcel2.writeInt(zRestoreClip ? 1 : 0);
                        break;
                    default:
                        switch (i) {
                            case 18:
                                int iStartView = startView(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeInt(iStartView);
                                break;
                            case 19:
                                int iDisplayOfPackage = displayOfPackage(parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeInt(iDisplayOfPackage);
                                break;
                            case 20:
                                String strSavedClipText = savedClipText();
                                parcel2.writeNoException();
                                parcel2.writeString(strSavedClipText);
                                break;
                            case 21:
                                boolean zRestoreClipText = restoreClipText(parcel.readString(), parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeInt(zRestoreClipText ? 1 : 0);
                                break;
                            case 22:
                                int[] iArrIdentity = identity();
                                parcel2.writeNoException();
                                parcel2.writeIntArray(iArrIdentity);
                                break;
                            case 23:
                                releaseAll();
                                parcel2.writeNoException();
                                break;
                            case 24:
                                ParcelFileDescriptor parcelFileDescriptorOpenDevtoolsSocket = openDevtoolsSocket(parcel.readString());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, parcelFileDescriptorOpenDevtoolsSocket, 1);
                                break;
                            case 25:
                                Bundle bundleRunSystemCommand = runSystemCommand(parcel.readInt(), parcel.readString());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleRunSystemCommand, 1);
                                break;
                            case 26:
                                String str = topActivity(parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeString(str);
                                break;
                            case 27:
                                int iInjectCtrlKey = injectCtrlKey(parcel.readInt(), parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeInt(iInjectCtrlKey);
                                break;
                            case 28:
                                String strListUsers = listUsers();
                                parcel2.writeNoException();
                                parcel2.writeString(strListUsers);
                                break;
                            case TRANSACTION_listPackages /* 29 */:
                                String strListPackages = listPackages(parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeString(strListPackages);
                                break;
                            case 30:
                                boolean zIsSystemPackage = isSystemPackage(parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeInt(zIsSystemPackage ? 1 : 0);
                                break;
                            case 31:
                                int iStartShare = startShare(parcel.readInt(), parcel.readString(), parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeInt(iStartShare);
                                break;
                            case 32:
                                int iWatchMainScreen = watchMainScreen(parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeInt(iWatchMainScreen);
                                break;
                            case 33:
                                Bundle bundleMainArrivals = mainArrivals(parcel.readLong());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleMainArrivals, 1);
                                break;
                            case 34:
                                int iUserOfTask = userOfTask(parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeInt(iUserOfTask);
                                break;
                            case 35:
                                boolean zInjectStroke = injectStroke(parcel.readInt(), parcel.createIntArray(), parcel.createIntArray(), parcel.createLongArray());
                                parcel2.writeNoException();
                                parcel2.writeInt(zInjectStroke ? 1 : 0);
                                break;
                            case 36:
                                int iStartSystemAction = startSystemAction(parcel.readInt(), (Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), (PendingIntent) _Parcel.readTypedObject(parcel, PendingIntent.CREATOR));
                                parcel2.writeNoException();
                                parcel2.writeInt(iStartSystemAction);
                                break;
                            case 37:
                                Bundle bundleRunCommand = runCommand(parcel.readString());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleRunCommand, 1);
                                break;
                            case 38:
                                setRestoreWish(parcel.readInt());
                                parcel2.writeNoException();
                                break;
                            case 39:
                                Bundle bundleAppCopyUsers = appCopyUsers();
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleAppCopyUsers, 1);
                                break;
                            case 40:
                                int iStartAppInUser = startAppInUser(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
                                parcel2.writeNoException();
                                parcel2.writeInt(iStartAppInUser);
                                break;
                            case 41:
                                int iDisplayOfPackageInUser = displayOfPackageInUser(parcel.readString(), parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeInt(iDisplayOfPackageInUser);
                                break;
                            case 42:
                                boolean zWakeDevice = wakeDevice();
                                parcel2.writeNoException();
                                parcel2.writeInt(zWakeDevice ? 1 : 0);
                                break;
                            case 43:
                                boolean zDismissDeviceKeyguard = dismissDeviceKeyguard();
                                parcel2.writeNoException();
                                parcel2.writeInt(zDismissDeviceKeyguard ? 1 : 0);
                                break;
                            case 44:
                                boolean zEnterDeviceCredential = enterDeviceCredential(parcel.readInt(), parcel.createByteArray(), parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeInt(zEnterDeviceCredential ? 1 : 0);
                                break;
                            case 45:
                                String audioModeInUser = getAudioModeInUser(parcel.readString(), parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeString(audioModeInUser);
                                break;
                            case 46:
                                boolean audioMutedInUser = setAudioMutedInUser(parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
                                parcel2.writeNoException();
                                parcel2.writeInt(audioMutedInUser ? 1 : 0);
                                break;
                            case 47:
                                boolean audioModeInUser2 = setAudioModeInUser(parcel.readString(), parcel.readInt(), parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeInt(audioModeInUser2 ? 1 : 0);
                                break;
                            case 48:
                                boolean zVisibleOnMainScreen = visibleOnMainScreen(parcel.readString(), parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeInt(zVisibleOnMainScreen ? 1 : 0);
                                break;
                            case TRANSACTION_finishDisplay /* 49 */:
                                Bundle bundleFinishDisplay = finishDisplay(parcel.readInt(), parcel.createStringArray(), parcel.createStringArray());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleFinishDisplay, 1);
                                break;
                            case 50:
                                boolean zRevealDeviceCredential = revealDeviceCredential();
                                parcel2.writeNoException();
                                parcel2.writeInt(zRevealDeviceCredential ? 1 : 0);
                                break;
                            case TRANSACTION_injectAsciiText /* 51 */:
                                int iInjectAsciiText = injectAsciiText(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeInt(iInjectAsciiText);
                                break;
                            case 52:
                                boolean zRevealDeviceCredentialTap = revealDeviceCredentialTap(parcel.readInt(), parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeInt(zRevealDeviceCredentialTap ? 1 : 0);
                                break;
                            case TRANSACTION_probeCallAudio /* 53 */:
                                Bundle bundleProbeCallAudio = probeCallAudio(parcel.readInt());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleProbeCallAudio, 1);
                                break;
                            case TRANSACTION_openCallAudio /* 54 */:
                                Bundle bundleOpenCallAudio = openCallAudio(parcel.readInt(), parcel.readStrongBinder());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleOpenCallAudio, 1);
                                break;
                            case TRANSACTION_stopCallAudio /* 55 */:
                                stopCallAudio(parcel.readStrongBinder());
                                parcel2.writeNoException();
                                break;
                            case 56:
                                boolean zFlushCallAudio = flushCallAudio(parcel.readStrongBinder());
                                parcel2.writeNoException();
                                parcel2.writeInt(zFlushCallAudio ? 1 : 0);
                                break;
                            case TRANSACTION_callAudioStats /* 57 */:
                                Bundle bundleCallAudioStats = callAudioStats(parcel.readStrongBinder());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleCallAudioStats, 1);
                                break;
                            case TRANSACTION_listFiles /* 58 */:
                                Bundle bundleListFiles = listFiles(parcel.readString(), parcel.readString(), parcel.readInt());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleListFiles, 1);
                                break;
                            case TRANSACTION_openFile /* 59 */:
                                Bundle bundleOpenFile = openFile(parcel.readString());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleOpenFile, 1);
                                break;
                            case 60:
                                Bundle bundleSearchFiles = searchFiles(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, bundleSearchFiles, 1);
                                break;
                            case 61:
                                Bundle deviceFilePolicy = setDeviceFilePolicy(parcel.readInt(), parcel.readString(), parcel.readLong(), parcel.createStringArray(), parcel.createBooleanArray());
                                parcel2.writeNoException();
                                _Parcel.writeTypedObject(parcel2, deviceFilePolicy, 1);
                                break;
                            case TRANSACTION_startShareFile /* 62 */:
                                int iStartShareFile = startShareFile(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                                parcel2.writeNoException();
                                parcel2.writeInt(iStartShareFile);
                                break;
                            case 63:
                                boolean zResizeDisplay = resizeDisplay(parcel.readInt(), (Surface) _Parcel.readTypedObject(parcel, Surface.CREATOR), parcel.readInt(), parcel.readInt(), parcel.readInt());
                                parcel2.writeNoException();
                                parcel2.writeInt(zResizeDisplay ? 1 : 0);
                                break;
                            default:
                                return super.onTransact(i, parcel, parcel2, i2);
                        }
                        break;
                }
            } else {
                destroy();
                parcel2.writeNoException();
            }
            return true;
        }

        private static class Proxy implements IMikaShell {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMikaShell.DESCRIPTOR;
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int createDisplay(Surface surface, int i, int i2, int i3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, surface, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public void releaseDisplay(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int startApp(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int topTaskId(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean moveTask(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean injectKey(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean injectTap(int i, int i2, int i3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean setAudioMuted(String str, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int restartApp(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public String getAudioMode(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean setAudioMode(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int displayOfTask(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public String packageOfTask(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int setClipText(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean restoreClip() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int startView(int i, String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int displayOfPackage(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public String savedClipText() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean restoreClipText(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int[] identity() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public void releaseAll() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public ParcelFileDescriptor openDevtoolsSocket(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ParcelFileDescriptor) _Parcel.readTypedObject(parcelObtain2, ParcelFileDescriptor.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle runSystemCommand(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public String topActivity(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int injectCtrlKey(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public String listUsers() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public String listPackages(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(Stub.TRANSACTION_listPackages, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean isSystemPackage(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(30, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int startShare(int i, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(31, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int watchMainScreen(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle mainArrivals(long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(33, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int userOfTask(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(34, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean injectStroke(int i, int[] iArr, int[] iArr2, long[] jArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeIntArray(iArr2);
                    parcelObtain.writeLongArray(jArr);
                    this.mRemote.transact(35, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int startSystemAction(int i, Intent intent, PendingIntent pendingIntent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    _Parcel.writeTypedObject(parcelObtain, pendingIntent, 0);
                    this.mRemote.transact(36, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle runCommand(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(37, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public void setRestoreWish(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(38, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle appCopyUsers() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(39, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int startAppInUser(int i, String str, int i2, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(40, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int displayOfPackageInUser(String str, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(41, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean wakeDevice() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(42, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean dismissDeviceKeyguard() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(43, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean enterDeviceCredential(int i, byte[] bArr, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(44, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public String getAudioModeInUser(String str, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(45, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean setAudioMutedInUser(String str, int i, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(46, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean setAudioModeInUser(String str, int i, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(47, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean visibleOnMainScreen(String str, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(48, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle finishDisplay(int i, String[] strArr, String[] strArr2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeStringArray(strArr2);
                    this.mRemote.transact(Stub.TRANSACTION_finishDisplay, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean revealDeviceCredential() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(50, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int injectAsciiText(int i, int i2, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(Stub.TRANSACTION_injectAsciiText, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean revealDeviceCredentialTap(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(52, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle probeCallAudio(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(Stub.TRANSACTION_probeCallAudio, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle openCallAudio(int i, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(Stub.TRANSACTION_openCallAudio, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public void stopCallAudio(IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(Stub.TRANSACTION_stopCallAudio, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean flushCallAudio(IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(56, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle callAudioStats(IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(Stub.TRANSACTION_callAudioStats, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle listFiles(String str, String str2, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(Stub.TRANSACTION_listFiles, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle openFile(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_openFile, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle searchFiles(String str, String str2, String str3, long j, long j2, int i, int i2, int i3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.mRemote.transact(60, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public Bundle setDeviceFilePolicy(int i, String str, long j, String[] strArr, boolean[] zArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeBooleanArray(zArr);
                    this.mRemote.transact(61, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public int startShareFile(int i, String str, String str2, String str3, String str4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    this.mRemote.transact(Stub.TRANSACTION_startShareFile, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public boolean resizeDisplay(int i, Surface surface, int i2, int i3, int i4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    _Parcel.writeTypedObject(parcelObtain, surface, 0);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(63, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.wangzan101.mika.shell.IMikaShell
            public void destroy() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(16777115, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t != null) {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            } else {
                parcel.writeInt(0);
            }
        }
    }
}
