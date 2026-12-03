package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jf2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ it6 Y;

    public /* synthetic */ jf2(it6 it6Var, byte b) {
        this.X = b;
        this.Y = it6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        il5 il5Var = il5.b;
        zh0 zh0Var = kf1.a;
        it6 it6Var = this.Y;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                kz7.g(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 1:
                ((Integer) obj2).getClass();
                yq6.h(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 2:
                ((Integer) obj2).getClass();
                yq6.b(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 3:
                ((Integer) obj2).getClass();
                yq6.k(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 4:
                ((Integer) obj2).getClass();
                yq6.e(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 5:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String strI = un9.i(R.string.poster_photo_fill, b33Var);
                    boolean zI = b33Var.i(it6Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new iq6(it6Var, (byte) 2);
                        b33Var.k0(objP);
                    }
                    f72.n(strI, null, false, false, null, (f13) objP, b33Var, 0, 30);
                    String strI2 = un9.i(R.string.poster_photo_fit, b33Var);
                    boolean zI2 = b33Var.i(it6Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new iq6(it6Var, (byte) 3);
                        b33Var.k0(objP2);
                    }
                    f72.n(strI2, null, false, false, null, (f13) objP2, b33Var, 0, 30);
                    String strI3 = un9.i(R.string.poster_photo_rotate, b33Var);
                    hl3 hl3Var = vp6.a;
                    boolean zI3 = b33Var.i(it6Var);
                    Object objP3 = b33Var.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new iq6(it6Var, (byte) 4);
                        b33Var.k0(objP3);
                    }
                    f72.n(strI3, hl3Var, false, false, null, (f13) objP3, b33Var, 0, 28);
                    String strI4 = un9.i(R.string.poster_photo_mirror, b33Var);
                    boolean zI4 = b33Var.i(it6Var);
                    Object objP4 = b33Var.P();
                    if (zI4 || objP4 == zh0Var) {
                        objP4 = new iq6(it6Var, (byte) 5);
                        b33Var.k0(objP4);
                    }
                    f72.n(strI4, null, false, false, null, (f13) objP4, b33Var, 0, 30);
                    break;
                }
            case 6:
                ((Integer) obj2).getClass();
                yq6.f(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 7:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    String strI5 = un9.i(R.string.poster_style_reset, b33Var2);
                    it6 it6Var2 = this.Y;
                    boolean zI5 = b33Var2.i(it6Var2);
                    Object objP5 = b33Var2.P();
                    if (zI5 || objP5 == zh0Var) {
                        objP5 = new de(0, it6Var2, it6.class, "resetCardStyle", "resetCardStyle()V", 0, (byte) 24);
                        b33Var2.k0(objP5);
                    }
                    f72.n(strI5, null, false, false, null, (f13) ((h23) objP5), b33Var2, 0, 30);
                    break;
                }
            case 8:
                ((Integer) obj2).getClass();
                yq6.p(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 9:
                ((Integer) obj2).getClass();
                yq6.s(it6Var, (lf1) obj, o42.t0(9));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                yq6.n(it6Var, (lf1) obj, o42.t0(9));
                break;
            case DictionaryEntry.READING /* 11 */:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    String strI6 = un9.i(R.string.poster_rearrange, b33Var3);
                    hl3 hl3Var2 = vp6.a;
                    hl3 hl3VarF = wl1.f(tq1.k, "shuffle");
                    it6 it6Var3 = this.Y;
                    boolean zI6 = b33Var3.i(it6Var3);
                    Object objP6 = b33Var3.P();
                    if (zI6 || objP6 == zh0Var) {
                        objP6 = new de(0, it6Var3, it6.class, "rearrange", "rearrange()V", 0, (byte) 19);
                        b33Var3.k0(objP6);
                    }
                    f72.n(strI6, hl3VarF, false, false, null, (f13) ((h23) objP6), b33Var3, 0, 28);
                    break;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).getClass();
                yq6.c(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 13:
                ((Integer) obj2).getClass();
                tt3.b0(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 14:
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var4.V();
                    break;
                } else {
                    fi3.a(vp6.a(), un9.i(R.string.poster_undo, b33Var4), l68.m(il5Var, 24.0f), ((Boolean) it6Var.q.getValue()).booleanValue() ? -3671307979849728L : -40966145393557504L, b33Var4, 384, 0);
                    break;
                }
            case 15:
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    b33Var5.V();
                    break;
                } else {
                    fi3.a(vp6.b, un9.i(R.string.poster_share, b33Var5), l68.m(il5Var, 24.0f), it6Var.p() ? -40966145393557504L : -3671307979849728L, b33Var5, 384, 0);
                    break;
                }
            case 16:
                ((Integer) obj2).getClass();
                tt3.J(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 17:
                ((Integer) obj2).getClass();
                tt3.Q(it6Var, (lf1) obj, o42.t0(9));
                break;
            case 18:
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    b33Var6.V();
                    break;
                } else {
                    it6 it6Var4 = this.Y;
                    boolean zI7 = b33Var6.i(it6Var4);
                    Object objP7 = b33Var6.P();
                    if (zI7 || objP7 == zh0Var) {
                        de deVar = new de(0, it6Var4, it6.class, "undo", "undo()V", 0, (byte) 25);
                        b33Var6.k0(deVar);
                        objP7 = deVar;
                    }
                    ah.f((f13) ((h23) objP7), null, ((Boolean) it6Var4.q.getValue()).booleanValue(), null, null, null, rw.Y(-169800983, new jf2(it6Var4, (byte) 14), b33Var6), b33Var6, 1572864, 58);
                    boolean zI8 = b33Var6.i(it6Var4);
                    Object objP8 = b33Var6.P();
                    if (zI8 || objP8 == zh0Var) {
                        de deVar2 = new de(0, it6Var4, it6.class, "openSheet", "openSheet()V", 0, (byte) 26);
                        b33Var6.k0(deVar2);
                        objP8 = deVar2;
                    }
                    ah.f((f13) ((h23) objP8), null, !it6Var4.p(), null, null, null, rw.Y(1502334034, new jf2(it6Var4, (byte) 15), b33Var6), b33Var6, 1572864, 58);
                    d6.j(b33Var6, l68.o(il5Var, 4.0f));
                    boolean z = it6Var4.t() instanceof ip6;
                    ll5 ll5VarH = bi1.h(rr5.B(l68.h(il5Var, 42.0f), hk7.a(50)), ((p81) w58.a((it6Var4.p() || z) ? -32207319802576896L : -4294967296L, null, "save", b33Var6, 384, 10).getValue()).a, oz.z);
                    boolean z2 = !it6Var4.p();
                    boolean zI9 = b33Var6.i(it6Var4);
                    Object objP9 = b33Var6.P();
                    if (zI9 || objP9 == zh0Var) {
                        de deVar3 = new de(0, it6Var4, it6.class, "openSheet", "openSheet()V", 0, (byte) 27);
                        b33Var6.k0(deVar3);
                        objP9 = deVar3;
                    }
                    ll5 ll5VarH0 = rr5.h0(eh9.Z(ll5VarH, z2, null, null, (f13) ((h23) objP9), 14), 20.0f, 0.0f, 2);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var6.U);
                    sb6 sb6VarM = b33Var6.m();
                    ll5 ll5VarB = bi1.B(b33Var6, ll5VarH0);
                    ff1.l.getClass();
                    b33Var6.e0();
                    if (b33Var6.T) {
                        b33Var6.l(p74.W0);
                    } else {
                        b33Var6.n0();
                    }
                    nl8.B(b33Var6, t.O0, b85VarC);
                    nl8.B(b33Var6, t.N0, sb6VarM);
                    nl8.B(b33Var6, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var6);
                    nl8.B(b33Var6, t.M0, ll5VarB);
                    z69.b(un9.i(z ? R.string.poster_saving : R.string.poster_save, b33Var6), null, -68948110730067968L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var6.k(i89.b)).k, 0L, hk8.h(16), ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var6, 0, 0, 131066);
                    b33Var6.q(true);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                v62.n(it6Var, (lf1) obj, o42.t0(9));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ jf2(it6 it6Var, int i, byte b) {
        this.X = b;
        this.Y = it6Var;
    }
}
