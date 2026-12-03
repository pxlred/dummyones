package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u96 implements ge7 {
    public final Set X;
    public final dr5 Y = new dr5(new he7[16]);

    public u96(Set set) {
        this.X = set;
    }

    @Override // defpackage.ge7
    public final void i() {
        dr5 dr5Var = this.Y;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        for (int i2 = 0; i2 < i; i2++) {
            ge7 ge7VarA = ((he7) objArr[i2]).a();
            this.X.remove(ge7VarA);
            ge7VarA.i();
        }
    }

    @Override // defpackage.ge7
    public final void b() {
    }

    @Override // defpackage.ge7
    public final void f() {
    }
}
