package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n83 implements vo6 {
    public final qd a;
    public final iy5 b;
    public long c = 0;

    public n83(qd qdVar, iy5 iy5Var) {
        this.a = qdVar;
        this.b = iy5Var;
    }

    @Override // defpackage.vo6
    public final long a(qs3 qs3Var, long j, y64 y64Var, long j2) {
        long jA = this.b.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.c;
        }
        this.c = jA;
        return ms3.d(ms3.d(qs3Var.a(), t32.I(jA)), this.a.a(j2, 0L, y64Var));
    }
}
