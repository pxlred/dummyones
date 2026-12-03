package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u41 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ int Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ u41(int i, c15 c15Var, boolean z) {
        this.Y = i;
        this.h0 = c15Var;
        this.Z = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Z;
        int i = this.Y;
        Object obj2 = this.h0;
        switch (b) {
            case 0:
                c15 c15Var = (c15) obj2;
                gc7 gc7Var = (gc7) obj;
                gc7Var.getClass();
                gc7Var.b(Integer.valueOf(i), "s");
                gc7Var.f("src", c15Var.b);
                int i2 = c15Var.e;
                if (i2 != 0) {
                    gc7Var.b(Integer.valueOf(i2), "o");
                }
                gc7Var.a("nr", !c15Var.k);
                if (z) {
                    gc7Var.a("pin", true);
                    gc7Var.f("sy", c15Var.c);
                    gc7Var.f("pl", c15Var.d);
                    break;
                }
                break;
            default:
                th6 th6Var = (th6) obj;
                th6Var.getClass();
                th6Var.i((List) obj2, i, z);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ u41(List list, int i, boolean z) {
        this.h0 = list;
        this.Y = i;
        this.Z = z;
    }
}
