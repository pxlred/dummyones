package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ia4 {
    public final nn7 a;
    public final ay3 b;
    public final tq5 c;

    public ia4(nn7 nn7Var, ay3 ay3Var) {
        this.a = nn7Var;
        this.b = ay3Var;
        long[] jArr = jp7.a;
        this.c = new tq5();
    }

    public final v13 a(Object obj, Object obj2, int i) {
        tq5 tq5Var = this.c;
        ha4 ha4Var = (ha4) tq5Var.g(obj);
        byte b = 20;
        if (ha4Var != null && ha4Var.c == i && tt3.o0(ha4Var.b, obj2)) {
            ce1 ce1Var = ha4Var.d;
            if (ce1Var != null) {
                return ce1Var;
            }
            ce1 ce1Var2 = new ce1(818252804, true, new cy1(ha4Var.e, ha4Var, b));
            ha4Var.d = ce1Var2;
            return ce1Var2;
        }
        ha4 ha4Var2 = new ha4(this, i, obj, obj2);
        tq5Var.m(obj, ha4Var2);
        ce1 ce1Var3 = ha4Var2.d;
        if (ce1Var3 != null) {
            return ce1Var3;
        }
        ce1 ce1Var4 = new ce1(818252804, true, new cy1(this, ha4Var2, b));
        ha4Var2.d = ce1Var4;
        return ce1Var4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        ha4 ha4Var = (ha4) this.c.g(obj);
        if (ha4Var != null) {
            return ha4Var.b;
        }
        ja4 ja4Var = (ja4) this.b.a();
        int iE = ja4Var.e(obj);
        if (iE != -1) {
            return ja4Var.d(iE);
        }
        return null;
    }
}
