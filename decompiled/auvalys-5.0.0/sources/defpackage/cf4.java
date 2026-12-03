package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cf4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ fh4 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ aj0 h0;
    public final /* synthetic */ pj8 i0;
    public final /* synthetic */ pj8 j0;
    public final /* synthetic */ pj8 k0;

    public /* synthetic */ cf4(fh4 fh4Var, int i, aj0 aj0Var, pj8 pj8Var, pj8 pj8Var2, pj8 pj8Var3, byte b) {
        this.X = b;
        this.Y = fh4Var;
        this.Z = i;
        this.h0 = aj0Var;
        this.i0 = pj8Var;
        this.j0 = pj8Var2;
        this.k0 = pj8Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        byte b2 = 23;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        pj8 pj8Var = this.k0;
        pj8 pj8Var2 = this.j0;
        pj8 pj8Var3 = this.i0;
        aj0 aj0Var = this.h0;
        int i = this.Z;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String strH = un9.h(R.plurals.library_n_albums, i, new Object[]{Integer.valueOf(i)}, b33Var);
                    cd cdVar = (cd) pj8Var.getValue();
                    oe1 oe1Var = new oe1((byte) 29);
                    boolean zBooleanValue = ((Boolean) pj8Var3.getValue()).booleanValue();
                    boolean zI = b33Var.i(aj0Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new fw(aj0Var, (byte) 28);
                        b33Var.k0(objP);
                    }
                    h13 h13Var = (h13) objP;
                    boolean zI2 = b33Var.i(aj0Var) | b33Var.g(pj8Var3);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new gw(aj0Var, pj8Var3, (byte) 11);
                        b33Var.k0(objP2);
                    }
                    f13 f13Var = (f13) objP2;
                    Boolean bool = (Boolean) pj8Var2.getValue();
                    bool.booleanValue();
                    boolean zI3 = b33Var.i(aj0Var) | b33Var.g(pj8Var2);
                    Object objP3 = b33Var.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new gw(aj0Var, pj8Var2, (byte) 12);
                        b33Var.k0(objP3);
                    }
                    oz.H(this.Y, strH, cdVar, cd.Z, oe1Var, zBooleanValue, h13Var, f13Var, bool, (f13) objP3, b33Var, 8, 0);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    String strH2 = un9.h(R.plurals.library_n_artists, i, new Object[]{Integer.valueOf(i)}, b33Var2);
                    jv jvVar = (jv) pj8Var.getValue();
                    oe1 oe1Var2 = new oe1((byte) 24);
                    boolean zBooleanValue2 = ((Boolean) pj8Var3.getValue()).booleanValue();
                    boolean zI4 = b33Var2.i(aj0Var);
                    Object objP4 = b33Var2.P();
                    if (zI4 || objP4 == zh0Var) {
                        objP4 = new fw(aj0Var, (byte) 23);
                        b33Var2.k0(objP4);
                    }
                    h13 h13Var2 = (h13) objP4;
                    boolean zI5 = b33Var2.i(aj0Var) | b33Var2.g(pj8Var3);
                    Object objP5 = b33Var2.P();
                    if (zI5 || objP5 == zh0Var) {
                        objP5 = new gw(aj0Var, pj8Var3, (byte) 5);
                        b33Var2.k0(objP5);
                    }
                    f13 f13Var2 = (f13) objP5;
                    Boolean bool2 = (Boolean) pj8Var2.getValue();
                    bool2.booleanValue();
                    boolean zI6 = b33Var2.i(aj0Var) | b33Var2.g(pj8Var2);
                    Object objP6 = b33Var2.P();
                    if (zI6 || objP6 == zh0Var) {
                        objP6 = new gw(aj0Var, pj8Var2, (byte) 6);
                        b33Var2.k0(objP6);
                    }
                    oz.H(this.Y, strH2, jvVar, jv.Z, oe1Var2, zBooleanValue2, h13Var2, f13Var2, bool2, (f13) objP6, b33Var2, 8, 0);
                    break;
                }
            default:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    String strH3 = un9.h(R.plurals.library_n_playlists, i, new Object[]{Integer.valueOf(i)}, b33Var3);
                    km6 km6Var = (km6) pj8Var.getValue();
                    oe1 oe1Var3 = new oe1(b2);
                    boolean zBooleanValue3 = ((Boolean) pj8Var3.getValue()).booleanValue();
                    boolean zI7 = b33Var3.i(aj0Var);
                    Object objP7 = b33Var3.P();
                    if (zI7 || objP7 == zh0Var) {
                        objP7 = new fw(aj0Var, (byte) 22);
                        b33Var3.k0(objP7);
                    }
                    h13 h13Var3 = (h13) objP7;
                    boolean zI8 = b33Var3.i(aj0Var) | b33Var3.g(pj8Var3);
                    Object objP8 = b33Var3.P();
                    if (zI8 || objP8 == zh0Var) {
                        objP8 = new gw(aj0Var, pj8Var3, (byte) 3);
                        b33Var3.k0(objP8);
                    }
                    f13 f13Var3 = (f13) objP8;
                    Boolean bool3 = (Boolean) pj8Var2.getValue();
                    bool3.booleanValue();
                    boolean zI9 = b33Var3.i(aj0Var) | b33Var3.g(pj8Var2);
                    Object objP9 = b33Var3.P();
                    if (zI9 || objP9 == zh0Var) {
                        objP9 = new gw(aj0Var, pj8Var2, (byte) 4);
                        b33Var3.k0(objP9);
                    }
                    oz.H(this.Y, strH3, km6Var, km6.i0, oe1Var3, zBooleanValue3, h13Var3, f13Var3, bool3, (f13) objP9, b33Var3, 8, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
