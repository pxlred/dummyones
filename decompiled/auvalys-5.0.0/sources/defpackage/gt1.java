package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gt1 implements g43 {
    public final Context a;
    public final qi0 b;
    public tx1 c;
    public final v81 d;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public e43 e = new zh0((byte) 25);
    public f43 f = new zh0((byte) 26);
    public d43 g = new k91((byte) 3);
    public Executor h = z22.X;

    public gt1(Context context, qi0 qi0Var, v81 v81Var) {
        this.a = context;
        this.b = qi0Var;
        this.d = v81Var;
    }

    @Override // defpackage.g43
    public final void a() throws vq9 {
        tx1 tx1Var = this.c;
        if (tx1Var != null) {
            tx1Var.a();
        }
        try {
            k75.r();
        } catch (k43 e) {
            throw new vq9(e);
        }
    }

    @Override // defpackage.g43
    public final void b() {
        this.f.e();
    }

    @Override // defpackage.g43
    public final void c(eq eqVar) {
        this.f = eqVar;
    }

    @Override // defpackage.g43
    public final void d(z33 z33Var, h43 h43Var, long j) {
        try {
            f(h43Var.c, h43Var.d);
            this.c.getClass();
            throw null;
        } catch (k43 | vq9 e) {
            this.h.execute(new um0(this, e, j, (byte) 1));
        }
    }

    @Override // defpackage.g43
    public final void e(h43 h43Var) {
        this.e.l(h43Var);
        this.e.j();
    }

    public final void f(int i, int i2) {
        if (this.i == null) {
            this.i = k75.S();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            dt1.J(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            av6 av6VarF = av6.f(this.j, this.k, 0);
            int iB = yl3.b(4, 1);
            if (iB > 4) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
            }
            objArrCopyOf[0] = av6VarF;
            jd7 jd7VarI = fm3.i(1, objArrCopyOf);
            jd7 jd7Var = jd7.i0;
            v81 v81Var = this.d;
            this.c = tx1.k(this.a, jd7VarI, jd7Var, v81Var, v81Var.c == 1 ? 2 : 0);
        }
    }

    @Override // defpackage.g43
    public final void flush() {
        tx1 tx1Var = this.c;
        if (tx1Var != null) {
            tx1Var.flush();
        }
        this.e.y();
        this.e.j();
    }

    @Override // defpackage.g43
    public final void g(Executor executor, bz1 bz1Var) {
        this.g = bz1Var;
        this.h = executor;
    }

    @Override // defpackage.g43
    public final void h(e43 e43Var) {
        this.e = e43Var;
        e43Var.j();
    }
}
