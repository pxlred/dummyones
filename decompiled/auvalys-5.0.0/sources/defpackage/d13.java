package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d13 implements b85 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ pj8 b;
    public final /* synthetic */ pj8 c;

    public d13(boolean z, pj8 pj8Var, pj8 pj8Var2) {
        this.a = z;
        this.b = pj8Var;
        this.c = pj8Var2;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        list.getClass();
        long jA = qi1.a(0, 0, 0, 0, 10, j);
        ud6 ud6VarS = ((x75) list.get(0)).S(jA);
        ud6 ud6VarS2 = ((x75) list.get(1)).S(jA);
        int i = (this.a ? ud6VarS2 : ud6VarS).X;
        int iMax = Math.max(ud6VarS.Y, ud6VarS2.Y);
        return e85Var.c0(i, iMax, he2.X, new ee0(this.b, ud6VarS, i, iMax, this.c, ud6VarS2));
    }
}
