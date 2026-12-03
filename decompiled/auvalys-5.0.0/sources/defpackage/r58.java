package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r58 implements gd5, ru4 {
    public final hs1 X;
    public final yr1 Y;
    public final wu1 Z;
    public final ww1 h0;
    public final yy2 i0;
    public final tc9 j0;
    public final ArrayList k0 = new ArrayList();
    public final eq l0;
    public final jx2 m0;
    public boolean n0;
    public byte[] o0;
    public int p0;

    public r58(hs1 hs1Var, yr1 yr1Var, wu1 wu1Var, jx2 jx2Var, ww1 ww1Var, yy2 yy2Var, ee7 ee7Var) {
        this.X = hs1Var;
        this.Y = yr1Var;
        this.Z = wu1Var;
        this.m0 = jx2Var;
        this.h0 = ww1Var;
        this.i0 = yy2Var;
        this.j0 = new tc9(new sc9("", jx2Var));
        this.l0 = ee7Var != null ? new eq(ee7Var, (byte) 1) : new eq("SingleSampleMediaPeriod");
    }

    @Override // defpackage.ru4
    public final void a(tu4 tu4Var, long j, long j2, boolean z) {
        q58 q58Var = (q58) tu4Var;
        kk8 kk8Var = q58Var.b;
        qu4 qu4Var = new qu4(q58Var.a, kk8Var.Z, kk8Var.h0, j, kk8Var.Y);
        uc5 uc5Var = new uc5(1, -1, null, ao9.Z(0L), ao9.Z(-9223372036854775807L));
        yy2 yy2Var = this.i0;
        yy2Var.j(new wf5(yy2Var, qu4Var, uc5Var, (byte) 1));
    }

    @Override // defpackage.gd5
    public final long b(rl2[] rl2VarArr, boolean[] zArr, in7[] in7VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < rl2VarArr.length; i++) {
            in7 in7Var = in7VarArr[i];
            ArrayList arrayList = this.k0;
            if (in7Var != null && (rl2VarArr[i] == null || !zArr[i])) {
                arrayList.remove(in7Var);
                in7VarArr[i] = null;
            }
            if (in7VarArr[i] == null && rl2VarArr[i] != null) {
                p58 p58Var = new p58(this);
                arrayList.add(p58Var);
                in7VarArr[i] = p58Var;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // defpackage.lx7
    public final long c() {
        return (this.n0 || this.l0.J()) ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.ru4
    public final void e(tu4 tu4Var, long j, long j2) {
        q58 q58Var = (q58) tu4Var;
        kk8 kk8Var = q58Var.b;
        this.p0 = (int) kk8Var.Y;
        byte[] bArr = q58Var.c;
        bArr.getClass();
        this.o0 = bArr;
        this.n0 = true;
        qu4 qu4Var = new qu4(q58Var.a, kk8Var.Z, kk8Var.h0, j, this.p0);
        uc5 uc5Var = new uc5(1, -1, this.m0, ao9.Z(0L), ao9.Z(-9223372036854775807L));
        yy2 yy2Var = this.i0;
        yy2Var.j(new wf5(yy2Var, qu4Var, uc5Var, (byte) 0));
    }

    @Override // defpackage.gd5
    public final long g(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k0;
            if (i >= arrayList.size()) {
                return j;
            }
            p58 p58Var = (p58) arrayList.get(i);
            if (p58Var.X == 2) {
                p58Var.X = (byte) 1;
            }
            i++;
        }
    }

    @Override // defpackage.lx7
    public final boolean h() {
        return this.l0.J();
    }

    @Override // defpackage.ru4
    public final void i(tu4 tu4Var, long j, long j2, int i) {
        q58 q58Var = (q58) tu4Var;
        hs1 hs1Var = q58Var.a;
        kk8 kk8Var = q58Var.b;
        qu4 qu4Var = i == 0 ? new qu4(hs1Var, j) : new qu4(hs1Var, kk8Var.Z, kk8Var.h0, j, kk8Var.Y);
        uc5 uc5Var = new uc5(1, -1, this.m0, ao9.Z(0L), ao9.Z(-9223372036854775807L));
        yy2 yy2Var = this.i0;
        yy2Var.j(new vf5(yy2Var, qu4Var, uc5Var, i));
    }

    @Override // defpackage.gd5
    public final long j() {
        return -9223372036854775807L;
    }

    @Override // defpackage.gd5
    public final void k(fd5 fd5Var, long j) {
        fd5Var.a(this);
    }

    @Override // defpackage.gd5
    public final tc9 l() {
        return this.j0;
    }

    @Override // defpackage.lx7
    public final boolean m(xu4 xu4Var) {
        if (!this.n0) {
            eq eqVar = this.l0;
            if (!eqVar.J() && ((IOException) eqVar.h0) == null) {
                as1 as1VarA = this.Y.a();
                wu1 wu1Var = this.Z;
                if (wu1Var != null) {
                    as1VarA.y(wu1Var);
                }
                q58 q58Var = new q58(this.X, as1VarA);
                int iO = this.h0.O(1);
                Looper looperMyLooper = Looper.myLooper();
                looperMyLooper.getClass();
                eqVar.h0 = null;
                su4 su4Var = new su4(eqVar, looperMyLooper, q58Var, this, iO, SystemClock.elapsedRealtime());
                w02.L(((su4) eqVar.Z) == null);
                eqVar.Z = su4Var;
                su4Var.b();
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.lx7
    public final long n() {
        return this.n0 ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.ru4
    public final as3 p(tu4 tu4Var, long j, long j2, IOException iOException, int i) {
        as3 as3Var;
        q58 q58Var = (q58) tu4Var;
        kk8 kk8Var = q58Var.b;
        qu4 qu4Var = new qu4(q58Var.a, kk8Var.Z, kk8Var.h0, j, kk8Var.Y);
        ao9.Z(-9223372036854775807L);
        yy2 yy2Var = new yy2(qu4Var, iOException, i);
        ww1 ww1Var = this.h0;
        long jP = ww1Var.P(yy2Var);
        if (jP == -9223372036854775807L || i >= ww1Var.O(1)) {
            r55.q0("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.n0 = true;
            as3Var = eq.k0;
        } else {
            as3Var = jP != -9223372036854775807L ? new as3(0, jP) : eq.l0;
        }
        int i2 = as3Var.X;
        boolean z = !(i2 == 0 || i2 == 1);
        uc5 uc5Var = new uc5(1, -1, this.m0, ao9.Z(0L), ao9.Z(-9223372036854775807L));
        yy2 yy2Var2 = this.i0;
        yy2Var2.j(new xf5(yy2Var2, qu4Var, uc5Var, iOException, z));
        return as3Var;
    }

    @Override // defpackage.gd5
    public final void f() {
    }

    @Override // defpackage.lx7
    public final void q(long j) {
    }

    @Override // defpackage.gd5
    public final long d(long j, it7 it7Var) {
        return j;
    }

    @Override // defpackage.gd5
    public final void o(long j, boolean z) {
    }
}
