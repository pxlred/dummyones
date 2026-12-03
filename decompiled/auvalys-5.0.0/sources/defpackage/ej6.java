package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ej6 {
    public final im1 a;
    public final um b;
    public final e86 c;
    public final e86 d;
    public final e86 e;
    public float f;
    public float g;
    public final e86 h;
    public f13 i;
    public qc7 j;
    public x64 k;
    public by1 l;
    public float m;
    public float n;
    public boolean o;
    public boolean p;
    public Bitmap q;
    public qc7 r;
    public boolean s;
    public final e86 t;
    public final li8 u;
    public final li8 v;
    public yi8 w;
    public yi8 x;
    public yi8 y;
    public yi8 z;

    public ej6(im1 im1Var) {
        im1Var.getClass();
        this.a = im1Var;
        this.b = rr5.a(0.0f);
        Boolean bool = Boolean.FALSE;
        this.c = n62.N(bool);
        this.d = n62.N(bool);
        this.e = n62.N(bool);
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = n62.N(bool);
        this.i = new yi6((byte) 1);
        this.t = n62.N(bool);
        this.u = rw.f0(1.0f, 230.0f, null, 4);
        this.v = rw.f0(1.0f, 420.0f, null, 4);
    }

    public static void a(ej6 ej6Var, float f, qo qoVar, float f2, int i) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        yi6 yi6Var = new yi6((byte) 2);
        ej6Var.i();
        rr5.Y(ej6Var.a, null, null, new bj6(ej6Var, yi6Var, f, qoVar, f2, null), 3);
    }

    public final void b() {
        a(this, 0.0f, this.u, 0.0f, 12);
    }

    public final boolean c() {
        float fFloatValue = ((Number) this.b.e()).floatValue();
        if (fFloatValue > 0.002f && fFloatValue < 0.999f) {
            return this.s;
        }
        e();
        return false;
    }

    public final float d() {
        float f = this.f;
        float f2 = this.g;
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        return -(f / f2);
    }

    public final void e() {
        Object tg7Var;
        x64 x64Var = this.k;
        by1 by1Var = this.l;
        qc7 qc7Var = null;
        x64 x64Var2 = by1Var != null ? (x64) by1Var.a() : null;
        boolean z = false;
        if (x64Var != null && x64Var2 != null && x64Var.N() && x64Var2.N()) {
            try {
                tg7Var = x64Var.k0(x64Var2, false);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            qc7 qc7Var2 = (qc7) tg7Var;
            if (qc7Var2 != null) {
                float f = -this.m;
                qc7Var = new qc7(qc7Var2.a - f, qc7Var2.b - f, qc7Var2.c + f, qc7Var2.d + f);
            }
        }
        this.r = qc7Var;
        if (this.p && this.j != null && this.q != null && qc7Var != null && qc7Var.c - qc7Var.a > 1.0f && qc7Var.d - qc7Var.b > 1.0f) {
            z = true;
        }
        this.s = z;
    }

    public final void f() {
        yi8 yi8Var = this.z;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.d.setValue(Boolean.TRUE);
        this.z = rr5.Y(this.a, null, null, new dj6(this, ek1Var, (byte) 0), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f) {
        float fD;
        float fFloatValue = ((Number) this.b.e()).floatValue();
        float f2 = this.f;
        float f3 = this.g;
        float f4 = (fFloatValue * f3) + f2;
        if (f > 250.0f) {
            fD = 1.0f;
        } else {
            fD = 0.0f;
            if (f < -250.0f) {
                if (fFloatValue < 0.0f) {
                    fD = d();
                }
            } else if (f4 <= f2 / 2.0f) {
                fD = d();
            } else if (f4 >= f3 / 2.0f) {
            }
        }
        float f5 = this.g;
        float fA = v62.A(f / (f5 >= 1.0f ? f5 : 1.0f), -12.0f, 12.0f);
        float fD2 = d();
        li8 li8Var = this.v;
        if (fD != fD2) {
            a(this, fD, li8Var, fA, 8);
            return;
        }
        float fD3 = d();
        gq gqVar = new gq(this, (byte) 16);
        i();
        rr5.Y(this.a, null, null, new bj6(this, gqVar, fD3, li8Var, fA, null), 3);
    }

    public final void h() {
        yi8 yi8Var = this.w;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.w = rr5.Y(this.a, null, null, new dj6(this, ek1Var, (byte) 3), 3);
    }

    public final void i() {
        yi8 yi8Var = this.x;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        yi8 yi8Var2 = this.w;
        if (yi8Var2 != null) {
            yi8Var2.j(null);
        }
        z43.a.setValue(Boolean.TRUE);
        float fFloatValue = ((Number) this.b.e()).floatValue();
        if (fFloatValue <= 0.002f || fFloatValue >= 0.999f) {
            e();
        }
    }
}
