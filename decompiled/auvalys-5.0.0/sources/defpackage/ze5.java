package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ze5 implements nf5, of5, ui1 {
    public final /* synthetic */ rf5 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ ze5(rf5 rf5Var, int i, int i2) {
        this.X = rf5Var;
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        rf5 rf5Var = this.X;
        ((tc5) rf5Var.g.get()).getClass();
        qf5 qf5Var = rf5Var.m;
        if (qf5Var != null) {
            qf5Var.setFixedSize(this.Y, this.Z);
        }
    }

    @Override // defpackage.nf5
    public void e(jj6 jj6Var, md5 md5Var) {
        rf5 rf5Var = this.X;
        jj6Var.Q(rf5Var.K0(md5Var, jj6Var, this.Y), rf5Var.K0(md5Var, jj6Var, this.Z));
    }

    @Override // defpackage.of5
    public void f(jj6 jj6Var, md5 md5Var, List list) {
        rf5 rf5Var = this.X;
        jj6Var.M(rf5Var.K0(md5Var, jj6Var, this.Y), rf5Var.K0(md5Var, jj6Var, this.Z), list);
    }
}
