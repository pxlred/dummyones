package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ao4 implements jo5 {
    public static final ao4 a = new ao4();

    @Override // defpackage.jo5
    public final c85 b(e85 e85Var, List list, long j) {
        ArrayList arrayList = (ArrayList) list;
        List list2 = (List) arrayList.get(0);
        List list3 = (List) arrayList.get(1);
        List list4 = (List) arrayList.get(2);
        long jB = ri1.b(0, 0, 0, 0, 15);
        x75 x75Var = (x75) i81.L0(list4);
        ud6 ud6VarS = x75Var != null ? x75Var.S(jB) : null;
        int iM0 = ud6VarS != null ? e85Var.M0(4.0f) : 0;
        int i = (ud6VarS != null ? ud6VarS.X : 0) + iM0;
        ud6 ud6VarS2 = ((x75) i81.J0(list2)).S(jB);
        if (ud6VarS2.X + i > (qi1.d(j) ? qi1.h(j) - e85Var.M0(96.0f) : Integer.MAX_VALUE)) {
            ud6VarS2 = ((x75) i81.J0(list3)).S(jB);
        }
        int iB = v62.B(ud6VarS2.X + i, qi1.j(j), qi1.h(j));
        int iB2 = v62.B(Math.max(ud6VarS2.Y, ud6VarS != null ? ud6VarS.Y : 0), qi1.i(j), qi1.g(j));
        return e85Var.c0(iB, iB2, he2.X, new pm4(ud6VarS2, iB2, ud6VarS, iM0));
    }
}
