package defpackage;

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pi9 implements ps {
    public final Object X;
    public final ArrayList Y = new ArrayList();
    public Object Z;

    public pi9(p74 p74Var) {
        this.X = p74Var;
        this.Z = p74Var;
    }

    @Override // defpackage.ps
    public final void a(int i, Object obj) {
        ((p74) this.Z).B(i, (p74) obj);
    }

    public final void b() {
        this.Y.clear();
        this.Z = this.X;
        ((p74) this.X).Q();
    }

    @Override // defpackage.ps
    public final void d(Object obj) {
        this.Y.add(this.Z);
        this.Z = obj;
    }

    @Override // defpackage.ps
    public final void e() {
        sc7 rectManager;
        mf autofillManager;
        sc7 rectManager2;
        p74 p74Var = (p74) this.Z;
        go0 go0Var = p74Var.J0;
        if (!p74Var.H()) {
            gq3.a("onReuse is only expected on attached node");
        }
        du9 du9Var = p74Var.s0;
        if (du9Var != null) {
            View view = du9Var.i0;
            if (view.getParent() != du9Var) {
                du9Var.addView(view);
            } else {
                du9Var.m0.a();
            }
        }
        c84 c84Var = p74Var.L0;
        if (c84Var != null) {
            c84Var.i(false);
        }
        p74Var.x0 = false;
        if (p74Var.U0) {
            p74Var.U0 = false;
        } else {
            kl5 kl5Var = (wx8) go0Var.f;
            for (kl5 kl5Var2 = kl5Var; kl5Var2 != null; kl5Var2 = kl5Var2.i0) {
                if (kl5Var2.r0) {
                    kl5Var2.m1();
                }
            }
            for (kl5 kl5Var3 = kl5Var; kl5Var3 != null; kl5Var3 = kl5Var3.i0) {
                if (kl5Var3.r0) {
                    kl5Var3.o1();
                }
            }
            while (kl5Var != null) {
                if (kl5Var.r0) {
                    kl5Var.i1();
                }
                kl5Var = kl5Var.i0;
            }
        }
        int i = p74Var.Y;
        p46 p46Var = p74Var.r0;
        if (p46Var != null && (rectManager2 = ((rg) p46Var).getRectManager()) != null) {
            rectManager2.h(p74Var);
        }
        p74Var.Y = nw7.a.addAndGet(1);
        p46 p46Var2 = p74Var.r0;
        if (p46Var2 != null) {
            rg rgVar = (rg) p46Var2;
            rgVar.getLayoutNodes().g(i);
            rgVar.getLayoutNodes().i(p74Var.Y, p74Var);
        }
        for (kl5 kl5Var4 = (kl5) go0Var.g; kl5Var4 != null; kl5Var4 = kl5Var4.j0) {
            kl5Var4.h1();
        }
        go0Var.j();
        if (go0Var.g(8)) {
            p74Var.F();
        }
        p74.X(p74Var);
        p46 p46Var3 = p74Var.r0;
        if (p46Var3 != null && (autofillManager = ((rg) p46Var3).getAutofillManager()) != null) {
            rg rgVar2 = autofillManager.Z;
            ya4 ya4Var = autofillManager.X;
            zp5 zp5Var = autofillManager.l0;
            if (zp5Var.f(i)) {
                ya4Var.M(rgVar2, i, false);
            }
            lw7 lw7VarW = p74Var.w();
            if (lw7VarW != null && lw7VarW.X.b(tw7.r)) {
                zp5Var.a(p74Var.Y);
                ya4Var.M(rgVar2, p74Var.Y, true);
            }
        }
        p46 p46Var4 = p74Var.r0;
        if (p46Var4 == null || (rectManager = ((rg) p46Var4).getRectManager()) == null) {
            return;
        }
        rectManager.g(p74Var);
    }

    @Override // defpackage.ps
    public final void f(int i, int i2, int i3) {
        ((p74) this.Z).M(i, i2, i3);
    }

    @Override // defpackage.ps
    public final void g(int i, int i2) {
        ((p74) this.Z).R(i, i2);
    }

    @Override // defpackage.ps
    public final void i() {
        this.Z = n62.Q(this.Y);
    }

    @Override // defpackage.ps
    public final void j(int i, Object obj) {
    }

    @Override // defpackage.ps
    public final void l() {
        p46 p46Var = ((p74) this.X).r0;
        if (p46Var != null) {
            ((rg) p46Var).u();
        }
    }

    @Override // defpackage.ps
    public final Object m() {
        return this.Z;
    }
}
