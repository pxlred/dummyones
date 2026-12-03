package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r19 implements x13 {
    public final /* synthetic */ qz8 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ wp7 Z;

    public r19(qz8 qz8Var, boolean z, wp7 wp7Var) {
        this.X = qz8Var;
        this.Y = z;
        this.Z = wp7Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        oe0 oe0Var = (oe0) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        oe0Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            String str = this.X.e;
            gf8.r(oe0Var, str != null ? o42.q0(new e99(str, 0, 0), 226) : null, this.Y, this.Z.b.e(), false, 0.0f, b33Var, iIntValue & 14, 56);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
