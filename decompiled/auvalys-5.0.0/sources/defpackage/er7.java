package defpackage;

import android.view.ViewTreeObserver;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class er7 {
    public wq7 a;
    public i46 b;
    public tr2 c;
    public q26 d;
    public boolean e;
    public ju5 f;
    public final vq7 g;
    public final tq7 h;
    public boolean i;
    public byte j = 1;
    public kq7 k = r55.q;
    public final cr7 l = new cr7(this);
    public final nn5 m = new nn5(this);

    public er7(wq7 wq7Var, i46 i46Var, tr2 tr2Var, q26 q26Var, boolean z, ju5 ju5Var, vq7 vq7Var, tq7 tq7Var) {
        this.a = wq7Var;
        this.b = i46Var;
        this.c = tr2Var;
        this.d = q26Var;
        this.e = z;
        this.f = ju5Var;
        this.g = vq7Var;
        this.h = tq7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, fk1 fk1Var) {
        zq7 zq7Var;
        er7 er7Var;
        Throwable th;
        zc7 zc7Var;
        if (fk1Var instanceof zq7) {
            zq7Var = (zq7) fk1Var;
            int i = zq7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zq7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                zq7Var = new zq7(this, fk1Var);
            }
        }
        Object obj = zq7Var.i0;
        int i2 = zq7Var.k0;
        if (i2 != 0) {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zc7Var = zq7Var.h0;
            try {
                x32.R(obj);
                er7Var = this;
                er7Var.i = false;
                return new gp9(zc7Var.X);
            } catch (Throwable th2) {
                th = th2;
                er7Var = this;
                er7Var.i = false;
                throw th;
            }
        }
        x32.R(obj);
        zc7 zc7Var2 = new zc7();
        zc7Var2.X = j;
        this.i = true;
        try {
            fr5 fr5Var = fr5.X;
            er7Var = this;
            try {
                br7 br7Var = new br7(er7Var, zc7Var2, j, null);
                zq7Var.h0 = zc7Var2;
                zq7Var.k0 = 1;
                Object objG = er7Var.g(fr5Var, br7Var, zq7Var);
                jm1 jm1Var = jm1.X;
                if (objG == jm1Var) {
                    return jm1Var;
                }
                zc7Var = zc7Var2;
                er7Var.i = false;
                return new gp9(zc7Var.X);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                er7Var.i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            er7Var = this;
        }
    }

    public final boolean b() {
        i46 i46Var;
        return this.a.d() || this.a.b() || ((i46Var = this.b) != null && i46Var.d());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j, boolean z, vt8 vt8Var) {
        dj9 dj9Var = dj9.a;
        if (z) {
            tr2 tr2Var = this.c;
            i3 i3Var = k3.a;
            if (!(tr2Var instanceof cw1)) {
                long jA = gp9.a(j, 0.0f, 0.0f, this.d == q26.Y ? 1 : 2);
                dr7 dr7Var = new dr7(this, null);
                i46 i46Var = this.b;
                jm1 jm1Var = jm1.X;
                if (i46Var == null || !b()) {
                    dr7 dr7Var2 = new dr7(this, vt8Var);
                    dr7Var2.k0 = jA;
                    Object objQ = dr7Var2.q(dj9Var);
                    if (objQ == jm1Var) {
                        return objQ;
                    }
                } else {
                    Object objB = i46Var.b(jA, dr7Var, vt8Var);
                    if (objB == jm1Var) {
                        return objB;
                    }
                }
            }
        }
        return dj9Var;
    }

    public final long d(kq7 kq7Var, long j, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        nu5 nu5Var = this.f.a;
        nu5 nu5VarS1 = nu5Var != null ? nu5Var.s1() : null;
        long jE0 = nu5VarS1 != null ? nu5VarS1.e0(i, j) : 0L;
        long jE = dy5.e(j, jE0);
        long jF = f(i(kq7Var.a(h(f(this.d == q26.Y ? dy5.a(jE, 0.0f, 1) : dy5.a(jE, 0.0f, 2))))));
        vq7 vq7Var = this.g;
        if (vq7Var.r0) {
            ViewTreeObserver viewTreeObserver = ((rg) eh9.B0(vq7Var)).getViewTreeObserver();
            try {
                Method declaredMethod = rg.S1;
                if (declaredMethod == null) {
                    declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    rg.S1 = declaredMethod;
                }
                declaredMethod.invoke(viewTreeObserver, null);
            } catch (Exception unused) {
            }
        }
        long jE2 = dy5.e(jE, jF);
        nu5 nu5Var2 = this.f.a;
        nu5 nu5VarS12 = nu5Var2 != null ? nu5Var2.s1() : null;
        return dy5.f(dy5.f(jE0, jF), nu5VarS12 != null ? nu5VarS12.U0(jF, jE2, i) : 0L);
    }

    public final float e(float f) {
        return this.e ? f * (-1.0f) : f;
    }

    public final long f(long j) {
        return this.e ? dy5.g(j, -1.0f) : j;
    }

    public final Object g(fr5 fr5Var, v13 v13Var, fk1 fk1Var) {
        Object objC = this.a.c(fr5Var, new ys5((Object) this, (Object) v13Var, (ek1) null, (byte) 23), fk1Var);
        return objC == jm1.X ? objC : dj9.a;
    }

    public final float h(long j) {
        return Float.intBitsToFloat((int) (this.d == q26.Y ? j >> 32 : j & 4294967295L));
    }

    public final long i(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        if (this.d == q26.Y) {
            return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        }
        return (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }
}
