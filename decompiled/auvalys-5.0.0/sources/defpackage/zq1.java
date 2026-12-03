package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zq1 implements Comparable, Serializable {
    public final Comparable X;

    public zq1(Comparable comparable) {
        this.X = comparable;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(zq1 zq1Var) {
        if (zq1Var == xq1.h0) {
            return 1;
        }
        if (zq1Var == xq1.Z) {
            return -1;
        }
        Comparable comparable = zq1Var.X;
        int i = z57.Z;
        int iCompareTo = this.X.compareTo(comparable);
        return iCompareTo != 0 ? iCompareTo : Boolean.compare(this instanceof yq1, zq1Var instanceof yq1);
    }

    public void b(StringBuilder sb) {
        sb.append('(');
        sb.append(this.X);
    }

    public void c(StringBuilder sb) {
        sb.append(this.X);
        sb.append(']');
    }

    public Comparable d() {
        return this.X;
    }

    public boolean e(Comparable comparable) {
        int i = z57.Z;
        return this.X.compareTo(comparable) < 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zq1) {
            try {
                if (compareTo((zq1) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public int hashCode() {
        return ~this.X.hashCode();
    }
}
