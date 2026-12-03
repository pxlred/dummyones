package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xf1 implements lx7 {
    public final jd7 X;
    public long Y;

    public xf1(List list, List list2) {
        cm3 cm3VarJ = fm3.j();
        w02.A(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            cm3VarJ.c(new wf1((lx7) list.get(i), (List) list2.get(i)));
        }
        this.X = cm3VarJ.f();
        this.Y = -9223372036854775807L;
    }

    @Override // defpackage.lx7
    public final long c() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            jd7 jd7Var = this.X;
            if (i >= jd7Var.h0) {
                break;
            }
            long jC = ((wf1) jd7Var.get(i)).X.c();
            if (jC != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jC);
            }
            i++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.lx7
    public final boolean h() {
        int i = 0;
        while (true) {
            jd7 jd7Var = this.X;
            if (i >= jd7Var.h0) {
                return false;
            }
            if (((wf1) jd7Var.get(i)).X.h()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.lx7
    public final boolean m(xu4 xu4Var) {
        boolean zM;
        boolean z = false;
        do {
            long jC = c();
            if (jC == Long.MIN_VALUE) {
                return z;
            }
            int i = 0;
            zM = false;
            while (true) {
                jd7 jd7Var = this.X;
                if (i >= jd7Var.h0) {
                    break;
                }
                long jC2 = ((wf1) jd7Var.get(i)).X.c();
                boolean z2 = jC2 != Long.MIN_VALUE && jC2 <= xu4Var.a;
                if (jC2 == jC || z2) {
                    zM |= ((wf1) jd7Var.get(i)).X.m(xu4Var);
                }
                i++;
            }
            z |= zM;
        } while (zM);
        return z;
    }

    @Override // defpackage.lx7
    public final long n() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            jd7 jd7Var = this.X;
            if (i >= jd7Var.h0) {
                break;
            }
            wf1 wf1Var = (wf1) jd7Var.get(i);
            long jN = wf1Var.X.n();
            fm3 fm3Var = wf1Var.Y;
            if ((fm3Var.contains(1) || fm3Var.contains(2) || fm3Var.contains(4)) && jN != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jN);
            }
            if (jN != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jN);
            }
            i++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.Y = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.Y;
        return j != -9223372036854775807L ? j : jMin2;
    }

    @Override // defpackage.lx7
    public final void q(long j) {
        int i = 0;
        while (true) {
            jd7 jd7Var = this.X;
            if (i >= jd7Var.h0) {
                return;
            }
            ((wf1) jd7Var.get(i)).q(j);
            i++;
        }
    }
}
