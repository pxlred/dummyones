package defpackage;

import java.util.ArrayList;
import java.util.TreeSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zi0 {
    public final int a;
    public final String b;
    public final TreeSet c = new TreeSet();
    public final ArrayList d = new ArrayList();
    public av1 e;

    public zi0(int i, String str, av1 av1Var) {
        this.a = i;
        this.b = str;
        this.e = av1Var;
    }

    public final long a(long j, long j2) {
        w02.A(j >= 0);
        w02.A(j2 >= 0);
        c58 c58VarB = b(j, j2);
        long j3 = c58VarB.Z;
        if (!c58VarB.h0) {
            if (j3 == -1) {
                j3 = Long.MAX_VALUE;
            }
            return -Math.min(j3, j2);
        }
        long j4 = j + j2;
        long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
        long jMax = c58VarB.Y + j3;
        if (jMax < j5) {
            for (c58 c58Var : this.c.tailSet(c58VarB, false)) {
                long j6 = c58Var.Y;
                if (j6 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j6 + c58Var.Z);
                if (jMax >= j5) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public final c58 b(long j, long j2) {
        long jMin = j2;
        c58 c58Var = new c58(this.b, j, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.c;
        c58 c58Var2 = (c58) treeSet.floor(c58Var);
        if (c58Var2 != null && c58Var2.Y + c58Var2.Z > j) {
            return c58Var2;
        }
        c58 c58Var3 = (c58) treeSet.ceiling(c58Var);
        if (c58Var3 != null) {
            long j3 = c58Var3.Y - j;
            jMin = jMin == -1 ? j3 : Math.min(j3, jMin);
        }
        return new c58(this.b, j, jMin, -9223372036854775807L, null);
    }

    public final boolean c(long j, long j2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return false;
            }
            yi0 yi0Var = (yi0) arrayList.get(i);
            long j3 = yi0Var.a;
            long j4 = yi0Var.b;
            if (j4 == -1) {
                if (j >= j3) {
                    return true;
                }
            } else if (j2 != -1 && j3 <= j && j + j2 <= j3 + j4) {
                return true;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zi0.class != obj.getClass()) {
            return false;
        }
        zi0 zi0Var = (zi0) obj;
        return this.a == zi0Var.a && this.b.equals(zi0Var.b) && this.c.equals(zi0Var.c) && this.e.equals(zi0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + u06.c(this.a * 31, 31, this.b);
    }
}
