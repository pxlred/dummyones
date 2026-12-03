package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class af5 implements nf5, of5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ rf5 Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ af5(rf5 rf5Var, int i, byte b) {
        this.X = b;
        this.Y = rf5Var;
        this.Z = i;
    }

    @Override // defpackage.nf5
    public void e(jj6 jj6Var, md5 md5Var) {
        byte b = this.X;
        int i = this.Z;
        rf5 rf5Var = this.Y;
        switch (b) {
            case 0:
                jj6Var.W(rf5Var.K0(md5Var, jj6Var, i));
                break;
            default:
                jj6Var.O(rf5Var.K0(md5Var, jj6Var, i));
                break;
        }
    }

    @Override // defpackage.of5
    public void f(jj6 jj6Var, md5 md5Var, List list) {
        byte b = this.X;
        int i = this.Z;
        rf5 rf5Var = this.Y;
        switch (b) {
            case 1:
                jj6Var.Z(rf5Var.K0(md5Var, jj6Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    jj6Var.M(rf5Var.K0(md5Var, jj6Var, i), rf5Var.K0(md5Var, jj6Var, i + 1), list);
                    break;
                } else {
                    jj6Var.x0(rf5Var.K0(md5Var, jj6Var, i), (fc5) list.get(0));
                    break;
                }
            default:
                jj6Var.Z(rf5Var.K0(md5Var, jj6Var, i), list);
                break;
        }
    }
}
