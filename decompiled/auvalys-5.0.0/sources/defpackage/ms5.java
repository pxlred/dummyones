package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ms5 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ float Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ ms5(float f, float f2, xc7 xc7Var) {
        this.Y = f;
        this.Z = f2;
        this.h0 = xc7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        Object obj2 = this.h0;
        float f = this.Z;
        float f2 = this.Y;
        switch (b) {
            case 0:
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                td6.C(td6Var, (ud6) obj2, k75.m0(f2 * f), 0);
                return dj9.a;
            default:
                dd6 dd6Var = (dd6) obj;
                dd6Var.getClass();
                return dd6.a(dd6Var, dd6Var.a * ((xc7) obj2).X, dd6Var.b + f2, dd6Var.c + f, 0, false, 0.0f, 0.0f, 0.0f, null, false, null, 2040);
        }
    }

    public /* synthetic */ ms5(ud6 ud6Var, float f, float f2) {
        this.h0 = ud6Var;
        this.Y = f;
        this.Z = f2;
    }
}
