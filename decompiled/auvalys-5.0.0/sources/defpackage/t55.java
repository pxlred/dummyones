package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t55 implements vo6 {
    public final vj1 a;
    public us3 b;
    public y64 c;
    public us3 d;
    public ms3 e;

    public t55(vj1 vj1Var) {
        this.a = vj1Var;
    }

    @Override // defpackage.vo6
    public final long a(qs3 qs3Var, long j, y64 y64Var, long j2) {
        ms3 ms3Var = this.e;
        if (ms3Var != null) {
            us3 us3Var = this.b;
            if ((us3Var == null ? false : us3.a(us3Var.a, j)) && this.c == y64Var) {
                us3 us3Var2 = this.d;
                if (us3Var2 != null ? us3.a(us3Var2.a, j2) : false) {
                    return ms3Var.a;
                }
            }
        }
        long jA = this.a.a(qs3Var, j, y64Var, j2);
        this.b = new us3(j);
        this.c = y64Var;
        this.d = new us3(j2);
        this.e = new ms3(jA);
        return jA;
    }
}
