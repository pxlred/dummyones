package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v63 {
    public boolean A;
    public RectF B;
    public final x63 a;
    public Outline f;
    public float j;
    public m52 k;
    public sj l;
    public sj m;
    public boolean n;
    public lt0 o;
    public cd9 p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public int v;
    public int w;
    public int x;
    public int y;
    public long z;
    public r02 b = rr5.x;
    public y64 c = y64.X;
    public h13 d = new ah2(24);
    public final x41 e = new x41((Object) this, (byte) 21);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final fl r = new fl();

    static {
        tt3.o0(Build.FINGERPRINT, "robolectric");
    }

    public v63(x63 x63Var) {
        this.a = x63Var;
        x63Var.r(false);
        this.t = 0L;
        this.u = 0L;
        this.z = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.g) {
            boolean z = this.A;
            Outline outline2 = null;
            x63 x63Var = this.a;
            if (z || x63Var.S() > 0.0f) {
                sj sjVar = this.l;
                if (sjVar != null) {
                    RectF rectF = this.B;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.B = rectF;
                    }
                    boolean z2 = sjVar instanceof sj;
                    if (!z2) {
                        w57.p("Unable to obtain android.graphics.Path");
                        return;
                    }
                    Path path = sjVar.a;
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || path.isConvex()) {
                        outline = this.f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f = outline;
                        }
                        if (i >= 30) {
                            if (!z2) {
                                w57.p("Unable to obtain android.graphics.Path");
                                return;
                            }
                            outline.setPath(path);
                        } else {
                            if (!z2) {
                                w57.p("Unable to obtain android.graphics.Path");
                                return;
                            }
                            outline.setConvexPath(path);
                        }
                        outline.offset(this.v, this.w);
                        this.n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.n = true;
                        outline = null;
                    }
                    this.l = sjVar;
                    if (outline != null) {
                        outline.setAlpha(x63Var.u());
                        outline2 = outline;
                    }
                    x63Var.z(outline2, (4294967295L & Math.round(rectF.height())) | (Math.round(rectF.width()) << 32));
                    if (this.n && this.A) {
                        x63Var.r(false);
                        x63Var.A();
                    } else {
                        x63Var.r(this.A);
                    }
                } else {
                    x63Var.r(this.A);
                    Outline outline4 = this.f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f = outline4;
                    }
                    Outline outline5 = outline4;
                    long jE0 = y32.e0(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    if (j2 != 9205357640488583168L) {
                        jE0 = j2;
                    }
                    int i2 = (int) (j >> 32);
                    int i3 = (int) (j & 4294967295L);
                    int i4 = (int) (jE0 >> 32);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat((int) (jE0 & 4294967295L)) + Float.intBitsToFloat(i3)), this.j);
                    outline5.setAlpha(x63Var.u());
                    x63Var.z(outline5, (4294967295L & Math.round(Float.intBitsToFloat(r15))) | (Math.round(Float.intBitsToFloat(i4)) << 32));
                }
            } else {
                x63Var.r(false);
                x63Var.z(null, 0L);
            }
        }
        this.g = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        if (this.s && this.q == 0) {
            fl flVar = this.r;
            v63 v63Var = (v63) flVar.Y;
            if (v63Var != null) {
                v63Var.q--;
                v63Var.b();
                flVar.Y = null;
            }
            uq5 uq5Var = (uq5) flVar.h0;
            if (uq5Var != null) {
                Object[] objArr = uq5Var.b;
                long[] jArr = uq5Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    r11.q--;
                                    ((v63) objArr[(i << 3) + i3]).b();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i == length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                uq5Var.b();
            }
            this.a.A();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(n92 n92Var) {
        fl flVar = this.r;
        flVar.Z = (v63) flVar.Y;
        uq5 uq5Var = (uq5) flVar.h0;
        if (uq5Var != null && uq5Var.h()) {
            uq5 uq5Var2 = (uq5) flVar.i0;
            if (uq5Var2 == null) {
                uq5 uq5Var3 = lp7.a;
                uq5Var2 = new uq5();
                flVar.i0 = uq5Var2;
            }
            uq5Var2.j(uq5Var);
            uq5Var.b();
        }
        flVar.X = true;
        this.d.b(n92Var);
        flVar.X = false;
        v63 v63Var = (v63) flVar.Z;
        if (v63Var != null) {
            v63Var.q--;
            v63Var.b();
        }
        uq5 uq5Var4 = (uq5) flVar.i0;
        if (uq5Var4 == null || !uq5Var4.h()) {
            return;
        }
        Object[] objArr = uq5Var4.b;
        long[] jArr = uq5Var4.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            r9.q--;
                            ((v63) objArr[(i << 3) + i3]).b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        uq5Var4.b();
    }

    public final m52 d() {
        m52 u26Var;
        m52 m52Var = this.k;
        sj sjVar = this.l;
        if (m52Var != null) {
            return m52Var;
        }
        if (sjVar != null) {
            t26 t26Var = new t26(sjVar);
            this.k = t26Var;
            return t26Var;
        }
        long jE0 = y32.e0(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jE0 = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jE0 >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jE0 & 4294967295L)) + fIntBitsToFloat2;
        if (this.j > 0.0f) {
            u26Var = new v26(m52.g(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (Float.floatToRawIntBits(r0) << 32) | (4294967295L & Float.floatToRawIntBits(r0))));
        } else {
            u26Var = new u26(new qc7(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.k = u26Var;
        return u26Var;
    }

    public final void e(r02 r02Var, y64 y64Var, long j, h13 h13Var) {
        boolean zA = us3.a(this.u, j);
        x63 x63Var = this.a;
        if (!zA) {
            this.u = j;
            long j2 = this.t;
            x63Var.N(j, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            if (this.i == 9205357640488583168L) {
                this.g = true;
                a();
            }
        }
        this.b = r02Var;
        this.c = y64Var;
        this.d = h13Var;
        x63Var.U(r02Var, y64Var, this, this.e);
    }

    public final void f(float f) {
        x63 x63Var = this.a;
        if (x63Var.u() == f) {
            return;
        }
        x63Var.m(f);
    }

    public final void g(le7 le7Var) {
        x63 x63Var = this.a;
        if (tt3.o0(x63Var.y(), le7Var)) {
            return;
        }
        x63Var.g(le7Var);
    }

    public final void h(long j, long j2, float f) {
        float f2 = this.v;
        float f3 = this.w;
        long jF = dy5.f(j, (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
        if (dy5.c(this.h, jF) && f68.a(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = jF;
        this.i = j2;
        this.j = f;
        a();
    }
}
