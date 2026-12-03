package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class em3 extends x1 {
    public final x2 X;
    public final int Y;
    public final int Z;

    public em3(x2 x2Var, int i, int i2) {
        this.X = x2Var;
        this.Y = i;
        w22.n(i, i2, x2Var.a());
        this.Z = i2 - i;
    }

    @Override // defpackage.u0
    public final int a() {
        return this.Z;
    }

    @Override // java.util.List
    public final Object get(int i) {
        w22.l(i, this.Z);
        return this.X.get(this.Y + i);
    }

    @Override // defpackage.x1, java.util.List
    public final List subList(int i, int i2) {
        w22.n(i, i2, this.Z);
        int i3 = this.Y;
        return new em3(this.X, i + i3, i3 + i2);
    }
}
