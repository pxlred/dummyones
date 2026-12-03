package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class s32 extends vy8 {
    public int Z;

    public s32(int i) {
        super(0L, false);
        this.Z = i;
    }

    public abstract ek1 c();

    public Throwable d(Object obj) {
        hd1 hd1Var = obj instanceof hd1 ? (hd1) obj : null;
        if (hd1Var != null) {
            return hd1Var.a;
        }
        return null;
    }

    public final void g(Throwable th) {
        tt3.C0(c().z(), new mm1("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ek1 ek1VarC = c();
            ek1VarC.getClass();
            q32 q32Var = (q32) ek1VarC;
            fk1 fk1Var = q32Var.i0;
            Object obj = q32Var.k0;
            zl1 zl1VarZ = fk1Var.z();
            Object objO0 = r55.o0(zl1VarZ, obj);
            t14 t14Var = null;
            yi9 yi9VarR0 = objO0 != r55.r ? dt1.r0(fk1Var, zl1VarZ, objO0) : null;
            try {
                zl1 zl1VarZ2 = fk1Var.z();
                Object objH = h();
                Throwable thD = d(objH);
                if (thD == null) {
                    int i = this.Z;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        t14Var = (t14) zl1VarZ2.k0(u02.t0);
                    }
                }
                if (t14Var != null && !t14Var.d()) {
                    CancellationException cancellationExceptionB = t14Var.B();
                    b(cancellationExceptionB);
                    fk1Var.u(x32.i(cancellationExceptionB));
                } else if (thD != null) {
                    fk1Var.u(new tg7(thD));
                } else {
                    fk1Var.u(f(objH));
                }
                if (yi9VarR0 == null || yi9VarR0.u0()) {
                    r55.g0(zl1VarZ, objO0);
                }
            } catch (Throwable th) {
                if (yi9VarR0 == null || yi9VarR0.u0()) {
                    r55.g0(zl1VarZ, objO0);
                }
                throw th;
            }
        } catch (p32 e) {
            tt3.C0(c().z(), e.X);
        } catch (Throwable th2) {
            g(th2);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object f(Object obj) {
        return obj;
    }
}
