package com.wangzan101.mika.cap.phone.shell;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.InputEvent;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import androidx.core.app.NotificationCompat;
import androidx.core.view.InputDeviceCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.DevtoolsSocket;
import com.wangzan101.mika.core.screen.uistate.AppCopies;
import com.wangzan101.mika.core.screen.uistate.PressKeys;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.task.TaskService;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShellService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\t\b\u0007\u0018\u0000 \u0085\u00022\u00020\u0001:\b\u0082\u0002\u0083\u0002\u0084\u0002\u0085\u0002B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u00032\u0006\u0010^\u001a\u00020\u00032\u0006\u0010_\u001a\u00020\u0003H\u0016J0\u0010`\u001a\u00020K2\u0006\u0010a\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u00032\u0006\u0010^\u001a\u00020\u00032\u0006\u0010_\u001a\u00020\u0003H\u0016J\u0010\u0010m\u001a\u00020n2\u0006\u0010a\u001a\u00020\u0003H\u0016J\u0018\u0010o\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u00032\u0006\u0010p\u001a\u00020QH\u0016J\u0018\u0010t\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u00032\u0006\u0010p\u001a\u00020QH\u0016J(\u0010u\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u00032\u0006\u0010p\u001a\u00020Q2\u0006\u0010v\u001a\u00020\u00032\u0006\u0010w\u001a\u00020KH\u0016J\n\u0010x\u001a\u0004\u0018\u00010yH\u0016J.\u0010z\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u00032\b\u0010{\u001a\u0004\u0018\u00010Q2\b\u0010|\u001a\u0004\u0018\u00010Q2\b\u0010p\u001a\u0004\u0018\u00010QH\u0016J \u0010}\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u00032\u0006\u0010p\u001a\u00020Q2\u0006\u0010~\u001a\u00020QH\u0016J1\u0010\u007f\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u00032\u0006\u0010p\u001a\u00020Q2\u0006\u0010|\u001a\u00020Q2\u0007\u0010\u0080\u0001\u001a\u00020Q2\u0006\u0010~\u001a\u00020QH\u0016J'\u0010\u0081\u0001\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u00032\b\u0010\u0082\u0001\u001a\u00030\u0083\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0016J\u0012\u0010\u0086\u0001\u001a\u00020\u00032\u0007\u0010\u0087\u0001\u001a\u00020\u0003H\u0016J\u0011\u0010\u0088\u0001\u001a\u00020\u00032\u0006\u0010p\u001a\u00020QH\u0016J\u0019\u0010\u0089\u0001\u001a\u00020\u00032\u0006\u0010p\u001a\u00020Q2\u0006\u0010v\u001a\u00020\u0003H\u0016J\u0014\u0010\u008a\u0001\u001a\u0004\u0018\u00010Q2\u0007\u0010\u0087\u0001\u001a\u00020\u0003H\u0016J\u0011\u0010\u008b\u0001\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u0003H\u0016J\u0013\u0010\u008c\u0001\u001a\u0004\u0018\u00010Q2\u0006\u0010a\u001a\u00020\u0003H\u0016J\u001a\u0010\u008d\u0001\u001a\u00020K2\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u0003H\u0016J=\u0010\u0090\u0001\u001a\u0004\u0018\u00010y2\u0006\u0010a\u001a\u00020\u00032\u0010\u0010\u0091\u0001\u001a\u000b\u0012\u0004\u0012\u00020Q\u0018\u00010\u0092\u00012\u0010\u0010\u0093\u0001\u001a\u000b\u0012\u0004\u0012\u00020Q\u0018\u00010\u0092\u0001H\u0016¢\u0006\u0003\u0010\u0094\u0001J\u0012\u0010\u009f\u0001\u001a\u00020\u00032\u0007\u0010 \u0001\u001a\u00020\u0003H\u0016J\u0015\u0010¡\u0001\u001a\u0004\u0018\u00010y2\b\u0010¢\u0001\u001a\u00030£\u0001H\u0016J\u0012\u0010¤\u0001\u001a\u00020\u00032\u0007\u0010\u0087\u0001\u001a\u00020\u0003H\u0016J\u001a\u0010¥\u0001\u001a\u00020K2\u0006\u0010a\u001a\u00020\u00032\u0007\u0010¦\u0001\u001a\u00020\u0003H\u0016J\u001a\u0010§\u0001\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u00032\u0007\u0010¦\u0001\u001a\u00020\u0003H\u0016J*\u0010¨\u0001\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u00032\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0006\u0010p\u001a\u00020Q2\u0006\u0010~\u001a\u00020QH\u0017J\u000b\u0010©\u0001\u001a\u0004\u0018\u00010QH\u0016J\u0013\u0010ª\u0001\u001a\u0004\u0018\u00010Q2\u0006\u0010v\u001a\u00020\u0003H\u0016J\u0011\u0010«\u0001\u001a\u00020K2\u0006\u0010p\u001a\u00020QH\u0016J#\u0010¬\u0001\u001a\u00020K2\u0006\u0010a\u001a\u00020\u00032\u0007\u0010\u00ad\u0001\u001a\u00020\u00032\u0007\u0010®\u0001\u001a\u00020\u0003H\u0016J/\u0010¯\u0001\u001a\u00020K2\u0006\u0010a\u001a\u00020\u00032\b\u0010°\u0001\u001a\u00030±\u00012\b\u0010²\u0001\u001a\u00030±\u00012\b\u0010³\u0001\u001a\u00030´\u0001H\u0016J\u0019\u0010µ\u0001\u001a\u00020K2\u0006\u0010p\u001a\u00020Q2\u0006\u0010\u001e\u001a\u00020KH\u0016J!\u0010¶\u0001\u001a\u00020K2\u0006\u0010p\u001a\u00020Q2\u0006\u0010v\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020KH\u0016J\u0007\u0010·\u0001\u001a\u00020nJ\u0013\u0010¸\u0001\u001a\u0004\u0018\u00010Q2\u0006\u0010p\u001a\u00020QH\u0016J\u001b\u0010¹\u0001\u001a\u0004\u0018\u00010Q2\u0006\u0010p\u001a\u00020Q2\u0006\u0010v\u001a\u00020\u0003H\u0016J\u001a\u0010º\u0001\u001a\u00020K2\u0006\u0010p\u001a\u00020Q2\u0007\u0010»\u0001\u001a\u00020QH\u0016J\"\u0010¼\u0001\u001a\u00020K2\u0006\u0010p\u001a\u00020Q2\u0006\u0010v\u001a\u00020\u00032\u0007\u0010»\u0001\u001a\u00020QH\u0016J\u0019\u0010½\u0001\u001a\u00020K2\u0006\u0010p\u001a\u00020Q2\u0006\u0010v\u001a\u00020\u0003H\u0016J\u0011\u0010¾\u0001\u001a\u00020\u00032\u0006\u0010~\u001a\u00020QH\u0016J\t\u0010¿\u0001\u001a\u00020KH\u0016J\u000b\u0010À\u0001\u001a\u0004\u0018\u00010QH\u0016J\u001b\u0010Á\u0001\u001a\u00020K2\u0007\u0010Â\u0001\u001a\u00020Q2\u0007\u0010Ã\u0001\u001a\u00020QH\u0016J1\u0010Ä\u0001\u001a\u00020K2\u0007\u0010Å\u0001\u001a\u00020\u00032\b\u0010Æ\u0001\u001a\u00030Ç\u00012\n\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u00012\u0007\u0010É\u0001\u001a\u00020\u0003H\u0016JM\u0010Ê\u0001\u001a\u00020y2\u0007\u0010Ë\u0001\u001a\u00020\u00032\t\u0010Ì\u0001\u001a\u0004\u0018\u00010Q2\b\u0010Í\u0001\u001a\u00030£\u00012\u0012\u0010Î\u0001\u001a\r\u0012\u0006\b\u0001\u0012\u00020Q\u0018\u00010\u0092\u00012\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Ð\u0001H\u0016¢\u0006\u0003\u0010Ñ\u0001J(\u0010Ò\u0001\u001a\u00020y2\t\u0010Ó\u0001\u001a\u0004\u0018\u00010Q2\t\u0010Ô\u0001\u001a\u0004\u0018\u00010Q2\u0007\u0010Õ\u0001\u001a\u00020\u0003H\u0016JY\u0010Ö\u0001\u001a\u00020y2\t\u0010Ó\u0001\u001a\u0004\u0018\u00010Q2\t\u0010×\u0001\u001a\u0004\u0018\u00010Q2\t\u0010Ø\u0001\u001a\u0004\u0018\u00010Q2\b\u0010Ù\u0001\u001a\u00030£\u00012\b\u0010Ú\u0001\u001a\u00030£\u00012\u0007\u0010Û\u0001\u001a\u00020\u00032\u0007\u0010Ü\u0001\u001a\u00020\u00032\u0007\u0010Ý\u0001\u001a\u00020\u0003H\u0016J\u0014\u0010Þ\u0001\u001a\u00020y2\t\u0010Ó\u0001\u001a\u0004\u0018\u00010QH\u0016J\u0012\u0010ß\u0001\u001a\u00020y2\u0007\u0010»\u0001\u001a\u00020\u0003H\u0016J\u001c\u0010à\u0001\u001a\u00020y2\u0007\u0010»\u0001\u001a\u00020\u00032\b\u0010á\u0001\u001a\u00030â\u0001H\u0016J\u0013\u0010ã\u0001\u001a\u00020n2\b\u0010á\u0001\u001a\u00030â\u0001H\u0016J\u0013\u0010ä\u0001\u001a\u00020K2\b\u0010á\u0001\u001a\u00030â\u0001H\u0016J\u0013\u0010å\u0001\u001a\u00020y2\b\u0010á\u0001\u001a\u00030â\u0001H\u0016J\n\u0010æ\u0001\u001a\u00030±\u0001H\u0016J\u001a\u0010ç\u0001\u001a\u00020y2\u0006\u0010a\u001a\u00020\u00032\u0007\u0010è\u0001\u001a\u00020QH\u0016J\u0012\u0010é\u0001\u001a\u00020y2\u0007\u0010è\u0001\u001a\u00020QH\u0016J\u0012\u0010ð\u0001\u001a\u00020n2\u0007\u0010É\u0001\u001a\u00020\u0003H\u0016J\t\u0010ö\u0001\u001a\u00020KH\u0016J\t\u0010÷\u0001\u001a\u00020KH\u0016J\t\u0010ø\u0001\u001a\u00020KH\u0016J\u001b\u0010ù\u0001\u001a\u00020K2\u0007\u0010\u00ad\u0001\u001a\u00020\u00032\u0007\u0010®\u0001\u001a\u00020\u0003H\u0016J%\u0010ú\u0001\u001a\u00020K2\u0007\u0010û\u0001\u001a\u00020\u00032\b\u0010ü\u0001\u001a\u00030ý\u00012\u0007\u0010þ\u0001\u001a\u00020\u0003H\u0016J\u0014\u0010ÿ\u0001\u001a\u0004\u0018\u00010)2\u0007\u0010×\u0001\u001a\u00020QH\u0016J\t\u0010\u0080\u0002\u001a\u00020nH\u0016J\t\u0010\u0081\u0002\u001a\u00020nH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR0\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010`\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020-X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u00106\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\tR\u0016\u00108\u001a\u0002098\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020=X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020-X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010/R\u0014\u0010B\u001a\u00020-X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010/R\u001c\u0010D\u001a\u0004\u0018\u00010EX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010J\u001a\u00020KX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001c\u0010P\u001a\u0004\u0018\u00010QX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001b\u0010V\u001a\u00020-8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bW\u0010/R\u001b\u0010b\u001a\u00020c8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bf\u0010Y\u001a\u0004\bd\u0010eR)\u0010g\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020i\u0018\u00010h8AX\u0080\u0084\u0002¢\u0006\f\n\u0004\bl\u0010Y\u001a\u0004\bj\u0010kR\u001d\u0010q\u001a\u0004\u0018\u00010-8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bs\u0010Y\u001a\u0004\br\u0010/R2\u0010\u008e\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Q0\u000fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Q`\u0011X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u0013R&\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020Q0\u0096\u00018@X\u0080\u0084\u0002¢\u0006\u000f\n\u0005\b\u0099\u0001\u0010Y\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R \u0010\u009a\u0001\u001a\u00030\u009b\u00018@X\u0080\u0084\u0002¢\u0006\u000f\n\u0005\b\u009e\u0001\u0010Y\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R.\u0010ê\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020n\u0018\u00010ë\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bì\u0001\u0010í\u0001\"\u0006\bî\u0001\u0010ï\u0001R \u0010ñ\u0001\u001a\u00030ò\u00018@X\u0080\u0084\u0002¢\u0006\u000f\n\u0005\bõ\u0001\u0010Y\u001a\u0006\bó\u0001\u0010ô\u0001¨\u0006\u0086\u0002"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "Lcom/wangzan101/mika/shell/IMikaShell$Stub;", "allowedUid", "", "stateDir", "Ljava/io/File;", "<init>", "(ILjava/io/File;)V", "getAllowedUid$app_release", "()I", "context", "Landroid/content/Context;", "getContext$app_release", "()Landroid/content/Context;", "displays", "Ljava/util/HashMap;", "Landroid/hardware/display/VirtualDisplay;", "Lkotlin/collections/HashMap;", "getDisplays$app_release", "()Ljava/util/HashMap;", "orientationWatch", "Lcom/wangzan101/mika/cap/phone/shell/DisplayOrientationWatch;", "getOrientationWatch$app_release", "()Lcom/wangzan101/mika/cap/phone/shell/DisplayOrientationWatch;", "setOrientationWatch$app_release", "(Lcom/wangzan101/mika/cap/phone/shell/DisplayOrientationWatch;)V", "requestedOrientations", "Ljava/util/concurrent/ConcurrentHashMap;", "getRequestedOrientations$app_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "muted", "Lcom/wangzan101/mika/cap/phone/shell/AudioMuteLedger;", "getMuted$app_release", "()Lcom/wangzan101/mika/cap/phone/shell/AudioMuteLedger;", "callAudio", "Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio;", "getCallAudio$app_release", "()Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio;", "returnedCallPipes", "Ljava/lang/ThreadLocal;", "", "Landroid/os/ParcelFileDescriptor;", "getReturnedCallPipes$app_release", "()Ljava/lang/ThreadLocal;", "filePolicyLock", "", "getFilePolicyLock$app_release", "()Ljava/lang/Object;", "filePolicy", "Lcom/wangzan101/mika/cap/phone/shell/ShellService$FilePolicyState;", "getFilePolicy$app_release", "()Lcom/wangzan101/mika/cap/phone/shell/ShellService$FilePolicyState;", "setFilePolicy$app_release", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService$FilePolicyState;)V", "myUser", "getMyUser$app_release", "displayManager", "Landroid/hardware/display/DisplayManager;", "getDisplayManager$app_release", "()Landroid/hardware/display/DisplayManager;", "clipboard", "Lcom/wangzan101/mika/cap/phone/shell/ShellClipboard;", "getClipboard$app_release", "()Lcom/wangzan101/mika/cap/phone/shell/ShellClipboard;", "clipLock", "getClipLock$app_release", "launchLock", "getLaunchLock$app_release", "savedClip", "Landroid/content/ClipData;", "getSavedClip$app_release", "()Landroid/content/ClipData;", "setSavedClip$app_release", "(Landroid/content/ClipData;)V", "clipSaved", "", "getClipSaved$app_release", "()Z", "setClipSaved$app_release", "(Z)V", "ourText", "", "getOurText$app_release", "()Ljava/lang/String;", "setOurText$app_release", "(Ljava/lang/String;)V", "taskManager", "getTaskManager$app_release", "taskManager$delegate", "Lkotlin/Lazy;", "createDisplay", "surface", "Landroid/view/Surface;", "width", "height", "dpi", "resizeDisplay", "displayId", "awake", "Lcom/wangzan101/mika/cap/phone/shell/DisplayAwake;", "getAwake$app_release", "()Lcom/wangzan101/mika/cap/phone/shell/DisplayAwake;", "awake$delegate", "userActivity", "Lkotlin/Pair;", "Ljava/lang/reflect/Method;", "getUserActivity$app_release", "()Lkotlin/Pair;", "userActivity$delegate", "releaseDisplay", "", "startApp", "packageName", "launcherApps", "getLauncherApps$app_release", "launcherApps$delegate", "restartApp", "startAppInUser", "userId", "cold", "appCopyUsers", "Landroid/os/Bundle;", "startView", "action", "uri", "startShare", "text", "startShareFile", "mime", "startSystemAction", "intent", "Landroid/content/Intent;", "asMika", "Landroid/app/PendingIntent;", "displayOfTask", "taskId", "displayOfPackage", "displayOfPackageInUser", "packageOfTask", "topTaskId", "topActivity", "moveTask", AppsAfterTask.KEY_KEPT, "getKept$app_release", "finishDisplay", "keep", "", AppAfterTask.CLOSE, "(I[Ljava/lang/String;[Ljava/lang/String;)Landroid/os/Bundle;", "ownPackages", "", "getOwnPackages$app_release", "()Ljava/util/Set;", "ownPackages$delegate", "mainWatch", "Lcom/wangzan101/mika/cap/phone/shell/MainScreenWatch;", "getMainWatch$app_release", "()Lcom/wangzan101/mika/cap/phone/shell/MainScreenWatch;", "mainWatch$delegate", "watchMainScreen", "windowMs", "mainArrivals", "sinceUptimeMs", "", "userOfTask", "injectKey", "keyCode", "injectCtrlKey", "injectAsciiText", "listUsers", "listPackages", "isSystemPackage", "injectTap", "x", "y", "injectStroke", "xs", "", "ys", "times", "", "setAudioMuted", "setAudioMutedInUser", "recoverMuted", "getAudioMode", "getAudioModeInUser", "setAudioMode", "mode", "setAudioModeInUser", "visibleOnMainScreen", "setClipText", "restoreClip", "savedClipText", "restoreClipText", "original", "ours", "onTransact", "code", McpCategory.DATA, "Landroid/os/Parcel;", TaskService.KEY_REPLY, "flags", "setDeviceFilePolicy", "protocol", "session", "revision", "roots", "recursive", "", "(ILjava/lang/String;J[Ljava/lang/String;[Z)Landroid/os/Bundle;", "listFiles", "path", "afterName", "limit", "searchFiles", "name", "extension", "modifiedAfter", "modifiedBefore", "maxDepth", "maxEntries", "timeoutMs", "openFile", "probeCallAudio", "openCallAudio", "owner", "Landroid/os/IBinder;", "stopCallAudio", "flushCallAudio", "callAudioStats", "identity", "runSystemCommand", "command", "runCommand", "onRestoreWish", "Lkotlin/Function1;", "getOnRestoreWish", "()Lkotlin/jvm/functions/Function1;", "setOnRestoreWish", "(Lkotlin/jvm/functions/Function1;)V", "setRestoreWish", "deviceUnlock", "Lcom/wangzan101/mika/cap/phone/shell/DeviceUnlockInput;", "getDeviceUnlock$app_release", "()Lcom/wangzan101/mika/cap/phone/shell/DeviceUnlockInput;", "deviceUnlock$delegate", "wakeDevice", "dismissDeviceKeyguard", "revealDeviceCredential", "revealDeviceCredentialTap", "enterDeviceCredential", "kind", "credential", "", "clear", "openDevtoolsSocket", "releaseAll", "destroy", "FilePolicyState", "Sorting", "Behind", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellService extends IMikaShell.Stub {
    public static final int ACTIVITY_TYPE_STANDARD = 1;
    public static final int ACTIVITY_TYPE_UNDEFINED = 0;
    public static final int CLIP_FAILED = 2;
    public static final String CLIP_LABEL = "Mika";
    public static final int CLIP_SET = 0;
    public static final int CLIP_UNREADABLE = 1;
    public static final long CMD_TIMEOUT_S = 10;
    public static final int COMMAND_OUTPUT_MAX = 65536;
    public static final String EXTRA_IS_SENSITIVE = "android.content.extra.IS_SENSITIVE";
    public static final String EXTRA_SUPPRESS_CLIPBOARD_OVERLAY = "com.android.systemui.SUPPRESS_CLIPBOARD_OVERLAY";
    public static final int FLAG_ALWAYS_UNLOCKED = 4096;
    public static final int FLAG_DESTROY_CONTENT_ON_REMOVAL = 256;
    public static final int FLAG_OWN_CONTENT_ONLY = 8;
    public static final int FLAG_OWN_DISPLAY_GROUP = 2048;
    public static final int FLAG_OWN_FOCUS = 16384;
    public static final int FLAG_PUBLIC = 1;
    public static final int FLAG_ROTATES_WITH_CONTENT = 128;
    public static final int FLAG_STEAL_TOP_FOCUS_DISABLED = 65536;
    public static final int FLAG_SUPPORTS_TOUCH = 64;
    public static final int FLAG_TOUCH_FEEDBACK_DISABLED = 8192;
    public static final int FLAG_TRUSTED = 1024;
    public static final int IME_POLICY = 0;
    public static final int INJECT_MODE_ASYNC = 0;
    public static final int INJECT_MODE_WAIT_FOR_FINISH = 2;
    public static final int INJECT_MODE_WAIT_FOR_RESULT = 1;
    public static final String KEY_COPY_SUMMARY = "summary";
    public static final String KEY_COPY_USERS = "users";
    public static final int MAX_TASKS = 100;
    public static final String OPSTR_READ_CLIPBOARD = "android:read_clipboard";
    public static final int PER_USER_RANGE = 100000;
    public static final int PROFILE_API_VISIBILITY_HIDDEN = 1;
    public static final long READER_JOIN_MS = 1000;
    public static final String READ_CLIPBOARD_IN_BACKGROUND = "android.permission.READ_CLIPBOARD_IN_BACKGROUND";
    public static final int START_ERROR = 3;
    public static final int START_INVALID_LINK = 6;
    public static final int START_IN_USE_BY_OTHER = 7;
    public static final int START_IN_USE_ON_MAIN = 1;
    public static final int START_NOT_FOUND = 2;
    public static final int START_OK = 0;
    public static final int START_OK_COLD_IGNORED = 4;
    public static final int START_UNRESOLVED = 5;
    public static final int START_USER_NOT_ALLOWED = 8;
    public static final long STROKE_MAX_MS = 10000;
    public static final int STROKE_MAX_POINTS = 1024;
    public static final String TAG = "MikaShell";
    public static final long TAP_MS = 50;
    public static final int USER_CURRENT = -2;
    public static final int VIRTUAL_KEYBOARD = -1;
    private final int allowedUid;

    /* JADX INFO: renamed from: awake$delegate, reason: from kotlin metadata */
    private final Lazy awake;
    private final ShellCallAudio callAudio;
    private final Object clipLock;
    private boolean clipSaved;
    private final ShellClipboard clipboard;
    private final Context context;

    /* JADX INFO: renamed from: deviceUnlock$delegate, reason: from kotlin metadata */
    private final Lazy deviceUnlock;
    private final DisplayManager displayManager;
    private final HashMap<Integer, VirtualDisplay> displays;
    private volatile FilePolicyState filePolicy;
    private final Object filePolicyLock;
    private final HashMap<Integer, String> kept;
    private final Object launchLock;

    /* JADX INFO: renamed from: launcherApps$delegate, reason: from kotlin metadata */
    private final Lazy launcherApps;

    /* JADX INFO: renamed from: mainWatch$delegate, reason: from kotlin metadata */
    private final Lazy mainWatch;
    private final AudioMuteLedger muted;
    private final int myUser;
    private volatile Function1<? super Integer, Unit> onRestoreWish;
    private DisplayOrientationWatch orientationWatch;
    private String ourText;

    /* JADX INFO: renamed from: ownPackages$delegate, reason: from kotlin metadata */
    private final Lazy ownPackages;
    private final ConcurrentHashMap<Integer, Integer> requestedOrientations;
    private final ThreadLocal<List<ParcelFileDescriptor>> returnedCallPipes;
    private ClipData savedClip;

    /* JADX INFO: renamed from: taskManager$delegate, reason: from kotlin metadata */
    private final Lazy taskManager;

    /* JADX INFO: renamed from: userActivity$delegate, reason: from kotlin metadata */
    private final Lazy userActivity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex MODE_RE = new Regex("[a-z_]+");
    private static final Lazy<Class<?>> TASK_INFO$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ShellService.TASK_INFO_delegate$lambda$121();
        }
    });
    private static final Lazy<Class<?>> WCT$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ShellService.WCT_delegate$lambda$122();
        }
    });

    /* JADX INFO: compiled from: ShellService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellService$Behind;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "HIDDEN", "UNSUPPORTED", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Behind {
        OK,
        HIDDEN,
        UNSUPPORTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Behind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ShellService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ShellClip.Read.values().length];
            try {
                iArr[ShellClip.Read.Unreadable.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShellClip.Read.Empty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShellClip.Read.Has.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ShellClip.Restore.values().length];
            try {
                iArr2[ShellClip.Restore.PutBack.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ShellClip.Restore.Clear.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ShellClip.Restore.Leave.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: getAllowedUid$app_release, reason: from getter */
    public final int getAllowedUid() {
        return this.allowedUid;
    }

    public /* synthetic */ ShellService(int i, File file, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? new File("/data/local/tmp") : file);
    }

    public ShellService(int i, File stateDir) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(stateDir, "stateDir");
        this.allowedUid = i;
        Context contextCreate = ShellContext.INSTANCE.create();
        this.context = contextCreate;
        this.displays = new HashMap<>();
        this.requestedOrientations = new ConcurrentHashMap<>();
        this.muted = new AudioMuteLedger(new File(stateDir, "mika_audio_mute_" + i));
        this.callAudio = new ShellCallAudio(contextCreate);
        this.returnedCallPipes = new ThreadLocal<>();
        this.filePolicyLock = new Object();
        this.myUser = i / 100000;
        Constructor declaredConstructor = DisplayManager.class.getDeclaredConstructor(Context.class);
        declaredConstructor.setAccessible(true);
        Object objNewInstance = declaredConstructor.newInstance(contextCreate);
        Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
        this.displayManager = (DisplayManager) objNewInstance;
        this.clipboard = new ShellClipboard(contextCreate);
        this.clipLock = new Object();
        this.launchLock = new Object();
        this.taskManager = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.taskManager_delegate$lambda$1();
            }
        });
        this.awake = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.awake_delegate$lambda$9(this.f$0);
            }
        });
        this.userActivity = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.userActivity_delegate$lambda$12(this.f$0);
            }
        });
        this.launcherApps = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.launcherApps_delegate$lambda$17(this.f$0);
            }
        });
        this.kept = new HashMap<>();
        this.ownPackages = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.ownPackages_delegate$lambda$60(this.f$0);
            }
        });
        this.mainWatch = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.mainWatch_delegate$lambda$62(this.f$0);
            }
        });
        this.deviceUnlock = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.deviceUnlock_delegate$lambda$108(this.f$0);
            }
        });
    }

    /* JADX INFO: renamed from: getContext$app_release, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final HashMap<Integer, VirtualDisplay> getDisplays$app_release() {
        return this.displays;
    }

    /* JADX INFO: renamed from: getOrientationWatch$app_release, reason: from getter */
    public final DisplayOrientationWatch getOrientationWatch() {
        return this.orientationWatch;
    }

    public final void setOrientationWatch$app_release(DisplayOrientationWatch displayOrientationWatch) {
        this.orientationWatch = displayOrientationWatch;
    }

    public final ConcurrentHashMap<Integer, Integer> getRequestedOrientations$app_release() {
        return this.requestedOrientations;
    }

    /* JADX INFO: renamed from: getMuted$app_release, reason: from getter */
    public final AudioMuteLedger getMuted() {
        return this.muted;
    }

    /* JADX INFO: renamed from: getCallAudio$app_release, reason: from getter */
    public final ShellCallAudio getCallAudio() {
        return this.callAudio;
    }

    /* JADX INFO: compiled from: ShellService.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellService$FilePolicyState;", "", "session", "", "revision", "", "roots", "", "recursive", "", "policy", "Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy;", "<init>", "(Ljava/lang/String;JLjava/util/List;Ljava/util/List;Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy;)V", "getSession", "()Ljava/lang/String;", "getRevision", "()J", "getRoots", "()Ljava/util/List;", "getRecursive", "getPolicy", "()Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FilePolicyState {
        public static final int $stable = 8;
        private final DeviceFilePolicy policy;
        private final List<Boolean> recursive;
        private final long revision;
        private final List<String> roots;
        private final String session;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FilePolicyState copy$default(FilePolicyState filePolicyState, String str, long j, List list, List list2, DeviceFilePolicy deviceFilePolicy, int i, Object obj) {
            if ((i & 1) != 0) {
                str = filePolicyState.session;
            }
            if ((i & 2) != 0) {
                j = filePolicyState.revision;
            }
            long j2 = j;
            if ((i & 4) != 0) {
                list = filePolicyState.roots;
            }
            List list3 = list;
            if ((i & 8) != 0) {
                list2 = filePolicyState.recursive;
            }
            List list4 = list2;
            if ((i & 16) != 0) {
                deviceFilePolicy = filePolicyState.policy;
            }
            return filePolicyState.copy(str, j2, list3, list4, deviceFilePolicy);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSession() {
            return this.session;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getRevision() {
            return this.revision;
        }

        public final List<String> component3() {
            return this.roots;
        }

        public final List<Boolean> component4() {
            return this.recursive;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final DeviceFilePolicy getPolicy() {
            return this.policy;
        }

        public final FilePolicyState copy(String session, long revision, List<String> roots, List<Boolean> recursive, DeviceFilePolicy policy) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(roots, "roots");
            Intrinsics.checkNotNullParameter(recursive, "recursive");
            Intrinsics.checkNotNullParameter(policy, "policy");
            return new FilePolicyState(session, revision, roots, recursive, policy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FilePolicyState)) {
                return false;
            }
            FilePolicyState filePolicyState = (FilePolicyState) other;
            return Intrinsics.areEqual(this.session, filePolicyState.session) && this.revision == filePolicyState.revision && Intrinsics.areEqual(this.roots, filePolicyState.roots) && Intrinsics.areEqual(this.recursive, filePolicyState.recursive) && Intrinsics.areEqual(this.policy, filePolicyState.policy);
        }

        public int hashCode() {
            return (((((((this.session.hashCode() * 31) + Long.hashCode(this.revision)) * 31) + this.roots.hashCode()) * 31) + this.recursive.hashCode()) * 31) + this.policy.hashCode();
        }

        public String toString() {
            return "FilePolicyState(session=" + this.session + ", revision=" + this.revision + ", roots=" + this.roots + ", recursive=" + this.recursive + ", policy=" + this.policy + ")";
        }

        public FilePolicyState(String session, long j, List<String> roots, List<Boolean> recursive, DeviceFilePolicy policy) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(roots, "roots");
            Intrinsics.checkNotNullParameter(recursive, "recursive");
            Intrinsics.checkNotNullParameter(policy, "policy");
            this.session = session;
            this.revision = j;
            this.roots = roots;
            this.recursive = recursive;
            this.policy = policy;
        }

        public final DeviceFilePolicy getPolicy() {
            return this.policy;
        }

        public final List<Boolean> getRecursive() {
            return this.recursive;
        }

        public final long getRevision() {
            return this.revision;
        }

        public final List<String> getRoots() {
            return this.roots;
        }

        public final String getSession() {
            return this.session;
        }
    }

    public final ThreadLocal<List<ParcelFileDescriptor>> getReturnedCallPipes$app_release() {
        return this.returnedCallPipes;
    }

    /* JADX INFO: renamed from: getFilePolicyLock$app_release, reason: from getter */
    public final Object getFilePolicyLock() {
        return this.filePolicyLock;
    }

    /* JADX INFO: renamed from: getFilePolicy$app_release, reason: from getter */
    public final FilePolicyState getFilePolicy() {
        return this.filePolicy;
    }

    public final void setFilePolicy$app_release(FilePolicyState filePolicyState) {
        this.filePolicy = filePolicyState;
    }

    /* JADX INFO: renamed from: getMyUser$app_release, reason: from getter */
    public final int getMyUser() {
        return this.myUser;
    }

    /* JADX INFO: renamed from: getDisplayManager$app_release, reason: from getter */
    public final DisplayManager getDisplayManager() {
        return this.displayManager;
    }

    /* JADX INFO: renamed from: getClipboard$app_release, reason: from getter */
    public final ShellClipboard getClipboard() {
        return this.clipboard;
    }

    /* JADX INFO: renamed from: getClipLock$app_release, reason: from getter */
    public final Object getClipLock() {
        return this.clipLock;
    }

    /* JADX INFO: renamed from: getLaunchLock$app_release, reason: from getter */
    public final Object getLaunchLock() {
        return this.launchLock;
    }

    /* JADX INFO: renamed from: getSavedClip$app_release, reason: from getter */
    public final ClipData getSavedClip() {
        return this.savedClip;
    }

    public final void setSavedClip$app_release(ClipData clipData) {
        this.savedClip = clipData;
    }

    /* JADX INFO: renamed from: getClipSaved$app_release, reason: from getter */
    public final boolean getClipSaved() {
        return this.clipSaved;
    }

    public final void setClipSaved$app_release(boolean z) {
        this.clipSaved = z;
    }

    /* JADX INFO: renamed from: getOurText$app_release, reason: from getter */
    public final String getOurText() {
        return this.ourText;
    }

    public final void setOurText$app_release(String str) {
        this.ourText = str;
    }

    public final Object getTaskManager$app_release() {
        return this.taskManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object taskManager_delegate$lambda$1() throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Class.forName("android.app.ActivityTaskManager").getMethod("getService", new Class[0]).invoke(null, new Object[0]);
        Intrinsics.checkNotNull(objInvoke);
        return objInvoke;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int createDisplay(Surface surface, int width, int height, int dpi) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        try {
            return ShellDisplayOpsKt.createVirtualDisplay(this, surface, width, height, dpi, true);
        } catch (Throwable th) {
            int iCreateVirtualDisplay = -1;
            if (!INSTANCE.retryWithoutTrust$app_release(th)) {
                Log.e(TAG, "createDisplay failed", th);
            } else {
                Log.w(TAG, "createDisplay without trusted display flags, retrying", th);
                try {
                    iCreateVirtualDisplay = ShellDisplayOpsKt.createVirtualDisplay(this, surface, width, height, dpi, false);
                } catch (Throwable th2) {
                    Log.e(TAG, "createDisplay failed", th2);
                }
            }
            return iCreateVirtualDisplay;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean resizeDisplay(int displayId, Surface surface, int width, int height, int dpi) {
        boolean z;
        Intrinsics.checkNotNullParameter(surface, "surface");
        synchronized (this.displays) {
            VirtualDisplay virtualDisplay = this.displays.get(Integer.valueOf(displayId));
            z = false;
            if (virtualDisplay != null && 1 <= width && width < 4097 && 1 <= height && height < 4097 && 72 <= dpi && dpi < 1001 && surface.isValid()) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                virtualDisplay.getDisplay().getRealMetrics(displayMetrics);
                Display.Mode mode = virtualDisplay.getDisplay().getMode();
                Surface surface2 = virtualDisplay.getSurface();
                try {
                    virtualDisplay.resize(width, height, dpi);
                    virtualDisplay.setSurface(surface);
                    if (surface2 != null) {
                        surface2.release();
                    }
                    z = true;
                } catch (Exception e) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        virtualDisplay.resize(mode.getPhysicalWidth(), mode.getPhysicalHeight(), displayMetrics.densityDpi);
                        virtualDisplay.setSurface(surface2);
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    Log.w(TAG, "resizeDisplay failed", e);
                }
            }
        }
        return z;
    }

    public final DisplayAwake getAwake$app_release() {
        return (DisplayAwake) this.awake.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayAwake awake_delegate$lambda$9(ShellService shellService) {
        final ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda7
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ShellService.awake_delegate$lambda$9$lambda$6(runnable);
            }
        });
        return new DisplayAwake(new ShellService$awake$2$1(shellService), new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShellService.awake_delegate$lambda$9$lambda$8(scheduledExecutorServiceNewSingleThreadScheduledExecutor, (Runnable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread awake_delegate$lambda$9$lambda$6(Runnable runnable) {
        Thread thread = new Thread(runnable, "mika-display-awake");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0 awake_delegate$lambda$9$lambda$8(ScheduledExecutorService scheduledExecutorService, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        final ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = scheduledExecutorService.scheduleWithFixedDelay(r, 0L, 4000L, TimeUnit.MILLISECONDS);
        return new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellService.awake_delegate$lambda$9$lambda$8$lambda$7(scheduledFutureScheduleWithFixedDelay);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit awake_delegate$lambda$9$lambda$8$lambda$7(ScheduledFuture scheduledFuture) {
        scheduledFuture.cancel(false);
        return Unit.INSTANCE;
    }

    public final Pair<Object, Method> getUserActivity$app_release() {
        return (Pair) this.userActivity.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair userActivity_delegate$lambda$12(ShellService shellService) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objInvoke = Class.forName("android.os.IPowerManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "power"));
            Intrinsics.checkNotNull(objInvoke);
            Method methodUserActivityMethod = DisplayAwake.INSTANCE.userActivityMethod(objInvoke.getClass());
            if (methodUserActivityMethod != null) {
                objM9749constructorimpl = Result.m9749constructorimpl(TuplesKt.to(objInvoke, methodUserActivityMethod));
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl != null) {
                    Log.w(TAG, "display keep-awake unavailable: " + thM9752exceptionOrNullimpl.getMessage());
                }
                return (Pair) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            }
            throw new IllegalStateException("no per-display userActivity".toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void releaseDisplay(int displayId) {
        Pair pair;
        getAwake$app_release().stop(displayId);
        synchronized (this.displays) {
            VirtualDisplay virtualDisplayRemove = this.displays.remove(Integer.valueOf(displayId));
            DisplayOrientationWatch displayOrientationWatch = null;
            if (this.displays.isEmpty()) {
                DisplayOrientationWatch displayOrientationWatch2 = this.orientationWatch;
                this.orientationWatch = null;
                displayOrientationWatch = displayOrientationWatch2;
            }
            pair = TuplesKt.to(virtualDisplayRemove, displayOrientationWatch);
        }
        VirtualDisplay virtualDisplay = (VirtualDisplay) pair.component1();
        DisplayOrientationWatch displayOrientationWatch3 = (DisplayOrientationWatch) pair.component2();
        if (displayOrientationWatch3 != null) {
            displayOrientationWatch3.close();
        }
        if (displayOrientationWatch3 != null) {
            this.requestedOrientations.clear();
        }
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startApp(int displayId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return ShellLaunchOpsKt.start(this, displayId, packageName, this.myUser);
    }

    public final Object getLauncherApps$app_release() {
        return this.launcherApps.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object launcherApps_delegate$lambda$17(ShellService shellService) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Class.forName("android.content.pm.ILauncherApps$Stub").getMethod("asInterface", IBinder.class).invoke(null, Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "launcherapps")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(TAG, "launcherapps service unavailable", thM9752exceptionOrNullimpl);
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int restartApp(int displayId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return ShellLaunchOpsKt.restart(this, displayId, packageName, this.myUser);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startAppInUser(int displayId, String packageName, int userId, boolean cold) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (userId == this.myUser) {
            return cold ? restartApp(displayId, packageName) : startApp(displayId, packageName);
        }
        if (!ShellDisplayOpsKt.ownDisplay(this, displayId)) {
            return 3;
        }
        List<Integer> listUsable = null;
        try {
            List<AppCopies.User> listUsers = ShellLaunchOpsKt.users(this);
            if (listUsers != null) {
                listUsable = AppCopies.INSTANCE.usable(this.myUser, listUsers);
            }
        } catch (Throwable th) {
            Log.e(TAG, "cannot read users", th);
        }
        if (listUsable == null) {
            return 3;
        }
        if (listUsable.contains(Integer.valueOf(userId))) {
            return cold ? ShellLaunchOpsKt.restart(this, displayId, packageName, userId) : ShellLaunchOpsKt.start(this, displayId, packageName, userId);
        }
        Log.w(TAG, "refused to start " + packageName + " in user " + userId);
        return 8;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle appCopyUsers() {
        try {
            List<AppCopies.User> listUsers = ShellLaunchOpsKt.users(this);
            if (listUsers == null) {
                return null;
            }
            Bundle bundle = new Bundle();
            bundle.putIntArray(KEY_COPY_USERS, CollectionsKt.toIntArray(AppCopies.INSTANCE.usable(this.myUser, listUsers)));
            bundle.putString(KEY_COPY_SUMMARY, AppCopies.INSTANCE.summary(this.myUser, listUsers));
            return bundle;
        } catch (Throwable th) {
            Log.e(TAG, "appCopyUsers failed", th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startView(int displayId, String action, String uri, String packageName) {
        ?? r5;
        String str;
        Intent intent;
        int i;
        List listPlus;
        SpreadBuilder spreadBuilder;
        List listEmptyList;
        synchronized (this.launchLock) {
            int i2 = 3;
            if (!ShellDisplayOpsKt.ownDisplay(this, displayId)) {
                return 3;
            }
            Integer numRefuse = ShellLinks.INSTANCE.refuse(action, uri, packageName);
            if (numRefuse != null) {
                return numRefuse.intValue();
            }
            Intent intentAddFlags = new Intent(action == null ? "android.intent.action.VIEW" : action).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            if (uri != null) {
                intentAddFlags.setData(Uri.parse(uri));
            }
            if (packageName != null) {
                intentAddFlags.setPackage(packageName);
            }
            if (action == null) {
                intentAddFlags.addCategory("android.intent.category.BROWSABLE");
            }
            String str2 = null;
            List<Pair<String, String>> listActivitiesFor = ShellLaunchOpsKt.activitiesFor(this, intentAddFlags, null);
            if (listActivitiesFor == null) {
                return 3;
            }
            char c = 5;
            if (listActivitiesFor.isEmpty()) {
                return 5;
            }
            try {
                List<Object> listTasksOn = ShellTaskOpsKt.tasksOn(this, 0);
                ArrayList arrayList = new ArrayList();
                Iterator it = listTasksOn.iterator();
                while (it.hasNext()) {
                    CollectionsKt.addAll(arrayList, ShellLaunchOpsKt.packagesOf(this, it.next()));
                }
                Set<String> set = CollectionsKt.toSet(arrayList);
                ShellLinks shellLinks = ShellLinks.INSTANCE;
                List<Pair<String, String>> list = listActivitiesFor;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Pair) it2.next()).getFirst());
                }
                if (shellLinks.inUse(CollectionsKt.distinct(arrayList2), set)) {
                    return 1;
                }
                List<Pair<String, String>> list2 = listActivitiesFor;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add((String) ((Pair) it3.next()).getFirst());
                }
                if (ShellLaunchOpsKt.onOtherOwnDisplay$default(this, CollectionsKt.distinct(arrayList3), displayId, null, 4, null)) {
                    return 7;
                }
                Pair pair = (Pair) CollectionsKt.singleOrNull((List) listActivitiesFor);
                if (pair != null) {
                    intentAddFlags.setComponent(new ComponentName((String) pair.component1(), (String) pair.component2()));
                }
                Bundle bundle = ActivityOptions.makeBasic().setLaunchDisplayId(displayId).toBundle();
                try {
                    Method[] methods = getTaskManager$app_release().getClass().getMethods();
                    Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                    Method[] methodArr = methods;
                    int length = methodArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            Method method = methodArr[i3];
                            Method method2 = method;
                            try {
                                boolean zAreEqual = Intrinsics.areEqual(method2.getName(), "startActivityAsUser");
                                r5 = zAreEqual;
                                if (zAreEqual) {
                                    r5 = 12;
                                    if (method2.getParameterTypes().length == 12) {
                                        Object objInvoke = method.invoke(getTaskManager$app_release(), null, ShellContext.SHELL_PACKAGE, null, intentAddFlags, null, null, null, 0, 0, null, bundle, -2);
                                        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                                        int iIntValue = ((Integer) objInvoke).intValue();
                                        if (iIntValue < 0) {
                                            Log.w(TAG, "startActivityAsUser(link) -> " + iIntValue);
                                        }
                                        if (iIntValue >= 0) {
                                            i = 0;
                                            break;
                                        }
                                        return i2;
                                    }
                                }
                                try {
                                    str = str2;
                                    intent = intentAddFlags;
                                    i3++;
                                    c = 5;
                                    str2 = str;
                                    intentAddFlags = intent;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                str = str2;
                                intent = intentAddFlags;
                                r5 = 5;
                            }
                        } else {
                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                        }
                        Log.w(TAG, "startActivityAsUser unavailable, falling back to am start", th);
                        ComponentName component = intent.getComponent();
                        if (component != null) {
                            i = 0;
                            listPlus = CollectionsKt.listOf((Object[]) new String[]{"-n", component.flattenToShortString()});
                            if (listPlus != null) {
                                spreadBuilder = new SpreadBuilder(r5);
                                spreadBuilder.add("am");
                                spreadBuilder.add(RootControl.KEY_START);
                                spreadBuilder.add("--display");
                                spreadBuilder.add(String.valueOf(displayId));
                                spreadBuilder.addSpread(listPlus.toArray(new String[i]));
                                if (ShellExecOpsKt.exec(this, (String[]) spreadBuilder.toArray(new String[spreadBuilder.size()])) == 0) {
                                    break;
                                }
                            }
                            return i2;
                        }
                        i = 0;
                        String[] strArr = new String[2];
                        strArr[i] = "-a";
                        String action2 = intent.getAction();
                        Intrinsics.checkNotNull(action2);
                        strArr[1] = action2;
                        List listListOf = CollectionsKt.listOf((Object[]) strArr);
                        String[] strArr2 = new String[2];
                        strArr2[i] = uri != null ? "-d" : str;
                        strArr2[1] = uri;
                        List listPlus2 = CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.listOfNotNull((Object[]) strArr2));
                        String[] strArr3 = new String[2];
                        strArr3[i] = packageName != null ? "-p" : str;
                        strArr3[1] = packageName;
                        List listPlus3 = CollectionsKt.plus((Collection) listPlus2, (Iterable) CollectionsKt.listOfNotNull((Object[]) strArr3));
                        if (action == null) {
                            String[] strArr4 = new String[2];
                            strArr4[i] = "-c";
                            strArr4[1] = "android.intent.category.BROWSABLE";
                            listEmptyList = CollectionsKt.listOf((Object[]) strArr4);
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        listPlus = CollectionsKt.plus((Collection) listPlus3, (Iterable) listEmptyList);
                        spreadBuilder = new SpreadBuilder(r5);
                        spreadBuilder.add("am");
                        spreadBuilder.add(RootControl.KEY_START);
                        spreadBuilder.add("--display");
                        spreadBuilder.add(String.valueOf(displayId));
                        spreadBuilder.addSpread(listPlus.toArray(new String[i]));
                        if (ShellExecOpsKt.exec(this, (String[]) spreadBuilder.toArray(new String[spreadBuilder.size()])) == 0) {
                            break;
                        }
                        return i2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r5 = c;
                    str = str2;
                    intent = intentAddFlags;
                }
                i2 = i;
                return i2;
            } catch (Throwable th4) {
                Log.e(TAG, "cannot inspect main-screen tasks", th4);
                return 3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.wangzan101.mika.cap.phone.shell.ShareIntent] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startShare(int displayId, String packageName, String text) {
        ?? r5;
        ?? r6;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (this.launchLock) {
            int i = 3;
            if (!ShellDisplayOpsKt.ownDisplay(this, displayId)) {
                return 3;
            }
            Intent intentOf = ShareIntent.INSTANCE.of(packageName, text);
            List<Pair<String, String>> listActivitiesFor = ShellLaunchOpsKt.activitiesFor(this, intentOf, "text/plain");
            if (listActivitiesFor == null) {
                return 3;
            }
            if (listActivitiesFor.isEmpty()) {
                return 5;
            }
            Object obj = null;
            try {
                if (ShellTaskOpsKt.inUseOnMainScreen$default(this, packageName, null, 2, null)) {
                    return 1;
                }
                if (ShellLaunchOpsKt.onOtherOwnDisplay$default(this, CollectionsKt.listOf(packageName), displayId, null, 4, null)) {
                    return 7;
                }
                Pair pair = (Pair) CollectionsKt.singleOrNull((List) listActivitiesFor);
                if (pair != null) {
                    intentOf.setComponent(new ComponentName((String) pair.component1(), (String) pair.component2()));
                }
                Bundle bundle = ActivityOptions.makeBasic().setLaunchDisplayId(displayId).toBundle();
                try {
                    Method[] methods = getTaskManager$app_release().getClass().getMethods();
                    Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                    Method[] methodArr = methods;
                    int length = methodArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            Method method = methodArr[i2];
                            Method method2 = method;
                            boolean zAreEqual = Intrinsics.areEqual(method2.getName(), "startActivityAsUser");
                            r5 = method2;
                            r6 = zAreEqual;
                            if (zAreEqual) {
                                int length2 = method2.getParameterTypes().length;
                                r6 = 12;
                                r5 = length2;
                                if (length2 == 12) {
                                    Object objInvoke = method.invoke(getTaskManager$app_release(), null, ShellContext.SHELL_PACKAGE, null, intentOf, "text/plain", null, null, 0, 0, null, bundle, -2);
                                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                                    int iIntValue = ((Integer) objInvoke).intValue();
                                    if (iIntValue < 0) {
                                        Log.w(TAG, "startActivityAsUser(share) -> " + iIntValue);
                                    }
                                    if (iIntValue >= 0) {
                                        break;
                                    }
                                    return i;
                                }
                            }
                            try {
                                i2++;
                                obj = obj;
                                intentOf = intentOf;
                            } catch (Throwable th) {
                                th = th;
                            }
                        } else {
                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                        }
                        Log.w(TAG, "startActivityAsUser unavailable, falling back to am start", th);
                        ?? r0 = ShareIntent.INSTANCE;
                        ComponentName component = r6.getComponent();
                        String[] strArr = (String[]) r0.amArgs(displayId, packageName, text, component != null ? component.flattenToShortString() : r5).toArray(new String[0]);
                        if (ShellExecOpsKt.exec(this, (String[]) Arrays.copyOf(strArr, strArr.length)) == 0) {
                            break;
                        }
                        return i;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r5 = obj;
                    r6 = intentOf;
                }
                i = 0;
                return i;
            } catch (Throwable th3) {
                Log.e(TAG, "cannot inspect main-screen tasks", th3);
                return 3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.wangzan101.mika.cap.phone.shell.ShareIntent] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startShareFile(int displayId, String packageName, String uri, String mime, String text) throws Throwable {
        ?? r6;
        Intent intent;
        Uri uri2;
        Object obj;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(text, "text");
        Object obj2 = this.launchLock;
        synchronized (obj2) {
            try {
                int i = 3;
                if (!ShellDisplayOpsKt.ownDisplay(this, displayId)) {
                    return 3;
                }
                Uri uri3 = Uri.parse(uri);
                ShareIntent shareIntent = ShareIntent.INSTANCE;
                Intrinsics.checkNotNull(uri3);
                Intent intentOfFile = shareIntent.ofFile(packageName, uri3, mime, text);
                List<Pair<String, String>> listActivitiesFor = ShellLaunchOpsKt.activitiesFor(this, intentOfFile, mime);
                if (listActivitiesFor == null) {
                    return 3;
                }
                if (listActivitiesFor.isEmpty()) {
                    return 5;
                }
                Object obj3 = null;
                try {
                    try {
                        if (ShellTaskOpsKt.inUseOnMainScreen$default(this, packageName, null, 2, null)) {
                            return 1;
                        }
                        if (ShellLaunchOpsKt.onOtherOwnDisplay$default(this, CollectionsKt.listOf(packageName), displayId, null, 4, null)) {
                            return 7;
                        }
                        Pair pair = (Pair) CollectionsKt.singleOrNull((List) listActivitiesFor);
                        if (pair != null) {
                            intentOfFile.setComponent(new ComponentName((String) pair.component1(), (String) pair.component2()));
                        }
                        Bundle bundle = ActivityOptions.makeBasic().setLaunchDisplayId(displayId).toBundle();
                        try {
                            Method[] methods = getTaskManager$app_release().getClass().getMethods();
                            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                            Method[] methodArr = methods;
                            int length = methodArr.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    Method method = methodArr[i2];
                                    Method method2 = method;
                                    try {
                                        boolean zAreEqual = Intrinsics.areEqual(method2.getName(), "startActivityAsUser");
                                        r6 = method2;
                                        if (zAreEqual) {
                                            int length2 = method2.getParameterTypes().length;
                                            r6 = length2;
                                            if (length2 == 12) {
                                                obj = obj2;
                                                Object objInvoke = method.invoke(getTaskManager$app_release(), null, ShellContext.SHELL_PACKAGE, null, intentOfFile, mime, null, null, 0, 0, null, bundle, -2);
                                                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                                                int iIntValue = ((Integer) objInvoke).intValue();
                                                if (iIntValue < 0) {
                                                    Log.w(TAG, "startActivityAsUser(share file) -> " + iIntValue);
                                                }
                                                if (iIntValue >= 0) {
                                                    break;
                                                }
                                                return i;
                                            }
                                        }
                                        try {
                                            intent = intentOfFile;
                                            uri2 = uri3;
                                            obj = obj2;
                                            i2++;
                                            obj3 = null;
                                            intentOfFile = intent;
                                            uri3 = uri2;
                                            obj2 = obj;
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        intent = intentOfFile;
                                        uri2 = uri3;
                                        obj = obj2;
                                        r6 = 0;
                                    }
                                } else {
                                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                                }
                                Log.w(TAG, "startActivityAsUser unavailable, falling back to am start", th);
                                ?? r0 = ShareIntent.INSTANCE;
                                ComponentName component = intent.getComponent();
                                String[] strArr = (String[]) r0.amArgsFile(displayId, packageName, uri2, mime, text, component != null ? component.flattenToShortString() : r6).toArray(new String[0]);
                                if (ShellExecOpsKt.exec(this, (String[]) Arrays.copyOf(strArr, strArr.length)) == 0) {
                                    break;
                                }
                                return i;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r6 = obj3;
                            intent = intentOfFile;
                            uri2 = uri3;
                            obj = obj2;
                        }
                        i = 0;
                        return i;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    Log.e(TAG, "cannot inspect main-screen tasks", th5);
                    return 3;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startSystemAction(int displayId, Intent intent, PendingIntent asMika) throws Throwable {
        ?? r5;
        int i;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object obj = this.launchLock;
        synchronized (obj) {
            try {
                int i2 = 3;
                if (!ShellDisplayOpsKt.ownDisplay(this, displayId)) {
                    return 3;
                }
                ComponentName component = intent.getComponent();
                if (Intrinsics.areEqual(component != null ? component.getClassName() : null, SystemIntents.OWN_PAGE_CLASS)) {
                    return ShellLaunchOpsKt.startOwnPage(this, displayId, intent);
                }
                if (!SystemIntents.INSTANCE.allowed(intent.getAction(), intent.getDataString())) {
                    return 6;
                }
                intent.addFlags(268435456);
                List<Pair<String, String>> listActivitiesFor = ShellLaunchOpsKt.activitiesFor(this, intent, intent.getType());
                if (listActivitiesFor == null) {
                    return 3;
                }
                if (listActivitiesFor.isEmpty()) {
                    return 5;
                }
                int i3 = 0;
                try {
                    try {
                        List<Object> listTasksOn = ShellTaskOpsKt.tasksOn(this, 0);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = listTasksOn.iterator();
                        while (it.hasNext()) {
                            CollectionsKt.addAll(arrayList, ShellLaunchOpsKt.packagesOf(this, it.next()));
                        }
                        Set<String> set = CollectionsKt.toSet(arrayList);
                        ShellLinks shellLinks = ShellLinks.INSTANCE;
                        List<Pair<String, String>> list = listActivitiesFor;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add((String) ((Pair) it2.next()).getFirst());
                        }
                        if (shellLinks.inUse(CollectionsKt.distinct(arrayList2), set)) {
                            return 1;
                        }
                        List<Pair<String, String>> list2 = listActivitiesFor;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add((String) ((Pair) it3.next()).getFirst());
                        }
                        r5 = 4;
                        r5 = 4;
                        if (ShellLaunchOpsKt.onOtherOwnDisplay$default(this, CollectionsKt.distinct(arrayList3), displayId, null, 4, null)) {
                            return 7;
                        }
                        ActivityOptions launchDisplayId = ActivityOptions.makeBasic().setLaunchDisplayId(displayId);
                        try {
                            Method[] methods = getTaskManager$app_release().getClass().getMethods();
                            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                            Method[] methodArr = methods;
                            int length = methodArr.length;
                            int i4 = 0;
                            obj = obj;
                            while (true) {
                                try {
                                    if (i4 < length) {
                                        Method method = methodArr[i4];
                                        Method method2 = method;
                                        if (Intrinsics.areEqual(method2.getName(), "startActivityAsUser") && method2.getParameterTypes().length == 12) {
                                            i = i3;
                                            r5 = obj;
                                            Object objInvoke = method.invoke(getTaskManager$app_release(), null, ShellContext.SHELL_PACKAGE, null, intent, intent.getType(), null, null, Integer.valueOf(i3), Integer.valueOf(i3), null, launchDisplayId.toBundle(), -2);
                                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                                            int iIntValue = ((Integer) objInvoke).intValue();
                                            if (iIntValue < 0) {
                                                Log.w(TAG, "startActivityAsUser(" + intent.getAction() + ") -> " + iIntValue);
                                            }
                                            if (iIntValue < 0) {
                                                break;
                                            }
                                            return i;
                                        }
                                        i = i3;
                                        Object obj2 = obj;
                                        i4++;
                                        obj = obj2;
                                        i3 = i;
                                        r5 = obj2;
                                    } else {
                                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    Log.w(TAG, "startActivityAsUser(" + intent.getAction() + ") refused as shell", th);
                                }
                                Log.w(TAG, "startActivityAsUser(" + intent.getAction() + ") refused as shell", th);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = i3;
                            r5 = obj;
                        }
                        if (asMika == null) {
                            return 3;
                        }
                        if (Build.VERSION.SDK_INT >= 34) {
                            launchDisplayId.setPendingIntentBackgroundActivityStartMode(1);
                        }
                        try {
                            asMika.send(this.context, 0, null, null, null, null, launchDisplayId.toBundle());
                            i2 = i;
                        } catch (Throwable th3) {
                            Log.w(TAG, "sending " + intent.getAction() + " as Mika failed", th3);
                        }
                        return i2;
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                } catch (Throwable th5) {
                    Log.e(TAG, "cannot inspect main-screen tasks", th5);
                    return 3;
                }
            } catch (Throwable th6) {
                th = th6;
                r5 = obj;
            }
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int displayOfTask(int taskId) {
        try {
            Object objTask = ShellTaskOpsKt.task(this, taskId);
            if (objTask != null) {
                return INSTANCE.getTASK_INFO$app_release().getField("displayId").getInt(objTask);
            }
            return -1;
        } catch (Throwable th) {
            Log.e(TAG, "displayOfTask failed", th);
            return -1;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int displayOfPackage(String packageName) {
        Set set;
        Object next;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            synchronized (this.displays) {
                Set<Integer> setKeySet = this.displays.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                set = CollectionsKt.toSet(setKeySet);
            }
            Field field = INSTANCE.getTASK_INFO$app_release().getField("displayId");
            List<Object> listAllTasks = ShellTaskOpsKt.allTasks(this);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAllTasks) {
                if (ShellLaunchOpsKt.packagesOf(this, obj).contains(packageName)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(Integer.valueOf(field.getInt(it.next())));
            }
            Iterator it2 = arrayList3.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!set.contains(Integer.valueOf(((Number) next).intValue())));
            Integer num = (Integer) next;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        } catch (Throwable th) {
            Log.e(TAG, "displayOfPackage failed", th);
            return -1;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int displayOfPackageInUser(String packageName, int userId) {
        Set set;
        Object next;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            synchronized (this.displays) {
                Set<Integer> setKeySet = this.displays.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                set = CollectionsKt.toSet(setKeySet);
            }
            Field field = INSTANCE.getTASK_INFO$app_release().getField("displayId");
            List<Object> listAllTasks = ShellTaskOpsKt.allTasks(this);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAllTasks) {
                if (ShellLaunchOpsKt.isCopy(this, obj, packageName, Integer.valueOf(userId))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(Integer.valueOf(field.getInt(it.next())));
            }
            Iterator it2 = arrayList3.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!set.contains(Integer.valueOf(((Number) next).intValue())));
            Integer num = (Integer) next;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        } catch (Throwable th) {
            Log.e(TAG, "displayOfPackageInUser failed", th);
            return -1;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String packageOfTask(int taskId) {
        try {
            Object objTask = ShellTaskOpsKt.task(this, taskId);
            if (objTask == null) {
                return null;
            }
            Iterator it = CollectionsKt.listOf((Object[]) new String[]{"topActivity", "baseActivity"}).iterator();
            while (it.hasNext()) {
                Object obj = INSTANCE.getTASK_INFO$app_release().getField((String) it.next()).get(objTask);
                ComponentName componentName = obj instanceof ComponentName ? (ComponentName) obj : null;
                String packageName = componentName != null ? componentName.getPackageName() : null;
                if (packageName != null) {
                    return packageName;
                }
            }
            return null;
        } catch (Throwable th) {
            Log.e(TAG, "packageOfTask failed", th);
            return null;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int topTaskId(int displayId) {
        try {
            Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) ShellTaskOpsKt.tasksOn(this, displayId));
            if (objFirstOrNull != null) {
                return INSTANCE.getTASK_INFO$app_release().getField("taskId").getInt(objFirstOrNull);
            }
            return -1;
        } catch (Throwable th) {
            Log.e(TAG, "topTaskId failed", th);
            return -1;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String topActivity(int displayId) {
        Object objFirstOrNull;
        try {
            if (!ShellDisplayOpsKt.ownDisplay(this, displayId) || (objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) ShellTaskOpsKt.tasksOn(this, displayId))) == null) {
                return null;
            }
            Object obj = INSTANCE.getTASK_INFO$app_release().getField("topActivity").get(objFirstOrNull);
            ComponentName componentName = obj instanceof ComponentName ? (ComponentName) obj : null;
            if (componentName != null) {
                return componentName.getClassName();
            }
            return null;
        } catch (Throwable th) {
            Log.e(TAG, "topActivity failed", th);
            return null;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean moveTask(int taskId, int displayId) {
        try {
            getTaskManager$app_release().getClass().getMethod("moveRootTaskToDisplay", Integer.TYPE, Integer.TYPE).invoke(getTaskManager$app_release(), Integer.valueOf(taskId), Integer.valueOf(displayId));
            return true;
        } catch (Throwable th) {
            Log.w(TAG, "moveRootTaskToDisplay unavailable, falling back to am", th);
            return ShellExecOpsKt.exec(this, "am", "display", "move-stack", String.valueOf(taskId), String.valueOf(displayId)) == 0;
        }
    }

    public final HashMap<Integer, String> getKept$app_release() {
        return this.kept;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle finishDisplay(int displayId, String[] keep, String[] close) {
        Bundle bundleCloseOut;
        synchronized (this.launchLock) {
            if (!ShellDisplayOpsKt.ownDisplay(this, displayId)) {
                return null;
            }
            Sorting sortingSortAndMove = ShellTaskOpsKt.sortAndMove(this, displayId, keep, close);
            List<AppsAfterTask.Fate> moved = sortingSortAndMove.getMoved();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = moved.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(Integer.valueOf(((AppsAfterTask.Fate) it.next()).getTask().getId()));
            }
            SettleBehind.Plan.Done done = ShellTaskOpsKt.settleBehind(this, linkedHashSet);
            synchronized (this.launchLock) {
                bundleCloseOut = ShellTaskOpsKt.closeOut(this, displayId, sortingSortAndMove, done);
            }
            return bundleCloseOut;
        }
    }

    /* JADX INFO: compiled from: ShellService.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellService$Sorting;", "", "moved", "", "Lcom/wangzan101/mika/cap/phone/shell/AppsAfterTask$Fate;", AppsAfterTask.KEY_CLOSED, "", "notes", "", "hidden", "", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;)V", "getMoved", "()Ljava/util/List;", "getClosed", "getNotes", "()Ljava/util/Set;", "getHidden", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Sorting {
        public static final int $stable = 8;
        private final List<String> closed;
        private final Set<Integer> hidden;
        private final List<AppsAfterTask.Fate> moved;
        private final Set<String> notes;

        public Sorting(List<AppsAfterTask.Fate> moved, List<String> closed, Set<String> notes, Set<Integer> hidden) {
            Intrinsics.checkNotNullParameter(moved, "moved");
            Intrinsics.checkNotNullParameter(closed, "closed");
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(hidden, "hidden");
            this.moved = moved;
            this.closed = closed;
            this.notes = notes;
            this.hidden = hidden;
        }

        public final List<AppsAfterTask.Fate> getMoved() {
            return this.moved;
        }

        public final List<String> getClosed() {
            return this.closed;
        }

        public final Set<String> getNotes() {
            return this.notes;
        }

        public final Set<Integer> getHidden() {
            return this.hidden;
        }
    }

    public final Set<String> getOwnPackages$app_release() {
        return (Set) this.ownPackages.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set ownPackages_delegate$lambda$60(ShellService shellService) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String[] packagesForUid = shellService.context.getPackageManager().getPackagesForUid(shellService.allowedUid);
            objM9749constructorimpl = Result.m9749constructorimpl(packagesForUid != null ? ArraysKt.toSet(packagesForUid) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Set set = (Set) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        return set == null ? SetsKt.emptySet() : set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MainScreenWatch mainWatch_delegate$lambda$62(final ShellService shellService) {
        return new MainScreenWatch(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getTaskManager$app_release();
            }
        }, new ShellService$mainWatch$2$2(shellService));
    }

    public final MainScreenWatch getMainWatch$app_release() {
        return (MainScreenWatch) this.mainWatch.getValue();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int watchMainScreen(int windowMs) {
        try {
            return getMainWatch$app_release().watch(windowMs);
        } catch (Throwable th) {
            Log.e(TAG, "watchMainScreen failed", th);
            return -1;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle mainArrivals(long sinceUptimeMs) {
        try {
            return getMainWatch$app_release().arrivals(sinceUptimeMs);
        } catch (Throwable th) {
            Log.e(TAG, "mainArrivals failed", th);
            return null;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int userOfTask(int taskId) {
        try {
            Object objTask = ShellTaskOpsKt.task(this, taskId);
            if (objTask != null) {
                return INSTANCE.getTASK_INFO$app_release().getField("userId").getInt(objTask);
            }
            return -1;
        } catch (Throwable th) {
            Log.e(TAG, "userOfTask failed", th);
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0142 A[PHI: r10 r12 r23
  0x0142: PHI (r10v2 int) = (r10v1 int), (r10v1 int), (r10v4 int), (r10v4 int) binds: [B:38:0x0131, B:40:0x0140, B:27:0x00da, B:29:0x00e0] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r12v3 int) = (r12v1 int), (r12v1 int), (r12v5 int), (r12v5 int) binds: [B:38:0x0131, B:40:0x0140, B:27:0x00da, B:29:0x00e0] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r23v1 java.lang.String) = (r23v0 java.lang.String), (r23v0 java.lang.String), (r23v3 java.lang.String), (r23v3 java.lang.String) binds: [B:38:0x0131, B:40:0x0140, B:27:0x00da, B:29:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean injectKey(int displayId, int keyCode) {
        String str;
        int i;
        int i2;
        boolean z = false;
        if (!PressKeys.INSTANCE.isAllowed(keyCode)) {
            Log.w(TAG, "refused key " + keyCode);
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, 0, keyCode, 0, 0, -1, 0, 0, 257);
        KeyEvent keyEventChangeAction = KeyEvent.changeAction(keyEvent, 1);
        Integer num = ShellTaskOpsKt.topTaskUid(this, displayId);
        String str2 = "nontargeted";
        String str3 = num != null ? "targeted" : "nontargeted";
        if (num != null) {
            Intrinsics.checkNotNull(keyEventChangeAction);
            KeyEvent keyEvent2 = keyEventChangeAction;
            int iIntValue = num.intValue();
            KeyEvent keyEvent3 = keyEvent;
            if (ShellInputOpsKt.injectTo(this, keyEvent3, displayId, iIntValue)) {
                str = TAG;
                i = keyCode;
                i2 = 4;
                if (ShellInputOpsKt.injectTo(this, keyEvent2, displayId, iIntValue) || ShellInputOpsKt.injectTo(this, keyEvent2, displayId, iIntValue)) {
                    z = true;
                }
            } else {
                str = TAG;
                if (!ShellInputOpsKt.inject$default(this, keyEvent3, displayId, false, 4, null)) {
                    i2 = 4;
                    z = ShellExecOpsKt.exec(this, "input", "-d", String.valueOf(displayId), "keyevent", String.valueOf(keyCode)) == 0;
                    str2 = "shell";
                } else {
                    i2 = 4;
                    if (ShellInputOpsKt.inject$default(this, keyEvent2, displayId, false, 4, null) || ShellInputOpsKt.inject$default(this, keyEvent2, displayId, false, 4, null)) {
                        z = true;
                    }
                }
                str3 = str2;
                i = keyCode;
            }
        } else {
            str = TAG;
            i = keyCode;
            Intrinsics.checkNotNull(keyEventChangeAction);
            KeyEvent keyEvent4 = keyEventChangeAction;
            if (!ShellInputOpsKt.inject$default(this, keyEvent, displayId, false, 4, null)) {
                i2 = 4;
                z = ShellExecOpsKt.exec(this, "input", "-d", String.valueOf(displayId), "keyevent", String.valueOf(keyCode)) == 0;
                str3 = "shell";
            } else {
                i2 = 4;
                if (ShellInputOpsKt.inject$default(this, keyEvent4, displayId, false, 4, null) || ShellInputOpsKt.inject$default(this, keyEvent4, displayId, false, 4, null)) {
                    z = true;
                }
            }
        }
        boolean z2 = z;
        if (i == i2) {
            Log.i(str, "injectKey BACK display=" + displayId + " uid=" + num + " channel=" + ((Object) str3) + " ok=" + z2);
        }
        return z2;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int injectCtrlKey(int displayId, int keyCode) throws Throwable {
        boolean z;
        if (!ShellDisplayOpsKt.ownDisplay(this, displayId)) {
            return 0;
        }
        if (keyCode != 29 && keyCode != 50) {
            Log.w(TAG, "refused ctrl key " + keyCode);
            return 0;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            if (!ShellInputOpsKt.inject$default(this, injectCtrlKey$event(jUptimeMillis, 113, 0, 0), displayId, false, 4, null)) {
                return 0;
            }
            try {
                if (ShellInputOpsKt.inject$default(this, injectCtrlKey$event(jUptimeMillis, keyCode, 0, 12288), displayId, false, 4, null)) {
                    KeyEvent keyEventInjectCtrlKey$event = injectCtrlKey$event(jUptimeMillis, keyCode, 1, 12288);
                    int i = (ShellInputOpsKt.inject$default(this, keyEventInjectCtrlKey$event, displayId, false, 4, null) || ShellInputOpsKt.inject$default(this, keyEventInjectCtrlKey$event, displayId, false, 4, null)) ? 1 : 2;
                    KeyEvent keyEventInjectCtrlKey$event2 = injectCtrlKey$event(jUptimeMillis, 113, 1, 0);
                    if (ShellDisplayOpsKt.ownDisplay(this, displayId)) {
                        KeyEvent keyEvent = keyEventInjectCtrlKey$event2;
                        if (!ShellInputOpsKt.inject$default(this, keyEvent, displayId, false, 4, null) && !ShellInputOpsKt.inject$default(this, keyEvent, displayId, false, 4, null)) {
                            Log.w(TAG, "could not release Ctrl on display " + displayId);
                        }
                    }
                    return i;
                }
                KeyEvent keyEventInjectCtrlKey$event3 = injectCtrlKey$event(jUptimeMillis, 113, 1, 0);
                if (ShellDisplayOpsKt.ownDisplay(this, displayId)) {
                    KeyEvent keyEvent2 = keyEventInjectCtrlKey$event3;
                    if (!ShellInputOpsKt.inject$default(this, keyEvent2, displayId, false, 4, null) && !ShellInputOpsKt.inject$default(this, keyEvent2, displayId, false, 4, null)) {
                        Log.w(TAG, "could not release Ctrl on display " + displayId);
                    }
                }
                return 0;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (z) {
                    KeyEvent keyEventInjectCtrlKey$event4 = injectCtrlKey$event(jUptimeMillis, 113, 1, 0);
                    if (ShellDisplayOpsKt.ownDisplay(this, displayId)) {
                        KeyEvent keyEvent3 = keyEventInjectCtrlKey$event4;
                        if (!ShellInputOpsKt.inject$default(this, keyEvent3, displayId, false, 4, null) && !ShellInputOpsKt.inject$default(this, keyEvent3, displayId, false, 4, null)) {
                            Log.w(TAG, "could not release Ctrl on display " + displayId);
                        }
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    private static final KeyEvent injectCtrlKey$event(long j, int i, int i2, int i3) {
        return new KeyEvent(j, SystemClock.uptimeMillis(), i2, i, 0, i3, -1, 0, 0, 257);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int injectAsciiText(int displayId, int taskId, String packageName, String text) {
        Object objM9749constructorimpl;
        boolean zInject;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        if (displayId > 0 && ShellDisplayOpsKt.ownDisplay(this, displayId) && taskId >= 0 && AsciiTextKeys.INSTANCE.supports(text)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ShellService shellService = this;
                Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) ShellTaskOpsKt.tasksOn(this, displayId));
                if (objFirstOrNull == null) {
                    return 0;
                }
                Companion companion2 = INSTANCE;
                Object obj = companion2.getTASK_INFO$app_release().getField("topActivity").get(objFirstOrNull);
                ComponentName componentName = obj instanceof ComponentName ? (ComponentName) obj : null;
                if (companion2.getTASK_INFO$app_release().getField("taskId").getInt(objFirstOrNull) == taskId) {
                    if (Intrinsics.areEqual(componentName != null ? componentName.getPackageName() : null, packageName)) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            int i = companion2.getTASK_INFO$app_release().getField("userId").getInt(objFirstOrNull);
                            PackageManager packageManager = this.context.getPackageManager();
                            Object objInvoke = packageManager.getClass().getMethod("getPackageUidAsUser", String.class, Integer.TYPE, Integer.TYPE).invoke(packageManager, packageName, 0, Integer.valueOf(i));
                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) objInvoke;
                            if (!(num.intValue() >= 0)) {
                                num = null;
                            }
                            if (num == null) {
                                return 0;
                            }
                            numValueOf = Integer.valueOf(num.intValue());
                        } else {
                            numValueOf = null;
                        }
                        KeyCharacterMap keyCharacterMapLoad = KeyCharacterMap.load(-1);
                        char[] charArray = text.toCharArray();
                        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                        KeyEvent[] events = keyCharacterMapLoad.getEvents(charArray);
                        if (events != null) {
                            KeyEvent[] keyEventArr = events.length == 0 ? null : events;
                            if (keyEventArr != null) {
                                objM9749constructorimpl = Result.m9749constructorimpl(TuplesKt.to(keyEventArr, numValueOf));
                            }
                        }
                    }
                }
                return 0;
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) == null) {
                Pair pair = (Pair) objM9749constructorimpl;
                KeyEvent[] keyEventArr2 = (KeyEvent[]) pair.component1();
                Integer num2 = (Integer) pair.component2();
                for (KeyEvent keyEvent : keyEventArr2) {
                    if (!ShellDisplayOpsKt.ownDisplay(this, displayId) || (num2 == null && topTaskId(displayId) != taskId)) {
                        return 2;
                    }
                    keyEvent.setSource(257);
                    if (num2 != null) {
                        Intrinsics.checkNotNull(keyEvent);
                        zInject = ShellInputOpsKt.injectTo(this, keyEvent, displayId, num2.intValue());
                    } else {
                        Intrinsics.checkNotNull(keyEvent);
                        zInject = ShellInputOpsKt.inject(this, keyEvent, displayId, true);
                    }
                    if (!zInject) {
                        return 2;
                    }
                }
                return 1;
            }
        }
        return 0;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String listUsers() {
        Pair<Integer, String> pairSh = ShellExecOpsKt.sh(this, "pm", "list", KEY_COPY_USERS);
        if (pairSh.getFirst().intValue() != 0) {
            pairSh = null;
        }
        if (pairSh != null) {
            return pairSh.getSecond();
        }
        return null;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String listPackages(int userId) {
        Pair<Integer, String> pairSh = ShellExecOpsKt.sh(this, "pm", "list", "packages", "--user", String.valueOf(userId));
        if (pairSh.getFirst().intValue() != 0) {
            pairSh = null;
        }
        if (pairSh != null) {
            return pairSh.getSecond();
        }
        return null;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean isSystemPackage(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            return (this.context.getPackageManager().getApplicationInfo(packageName, 0).flags & 129) != 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0089  */
    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean injectTap(int displayId, int x, int y) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        float f = x;
        float f2 = y;
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, f, f2, 0);
        MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis, jUptimeMillis + 50, 1, f, f2, 0);
        try {
            motionEventObtain.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            motionEventObtain2.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            Intrinsics.checkNotNull(motionEventObtain);
            Intrinsics.checkNotNull(motionEventObtain2);
            MotionEvent motionEvent = motionEventObtain2;
            boolean z = true;
            if (ShellInputOpsKt.inject$default(this, motionEventObtain, displayId, false, 4, null)) {
                if (!ShellInputOpsKt.inject$default(this, motionEvent, displayId, false, 4, null) && !ShellInputOpsKt.inject$default(this, motionEvent, displayId, false, 4, null)) {
                    z = false;
                }
            } else if (ShellExecOpsKt.exec(this, "input", "-d", String.valueOf(displayId), "tap", String.valueOf(x), String.valueOf(y)) != 0) {
                z = false;
            }
            return z;
        } finally {
            motionEventObtain.recycle();
            motionEventObtain2.recycle();
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean injectStroke(int displayId, int[] xs, int[] ys, long[] times) {
        int length;
        Intrinsics.checkNotNullParameter(xs, "xs");
        Intrinsics.checkNotNullParameter(ys, "ys");
        Intrinsics.checkNotNullParameter(times, "times");
        if (!ShellDisplayOpsKt.ownDisplay(this, displayId) || (length = times.length) < 2 || length > 1024 || xs.length != length || ys.length != length || times[0] != 0 || ArraysKt.last(times) > 10000) {
            return false;
        }
        Iterable iterableUntil = RangesKt.until(1, length);
        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
            Iterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if (times[iNextInt] < times[iNextInt - 1]) {
                    return false;
                }
            }
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!injectStroke$send(jUptimeMillis, times, this, displayId, xs, ys, 0, 0)) {
            return false;
        }
        for (int i = 1; i < length; i++) {
            injectStroke$send(jUptimeMillis, times, this, displayId, xs, ys, i, 2);
        }
        int i2 = length - 1;
        return injectStroke$send(jUptimeMillis, times, this, displayId, xs, ys, i2, 1) || injectStroke$send(jUptimeMillis, times, this, displayId, xs, ys, i2, 1);
    }

    private static final MotionEvent injectStroke$event$77(long j, long[] jArr, int[] iArr, int[] iArr2, int i, int i2) {
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = 0;
        pointerProperties.toolType = 1;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.x = iArr[i];
        pointerCoords.y = iArr2[i];
        pointerCoords.pressure = 1.0f;
        pointerCoords.size = 1.0f;
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j + jArr[i], i2, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, 0, 0, InputDeviceCompat.SOURCE_TOUCHSCREEN, 0);
        Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(...)");
        return motionEventObtain;
    }

    private static final boolean injectStroke$send(long j, long[] jArr, ShellService shellService, int i, int[] iArr, int[] iArr2, int i2, int i3) {
        long jUptimeMillis = (jArr[i2] + j) - SystemClock.uptimeMillis();
        if (jUptimeMillis > 0) {
            SystemClock.sleep(jUptimeMillis);
        }
        MotionEvent motionEventInjectStroke$event$77 = injectStroke$event$77(j, jArr, iArr, iArr2, i2, i3);
        try {
            return ShellInputOpsKt.inject$default(shellService, motionEventInjectStroke$event$77, i, false, 4, null);
        } finally {
            motionEventInjectStroke$event$77.recycle();
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean setAudioMuted(String packageName, boolean muted) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return ShellAudioOpsKt.audioMuted(this, packageName, null, muted);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean setAudioMutedInUser(String packageName, int userId, boolean muted) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (userId == this.myUser) {
            return ShellAudioOpsKt.audioMuted(this, packageName, null, muted);
        }
        Integer numOtherUser = ShellAudioOpsKt.otherUser(this, userId);
        if (numOtherUser != null) {
            return ShellAudioOpsKt.audioMuted(this, packageName, Integer.valueOf(numOtherUser.intValue()), muted);
        }
        return false;
    }

    public final void recoverMuted() {
        synchronized (this.muted) {
            this.muted.restoreAll(new ShellService$recoverMuted$1$1(this));
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String getAudioMode(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return ShellAudioOpsKt.audioMode(this, packageName, null);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String getAudioModeInUser(String packageName, int userId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (userId == this.myUser) {
            return ShellAudioOpsKt.audioMode(this, packageName, null);
        }
        Integer numOtherUser = ShellAudioOpsKt.otherUser(this, userId);
        if (numOtherUser != null) {
            return ShellAudioOpsKt.audioMode(this, packageName, Integer.valueOf(numOtherUser.intValue()));
        }
        return null;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean setAudioMode(String packageName, String mode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return ShellAudioOpsKt.audioMode(this, packageName, null, mode);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean setAudioModeInUser(String packageName, int userId, String mode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (userId == this.myUser) {
            return ShellAudioOpsKt.audioMode(this, packageName, null, mode);
        }
        Integer numOtherUser = ShellAudioOpsKt.otherUser(this, userId);
        if (numOtherUser != null) {
            return ShellAudioOpsKt.audioMode(this, packageName, Integer.valueOf(numOtherUser.intValue()), mode);
        }
        return false;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean visibleOnMainScreen(String packageName, int userId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            return ShellTaskOpsKt.inUseOnMainScreen(this, packageName, Integer.valueOf(userId));
        } catch (Throwable th) {
            Log.e(TAG, "cannot inspect main-screen tasks", th);
            return true;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int setClipText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (this.clipLock) {
            int i = 2;
            try {
                if (this.clipSaved && !restoreClip()) {
                    return 1;
                }
                if (!this.clipSaved) {
                    if (!ShellClipOpsKt.canReadClipboard(this)) {
                        return 1;
                    }
                    ClipData primaryClip = this.clipboard.getPrimaryClip();
                    int i2 = WhenMappings.$EnumSwitchMapping$0[ShellClip.INSTANCE.read(primaryClip != null, this.clipboard.hasPrimaryClip(), this.clipboard.getPrimaryClipDescription() != null).ordinal()];
                    if (i2 == 1) {
                        Log.i(TAG, "setClipText: clip present but unreadable, not replacing");
                        return 1;
                    }
                    if (i2 == 2) {
                        Log.i(TAG, "setClipText: user clipboard was empty");
                    } else {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Log.i(TAG, "setClipText: user clipboard saved");
                    }
                    this.savedClip = primaryClip;
                    this.clipSaved = true;
                }
                ClipData clipDataNewPlainText = ClipData.newPlainText("Mika", text);
                Intrinsics.checkNotNull(clipDataNewPlainText);
                ShellClipOpsKt.suppressOverlay(this, clipDataNewPlainText);
                ShellClipOpsKt.markSensitive(this, clipDataNewPlainText);
                this.clipboard.setPrimaryClip(clipDataNewPlainText);
                this.ourText = text;
                if (ShellClipOpsKt.nowState(this, text) == ShellClip.Now.Ours) {
                    i = 0;
                }
                return i;
            } catch (Throwable th) {
                Log.w(TAG, "setClipText failed", th);
            }
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean restoreClip() {
        Object objM9749constructorimpl;
        synchronized (this.clipLock) {
            boolean z = true;
            if (!this.clipSaved) {
                return true;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                ShellService shellService = this;
                ClipData clipData = this.savedClip;
                ShellClip.Now nowNowState = ShellClipOpsKt.nowState(this, this.ourText);
                ShellClip.Restore restore = ShellClip.INSTANCE.restore(clipData == null, nowNowState);
                Log.i(TAG, "restoreClip: now=" + nowNowState + " action=" + restore);
                int i = WhenMappings.$EnumSwitchMapping$1[restore.ordinal()];
                if (i == 1) {
                    ShellClipboard shellClipboard = this.clipboard;
                    Intrinsics.checkNotNull(clipData);
                    shellClipboard.setPrimaryClip(ShellClipOpsKt.suppressOverlay(this, clipData));
                } else if (i == 2) {
                    this.clipboard.clearPrimaryClip();
                } else if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ShellClip.Now nowNowState2 = ShellClipOpsKt.nowState(this, this.ourText);
                if (nowNowState2 == ShellClip.Now.Ours || nowNowState2 == ShellClip.Now.Unreadable) {
                    z = false;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(TAG, "restoreClip failed", thM9752exceptionOrNullimpl);
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            boolean zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
            if (zBooleanValue) {
                this.savedClip = null;
                this.clipSaved = false;
                this.ourText = null;
            }
            return zBooleanValue;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    @Override // com.wangzan101.mika.shell.IMikaShell
    public String savedClipText() {
        Object objM9749constructorimpl;
        String string;
        ClipData.Item itemAt;
        CharSequence text;
        synchronized (this.clipLock) {
            Object obj = null;
            if (!this.clipSaved) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                ShellService shellService = this;
                ClipData clipData = this.savedClip;
                if (clipData == null) {
                    string = null;
                } else {
                    if (clipData.getItemCount() <= 0) {
                        clipData = null;
                    }
                    if (clipData == null || (itemAt = clipData.getItemAt(0)) == null || (text = itemAt.getText()) == null) {
                        string = null;
                    } else {
                        string = text.toString();
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(string);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
                obj = objM9749constructorimpl;
            }
            String str = (String) obj;
            if (str == null) {
                str = "";
            }
            return str;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean restoreClipText(String original, String ours) {
        Object objM9749constructorimpl;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(ours, "ours");
        synchronized (this.clipLock) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ShellService shellService = this;
                ShellClip.Now nowNowState = ShellClipOpsKt.nowState(this, ours);
                boolean z = true;
                ShellClip.Restore restore = ShellClip.INSTANCE.restore(original.length() == 0, nowNowState);
                Log.i(TAG, "restoreClipText: now=" + nowNowState + " action=" + restore);
                int i = WhenMappings.$EnumSwitchMapping$1[restore.ordinal()];
                if (i == 1) {
                    ShellClipboard shellClipboard = this.clipboard;
                    ClipData clipDataNewPlainText = ClipData.newPlainText("", original);
                    Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
                    shellClipboard.setPrimaryClip(ShellClipOpsKt.suppressOverlay(this, clipDataNewPlainText));
                } else if (i == 2) {
                    this.clipboard.clearPrimaryClip();
                } else if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ShellClip.Now nowNowState2 = ShellClipOpsKt.nowState(this, ours);
                if (nowNowState2 == ShellClip.Now.Ours || nowNowState2 == ShellClip.Now.Unreadable) {
                    z = false;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(TAG, "restoreClipText failed", thM9752exceptionOrNullimpl);
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
        }
        return zBooleanValue;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell.Stub, android.os.Binder
    public boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (1 <= code && code < 16777216 && Binder.getCallingUid() != this.allowedUid) {
            throw new SecurityException("caller " + Binder.getCallingUid() + " is not allowed");
        }
        try {
            boolean zOnTransact = super.onTransact(code, data, reply, flags);
            List<ParcelFileDescriptor> list = this.returnedCallPipes.get();
            if (list != null) {
                this.returnedCallPipes.remove();
                Iterator<T> it = list.iterator();
                while (zHasNext) {
                    ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) it.next();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        ShellService shellService = this;
                        parcelFileDescriptor.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
            return zOnTransact;
        } finally {
            List<ParcelFileDescriptor> list2 = this.returnedCallPipes.get();
            if (list2 != null) {
                this.returnedCallPipes.remove();
                for (ParcelFileDescriptor parcelFileDescriptor2 : list2) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        parcelFileDescriptor2.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
        }
    }

    private static final Bundle setDeviceFilePolicy$lambda$95$lambda$94$reply(String str, long j, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(NotificationCompat.CATEGORY_STATUS, str2);
        bundle.putInt("protocol", 1);
        bundle.putString("session", str);
        bundle.putLong("revision", j);
        return bundle;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int[] identity() {
        return new int[]{Process.myUid(), Process.myPid()};
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle runSystemCommand(int displayId, String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return !ShellDisplayOpsKt.ownDisplay(this, displayId) ? ShellExecOpsKt.commandResult(this, -1, "No task display is active.") : ShellExecOpsKt.exec(this, command, Integer.valueOf(displayId));
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle runCommand(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return ShellExecOpsKt.exec(this, command, null);
    }

    public final Function1<Integer, Unit> getOnRestoreWish() {
        return this.onRestoreWish;
    }

    public final void setOnRestoreWish(Function1<? super Integer, Unit> function1) {
        this.onRestoreWish = function1;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void setRestoreWish(int flags) {
        Function1<? super Integer, Unit> function1 = this.onRestoreWish;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(flags));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeviceUnlockInput deviceUnlock_delegate$lambda$108(final ShellService shellService) {
        return new DeviceUnlockInput(shellService.context, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ShellService.deviceUnlock_delegate$lambda$108$lambda$105(this.f$0, (InputEvent) obj));
            }
        }, new Function2() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ShellService.deviceUnlock_delegate$lambda$108$lambda$106(this.f$0, (InputEvent) obj, ((Integer) obj2).intValue()));
            }
        }, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellService$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ShellService.deviceUnlock_delegate$lambda$108$lambda$107(this.f$0, (List) obj));
            }
        });
    }

    public final DeviceUnlockInput getDeviceUnlock$app_release() {
        return (DeviceUnlockInput) this.deviceUnlock.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deviceUnlock_delegate$lambda$108$lambda$105(ShellService shellService, InputEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ShellInputOpsKt.inject(shellService, it, 0, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deviceUnlock_delegate$lambda$108$lambda$106(ShellService shellService, InputEvent event, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
        return ShellInputOpsKt.injectTo(shellService, event, 0, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deviceUnlock_delegate$lambda$108$lambda$107(ShellService shellService, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String[] strArr = (String[]) it.toArray(new String[0]);
        return ShellExecOpsKt.exec(shellService, (String[]) Arrays.copyOf(strArr, strArr.length)) == 0;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean wakeDevice() {
        return getDeviceUnlock$app_release().wake();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean dismissDeviceKeyguard() {
        return getDeviceUnlock$app_release().dismiss();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean revealDeviceCredential() {
        return getDeviceUnlock$app_release().reveal();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean revealDeviceCredentialTap(int x, int y) {
        return getDeviceUnlock$app_release().tap(x, y);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean enterDeviceCredential(int kind, byte[] credential, int clear) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        return getDeviceUnlock$app_release().enter(kind, credential, clear);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public ParcelFileDescriptor openDevtoolsSocket(String name) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        Integer numPidOf = DevtoolsSocket.INSTANCE.pidOf(name);
        ParcelFileDescriptor parcelFileDescriptorDup = null;
        if (numPidOf == null) {
            return null;
        }
        int iIntValue = numPidOf.intValue();
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellService shellService = this;
            objM9749constructorimpl = Result.m9749constructorimpl(DevtoolsSocket.INSTANCE.procUid(FilesKt.readText$default(new File("/proc/" + iIntValue + "/status"), null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Integer num = (Integer) objM9749constructorimpl;
        int i = this.allowedUid;
        if (num == null || num.intValue() != i) {
            Log.w(TAG, "devtools socket refused: pid " + iIntValue + " is not Mika's (uid " + num + ")");
            return null;
        }
        LocalSocket localSocket = new LocalSocket();
        try {
            try {
                try {
                    localSocket.connect(new LocalSocketAddress(name, LocalSocketAddress.Namespace.ABSTRACT));
                    parcelFileDescriptorDup = ParcelFileDescriptor.dup(localSocket.getFileDescriptor());
                    Result.Companion companion3 = Result.INSTANCE;
                    ShellService shellService2 = this;
                    localSocket.close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Exception e) {
                    Log.w(TAG, "devtools socket " + name + ": " + e.getMessage());
                    Result.Companion companion4 = Result.INSTANCE;
                    localSocket.close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th2) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    localSocket.close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
                throw th2;
            }
        } catch (Throwable th4) {
            Result.Companion companion7 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th4));
        }
        return parcelFileDescriptorDup;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void releaseAll() {
        List<String> listPackages;
        Pair pair;
        synchronized (this.filePolicyLock) {
            this.filePolicy = null;
            Unit unit = Unit.INSTANCE;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.callAudio.stopAll();
            Unit unit2 = Unit.INSTANCE;
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            restoreClip();
            synchronized (this.muted) {
                listPackages = this.muted.packages();
            }
            for (String str : listPackages) {
                Pair<String, Integer> pair2 = AppAudioKey.INSTANCE.parse(str);
                if (pair2 != null) {
                    ShellAudioOpsKt.audioMuted(this, pair2.component1(), pair2.component2(), false);
                } else {
                    synchronized (this.muted) {
                        this.muted.remove(str);
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
            }
            getAwake$app_release().stopAll();
            synchronized (this.displays) {
                Collection<VirtualDisplay> collectionValues = this.displays.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                List list = CollectionsKt.toList(collectionValues);
                this.displays.clear();
                DisplayOrientationWatch displayOrientationWatch = this.orientationWatch;
                this.orientationWatch = null;
                pair = TuplesKt.to(list, displayOrientationWatch);
            }
            List list2 = (List) pair.component1();
            DisplayOrientationWatch displayOrientationWatch2 = (DisplayOrientationWatch) pair.component2();
            if (displayOrientationWatch2 != null) {
                displayOrientationWatch2.close();
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((VirtualDisplay) it.next()).release();
            }
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void destroy() {
        releaseAll();
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX INFO: compiled from: ShellService.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020DH\u0000¢\u0006\u0002\bEJ\u001d\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020D2\u0006\u0010H\u001a\u00020DH\u0000¢\u0006\u0002\bIJ;\u0010J\u001a\u00020D2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020D0L2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020D0L2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020D0LH\u0080\bø\u0001\u0000¢\u0006\u0002\bOJE\u0010P\u001a\u0004\u0018\u00010\u00072\u0006\u0010Q\u001a\u00020\u00072\b\u0010R\u001a\u0004\u0018\u00010\u00052\u0006\u0010S\u001a\u00020\u00072\u0018\u0010T\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070UH\u0000¢\u0006\u0004\bV\u0010WJ\u0015\u0010X\u001a\u00020D2\u0006\u0010Y\u001a\u00020ZH\u0000¢\u0006\u0002\b[J9\u0010_\u001a\u00020D2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050a2\b\u0010b\u001a\u0004\u0018\u00010\u00072\u0006\u0010R\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\bc\u0010dJ\u0015\u0010e\u001a\u00020\u00052\u0006\u0010f\u001a\u00020\u0005H\u0000¢\u0006\u0002\bgR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u001f\u0010&\u001a\u0006\u0012\u0002\b\u00030'8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)R\u001f\u0010,\u001a\u0006\u0012\u0002\b\u00030'8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b-\u0010)R\u000e\u0010/\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006h"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellService$Companion;", "", "<init>", "()V", "TAG", "", "MAX_TASKS", "", "TAP_MS", "", "STROKE_MAX_POINTS", "STROKE_MAX_MS", "CMD_TIMEOUT_S", "COMMAND_OUTPUT_MAX", "READER_JOIN_MS", "MODE_RE", "Lkotlin/text/Regex;", "getMODE_RE$app_release", "()Lkotlin/text/Regex;", "PER_USER_RANGE", "START_OK", "START_IN_USE_ON_MAIN", "START_NOT_FOUND", "START_ERROR", "START_OK_COLD_IGNORED", "START_UNRESOLVED", "START_INVALID_LINK", "START_IN_USE_BY_OTHER", "START_USER_NOT_ALLOWED", "KEY_COPY_USERS", "KEY_COPY_SUMMARY", "PROFILE_API_VISIBILITY_HIDDEN", "CLIP_SET", "CLIP_UNREADABLE", "CLIP_FAILED", "CLIP_LABEL", "OPSTR_READ_CLIPBOARD", "READ_CLIPBOARD_IN_BACKGROUND", "TASK_INFO", "Ljava/lang/Class;", "getTASK_INFO$app_release", "()Ljava/lang/Class;", "TASK_INFO$delegate", "Lkotlin/Lazy;", "WCT", "getWCT$app_release", "WCT$delegate", "INJECT_MODE_ASYNC", "INJECT_MODE_WAIT_FOR_RESULT", "INJECT_MODE_WAIT_FOR_FINISH", "VIRTUAL_KEYBOARD", "USER_CURRENT", "ACTIVITY_TYPE_UNDEFINED", "ACTIVITY_TYPE_STANDARD", "FLAG_PUBLIC", "FLAG_OWN_CONTENT_ONLY", "FLAG_SUPPORTS_TOUCH", "FLAG_ROTATES_WITH_CONTENT", "FLAG_DESTROY_CONTENT_ON_REMOVAL", "FLAG_TRUSTED", "FLAG_OWN_DISPLAY_GROUP", "FLAG_ALWAYS_UNLOCKED", "FLAG_TOUCH_FEEDBACK_DISABLED", "FLAG_OWN_FOCUS", "FLAG_STEAL_TOP_FOCUS_DISABLED", "displayFlags", "sdk", "trusted", "", "displayFlags$app_release", "injectMode", "key", "waitForFinish", "injectMode$app_release", "sendPair", "down", "Lkotlin/Function0;", "up", "fallback", "sendPair$app_release", "resolveTargetUid", "sdkInt", "packageName", "userId", "uidLookup", "Lkotlin/Function2;", "resolveTargetUid$app_release", "(ILjava/lang/String;ILkotlin/jvm/functions/Function2;)Ljava/lang/Integer;", "retryWithoutTrust", "t", "", "retryWithoutTrust$app_release", "IME_POLICY", "EXTRA_IS_SENSITIVE", "EXTRA_SUPPRESS_CLIPBOARD_OVERLAY", "sameCopy", "taskPackages", "", "taskUser", "sameCopy$app_release", "(Ljava/util/Collection;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Z", "parsePlayAudioMode", "output", "parsePlayAudioMode$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int displayFlags$app_release(int sdk, boolean trusted) {
            int i;
            if (sdk >= 33) {
                i = trusted ? 15817 : 8649;
            } else {
                i = 457;
            }
            return (sdk < 34 || !trusted) ? i : i | 81920;
        }

        public final int injectMode$app_release(boolean key, boolean waitForFinish) {
            if (waitForFinish) {
                return 2;
            }
            return key ? 1 : 0;
        }

        private Companion() {
        }

        public final Regex getMODE_RE$app_release() {
            return ShellService.MODE_RE;
        }

        public final Class<?> getTASK_INFO$app_release() {
            Object value = ShellService.TASK_INFO$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Class) value;
        }

        public final Class<?> getWCT$app_release() {
            Object value = ShellService.WCT$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Class) value;
        }

        public final boolean sendPair$app_release(Function0<Boolean> down, Function0<Boolean> up, Function0<Boolean> fallback) {
            Intrinsics.checkNotNullParameter(down, "down");
            Intrinsics.checkNotNullParameter(up, "up");
            Intrinsics.checkNotNullParameter(fallback, "fallback");
            if (down.invoke().booleanValue()) {
                return up.invoke().booleanValue() || up.invoke().booleanValue();
            }
            return fallback.invoke().booleanValue();
        }

        public final Integer resolveTargetUid$app_release(int sdkInt, String packageName, int userId, Function2<? super String, ? super Integer, Integer> uidLookup) {
            Intrinsics.checkNotNullParameter(uidLookup, "uidLookup");
            if (sdkInt < 33 || packageName == null) {
                return null;
            }
            Integer numInvoke = uidLookup.invoke(packageName, Integer.valueOf(userId));
            return numInvoke.intValue() >= 0 ? numInvoke : null;
        }

        public final boolean retryWithoutTrust$app_release(Throwable t) {
            Intrinsics.checkNotNullParameter(t, "t");
            return t instanceof SecurityException;
        }

        public final boolean sameCopy$app_release(Collection<String> taskPackages, Integer taskUser, String packageName, Integer userId) {
            Intrinsics.checkNotNullParameter(taskPackages, "taskPackages");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return taskPackages.contains(packageName) && (userId == null || taskUser == null || Intrinsics.areEqual(taskUser, userId));
        }

        public final String parsePlayAudioMode$app_release(String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            String setMode = AudioMuteLedger.INSTANCE.parseSetMode(output);
            return setMode == null ? "default" : setMode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class TASK_INFO_delegate$lambda$121() {
        return Class.forName("android.app.TaskInfo");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class WCT_delegate$lambda$122() {
        return Class.forName("android.window.WindowContainerTransaction");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b0 A[Catch: all -> 0x00bb, TRY_LEAVE, TryCatch #1 {all -> 0x00bb, blocks: (B:7:0x0016, B:9:0x001b, B:12:0x0023, B:19:0x0037, B:21:0x003c, B:25:0x0048, B:27:0x0052, B:29:0x005a, B:31:0x0062, B:33:0x006c, B:35:0x0076, B:37:0x007f, B:39:0x0087, B:41:0x008e, B:42:0x0096, B:43:0x00a9, B:44:0x00b0), top: B:56:0x0016, outer: #2, inners: #0 }] */
    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle setDeviceFilePolicy(int protocol, String session, long revision, String[] roots, boolean[] recursive) {
        Bundle deviceFilePolicy$lambda$95$lambda$94$reply;
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            synchronized (this.filePolicyLock) {
                if (protocol == 1) {
                    try {
                        String str = session;
                        if (str == null || StringsKt.isBlank(str) || session.length() > 64 || revision < 0 || roots == null || recursive == null) {
                            deviceFilePolicy$lambda$95$lambda$94$reply = setDeviceFilePolicy$lambda$95$lambda$94$reply(session, revision, "invalid");
                        } else {
                            FilePolicyState filePolicyState = this.filePolicy;
                            if (filePolicyState == null || !Intrinsics.areEqual(filePolicyState.getSession(), session)) {
                                filePolicyState = null;
                            }
                            List list = ArraysKt.toList(roots);
                            List<Boolean> list2 = ArraysKt.toList(recursive);
                            if (filePolicyState != null && (revision < filePolicyState.getRevision() || (revision == filePolicyState.getRevision() && (!Intrinsics.areEqual(list, filePolicyState.getRoots()) || !Intrinsics.areEqual(list2, filePolicyState.getRecursive()))))) {
                                deviceFilePolicy$lambda$95$lambda$94$reply = setDeviceFilePolicy$lambda$95$lambda$94$reply(session, revision, "stale_policy");
                            } else if (filePolicyState == null || revision != filePolicyState.getRevision()) {
                                try {
                                    this.filePolicy = new FilePolicyState(session, revision, list, list2, DeviceFilePolicy.INSTANCE.create(roots, recursive, this.myUser));
                                    deviceFilePolicy$lambda$95$lambda$94$reply = setDeviceFilePolicy$lambda$95$lambda$94$reply(session, revision, "ok");
                                } catch (Exception unused) {
                                    deviceFilePolicy$lambda$95$lambda$94$reply = setDeviceFilePolicy$lambda$95$lambda$94$reply(session, revision, "invalid");
                                }
                            } else {
                                deviceFilePolicy$lambda$95$lambda$94$reply = setDeviceFilePolicy$lambda$95$lambda$94$reply(session, revision, "ok");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    deviceFilePolicy$lambda$95$lambda$94$reply = setDeviceFilePolicy$lambda$95$lambda$94$reply(session, revision, "invalid");
                }
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            return deviceFilePolicy$lambda$95$lambda$94$reply;
        } catch (Throwable th2) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th2;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle listFiles(String path, String afterName, int limit) {
        Bundle bundle;
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            FilePolicyState filePolicy = getFilePolicy();
            if (filePolicy == null) {
                bundle = new Bundle();
                bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
            } else {
                Bundle list = ShellFiles.INSTANCE.list(path, afterName, limit, this.myUser, filePolicy.getPolicy());
                synchronized (getFilePolicyLock()) {
                    if (getFilePolicy() != filePolicy) {
                        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) list.getParcelable("fd");
                        if (parcelFileDescriptor != null) {
                            parcelFileDescriptor.close();
                        }
                        bundle = new Bundle();
                        bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                    } else {
                        ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) list.getParcelable("fd");
                        if (parcelFileDescriptor2 != null) {
                            getReturnedCallPipes$app_release().set(CollectionsKt.listOf(parcelFileDescriptor2));
                        }
                        bundle = list;
                    }
                }
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            return bundle;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle searchFiles(String path, String name, String extension, long modifiedAfter, long modifiedBefore, int maxDepth, int maxEntries, int timeoutMs) {
        Bundle bundle;
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            FilePolicyState filePolicy = getFilePolicy();
            if (filePolicy == null) {
                bundle = new Bundle();
                bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
            } else {
                Bundle bundleSearch = ShellFiles.INSTANCE.search(path, name, extension, modifiedAfter, modifiedBefore, maxDepth, maxEntries, timeoutMs, this.myUser, filePolicy.getPolicy());
                synchronized (getFilePolicyLock()) {
                    if (getFilePolicy() != filePolicy) {
                        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundleSearch.getParcelable("fd");
                        if (parcelFileDescriptor != null) {
                            parcelFileDescriptor.close();
                        }
                        bundle = new Bundle();
                        bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                    } else {
                        ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) bundleSearch.getParcelable("fd");
                        if (parcelFileDescriptor2 != null) {
                            getReturnedCallPipes$app_release().set(CollectionsKt.listOf(parcelFileDescriptor2));
                        }
                        bundle = bundleSearch;
                    }
                }
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            return bundle;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle openFile(String path) {
        Bundle bundle;
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            FilePolicyState filePolicy = getFilePolicy();
            if (filePolicy == null) {
                bundle = new Bundle();
                bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
            } else {
                Bundle bundleOpen = ShellFiles.INSTANCE.open(path, this.myUser, filePolicy.getPolicy());
                synchronized (getFilePolicyLock()) {
                    if (getFilePolicy() != filePolicy) {
                        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundleOpen.getParcelable("fd");
                        if (parcelFileDescriptor != null) {
                            parcelFileDescriptor.close();
                        }
                        bundle = new Bundle();
                        bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                    } else {
                        ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) bundleOpen.getParcelable("fd");
                        if (parcelFileDescriptor2 != null) {
                            getReturnedCallPipes$app_release().set(CollectionsKt.listOf(parcelFileDescriptor2));
                        }
                        bundle = bundleOpen;
                    }
                }
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            return bundle;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            throw th;
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle probeCallAudio(int mode) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return this.callAudio.probe(mode);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle openCallAudio(int mode, IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Bundle bundleOpen = this.callAudio.open(mode, owner);
            if (bundleOpen.getBoolean("ready")) {
                this.returnedCallPipes.set(CollectionsKt.listOfNotNull((Object[]) new ParcelFileDescriptor[]{(ParcelFileDescriptor) bundleOpen.getParcelable("downlink"), (ParcelFileDescriptor) bundleOpen.getParcelable("uplink")}));
            }
            return bundleOpen;
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void stopCallAudio(IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ShellCallAudio.stop$default(this.callAudio, owner, null, 2, null);
            Unit unit = Unit.INSTANCE;
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean flushCallAudio(IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return this.callAudio.flush(owner);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle callAudioStats(IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return this.callAudio.stats(owner);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }
}
