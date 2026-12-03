package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k22 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ a86 Z;

    public /* synthetic */ k22(h13 h13Var, a86 a86Var, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = a86Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        a86 a86Var = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                h13Var.b(Float.valueOf(a86Var.h()));
                break;
            default:
                h13Var.b(Integer.valueOf(k75.m0(a86Var.h())));
                break;
        }
        return dj9Var;
    }
}
