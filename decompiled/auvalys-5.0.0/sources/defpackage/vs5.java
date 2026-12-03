package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vs5 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ float h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ vs5(um umVar, qc7 qc7Var, float f, float f2, boolean z) {
        this.X = (byte) 1;
        this.Y = umVar;
        this.j0 = qc7Var;
        this.Z = f;
        this.h0 = f2;
        this.i0 = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Y;
        float f = this.h0;
        float f2 = this.Z;
        boolean z = this.i0;
        Object obj3 = this.j0;
        switch (b) {
            case 0:
                um umVar = (um) obj2;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fFloatValue = ((Number) ((pj8) obj3).getValue()).floatValue();
                z63Var.N0(ut8.a(z ? 1.0f : 0.0f, 0.5f));
                z63Var.q((((f2 / f) - 1.0f) * fFloatValue) + 1.0f);
                z63Var.m(v62.A((0.75f - fFloatValue) / 0.2f, 0.0f, 1.0f));
                z63Var.s(((Number) umVar.e()).floatValue());
                break;
            case 1:
                um umVar2 = (um) obj2;
                qc7 qc7Var = (qc7) obj3;
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                float fFloatValue2 = po6.a() ? 1.0f : (((Number) umVar2.e()).floatValue() * 0.75f) + 0.25f;
                z63Var2.q(fFloatValue2);
                z63Var2.i(fFloatValue2);
                z63Var2.m(v62.A(((Number) umVar2.e()).floatValue() * 2.2f, 0.0f, 1.0f));
                z63Var2.N0(ut8.a(v62.A((Float.intBitsToFloat((int) (qc7Var.c() >> 32)) - f2) / f, 0.0f, 1.0f), z ? 0.0f : 1.0f));
                break;
            default:
                b17 b17Var = (b17) obj3;
                p08 p08Var = (p08) obj2;
                z63 z63Var3 = (z63) obj;
                boolean z2 = ((Number) b17Var.a.e()).floatValue() > 0.0f || z;
                z63Var3.f((((Number) b17Var.a.e()).floatValue() * z63Var3.M0(f2)) - Float.intBitsToFloat((int) (z63Var3.b() & 4294967295L)));
                z63Var3.c(z2 ? z63Var3.a() * f : 0.0f);
                z63Var3.B0(p08Var);
                z63Var3.r(true);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ vs5(Object obj, boolean z, float f, float f2, Object obj2, byte b) {
        this.X = b;
        this.j0 = obj;
        this.i0 = z;
        this.Z = f;
        this.h0 = f2;
        this.Y = obj2;
    }
}
