package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class et6 extends vt8 implements v13 {
    public long i0;
    public ad7 j0;
    public ad7 k0;
    public Bitmap l0;
    public byte m0;
    public final /* synthetic */ mr6 n0;
    public final /* synthetic */ it6 o0;
    public final /* synthetic */ hc6 p0;
    public final /* synthetic */ Bitmap q0;
    public final /* synthetic */ z66 r0;
    public final /* synthetic */ cs6 s0;
    public final /* synthetic */ long t0;
    public final /* synthetic */ long u0;
    public final /* synthetic */ br1 v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et6(mr6 mr6Var, it6 it6Var, hc6 hc6Var, Bitmap bitmap, z66 z66Var, cs6 cs6Var, long j, long j2, br1 br1Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = mr6Var;
        this.o0 = it6Var;
        this.p0 = hc6Var;
        this.q0 = bitmap;
        this.r0 = z66Var;
        this.s0 = cs6Var;
        this.t0 = j;
        this.u0 = j2;
        this.v0 = br1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((et6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new et6(this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0257, code lost:
    
        if (r0 == r3) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0231 A[PHI: r0 r4 r16
      0x0231: PHI (r0v37 android.graphics.Bitmap) = (r0v36 android.graphics.Bitmap), (r0v63 android.graphics.Bitmap) binds: [B:87:0x022e, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0231: PHI (r4v7 long) = (r4v6 long), (r4v22 long) binds: [B:87:0x022e, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0231: PHI (r16v7 dj9) = (r16v6 dj9), (r16v21 dj9) binds: [B:87:0x022e, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023d  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15, types: [ad7] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [ad7] */
    /* JADX WARN: Type inference failed for: r4v19, types: [ad7] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v28 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        dj9 dj9Var;
        long jUptimeMillis;
        cr1 cr1Var;
        ls9 ls9Var;
        ad7 ad7Var;
        ad7 ad7Var2;
        hc6 hc6Var;
        hc6 hc6Var2;
        ls9 ls9Var2;
        Bitmap bitmap;
        ad7 ad7Var3;
        long j;
        it6 it6Var;
        Object objX0;
        Object objX02;
        ad7 ad7Var4;
        Object objX03;
        dj9 dj9Var2 = dj9.a;
        jm1 jm1Var = jm1.X;
        ad7 ad7Var5 = this.m0;
        ad7 ad7Var6 = 2;
        try {
            try {
            } catch (Throwable th) {
                th = th;
                dj9Var = dj9Var2;
            }
        } catch (CancellationException unused) {
            dj9Var = dj9Var2;
        }
        if (ad7Var5 == 0) {
            x32.R(obj);
            jUptimeMillis = SystemClock.uptimeMillis();
            ad7 ad7Var7 = new ad7();
            ad7 ad7Var8 = new ad7();
            try {
                px1 px1Var = w32.a;
                h71 h71Var = new h71(this.o0, this.q0, this.p0, this.r0, null, (byte) 9);
                this.j0 = ad7Var7;
                this.k0 = ad7Var8;
                this.i0 = jUptimeMillis;
                this.m0 = (byte) 1;
                objX02 = rr5.x0(px1Var, h71Var, this);
            } catch (CancellationException unused2) {
                dj9Var = dj9Var2;
                ad7Var5 = ad7Var8;
                ls9Var = (ls9) ad7Var5.X;
                if (ls9Var != null) {
                }
                return dj9Var;
            } catch (Throwable th2) {
                th = th2;
                dj9Var = dj9Var2;
                ad7Var6 = ad7Var7;
                ad7Var5 = ad7Var8;
                Log.w("AuvalysCutout", "video cut-out failed", th);
                cr1Var = th instanceof OutOfMemoryError ? cr1.Z : cr1.Y;
                ad7Var2 = ad7Var5;
                ad7Var = ad7Var6;
                hc6Var = this.o0.b0;
                hc6Var2 = this.p0;
                if (hc6Var == hc6Var2) {
                }
                ls9Var2 = (ls9) ad7Var2.X;
                if (ls9Var2 != null) {
                }
                return dj9Var;
            }
            if (objX02 != jm1Var) {
                ad7Var6 = ad7Var7;
                ad7Var5 = ad7Var8;
                dr1 dr1Var = (dr1) objX02;
                ad7Var6.X = dr1Var.a;
                cr1Var = dr1Var.b;
                if (cr1Var == null) {
                }
                mr6 mr6Var = this.n0;
                mr6Var.getClass();
                File file = new File(mr6Var.a, "videocut");
                long jCurrentTimeMillis = System.currentTimeMillis();
                y76.q(36);
                String string = Long.toString(jCurrentTimeMillis, 36);
                string.getClass();
                File file2 = new File(file, "c".concat(string));
                px1 px1Var2 = w32.a;
                dj9Var = dj9Var2;
                ad7Var4 = ad7Var6;
                c01 c01Var = new c01(this.o0, this.s0, this.t0, this.u0, this.q0, ad7Var4, file2, this.v0, this.p0, this.r0, null);
                this.j0 = ad7Var6;
                this.k0 = ad7Var5;
                this.i0 = jUptimeMillis;
                this.m0 = (byte) 2;
                objX03 = rr5.x0(px1Var2, c01Var, this);
                ad7Var5 = ad7Var5;
                ad7Var6 = ad7Var6;
                if (objX03 == jm1Var) {
                }
                zp9 zp9Var = (zp9) objX03;
                ad7Var5.X = zp9Var.a;
                cr1Var = zp9Var.b;
                ad7Var2 = ad7Var5;
                ad7Var = ad7Var6;
                hc6Var = this.o0.b0;
                hc6Var2 = this.p0;
                if (hc6Var == hc6Var2) {
                }
                ls9Var2 = (ls9) ad7Var2.X;
                if (ls9Var2 != null) {
                }
                return dj9Var;
            }
            return jm1Var;
        }
        if (ad7Var5 == 1) {
            jUptimeMillis = this.i0;
            ad7Var5 = this.k0;
            ad7 ad7Var9 = this.j0;
            try {
                x32.R(obj);
                objX02 = obj;
                ad7Var6 = ad7Var9;
                ad7Var5 = ad7Var5;
                dr1 dr1Var2 = (dr1) objX02;
                ad7Var6.X = dr1Var2.a;
                cr1Var = dr1Var2.b;
            } catch (Throwable th3) {
                th = th3;
                dj9Var = dj9Var2;
                ad7Var6 = ad7Var9;
                Log.w("AuvalysCutout", "video cut-out failed", th);
                cr1Var = th instanceof OutOfMemoryError ? cr1.Z : cr1.Y;
                ad7Var2 = ad7Var5;
                ad7Var = ad7Var6;
                hc6Var = this.o0.b0;
                hc6Var2 = this.p0;
                if (hc6Var == hc6Var2) {
                }
                ls9Var2 = (ls9) ad7Var2.X;
                if (ls9Var2 != null) {
                }
                return dj9Var;
            }
            if (cr1Var == null && cr1Var != cr1.X) {
                dj9Var = dj9Var2;
                ad7Var2 = ad7Var5;
                ad7Var = ad7Var6;
                hc6Var = this.o0.b0;
                hc6Var2 = this.p0;
                if (hc6Var == hc6Var2) {
                }
                ls9Var2 = (ls9) ad7Var2.X;
                if (ls9Var2 != null) {
                }
                return dj9Var;
            }
            mr6 mr6Var2 = this.n0;
            mr6Var2.getClass();
            File file3 = new File(mr6Var2.a, "videocut");
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            y76.q(36);
            String string2 = Long.toString(jCurrentTimeMillis2, 36);
            string2.getClass();
            File file22 = new File(file3, "c".concat(string2));
            px1 px1Var22 = w32.a;
            dj9Var = dj9Var2;
            try {
                try {
                    ad7Var4 = ad7Var6;
                } catch (CancellationException unused3) {
                    ls9Var = (ls9) ad7Var5.X;
                    if (ls9Var != null) {
                        ls9Var.close();
                    }
                    return dj9Var;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                c01 c01Var2 = new c01(this.o0, this.s0, this.t0, this.u0, this.q0, ad7Var4, file22, this.v0, this.p0, this.r0, null);
                this.j0 = ad7Var6;
                this.k0 = ad7Var5;
                this.i0 = jUptimeMillis;
                this.m0 = (byte) 2;
                objX03 = rr5.x0(px1Var22, c01Var2, this);
                ad7Var5 = ad7Var5;
                ad7Var6 = ad7Var6;
            } catch (Throwable th5) {
                th = th5;
                ad7Var6 = ad7Var4;
                Log.w("AuvalysCutout", "video cut-out failed", th);
                cr1Var = th instanceof OutOfMemoryError ? cr1.Z : cr1.Y;
                ad7Var2 = ad7Var5;
                ad7Var = ad7Var6;
                hc6Var = this.o0.b0;
                hc6Var2 = this.p0;
                if (hc6Var == hc6Var2) {
                }
                ls9Var2 = (ls9) ad7Var2.X;
                if (ls9Var2 != null) {
                }
                return dj9Var;
            }
            if (objX03 == jm1Var) {
                return jm1Var;
            }
            zp9 zp9Var2 = (zp9) objX03;
            ad7Var5.X = zp9Var2.a;
            cr1Var = zp9Var2.b;
            ad7Var2 = ad7Var5;
            ad7Var = ad7Var6;
            hc6Var = this.o0.b0;
            hc6Var2 = this.p0;
            if (hc6Var == hc6Var2) {
            }
            ls9Var2 = (ls9) ad7Var2.X;
            if (ls9Var2 != null) {
            }
            return dj9Var;
        }
        if (ad7Var5 == 2) {
            jUptimeMillis = this.i0;
            ad7 ad7Var10 = this.k0;
            ad7 ad7Var11 = this.j0;
            x32.R(obj);
            objX03 = obj;
            dj9Var = dj9Var2;
            ad7Var5 = ad7Var10;
            ad7Var6 = ad7Var11;
            zp9 zp9Var22 = (zp9) objX03;
            ad7Var5.X = zp9Var22.a;
            cr1Var = zp9Var22.b;
            ad7Var2 = ad7Var5;
            ad7Var = ad7Var6;
            hc6Var = this.o0.b0;
            hc6Var2 = this.p0;
            if (hc6Var == hc6Var2 || hc6Var2.a) {
                ls9Var2 = (ls9) ad7Var2.X;
                if (ls9Var2 != null) {
                    ls9Var2.close();
                }
                return dj9Var;
            }
            this.o0.a0(null);
            it6 it6Var2 = this.o0;
            it6Var2.b0 = null;
            it6Var2.g0 = null;
            cs6 cs6Var = it6Var2.s().n;
            Object obj2 = ad7Var2.X;
            if (obj2 != null && cs6Var != null) {
                if (this.o0.L == this.q0) {
                    ls9 ls9Var3 = (ls9) obj2;
                    String str = cs6Var.a;
                    ad7 ad7Var12 = ad7Var;
                    long j2 = cs6Var.f;
                    long jW = 1000 * r8.w();
                    str.getClass();
                    if (!ls9Var3.j0 && ls9Var3.Y.a(j2, jW, str)) {
                        Log.i("AuvalysCutout", "video cut-out with its still took " + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms");
                        mr6 mr6Var3 = this.n0;
                        mr6Var3.getClass();
                        File[] fileArrListFiles = new File(mr6Var3.a, "videocut").listFiles();
                        if (fileArrListFiles != null) {
                            for (File file4 : fileArrListFiles) {
                                if (!tt3.o0(file4, ((ls9) ad7Var2.X).X)) {
                                    file4.getClass();
                                    kp2.w0(file4);
                                }
                            }
                        }
                        this.o0.d0 = (ls9) ad7Var2.X;
                        Object obj3 = ad7Var12.X;
                        if (obj3 != null) {
                            bitmap = (Bitmap) obj3;
                            px1 px1Var3 = w32.a;
                            mw1 mw1Var = mw1.Z;
                            ad7Var3 = null;
                            ct6 ct6Var = new ct6(bitmap, this.n0, false ? 1 : 0, (byte) 1);
                            this.j0 = null;
                            this.k0 = null;
                            this.l0 = bitmap;
                            this.i0 = jUptimeMillis;
                            this.m0 = (byte) 3;
                            if (rr5.x0(mw1Var, ct6Var, this) != jm1Var) {
                                j = jUptimeMillis;
                                it6Var = this.o0;
                                this.j0 = ad7Var3;
                                this.k0 = ad7Var3;
                                this.l0 = bitmap;
                                this.i0 = j;
                                this.m0 = (byte) 4;
                                if (it6Var.g(bitmap, this) != jm1Var) {
                                }
                            }
                            return jm1Var;
                        }
                    }
                }
            }
            ls9 ls9Var4 = (ls9) ad7Var2.X;
            if (ls9Var4 != null) {
                ls9Var4.close();
            }
            if (ad7Var2.X == null) {
                it6 it6Var3 = this.o0;
                it6Var3.f0 = false;
                it6Var3.E.i(new Integer(it6.l(cr1Var, true)));
            }
            this.o0.Y();
            return dj9Var;
        }
        if (ad7Var5 == 3) {
            j = this.i0;
            bitmap = this.l0;
            x32.R(obj);
            dj9Var = dj9Var2;
            ad7Var3 = null;
            it6Var = this.o0;
            this.j0 = ad7Var3;
            this.k0 = ad7Var3;
            this.l0 = bitmap;
            this.i0 = j;
            this.m0 = (byte) 4;
            if (it6Var.g(bitmap, this) != jm1Var) {
                if (!this.o0.s().e.m) {
                }
            }
            return jm1Var;
        }
        if (ad7Var5 == 4) {
            j = this.i0;
            bitmap = this.l0;
            x32.R(obj);
            dj9Var = dj9Var2;
            if (!this.o0.s().e.m) {
                px1 px1Var4 = w32.a;
                ls6 ls6Var = new ls6(this.q0, bitmap, null, (byte) 3);
                this.j0 = null;
                this.k0 = null;
                this.l0 = null;
                this.i0 = j;
                this.m0 = (byte) 5;
                objX0 = rr5.x0(px1Var4, ls6Var, this);
            }
        } else {
            if (ad7Var5 != 5) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            objX0 = obj;
            dj9Var = dj9Var2;
            float fA = v62.A(((Number) objX0).floatValue() / 0.15f, -1.0f, 1.0f);
            it6 it6Var4 = this.o0;
            it6Var4.c0(fp6.a(it6Var4.s(), null, null, null, null, c53.a(this.o0.s().e, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 90.0f - (fA * 50.0f), null, 7167), null, 0.0f, null, null, null, null, null, 0, null, null, 32751));
            this.o0.H();
        }
        this.o0.e0(true);
        this.o0.V.b();
        this.o0.b0(true);
        this.o0.R();
        return dj9Var;
    }
}
