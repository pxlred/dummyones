package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ja5 implements ab5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ db5 Y;
    public final /* synthetic */ List Z;

    public /* synthetic */ ja5(db5 db5Var, List list, byte b) {
        this.X = b;
        this.Y = db5Var;
        this.Z = list;
    }

    @Override // defpackage.ab5
    public final void d(ph3 ph3Var, int i) {
        byte b = this.X;
        int i2 = 0;
        List list = this.Z;
        db5 db5Var = this.Y;
        switch (b) {
            case 0:
                mb5 mb5Var = db5Var.c;
                cm3 cm3VarJ = fm3.j();
                while (i2 < list.size()) {
                    cm3VarJ.c(((fc5) list.get(i2)).c(db5Var.g1(), true));
                    i2++;
                }
                ph3Var.T(mb5Var, i, new tg0(cm3VarJ.f()));
                break;
            default:
                mb5 mb5Var2 = db5Var.c;
                cm3 cm3VarJ2 = fm3.j();
                while (i2 < list.size()) {
                    cm3VarJ2.c(((fc5) list.get(i2)).c(db5Var.g1(), true));
                    i2++;
                }
                ph3Var.K(mb5Var2, i, new tg0(cm3VarJ2.f()), true);
                break;
        }
    }
}
