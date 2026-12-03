package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z57 implements tt6, Serializable {
    public static final /* synthetic */ int Z = 0;
    public final zq1 X;
    public final zq1 Y;

    static {
        new z57(xq1.h0, xq1.Z);
    }

    public z57(zq1 zq1Var, zq1 zq1Var2) {
        this.X = zq1Var;
        this.Y = zq1Var2;
        if (zq1Var.compareTo(zq1Var2) > 0 || zq1Var == xq1.Z || zq1Var2 == xq1.h0) {
            StringBuilder sb = new StringBuilder(16);
            zq1Var.b(sb);
            sb.append("..");
            zq1Var2.c(sb);
            qi0.n("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public static z57 a(Long l, Long l2) {
        return new z57(new xq1(l, (byte) 2), new yq1(l2));
    }

    @Override // defpackage.tt6
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.X.e(comparable) && !this.Y.e(comparable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z57)) {
            return false;
        }
        z57 z57Var = (z57) obj;
        return this.X.equals(z57Var.X) && this.Y.equals(z57Var.Y);
    }

    public final int hashCode() {
        return this.Y.hashCode() + (this.X.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.X.b(sb);
        sb.append("..");
        this.Y.c(sb);
        return sb.toString();
    }
}
