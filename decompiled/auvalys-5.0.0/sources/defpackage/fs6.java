package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fs6 {
    public final Context a;
    public final bq b;
    public final fp6 c;
    public final ne7 d;
    public final int e;
    public final long f;
    public final File g;
    public final ls9 h;
    public final long i;
    public final g76 j;
    public final int k;
    public final br6 l;
    public List m;
    public long n;
    public as9 o;
    public gs9 p;
    public pr9 q;
    public final vr6 r;
    public volatile long s;
    public volatile int t;

    public fs6(Context context, bq bqVar, fp6 fp6Var, ne7 ne7Var, int i, int i2, long j, File file, ls9 ls9Var) {
        fp6Var.getClass();
        ne7Var.getClass();
        this.a = context;
        this.b = bqVar;
        this.c = fp6Var;
        this.d = ne7Var;
        this.e = i2;
        this.f = j;
        this.g = file;
        this.h = ls9Var;
        List list = cp6.a;
        lm5 lm5Var = fp6Var.o;
        int i3 = lm5Var.b;
        cs6 cs6Var = fp6Var.n;
        this.i = cp6.a(i3, cs6Var != null ? Long.valueOf(cs6Var.b) : null) * 1000;
        List list2 = us9.a;
        this.j = us9.a(fp6Var.a, i);
        this.k = v62.B(k75.l0(Math.pow(i2 / 30.0d, 0.7d) * ((Number) r2.X).intValue() * ((Number) r2.Y).intValue() * 0.2d * 30.0d), 1000000, 60000000);
        this.l = new br6();
        this.m = ge2.X;
        vr6 vr6Var = lm5Var.c;
        boolean z = false;
        boolean z2 = cs6Var != null;
        if (cs6Var != null && cs6Var.e) {
            z = true;
        }
        this.r = cp6.e(vr6Var, z2, z);
    }

    public final void a() {
        as9 as9Var = this.o;
        if (as9Var != null) {
            try {
                zd9 zd9Var = as9Var.g;
                if (zd9Var != null) {
                    zd9Var.b();
                }
            } catch (Throwable unused) {
            }
            as9Var.g = null;
            try {
                as9Var.c.d.a();
            } catch (Throwable unused2) {
            }
            as9Var.d.delete();
        } else {
            gs9 gs9Var = this.p;
            if (gs9Var != null) {
                try {
                    gs9Var.d.a();
                } catch (Throwable unused3) {
                }
            }
        }
        this.o = null;
        if (this.p == null) {
            pr9 pr9Var = this.q;
            if (pr9Var != null) {
                pr9Var.e();
            }
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
        }
        this.p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x035f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0360  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fk1 fk1Var) {
        ds6 ds6Var;
        int i;
        ad7 ad7Var;
        long j;
        long jC;
        fp6 fp6Var;
        String str;
        int i2;
        long j2;
        long j3;
        wp6 wp6Var;
        int i3;
        int i4;
        ad7 ad7Var2;
        String strQ;
        int i5;
        int i6;
        cs6 cs6Var;
        Uri uri;
        String str2;
        g76 g76Var;
        int i7;
        float f;
        int i8;
        int i9;
        pp2 pp2Var;
        cs6 cs6Var2;
        char c;
        d68 d68Var;
        fp6 fp6Var2;
        Object objX0;
        jm1 jm1Var;
        fs6 fs6Var;
        int i10;
        cs6 cs6Var3;
        int i11;
        ad7 ad7Var3;
        int i12;
        ft1 ft1Var;
        wp6 wp6Var2;
        int i13;
        int i14;
        int i15;
        long j4;
        Uri uri2;
        int iOrdinal;
        long j5;
        fs9 ds9Var;
        pr9 pr9Var;
        String str3;
        if (fk1Var instanceof ds6) {
            ds6Var = (ds6) fk1Var;
            int i16 = ds6Var.x0;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                ds6Var.x0 = i16 - Integer.MIN_VALUE;
            } else {
                ds6Var = new ds6(this, fk1Var);
            }
        }
        ds6 ds6Var2 = ds6Var;
        Object obj = ds6Var2.v0;
        int i17 = ds6Var2.x0;
        int i18 = this.e;
        long j6 = this.i;
        fp6 fp6Var3 = this.c;
        if (i17 == 0) {
            x32.R(obj);
            g76 g76Var2 = this.j;
            int iIntValue = ((Number) g76Var2.X).intValue();
            int iIntValue2 = ((Number) g76Var2.Y).intValue();
            cs6 cs6Var4 = fp6Var3.n;
            dd6 dd6Var = fp6Var3.h;
            or6 or6Var = fp6Var3.a;
            int i19 = (cs6Var4 == null || fp6Var3.f != j80.Y) ? 0 : 1;
            boolean z = (cs6Var4 == null || this.h == null) ? false : true;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i20 = i19;
            List list = fp6Var3.c;
            short s = or6Var.X;
            short s2 = or6Var.Y;
            List list2 = us9.a;
            int i21 = i18 >= 48 ? i18 / 4 : i18 / 2;
            ne7 ne7Var = this.d;
            boolean z2 = z;
            wp6 wp6Var3 = new wp6(this.i, list, s, s2, i21, dd6Var.j || !(ne7Var.c != null));
            int iB = v62.B(Runtime.getRuntime().availableProcessors() - 1, 1, 3);
            ad7 ad7Var4 = new ad7();
            if (cs6Var4 != null) {
                List list3 = cp6.a;
                i = iB;
                ad7Var = ad7Var4;
                j = j6;
                jC = v62.C(cs6Var4.f, 0L, Math.max(0L, cs6Var4.b - j6));
            } else {
                i = iB;
                ad7Var = ad7Var4;
                j = j6;
                jC = 0;
            }
            if (cs6Var4 != null) {
                int i22 = cs6Var4.d;
                int i23 = cs6Var4.c;
                if (i20 != 0 || z2) {
                    int i24 = i;
                    Uri uri3 = Uri.parse(cs6Var4.a);
                    y01 y01Var = ne7Var.c;
                    if (y01Var != null) {
                        Bitmap bitmap = (Bitmap) y01Var.c;
                        bitmap.getClass();
                        uri = uri3;
                        i2 = i18;
                        str2 = "x";
                        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
                        br6.k(fp6Var3, i23, i22, bitmap.getWidth(), bitmap.getHeight()).mapRect(rectF);
                        g76Var = new g76(new Float((rectF.width() * iIntValue) / or6Var.X), new Float((rectF.height() * iIntValue2) / or6Var.Y));
                    } else {
                        uri = uri3;
                        str2 = "x";
                        i2 = i18;
                        g76Var = new g76(new Float(iIntValue), new Float(iIntValue2));
                    }
                    float fFloatValue = ((Number) g76Var.X).floatValue();
                    float fFloatValue2 = ((Number) g76Var.Y).floatValue();
                    List list4 = cp6.a;
                    int iM0 = k75.m0(Math.max(iIntValue, iIntValue2) * 1.5f);
                    float f2 = i23;
                    float f3 = i22;
                    float fMin = Math.min(1.0f, Math.max(fFloatValue / f2, fFloatValue2 / f3));
                    if (fMin < 0.05f) {
                        fMin = 0.05f;
                    }
                    float f4 = f2 * fMin;
                    float f5 = fMin * f3;
                    float fMax = Math.max(f4, f5);
                    float f6 = iM0;
                    if (fMax > f6) {
                        float f7 = f6 / fMax;
                        f4 *= f7;
                        f5 *= f7;
                    }
                    int iMax = Math.max(2, k75.m0(f4 / 2.0f) * 2);
                    int iMax2 = Math.max(2, k75.m0(f5 / 2.0f) * 2);
                    float f8 = iIntValue;
                    float f9 = f8 / or6Var.X;
                    hf2 hf2Var = dd6Var.k;
                    hf2Var.getClass();
                    int iOrdinal2 = hf2Var.ordinal();
                    if (iOrdinal2 != 0) {
                        i7 = iMax2;
                        if (iOrdinal2 == 1) {
                            f = f8;
                            i8 = iIntValue;
                            i9 = iIntValue2;
                            pp2Var = new pp2(3.5f, 1.0f, 0.12f, 0.15f);
                        } else {
                            if (iOrdinal2 != 2) {
                                k91.d();
                                return null;
                            }
                            f = f8;
                            i9 = iIntValue2;
                            i8 = iIntValue;
                            pp2Var = new pp2(5.0f, 1.6f, 0.06f, 0.25f);
                        }
                    } else {
                        i7 = iMax2;
                        f = f8;
                        i8 = iIntValue;
                        i9 = iIntValue2;
                        pp2Var = null;
                    }
                    ft1 ft1Var2 = (pp2Var == null || (cs6Var2 = fp6Var3.n) == null) ? null : new ft1(pp2Var, new cf2(fp6Var3, cs6Var2, f9), (byte) 1);
                    if (ft1Var2 != null) {
                        float fB = bf2.b(bf2.a(fp6Var3, i23, i22, i23, f / or6Var.X), i23, i22);
                        c = 2;
                        d68Var = new d68(u06.b(i23, fB, 2), u06.b(i22, fB, 2));
                        if (d68Var.a <= iMax) {
                        }
                        int i25 = d68Var == null ? d68Var.a : iMax;
                        int i26 = d68Var == null ? d68Var.b : i7;
                        this.n = Math.min(400L, Math.max(0L, jC));
                        lt9 lt9Var = new lt9(cs6Var4.b, cs6Var4.c, cs6Var4.d, 0, cs6Var4.e);
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        fp6Var2 = fp6Var3;
                        Uri uri4 = uri;
                        int i27 = i25;
                        long j7 = jC;
                        ad7 ad7Var5 = ad7Var;
                        int i28 = i26;
                        es6 es6Var = new es6(this, uri4, j7, iMax, i7, lt9Var, null);
                        ds6Var2.n0 = cs6Var4;
                        ds6Var2.o0 = wp6Var3;
                        ds6Var2.p0 = ad7Var5;
                        ds6Var2.q0 = uri4;
                        ds6Var2.r0 = ft1Var2;
                        ds6Var2.s0 = this;
                        int i29 = i8;
                        ds6Var2.h0 = i29;
                        int i30 = i9;
                        ds6Var2.i0 = i30;
                        ds6Var2.j0 = i20;
                        ds6Var2.t0 = jElapsedRealtime;
                        ds6Var2.k0 = i24;
                        ds6Var2.u0 = j7;
                        ds6Var2.l0 = i27;
                        ds6Var2.m0 = i28;
                        ds6Var2.x0 = 1;
                        objX0 = rr5.x0(mw1Var, es6Var, ds6Var2);
                        jm1Var = jm1.X;
                        if (objX0 != jm1Var) {
                            return jm1Var;
                        }
                        fs6Var = this;
                        i10 = i29;
                        j3 = jElapsedRealtime;
                        cs6Var3 = cs6Var4;
                        i11 = i20;
                        ad7Var3 = ad7Var5;
                        i12 = i27;
                        ft1Var = ft1Var2;
                        wp6Var2 = wp6Var3;
                        i13 = i28;
                        i14 = i24;
                        i15 = i30;
                        j4 = j7;
                        uri2 = uri4;
                    } else {
                        c = 2;
                    }
                    d68Var = null;
                    if (d68Var == null) {
                    }
                    if (d68Var == null) {
                    }
                    this.n = Math.min(400L, Math.max(0L, jC));
                    lt9 lt9Var2 = new lt9(cs6Var4.b, cs6Var4.c, cs6Var4.d, 0, cs6Var4.e);
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    fp6Var2 = fp6Var3;
                    Uri uri42 = uri;
                    int i272 = i25;
                    long j72 = jC;
                    ad7 ad7Var52 = ad7Var;
                    int i282 = i26;
                    es6 es6Var2 = new es6(this, uri42, j72, iMax, i7, lt9Var2, null);
                    ds6Var2.n0 = cs6Var4;
                    ds6Var2.o0 = wp6Var3;
                    ds6Var2.p0 = ad7Var52;
                    ds6Var2.q0 = uri42;
                    ds6Var2.r0 = ft1Var2;
                    ds6Var2.s0 = this;
                    int i292 = i8;
                    ds6Var2.h0 = i292;
                    int i302 = i9;
                    ds6Var2.i0 = i302;
                    ds6Var2.j0 = i20;
                    ds6Var2.t0 = jElapsedRealtime;
                    ds6Var2.k0 = i24;
                    ds6Var2.u0 = j72;
                    ds6Var2.l0 = i272;
                    ds6Var2.m0 = i282;
                    ds6Var2.x0 = 1;
                    objX0 = rr5.x0(mw1Var2, es6Var2, ds6Var2);
                    jm1Var = jm1.X;
                    if (objX0 != jm1Var) {
                    }
                }
            }
            fp6Var = fp6Var3;
            str = "x";
            i2 = i18;
            j2 = jC;
            j3 = jElapsedRealtime;
            wp6Var = wp6Var3;
            i3 = i;
            i4 = i20;
            ad7Var2 = ad7Var;
            strQ = "none";
            i5 = iIntValue;
            i6 = iIntValue2;
            cs6Var = cs6Var4;
            vr6 vr6Var = this.r;
            iOrdinal = vr6Var.ordinal();
            if (iOrdinal == 0) {
                if (iOrdinal == 1) {
                    cs6Var.getClass();
                    Uri uri5 = Uri.parse(cs6Var.a);
                    uri5.getClass();
                    ds9Var = new es9(uri5, j2, j2 + j);
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    ds9Var = cs9.a;
                }
                j5 = 1000;
            } else {
                List list5 = fp6Var.b;
                lm5 lm5Var = fp6Var.o;
                tr6 tr6Var = (tr6) i81.M0(lm5Var.d, list5);
                if (tr6Var == null) {
                    tr6Var = (tr6) i81.J0(fp6Var.b);
                }
                Integer num = tr6Var.e;
                int iIntValue3 = num != null ? num.intValue() : 0;
                j5 = 1000;
                List list6 = cp6.a;
                long jD = cp6.d(lm5Var.e, this.f, this.i, iIntValue3 * 1000);
                ds9Var = new ds9(jD, jD + j, tr6Var.a);
            }
            np7 np7Var = i4 == 0 ? np7.Z : np7.Y;
            int i31 = this.e;
            int i32 = (int) ((i31 * j) / j5);
            Object obj2 = ad7Var2.X;
            int i33 = i5;
            int i34 = i6;
            jy2 jy2Var = new jy2(i3, i32, i31, i33, i34, wp6Var, (pr9) obj2, (obj2 != null || cs6Var == null) ? null : new z66(this, cs6Var, (byte) 18), new je3(this, i5, i6, np7Var));
            int i35 = i3;
            pr9Var = (pr9) ad7Var2.X;
            this.q = pr9Var;
            if (pr9Var != null) {
                HandlerThread handlerThread = new HandlerThread("poster-video-reader", 10);
                handlerThread.start();
                pr9Var.u = handlerThread;
                Handler handler = new Handler(handlerThread.getLooper());
                pr9Var.v = handler;
                handler.post(new vl5((Object) pr9Var, (Object) handlerThread, (byte) 22));
            }
            this.p = new gs9(i33, i34, this.i, new ev5(jy2Var, this, i35, ad7Var2), ds9Var, this.e, this.k);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j3;
            int i36 = this.k / 1000;
            long j8 = this.n;
            String strQ0 = i81.Q0(n69.o0.n(), "; ", null, null, new nk9((byte) 27), 30);
            StringBuilder sb = new StringBuilder("video export prepared in ");
            sb.append(jElapsedRealtime2);
            sb.append(" ms: ");
            sb.append(i33);
            wl1.s(i34, i2, str, " ", sb);
            sb.append(" fps ");
            sb.append(i36);
            sb.append(" kbit/s, ");
            sb.append(j);
            sb.append(" ms, ");
            sb.append(vr6Var);
            sb.append(", ");
            sb.append(i35);
            sb.append(" drawing threads, video ");
            sb.append(strQ);
            u06.B(sb, ", loop fade ", j8, " ms; encoders ");
            sb.append(strQ0);
            Log.i("AuvalysPoster", sb.toString());
            return dj9.a;
        }
        if (i17 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i37 = ds6Var2.m0;
        int i38 = ds6Var2.l0;
        long j9 = ds6Var2.u0;
        int i39 = ds6Var2.k0;
        long j10 = ds6Var2.t0;
        int i40 = ds6Var2.j0;
        i15 = ds6Var2.i0;
        i10 = ds6Var2.h0;
        fs6 fs6Var2 = ds6Var2.s0;
        ft1 ft1Var3 = ds6Var2.r0;
        Uri uri6 = ds6Var2.q0;
        ad7Var3 = ds6Var2.p0;
        wp6 wp6Var4 = ds6Var2.o0;
        cs6 cs6Var5 = ds6Var2.n0;
        x32.R(obj);
        wp6Var2 = wp6Var4;
        i11 = i40;
        fp6Var2 = fp6Var3;
        cs6Var3 = cs6Var5;
        j3 = j10;
        j = j6;
        objX0 = obj;
        ft1Var = ft1Var3;
        uri2 = uri6;
        i14 = i39;
        i12 = i38;
        j4 = j9;
        str2 = "x";
        i2 = i18;
        i13 = i37;
        fs6Var = fs6Var2;
        fs6Var.m = (List) objX0;
        if (this.m.isEmpty()) {
            this.n = 0L;
        }
        uri2.getClass();
        long j11 = j4 + j;
        long j12 = i12 * i13 * 4;
        if (j12 < 1) {
            j12 = 1;
        }
        ad7 ad7Var6 = ad7Var3;
        ad7Var6.X = new pr9(this.a, uri2, j4, j11, i12, i13, this.e, v62.B((int) (100663296 / j12), i14 + 4, (i14 * 2) + 4), r55.a0(ft1Var), new gk5(this, (byte) 6));
        fp6Var = fp6Var2;
        if (ft1Var != null) {
            str3 = " (enhance " + fp6Var.h.k + " on the graphics chip)";
        } else {
            str3 = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i12);
        str = str2;
        sb2.append(str);
        sb2.append(i13);
        sb2.append(" from ");
        strQ = u06.q(sb2, j4, str3);
        ad7Var2 = ad7Var6;
        wp6Var = wp6Var2;
        i3 = i14;
        i6 = i15;
        i5 = i10;
        i4 = i11;
        cs6Var = cs6Var3;
        j2 = j4;
        vr6 vr6Var2 = this.r;
        iOrdinal = vr6Var2.ordinal();
        if (iOrdinal == 0) {
        }
        if (i4 == 0) {
        }
        int i312 = this.e;
        int i322 = (int) ((i312 * j) / j5);
        Object obj22 = ad7Var2.X;
        int i332 = i5;
        int i342 = i6;
        jy2 jy2Var2 = new jy2(i3, i322, i312, i332, i342, wp6Var, (pr9) obj22, (obj22 != null || cs6Var == null) ? null : new z66(this, cs6Var, (byte) 18), new je3(this, i5, i6, np7Var));
        int i352 = i3;
        pr9Var = (pr9) ad7Var2.X;
        this.q = pr9Var;
        if (pr9Var != null) {
        }
        this.p = new gs9(i332, i342, this.i, new ev5(jy2Var2, this, i352, ad7Var2), ds9Var, this.e, this.k);
        long jElapsedRealtime22 = SystemClock.elapsedRealtime() - j3;
        int i362 = this.k / 1000;
        long j82 = this.n;
        String strQ02 = i81.Q0(n69.o0.n(), "; ", null, null, new nk9((byte) 27), 30);
        StringBuilder sb3 = new StringBuilder("video export prepared in ");
        sb3.append(jElapsedRealtime22);
        sb3.append(" ms: ");
        sb3.append(i332);
        wl1.s(i342, i2, str, " ", sb3);
        sb3.append(" fps ");
        sb3.append(i362);
        sb3.append(" kbit/s, ");
        sb3.append(j);
        sb3.append(" ms, ");
        sb3.append(vr6Var2);
        sb3.append(", ");
        sb3.append(i352);
        sb3.append(" drawing threads, video ");
        sb3.append(strQ);
        u06.B(sb3, ", loop fade ", j82, " ms; encoders ");
        sb3.append(strQ02);
        Log.i("AuvalysPoster", sb3.toString());
        return dj9.a;
    }
}
