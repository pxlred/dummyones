package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k17 implements b85 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj8 b;

    public k17(int i, vm vmVar) {
        this.a = i;
        this.b = vmVar;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        list.getClass();
        final int iH = qi1.h(j);
        final int iG = qi1.g(j);
        int iM0 = e85Var.M0(10.0f);
        final int iM02 = e85Var.M0(12.0f);
        int iM03 = iH - ((e85Var.M0(8.0f) + this.a) * 2);
        long jB = ri1.b(0, 0, 0, 0, 15);
        ud6 ud6VarS = ((x75) list.get(0)).S(jB);
        int i = iM0 * 2;
        if (ud6VarS.X - i > iM03) {
            ud6VarS = ((x75) list.get(1)).S(jB);
            if (ud6VarS.X - i > iM03) {
                ud6VarS = null;
            }
        }
        final ud6 ud6Var = ud6VarS;
        final pj8 pj8Var = this.b;
        return e85Var.c0(iH, iG, he2.X, new h13() { // from class: j17
            @Override // defpackage.h13
            public final Object b(Object obj) {
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                ud6 ud6Var2 = ud6Var;
                if (ud6Var2 != null && ((Number) pj8Var.getValue()).floatValue() > 0.0f) {
                    int i2 = ud6Var2.Y - iM02;
                    td6Var.x(ud6Var2, (iH - ud6Var2.X) / 2, (iG - i2) / 2, 0.0f);
                }
                return dj9.a;
            }
        });
    }
}
