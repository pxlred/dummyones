package defpackage;

import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rs9 extends vt8 implements v13 {
    public long i0;
    public long j0;
    public boolean k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ th6 m0;
    public final /* synthetic */ ot9 n0;
    public final /* synthetic */ el2 o0;
    public final /* synthetic */ fc5 p0;
    public final /* synthetic */ zq5 q0;
    public final /* synthetic */ Context r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs9(th6 th6Var, ot9 ot9Var, el2 el2Var, fc5 fc5Var, zq5 zq5Var, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = th6Var;
        this.n0 = ot9Var;
        this.o0 = el2Var;
        this.p0 = fc5Var;
        this.q0 = zq5Var;
        this.r0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((rs9) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        rs9 rs9Var = new rs9(this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, ek1Var);
        rs9Var.l0 = obj;
        return rs9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x01e2 -> B:97:0x01e7). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        Object objZ0;
        jm1 jm1Var;
        im1 im1Var = (im1) this.l0;
        boolean z = this.k0;
        if (!z) {
            x32.R(obj);
            j = 0;
            j2 = 0;
            if (r55.X(im1Var)) {
            }
            return dj9.a;
        }
        if (!z) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j6 = this.j0;
        long j7 = this.i0;
        x32.R(obj);
        j2 = j6;
        j = j7;
        boolean z2 = true;
        if (r55.X(im1Var)) {
            th6 th6Var = this.m0;
            boolean zE = th6Var.e();
            boolean zBooleanValue = ((Boolean) this.q0.getValue()).booleanValue();
            el2 el2Var = this.o0;
            if (zBooleanValue) {
                long jLongValue = ((Number) this.n0.c.b.b(Long.valueOf(th6Var.m()))).longValue();
                if (jLongValue < 0) {
                    jLongValue = 0;
                }
                j3 = 250;
                Long l = new Long(el2Var.getDuration());
                long jLongValue2 = l.longValue();
                if (jLongValue2 == -9223372036854775807L || jLongValue2 <= 0) {
                    l = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z3 = el2Var.i() == 3;
                float fA = v62.A(th6Var.q.h(), 0.25f, 2.0f);
                boolean z4 = l != null && jLongValue >= l.longValue() - 200;
                el2Var.V(zE && !z4);
                if (l == null || !z4) {
                    long jK0 = el2Var.K0() - jLongValue;
                    if (!zE) {
                        if (Math.abs(jK0) > 250) {
                            el2Var.m1(jLongValue);
                        }
                        if (el2Var.d().a != fA) {
                            el2Var.b(new cg6(fA));
                        }
                    } else if (Math.abs(jK0) > 350) {
                        long j8 = jLongValue;
                        if (jCurrentTimeMillis - j > (z3 ? 1500 : 4000)) {
                            el2Var.m1(j8 + (z3 ? 0 : 300));
                            j = jCurrentTimeMillis;
                        }
                        if (el2Var.d().a != fA) {
                            el2Var.b(new cg6(fA));
                        }
                    } else if (Math.abs(jK0) > 100) {
                        float fAbs = (((Math.abs(jK0) - 100) / 250.0f) * 0.05f) + 0.05f;
                        el2Var.b(new cg6(fA * (jK0 < 0 ? fAbs + 1.0f : 1.0f - fAbs)));
                    } else if (el2Var.d().a != fA) {
                        el2Var.b(new cg6(fA));
                    }
                    if (!zE || z3) {
                        j4 = j;
                        j5 = 0;
                        long j9 = !zE ? j3 : 1000L;
                        this.l0 = im1Var;
                        this.i0 = j4;
                        this.j0 = j5;
                        z2 = true;
                        this.k0 = true;
                        objZ0 = s38.z0(j9, this);
                        jm1Var = jm1.X;
                        if (objZ0 != jm1Var) {
                            return jm1Var;
                        }
                        long j10 = j4;
                        j2 = j5;
                        j = j10;
                        if (r55.X(im1Var)) {
                        }
                    } else {
                        if (j2 == 0) {
                            j2 = jCurrentTimeMillis;
                        }
                        if (jCurrentTimeMillis - j2 > 20000) {
                            fc5 fc5Var = this.p0;
                            Log.w("AuvalysVideo", "video of " + fc5Var.a + " stalled");
                            s38.k0(fc5Var, this.r0, false);
                        }
                    }
                } else if (el2Var.K0() < l.longValue() - 400) {
                    el2Var.m1(l.longValue() - 200);
                }
            } else {
                j3 = 250;
                el2Var.V(false);
            }
            long j11 = j2;
            j4 = j;
            j5 = j11;
            if (!zE) {
            }
            this.l0 = im1Var;
            this.i0 = j4;
            this.j0 = j5;
            z2 = true;
            this.k0 = true;
            objZ0 = s38.z0(j9, this);
            jm1Var = jm1.X;
            if (objZ0 != jm1Var) {
            }
        }
        return dj9.a;
    }
}
