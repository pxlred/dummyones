package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rh7 {
    public static final ww6 i = new ww6((byte) 13);
    public final ar0 a;
    public final fm0 b;
    public final aj0 c;
    public final hx8 d;
    public final nh e;
    public final f00 f;
    public final op0 g;
    public final x89 h;

    public rh7(ar0 ar0Var, fm0 fm0Var, aj0 aj0Var, hx8 hx8Var, nh nhVar, f00 f00Var, op0 op0Var, x89 x89Var) {
        fm0Var.getClass();
        hx8Var.getClass();
        nhVar.getClass();
        f00Var.getClass();
        x89Var.getClass();
        this.a = ar0Var;
        this.b = fm0Var;
        this.c = aj0Var;
        this.d = hx8Var;
        this.e = nhVar;
        this.f = f00Var;
        this.g = op0Var;
        this.h = x89Var;
    }

    public final t70 a(String str, ml0 ml0Var) {
        str.getClass();
        Log.d("CXCP", this + "#openAndAwaitCameraWithRetry(" + vo0.b(str) + ")");
        return (t70) y06.f0(this.h.c, new re((Object) this, (Object) str, (Object) ml0Var, (ek1) null, (byte) 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef A[Catch: all -> 0x0101, TRY_LEAVE, TryCatch #0 {all -> 0x0101, blocks: (B:32:0x00e6, B:34:0x00ef, B:39:0x0106, B:31:0x00e3), top: B:98:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0106 A[Catch: all -> 0x0101, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0101, blocks: (B:32:0x00e6, B:34:0x00ef, B:39:0x0106, B:31:0x00e3), top: B:98:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01cd A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #3 {all -> 0x005c, blocks: (B:14:0x0045, B:87:0x02c2, B:89:0x02ca, B:43:0x014b, B:50:0x0171, B:53:0x017a, B:55:0x01a3, B:57:0x01b8, B:61:0x01c6, B:63:0x01cd, B:66:0x0245, B:68:0x024f, B:72:0x0264, B:74:0x026a, B:83:0x029b, B:76:0x026f, B:78:0x027c, B:79:0x027f, B:81:0x028b, B:82:0x0293, B:92:0x02f3, B:93:0x02f6, B:54:0x0197), top: B:104:0x0045, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0245 A[Catch: all -> 0x005c, TRY_ENTER, TryCatch #3 {all -> 0x005c, blocks: (B:14:0x0045, B:87:0x02c2, B:89:0x02ca, B:43:0x014b, B:50:0x0171, B:53:0x017a, B:55:0x01a3, B:57:0x01b8, B:61:0x01c6, B:63:0x01cd, B:66:0x0245, B:68:0x024f, B:72:0x0264, B:74:0x026a, B:83:0x029b, B:76:0x026f, B:78:0x027c, B:79:0x027f, B:81:0x028b, B:82:0x0293, B:92:0x02f3, B:93:0x02f6, B:54:0x0197), top: B:104:0x0045, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02ca A[Catch: all -> 0x005c, TryCatch #3 {all -> 0x005c, blocks: (B:14:0x0045, B:87:0x02c2, B:89:0x02ca, B:43:0x014b, B:50:0x0171, B:53:0x017a, B:55:0x01a3, B:57:0x01b8, B:61:0x01c6, B:63:0x01cd, B:66:0x0245, B:68:0x024f, B:72:0x0264, B:74:0x026a, B:83:0x029b, B:76:0x026f, B:78:0x027c, B:79:0x027f, B:81:0x028b, B:82:0x0293, B:92:0x02f3, B:93:0x02f6, B:54:0x0197), top: B:104:0x0045, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Throwable, vf] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x02bd -> B:87:0x02c2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, ml0 ml0Var, h13 h13Var, pz1 pz1Var, fk1 fk1Var) {
        qh7 qh7Var;
        Object obj;
        long jElapsedRealtimeNanos;
        h13 h13Var2;
        String str2;
        yc7 yc7Var;
        ml0 ml0Var2;
        pz1 pz1Var2;
        AutoCloseable autoCloseable;
        gk0 gk0Var;
        AutoCloseable autoCloseable2;
        Throwable th;
        Object obj2;
        hx8 hx8Var;
        yc7 yc7Var2;
        pz1 pz1Var3;
        h13 h13Var3;
        String str3;
        long j;
        vf vfVar;
        pz1 pz1Var4;
        gk0 gk0Var2;
        long jH;
        if (fk1Var instanceof qh7) {
            qh7Var = (qh7) fk1Var;
            int i2 = qh7Var.r0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qh7Var.r0 = i2 - Integer.MIN_VALUE;
            } else {
                qh7Var = new qh7(this, fk1Var);
            }
        }
        Object objD = qh7Var.p0;
        int i3 = qh7Var.r0;
        hx8 hx8Var2 = this.d;
        int i4 = 1;
        jm1 jm1Var = jm1.X;
        try {
            if (i3 == 0) {
                obj = null;
                x32.R(objD);
                hx8Var2.getClass();
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                yc7 yc7Var3 = new yc7();
                qh7Var.h0 = str;
                qh7Var.i0 = ml0Var;
                h13Var2 = h13Var;
                qh7Var.j0 = h13Var2;
                qh7Var.k0 = pz1Var;
                qh7Var.l0 = yc7Var3;
                qh7Var.o0 = jElapsedRealtimeNanos;
                qh7Var.r0 = 1;
                gk0 gk0Var3 = new gk0(this.c, str);
                if (gk0Var3 != jm1Var) {
                    str2 = str;
                    yc7Var = yc7Var3;
                    objD = gk0Var3;
                    ml0Var2 = ml0Var;
                    pz1Var2 = pz1Var;
                }
                return jm1Var;
            }
            if (i3 == 1) {
                obj = null;
                jElapsedRealtimeNanos = qh7Var.o0;
                yc7Var = qh7Var.l0;
                pz1Var2 = qh7Var.k0;
                h13Var2 = qh7Var.j0;
                ml0Var2 = qh7Var.i0;
                str2 = qh7Var.h0;
                x32.R(objD);
            } else {
                if (i3 != 2) {
                    if (i3 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j2 = qh7Var.o0;
                    gk0 gk0Var4 = qh7Var.n0;
                    autoCloseable2 = qh7Var.m0;
                    yc7Var2 = qh7Var.l0;
                    pz1 pz1Var5 = qh7Var.k0;
                    h13 h13Var4 = qh7Var.j0;
                    ml0Var2 = qh7Var.i0;
                    str3 = qh7Var.h0;
                    try {
                        x32.R(objD);
                        gk0Var = gk0Var4;
                        jm1 jm1Var2 = jm1Var;
                        long j3 = j2;
                        h13Var2 = h13Var4;
                        pz1Var2 = pz1Var5;
                        hx8Var = hx8Var2;
                        int i5 = 1;
                        if (!((Boolean) objD).booleanValue()) {
                            Log.d("CXCP", "Timeout expired, retrying camera open for camera " + vo0.b(str3));
                        }
                        autoCloseable = autoCloseable2;
                        i4 = i5;
                        hx8Var2 = hx8Var;
                        obj = null;
                        long j4 = j3;
                        jm1Var = jm1Var2;
                        str2 = str3;
                        jElapsedRealtimeNanos = j4;
                        yc7Var = yc7Var2;
                        if (((g24) pz1Var2).V()) {
                            ?? r3 = obj;
                            w06 w06Var = new w06(r3, new ao0(13), i4);
                            r55.D(autoCloseable, r3);
                            return w06Var;
                        }
                        int i6 = yc7Var.X + i4;
                        yc7Var.X = i6;
                        ar0 ar0Var = this.a;
                        hx8Var = hx8Var2;
                        f00 f00Var = this.f;
                        qh7Var.h0 = str2;
                        qh7Var.i0 = ml0Var2;
                        qh7Var.j0 = h13Var2;
                        qh7Var.k0 = pz1Var2;
                        qh7Var.l0 = yc7Var;
                        qh7Var.m0 = autoCloseable;
                        qh7Var.n0 = gk0Var;
                        qh7Var.o0 = jElapsedRealtimeNanos;
                        yc7 yc7Var4 = yc7Var;
                        qh7Var.r0 = 2;
                        qh7 qh7Var2 = qh7Var;
                        long j5 = jElapsedRealtimeNanos;
                        ml0 ml0Var3 = ml0Var2;
                        String str4 = str2;
                        Object objA = ar0Var.a(str4, i6, j5, ml0Var3, f00Var, qh7Var2);
                        if (objA != jm1Var) {
                            h13 h13Var5 = h13Var2;
                            pz1Var3 = pz1Var2;
                            h13Var3 = h13Var5;
                            yc7Var2 = yc7Var4;
                            autoCloseable2 = autoCloseable;
                            obj2 = objA;
                            str3 = str4;
                            j = j5;
                            ml0Var2 = ml0Var3;
                            qh7Var = qh7Var2;
                            w06 w06Var2 = (w06) obj2;
                            hx8Var.getClass();
                            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                            ww1 ww1Var = ta2.Y;
                            jm1 jm1Var3 = jm1Var;
                            xa2 xa2Var = xa2.NANOSECONDS;
                            long jC0 = o32.c0(jElapsedRealtimeNanos2 - j, xa2Var);
                            vfVar = w06Var2.a;
                            ao0 ao0Var = w06Var2.b;
                            if (vfVar != null) {
                                r55.D(autoCloseable2, null);
                                return w06Var2;
                            }
                            if (ao0Var == null) {
                                Log.w("CXCP", "Camera open failed without an error. The CameraGraph may have been stopped or closed. Abandoning the camera open attempt.");
                                r55.D(autoCloseable2, null);
                                return w06Var2;
                            }
                            int i7 = ao0Var.a;
                            boolean zBooleanValue = ((Boolean) h13Var3.b(dj9.a)).booleanValue();
                            int i8 = ao0Var.a;
                            int i9 = yc7Var2.X;
                            nh nhVar = this.e;
                            nhVar.getClass();
                            try {
                                Trace.beginSection("DevicePolicyManager#getCameraDisabled");
                                boolean cameraDisabled = nhVar.a.getCameraDisabled(null);
                                Trace.endSection();
                                boolean zX = ww6.x(i8, i9, jC0, cameraDisabled, zBooleanValue, this.g.c);
                                long j6 = j;
                                if (zX) {
                                    gk0Var2 = gk0Var;
                                    pz1Var4 = pz1Var3;
                                    if (yc7Var2.X > 1) {
                                    }
                                    if (!zX) {
                                        Log.e("CXCP", "Failed to open camera " + vo0.b(str3) + " after " + yc7Var2.X + " attempts and " + String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{new Double(ta2.i(o32.c0(SystemClock.elapsedRealtimeNanos() - j6, xa2Var)))}, 1)) + ". Last error was " + ao0.a(i7) + ".");
                                        r55.D(autoCloseable2, null);
                                        return w06Var2;
                                    }
                                    if (((g24) pz1Var4).V()) {
                                        w06 w06Var3 = new w06(null, new ao0(13), 1);
                                        r55.D(autoCloseable2, null);
                                        return w06Var3;
                                    }
                                    if (ww6.w(i7, zBooleanValue)) {
                                        ta2[] ta2VarArr = sh7.e;
                                        if (ta2.c(jC0, ta2VarArr[0].X) < 0) {
                                            jH = sh7.d;
                                        } else {
                                            i5 = 1;
                                            jH = ta2.c(jC0, ta2VarArr[1].X) < 0 ? ta2.h(4, sh7.d) : ta2.h(8, sh7.d);
                                            qh7Var.h0 = str3;
                                            qh7Var.i0 = ml0Var2;
                                            qh7Var.j0 = h13Var3;
                                            pz1 pz1Var6 = pz1Var4;
                                            qh7Var.k0 = pz1Var6;
                                            qh7Var.l0 = yc7Var2;
                                            qh7Var.m0 = autoCloseable2;
                                            gk0Var = gk0Var2;
                                            qh7Var.n0 = gk0Var;
                                            j3 = j6;
                                            qh7Var.o0 = j3;
                                            qh7Var.r0 = 3;
                                            objD = gk0Var.d(jH, pz1Var6, qh7Var);
                                            jm1Var2 = jm1Var3;
                                            if (objD != jm1Var2) {
                                                return jm1Var2;
                                            }
                                            h13Var2 = h13Var3;
                                            pz1Var2 = pz1Var6;
                                            if (!((Boolean) objD).booleanValue()) {
                                            }
                                            autoCloseable = autoCloseable2;
                                            i4 = i5;
                                            hx8Var2 = hx8Var;
                                            obj = null;
                                            long j42 = j3;
                                            jm1Var = jm1Var2;
                                            str2 = str3;
                                            jElapsedRealtimeNanos = j42;
                                            yc7Var = yc7Var2;
                                            if (((g24) pz1Var2).V()) {
                                            }
                                        }
                                    } else {
                                        jH = sh7.c;
                                    }
                                    i5 = 1;
                                    qh7Var.h0 = str3;
                                    qh7Var.i0 = ml0Var2;
                                    qh7Var.j0 = h13Var3;
                                    pz1 pz1Var62 = pz1Var4;
                                    qh7Var.k0 = pz1Var62;
                                    qh7Var.l0 = yc7Var2;
                                    qh7Var.m0 = autoCloseable2;
                                    gk0Var = gk0Var2;
                                    qh7Var.n0 = gk0Var;
                                    j3 = j6;
                                    qh7Var.o0 = j3;
                                    qh7Var.r0 = 3;
                                    objD = gk0Var.d(jH, pz1Var62, qh7Var);
                                    jm1Var2 = jm1Var3;
                                    if (objD != jm1Var2) {
                                    }
                                } else {
                                    pz1Var4 = pz1Var3;
                                    gk0Var2 = gk0Var;
                                }
                                this.b.a(i7, str3, zX);
                                if (!zX) {
                                }
                            } catch (Throwable th2) {
                                Trace.endSection();
                                throw th2;
                            }
                        }
                        return jm1Var;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            r55.D(autoCloseable2, th);
                            throw th4;
                        }
                    }
                }
                long j7 = qh7Var.o0;
                gk0 gk0Var5 = qh7Var.n0;
                AutoCloseable autoCloseable3 = qh7Var.m0;
                yc7 yc7Var5 = qh7Var.l0;
                pz1 pz1Var7 = qh7Var.k0;
                h13 h13Var6 = qh7Var.j0;
                ml0 ml0Var4 = qh7Var.i0;
                String str5 = qh7Var.h0;
                try {
                    x32.R(objD);
                    obj2 = objD;
                    hx8Var = hx8Var2;
                    gk0Var = gk0Var5;
                    j = j7;
                    autoCloseable2 = autoCloseable3;
                    h13Var3 = h13Var6;
                    str3 = str5;
                    yc7Var2 = yc7Var5;
                    pz1Var3 = pz1Var7;
                    ml0Var2 = ml0Var4;
                    w06 w06Var22 = (w06) obj2;
                    hx8Var.getClass();
                    long jElapsedRealtimeNanos22 = SystemClock.elapsedRealtimeNanos();
                    ww1 ww1Var2 = ta2.Y;
                    jm1 jm1Var32 = jm1Var;
                    xa2 xa2Var2 = xa2.NANOSECONDS;
                    long jC02 = o32.c0(jElapsedRealtimeNanos22 - j, xa2Var2);
                    vfVar = w06Var22.a;
                    ao0 ao0Var2 = w06Var22.b;
                    if (vfVar != null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    autoCloseable2 = autoCloseable3;
                    throw th;
                }
            }
            gk0Var = (gk0) autoCloseable;
            if (((g24) pz1Var2).V()) {
            }
        } catch (Throwable th6) {
            th = th6;
            autoCloseable2 = autoCloseable;
            throw th;
        }
        autoCloseable = (AutoCloseable) objD;
    }
}
