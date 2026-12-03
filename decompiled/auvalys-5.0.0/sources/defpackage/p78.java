package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p78 implements cg1, Iterable, o44 {
    public final o78 X;
    public final int Y;
    public final int Z;

    public p78(o78 o78Var, int i, int i2) {
        this.X = o78Var;
        this.Y = i;
        this.Z = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p78)) {
            return false;
        }
        p78 p78Var = (p78) obj;
        return p78Var.Y == this.Y && p78Var.Z == this.Z && p78Var.X == this.X;
    }

    public final int hashCode() {
        return (this.X.hashCode() * 31) + this.Y;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        o78 o78Var = this.X;
        if (o78Var.l0 != this.Z) {
            q78.e();
        }
        int i = this.Y;
        o78Var.h(i);
        return new n73(o78Var, i + 1, o78Var.X[(i * 5) + 3] + i);
    }
}
