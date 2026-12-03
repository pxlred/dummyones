package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z24 implements w44 {
    public static final z24 a = new z24();
    public static final y24 b = y24.b;

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        w22.e(pt1Var);
        return new w24((List) new ht(k34.a).i(pt1Var));
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        w24 w24Var = (w24) obj;
        w24Var.getClass();
        w22.f(ep8Var);
        k34 k34Var = k34.a;
        tx7 tx7VarD = k34Var.d();
        tx7VarD.getClass();
        ft ftVar = new ft(tx7VarD, (byte) 0);
        int size = w24Var.size();
        ep8 ep8VarA = ep8Var.a(ftVar);
        Iterator<h34> it = w24Var.iterator();
        for (int i = 0; i < size; i++) {
            ep8VarA.s(ftVar, i, k34Var, it.next());
        }
        ep8VarA.x(ftVar);
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return b;
    }
}
