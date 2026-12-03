package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o82 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ o82(float f, Object obj, byte b) {
        this.X = b;
        this.Y = f;
        this.Z = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x018b  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        Object[] objArr;
        byte b = this.X;
        boolean z = false;
        z = false;
        dj9 dj9Var = dj9.a;
        float f = this.Y;
        Object obj2 = this.Z;
        switch (b) {
            case 0:
                vc7 vc7Var = (vc7) obj2;
                z82 z82Var = (z82) obj;
                boolean zO0 = tt3.o0(z82Var.i0(), "waiting");
                if (z82Var.s0() == null) {
                    objArr = false;
                } else {
                    q26 q26VarS0 = z82Var.s0();
                    q26VarS0.getClass();
                    a92 a92Var = b92.a;
                    if (q26VarS0 != q26.Y ? !(f <= 30.0f || f > 90.0f) : f <= 30.0f) {
                        objArr = true;
                    }
                }
                if (vc7Var.X || (zO0 && objArr != false)) {
                    z = true;
                }
                vc7Var.X = z;
                break;
            case 1:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f) - (n92Var.D0(((Float) ((zq5) obj2).getValue()) != null ? 6.0f : 4.0f) / 2.0f);
                n92.M(n92Var, 3746994885677285376L, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32))) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L), (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L), null, 0.0f, 240);
                n92.M(n92Var, -1441151885053526016L, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32)) * f) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L), (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L), null, 0.0f, 240);
                break;
            case 2:
                v05 v05Var = (v05) obj2;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fE = v05Var.o.e(v05Var.c.b.h());
                int[] iArr = v05Var.O;
                iArr.getClass();
                z63Var.f((((iArr.length == 0 ? null : Integer.valueOf(iArr[0])) != null ? r0.intValue() : 0) - f) - fE);
                break;
            case 3:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                float fFloatValue = ((Number) ((f13) obj2).a()).floatValue();
                float f2 = ((1.0f - f) * fFloatValue) + f;
                z63Var2.q(f2);
                z63Var2.i(f2);
                z63Var2.m(v62.A(fFloatValue, 0.0f, 1.0f));
                break;
            default:
                ne9 ne9Var = (ne9) obj2;
                long jLongValue = ((Long) obj).longValue();
                boolean zH = ne9Var.h();
                c86 c86Var = ne9Var.h;
                if (!zH) {
                    if (c86Var.h() == Long.MIN_VALUE) {
                        c86Var.i(jLongValue);
                        ne9Var.a.a.setValue(Boolean.TRUE);
                    }
                    long jH = jLongValue - c86Var.h();
                    if (f != 0.0f) {
                        jH = k75.n0(jH / f);
                    }
                    if (ne9Var.b == null) {
                        ne9Var.g.i(jH);
                    }
                    ne9Var.i(jH, f == 0.0f);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ o82(Object obj, float f, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = f;
    }
}
