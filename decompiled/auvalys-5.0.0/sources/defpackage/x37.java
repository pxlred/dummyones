package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x37 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ q27 Y;
    public final /* synthetic */ th6 Z;

    public /* synthetic */ x37(q27 q27Var, th6 th6Var, byte b) {
        this.X = b;
        this.Y = q27Var;
        this.Z = th6Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        th6 th6Var = this.Z;
        q27 q27Var = this.Y;
        switch (b) {
            case 0:
                int i = q27Var.b;
                int i2 = q27Var.c;
                q27Var.a.setValue(null);
                if (i >= 0 && i2 >= 0 && i != i2) {
                    th6Var.getClass();
                    if (i != i2) {
                        th6Var.f(i, i2);
                        break;
                    }
                }
                break;
            default:
                int i3 = q27Var.b;
                int i4 = q27Var.c;
                q27Var.a.setValue(null);
                if (i3 >= 0 && i4 >= 0 && i3 != i4) {
                    th6Var.getClass();
                    if (i3 != i4) {
                        th6Var.f(i3, i4);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }
}
