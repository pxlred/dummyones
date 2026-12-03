package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fp9 extends kl5 implements m92 {
    public he9 s0;
    public vf2 t0;
    public zj2 u0;
    public p28 v0;

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        long jFloatToRawIntBits;
        r74Var.d();
        he9 he9Var = this.s0;
        gs7 gs7Var = new gs7(this, (byte) 28);
        p28 p28Var = this.v0;
        ge9 ge9VarA = he9Var.a(gs7Var, p28Var.b() ? new p81(p28Var.e) : null, null, new kk(this, (byte) 13));
        p28 p28Var2 = this.v0;
        long j = ((p81) ge9VarA.getValue()).a;
        lu1 lu1Var = p28Var2.c;
        g84 g84Var = p28Var2.v;
        p28Var2.m = j;
        boolean z = p28Var2.c() && lu1Var.n();
        hr5 hr5Var = hr5.Z;
        if (z && p28Var2.a() == hr5Var && ((um) g84Var.getValue()).f()) {
            j = ((p81) ((um) g84Var.getValue()).e()).a;
        } else if (z && (p28Var2.a() == hr5Var || p28Var2.a() == hr5.h0)) {
            j = ((p81) ((e86) lu1Var.l0).getValue()).a;
        }
        long j2 = j;
        if (p28Var2.c()) {
            p28Var2.e = j2;
        }
        if (p81.d(j2) == 0.0f) {
            return;
        }
        dp9 dp9Var = this.t0.a.e;
        if (dp9Var == null) {
            dp9Var = this.u0.a.e;
        }
        if (dp9Var == null || !dp9Var.d) {
            n92.I0(r74Var, j2, 0L, 0L, 0.0f, null, 0, 126);
            return;
        }
        yv5 yv5VarZ0 = eh9.z0(this);
        x64 x64VarA0 = yv5VarZ0.a0();
        if (x64VarA0 != null) {
            long j3 = ((yv5) x64VarA0).Z;
            jFloatToRawIntBits = (Float.floatToRawIntBits((int) (j3 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j3 & 4294967295L)) & 4294967295L);
        } else {
            jFloatToRawIntBits = 0;
        }
        x64 x64VarA02 = yv5VarZ0.a0();
        n92.I0(r74Var, j2, (x64VarA02 != null ? ((yv5) x64VarA02).i0(yv5VarZ0, 0L) : 0L) ^ (-9223372034707292160L), jFloatToRawIntBits, 0.0f, null, 0, 120);
    }
}
