package defpackage;

import ai.onnxruntime.R;
import android.content.res.Resources;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wv4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;

    public /* synthetic */ wv4(wp7 wp7Var, byte b) {
        this.X = b;
        this.Y = wp7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Resources.NotFoundException {
        byte b = this.X;
        zh0 zh0Var = kf1.a;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                d6.f(wp7Var, lf1Var, o42.t0(9));
                break;
            case 1:
                num.getClass();
                d6.f(wp7Var, lf1Var, o42.t0(9));
                break;
            case 2:
                num.getClass();
                d6.f(wp7Var, lf1Var, o42.t0(9));
                break;
            case 3:
                num.getClass();
                d6.f(wp7Var, lf1Var, o42.t0(9));
                break;
            case 4:
                num.getClass();
                bi1.d(wp7Var, lf1Var, o42.t0(9));
                break;
            case 5:
                num.getClass();
                s55.l(wp7Var, lf1Var, o42.t0(9));
                break;
            case 6:
                num.getClass();
                s55.l(wp7Var, lf1Var, o42.t0(9));
                break;
            case 7:
                num.getClass();
                s55.l(wp7Var, lf1Var, o42.t0(9));
                break;
            case 8:
                num.getClass();
                s55.l(wp7Var, lf1Var, o42.t0(9));
                break;
            case 9:
                num.getClass();
                eh9.B(wp7Var, lf1Var, o42.t0(9));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                num.getClass();
                l6a.h(wp7Var, lf1Var, o42.t0(9));
                break;
            case DictionaryEntry.READING /* 11 */:
                num.getClass();
                l6a.h(wp7Var, lf1Var, o42.t0(9));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                num.getClass();
                ps7.q(wp7Var, lf1Var, o42.t0(9));
                break;
            case 13:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String strI = un9.i(R.string.search_moods, b33Var);
                    boolean zI = b33Var.i(wp7Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new i8(wp7Var, (byte) 12);
                        b33Var.k0(objP);
                    }
                    g76 g76Var = new g76(strI, (f13) objP);
                    String strI2 = un9.i(R.string.search_charts, b33Var);
                    boolean zI2 = b33Var.i(wp7Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new i8(wp7Var, (byte) 13);
                        b33Var.k0(objP2);
                    }
                    g76 g76Var2 = new g76(strI2, (f13) objP2);
                    String strI3 = un9.i(R.string.search_new_releases, b33Var);
                    boolean zI3 = b33Var.i(wp7Var);
                    Object objP3 = b33Var.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new i8(wp7Var, (byte) 14);
                        b33Var.k0(objP3);
                    }
                    ps7.v(r55.Z(g76Var, g76Var2, new g76(strI3, (f13) objP3)), b33Var, 0);
                    break;
                }
            case 14:
                int iIntValue2 = num.intValue();
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    boolean zI4 = b33Var2.i(wp7Var);
                    Object objP4 = b33Var2.P();
                    if (zI4 || objP4 == zh0Var) {
                        objP4 = new i8(wp7Var, (byte) 17);
                        b33Var2.k0(objP4);
                    }
                    mj7.V("pc_sync", R.string.sync_title, (f13) objP4, b33Var2, 6);
                    break;
                }
            case 15:
                num.getClass();
                l6a.j(wp7Var, lf1Var, o42.t0(9));
                break;
            case 16:
                num.getClass();
                l6a.j(wp7Var, lf1Var, o42.t0(9));
                break;
            case 17:
                num.getClass();
                oz.C(wp7Var, lf1Var, o42.t0(9));
                break;
            case 18:
                num.getClass();
                oz.N(wp7Var, lf1Var, o42.t0(9));
                break;
            case 19:
                num.getClass();
                tt3.Z(wp7Var, lf1Var, o42.t0(9));
                break;
            case 20:
                num.getClass();
                r55.t(wp7Var, lf1Var, o42.t0(9));
                break;
            case 21:
                num.getClass();
                ih8.a(wp7Var, lf1Var, o42.t0(9));
                break;
            case 22:
                num.getClass();
                s55.n(wp7Var, lf1Var, o42.t0(9));
                break;
            case 23:
                num.getClass();
                f72.v(wp7Var, lf1Var, o42.t0(9));
                break;
            case 24:
                num.getClass();
                hl8.f(wp7Var, lf1Var, o42.t0(9));
                break;
            case 25:
                num.getClass();
                kn8.b(wp7Var, lf1Var, o42.t0(9));
                break;
            case 26:
                num.getClass();
                kn8.f(wp7Var, il5Var, lf1Var, o42.t0(9));
                break;
            case 27:
                num.getClass();
                kn8.f(wp7Var, il5Var, lf1Var, o42.t0(9));
                break;
            case 28:
                num.getClass();
                eh9.H(wp7Var, lf1Var, o42.t0(9));
                break;
            default:
                num.getClass();
                rw.l(wp7Var, lf1Var, o42.t0(9));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ wv4(wp7 wp7Var, int i, byte b) {
        this.X = b;
        this.Y = wp7Var;
    }
}
