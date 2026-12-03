package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bq4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ a86 Y;

    public /* synthetic */ bq4(a86 a86Var, byte b) {
        this.X = b;
        this.Y = a86Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        a86 a86Var = this.Y;
        switch (b) {
            case 0:
                a86Var.i(0.0f);
                return dj9.a;
            case 1:
                return Float.valueOf(a86Var.h());
            case 2:
                return Float.valueOf(a86Var.h());
            case 3:
                return Float.valueOf(a86Var.h());
            default:
                return Integer.valueOf(k75.m0(a86Var.h()));
        }
    }
}
