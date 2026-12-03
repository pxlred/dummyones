package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ee1 implements y13 {
    public static final ee1 X = new ee1();

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        long j = ((p81) obj2).a;
        lf1 lf1Var = (lf1) obj3;
        int iIntValue = ((Number) obj4).intValue();
        ((th6) obj).getClass();
        if ((iIntValue & 48) == 0) {
            iIntValue |= ((b33) lf1Var).f(j) ? 32 : 16;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 145) != 144)) {
            s55.h(j, b33Var, (iIntValue >> 3) & 14);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
