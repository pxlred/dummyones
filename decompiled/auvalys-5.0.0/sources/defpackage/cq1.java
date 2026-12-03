package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cq1 extends vt8 implements v13 {
    public long i0;
    public int j0;
    public byte k0;
    public final /* synthetic */ el2 l0;
    public final /* synthetic */ dq1 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq1(el2 el2Var, dq1 dq1Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = el2Var;
        this.m0 = dq1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((cq1) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new cq1(this.l0, this.m0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (defpackage.s38.z0(10, r13) == r8) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0079 -> B:31:0x007c). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long jElapsedRealtime;
        int i;
        byte b = this.k0;
        dj9 dj9Var = dj9.a;
        dq1 dq1Var = this.m0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            jElapsedRealtime = SystemClock.elapsedRealtime() + 1500;
        } else if (b == 1) {
            jElapsedRealtime = this.i0;
            x32.R(obj);
        } else {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.j0;
            jElapsedRealtime = this.i0;
            x32.R(obj);
            i++;
            if (i < 5) {
                el2 el2Var = (el2) dq1Var.c.a();
                dq1Var.n = 0.0f;
                dq1Var.a();
                el2Var.B1();
                if (el2Var.H == 1) {
                    el2Var.l1(el2Var.m0(), 0L, false);
                } else {
                    el2Var.c0();
                }
                dq1Var.k = 0L;
                dq1Var.l = SystemClock.elapsedRealtime();
                dq1Var.g = bq1.h0;
                sj8 sj8Var = yf6.t;
                Boolean bool = Boolean.TRUE;
                sj8Var.getClass();
                sj8Var.n(null, bool);
                return dj9Var;
            }
            float f = i / 4.0f;
            dq1Var.o = f;
            dq1Var.n = 1.0f - f;
            dq1Var.a();
            this.i0 = jElapsedRealtime;
            this.j0 = i;
            this.k0 = (byte) 2;
        }
        do {
            el2 el2Var2 = this.l0;
            if (!el2Var2.h0() && SystemClock.elapsedRealtime() < jElapsedRealtime) {
                this.i0 = jElapsedRealtime;
                this.k0 = (byte) 1;
            } else {
                if (dq1Var.g != bq1.Z) {
                    return dj9Var;
                }
                if (!el2Var2.h0()) {
                    dq1Var.b();
                    return dj9Var;
                }
                i = 1;
                if (i < 5) {
                }
            }
        } while (s38.z0(10L, this) != jm1Var);
        return jm1Var;
    }
}
