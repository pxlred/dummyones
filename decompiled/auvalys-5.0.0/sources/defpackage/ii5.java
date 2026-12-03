package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ii5 implements op7 {
    public final q2 a;
    public final hj9 b;
    public final sm2 c;

    public ii5(hj9 hj9Var, sm2 sm2Var, q2 q2Var) {
        this.b = hj9Var;
        sm2Var.getClass();
        this.c = sm2Var;
        this.a = q2Var;
    }

    @Override // defpackage.op7
    public final void a(Object obj, Object obj2) {
        pp7.k(this.b, obj, obj2);
    }

    @Override // defpackage.op7
    public final void b(Object obj) {
        this.b.getClass();
        gj9 gj9Var = ((l33) obj).unknownFields;
        if (gj9Var.e) {
            gj9Var.e = false;
        }
        this.c.getClass();
        um2.s(obj);
        throw null;
    }

    @Override // defpackage.op7
    public final boolean c(Object obj) {
        this.c.getClass();
        um2.s(obj);
        throw null;
    }

    @Override // defpackage.op7
    public final boolean d(l33 l33Var, l33 l33Var2) {
        this.b.getClass();
        return l33Var.unknownFields.equals(l33Var2.unknownFields);
    }

    @Override // defpackage.op7
    public final int e(l33 l33Var) {
        this.b.getClass();
        return l33Var.unknownFields.hashCode();
    }

    @Override // defpackage.op7
    public final void f(Object obj, n85 n85Var) {
        this.c.getClass();
        um2.s(obj);
        throw null;
    }

    @Override // defpackage.op7
    public final int g(l33 l33Var) {
        this.b.getClass();
        gj9 gj9Var = l33Var.unknownFields;
        int i = gj9Var.d;
        if (i != -1) {
            return i;
        }
        int iF = 0;
        for (int i2 = 0; i2 < gj9Var.a; i2++) {
            int i3 = gj9Var.b[i2] >>> 3;
            iF += f71.f(3, (bi0) gj9Var.c[i2]) + f71.i(i3) + f71.h(2) + (f71.h(1) * 2);
        }
        gj9Var.d = iF;
        return iF;
    }

    @Override // defpackage.op7
    public final void h(Object obj, h21 h21Var, qm2 qm2Var) {
        this.b.getClass();
        hj9.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.op7
    public final l33 i() {
        q2 q2Var = this.a;
        return q2Var instanceof l33 ? ((l33) q2Var).i() : ((j33) ((l33) q2Var).c(5)).b();
    }
}
