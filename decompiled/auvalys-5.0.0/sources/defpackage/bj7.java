package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class bj7 {
    public static final List a = r55.Z(aj7.Y, aj7.Z, aj7.h0, aj7.i0, aj7.j0, aj7.l0, aj7.k0, aj7.m0, aj7.n0, aj7.o0, aj7.p0, aj7.q0);

    public static final void a(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-233604109);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            aj0 aj0Var = y76.D((Context) b33Var.k(ch.b)).e;
            pj8 pj8VarV1 = aj0Var.v1(p25.p, b33Var, 0);
            k76 k76Var = (k76) b33Var.k(i89.a);
            ux0 ux0VarW = ah.w(k76Var.h, k76Var.g, k76Var.j, b33Var, 56);
            ll5 ll5VarE0 = rr5.e0(st3.N(l68.c, st3.E(b33Var), false, 14), yz7Var.a.h);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarE0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            am7.j(Integer.valueOf(R.string.lyrics_roman_options), 0.0f, rw.Y(917467080, new pt0(aj0Var, (byte) 9), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.lyrics_roman_languages), 0.0f, rw.Y(-901413583, new hx4(pj8VarV1, aj0Var, ux0VarW, (byte) 18), b33Var), b33Var, 384);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w80(yz7Var, i, (byte) 4);
        }
    }
}
