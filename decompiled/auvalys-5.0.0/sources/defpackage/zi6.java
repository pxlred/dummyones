package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zi6 {
    public static final rb2 a = new rb2(new ou5((byte) 29), (byte) 1);

    public static final void a(ej6 ej6Var, fc5 fc5Var, lf1 lf1Var, int i) {
        ej6 ej6Var2;
        Object ji6Var;
        wc5 wc5Var;
        Uri uri;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(255777066);
        int i2 = (b33Var.i(fc5Var) ? 32 : 16) | i;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            ek1 ek1Var = null;
            String string = (fc5Var == null || (wc5Var = fc5Var.d) == null || (uri = wc5Var.n) == null) ? null : uri.toString();
            boolean zG = b33Var.g(string) | b33Var.i(context);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                ej6Var2 = ej6Var;
                ji6Var = new ji6((Object) ej6Var2, (Object) string, (Object) context, ek1Var, (byte) 1);
                b33Var.k0(ji6Var);
            } else {
                ji6Var = objP;
                ej6Var2 = ej6Var;
            }
            mj7.W(b33Var, (v13) ji6Var, string);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new sr2();
                b33Var.k0(objP2);
            }
            sr2 sr2Var = (sr2) objP2;
            mp2 mp2Var = l68.c;
            boolean zI = b33Var.i(sr2Var);
            Object objP3 = b33Var.P();
            if (zI || objP3 == zh0Var) {
                objP3 = new g94(sr2Var, (byte) 27);
                b33Var.k0(objP3);
            }
            ll5 ll5VarD = yd5.D(st3.A(mp2Var, (h13) objP3), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
            boolean zI2 = b33Var.i(sr2Var);
            Object objP4 = b33Var.P();
            if (zI2 || objP4 == zh0Var) {
                objP4 = new z66(ej6Var2, sr2Var, (byte) 7);
                b33Var.k0(objP4);
            }
            d6.j(b33Var, y06.K(ll5VarD, (h13) objP4));
        } else {
            ej6Var2 = ej6Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bo4(ej6Var2, fc5Var, i, (byte) 23);
        }
    }

    public static final void b(ej6 ej6Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1885164726);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ej6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new lv(ej6Var, null, (byte) 6);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, ej6Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tx3(ej6Var, i, b);
        }
    }

    public static final float c(float f, float f2, float f3) {
        return wl1.b(f2, f, f3, f);
    }
}
