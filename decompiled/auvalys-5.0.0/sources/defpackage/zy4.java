package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zy4 {
    public static final zy4 a = new zy4();
    public static final ArrayList b = s22.m0(new wr4((byte) 21));

    public static int b(j78 j78Var) {
        j78Var.getClass();
        int iOrdinal = j78Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.look_slider_default;
        }
        if (iOrdinal == 1) {
            return R.string.look_slider_wavy;
        }
        if (iOrdinal == 2) {
            return R.string.look_slider_slim;
        }
        if (iOrdinal == 3) {
            return R.string.look_slider_squiggly;
        }
        if (iOrdinal == 4) {
            return R.string.look_slider_ios;
        }
        k91.d();
        return 0;
    }

    public final void a(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1222221353);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            aj0 aj0Var = y76.D((Context) b33Var.k(ch.b)).e;
            pj8 pj8VarV1 = aj0Var.v1(cz4.a, b33Var, 0);
            pj8 pj8VarV12 = aj0Var.v1(cz4.j, b33Var, 0);
            pj8 pj8VarV13 = aj0Var.v1(cz4.u, b33Var, 0);
            pj8 pj8VarV14 = aj0Var.v1(cz4.z, b33Var, 0);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var3 = (zq5) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var.k0(objP4);
            }
            k75.l(yz7Var, rw.Y(-1345861702, new jc(yz7Var, aj0Var, pj8VarV1, (zq5) objP4, zq5Var3, pj8VarV14, zq5Var, pj8VarV12, ((e42) pj8VarV1.getValue()) == e42.Y, zq5Var2, pj8VarV13), b33Var), b33Var, (i2 & 14) | 56);
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(-2028421408);
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = new yv4(zq5Var, (byte) 7);
                    b33Var.k0(objP5);
                }
                k75.i((f13) objP5, b33Var, 6);
                z = false;
            } else {
                z = false;
                b33Var.b0(1543485195);
            }
            b33Var.q(z);
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                b33Var.b0(-2028419231);
                Object objP6 = b33Var.P();
                if (objP6 == zh0Var) {
                    objP6 = new yv4(zq5Var2, (byte) 8);
                    b33Var.k0(objP6);
                }
                k75.m((f13) objP6, b33Var, 6);
                z2 = false;
            } else {
                z2 = false;
                b33Var.b0(1543553643);
            }
            b33Var.q(z2);
            if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                b33Var.b0(-2028416994);
                Object objP7 = b33Var.P();
                if (objP7 == zh0Var) {
                    objP7 = new yv4(zq5Var3, (byte) 9);
                    b33Var.k0(objP7);
                }
                k75.h((f13) objP7, b33Var, 6);
                z3 = false;
            } else {
                z3 = false;
                b33Var.b0(1543620107);
            }
            b33Var.q(z3);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(this, yz7Var, i, (byte) 15);
        }
    }
}
