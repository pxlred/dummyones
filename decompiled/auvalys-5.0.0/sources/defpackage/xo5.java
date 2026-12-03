package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xo5 extends df1 {
    public final tq5 b;
    public final ArrayList c;
    public final tq5 d;
    public final dp5 e;

    public xo5() {
        super((byte) 2);
        this.b = q42.q();
        this.c = new ArrayList();
        this.d = new tq5();
        gk5 gk5Var = new gk5(this, (byte) 2);
        g98.b(g98.a);
        synchronized (g98.c) {
            g98.h = i81.a1(gk5Var, g98.h);
        }
        this.e = new dp5(gk5Var, (byte) 5);
    }

    @Override // defpackage.df1
    public final void c(ex7 ex7Var) {
        this.c.add(new vo5(ex7Var));
    }

    @Override // defpackage.df1
    public final void d() {
        synchronized (this.a) {
            try {
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    wo5 wo5Var = (wo5) arrayList.get(i);
                    if (wo5Var instanceof uo5) {
                        q42.j(this.b, ((uo5) wo5Var).a, ((uo5) wo5Var).b);
                    } else {
                        if (!(wo5Var instanceof vo5)) {
                            throw new id1();
                        }
                        q42.U(this.b, ((vo5) wo5Var).a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.clear();
    }

    @Override // defpackage.df1
    public final void e() {
        this.e.b();
        this.c.clear();
        this.d.a();
        synchronized (this.a) {
            this.b.a();
        }
    }

    @Override // defpackage.df1
    public final h13 q(ex7 ex7Var) {
        tq5 tq5Var = this.d;
        h13 ac4Var = (h13) tq5Var.g(ex7Var);
        if (ac4Var == null) {
            ac4Var = new ac4(this, ex7Var, (byte) 16);
            int iF = tq5Var.f(ex7Var);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = tq5Var.c;
            Object obj = objArr[iF];
            tq5Var.b[iF] = ex7Var;
            objArr[iF] = ac4Var;
        }
        return ac4Var;
    }

    @Override // defpackage.df1
    public final void r(rv0 rv0Var) {
        this.d.k(rv0Var);
        c(rv0Var);
        d();
    }
}
