package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tq3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ sy5 j0;
    public final /* synthetic */ df7 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tq3(sy5 sy5Var, df7 df7Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = sy5Var;
        this.k0 = df7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((tq3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        df7 df7Var = this.k0;
        sy5 sy5Var = this.j0;
        switch (b) {
            case 0:
                return new tq3(sy5Var, df7Var, ek1Var, (byte) 0);
            case 1:
                return new tq3(sy5Var, df7Var, ek1Var, (byte) 1);
            default:
                return new tq3(sy5Var, df7Var, ek1Var, (byte) 2);
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.t90
    public final Object q(Object obj) throws v4a {
        kg7 kg7VarE;
        byte b = this.i0;
        df7 df7Var = this.k0;
        sy5 sy5Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                try {
                    sy5Var.getClass();
                    kg7VarE = new e77(sy5Var, df7Var, false).e();
                    try {
                        boolean zJ = kg7VarE.j();
                        kg7VarE.close();
                        return Boolean.valueOf(zJ);
                    } finally {
                    }
                } catch (IOException e) {
                    throw new v4a(0, e, u06.m("upload failed: ", e.getMessage()));
                }
            case 1:
                x32.R(obj);
                try {
                    kg7VarE = new e77(sy5Var, df7Var, false).e();
                    try {
                        int i = kg7VarE.h0;
                        if (!kg7VarE.j()) {
                            throw new v4a(i, "upload start answered HTTP " + i);
                        }
                        String strD = kg7.d(kg7VarE, "X-Goog-Upload-URL");
                        if (strD == null) {
                            throw new v4a(i, "upload start gave no address");
                        }
                        String strA = dl9.a(strD);
                        if (strA == null) {
                            throw new v4a(i, "upload start gave an address that is not Google's");
                        }
                        kg7VarE.close();
                        return strA;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } catch (v4a e2) {
                    throw e2;
                } catch (IOException e3) {
                    throw new v4a(0, e3, u06.m("upload start failed: ", e3.getMessage()));
                }
            default:
                x32.R(obj);
                kg7VarE = new e77(sy5Var, df7Var, false).e();
                try {
                    if (!kg7VarE.j()) {
                        throw new y45(kg7VarE.h0);
                    }
                    t77 t77Var = kg7VarE.k0;
                    String strS = t77Var != null ? t77Var.s() : null;
                    if (strS == null) {
                        strS = "";
                    }
                    kg7VarE.close();
                    return strS;
                } finally {
                }
        }
    }
}
