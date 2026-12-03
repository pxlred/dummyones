package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.OutputConfiguration;
import android.inputmethodservice.InputMethodService;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.WindowManager;
import com.auvalys.music.feature.update.UpdateCheckJob;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n69 implements yl1, tm9, p0a, yv2, tz1, gu5, xs, at, p20, e43, f43, rb0 {
    public static volatile List p0;
    public final /* synthetic */ byte X;
    public static final w57 Y = new w57(11);
    public static final w57 Z = new w57(12);
    public static final n69 h0 = new n69(1);
    public static final n69 i0 = new n69(2);
    public static final n69 j0 = new n69(3);
    public static final n69 k0 = new n69(4);
    public static final n69 l0 = new n69(5);
    public static final n69 m0 = new n69(6);
    public static final n69 n0 = new n69(7);
    public static final n69 o0 = new n69(8);
    public static final w57 q0 = new w57(20);
    public static final n69 r0 = new n69(10);
    public static final q0a s0 = new q0a();
    public static final n69 t0 = new n69(12);

    public /* synthetic */ n69(byte b) {
        this.X = b;
    }

    public static void D(Context context, boolean z) {
        Object tg7Var;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService(JobScheduler.class);
        if (jobScheduler == null) {
            return;
        }
        if (!z) {
            jobScheduler.cancel(4201);
            return;
        }
        JobInfo pendingJob = jobScheduler.getPendingJob(4201);
        if (pendingJob != null && pendingJob.isPeriodic() && pendingJob.getIntervalMillis() == 21600000 && pendingJob.isPersisted()) {
            return;
        }
        try {
            tg7Var = Integer.valueOf(jobScheduler.schedule(new JobInfo.Builder(4201, new ComponentName(context, (Class<?>) UpdateCheckJob.class)).setPeriodic(21600000L).setRequiredNetworkType(1).setPersisted(true).build()));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("AuvalysUpdate", "background check not scheduled: ".concat(thA.getClass().getSimpleName()));
        }
    }

    public static ej4 F(List list, float f, float f2, int i) {
        return new ej4(list, null, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f) & 4294967295L), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f2) & 4294967295L));
    }

    public static ej4 G(g76[] g76VarArr, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = Float.POSITIVE_INFINITY;
        }
        return t((g76[]) Arrays.copyOf(g76VarArr, g76VarArr.length), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.hardware.camera2.params.OutputConfiguration] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.hardware.camera2.params.OutputConfiguration] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.hardware.camera2.params.OutputConfiguration] */
    public static jj m(Surface surface, Integer num, js5 js5Var, s36 s36Var, w36 w36Var, r36 r36Var, u36 u36Var, List list, Size size, boolean z, int i, String str, int i2) {
        Class cls;
        ?? outputConfiguration;
        Surface outputConfiguration2 = surface;
        js5 js5Var2 = js5.q0;
        Integer num2 = (i2 & 2) != 0 ? null : num;
        js5 js5Var3 = (i2 & 4) != 0 ? js5Var2 : js5Var;
        boolean z2 = (i2 & 512) != 0 ? false : z;
        int i3 = (i2 & 1024) != 0 ? -1 : i;
        js5Var3.getClass();
        list.getClass();
        if (js5Var3 == js5.t0 && Build.VERSION.SDK_INT >= 35) {
            if (num2 == null) {
                qi0.p("Required value was null.");
                return null;
            }
            if (size == null) {
                qi0.p("Required value was null.");
                return null;
            }
            outputConfiguration = up.e(num2.intValue(), size);
        } else if (js5Var3 != js5Var2) {
            if (size == null) {
                qi0.p("Size must defined when creating a deferred OutputConfiguration.");
                return null;
            }
            if (js5Var3 == js5.s0) {
                cls = SurfaceTexture.class;
            } else if (js5Var3 == js5.r0) {
                cls = SurfaceHolder.class;
            } else if (js5Var3 != js5.u0) {
                if (js5Var3 != js5.v0) {
                    df5.t("Unsupported OutputType: ", js5Var3);
                    return null;
                }
                if (Build.VERSION.SDK_INT < 35) {
                    qi0.p("OutputType.MEDIA_RECORDER requires API 35 or higher.");
                    return null;
                }
                cls = MediaRecorder.class;
            } else {
                if (Build.VERSION.SDK_INT < 35) {
                    qi0.p("OutputType.MEDIA_CODEC requires API 35 or higher.");
                    return null;
                }
                cls = MediaCodec.class;
            }
            outputConfiguration = new OutputConfiguration(size, cls);
        } else {
            if (outputConfiguration2 == null) {
                qi0.p("non-null surface!");
                return null;
            }
            try {
                outputConfiguration2 = i3 != -1 ? new OutputConfiguration(i3, outputConfiguration2) : new OutputConfiguration(outputConfiguration2);
                outputConfiguration = outputConfiguration2;
            } catch (Throwable th) {
                Log.w("CXCP", "Failed to create an OutputConfiguration for " + outputConfiguration2 + "!", th);
                return null;
            }
        }
        if (z2) {
            outputConfiguration.enableSurfaceSharing();
        }
        if (str != null) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 < 28) {
                w57.d(u06.l("physicalCameraId is not supported on API ", i4, " (requires API 28)"));
                return null;
            }
            if (i4 >= 28) {
                outputConfiguration.setPhysicalCameraId(str);
            }
        }
        if (s36Var != null) {
            int i5 = Build.VERSION.SDK_INT;
            int i6 = s36Var.a;
            if (i5 >= 33) {
                outputConfiguration.setMirrorMode(i6);
            } else if (i6 != 0) {
                Log.w("CXCP", "Cannot set mirrorMode to a non-default value on API " + i5 + ". This may result in unexpected behavior. Requested " + s36.a(i6));
            }
        }
        if (w36Var != null) {
            int i7 = Build.VERSION.SDK_INT;
            int i8 = w36Var.a;
            if (i7 >= 33) {
                outputConfiguration.setTimestampBase(i8);
            } else if (i8 != 0) {
                Log.i("CXCP", "The timestamp base on API " + i7 + " will default to TIMESTAMP_BASE_DEFAULT, with which the camera device adjusts timestamps based on the output target. Requested " + w36.a(i8));
            }
        }
        if (r36Var != null) {
            int i9 = Build.VERSION.SDK_INT;
            long j = r36Var.a;
            if (i9 >= 33) {
                outputConfiguration.setDynamicRangeProfile(j);
            } else if (j != 1) {
                Log.w("CXCP", "Cannot set dynamicRangeProfile to a non-default value on API " + i9 + ". This may result in unexpected behavior. Requested " + r36.a(j));
            }
        }
        if (u36Var != null && Build.VERSION.SDK_INT >= 33) {
            outputConfiguration.setStreamUseCase(u36Var.a);
        }
        if (!list.isEmpty()) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    outputConfiguration.addSensorPixelModeUsed(((t36) it.next()).a);
                }
            } else {
                Log.w("CXCP", "Cannot add sensorPixelModeUsed value on API " + i10 + ". This may result in unexpected behavior. Requested " + list);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            outputConfiguration.getMaxSharedSurfaceCount();
        }
        return new jj(outputConfiguration);
    }

    public static boolean o(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, int i3) {
        Object tg7Var;
        try {
            tg7Var = Boolean.valueOf(videoCapabilities.isSizeSupported(i, i2) && videoCapabilities.areSizeAndRateSupported(i, i2, (double) i3));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object obj = Boolean.FALSE;
        if (tg7Var instanceof tg7) {
            tg7Var = obj;
        }
        return ((Boolean) tg7Var).booleanValue();
    }

    public static ArrayList p(or6 or6Var) {
        or6Var.getClass();
        List list = us9.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue != 720) {
                g76 g76VarA = us9.a(or6Var, iIntValue);
                if (o0.E(((Number) g76VarA.X).intValue(), ((Number) g76VarA.Y).intValue(), 24)) {
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static ej4 q(List list, float f, int i) {
        return new ej4(list, null, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
    }

    public static ej4 r(g76[] g76VarArr, float f, float f2) {
        return t((g76[]) Arrays.copyOf(g76VarArr, g76VarArr.length), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void s(Context context) {
        Context applicationContext = context.getApplicationContext();
        ek9 ek9Var = ek9.a;
        applicationContext.getClass();
        long jE = ek9.e(applicationContext);
        File fileH = ek9.h(applicationContext);
        File[] fileArrListFiles = fileH.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                arrayList.add(file);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        gd7 gd7Var = qk9.a;
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            File file2 = (File) obj;
            String name = file2.getName();
            name.getClass();
            arrayList2.add(new oi0(name, file2.lastModified()));
            arrayList = arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            int i3 = i2 + 1;
            oi0 oi0Var = (oi0) obj2;
            e75 e75VarC = qk9.a.c(oi0Var.a);
            e75 e75VarC2 = qk9.b.c(oi0Var.a);
            boolean z = jCurrentTimeMillis - oi0Var.b > 259200000;
            if (e75VarC2 != null) {
                Long lQ = zp8.Q((String) ((c75) e75VarC2.a()).get(1));
                if ((lQ != null ? lQ.longValue() : Long.MAX_VALUE) <= jE || z) {
                    arrayList3.add(obj2);
                }
            } else if (e75VarC != null) {
                Long lQ2 = zp8.Q((String) ((c75) e75VarC.a()).get(1));
                if ((lQ2 != null ? lQ2.longValue() : Long.MAX_VALUE) <= jE || z) {
                }
            }
            i2 = i3;
        }
        ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            arrayList4.add(((oi0) obj3).a);
        }
        int size4 = arrayList4.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj4 = arrayList4.get(i5);
            i5++;
            new File(fileH, (String) obj4).delete();
        }
        SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("update_state", 0);
        sharedPreferences.getClass();
        long j = sharedPreferences.getLong("pending_code", 0L);
        if (1 <= j && j <= jE) {
            SharedPreferences sharedPreferences2 = applicationContext.getApplicationContext().getSharedPreferences("update_state", 0);
            sharedPreferences2.getClass();
            sharedPreferences2.edit().remove("pending_code").remove("session_id").commit();
        }
        zk9 zk9Var = (zk9) ek9.c.X.getValue();
        if ((zk9Var instanceof sk9) || (zk9Var instanceof yk9)) {
            return;
        }
        try {
            new xw5(applicationContext).b.cancel(null, 4211);
        } catch (Throwable unused) {
        }
    }

    public static ej4 t(g76[] g76VarArr, long j, long j2) {
        ArrayList arrayList = new ArrayList(g76VarArr.length);
        for (g76 g76Var : g76VarArr) {
            p81 p81Var = (p81) g76Var.Y;
            long j3 = p81Var.a;
            arrayList.add(p81Var);
        }
        ArrayList arrayList2 = new ArrayList(g76VarArr.length);
        for (g76 g76Var2 : g76VarArr) {
            arrayList2.add(Float.valueOf(((Number) g76Var2.X).floatValue()));
        }
        return new ej4(arrayList, arrayList2, j, j2);
    }

    public static ej4 u(List list, long j) {
        return new ej4(list, null, 0L, j);
    }

    public static aq v(String str) {
        Object next;
        str.getClass();
        if (str.equals("plus_jakarta_sans")) {
            return aq.k0;
        }
        dg2 dg2Var = aq.n0;
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((aq) next).X.equals(str)) {
                break;
            }
        }
        aq aqVar = (aq) next;
        return aqVar == null ? aq.k0 : aqVar;
    }

    public static ya w(String str) {
        Object next;
        str.getClass();
        dg2 dg2Var = ya.k0;
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((ya) next).X.equalsIgnoreCase(str)) {
                break;
            }
        }
        return (ya) next;
    }

    public static t57 x(List list, long j, float f) {
        return new t57(list, null, j, f);
    }

    public static t57 z(g76[] g76VarArr, long j, float f) {
        ArrayList arrayList = new ArrayList(g76VarArr.length);
        for (g76 g76Var : g76VarArr) {
            p81 p81Var = (p81) g76Var.Y;
            long j2 = p81Var.a;
            arrayList.add(p81Var);
        }
        ArrayList arrayList2 = new ArrayList(g76VarArr.length);
        for (g76 g76Var2 : g76VarArr) {
            arrayList2.add(Float.valueOf(((Number) g76Var2.X).floatValue()));
        }
        return new t57(arrayList, arrayList2, j, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A(Context context, fk1 fk1Var) {
        zj9 zj9Var;
        Context applicationContext;
        aj0 aj0Var;
        aj0 aj0Var2;
        boolean z;
        Context context2;
        ox0 ox0Var;
        mk9 mk9Var;
        long j;
        long jLongValue;
        du6 du6Var;
        Long l;
        dj9 dj9Var = dj9.a;
        if (fk1Var instanceof zj9) {
            zj9Var = (zj9) fk1Var;
            int i = zj9Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zj9Var.o0 = i - Integer.MIN_VALUE;
            } else {
                zj9Var = new zj9(this, fk1Var);
            }
        }
        Object objX0 = zj9Var.m0;
        jm1 jm1Var = jm1.X;
        int i2 = zj9Var.o0;
        byte b = 16;
        byte b2 = 0;
        byte b3 = 1;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objX0);
            applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            aj0Var = y76.D(applicationContext).e;
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            ak9 ak9Var = new ak9(aj0Var, ek1Var, b2);
            zj9Var.h0 = applicationContext;
            zj9Var.i0 = aj0Var;
            zj9Var.o0 = 1;
            objX0 = rr5.x0(mw1Var, ak9Var, zj9Var);
            if (objX0 != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        x32.R(objX0);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = zj9Var.l0;
                z = zj9Var.k0;
                mk9Var = zj9Var.j0;
                aj0Var2 = zj9Var.i0;
                context2 = zj9Var.h0;
                x32.R(objX0);
                jLongValue = ((Number) objX0).longValue();
                gd7 gd7Var = qk9.a;
                long j2 = mk9Var.a;
                context2.getClass();
                boolean zB = jl8.b(context2);
                ek9 ek9Var = ek9.a;
                boolean z2 = ek9.f <= 0;
                if (z && zB && !z2 && j2 > j && j2 > jLongValue) {
                    sw5 sw5VarC = jl8.c(context2);
                    sw5VarC.e = sw5.c(context2.getString(R.string.update_title));
                    sw5VarC.f = sw5.c(context2.getString(R.string.update_notify_text, mk9Var.b));
                    sw5VarC.g = jl8.k(1, context2);
                    sw5VarC.d(16, true);
                    sw5VarC.p = "recommendation";
                    Notification notificationB = sw5VarC.b();
                    notificationB.getClass();
                    jl8.n(context2, 4210, notificationB);
                    du6Var = pk9.b;
                    l = new Long(Math.max(jLongValue, mk9Var.a));
                    zj9Var.h0 = null;
                    zj9Var.i0 = null;
                    zj9Var.j0 = null;
                    zj9Var.k0 = z;
                    zj9Var.l0 = j;
                    zj9Var.o0 = 4;
                    if (aj0Var2.q1(du6Var, l, zj9Var) != jm1Var) {
                        return jm1Var;
                    }
                }
                return dj9Var;
            }
            z = zj9Var.k0;
            aj0 aj0Var3 = zj9Var.i0;
            applicationContext = zj9Var.h0;
            x32.R(objX0);
            aj0Var2 = aj0Var3;
            context2 = applicationContext;
            tx0 tx0Var = (tx0) objX0;
            ox0Var = !(tx0Var instanceof ox0) ? (ox0) tx0Var : null;
            if (ox0Var != null && (mk9Var = ox0Var.a) != null) {
                ek9 ek9Var2 = ek9.a;
                context2.getClass();
                long jE = ek9.e(context2);
                px1 px1Var2 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                ak9 ak9Var2 = new ak9(aj0Var2, ek1Var, b3);
                zj9Var.h0 = context2;
                zj9Var.i0 = aj0Var2;
                zj9Var.j0 = mk9Var;
                zj9Var.k0 = z;
                zj9Var.l0 = jE;
                zj9Var.o0 = 3;
                objX0 = rr5.x0(mw1Var2, ak9Var2, zj9Var);
                if (objX0 != jm1Var) {
                    j = jE;
                    jLongValue = ((Number) objX0).longValue();
                    gd7 gd7Var2 = qk9.a;
                    long j22 = mk9Var.a;
                    context2.getClass();
                    boolean zB2 = jl8.b(context2);
                    ek9 ek9Var3 = ek9.a;
                    if (ek9.f <= 0) {
                    }
                    if (z) {
                        sw5 sw5VarC2 = jl8.c(context2);
                        sw5VarC2.e = sw5.c(context2.getString(R.string.update_title));
                        sw5VarC2.f = sw5.c(context2.getString(R.string.update_notify_text, mk9Var.b));
                        sw5VarC2.g = jl8.k(1, context2);
                        sw5VarC2.d(16, true);
                        sw5VarC2.p = "recommendation";
                        Notification notificationB2 = sw5VarC2.b();
                        notificationB2.getClass();
                        jl8.n(context2, 4210, notificationB2);
                        du6Var = pk9.b;
                        l = new Long(Math.max(jLongValue, mk9Var.a));
                        zj9Var.h0 = null;
                        zj9Var.i0 = null;
                        zj9Var.j0 = null;
                        zj9Var.k0 = z;
                        zj9Var.l0 = j;
                        zj9Var.o0 = 4;
                        if (aj0Var2.q1(du6Var, l, zj9Var) != jm1Var) {
                        }
                    }
                }
                return jm1Var;
            }
            return dj9Var;
        }
        aj0Var = zj9Var.i0;
        applicationContext = zj9Var.h0;
        x32.R(objX0);
        boolean zBooleanValue = ((Boolean) objX0).booleanValue();
        if (!zBooleanValue) {
            applicationContext.getClass();
            D(applicationContext, false);
            return dj9Var;
        }
        px1 px1Var3 = w32.a;
        mw1 mw1Var3 = mw1.Z;
        v7 v7Var = new v7(applicationContext, ek1Var, b);
        zj9Var.h0 = applicationContext;
        zj9Var.i0 = aj0Var;
        zj9Var.k0 = zBooleanValue;
        zj9Var.o0 = 2;
        Object objX02 = rr5.x0(mw1Var3, v7Var, zj9Var);
        if (objX02 != jm1Var) {
            aj0Var2 = aj0Var;
            z = zBooleanValue;
            objX0 = objX02;
            context2 = applicationContext;
            tx0 tx0Var2 = (tx0) objX0;
            if (!(tx0Var2 instanceof ox0)) {
            }
            if (ox0Var != null) {
                ek9 ek9Var22 = ek9.a;
                context2.getClass();
                long jE2 = ek9.e(context2);
                px1 px1Var22 = w32.a;
                mw1 mw1Var22 = mw1.Z;
                ak9 ak9Var22 = new ak9(aj0Var2, ek1Var, b3);
                zj9Var.h0 = context2;
                zj9Var.i0 = aj0Var2;
                zj9Var.j0 = mk9Var;
                zj9Var.k0 = z;
                zj9Var.l0 = jE2;
                zj9Var.o0 = 3;
                objX0 = rr5.x0(mw1Var22, ak9Var22, zj9Var);
                if (objX0 != jm1Var) {
                }
            }
            return dj9Var;
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object B(bq bqVar, gc gcVar, Boolean bool, fk1 fk1Var) {
        m5a m5aVar;
        if (fk1Var instanceof m5a) {
            m5aVar = (m5a) fk1Var;
            int i = m5aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m5aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                m5aVar = new m5a(this, fk1Var);
            }
        }
        Object obj = m5aVar.h0;
        int i2 = m5aVar.j0;
        if (i2 == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            pv pvVar = new pv((Object) bqVar, (Object) gcVar, (Object) bool, (ek1) null, (byte) 10);
            m5aVar.j0 = 1;
            Object objX0 = rr5.x0(mw1Var, pvVar, m5aVar);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object C(bq bqVar, oc9 oc9Var, fk1 fk1Var) {
        n5a n5aVar;
        a76 a76VarE;
        Object objV;
        oc9 oc9Var2 = oc9Var;
        if (fk1Var instanceof n5a) {
            n5aVar = (n5a) fk1Var;
            int i = n5aVar.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                n5aVar.l0 = i - Integer.MIN_VALUE;
            } else {
                n5aVar = new n5a(this, fk1Var);
            }
        }
        Object obj = n5aVar.j0;
        int i2 = n5aVar.l0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            if (oc9Var2.n != null || oc9Var2.o != null || oc9Var2.q != null || oc9Var2.k) {
                a76VarE = bqVar.a().E();
                String str = oc9Var2.a;
                n5aVar.h0 = oc9Var2;
                n5aVar.i0 = a76VarE;
                n5aVar.l0 = 1;
                objV = sd0.V(n5aVar, new y05(str, (byte) 13), a76VarE.a, true, false);
                if (objV != jm1Var) {
                }
                return jm1Var;
            }
            return dj9Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        a76 a76Var = n5aVar.i0;
        oc9 oc9Var3 = n5aVar.h0;
        x32.R(obj);
        a76VarE = a76Var;
        oc9Var2 = oc9Var3;
        objV = obj;
        zc8 zc8Var = (zc8) objV;
        if (zc8Var == null) {
            zc8Var = new zc8(oc9Var2.a, 510);
        }
        zc8 zc8Var2 = zc8Var;
        String str2 = oc9Var2.n;
        if (str2 == null) {
            str2 = zc8Var2.d;
        }
        String str3 = str2;
        String str4 = oc9Var2.o;
        if (str4 == null) {
            str4 = zc8Var2.e;
        }
        String str5 = str4;
        String str6 = oc9Var2.q;
        if (str6 == null) {
            str6 = zc8Var2.b;
        }
        zc8 zc8VarA = zc8.a(zc8Var2, str6, null, str3, str5, zc8Var2.f || oc9Var2.k, null, null, 453);
        if (!zc8VarA.equals(zc8Var2)) {
            n5aVar.h0 = null;
            n5aVar.i0 = null;
            n5aVar.l0 = 2;
            Object objV2 = sd0.V(n5aVar, new ac4(a76VarE, zc8VarA, (byte) 28), a76VarE.a, false, true);
            if (objV2 != jm1Var) {
                objV2 = dj9Var;
            }
            if (objV2 == jm1Var) {
                return jm1Var;
            }
        }
        return dj9Var;
    }

    public boolean E(int i, int i2, int i3) {
        List listN = n();
        ArrayList arrayList = new ArrayList(j81.r0(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(((ts9) it.next()).b);
        }
        if (arrayList.isEmpty()) {
            if (Math.max(i, i2) <= 1920 && i3 <= 30) {
                return true;
            }
        } else if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                MediaCodecInfo.VideoCapabilities videoCapabilities = (MediaCodecInfo.VideoCapabilities) obj;
                if (o(videoCapabilities, i, i2, i3) || o(videoCapabilities, i2, i, i3)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.xs, defpackage.at
    public float a() {
        switch (this.X) {
        }
        return 0.0f;
    }

    @Override // defpackage.tz1
    public boolean b(SSLSocket sSLSocket) {
        return zp8.N(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.p20
    public void c(sk7 sk7Var, kg7 kg7Var) {
        kg7Var.getClass();
    }

    @Override // defpackage.xs
    public void d(r02 r02Var, int i, int[] iArr, y64 y64Var, int[] iArr2) {
        byte b = this.X;
        y64 y64Var2 = y64.X;
        switch (b) {
            case 21:
                if (y64Var != y64Var2) {
                    rw.T(i, iArr, iArr2, true);
                    break;
                } else {
                    rw.T(i, iArr, iArr2, false);
                    break;
                }
            case 22:
                if (y64Var != y64Var2) {
                    rw.U(i, iArr, iArr2, true);
                    break;
                } else {
                    rw.U(i, iArr, iArr2, false);
                    break;
                }
            default:
                if (y64Var != y64Var2) {
                    rw.V(i, iArr, iArr2, true);
                    break;
                } else {
                    rw.V(i, iArr, iArr2, false);
                    break;
                }
        }
    }

    @Override // defpackage.p0a
    public l0a g(Context context, s02 s02Var) {
        Context baseContext = context;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                baseContext = context;
                break;
            }
            if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService)) {
                break;
            }
            ContextWrapper contextWrapper = (ContextWrapper) baseContext;
            if (contextWrapper.getBaseContext() == null) {
                break;
            }
            baseContext = contextWrapper.getBaseContext();
            baseContext.getClass();
        }
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            yd0.b.getClass();
            int i = Build.VERSION.SDK_INT;
            return new l0a(new wd0((i >= 30 ? zd0.X : i >= 29 ? t.D0 : i >= 28 ? t.C0 : t.B0).a(activity)), s02Var.c(activity));
        }
        if (!(baseContext instanceof InputMethodService) && !(baseContext instanceof Application)) {
            qi0.n("Must provide a UiContext or Application Context");
            return null;
        }
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        defaultDisplay.getClass();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new l0a(new Rect(0, 0, point.x, point.y), s02Var.c(context));
    }

    @Override // defpackage.tz1
    public ib8 h(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new bl(superclass);
    }

    @Override // defpackage.at
    public void i(r02 r02Var, int i, int[] iArr, int[] iArr2) {
        switch (this.X) {
            case 21:
                rw.T(i, iArr, iArr2, false);
                break;
            case 22:
                rw.U(i, iArr, iArr2, false);
                break;
            default:
                rw.V(i, iArr, iArr2, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized List n() {
        ge2 ge2Var;
        ArrayList tg7Var;
        ge2 ge2Var2;
        Object tg7Var2;
        boolean z;
        ge2Var = p0;
        if (ge2Var == null) {
            try {
                MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                codecInfos.getClass();
                ArrayList arrayList = new ArrayList();
                for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                    if (mediaCodecInfo.isEncoder()) {
                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                        supportedTypes.getClass();
                        int length = supportedTypes.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            if (zp8.G(supportedTypes[i], "video/avc")) {
                                arrayList.add(mediaCodecInfo);
                                break;
                            }
                            i++;
                        }
                    }
                }
                tg7Var = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) obj;
                    Object obj2 = null;
                    try {
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo2.getCapabilitiesForType("video/avc");
                        MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                        if (videoCapabilities != null) {
                            String name = mediaCodecInfo2.getName();
                            name.getClass();
                            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
                            codecProfileLevelArr.getClass();
                            int length2 = codecProfileLevelArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    z = false;
                                    break;
                                }
                                if (codecProfileLevelArr[i3].profile == 8) {
                                    z = true;
                                    break;
                                }
                                i3++;
                            }
                            tg7Var2 = new ts9(name, videoCapabilities, z);
                        } else {
                            tg7Var2 = null;
                        }
                    } catch (Throwable th) {
                        tg7Var2 = new tg7(th);
                    }
                    if (!(tg7Var2 instanceof tg7)) {
                        obj2 = tg7Var2;
                    }
                    ts9 ts9Var = (ts9) obj2;
                    if (ts9Var != null) {
                        tg7Var.add(ts9Var);
                    }
                }
            } catch (Throwable th2) {
                tg7Var = new tg7(th2);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA == null) {
                ge2Var2 = tg7Var;
            } else {
                Log.w("AuvalysPoster", "encoder list cannot be read", thA);
                ge2Var2 = ge2.X;
            }
            p0 = ge2Var2;
            ge2Var = ge2Var2;
        }
        return ge2Var;
    }

    public String toString() {
        switch (this.X) {
            case 21:
                return "Arrangement#Center";
            case 22:
                return "Arrangement#SpaceBetween";
            case 23:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.rb0
    public long f(long j) {
        return j;
    }
}
