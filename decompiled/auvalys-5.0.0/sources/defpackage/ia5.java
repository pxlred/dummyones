package defpackage;

import android.view.Surface;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ia5 implements ab5, ui1 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ ia5(byte b, int i, int i2, Object obj, Object obj2) {
        this.X = b;
        this.Y = obj;
        this.i0 = obj2;
        this.Z = i;
        this.h0 = i2;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        rf5 rf5Var = (rf5) this.Y;
        Surface surface = (Surface) this.i0;
        jj6 jj6Var = (jj6) obj;
        ((tc5) rf5Var.g.get()).getClass();
        if (surface == null) {
            jj6Var.R(null);
            rf5Var.m = null;
        } else {
            qf5 qf5Var = new qf5(surface, this.Z, this.h0);
            rf5Var.m = qf5Var;
            jj6Var.R(qf5Var);
        }
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        byte b = this.X;
        Object obj = this.i0;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                db5 db5Var = (db5) obj2;
                List list = (List) obj;
                cm3 cm3VarJ = fm3.j();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    cm3VarJ.c(((fc5) list.get(i2)).c(db5Var.g1(), true));
                }
                tg0 tg0Var = new tg0(cm3VarJ.f());
                int iG1 = db5Var.g1();
                mb5 mb5Var = db5Var.c;
                int i3 = this.Z;
                int i4 = this.h0;
                if (iG1 >= 2) {
                    ph3Var.P(mb5Var, i, i3, i4, tg0Var);
                    break;
                } else {
                    ph3Var.X(mb5Var, i, i4, tg0Var);
                    ph3Var.M(db5Var.c, i, i3, i4);
                    break;
                }
            default:
                int i5 = this.h0;
                ph3Var.w0(((db5) obj2).c, i, (Surface) obj, this.Z, i5);
                break;
        }
    }
}
