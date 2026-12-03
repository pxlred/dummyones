package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w1 extends x1 implements RandomAccess {
    public final x1 X;
    public final int Y;
    public final int Z;

    public w1(x1 x1Var, int i, int i2) {
        this.X = x1Var;
        this.Y = i;
        l6a.p(i, i2, x1Var.a());
        this.Z = i2 - i;
    }

    @Override // defpackage.u0
    public final int a() {
        return this.Z;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.Z;
        if (i < 0 || i >= i2) {
            ju1.m(u06.j(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.X.get(this.Y + i);
    }

    @Override // defpackage.x1, java.util.List
    public final List subList(int i, int i2) {
        l6a.p(i, i2, this.Z);
        int i3 = this.Y;
        return new w1(this.X, i + i3, i3 + i2);
    }
}
