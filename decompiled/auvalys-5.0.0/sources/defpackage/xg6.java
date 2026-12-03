package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class xg6 {
    public static final xz7 a;

    static {
        hl3 hl3Var = tq1.g;
        e86 e86Var = di3.a;
        a = new xz7("sound_playback", pz7.Z, R.string.settings_part_playback, wl1.f(hl3Var, "play"), 10, null, s22.m0(new r46((byte) 29)), dt1.e, 32);
    }

    public static final void a(aj0 aj0Var, du6 du6Var, int i, hl3 hl3Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1076746763);
        int i3 = i2 | (b33Var.g(aj0Var) ? 4 : 2) | (b33Var.g(du6Var) ? 32 : 16) | (b33Var.e(i) ? 256 : 128) | (b33Var.g(hl3Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            am7.c(aj0Var, du6Var, i, fa3.j0, new rf4((byte) 26), hl3Var, false, true, null, null, b33Var, (i3 & 14) | 100663296 | (i3 & 112) | (i3 & 896) | ((i3 << 6) & 458752), 3776);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wg6(aj0Var, du6Var, i, hl3Var, i2, (byte) 1);
        }
    }

    public static final void b(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        yz7 yz7Var2;
        boolean z;
        wp7 wp7Var = yz7Var.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2040826542);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            aj0 aj0Var = wp7Var.a.e;
            Context context = (Context) b33Var.k(ch.b);
            pj8 pj8VarV1 = aj0Var.v1(dg6.e, b33Var, 0);
            pj8 pj8VarV12 = aj0Var.v1(dg6.K, b33Var, 0);
            pj8 pj8VarV13 = aj0Var.v1(dg6.g, b33Var, 0);
            pj8 pj8VarV14 = aj0Var.v1(xd8.d, b33Var, 0);
            pj8 pj8VarV15 = aj0Var.v1(dg6.k, b33Var, 0);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            int i3 = i2;
            ll5 ll5VarE0 = rr5.e0(st3.N(l68.c, st3.E(b33Var), false, 14), wp7Var.h);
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
            yz7Var2 = yz7Var;
            am7.j(Integer.valueOf(R.string.settings_sec_audio), 0.0f, rw.Y(845685635, new z80(aj0Var, context, yz7Var, pj8VarV12, pj8VarV1, pj8VarV14, pj8VarV13), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.output_section), 0.0f, rw.Y(307933676, new pt0(aj0Var, (byte) 7), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.playback_group_queue), 0.0f, rw.Y(-554370485, new pt0(aj0Var, (byte) 8), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.playback_group_sleep), 0.0f, rw.Y(-1416674646, new gh4(aj0Var, pj8VarV15, context, zq5Var, (byte) 27), b33Var), b33Var, 384);
            t.i0.g(yz7Var2, b33Var, 56 | (i3 & 14));
            am7.j(Integer.valueOf(R.string.playback_group_misc), 0.0f, rw.Y(2015988489, new pt0(aj0Var, (byte) 6), b33Var), b33Var, 384);
            d6.j(b33Var, l68.h(il5.b, 16.0f));
            b33Var.q(true);
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(-1565489849);
                Object objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                    objP2 = new o56(zq5Var, (byte) 8);
                    b33Var.k0(objP2);
                }
                y12.u((f13) objP2, b33Var, 6);
                z = false;
            } else {
                z = false;
                b33Var.b0(-1285490284);
            }
            b33Var.q(z);
        } else {
            yz7Var2 = yz7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w80(yz7Var2, i, (byte) 3);
        }
    }

    public static final void c(aj0 aj0Var, du6 du6Var, int i, hl3 hl3Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-962299823);
        int i3 = i2 | (b33Var.g(aj0Var) ? 4 : 2) | (b33Var.g(du6Var) ? 32 : 16) | (b33Var.e(i) ? 256 : 128) | (b33Var.g(hl3Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            am7.c(aj0Var, du6Var, i, xn8.h0, new rf4((byte) 24), hl3Var, false, true, new rf4((byte) 25), null, b33Var, (i3 & 14) | 100663296 | (i3 & 112) | (i3 & 896) | ((i3 << 6) & 458752), 3264);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wg6(aj0Var, du6Var, i, hl3Var, i2, (byte) 0);
        }
    }
}
