package defpackage;

import android.content.Context;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r77 implements rk3 {
    public int X;
    public boolean Y;
    public final Object Z;
    public final Object h0;
    public final Object i0;
    public Object j0;
    public final Object k0;

    public r77(rk3 rk3Var) {
        this.Z = new Object();
        this.X = 0;
        this.Y = false;
        this.k0 = new gj3(this, (byte) 1);
        this.h0 = rk3Var;
        this.i0 = rk3Var.getSurface();
    }

    public static r77 e(r77 r77Var, int i, yk3 yk3Var, e68 e68Var, int i2) {
        if ((i2 & 1) != 0) {
            i = r77Var.X;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            yk3Var = (yk3) r77Var.h0;
        }
        yk3 yk3Var2 = yk3Var;
        if ((i2 & 4) != 0) {
            e68Var = (e68) r77Var.j0;
        }
        return new r77((yk3) r77Var.Z, (List) r77Var.i0, i3, yk3Var2, e68Var, (u02) r77Var.k0, r77Var.Y);
    }

    @Override // defpackage.rk3
    public int a() {
        int iA;
        synchronized (this.Z) {
            iA = ((rk3) this.h0).a();
        }
        return iA;
    }

    @Override // defpackage.rk3
    public int b() {
        int iB;
        synchronized (this.Z) {
            iB = ((rk3) this.h0).b();
        }
        return iB;
    }

    @Override // defpackage.rk3
    public nk3 c() {
        hj3 hj3Var;
        synchronized (this.Z) {
            nk3 nk3VarC = ((rk3) this.h0).c();
            if (nk3VarC != null) {
                this.X++;
                hj3Var = new hj3(nk3VarC);
                hj3Var.d((gj3) this.k0);
            } else {
                hj3Var = null;
            }
        }
        return hj3Var;
    }

    @Override // defpackage.rk3
    public void close() {
        synchronized (this.Z) {
            try {
                Surface surface = (Surface) this.i0;
                if (surface != null) {
                    surface.release();
                }
                ((rk3) this.h0).close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(yk3 yk3Var, bt3 bt3Var) {
        Context context = yk3Var.a;
        yk3 yk3Var2 = (yk3) this.Z;
        if (context != yk3Var2.a) {
            k91.e("Interceptor '", bt3Var, "' cannot modify the request's context.");
            return;
        }
        if (yk3Var.b == cx5.a) {
            k91.e("Interceptor '", bt3Var, "' cannot set the request's data to null.");
        } else if (yk3Var.c != yk3Var2.c) {
            k91.e("Interceptor '", bt3Var, "' cannot modify the request's target.");
        } else {
            if (yk3Var.o == yk3Var2.o) {
                return;
            }
            k91.e("Interceptor '", bt3Var, "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.");
        }
    }

    @Override // defpackage.rk3
    public int f() {
        int iF;
        synchronized (this.Z) {
            iF = ((rk3) this.h0).f();
        }
        return iF;
    }

    @Override // defpackage.rk3
    public void g() {
        synchronized (this.Z) {
            ((rk3) this.h0).g();
        }
    }

    @Override // defpackage.rk3
    public Surface getSurface() {
        Surface surface;
        synchronized (this.Z) {
            surface = ((rk3) this.h0).getSurface();
        }
        return surface;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(fk1 fk1Var) {
        q77 q77Var;
        bt3 bt3Var;
        int i = this.X;
        if (fk1Var instanceof q77) {
            q77Var = (q77) fk1Var;
            int i2 = q77Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q77Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                q77Var = new q77(this, fk1Var);
            }
        }
        Object obj = q77Var.i0;
        int i3 = q77Var.k0;
        if (i3 == 0) {
            x32.R(obj);
            bt3 bt3Var2 = (bt3) ((List) this.i0).get(i);
            r77 r77VarE = e(this, i + 1, null, null, 6);
            q77Var.h0 = bt3Var2;
            q77Var.k0 = 1;
            Object objA = bt3Var2.a(r77VarE, q77Var);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
            bt3Var = bt3Var2;
            obj = objA;
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bt3Var = q77Var.h0;
            x32.R(obj);
        }
        cl3 cl3Var = (cl3) obj;
        d(cl3Var.b(), bt3Var);
        return cl3Var;
    }

    public void i() {
        synchronized (this.Z) {
            try {
                this.Y = true;
                ((rk3) this.h0).g();
                if (this.X == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rk3
    public void p(qk3 qk3Var, Executor executor) {
        synchronized (this.Z) {
            ((rk3) this.h0).p(new nv5(this, qk3Var, (byte) 3), executor);
        }
    }

    @Override // defpackage.rk3
    public int q() {
        int iQ;
        synchronized (this.Z) {
            iQ = ((rk3) this.h0).q();
        }
        return iQ;
    }

    @Override // defpackage.rk3
    public nk3 r() {
        hj3 hj3Var;
        synchronized (this.Z) {
            nk3 nk3VarR = ((rk3) this.h0).r();
            if (nk3VarR != null) {
                this.X++;
                hj3Var = new hj3(nk3VarR);
                hj3Var.d((gj3) this.k0);
            } else {
                hj3Var = null;
            }
        }
        return hj3Var;
    }

    public r77(yk3 yk3Var, List list, int i, yk3 yk3Var2, e68 e68Var, u02 u02Var, boolean z) {
        this.Z = yk3Var;
        this.i0 = list;
        this.X = i;
        this.h0 = yk3Var2;
        this.j0 = e68Var;
        this.k0 = u02Var;
        this.Y = z;
    }
}
