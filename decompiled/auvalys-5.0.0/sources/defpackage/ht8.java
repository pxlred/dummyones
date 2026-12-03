package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ht8 {
    public static final rb2 a = new rb2(new zg8((byte) 13), (byte) 0);

    public static final void a(final ll5 ll5Var, final p08 p08Var, final long j, long j2, final float f, final ce1 ce1Var, lf1 lf1Var, int i, int i2) {
        long jA = (i2 & 8) != 0 ? f91.a(j, lf1Var) : j2;
        b33 b33Var = (b33) lf1Var;
        rb2 rb2Var = a;
        final float f2 = 0.0f + ((d72) b33Var.k(rb2Var)).X + 0.0f;
        st3.e(new zz6[]{yi1.a.a(new p81(jA)), rb2Var.a(new d72(f2))}, rw.Y(421772006, new v13() { // from class: dt8
            @Override // defpackage.v13
            public final Object l(Object obj, Object obj2) {
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                boolean zS = b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2);
                dj9 dj9Var = dj9.a;
                if (!zS) {
                    b33Var2.V();
                    return dj9Var;
                }
                ll5 ll5VarB = ht8.b(ll5Var, p08Var, ht8.c(j, f2, b33Var2), null, ((r02) b33Var2.k(jg1.i)).D0(f));
                Object objP = b33Var2.P();
                zh0 zh0Var = kf1.a;
                if (objP == zh0Var) {
                    objP = new hg8((byte) 21);
                    b33Var2.k0(objP);
                }
                ll5 ll5VarB2 = nw7.b(ll5VarB, false, (h13) objP);
                Object objP2 = b33Var2.P();
                if (objP2 == zh0Var) {
                    objP2 = io1.f;
                    b33Var2.k0(objP2);
                }
                ll5 ll5VarB3 = xt8.b(ll5VarB2, dj9Var, (PointerInputEventHandler) objP2);
                b85 b85VarC = de0.c(t.j0, true);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarB3);
                ff1.l.getClass();
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(p74.W0);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, t.O0, b85VarC);
                nl8.B(b33Var2, t.N0, sb6VarM);
                nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var2);
                nl8.B(b33Var2, t.M0, ll5VarB4);
                um2.p(0, ce1Var, b33Var2, true);
                return dj9Var;
            }
        }, b33Var), b33Var, 56);
    }

    public static final ll5 b(ll5 ll5Var, p08 p08Var, long j, rd0 rd0Var, float f) {
        p08 p08Var2;
        ll5 ll5VarD;
        ll5 qd0Var = il5.b;
        if (f > 0.0f) {
            p08Var2 = p08Var;
            ll5VarD = yd5.D(qd0Var, 0.0f, 0.0f, 0.0f, f, 0.0f, p08Var2, false, 1042399);
        } else {
            p08Var2 = p08Var;
            ll5VarD = qd0Var;
        }
        ll5 ll5VarC = ll5Var.c(ll5VarD);
        if (rd0Var != null) {
            qd0Var = new qd0(rd0Var.a, rd0Var.b, p08Var2);
        }
        return rr5.B(bi1.h(ll5VarC.c(qd0Var), j, p08Var2), p08Var2);
    }

    public static final long c(long j, float f, b33 b33Var) {
        float f2;
        float f3;
        b91 b91Var = ((h75) b33Var.k(j75.b)).a;
        boolean zBooleanValue = ((Boolean) b33Var.k(f91.a)).booleanValue();
        long j2 = b91Var.p;
        if (!di9.a(j, j2) || !zBooleanValue) {
            return j;
        }
        float f4 = 0.0f;
        if (d72.b(f, 0.0f)) {
            return j2;
        }
        long jB = p81.b(p81.c(b91Var.t, ((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f), p81.f(j2));
        float fD = p81.d(j2);
        float fD2 = p81.d(jB);
        float f5 = 1.0f - fD2;
        float f6 = (fD * f5) + fD2;
        float fH = p81.h(jB);
        float fH2 = p81.h(j2);
        if (f6 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fH2 * fD) * f5) + (fH * fD2)) / f6;
        }
        float fG = p81.g(jB);
        float fG2 = p81.g(j2);
        if (f6 == 0.0f) {
            f3 = 0.0f;
        } else {
            f3 = (((fG2 * fD) * f5) + (fG * fD2)) / f6;
        }
        float fE = p81.e(jB);
        float fE2 = p81.e(j2);
        if (f6 != 0.0f) {
            f4 = (((fE2 * fD) * f5) + (fE * fD2)) / f6;
        }
        return k75.n(f2, f3, f4, f6, p81.f(j2));
    }
}
