package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v37 implements h13 {
    public final /* synthetic */ h13 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ float Z;

    public v37(float f, int i, h13 h13Var) {
        this.X = h13Var;
        this.Y = i;
        this.Z = f;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        z63 z63Var = (z63) obj;
        z63Var.getClass();
        float fFloatValue = ((Number) this.X.b(Integer.valueOf(this.Y))).floatValue();
        z63Var.m(fFloatValue);
        z63Var.f((1.0f - fFloatValue) * this.Z);
        return dj9.a;
    }
}
