package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y54 implements zx9 {
    public final xx9 X;

    public y54(xx9 xx9Var) {
        xx9Var.getClass();
        this.X = xx9Var;
        zh0 zh0Var = i91.a;
        zh0[] zh0VarArr = {new zh0("L", 0.0f, 100.0f), new zh0("A", -128.0f, 128.0f), new zh0("B", -128.0f, 128.0f)};
        tl2 tl2Var = new tl2(2);
        tl2Var.j(zh0VarArr);
        zh0 zh0Var2 = i91.a;
        ArrayList arrayList = tl2Var.X;
        arrayList.add(zh0Var2);
        r55.Z(arrayList.toArray(new zh0[arrayList.size()]));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y54) {
            return tt3.o0(this.X, ((y54) obj).X);
        }
        return false;
    }

    public final int hashCode() {
        return this.X.hashCode();
    }

    public final String toString() {
        return "LABColorSpace(" + this.X + ')';
    }

    @Override // defpackage.zx9
    public final xx9 v() {
        throw null;
    }
}
