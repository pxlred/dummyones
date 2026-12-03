package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class db6 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ c39 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long h0;

    public /* synthetic */ db6(long j, long j2, c39 c39Var) {
        this.Z = j;
        this.h0 = j2;
        this.Y = c39Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        long j = this.h0;
        long j2 = this.Z;
        c39 c39Var = this.Y;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                ej4 ej4VarQ = n69.q(r55.Z(new p81(j2), new p81(j)), 0.0f, 14);
                float fH = c39Var.b.h() * Float.intBitsToFloat((int) (n92Var.b() >> 32));
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
                n92.T0(n92Var, ej4VarQ, 0L, (Float.floatToRawIntBits(fH) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), 0.0f, null, 0, 122);
                break;
            default:
                n92 n92Var2 = (n92) obj;
                Float fValueOf = Float.valueOf(0.0f);
                Float fValueOf2 = Float.valueOf(1.0f);
                n92Var2.getClass();
                float fH2 = c39Var.a.h();
                List listZ = r55.Z(new p81(j2), new p81(j), new p81(-20392646455328768L));
                int i = 0;
                while (i < 3) {
                    float f = i;
                    float fA = yf9.a((float) Math.cos((2.1f * f) + yf9.a(f, 0.35f, 0.9f, fH2)), 0.38f, 0.5f, Float.intBitsToFloat((int) (n92Var2.b() >> 32)));
                    float fA2 = yf9.a((float) Math.sin(r15 * 1.3f), 0.34f, 0.5f, Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L)));
                    float fA3 = yf9.a((float) Math.sin((2.0f * fH2) + f), 0.08f, 0.42f, f68.b(n92Var2.b()));
                    n92.R0(n92Var2, n69.z(new g76[]{new g76(fValueOf, new p81(p81.c(((p81) listZ.get(i)).a, 0.85f))), new g76(fValueOf2, new p81(0L))}, (Float.floatToRawIntBits(fA) << 32) | (Float.floatToRawIntBits(fA2) & 4294967295L), fA3), fA3, (Float.floatToRawIntBits(fA) << 32) | (Float.floatToRawIntBits(fA2) & 4294967295L), 0.0f, 120);
                    i++;
                    fValueOf2 = fValueOf2;
                }
                float fIntBitsToFloat2 = ((fH2 / 3.0f) % 1.0f) * Float.intBitsToFloat((int) (n92Var2.b() >> 32));
                n92.T0(n92Var2, n69.r(new g76[]{new g76(fValueOf, new p81(0L)), new g76(Float.valueOf(0.5f), new p81(p81.c(-4294967296L, 0.1f))), new g76(fValueOf2, new p81(0L))}, fIntBitsToFloat2 - 160.0f, fIntBitsToFloat2 + 160.0f), 0L, 0L, 0.0f, null, 0, 126);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ db6(c39 c39Var, long j, long j2) {
        this.Y = c39Var;
        this.Z = j;
        this.h0 = j2;
    }
}
