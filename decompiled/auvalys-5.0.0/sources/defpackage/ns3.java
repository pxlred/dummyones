package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ns3 implements Iterable, o44 {
    public final int X;
    public final int Y;
    public final int Z;

    public ns3(int i, int i2, int i3) {
        if (i3 == 0) {
            qi0.n("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            qi0.n("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.X = i;
        this.Y = m52.z(i, i2, i3);
        this.Z = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ns3)) {
            return false;
        }
        if (isEmpty() && ((ns3) obj).isEmpty()) {
            return true;
        }
        ns3 ns3Var = (ns3) obj;
        return this.X == ns3Var.X && this.Y == ns3Var.Y && this.Z == ns3Var.Z;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.X * 31) + this.Y) * 31) + this.Z;
    }

    public boolean isEmpty() {
        int i = this.Y;
        int i2 = this.Z;
        int i3 = this.X;
        return i2 > 0 ? i3 > i : i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new os3(this.X, this.Y, this.Z);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.Y;
        int i2 = this.Z;
        int i3 = this.X;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
