package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ch6 implements et9 {
    public final /* synthetic */ hh6 b;

    public ch6(hh6 hh6Var) {
        this.b = hh6Var;
    }

    @Override // defpackage.et9
    public final void a(it9 it9Var) {
        Iterator it = this.b.h.iterator();
        while (it.hasNext()) {
            eh6 eh6Var = (eh6) it.next();
            eh6Var.i.execute(new vl5(eh6Var.h, it9Var, (byte) 5));
        }
    }

    @Override // defpackage.et9
    public final void b() {
        Iterator it = this.b.h.iterator();
        while (it.hasNext()) {
            eh6 eh6Var = (eh6) it.next();
            eh6Var.i.execute(new dh6(eh6Var.h, (byte) 2));
        }
    }

    @Override // defpackage.et9
    public final void c() {
        Iterator it = this.b.h.iterator();
        while (it.hasNext()) {
            eh6 eh6Var = (eh6) it.next();
            eh6Var.i.execute(new dh6(eh6Var.h, (byte) 1));
        }
    }

    @Override // defpackage.et9
    public final void d(gt9 gt9Var) {
        Iterator it = this.b.h.iterator();
        while (it.hasNext()) {
            eh6 eh6Var = (eh6) it.next();
            vq9 vq9VarA = vq9.a(-9223372036854775807L, gt9Var);
            eh6Var.i.execute(new g0((Object) eh6Var, (Object) eh6Var.h, (Object) vq9VarA, (byte) 26));
        }
    }
}
