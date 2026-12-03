package defpackage;

import android.graphics.Rect;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class pz9 {
    public final b0a a;
    public lr3[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public pz9(b0a b0aVar) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = b0aVar;
        c(b0aVar);
    }

    public final void a() {
        lr3[] lr3VarArr = this.b;
        if (lr3VarArr != null) {
            lr3 lr3VarI = lr3VarArr[0];
            lr3 lr3VarI2 = lr3VarArr[1];
            b0a b0aVar = this.a;
            if (lr3VarI2 == null) {
                lr3VarI2 = b0aVar.a.i(2);
            }
            if (lr3VarI == null) {
                lr3VarI = b0aVar.a.i(1);
            }
            h(lr3.a(lr3VarI, lr3VarI2));
            lr3 lr3Var = this.b[jp8.j(16)];
            if (lr3Var != null) {
                g(lr3Var);
            }
            lr3 lr3Var2 = this.b[jp8.j(32)];
            if (lr3Var2 != null) {
                e(lr3Var2);
            }
            lr3 lr3Var3 = this.b[jp8.j(64)];
            if (lr3Var3 != null) {
                i(lr3Var3);
            }
        }
    }

    public abstract b0a b();

    public void c(b0a b0aVar) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listF = b0aVar.a.f(i);
            int iJ = jp8.j(i);
            this.c[iJ] = (Rect[]) listF.toArray(new Rect[listF.size()]);
            if (i != 8) {
                List<Rect> listG = b0aVar.a.g(i);
                this.d[iJ] = (Rect[]) listG.toArray(new Rect[listG.size()]);
            }
        }
    }

    public void d(int i, lr3 lr3Var) {
        if (this.b == null) {
            this.b = new lr3[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[jp8.j(i2)] = lr3Var;
            }
        }
    }

    public abstract void f(lr3 lr3Var);

    public abstract void h(lr3 lr3Var);

    public pz9() {
        this(new b0a((b0a) null));
    }

    public void e(lr3 lr3Var) {
    }

    public void g(lr3 lr3Var) {
    }

    public void i(lr3 lr3Var) {
    }
}
