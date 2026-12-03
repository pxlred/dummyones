package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xh5 implements mq1 {
    public static final lg1 Y = new lg1(new hh0(new xg0((byte) 15), ls5.Y), new hh0(new xg0((byte) 16), ls5.Z));
    public final ArrayList X = new ArrayList();

    @Override // defpackage.mq1
    public final long b(long j) {
        int i = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.X;
            if (i >= arrayList.size()) {
                break;
            }
            long j2 = ((nq1) arrayList.get(i)).b;
            long j3 = ((nq1) arrayList.get(i)).d;
            if (j < j2) {
                jMin = jMin == -9223372036854775807L ? j2 : Math.min(jMin, j2);
            } else {
                if (j < j3) {
                    jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
                }
                i++;
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.mq1
    public final boolean c(nq1 nq1Var, long j) {
        long j2 = nq1Var.b;
        w02.A(j2 != -9223372036854775807L);
        w02.A(nq1Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < nq1Var.d;
        ArrayList arrayList = this.X;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((nq1) arrayList.get(size)).b) {
                arrayList.add(size + 1, nq1Var);
                return z;
            }
        }
        arrayList.add(0, nq1Var);
        return z;
    }

    @Override // defpackage.mq1
    public final void clear() {
        this.X.clear();
    }

    @Override // defpackage.mq1
    public final fm3 d(long j) {
        ArrayList arrayList = this.X;
        if (!arrayList.isEmpty()) {
            if (j >= ((nq1) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    nq1 nq1Var = (nq1) arrayList.get(i);
                    if (j >= nq1Var.b && j < nq1Var.d) {
                        arrayList2.add(nq1Var);
                    }
                    if (j < nq1Var.b) {
                        break;
                    }
                }
                jd7 jd7VarS = fm3.s(arrayList2, Y);
                cm3 cm3VarJ = fm3.j();
                for (int i2 = 0; i2 < jd7VarS.h0; i2++) {
                    cm3VarJ.d(((nq1) jd7VarS.get(i2)).a);
                }
                return cm3VarJ.f();
            }
        }
        xt2 xt2Var = fm3.Y;
        return jd7.i0;
    }

    @Override // defpackage.mq1
    public final long e(long j) {
        ArrayList arrayList = this.X;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((nq1) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long jMax = ((nq1) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j2 = ((nq1) arrayList.get(i)).b;
            long j3 = ((nq1) arrayList.get(i)).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }

    @Override // defpackage.mq1
    public final void f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((nq1) arrayList.get(i)).b;
            if (j > j2 && j > ((nq1) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
