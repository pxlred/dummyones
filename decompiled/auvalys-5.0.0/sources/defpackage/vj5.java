package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vj5 {
    public final y64 a;
    public final b89 b;
    public final v02 c;
    public final zv2 d;
    public final b89 e;
    public float f = Float.NaN;
    public float g = Float.NaN;

    public vj5(y64 y64Var, b89 b89Var, v02 v02Var, zv2 zv2Var) {
        this.a = y64Var;
        this.b = b89Var;
        this.c = v02Var;
        this.d = zv2Var;
        this.e = ut8.p(b89Var, y64Var);
    }

    public final long a(int i, long j) {
        int i2;
        float f = this.g;
        float f2 = this.f;
        int i3 = 1;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = wj5.a;
            b89 b89Var = this.e;
            ge2 ge2Var = ge2.X;
            zv2 zv2Var = this.d;
            v02 v02Var = this.c;
            nj njVar = new nj(new rj(str, b89Var, ge2Var, ge2Var, zv2Var, v02Var, false), 1, 1, ri1.b(0, 0, 0, 0, 15));
            i3 = 1;
            float f3 = new nj(new rj(wj5.b, b89Var, ge2Var, ge2Var, this.d, v02Var, true), 2, 1, ri1.b(0, 0, 0, 0, 15)).f;
            float f4 = njVar.f;
            float f5 = f3 - f4;
            this.g = f4;
            this.f = f5;
            f2 = f5;
            f = f4;
        }
        if (i != i3) {
            int iRound = Math.round((f2 * (i - 1)) + f);
            i2 = iRound >= 0 ? iRound : 0;
            int iG = qi1.g(j);
            if (i2 > iG) {
                i2 = iG;
            }
        } else {
            i2 = qi1.i(j);
        }
        return ri1.a(qi1.j(j), qi1.h(j), i2, qi1.g(j));
    }
}
