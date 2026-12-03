package defpackage;

import android.graphics.ColorSpace;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.ExtensionSessionConfiguration;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qf implements yn0 {
    public final lp0 X;
    public final CameraDevice Y;
    public final String Z;
    public final fm0 h0;
    public final xd5 i0;
    public final x89 j0;
    public final ky k0;
    public final py l0;

    public qf(lp0 lp0Var, CameraDevice cameraDevice, String str, fm0 fm0Var, xd5 xd5Var, x89 x89Var) {
        lp0Var.getClass();
        str.getClass();
        fm0Var.getClass();
        x89Var.getClass();
        this.X = lp0Var;
        this.Y = cameraDevice;
        this.Z = str;
        this.h0 = fm0Var;
        this.i0 = xd5Var;
        this.j0 = x89Var;
        this.k0 = rw.t(false);
        this.l0 = rw.w(null);
    }

    @Override // defpackage.yn0
    public final void E() {
        xy7 xy7Var;
        if (!this.k0.a() || (xy7Var = (xy7) this.l0.a) == null) {
            return;
        }
        f(xy7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0280 A[Catch: all -> 0x00c6, TryCatch #0 {all -> 0x00c6, blocks: (B:29:0x00ac, B:31:0x00b8, B:33:0x00be, B:39:0x00d6, B:40:0x00f6, B:43:0x0100, B:45:0x0106, B:51:0x014a, B:52:0x016d, B:54:0x0173, B:55:0x0181, B:56:0x018b, B:58:0x0191, B:60:0x01a3, B:62:0x01b0, B:63:0x01b4, B:65:0x01c6, B:68:0x01cf, B:69:0x01d2, B:71:0x01d4, B:72:0x01d7, B:46:0x010a, B:48:0x0126, B:93:0x022b, B:95:0x022f, B:104:0x025c, B:111:0x027a, B:113:0x0280, B:115:0x0284, B:117:0x0288, B:119:0x028c, B:122:0x0291, B:124:0x0295, B:125:0x029b, B:126:0x029c), top: B:141:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0302 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022f A[Catch: all -> 0x00c6, TryCatch #0 {all -> 0x00c6, blocks: (B:29:0x00ac, B:31:0x00b8, B:33:0x00be, B:39:0x00d6, B:40:0x00f6, B:43:0x0100, B:45:0x0106, B:51:0x014a, B:52:0x016d, B:54:0x0173, B:55:0x0181, B:56:0x018b, B:58:0x0191, B:60:0x01a3, B:62:0x01b0, B:63:0x01b4, B:65:0x01c6, B:68:0x01cf, B:69:0x01d2, B:71:0x01d4, B:72:0x01d7, B:46:0x010a, B:48:0x0126, B:93:0x022b, B:95:0x022f, B:104:0x025c, B:111:0x027a, B:113:0x0280, B:115:0x0284, B:117:0x0288, B:119:0x028c, B:122:0x0291, B:124:0x0295, B:125:0x029b, B:126:0x029c), top: B:141:0x0038 }] */
    @Override // defpackage.yn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(oy7 oy7Var) throws Throwable {
        xa2 xa2Var;
        long j;
        String str;
        String str2;
        long j2;
        String str3;
        String str4;
        xa2 xa2Var2;
        fm0 fm0Var;
        String str5;
        xy7 xy7Var;
        long j3;
        xa2 xa2Var3;
        String str6;
        boolean z;
        dj9 dj9Var;
        int i;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Executor executor;
        xa2 xa2Var4 = xa2.NANOSECONDS;
        String str7 = " - ";
        CameraDevice cameraDevice = this.Y;
        List list = oy7Var.b;
        nu0 nu0Var = oy7Var.e;
        g76 g76VarD = d(nu0Var);
        boolean zBooleanValue = ((Boolean) g76VarD.X).booleanValue();
        xy7 xy7Var2 = (xy7) g76VarD.Y;
        if (!zBooleanValue) {
            return false;
        }
        if (xy7Var2 != null) {
            f(xy7Var2);
        }
        String str8 = this.Z;
        String strM = u06.m("CXCP#createCaptureSession-", str8);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                Trace.beginSection(strM);
                fm0Var = this.h0;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            xa2Var = xa2Var4;
            j = jElapsedRealtimeNanos;
            str = "%.3f ms";
            str2 = strM;
        }
        try {
            i2 = oy7Var.a;
            arrayList = oy7Var.c;
            str6 = " - ";
        } catch (Exception e) {
            e = e;
            str5 = strM;
            xy7Var = xy7Var2;
            j3 = jElapsedRealtimeNanos;
            xa2Var3 = xa2Var4;
            str6 = " - ";
        } catch (Throwable th3) {
            th = th3;
            str3 = strM;
            j2 = jElapsedRealtimeNanos;
            str4 = "%.3f ms";
            xa2Var = xa2Var4;
            str = str4;
            str2 = str3;
            j = j2;
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(str2, str7, String.format(null, str, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, j, xa2Var)}, 1)), "CXCP");
            throw th;
        }
        try {
            str4 = "%.3f ms";
            try {
                try {
                    arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        try {
                            Object obj = arrayList.get(i3);
                            i3++;
                            ArrayList arrayList3 = arrayList;
                            jj jjVar = (jj) obj;
                            int i4 = size;
                            arrayList2.add((OutputConfiguration) jjVar.e(OutputConfiguration.class));
                            size = i4;
                            arrayList = arrayList3;
                        } catch (Throwable th4) {
                            th = th4;
                            xa2Var = xa2Var4;
                            j = jElapsedRealtimeNanos;
                            str2 = strM;
                            str7 = str6;
                            str = str4;
                            Trace.endSection();
                            long jElapsedRealtimeNanos22 = SystemClock.elapsedRealtimeNanos();
                            ww1 ww1Var2 = ta2.Y;
                            fo0.A(str2, str7, String.format(null, str, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos22, j, xa2Var)}, 1)), "CXCP");
                            throw th;
                        }
                    }
                    executor = oy7Var.d;
                    xy7Var = xy7Var2;
                } catch (Throwable th5) {
                    th = th5;
                    str3 = strM;
                }
            } catch (Exception e2) {
                e = e2;
                str5 = strM;
                xy7Var = xy7Var2;
            }
            try {
            } catch (Exception e3) {
                e = e3;
                str5 = strM;
                j3 = jElapsedRealtimeNanos;
                xa2Var3 = xa2Var4;
                if (e instanceof CameraAccessException) {
                }
                dj9Var = null;
                z = false;
                Trace.endSection();
                long jElapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
                ww1 ww1Var3 = ta2.Y;
                String str9 = str6;
                String str10 = str5;
                fo0.A(str10, str9, String.format(null, str4, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos3, j3, xa2Var3)}, 1)), "CXCP");
                if (dj9Var == null) {
                }
                if (dj9Var != null) {
                }
            } catch (Throwable th6) {
                th = th6;
                str3 = strM;
                j2 = jElapsedRealtimeNanos;
                xa2Var2 = xa2Var4;
                xa2Var = xa2Var2;
                str7 = str6;
                str = str4;
                str2 = str3;
                j = j2;
                Trace.endSection();
                long jElapsedRealtimeNanos222 = SystemClock.elapsedRealtimeNanos();
                ww1 ww1Var22 = ta2.Y;
                fo0.A(str2, str7, String.format(null, str, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos222, j, xa2Var)}, 1)), "CXCP");
                throw th;
            }
            try {
                xa2Var3 = xa2Var4;
                str5 = strM;
                j3 = jElapsedRealtimeNanos;
                try {
                    zf zfVar = new zf(this, nu0Var, xy7Var, this.h0, this.i0, this.j0.a());
                    executor.getClass();
                    SessionConfiguration sessionConfigurationG = e4.g(i2, arrayList2, executor, zfVar);
                    if (list != null) {
                        if (Build.VERSION.SDK_INT >= 31) {
                            sessionConfigurationG.setInputConfiguration(sg0.Y(str8, list));
                        } else {
                            sessionConfigurationG.setInputConfiguration(new InputConfiguration(((xq3) i81.i1(list)).a, ((xq3) i81.i1(list)).b, ((xq3) i81.i1(list)).c));
                        }
                    }
                    String str11 = oy7Var.h;
                    if (Build.VERSION.SDK_INT >= 34 && str11 != null) {
                        ColorSpace.Named namedM0 = r55.m0(str11);
                        if (namedM0 != null) {
                            sessionConfigurationG.setColorSpace(namedM0);
                        } else {
                            Log.w("CXCP", "Provided session color space " + str11 + " is not supported");
                        }
                    } else if (str11 != null) {
                        Log.w("CXCP", "Failed to set session color space to " + str11 + ", at least API level 34 is required");
                    }
                    try {
                        Trace.beginSection("createCaptureRequest");
                        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(oy7Var.f);
                        Trace.endSection();
                        builderCreateCaptureRequest.getClass();
                        Set set = (Set) ((uk0) this.X).n0.getValue();
                        ArrayList arrayList4 = new ArrayList(j81.r0(set, 10));
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            arrayList4.add(((CaptureRequest.Key) it.next()).getName());
                        }
                        for (Map.Entry entry : oy7Var.g.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            if ((key instanceof CaptureRequest.Key) && arrayList4.contains(((CaptureRequest.Key) key).getName())) {
                                y12.y0(builderCreateCaptureRequest, key, value);
                            }
                        }
                        CaptureRequest captureRequestBuild = builderCreateCaptureRequest.build();
                        captureRequestBuild.getClass();
                        sessionConfigurationG.setSessionParameters(captureRequestBuild);
                        try {
                            Trace.beginSection("Api28Compat.createCaptureSession");
                            cameraDevice.createCaptureSession(sessionConfigurationG);
                            Trace.endSection();
                            dj9Var = dj9.a;
                        } finally {
                        }
                    } finally {
                    }
                } catch (Exception e4) {
                    e = e4;
                    if (e instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                        int reason = cameraAccessException.getReason();
                        boolean z2 = true;
                        if (reason != 1) {
                            if (reason == 2) {
                                i = 6;
                            } else if (reason == 3) {
                                i = 0;
                            } else if (reason == 4) {
                                i = 1;
                            } else if (reason != 5) {
                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                i = 11;
                            } else {
                                i = 2;
                            }
                            z2 = true;
                        } else {
                            i = 3;
                        }
                        fm0Var.a(i, str8, z2);
                    } else {
                        if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                            if (!(e instanceof IllegalStateException)) {
                                throw e;
                            }
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                        z = false;
                        fm0Var.a(9, str8, false);
                        dj9Var = null;
                        Trace.endSection();
                        long jElapsedRealtimeNanos32 = SystemClock.elapsedRealtimeNanos();
                        ww1 ww1Var32 = ta2.Y;
                        String str92 = str6;
                        String str102 = str5;
                        fo0.A(str102, str92, String.format(null, str4, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos32, j3, xa2Var3)}, 1)), "CXCP");
                        if (dj9Var == null) {
                        }
                        if (dj9Var != null) {
                        }
                    }
                    dj9Var = null;
                    z = false;
                    Trace.endSection();
                    long jElapsedRealtimeNanos322 = SystemClock.elapsedRealtimeNanos();
                    ww1 ww1Var322 = ta2.Y;
                    String str922 = str6;
                    String str1022 = str5;
                    fo0.A(str1022, str922, String.format(null, str4, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos322, j3, xa2Var3)}, 1)), "CXCP");
                    if (dj9Var == null) {
                    }
                    if (dj9Var != null) {
                    }
                }
            } catch (Exception e5) {
                e = e5;
                str5 = strM;
                xa2Var3 = xa2Var4;
                j3 = jElapsedRealtimeNanos;
            } catch (Throwable th7) {
                th = th7;
                str3 = strM;
                xa2Var2 = xa2Var4;
                j2 = jElapsedRealtimeNanos;
                xa2Var = xa2Var2;
                str7 = str6;
                str = str4;
                str2 = str3;
                j = j2;
                Trace.endSection();
                long jElapsedRealtimeNanos2222 = SystemClock.elapsedRealtimeNanos();
                ww1 ww1Var222 = ta2.Y;
                fo0.A(str2, str7, String.format(null, str, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2222, j, xa2Var)}, 1)), "CXCP");
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            str5 = strM;
            xy7Var = xy7Var2;
            j3 = jElapsedRealtimeNanos;
            xa2Var3 = xa2Var4;
            str4 = "%.3f ms";
            if (e instanceof CameraAccessException) {
            }
            dj9Var = null;
            z = false;
            Trace.endSection();
            long jElapsedRealtimeNanos3222 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var3222 = ta2.Y;
            String str9222 = str6;
            String str10222 = str5;
            fo0.A(str10222, str9222, String.format(null, str4, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos3222, j3, xa2Var3)}, 1)), "CXCP");
            if (dj9Var == null) {
            }
            if (dj9Var != null) {
            }
        } catch (Throwable th8) {
            th = th8;
            str3 = strM;
            j2 = jElapsedRealtimeNanos;
            xa2Var2 = xa2Var4;
            str4 = "%.3f ms";
        }
        z = false;
        Trace.endSection();
        long jElapsedRealtimeNanos32222 = SystemClock.elapsedRealtimeNanos();
        ww1 ww1Var32222 = ta2.Y;
        String str92222 = str6;
        String str102222 = str5;
        fo0.A(str102222, str92222, String.format(null, str4, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos32222, j3, xa2Var3)}, 1)), "CXCP");
        if (dj9Var == null) {
            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
            if (xy7Var != null) {
                g(xy7Var);
            }
        }
        if (dj9Var != null) {
            return true;
        }
        return z;
    }

    @Override // defpackage.yn0
    public final CaptureRequest.Builder N(int i) {
        CaptureRequest.Builder builderCreateCaptureRequest;
        xa2 xa2Var = xa2.NANOSECONDS;
        String str = this.Z;
        String strM = u06.m("CXCP#createCaptureRequest-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.h0;
            try {
                builderCreateCaptureRequest = this.Y.createCaptureRequest(i);
            } catch (Exception e) {
                int i2 = 0;
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    if (reason == 1) {
                        i2 = 3;
                    } else if (reason == 2) {
                        i2 = 6;
                    } else if (reason != 3) {
                        if (reason == 4) {
                            i2 = 1;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i2 = 11;
                        } else {
                            i2 = 2;
                        }
                    }
                    fm0Var.a(i2, str, true);
                } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                    fm0Var.a(9, str, false);
                } else {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
                builderCreateCaptureRequest = null;
            }
            return builderCreateCaptureRequest;
        } finally {
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
        }
    }

    public final g76 d(xy7 xy7Var) {
        if (this.k0.b()) {
            g(xy7Var);
            return new g76(Boolean.FALSE, null);
        }
        return new g76(Boolean.TRUE, py.b.getAndSet(this.l0, xy7Var));
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(CameraDevice.class)) {
            return this.Y;
        }
        return null;
    }

    public final void f(xy7 xy7Var) {
        try {
            Trace.beginSection(this + "#onSessionDisconnected");
            xy7Var.b();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0159 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015b  */
    @Override // defpackage.yn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f0(List list, ll0 ll0Var) throws Throwable {
        String str;
        String str2;
        String str3;
        String str4;
        xy7 xy7Var;
        String str5;
        boolean z;
        dj9 dj9Var;
        int i;
        xa2 xa2Var = xa2.NANOSECONDS;
        x89 x89Var = this.j0;
        CameraDevice cameraDevice = this.Y;
        g76 g76VarD = d(ll0Var);
        boolean zBooleanValue = ((Boolean) g76VarD.X).booleanValue();
        xy7 xy7Var2 = (xy7) g76VarD.Y;
        if (!zBooleanValue) {
            return false;
        }
        if (xy7Var2 != null) {
            f(xy7Var2);
        }
        String str6 = this.Z;
        String strM = u06.m("CXCP#createCaptureSession-", str6);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.h0;
            try {
                try {
                    xy7Var = xy7Var2;
                    try {
                        fm0 fm0Var2 = this.h0;
                        try {
                            xd5 xd5Var = this.i0;
                            Handler handlerA = x89Var.a();
                            str4 = str6;
                            str5 = strM;
                            try {
                                try {
                                    cameraDevice.createCaptureSession(list, new zf(this, ll0Var, xy7Var, fm0Var2, xd5Var, handlerA), x89Var.a());
                                    dj9Var = dj9.a;
                                    z = false;
                                } catch (Exception e) {
                                    e = e;
                                    if (e instanceof CameraAccessException) {
                                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                                        int reason = cameraAccessException.getReason();
                                        boolean z2 = true;
                                        if (reason != 1) {
                                            if (reason == 2) {
                                                i = 6;
                                            } else if (reason == 3) {
                                                i = 0;
                                            } else if (reason == 4) {
                                                i = 1;
                                            } else if (reason != 5) {
                                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                                i = 11;
                                            } else {
                                                i = 2;
                                            }
                                            z2 = true;
                                        } else {
                                            i = 3;
                                        }
                                        fm0Var.a(i, str4, z2);
                                    } else {
                                        if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                                            if (!(e instanceof IllegalStateException)) {
                                                throw e;
                                            }
                                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                        }
                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        z = false;
                                        fm0Var.a(9, str4, false);
                                        dj9Var = null;
                                        Trace.endSection();
                                        long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                                        ww1 ww1Var = ta2.Y;
                                        fo0.A(str5, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
                                        if (dj9Var == null) {
                                        }
                                        if (dj9Var != null) {
                                        }
                                    }
                                    z = false;
                                    dj9Var = null;
                                    Trace.endSection();
                                    long jElapsedRealtimeNanos22 = SystemClock.elapsedRealtimeNanos();
                                    ww1 ww1Var2 = ta2.Y;
                                    fo0.A(str5, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos22, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
                                    if (dj9Var == null) {
                                    }
                                    if (dj9Var != null) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                str2 = " - ";
                                str3 = "%.3f ms";
                                str = str5;
                                Trace.endSection();
                                long jElapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
                                ww1 ww1Var3 = ta2.Y;
                                fo0.A(str, str2, String.format(null, str3, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos3, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str4 = str6;
                            str5 = strM;
                        } catch (Throwable th2) {
                            th = th2;
                            str5 = strM;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str5 = strM;
                        str4 = str6;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str5 = strM;
                }
            } catch (Exception e4) {
                e = e4;
                str4 = str6;
                xy7Var = xy7Var2;
                str5 = strM;
            }
            Trace.endSection();
            long jElapsedRealtimeNanos222 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var22 = ta2.Y;
            fo0.A(str5, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos222, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
            if (dj9Var == null) {
                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                if (xy7Var != null) {
                    g(xy7Var);
                }
            }
            if (dj9Var != null) {
                return true;
            }
            return z;
        } catch (Throwable th4) {
            th = th4;
            str = strM;
            str2 = " - ";
            str3 = "%.3f ms";
        }
    }

    public final void g(xy7 xy7Var) {
        try {
            Trace.beginSection(this + "#onSessionFinalized");
            xy7Var.a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.yn0
    public final void g0() {
        if (!this.k0.b()) {
            qi0.p("Check failed.");
            return;
        }
        xy7 xy7Var = (xy7) py.b.getAndSet(this.l0, null);
        if (xy7Var != null) {
            g(xy7Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010d A[Catch: all -> 0x00bc, TryCatch #9 {all -> 0x00bc, blocks: (B:26:0x009f, B:28:0x00aa, B:30:0x00b0, B:32:0x00b8, B:38:0x00c9, B:39:0x00d0, B:40:0x00d1, B:58:0x0109, B:60:0x010d, B:69:0x013a, B:76:0x0158, B:78:0x015e, B:80:0x0162, B:82:0x0166, B:84:0x016a, B:87:0x016f, B:89:0x0173, B:90:0x0179, B:91:0x017a), top: B:106:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015e A[Catch: all -> 0x00bc, TryCatch #9 {all -> 0x00bc, blocks: (B:26:0x009f, B:28:0x00aa, B:30:0x00b0, B:32:0x00b8, B:38:0x00c9, B:39:0x00d0, B:40:0x00d1, B:58:0x0109, B:60:0x010d, B:69:0x013a, B:76:0x0158, B:78:0x015e, B:80:0x0162, B:82:0x0166, B:84:0x016a, B:87:0x016f, B:89:0x0173, B:90:0x0179, B:91:0x017a), top: B:106:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01de A[RETURN, SYNTHETIC] */
    @Override // defpackage.yn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(vm2 vm2Var) throws Throwable {
        long j;
        String str;
        String str2;
        long j2;
        String str3;
        String str4;
        fm0 fm0Var;
        long j3;
        String str5;
        String str6;
        boolean z;
        dj9 dj9Var;
        int i;
        xa2 xa2Var = xa2.NANOSECONDS;
        nu3 nu3Var = vm2Var.b;
        String str7 = " - ";
        CameraDevice cameraDevice = this.Y;
        Integer num = vm2Var.f;
        wm2 wm2Var = vm2Var.g;
        g76 g76VarD = d(wm2Var);
        boolean zBooleanValue = ((Boolean) g76VarD.X).booleanValue();
        xy7 xy7Var = (xy7) g76VarD.Y;
        if (!zBooleanValue) {
            return false;
        }
        if (xy7Var != null) {
            f(xy7Var);
        }
        String str8 = this.Z;
        String strM = u06.m("CXCP#createExtensionSession-", str8);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                Trace.beginSection(strM);
                fm0Var = this.h0;
            } catch (Throwable th) {
                th = th;
                j = jElapsedRealtimeNanos;
                str = "%.3f ms";
                str2 = strM;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            int iIntValue = num.intValue();
            ArrayList arrayList = vm2Var.a;
            str5 = " - ";
            try {
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                str3 = strM;
                int i2 = 0;
                while (i2 < size) {
                    try {
                        try {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ArrayList arrayList3 = arrayList;
                            arrayList2.add((OutputConfiguration) ((jj) obj).e(OutputConfiguration.class));
                            arrayList = arrayList3;
                        } catch (Throwable th3) {
                            th = th3;
                            j = jElapsedRealtimeNanos;
                            str = "%.3f ms";
                            str7 = str5;
                            str2 = str3;
                            Trace.endSection();
                            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                            ww1 ww1Var = ta2.Y;
                            fo0.A(str2, str7, String.format(null, str, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, j, xa2Var)}, 1)), "CXCP");
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        j3 = jElapsedRealtimeNanos;
                        str6 = "%.3f ms";
                        xy7Var = xy7Var;
                        if (e instanceof CameraAccessException) {
                        }
                        dj9Var = null;
                        z = false;
                        Trace.endSection();
                        long jElapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
                        ww1 ww1Var2 = ta2.Y;
                        String str9 = str3;
                        fo0.A(str9, str5, String.format(null, str6, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos3, j3, xa2Var)}, 1)), "CXCP");
                        if (dj9Var == null) {
                        }
                        if (dj9Var == null) {
                        }
                    }
                }
                try {
                } catch (Throwable th4) {
                    th = th4;
                    j2 = jElapsedRealtimeNanos;
                }
                try {
                    str6 = "%.3f ms";
                    j3 = jElapsedRealtimeNanos;
                    xy7Var = xy7Var;
                    try {
                        ExtensionSessionConfiguration extensionSessionConfigurationF = hb.f(iIntValue, arrayList2, nu3Var, new ei(this, wm2Var, xy7Var, this.h0, this.i0, nu3Var));
                        jj jjVar = vm2Var.h;
                        if (jjVar != null && Build.VERSION.SDK_INT >= 34) {
                            OutputConfiguration outputConfiguration = (OutputConfiguration) jjVar.e(OutputConfiguration.class);
                            if (outputConfiguration == null) {
                                throw new IllegalStateException("Failed to unwrap Postview OutputConfiguration");
                            }
                            extensionSessionConfigurationF.setPostviewOutputConfiguration(outputConfiguration);
                        }
                        cameraDevice.createExtensionSession(extensionSessionConfigurationF);
                        dj9Var = dj9.a;
                    } catch (Exception e2) {
                        e = e2;
                        if (e instanceof CameraAccessException) {
                            if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                                if (!(e instanceof IllegalStateException)) {
                                    throw e;
                                }
                                Log.d("CXCP", "Failed to execute call: Camera may be closed");
                            }
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                            z = false;
                            fm0Var.a(9, str8, false);
                            dj9Var = null;
                            Trace.endSection();
                            long jElapsedRealtimeNanos32 = SystemClock.elapsedRealtimeNanos();
                            ww1 ww1Var22 = ta2.Y;
                            String str92 = str3;
                            fo0.A(str92, str5, String.format(null, str6, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos32, j3, xa2Var)}, 1)), "CXCP");
                            if (dj9Var == null) {
                            }
                            if (dj9Var == null) {
                            }
                        } else {
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                            CameraAccessException cameraAccessException = (CameraAccessException) e;
                            int reason = cameraAccessException.getReason();
                            boolean z2 = true;
                            if (reason != 1) {
                                if (reason == 2) {
                                    i = 6;
                                } else if (reason == 3) {
                                    i = 0;
                                } else if (reason == 4) {
                                    i = 1;
                                } else if (reason != 5) {
                                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                    i = 11;
                                } else {
                                    i = 2;
                                }
                                z2 = true;
                            } else {
                                i = 3;
                            }
                            fm0Var.a(i, str8, z2);
                        }
                        dj9Var = null;
                        z = false;
                        Trace.endSection();
                        long jElapsedRealtimeNanos322 = SystemClock.elapsedRealtimeNanos();
                        ww1 ww1Var222 = ta2.Y;
                        String str922 = str3;
                        fo0.A(str922, str5, String.format(null, str6, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos322, j3, xa2Var)}, 1)), "CXCP");
                        if (dj9Var == null) {
                        }
                        if (dj9Var == null) {
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    j3 = jElapsedRealtimeNanos;
                    str6 = "%.3f ms";
                    xy7Var = xy7Var;
                    if (e instanceof CameraAccessException) {
                    }
                    dj9Var = null;
                    z = false;
                    Trace.endSection();
                    long jElapsedRealtimeNanos3222 = SystemClock.elapsedRealtimeNanos();
                    ww1 ww1Var2222 = ta2.Y;
                    String str9222 = str3;
                    fo0.A(str9222, str5, String.format(null, str6, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos3222, j3, xa2Var)}, 1)), "CXCP");
                    if (dj9Var == null) {
                    }
                    if (dj9Var == null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    j2 = jElapsedRealtimeNanos;
                    str4 = "%.3f ms";
                    str = str4;
                    str7 = str5;
                    str2 = str3;
                    j = j2;
                    Trace.endSection();
                    long jElapsedRealtimeNanos22 = SystemClock.elapsedRealtimeNanos();
                    ww1 ww1Var3 = ta2.Y;
                    fo0.A(str2, str7, String.format(null, str, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos22, j, xa2Var)}, 1)), "CXCP");
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                j3 = jElapsedRealtimeNanos;
                str6 = "%.3f ms";
                str3 = strM;
                if (e instanceof CameraAccessException) {
                }
                dj9Var = null;
                z = false;
                Trace.endSection();
                long jElapsedRealtimeNanos32222 = SystemClock.elapsedRealtimeNanos();
                ww1 ww1Var22222 = ta2.Y;
                String str92222 = str3;
                fo0.A(str92222, str5, String.format(null, str6, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos32222, j3, xa2Var)}, 1)), "CXCP");
                if (dj9Var == null) {
                }
                if (dj9Var == null) {
                }
            } catch (Throwable th6) {
                th = th6;
                j2 = jElapsedRealtimeNanos;
                str4 = "%.3f ms";
                str3 = strM;
            }
        } catch (Exception e5) {
            e = e5;
            j3 = jElapsedRealtimeNanos;
            str5 = " - ";
        } catch (Throwable th7) {
            th = th7;
            j2 = jElapsedRealtimeNanos;
            str3 = strM;
            str = "%.3f ms";
            str2 = str3;
            j = j2;
            Trace.endSection();
            long jElapsedRealtimeNanos222 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var32 = ta2.Y;
            fo0.A(str2, str7, String.format(null, str, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos222, j, xa2Var)}, 1)), "CXCP");
            throw th;
        }
        z = false;
        Trace.endSection();
        long jElapsedRealtimeNanos322222 = SystemClock.elapsedRealtimeNanos();
        ww1 ww1Var222222 = ta2.Y;
        String str922222 = str3;
        fo0.A(str922222, str5, String.format(null, str6, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos322222, j3, xa2Var)}, 1)), "CXCP");
        if (dj9Var == null) {
            Log.w("CXCP", "Failed to create extension session from " + cameraDevice + ". Finalizing previous session");
            if (xy7Var != null) {
                g(xy7Var);
            }
        }
        if (dj9Var == null) {
            return true;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ef A[Catch: all -> 0x00ba, TryCatch #3 {all -> 0x00ba, blocks: (B:27:0x00ab, B:41:0x00eb, B:43:0x00ef, B:52:0x011c, B:59:0x013a, B:61:0x0140, B:63:0x0144, B:65:0x0148, B:67:0x014c, B:70:0x0151, B:72:0x0155, B:73:0x015b, B:74:0x015c), top: B:89:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0140 A[Catch: all -> 0x00ba, TryCatch #3 {all -> 0x00ba, blocks: (B:27:0x00ab, B:41:0x00eb, B:43:0x00ef, B:52:0x011c, B:59:0x013a, B:61:0x0140, B:63:0x0144, B:65:0x0148, B:67:0x014c, B:70:0x0151, B:72:0x0155, B:73:0x015b, B:74:0x015c), top: B:89:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01be A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c0  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // defpackage.yn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(xq3 xq3Var, ArrayList arrayList, nu0 nu0Var) throws Throwable {
        String str;
        String str2;
        String str3;
        long j;
        fm0 fm0Var;
        String str4;
        String str5;
        String str6;
        xy7 xy7Var;
        String str7;
        String str8;
        String str9;
        long j2;
        boolean z;
        dj9 dj9Var;
        int i;
        InputConfiguration inputConfiguration;
        ArrayList arrayList2;
        ArrayList arrayList3 = arrayList;
        xa2 xa2Var = xa2.NANOSECONDS;
        ?? r8 = " - ";
        x89 x89Var = this.j0;
        CameraDevice cameraDevice = this.Y;
        g76 g76VarD = d(nu0Var);
        boolean zBooleanValue = ((Boolean) g76VarD.X).booleanValue();
        xy7 xy7Var2 = (xy7) g76VarD.Y;
        if (!zBooleanValue) {
            return false;
        }
        if (xy7Var2 != null) {
            f(xy7Var2);
        }
        String str10 = this.Z;
        String strM = u06.m("CXCP#createReprocessableCaptureSessionByConfigurations-", str10);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0Var = this.h0;
            try {
                try {
                    try {
                        try {
                            inputConfiguration = new InputConfiguration(xq3Var.a, xq3Var.b, xq3Var.c);
                            arrayList2 = new ArrayList(j81.r0(arrayList3, 10));
                            int size = arrayList3.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList3.get(i2);
                                i2++;
                                int i3 = size;
                                arrayList2.add((OutputConfiguration) ((jj) obj).e(OutputConfiguration.class));
                                size = i3;
                                arrayList3 = arrayList;
                            }
                        } catch (Exception e) {
                            e = e;
                            str7 = " - ";
                            str8 = "%.3f ms";
                            xy7Var = xy7Var2;
                            j2 = jElapsedRealtimeNanos;
                        }
                    } catch (Throwable th) {
                        th = th;
                        str5 = " - ";
                        str4 = "%.3f ms";
                        str6 = strM;
                        r8 = jElapsedRealtimeNanos;
                    }
                } catch (Exception e2) {
                    e = e2;
                    xy7Var = xy7Var2;
                    str7 = " - ";
                    str8 = "%.3f ms";
                    str9 = strM;
                    j2 = jElapsedRealtimeNanos;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            str = strM;
            str2 = " - ";
            str3 = "%.3f ms";
            j = jElapsedRealtimeNanos;
        }
        try {
            str7 = " - ";
            str8 = "%.3f ms";
            xy7Var = xy7Var2;
            j2 = jElapsedRealtimeNanos;
            str9 = strM;
            try {
                cameraDevice.createReprocessableCaptureSessionByConfigurations(inputConfiguration, arrayList2, new zf(this, nu0Var, xy7Var, this.h0, this.i0, x89Var.a()), x89Var.a());
                dj9Var = dj9.a;
            } catch (Exception e3) {
                e = e3;
                if (e instanceof CameraAccessException) {
                    if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                        if (!(e instanceof IllegalStateException)) {
                            throw e;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                    z = false;
                    fm0Var.a(9, str10, false);
                    dj9Var = null;
                    Trace.endSection();
                    long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                    ww1 ww1Var = ta2.Y;
                    fo0.A(str9, str7, String.format(null, str8, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, j2, xa2Var)}, 1)), "CXCP");
                    if (dj9Var == null) {
                    }
                    if (dj9Var == null) {
                    }
                } else {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    boolean z2 = true;
                    if (reason != 1) {
                        if (reason == 2) {
                            i = 6;
                        } else if (reason == 3) {
                            i = 0;
                        } else if (reason == 4) {
                            i = 1;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i = 11;
                        } else {
                            i = 2;
                        }
                        z2 = true;
                    } else {
                        i = 3;
                    }
                    fm0Var.a(i, str10, z2);
                }
                dj9Var = null;
                z = false;
                Trace.endSection();
                long jElapsedRealtimeNanos22 = SystemClock.elapsedRealtimeNanos();
                ww1 ww1Var2 = ta2.Y;
                fo0.A(str9, str7, String.format(null, str8, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos22, j2, xa2Var)}, 1)), "CXCP");
                if (dj9Var == null) {
                }
                if (dj9Var == null) {
                }
            }
        } catch (Exception e4) {
            e = e4;
            str7 = " - ";
            str8 = "%.3f ms";
            xy7Var = xy7Var2;
            j2 = jElapsedRealtimeNanos;
            str9 = strM;
            if (e instanceof CameraAccessException) {
            }
            dj9Var = null;
            z = false;
            Trace.endSection();
            long jElapsedRealtimeNanos222 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var22 = ta2.Y;
            fo0.A(str9, str7, String.format(null, str8, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos222, j2, xa2Var)}, 1)), "CXCP");
            if (dj9Var == null) {
            }
            if (dj9Var == null) {
            }
        } catch (Throwable th4) {
            th = th4;
            str5 = " - ";
            str4 = "%.3f ms";
            str6 = strM;
            r8 = jElapsedRealtimeNanos;
            str = str6;
            str2 = str5;
            str3 = str4;
            j = r8;
            Trace.endSection();
            long jElapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var3 = ta2.Y;
            fo0.A(str, str2, String.format(null, str3, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos3, j, xa2Var)}, 1)), "CXCP");
            throw th;
        }
        z = false;
        Trace.endSection();
        long jElapsedRealtimeNanos2222 = SystemClock.elapsedRealtimeNanos();
        ww1 ww1Var222 = ta2.Y;
        fo0.A(str9, str7, String.format(null, str8, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2222, j2, xa2Var)}, 1)), "CXCP");
        if (dj9Var == null) {
            Log.w("CXCP", "Failed to create reprocess session from " + cameraDevice + ". Finalizing previous session");
            if (xy7Var != null) {
                g(xy7Var);
            }
        }
        if (dj9Var == null) {
            return true;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0159 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015b  */
    @Override // defpackage.yn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0(ArrayList arrayList, nu0 nu0Var) throws Throwable {
        String str;
        String str2;
        String str3;
        String str4;
        xy7 xy7Var;
        String str5;
        boolean z;
        dj9 dj9Var;
        int i;
        xa2 xa2Var = xa2.NANOSECONDS;
        x89 x89Var = this.j0;
        CameraDevice cameraDevice = this.Y;
        g76 g76VarD = d(nu0Var);
        boolean zBooleanValue = ((Boolean) g76VarD.X).booleanValue();
        xy7 xy7Var2 = (xy7) g76VarD.Y;
        if (!zBooleanValue) {
            return false;
        }
        if (xy7Var2 != null) {
            f(xy7Var2);
        }
        String str6 = this.Z;
        String strM = u06.m("CXCP#createConstrainedHighSpeedCaptureSession-", str6);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.h0;
            try {
                try {
                    xy7Var = xy7Var2;
                    try {
                        fm0 fm0Var2 = this.h0;
                        try {
                            xd5 xd5Var = this.i0;
                            Handler handlerA = x89Var.a();
                            str4 = str6;
                            str5 = strM;
                            try {
                                try {
                                    cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList, new zf(this, nu0Var, xy7Var, fm0Var2, xd5Var, handlerA), x89Var.a());
                                    dj9Var = dj9.a;
                                    z = false;
                                } catch (Exception e) {
                                    e = e;
                                    if (e instanceof CameraAccessException) {
                                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                                        int reason = cameraAccessException.getReason();
                                        boolean z2 = true;
                                        if (reason != 1) {
                                            if (reason == 2) {
                                                i = 6;
                                            } else if (reason == 3) {
                                                i = 0;
                                            } else if (reason == 4) {
                                                i = 1;
                                            } else if (reason != 5) {
                                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                                i = 11;
                                            } else {
                                                i = 2;
                                            }
                                            z2 = true;
                                        } else {
                                            i = 3;
                                        }
                                        fm0Var.a(i, str4, z2);
                                    } else {
                                        if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                                            if (!(e instanceof IllegalStateException)) {
                                                throw e;
                                            }
                                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                        }
                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        z = false;
                                        fm0Var.a(9, str4, false);
                                        dj9Var = null;
                                        Trace.endSection();
                                        long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                                        ww1 ww1Var = ta2.Y;
                                        fo0.A(str5, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
                                        if (dj9Var == null) {
                                        }
                                        if (dj9Var != null) {
                                        }
                                    }
                                    z = false;
                                    dj9Var = null;
                                    Trace.endSection();
                                    long jElapsedRealtimeNanos22 = SystemClock.elapsedRealtimeNanos();
                                    ww1 ww1Var2 = ta2.Y;
                                    fo0.A(str5, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos22, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
                                    if (dj9Var == null) {
                                    }
                                    if (dj9Var != null) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                str2 = " - ";
                                str3 = "%.3f ms";
                                str = str5;
                                Trace.endSection();
                                long jElapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
                                ww1 ww1Var3 = ta2.Y;
                                fo0.A(str, str2, String.format(null, str3, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos3, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str4 = str6;
                            str5 = strM;
                        } catch (Throwable th2) {
                            th = th2;
                            str5 = strM;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str5 = strM;
                        str4 = str6;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str5 = strM;
                }
            } catch (Exception e4) {
                e = e4;
                str4 = str6;
                xy7Var = xy7Var2;
                str5 = strM;
            }
            Trace.endSection();
            long jElapsedRealtimeNanos222 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var22 = ta2.Y;
            fo0.A(str5, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos222, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
            if (dj9Var == null) {
                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                if (xy7Var != null) {
                    g(xy7Var);
                }
            }
            if (dj9Var != null) {
                return true;
            }
            return z;
        } catch (Throwable th4) {
            th = th4;
            str = strM;
            str2 = " - ";
            str3 = "%.3f ms";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a1  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // defpackage.yn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(ArrayList arrayList, nu0 nu0Var) throws Throwable {
        String str;
        String str2;
        long j;
        fm0 fm0Var;
        String str3;
        String str4;
        long j2;
        String str5;
        String str6;
        boolean z;
        dj9 dj9Var;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3 = arrayList;
        xa2 xa2Var = xa2.NANOSECONDS;
        ?? r8 = " - ";
        x89 x89Var = this.j0;
        CameraDevice cameraDevice = this.Y;
        g76 g76VarD = d(nu0Var);
        boolean zBooleanValue = ((Boolean) g76VarD.X).booleanValue();
        xy7 xy7Var = (xy7) g76VarD.Y;
        if (!zBooleanValue) {
            return false;
        }
        if (xy7Var != null) {
            f(xy7Var);
        }
        String str7 = this.Z;
        String strM = u06.m("CXCP#createCaptureSessionByOutputConfigurations-", str7);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0Var = this.h0;
            try {
                try {
                    try {
                        arrayList2 = new ArrayList(j81.r0(arrayList3, 10));
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            int i3 = i2 + 1;
                            arrayList2.add((OutputConfiguration) ((jj) obj).e(OutputConfiguration.class));
                            arrayList3 = arrayList;
                            i2 = i3;
                        }
                        try {
                        } catch (Exception e) {
                            e = e;
                            str3 = " - ";
                            str4 = "%.3f ms";
                            j2 = jElapsedRealtimeNanos;
                        } catch (Throwable th) {
                            th = th;
                            str5 = " - ";
                            str6 = "%.3f ms";
                            r8 = jElapsedRealtimeNanos;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str5 = " - ";
                    str6 = "%.3f ms";
                    r8 = jElapsedRealtimeNanos;
                }
            } catch (Exception e2) {
                e = e2;
                str3 = " - ";
                str4 = "%.3f ms";
                j2 = jElapsedRealtimeNanos;
            }
        } catch (Throwable th4) {
            th = th4;
            str = " - ";
            str2 = "%.3f ms";
            j = jElapsedRealtimeNanos;
        }
        try {
            str3 = " - ";
            str4 = "%.3f ms";
            j2 = jElapsedRealtimeNanos;
            try {
                cameraDevice.createCaptureSessionByOutputConfigurations(arrayList2, new zf(this, nu0Var, xy7Var, this.h0, this.i0, x89Var.a()), x89Var.a());
                dj9Var = dj9.a;
                z = false;
            } catch (Exception e3) {
                e = e3;
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    boolean z2 = true;
                    if (reason != 1) {
                        if (reason == 2) {
                            i = 6;
                        } else if (reason == 3) {
                            i = 0;
                        } else if (reason == 4) {
                            i = 1;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i = 11;
                        } else {
                            i = 2;
                        }
                        z2 = true;
                    } else {
                        i = 3;
                    }
                    fm0Var.a(i, str7, z2);
                } else {
                    if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                        if (!(e instanceof IllegalStateException)) {
                            throw e;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                    z = false;
                    fm0Var.a(9, str7, false);
                    dj9Var = null;
                    Trace.endSection();
                    long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                    ww1 ww1Var = ta2.Y;
                    fo0.A(strM, str3, String.format(null, str4, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, j2, xa2Var)}, 1)), "CXCP");
                    if (dj9Var == null) {
                    }
                    if (dj9Var != null) {
                    }
                }
                z = false;
                dj9Var = null;
                Trace.endSection();
                long jElapsedRealtimeNanos22 = SystemClock.elapsedRealtimeNanos();
                ww1 ww1Var2 = ta2.Y;
                fo0.A(strM, str3, String.format(null, str4, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos22, j2, xa2Var)}, 1)), "CXCP");
                if (dj9Var == null) {
                }
                if (dj9Var != null) {
                }
            }
        } catch (Exception e4) {
            e = e4;
            str3 = " - ";
            str4 = "%.3f ms";
            j2 = jElapsedRealtimeNanos;
        } catch (Throwable th5) {
            th = th5;
            str5 = " - ";
            str6 = "%.3f ms";
            r8 = jElapsedRealtimeNanos;
            str2 = str6;
            str = str5;
            j = r8;
            Trace.endSection();
            long jElapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var3 = ta2.Y;
            fo0.A(strM, str, String.format(null, str2, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos3, j, xa2Var)}, 1)), "CXCP");
            throw th;
        }
        Trace.endSection();
        long jElapsedRealtimeNanos222 = SystemClock.elapsedRealtimeNanos();
        ww1 ww1Var22 = ta2.Y;
        fo0.A(strM, str3, String.format(null, str4, Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos222, j2, xa2Var)}, 1)), "CXCP");
        if (dj9Var == null) {
            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
            if (xy7Var != null) {
                g(xy7Var);
            }
        }
        if (dj9Var != null) {
            return true;
        }
        return z;
    }

    @Override // defpackage.yn0
    public final String s() {
        return this.Z;
    }

    public final String toString() {
        return u06.n("AndroidCameraDevice(camera=", vo0.b(this.Z), ")");
    }

    @Override // defpackage.yn0
    public final CaptureRequest.Builder w(TotalCaptureResult totalCaptureResult) {
        CaptureRequest.Builder builderCreateReprocessCaptureRequest;
        xa2 xa2Var = xa2.NANOSECONDS;
        String str = this.Z;
        String strM = u06.m("CXCP#createReprocessCaptureRequest-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.h0;
            try {
                builderCreateReprocessCaptureRequest = this.Y.createReprocessCaptureRequest(totalCaptureResult);
            } catch (Exception e) {
                int i = 0;
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    if (reason == 1) {
                        i = 3;
                    } else if (reason == 2) {
                        i = 6;
                    } else if (reason != 3) {
                        if (reason == 4) {
                            i = 1;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i = 11;
                        } else {
                            i = 2;
                        }
                    }
                    fm0Var.a(i, str, true);
                } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                    fm0Var.a(9, str, false);
                } else {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
                builderCreateReprocessCaptureRequest = null;
            }
            return builderCreateReprocessCaptureRequest;
        } finally {
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
        }
    }

    @Override // defpackage.yn0
    public final void y(int i) {
        try {
            Trace.beginSection("setCameraAudioRestriction");
            String str = this.Z;
            fm0 fm0Var = this.h0;
            try {
                this.Y.setCameraAudioRestriction(i);
            } catch (Exception e) {
                int i2 = 0;
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    if (reason == 1) {
                        i2 = 3;
                    } else if (reason == 2) {
                        i2 = 6;
                    } else if (reason != 3) {
                        if (reason == 4) {
                            i2 = 1;
                        } else if (reason != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                            i2 = 11;
                        } else {
                            i2 = 2;
                        }
                    }
                    fm0Var.a(i2, str, true);
                } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                    fm0Var.a(9, str, false);
                } else {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
            }
        } finally {
            Trace.endSection();
        }
    }
}
