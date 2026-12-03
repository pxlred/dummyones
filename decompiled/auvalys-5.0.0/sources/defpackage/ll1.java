package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ll1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ b69 Y;

    public /* synthetic */ ll1(b69 b69Var, byte b) {
        this.X = b;
        this.Y = b69Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0122  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        qc7 qc7Var;
        x64 x64VarC;
        char c;
        long j;
        float fIntBitsToFloat;
        x64 x64VarC2;
        x64 x64VarC3;
        x64 x64VarC4;
        x64 x64VarC5;
        byte b = this.X;
        b69 b69Var = this.Y;
        switch (b) {
            case 0:
                return new ca(b69Var, (byte) 7);
            case 1:
                b69Var.s();
                return dj9.a;
            default:
                x64 x64Var = (x64) obj;
                rc4 rc4Var = b69Var.d;
                if (rc4Var == null) {
                    qc7Var = qc7.e;
                } else {
                    if (rc4Var.p) {
                        rc4Var = null;
                    }
                    if (rc4Var != null) {
                        gy5 gy5Var = b69Var.b;
                        long j2 = b69Var.l().b;
                        int i = q79.c;
                        int iN = gy5Var.n((int) (j2 >> 32));
                        int iN2 = b69Var.b.n((int) (b69Var.l().b & 4294967295L));
                        rc4 rc4Var2 = b69Var.d;
                        long jM0 = 0;
                        long jM02 = (rc4Var2 == null || (x64VarC5 = rc4Var2.c()) == null) ? 0L : x64VarC5.m0(b69Var.j(true));
                        rc4 rc4Var3 = b69Var.d;
                        if (rc4Var3 != null && (x64VarC4 = rc4Var3.c()) != null) {
                            jM0 = x64VarC4.m0(b69Var.j(false));
                        }
                        rc4 rc4Var4 = b69Var.d;
                        float fIntBitsToFloat2 = 0.0f;
                        if (rc4Var4 == null || (x64VarC3 = rc4Var4.c()) == null) {
                            c = ' ';
                            j = jM0;
                            fIntBitsToFloat = 0.0f;
                        } else {
                            c = ' ';
                            j = jM0;
                            fIntBitsToFloat = Float.intBitsToFloat((int) (x64VarC3.m0((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(rc4Var.d() != null ? r15.a.c(iN).b : 0.0f) & 4294967295L)) & 4294967295L));
                        }
                        rc4 rc4Var5 = b69Var.d;
                        if (rc4Var5 != null && (x64VarC2 = rc4Var5.c()) != null) {
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (x64VarC2.m0((Float.floatToRawIntBits(0.0f) << c) | (Float.floatToRawIntBits(rc4Var.d() != null ? r6.a.c(iN2).b : 0.0f) & 4294967295L)) & 4294967295L));
                        }
                        int i2 = (int) (jM02 >> c);
                        int i3 = (int) (j >> c);
                        qc7Var = new qc7(Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), (((r02) rc4Var.a.d).a() * 25.0f) + Math.max(Float.intBitsToFloat((int) (jM02 & 4294967295L)), Float.intBitsToFloat((int) (j & 4294967295L))));
                    }
                }
                rc4 rc4Var6 = b69Var.d;
                if (rc4Var6 == null || (x64VarC = rc4Var6.c()) == null) {
                    return null;
                }
                return dt1.p0(qc7Var, x64VarC, x64Var);
        }
    }
}
