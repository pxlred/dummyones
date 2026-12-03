package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class yb4 {
    public static final qb4 a = new qb4(null, 0, false, 0.0f, new l94((byte) 1), 0.0f, false, r55.h(de2.X), w02.g(), ri1.b(0, 0, 0, 0, 15), 0, ge2.X, 0, 0, 0, false, q26.X, 0, 0);

    public static final wb4 a(final int i, int i2, lf1 lf1Var) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        ya4 ya4Var = wb4.y;
        boolean zE = ((b33) lf1Var).e(i) | ((b33) lf1Var).e(0);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (zE || objP == kf1.a) {
            objP = new f13() { // from class: xb4
                @Override // defpackage.f13
                public final Object a() {
                    return new wb4(i, 0);
                }
            };
            b33Var.k0(objP);
        }
        return (wb4) f72.V(objArr, ya4Var, (f13) objP, b33Var, 0);
    }
}
