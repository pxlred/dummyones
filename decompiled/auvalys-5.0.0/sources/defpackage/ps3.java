package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ps3 extends ns3 {
    public static final ps3 h0 = new ps3(1, 0, 1);

    @Override // defpackage.ns3
    public final boolean equals(Object obj) {
        if (!(obj instanceof ps3)) {
            return false;
        }
        if (isEmpty() && ((ps3) obj).isEmpty()) {
            return true;
        }
        ps3 ps3Var = (ps3) obj;
        return this.X == ps3Var.X && this.Y == ps3Var.Y;
    }

    @Override // defpackage.ns3
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.X * 31) + this.Y;
    }

    @Override // defpackage.ns3
    public final boolean isEmpty() {
        return this.X > this.Y;
    }

    @Override // defpackage.ns3
    public final String toString() {
        return this.X + ".." + this.Y;
    }
}
