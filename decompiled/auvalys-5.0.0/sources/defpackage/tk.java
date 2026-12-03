package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ tk(byte b, Object obj, boolean z, boolean z2) {
        this.X = b;
        this.h0 = obj;
        this.Y = z;
        this.Z = z2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        float fS;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Z;
        boolean z2 = this.Y;
        Object obj2 = this.h0;
        switch (b) {
            case 0:
                ww7 ww7Var = (ww7) obj;
                long jA = ((iy5) obj2).a();
                ww7Var.a(iv7.a, new hv7(z2 ? m83.Y : m83.Z, jA, z ? gv7.X : gv7.Z, (9223372034707292159L & jA) != 9205357640488583168L));
                break;
            case 1:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                long jB = ni0Var.X.b();
                float[] fArr = er2.J;
                break;
            case 2:
                ej6 ej6Var = (ej6) obj2;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                um umVar = ej6Var.b;
                float fA = v62.A((((Number) umVar.e()).floatValue() - 0.04f) / 0.56f, 0.0f, 1.0f);
                if (z2) {
                    float f = fA - 1.0f;
                    fS = (((2.0f * f * f) + (3.0f * f * f * f) + 1.0f) * 0.12f) + 0.88f;
                } else {
                    fS = (k02.S(fA) * 0.06f) + 0.94f;
                }
                z63Var.q(fS);
                z63Var.i(fS);
                if (z) {
                    z63Var.m(ej6Var.c() ? k02.S((v62.A(((Number) umVar.e()).floatValue(), 0.0f, 1.0f) - 0.88f) / 0.12f) : 1.0f);
                    break;
                }
                break;
            default:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                r74Var.d();
                float fD0 = r74Var.D0(400.0f);
                float fFloatValue = ((Number) ((pj8) obj2).getValue()).floatValue() / 800.0f;
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                float fIntBitsToFloat = ((Float.intBitsToFloat((int) (r74Var.X.b() >> 32)) + fD0) * fFloatValue) + (-fD0);
                float fCos = ((float) Math.cos(0.2617993877991494d)) * fD0;
                float fSin = fD0 * ((float) Math.sin(0.2617993877991494d));
                n92.T0(r74Var, n69.t(new g76[]{new g76(Float.valueOf(0.0f), new p81(p81.c(-72057594037927936L, 0.25f))), new g76(Float.valueOf(0.5f), new p81(p81.c(-72057594037927936L, 0.5f))), new g76(Float.valueOf(1.0f), new p81(p81.c(-72057594037927936L, 0.25f)))}, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(fSin) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat + fCos) << 32)), 0L, 0L, 0.0f, null, 6, 62);
                if (z2 && z) {
                    n92.T0(r74Var, n69.F(r55.Z(new p81(-72057594037927936L), new p81(0L)), 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 6, 62);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
