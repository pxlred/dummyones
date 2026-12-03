package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ie8 implements cg1, Iterable, o44 {
    public final o78 X;
    public final int Y;
    public final be7 Z;

    public ie8(o78 o78Var, int i, d33 d33Var, be7 be7Var) {
        this.X = o78Var;
        this.Y = i;
        this.Z = be7Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ie8)) {
            return false;
        }
        ie8 ie8Var = (ie8) obj;
        return ie8Var.Y == this.Y && ie8Var.X == this.X && ie8Var.Z.equals(this.Z);
    }

    public final int hashCode() {
        return this.Z.hashCode() + ((this.X.hashCode() + (this.Y * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new he8(this.X, this.Y, null, this.Z);
    }
}
