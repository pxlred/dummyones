package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yo9 {
    public final bs2 a;
    public wo b;
    public wo c;
    public wo d;
    public final float e;

    public yo9(bs2 bs2Var) {
        this.a = bs2Var;
        this.e = bs2Var.d();
    }

    public final wo a(long j, wo woVar, wo woVar2) {
        wo woVarC = this.c;
        if (woVarC == null) {
            woVarC = woVar.c();
            this.c = woVarC;
        }
        int iB = woVarC.b();
        int i = 0;
        while (true) {
            wo woVar3 = this.c;
            if (i >= iB) {
                if (woVar3 != null) {
                    return woVar3;
                }
                tt3.N0("velocityVector");
                throw null;
            }
            if (woVar3 == null) {
                tt3.N0("velocityVector");
                throw null;
            }
            woVar.getClass();
            woVar3.e(this.a.p(j, woVar2.a(i)), i);
            i++;
        }
    }
}
