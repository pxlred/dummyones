package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oq1 implements ar8 {
    public static final hh0 Z = new hh0(new xg0((byte) 2), ls5.Y);
    public final fm3 X;
    public final long[] Y;

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oq1(jd7 jd7Var) {
        long j;
        int i = jd7Var.h0;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            xt2 xt2VarListIterator = jd7Var.listIterator(0);
            Object next = xt2VarListIterator.next();
            if (xt2VarListIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i2 < 4 && xt2VarListIterator.hasNext()) {
                    sb.append(", ");
                    sb.append(xt2VarListIterator.next());
                    i2++;
                }
                if (xt2VarListIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            nq1 nq1Var = (nq1) next;
            long j3 = nq1Var.b;
            long j4 = nq1Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            fm3 fm3Var = nq1Var.a;
            if (j4 == -9223372036854775807L) {
                this.X = fm3.n(fm3Var);
                this.Y = new long[]{j5};
                return;
            } else {
                xt2 xt2Var = fm3.Y;
                this.X = fm3.o(fm3Var, jd7.i0);
                this.Y = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i * 2];
        this.Y = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        jd7 jd7VarS = fm3.s(jd7Var, Z);
        int i3 = 0;
        while (i2 < jd7VarS.h0) {
            nq1 nq1Var2 = (nq1) jd7VarS.get(i2);
            long j6 = nq1Var2.b;
            long j7 = nq1Var2.c;
            fm3 fm3Var2 = nq1Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.Y[i4];
                if (j9 < j6) {
                    j = j2;
                    this.Y[i3] = j6;
                    arrayList.add(fm3Var2);
                    i3++;
                } else if (j9 == j6 && ((fm3) arrayList.get(i4)).isEmpty()) {
                    arrayList.set(i4, fm3Var2);
                    j = j2;
                } else {
                    j = j2;
                    r55.p0("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.Y[i4] = j6;
                    arrayList.set(i4, fm3Var2);
                }
            }
            if (j7 != j) {
                this.Y[i3] = j8;
                arrayList.add(jd7.i0);
                i3++;
            }
            i2++;
            j2 = j;
        }
        this.X = fm3.k(arrayList);
    }

    @Override // defpackage.ar8
    public final int f(long j) {
        int iA = ao9.a(this.Y, j, false);
        if (iA < this.X.size()) {
            return iA;
        }
        return -1;
    }

    @Override // defpackage.ar8
    public final long k(int i) {
        w02.A(i < this.X.size());
        return this.Y[i];
    }

    @Override // defpackage.ar8
    public final List l(long j) {
        int iD = ao9.d(this.Y, j, false);
        if (iD != -1) {
            return (fm3) this.X.get(iD);
        }
        xt2 xt2Var = fm3.Y;
        return jd7.i0;
    }

    @Override // defpackage.ar8
    public final int q() {
        return this.X.size();
    }
}
