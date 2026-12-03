package defpackage;

import ai.onnxruntime.OrtSession;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iq9 {
    public static final iq9 a = new iq9();
    public static final p34 b = o32.e(new nk9(24));

    public static Object a(Context context, Uri uri, long j, long j2, dq9 dq9Var, boolean z, hq9 hq9Var) {
        dt0 dt0Var = new dt0(1, a52.N(hq9Var));
        dt0Var.q();
        HandlerThread handlerThread = new HandlerThread("poster-videocut-read", 10);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ad7 ad7Var = new ad7();
        gq9 gq9Var = new gq9(dq9Var, z, atomicBoolean, handler, dt0Var, ad7Var, handlerThread);
        fq9 fq9Var = new fq9(atomicBoolean, handler, dt0Var, dq9Var, ad7Var, handlerThread);
        dt0Var.s(new ar4(atomicBoolean, handler, dt0Var, ad7Var, handlerThread, (byte) 3));
        handler.post(new eq9(gq9Var, uri, j, j2, context, handlerThread, fq9Var, ad7Var, dq9Var, atomicBoolean, handler, dt0Var));
        return dt0Var.o();
    }

    public static final void b(AtomicBoolean atomicBoolean, Handler handler, dt0 dt0Var, ad7 ad7Var, HandlerThread handlerThread, Throwable th) {
        if (atomicBoolean.compareAndSet(false, true)) {
            handler.post(new m23(ad7Var, handlerThread, (byte) 7));
            if (dt0Var.p() instanceof mw5) {
                dt0Var.u(th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0336 A[Catch: all -> 0x04de, TRY_ENTER, TryCatch #24 {all -> 0x04de, blocks: (B:114:0x0319, B:124:0x0336, B:126:0x033a, B:132:0x036d), top: B:251:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x031d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0243 A[Catch: all -> 0x0260, TryCatch #0 {all -> 0x0260, blocks: (B:76:0x023d, B:78:0x0243, B:80:0x0249, B:82:0x024d, B:85:0x0252, B:88:0x0266), top: B:205:0x023d }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x027c  */
    /* JADX WARN: Type inference failed for: r33v10 */
    /* JADX WARN: Type inference failed for: r33v11 */
    /* JADX WARN: Type inference failed for: r33v13 */
    /* JADX WARN: Type inference failed for: r33v14 */
    /* JADX WARN: Type inference failed for: r33v15 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r33v6 */
    /* JADX WARN: Type inference failed for: r33v8 */
    /* JADX WARN: Type inference failed for: r33v9 */
    /* JADX WARN: Type inference failed for: r34v2, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.File, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, Uri uri, int i, int i2, long j, long j2, long j3, final Bitmap bitmap, final Bitmap bitmap2, File file, boolean z, br1 br1Var, hc6 hc6Var, dt6 dt6Var, fk1 fk1Var) throws Throwable {
        hq9 hq9Var;
        String str;
        String str2;
        jm1 jm1Var;
        File file2;
        dq9 dq9Var;
        dq9 dq9Var2;
        ?? r5;
        int i3;
        long j4;
        int i4;
        int i5;
        Uri uri2;
        int i6;
        long j5;
        dq9 dq9Var3;
        boolean z2;
        br1 br1Var2;
        hc6 hc6Var2;
        int i7;
        long j6;
        int i8;
        int i9;
        long j7;
        long j8;
        jm1 jm1Var2;
        Context context2;
        int i10;
        dq9 dq9Var4;
        boolean z3;
        br1 br1Var3;
        hc6 hc6Var3;
        long j9;
        int i11;
        Object obj;
        Context context3;
        int i12;
        int i13;
        dq9 dq9Var5;
        int i14;
        Context context4;
        dq9 dq9Var6;
        ?? r34;
        Object objA;
        Uri uri3;
        jm1 jm1Var3;
        int i15;
        hc6 hc6Var4;
        int i16;
        int i17;
        long j10;
        Throwable th;
        hc6 hc6Var5;
        Context context5;
        String str3;
        Context context6;
        ?? r33;
        Throwable th2;
        long j11;
        long j12;
        long j13;
        String str4;
        String str5;
        long j14;
        double d;
        if (fk1Var instanceof hq9) {
            hq9Var = (hq9) fk1Var;
            int i18 = hq9Var.z0;
            if ((i18 & Integer.MIN_VALUE) != 0) {
                hq9Var.z0 = i18 - Integer.MIN_VALUE;
            } else {
                hq9Var = new hq9(this, fk1Var);
            }
        }
        hq9 hq9Var2 = hq9Var;
        Object obj2 = hq9Var2.x0;
        jm1 jm1Var4 = jm1.X;
        int i19 = hq9Var2.z0;
        if (i19 == 0) {
            x32.R(obj2);
            if (!((Boolean) jc6.c.getValue()).booleanValue()) {
                return new zp9(null, cr1.h0);
            }
            file.getClass();
            try {
                kp2.w0(file);
            } catch (Throwable unused) {
            }
            file.mkdirs();
            yp9 yp9Var = new yp9(j, j2, j3);
            br1Var.getClass();
            float fMin = Math.min(1.0f, ((z && br1Var == br1.X) ? 540 : 720) / Math.max(i, i2));
            int iMax = Math.max(2, k75.m0((i * fMin) / 2.0f) * 2);
            int iMax2 = Math.max(2, k75.m0((i2 * fMin) / 2.0f) * 2);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final dq9 dq9Var7 = new dq9(context, yp9Var, iMax, iMax2, file, hc6Var, dt6Var);
            str = "video cut-out (";
            str2 = "AuvalysCutout";
            jm1Var = jm1Var4;
            try {
                int iOrdinal = br1Var.ordinal();
                if (iOrdinal != 0) {
                    j4 = jElapsedRealtime;
                    if (iOrdinal != 1) {
                        throw new id1();
                    }
                    i4 = 320;
                } else {
                    j4 = jElapsedRealtime;
                    i4 = z ? 224 : 256;
                }
                try {
                    i5 = iMax2;
                    try {
                        final List listS1 = i81.s1(i81.w1(r55.Z(new Integer(i4), new Integer(z ? 224 : 256), new Integer(192))));
                        bitmap.getClass();
                        cr1 cr1Var = (cr1) dq9Var7.j.d(new Callable() { // from class: aq9
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                cr1 cr1Var2 = cr1.Z;
                                dq9 dq9Var8 = dq9Var7;
                                List list = listS1;
                                Bitmap bitmap3 = bitmap;
                                Bitmap bitmap4 = bitmap2;
                                try {
                                    OrtSession ortSession = jc6.a;
                                    OrtSession ortSessionF = jc6.f(dq9Var8.h, dq9Var8.a);
                                    dq9Var8.k = ortSessionF;
                                    Set<String> inputNames = ortSessionF.getInputNames();
                                    inputNames.getClass();
                                    Object objI0 = i81.I0(inputNames);
                                    objI0.getClass();
                                    dq9Var8.l = (String) objI0;
                                    OrtSession.RunOptions runOptions = new OrtSession.RunOptions();
                                    dq9Var8.f.b = runOptions;
                                    dq9Var8.r = runOptions;
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        int iIntValue = ((Number) it.next()).intValue();
                                        if (!dq9Var8.f.a) {
                                            int i20 = dq9Var8.c;
                                            int i21 = dq9Var8.d;
                                            float fMin2 = iIntValue / Math.min(i20, i21);
                                            int iM0 = k75.m0((i20 * fMin2) / 32.0f) * 32;
                                            int iM02 = k75.m0((i21 * fMin2) / 32.0f) * 32;
                                            if (Math.max(iM0, iM02) > 1024) {
                                                float fMax = 1024.0f / Math.max(iM0, iM02);
                                                iM0 = ((int) ((iM0 * fMax) / 32.0f)) * 32;
                                                iM02 = ((int) ((iM02 * fMax) / 32.0f)) * 32;
                                            }
                                            int iMax3 = Math.max(32, iM0);
                                            int iMax4 = Math.max(32, iM02);
                                            OrtSession ortSession2 = jc6.a;
                                            if (jc6.b(dq9Var8.a, iMax3, iMax4)) {
                                                try {
                                                    dq9Var8.g(iMax3, iMax4);
                                                    int[] iArrB = dq9Var8.b(bitmap3);
                                                    long jNanoTime = System.nanoTime();
                                                    dq9Var8.a(iArrB);
                                                    Log.i("AuvalysCutout", "video cut-out: trial run at " + iMax3 + "x" + iMax4 + " took " + ((System.nanoTime() - jNanoTime) / 1000000) + " ms");
                                                    dq9Var8.J = 0;
                                                    dq9Var8.L = 0L;
                                                    dq9Var8.I = 0.0d;
                                                    dq9Var8.v = new u75(dq9Var8.m, dq9Var8.n, dq9Var8.c(bitmap4), new gk5(dq9Var8, (byte) 28));
                                                } catch (Throwable th3) {
                                                    if (!dq9Var8.f.a) {
                                                        Log.w("AuvalysCutout", wl1.l("video cut-out at ", iMax3, " x ", iMax4, " failed, trying smaller"), th3);
                                                        System.gc();
                                                    }
                                                }
                                            }
                                        }
                                        return null;
                                    }
                                    return cr1Var2;
                                } catch (Throwable th4) {
                                    Log.w("AuvalysCutout", "video cut-out: model could not be loaded", th4);
                                    return th4 instanceof OutOfMemoryError ? cr1Var2 : cr1.Y;
                                }
                            }
                        }).get();
                        if (cr1Var != null) {
                            try {
                                zp9 zp9Var = new zp9(null, cr1Var);
                                dq9Var7.f();
                                try {
                                    kp2.w0(file);
                                } catch (Throwable unused2) {
                                }
                                return zp9Var;
                            } catch (Throwable th3) {
                                th = th3;
                                r5 = file;
                                dq9Var2 = dq9Var7;
                                i3 = 0;
                                dq9Var2.f();
                                if (i3 == 0) {
                                }
                                throw th;
                            }
                        }
                        if (yp9Var.d > 0) {
                            long j15 = j - j3;
                            hq9Var2.h0 = context;
                            hq9Var2.i0 = uri;
                            file2 = file;
                            try {
                                hq9Var2.j0 = file2;
                                hq9Var2.k0 = br1Var;
                                hq9Var2.l0 = hc6Var;
                                hq9Var2.m0 = dq9Var7;
                                hq9Var2.n0 = i;
                                hq9Var2.o0 = i2;
                                hq9Var2.s0 = j;
                                hq9Var2.t0 = j2;
                                hq9Var2.u0 = j3;
                                hq9Var2.w0 = z;
                                hq9Var2.p0 = iMax;
                                hq9Var2.q0 = i5;
                                i5 = i5;
                                long j16 = j4;
                                hq9Var2.v0 = j16;
                                hq9Var2.r0 = 0;
                                hq9Var2.z0 = 1;
                                dq9Var = dq9Var7;
                                try {
                                    Object objA2 = a(context, uri, j15, j, dq9Var, true, hq9Var2);
                                    jm1Var2 = jm1Var;
                                    if (objA2 == jm1Var2) {
                                        return jm1Var2;
                                    }
                                    context2 = context;
                                    i6 = i;
                                    j5 = j;
                                    i10 = 0;
                                    dq9Var4 = dq9Var;
                                    z3 = z;
                                    br1Var3 = br1Var;
                                    hc6Var3 = hc6Var;
                                    r5 = file2;
                                    j9 = j16;
                                    i9 = i2;
                                    j7 = j2;
                                    j8 = j3;
                                    i11 = iMax;
                                    obj = objA2;
                                    uri2 = uri;
                                    th = (Throwable) obj;
                                    if (th == null) {
                                    }
                                    str2 = str3;
                                    dq9Var3 = dq9Var4;
                                    z2 = z3;
                                    br1Var2 = br1Var3;
                                    hc6Var2 = hc6Var5;
                                    j6 = j9;
                                    i8 = i10;
                                    jm1Var = jm1Var2;
                                    i7 = i11;
                                    context3 = context5;
                                    i12 = i5;
                                    long j17 = j5 + j7;
                                    i13 = i7;
                                    hq9Var2.h0 = null;
                                    hq9Var2.i0 = uri2;
                                    hq9Var2.j0 = r5;
                                    hq9Var2.k0 = br1Var2;
                                    hq9Var2.l0 = hc6Var2;
                                    hq9Var2.m0 = dq9Var3;
                                    hq9Var2.n0 = i6;
                                    hq9Var2.o0 = i9;
                                    hq9Var2.s0 = j5;
                                    hq9Var2.t0 = j7;
                                    hq9Var2.u0 = j8;
                                    hq9Var2.w0 = z2;
                                    hq9Var2.p0 = i13;
                                    hq9Var2.q0 = i12;
                                    long j18 = j6;
                                    hq9Var2.v0 = j18;
                                    i14 = i8;
                                    hq9Var2.r0 = i14;
                                    hq9Var2.z0 = 2;
                                    context4 = context3;
                                    dq9Var6 = dq9Var3;
                                    r34 = uri2;
                                    objA = a(context4, r34, j5, j17, dq9Var6, false, hq9Var2);
                                    uri3 = r34;
                                    jm1Var3 = jm1Var;
                                    if (objA == jm1Var3) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    dq9Var2 = dq9Var;
                                    r5 = file2;
                                    i3 = 0;
                                    dq9Var2.f();
                                    if (i3 == 0) {
                                    }
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                dq9Var = dq9Var7;
                                dq9Var2 = dq9Var;
                                r5 = file2;
                                i3 = 0;
                                dq9Var2.f();
                                if (i3 == 0) {
                                }
                                throw th;
                            }
                        } else {
                            uri2 = uri;
                            i6 = i;
                            j5 = j;
                            dq9Var3 = dq9Var7;
                            z2 = z;
                            br1Var2 = br1Var;
                            hc6Var2 = hc6Var;
                            r5 = file;
                            i7 = iMax;
                            j6 = j4;
                            i8 = 0;
                            i9 = i2;
                            j7 = j2;
                            j8 = j3;
                            context3 = context;
                            i12 = i5;
                            long j172 = j5 + j7;
                            i13 = i7;
                            hq9Var2.h0 = null;
                            hq9Var2.i0 = uri2;
                            hq9Var2.j0 = r5;
                            hq9Var2.k0 = br1Var2;
                            hq9Var2.l0 = hc6Var2;
                            hq9Var2.m0 = dq9Var3;
                            hq9Var2.n0 = i6;
                            hq9Var2.o0 = i9;
                            hq9Var2.s0 = j5;
                            hq9Var2.t0 = j7;
                            hq9Var2.u0 = j8;
                            hq9Var2.w0 = z2;
                            hq9Var2.p0 = i13;
                            hq9Var2.q0 = i12;
                            long j182 = j6;
                            hq9Var2.v0 = j182;
                            i14 = i8;
                            hq9Var2.r0 = i14;
                            hq9Var2.z0 = 2;
                            context4 = context3;
                            dq9Var6 = dq9Var3;
                            r34 = uri2;
                            objA = a(context4, r34, j5, j172, dq9Var6, false, hq9Var2);
                            uri3 = r34;
                            jm1Var3 = jm1Var;
                            if (objA == jm1Var3) {
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        file2 = file;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    file2 = file;
                    dq9Var = dq9Var7;
                    dq9Var2 = dq9Var;
                    r5 = file2;
                    i3 = 0;
                    dq9Var2.f();
                    if (i3 == 0) {
                    }
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } else if (i19 == 1) {
            int i20 = hq9Var2.r0;
            long j19 = hq9Var2.v0;
            int i21 = hq9Var2.q0;
            int i22 = hq9Var2.p0;
            boolean z4 = hq9Var2.w0;
            long j20 = hq9Var2.u0;
            long j21 = hq9Var2.t0;
            j5 = hq9Var2.s0;
            i9 = hq9Var2.o0;
            i6 = hq9Var2.n0;
            dq9 dq9Var8 = hq9Var2.m0;
            hc6 hc6Var6 = hq9Var2.l0;
            br1 br1Var4 = hq9Var2.k0;
            File file3 = hq9Var2.j0;
            Uri uri4 = hq9Var2.i0;
            Context context7 = hq9Var2.h0;
            try {
                x32.R(obj2);
                z3 = z4;
                j9 = j19;
                i10 = i20;
                i5 = i21;
                br1Var3 = br1Var4;
                obj = obj2;
                i11 = i22;
                str = "video cut-out (";
                jm1Var2 = jm1Var4;
                str2 = "AuvalysCutout";
                dq9Var4 = dq9Var8;
                context2 = context7;
                j8 = j20;
                j7 = j21;
                uri2 = uri4;
                r5 = file3;
                hc6Var3 = hc6Var6;
                try {
                    th = (Throwable) obj;
                    if (th == null) {
                        context5 = context2;
                        if (!hc6Var3.a && dq9Var4.O == null && !(th instanceof CancellationException)) {
                            hc6Var5 = hc6Var3;
                            str3 = str2;
                            tt3.q0(Log.w(str3, "video cut-out: the frames before the part could not be read", th));
                        }
                        zp9 zp9Var2 = new zp9(null, dq9Var4.d(th));
                        dq9Var4.f();
                        if (i10 == 0) {
                            r5.getClass();
                            try {
                                kp2.w0(r5);
                            } catch (Throwable unused3) {
                            }
                        }
                        return zp9Var2;
                    }
                    hc6Var5 = hc6Var3;
                    context5 = context2;
                    str3 = str2;
                    str2 = str3;
                    dq9Var3 = dq9Var4;
                    z2 = z3;
                    br1Var2 = br1Var3;
                    hc6Var2 = hc6Var5;
                    j6 = j9;
                    i8 = i10;
                    jm1Var = jm1Var2;
                    i7 = i11;
                    context3 = context5;
                    i12 = i5;
                    long j1722 = j5 + j7;
                    i13 = i7;
                    try {
                        hq9Var2.h0 = null;
                        hq9Var2.i0 = uri2;
                        hq9Var2.j0 = r5;
                        hq9Var2.k0 = br1Var2;
                        hq9Var2.l0 = hc6Var2;
                        hq9Var2.m0 = dq9Var3;
                        hq9Var2.n0 = i6;
                        hq9Var2.o0 = i9;
                        hq9Var2.s0 = j5;
                        hq9Var2.t0 = j7;
                        hq9Var2.u0 = j8;
                        hq9Var2.w0 = z2;
                        hq9Var2.p0 = i13;
                        hq9Var2.q0 = i12;
                        long j1822 = j6;
                        hq9Var2.v0 = j1822;
                        i14 = i8;
                        try {
                            hq9Var2.r0 = i14;
                            hq9Var2.z0 = 2;
                            context4 = context3;
                            dq9Var6 = dq9Var3;
                            r34 = uri2;
                            try {
                                objA = a(context4, r34, j5, j1722, dq9Var6, false, hq9Var2);
                                uri3 = r34;
                                jm1Var3 = jm1Var;
                                if (objA == jm1Var3) {
                                    return jm1Var3;
                                }
                                i15 = i13;
                                obj2 = objA;
                                hc6Var4 = hc6Var2;
                                i16 = i12;
                                dq9Var2 = dq9Var6;
                                i17 = i6;
                                j10 = j1822;
                                i3 = i14;
                                r33 = context4;
                                context6 = r34;
                                th2 = (Throwable) obj2;
                                if (th2 == null) {
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                dq9Var5 = dq9Var6;
                                dq9Var2 = dq9Var5;
                                i3 = i14;
                                dq9Var2.f();
                                if (i3 == 0) {
                                }
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            dq9Var5 = dq9Var3;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        dq9Var5 = dq9Var3;
                        i14 = i8;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    dq9Var2 = dq9Var4;
                    i3 = i10;
                }
            } catch (Throwable th13) {
                th = th13;
                i3 = i20;
                dq9Var2 = dq9Var8;
                r5 = file3;
            }
        } else {
            if (i19 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i23 = hq9Var2.r0;
            j10 = hq9Var2.v0;
            i16 = hq9Var2.q0;
            i15 = hq9Var2.p0;
            i9 = hq9Var2.o0;
            i17 = hq9Var2.n0;
            dq9Var2 = hq9Var2.m0;
            hc6Var4 = hq9Var2.l0;
            br1 br1Var5 = hq9Var2.k0;
            File file4 = hq9Var2.j0;
            uri3 = hq9Var2.i0;
            try {
                x32.R(obj2);
                str = "video cut-out (";
                str2 = "AuvalysCutout";
                br1Var2 = br1Var5;
                r5 = file4;
                i3 = i23;
                this = this;
                context6 = context;
                try {
                    th2 = (Throwable) obj2;
                    if (th2 == null) {
                        try {
                            zp9 zp9Var3 = new zp9(null, dq9Var2.d(th2));
                            dq9Var2.f();
                            if (i3 == 0) {
                                r5.getClass();
                                try {
                                    kp2.w0(r5);
                                } catch (Throwable unused4) {
                                }
                            }
                            return zp9Var3;
                        } catch (Throwable th14) {
                            th = th14;
                        }
                    } else {
                        try {
                            if (hc6Var4.a) {
                                throw new CancellationException();
                            }
                            final String string = uri3.toString();
                            string.getClass();
                            try {
                                dq9Var2.getClass();
                                br1Var2.getClass();
                                dm5 dm5Var = dq9Var2.j;
                                final int i24 = i9;
                                final int i25 = i17;
                                final dq9 dq9Var9 = dq9Var2;
                                final br1 br1Var6 = br1Var2;
                                try {
                                    dq9Var2 = dq9Var9;
                                    Object obj3 = dm5Var.d(new Callable() { // from class: bq9
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() throws IOException {
                                            dq9 dq9Var10 = dq9Var9;
                                            u75 u75Var = dq9Var10.v;
                                            File file5 = dq9Var10.e;
                                            cr1 cr1Var2 = cr1.Y;
                                            if (u75Var == null) {
                                                return new zp9(null, cr1Var2);
                                            }
                                            if (dq9Var10.H == 0 || dq9Var10.N < 0) {
                                                return new zp9(null, cr1Var2);
                                            }
                                            int i26 = dq9Var10.E;
                                            if (i26 >= 0) {
                                                u75Var.a(i26, dq9Var10.a(dq9Var10.D));
                                                dq9Var10.E = -1;
                                            }
                                            long jNanoTime = System.nanoTime();
                                            int i27 = dq9Var10.G - 1;
                                            if (!u75Var.G) {
                                                u75Var.G = true;
                                                if (u75Var.h != 0) {
                                                    while (true) {
                                                        int i28 = u75Var.i;
                                                        if (i28 >= u75Var.h) {
                                                            break;
                                                        }
                                                        u75Var.i = i28 + 1;
                                                        u75Var.e(i28);
                                                    }
                                                    while (true) {
                                                        int i29 = u75Var.F;
                                                        if (i29 > i27) {
                                                            break;
                                                        }
                                                        byte[] bArr = u75Var.p;
                                                        byte[] bArr2 = u75Var.q;
                                                        u75Var.d(i29, bArr, bArr2, bArr, bArr2, 0.0f);
                                                    }
                                                }
                                            }
                                            dq9Var10.M = (System.nanoTime() - jNanoTime) + dq9Var10.M;
                                            dq9Var10.s.close();
                                            dq9Var10.t.close();
                                            int i30 = dq9Var10.J;
                                            if ((i30 == 0 ? 0.0d : dq9Var10.I / i30) < 0.02d) {
                                                return new zp9(null, cr1.X);
                                            }
                                            yp9 yp9Var2 = dq9Var10.b;
                                            long j22 = yp9Var2.a;
                                            long j23 = yp9Var2.b;
                                            long j24 = yp9Var2.c;
                                            int i31 = dq9Var10.H;
                                            int i32 = dq9Var10.m;
                                            int i33 = dq9Var10.n;
                                            Bitmap bitmap3 = dq9Var10.A;
                                            int width = bitmap3 != null ? bitmap3.getWidth() : dq9Var10.c;
                                            Bitmap bitmap4 = dq9Var10.A;
                                            xp9 xp9Var = new xp9(string, j22, j23, j24, i31, i32, i33, width, bitmap4 != null ? bitmap4.getHeight() : dq9Var10.d, i25, i24, br1Var6);
                                            File file6 = new File(file5, "matte.json.part");
                                            kp2.B0(file6, iq9.b.c(xp9.Companion.serializer(), xp9Var), cx0.a);
                                            return !file6.renameTo(new File(file5, "matte.json")) ? new zp9(null, cr1Var2) : new zp9(new ls9(file5, xp9Var), null);
                                        }
                                    }).get();
                                    obj3.getClass();
                                    zp9 zp9Var4 = (zp9) obj3;
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j10;
                                    int i26 = dq9Var2.H;
                                    int i27 = dq9Var2.J;
                                    int i28 = dq9Var2.K;
                                    int i29 = dq9Var2.m;
                                    int i30 = dq9Var2.n;
                                    int i31 = dq9Var2.h;
                                    long j22 = 0;
                                    if (i27 == 0) {
                                        r33 = i3;
                                        j11 = jElapsedRealtime2;
                                        j12 = 0;
                                    } else {
                                        r33 = i3;
                                        j11 = jElapsedRealtime2;
                                        try {
                                            j12 = (dq9Var2.L / i27) / 1000000;
                                            r33 = r33;
                                        } catch (Throwable th15) {
                                            th = th15;
                                            context6 = r5;
                                            i3 = r33;
                                            r5 = context6;
                                            dq9Var2.f();
                                            if (i3 == 0) {
                                            }
                                            throw th;
                                        }
                                    }
                                    if (i26 == 0) {
                                        str4 = "0";
                                        j13 = j12;
                                    } else {
                                        j13 = j12;
                                        str4 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf((dq9Var2.M / 1000000.0d) / i26)}, 1));
                                    }
                                    int i32 = dq9Var2.H;
                                    if (i32 == 0) {
                                        str5 = str4;
                                    } else {
                                        str5 = str4;
                                        j22 = j11 / i32;
                                    }
                                    long j23 = j22;
                                    try {
                                        double d2 = (j11 / 100) / 10.0d;
                                        File file5 = r5;
                                        File file6 = dq9Var2.e;
                                        String str6 = str5;
                                        long length = (new File(file6, "masks.pack").length() + new File(file6, "frames.pack").length()) / 1024;
                                        int i33 = dq9Var2.J;
                                        if (i33 == 0) {
                                            d = 0.0d;
                                            j14 = length;
                                        } else {
                                            j14 = length;
                                            d = dq9Var2.I / i33;
                                        }
                                        int iL0 = k75.l0(d * 100.0d);
                                        Object obj4 = zp9Var4.b;
                                        if (obj4 == null) {
                                            obj4 = "ok";
                                        }
                                        Log.i(str2, str + br1Var6 + "): " + i26 + " frames (" + i15 + " x " + i16 + "), " + i27 + " network runs (" + i28 + " for fast moves) at " + i29 + "x" + i30 + " on " + i31 + " threads, " + j13 + " ms/run, steady matte " + str6 + " ms/frame, " + j23 + " ms/frame, total " + d2 + " s, disk " + j14 + " kB, coverage " + iL0 + " %, result " + obj4);
                                        boolean z5 = zp9Var4.a != null;
                                        dq9Var2.f();
                                        if (!z5) {
                                            file5.getClass();
                                            try {
                                                kp2.w0(file5);
                                            } catch (Throwable unused5) {
                                            }
                                        }
                                        return zp9Var4;
                                    } catch (Throwable th16) {
                                        th = th16;
                                        i3 = r33 == true ? 1 : 0;
                                    }
                                } catch (Throwable th17) {
                                    th = th17;
                                    dq9Var2 = dq9Var9;
                                    context6 = r5;
                                    r33 = i3;
                                    i3 = r33;
                                    r5 = context6;
                                    dq9Var2.f();
                                    if (i3 == 0) {
                                    }
                                    throw th;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                            }
                        } catch (Throwable th19) {
                            th = th19;
                        }
                    }
                } catch (Throwable th20) {
                    th = th20;
                }
            } catch (Throwable th21) {
                th = th21;
                r5 = file4;
                i3 = i23;
            }
        }
        dq9Var2.f();
        if (i3 == 0) {
            r5.getClass();
            try {
                kp2.w0(r5);
            } catch (Throwable unused6) {
            }
        }
        throw th;
    }
}
