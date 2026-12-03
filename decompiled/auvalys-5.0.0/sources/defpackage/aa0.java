package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class aa0 implements g43 {
    public final h89 a;
    public e43 b = new n69(25);
    public f43 c = new n69(26);
    public d43 d = new qi0((byte) 14);
    public Executor e = z22.X;
    public int f = -1;
    public int g = -1;

    public aa0(boolean z, int i) {
        this.a = new h89(z, i);
    }

    @Override // defpackage.g43
    public void a() {
        try {
            this.a.b();
        } catch (k43 e) {
            throw new vq9(e);
        }
    }

    @Override // defpackage.g43
    public void b() {
        this.c.e();
    }

    @Override // defpackage.g43
    public final void c(eq eqVar) {
        this.c = eqVar;
    }

    @Override // defpackage.g43
    public void d(z33 z33Var, h43 h43Var, long j) {
        try {
            int i = this.f;
            int i2 = h43Var.c;
            int i3 = h43Var.d;
            h89 h89Var = this.a;
            if (i != i2 || this.g != i3 || !((j14) h89Var.e()).hasNext()) {
                int i4 = h43Var.c;
                this.f = i4;
                this.g = i3;
                d68 d68VarF = f(i4, i3);
                h89Var.c(z33Var, d68VarF.a, d68VarF.b);
            }
            h43 h43VarF = h89Var.f();
            k75.L(h43VarF.b, h43VarF.c, h43VarF.d);
            if (j()) {
                k75.v();
            }
            i(h43Var.a, j);
            this.b.l(h43Var);
            this.c.k(h43VarF, j);
        } catch (k43 e) {
            e = e;
            this.e.execute(new z90(this, e, (byte) 0));
        } catch (vq9 e2) {
            e = e2;
            this.e.execute(new z90(this, e, (byte) 0));
        }
    }

    @Override // defpackage.g43
    public void e(h43 h43Var) {
        h89 h89Var = this.a;
        ArrayDeque arrayDeque = h89Var.b;
        if (arrayDeque.contains(h43Var)) {
            w02.L(arrayDeque.contains(h43Var));
            arrayDeque.remove(h43Var);
            h89Var.a.add(h43Var);
            this.b.j();
        }
    }

    public d68 f(int i, int i2) {
        return new d68(i, i2);
    }

    @Override // defpackage.g43
    public void flush() {
        h89 h89Var = this.a;
        ArrayDeque arrayDeque = h89Var.a;
        ArrayDeque arrayDeque2 = h89Var.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.y();
        for (int i = 0; i < h89Var.c; i++) {
            this.b.j();
        }
    }

    @Override // defpackage.g43
    public final void g(Executor executor, bz1 bz1Var) {
        this.e = executor;
        this.d = bz1Var;
    }

    @Override // defpackage.g43
    public final void h(e43 e43Var) {
        this.b = e43Var;
        for (int i = 0; i < this.a.d(); i++) {
            e43Var.j();
        }
    }

    public abstract void i(int i, long j);

    public boolean j() {
        return true;
    }
}
