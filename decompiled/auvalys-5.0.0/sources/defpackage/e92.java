package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class e92 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ g92 Y;

    public /* synthetic */ e92(g92 g92Var, byte b) {
        this.X = b;
        this.Y = g92Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        g92 g92Var = this.Y;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.r(true);
                z63Var.B0((r08) g92Var.t0.g);
                z63Var.W(1);
                break;
            case 1:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                it0 it0VarZ = n92Var.H0().z();
                float fH = g92Var.C0.h();
                if (fH != 0.0f) {
                    it0VarZ.p(fH, fH);
                }
                g92Var.w0.l(n92Var, new e92(g92Var, (byte) 3));
                if (fH != 0.0f) {
                    float f = -fH;
                    it0VarZ.p(f, f);
                    break;
                }
                break;
            case 2:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                v63 v63Var = g92Var.z0;
                if (v63Var != null) {
                    float fH2 = g92Var.C0.h();
                    int i = (int) fH2;
                    long jIntBitsToFloat = ((((int) Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L))) + r7) & 4294967295L) | ((((int) Float.intBitsToFloat((int) (n92Var2.b() >> 32))) + (i * 2)) << 32);
                    e92 e92Var = g92Var.D0;
                    e92Var.getClass();
                    n92Var2.J(jIntBitsToFloat, new jr2(eh9.A0(g92Var).C0, e92Var, (byte) 26), v63Var);
                    if (fH2 == 0.0f) {
                        j = 0;
                    } else {
                        long j2 = -i;
                        j = (j2 & 4294967295L) | (j2 << 32);
                    }
                    if (!ms3.b(v63Var.t, j)) {
                        v63Var.t = j;
                        v63Var.a.N(v63Var.u, (int) (j >> 32), (int) (j & 4294967295L));
                    }
                    a52.y(n92Var2, v63Var);
                    break;
                }
                break;
            default:
                n92 n92Var3 = (n92) obj;
                n92Var3.getClass();
                g92Var.s0.b(n92Var3, g92Var.y0, (x64) g92Var.B0.getValue(), g92Var.v0);
                break;
        }
        return dj9Var;
    }
}
