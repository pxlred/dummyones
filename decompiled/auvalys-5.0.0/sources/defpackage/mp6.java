package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mp6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ mp6(float f, float f2, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = f;
        this.Z = f2;
        this.h0 = obj;
        this.i0 = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        float f = this.Z;
        float f2 = this.Y;
        switch (b) {
            case 0:
                w69 w69Var = (w69) obj;
                w69Var.getClass();
                return w69.a(w69Var, null, null, null, 0, w69Var.e + f2, w69Var.f + f, w69Var.g * ((xc7) obj3).X, w69Var.h + ((xc7) obj2).X, 15);
            case 1:
                dm8 dm8Var = (dm8) obj;
                dm8Var.getClass();
                return dm8.a(dm8Var, null, dm8Var.d + f2, dm8Var.e + f, dm8Var.f * ((xc7) obj3).X, dm8Var.g + ((xc7) obj2).X, false, 135);
            case 2:
                vu0 vu0Var = (vu0) obj;
                vu0Var.getClass();
                return vu0.a(vu0Var, vu0Var.a + f2, vu0Var.b + f, vu0Var.c * ((xc7) obj3).X, vu0Var.d + ((xc7) obj2).X, 0.0f, 0.0f, 0.0f, 240);
            default:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fA = z63Var.a() * (f2 + f + 0.0f);
                z63Var.f((v62.A(((Number) ((ej6) obj2).b.e()).floatValue(), 0.0f, 1.0f) * fA) + ((1.0f - v62.A(((d72) ((pj8) obj3).getValue()).X / f, 0.0f, 1.0f)) * fA));
                return dj9.a;
        }
    }
}
