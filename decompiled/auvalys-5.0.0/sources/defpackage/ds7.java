package defpackage;

import ai.onnxruntime.R;
import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ds7 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ ds7(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        h13 h13Var;
        long j;
        byte b = this.X;
        byte b2 = 7;
        il5 il5Var = il5.b;
        zh0 zh0Var = kf1.a;
        boolean z = true;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                sp5 sp5Var = (sp5) obj5;
                ny3 ny3Var = (ny3) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ps7.j(sp5Var, ny3Var, r55.a0(sp5Var instanceof oc9 ? (oc9) sp5Var : null), b33Var, 0);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            case 1:
                hh7 hh7Var = (hh7) obj5;
                tr7 tr7Var = (tr7) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Exception exc = ((eh7) hh7Var).a;
                    boolean zI = b33Var2.i(tr7Var);
                    Object objP = b33Var2.P();
                    if (zI || objP == zh0Var) {
                        objP = new ir6(0, tr7Var, tr7.class, "retry", "retry()V", 0, (byte) 7);
                        b33Var2.k0(objP);
                    }
                    r55.p(exc, (f13) ((h23) objP), null, b33Var2, 0);
                    break;
                } else {
                    b33Var2.V();
                    break;
                }
            case 2:
                f13 f13Var = (f13) obj5;
                h13 h13Var2 = (h13) obj4;
                ((Integer) obj3).getClass();
                b33 b33Var3 = (b33) ((lf1) obj2);
                b33Var3.b0(759876635);
                Object objP2 = b33Var3.P();
                Object obj6 = objP2;
                if (objP2 == zh0Var) {
                    j12 j12VarB = o98.b(f13Var);
                    b33Var3.k0(j12VarB);
                    obj6 = j12VarB;
                }
                pj8 pj8Var = (pj8) obj6;
                Object objP3 = b33Var3.P();
                Object obj7 = objP3;
                if (objP3 == zh0Var) {
                    dy5 dy5Var = (dy5) pj8Var.getValue();
                    long j2 = dy5Var.a;
                    um umVar = new um(dy5Var, mv7.b, new dy5(mv7.c), 8);
                    b33Var3.k0(umVar);
                    obj7 = umVar;
                }
                um umVar2 = (um) obj7;
                boolean zI2 = b33Var3.i(umVar2);
                Object objP4 = b33Var3.P();
                Object obj8 = objP4;
                if (zI2 || objP4 == zh0Var) {
                    ys5 ys5Var = new ys5(pj8Var, umVar2, (ek1) null);
                    b33Var3.k0(ys5Var);
                    obj8 = ys5Var;
                }
                mj7.W(b33Var3, (v13) obj8, dj9Var);
                ro roVar = umVar2.d;
                boolean zG = b33Var3.g(roVar);
                Object objP5 = b33Var3.P();
                if (zG || objP5 == zh0Var) {
                    objP5 = new hq(roVar, (byte) 7);
                    b33Var3.k0(objP5);
                }
                ll5 ll5Var = (ll5) h13Var2.b((f13) objP5);
                b33Var3.q(false);
                break;
            case 3:
                iq2 iq2Var = (iq2) obj5;
                ce1 ce1Var = (ce1) obj4;
                d72 d72Var = (d72) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).d(d72Var.X) ? 4 : 2;
                }
                b33 b33Var4 = (b33) lf1Var3;
                if (b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    st3.e(new zz6[]{am7.a.a(iq2Var), am7.b.a(d72Var)}, rw.Y(-745638621, new xh2(ce1Var, (byte) 8), b33Var4), b33Var4, 48);
                    break;
                } else {
                    b33Var4.V();
                    break;
                }
            case 4:
                List list = (List) obj5;
                String str = ((s28) obj4).a;
                ll5 ll5Var2 = (ll5) obj;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ll5Var2.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((b33) lf1Var4).g(ll5Var2) ? 4 : 2;
                }
                b33 b33Var5 = (b33) lf1Var4;
                if (b33Var5.S(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    if (list.size() >= 2) {
                        b33Var5.b0(2026174344);
                        o42.v(list, ll5Var2, hk7.b(10.0f), str, null, 0.0f, b33Var5, (iIntValue4 << 3) & 112, 48);
                    } else {
                        b33Var5.b0(2026176380);
                        o42.g((String) i81.L0(list), ll5Var2, hk7.b(10.0f), str, false, b33Var5, (iIntValue4 << 3) & 112, 16);
                    }
                    b33Var5.q(false);
                    break;
                } else {
                    b33Var5.V();
                    break;
                }
            case 5:
                Spannable spannable = (Spannable) obj5;
                qj qjVar = (qj) obj4;
                ke8 ke8Var = (ke8) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                int iIntValue6 = ((Integer) obj3).intValue();
                aw2 aw2Var = ke8Var.f;
                ax2 ax2Var = ke8Var.c;
                if (ax2Var == null) {
                    ax2Var = ax2.i0;
                }
                ww2 ww2Var = ke8Var.d;
                int i = ww2Var != null ? ww2Var.a : 0;
                xw2 xw2Var = ke8Var.e;
                int i2 = xw2Var != null ? xw2Var.a : 65535;
                rj rjVar = (rj) qjVar.Y;
                qh9 qh9VarB = ((bw2) rjVar.i0).b(aw2Var, ax2Var, i, i2);
                if (qh9VarB instanceof ph9) {
                    Object obj9 = ((ph9) qh9VarB).X;
                    obj9.getClass();
                    typeface = (Typeface) obj9;
                } else {
                    z44 z44Var = new z44(qh9VarB, rjVar.n0);
                    rjVar.n0 = z44Var;
                    Object obj10 = z44Var.h0;
                    obj10.getClass();
                    typeface = (Typeface) obj10;
                }
                spannable.setSpan(new dw2(typeface, (byte) 1), iIntValue5, iIntValue6, 33);
                break;
            case 6:
                wp7 wp7Var = (wp7) obj5;
                in8 in8Var = (in8) obj4;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var6 = (b33) lf1Var5;
                if (b33Var6.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    kn8.h(wp7Var, in8Var, b33Var6, 8);
                    break;
                } else {
                    b33Var6.V();
                    break;
                }
            case 7:
                nv8 nv8Var = (nv8) obj5;
                u55 u55Var = (u55) obj4;
                la1 la1Var = (la1) obj;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                la1Var.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((b33) lf1Var6).g(la1Var) ? 4 : 2;
                }
                b33 b33Var7 = (b33) lf1Var6;
                if (b33Var7.S(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    String name = nv8Var.c.getName();
                    name.getClass();
                    z69.b(un9.j(R.string.sync_backup_where, new Object[]{name}, b33Var7), null, ((k76) b33Var7.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var7.k(i89.b)).e, b33Var7, 0, 0, 131066);
                    String strK = wl1.k(12.0f, R.string.sync_backup_save_copy, b33Var7, b33Var7, il5Var);
                    boolean zI3 = b33Var7.i(u55Var) | ((iIntValue8 & 14) == 4) | b33Var7.i(nv8Var);
                    Object objP6 = b33Var7.P();
                    if (zI3 || objP6 == zh0Var) {
                        objP6 = new w78(la1Var, u55Var, nv8Var, b2);
                        b33Var7.k0(objP6);
                    }
                    eh9.L(strK, false, (f13) objP6, b33Var7, 48);
                    break;
                } else {
                    b33Var7.V();
                    break;
                }
            case 8:
                k76 k76Var = (k76) obj5;
                zq5 zq5Var = (zq5) obj4;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var8 = (b33) lf1Var7;
                if (b33Var8.S(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 32.0f, 24.0f);
                    ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var8, 48);
                    int iHashCode = Long.hashCode(b33Var8.U);
                    sb6 sb6VarM = b33Var8.m();
                    ll5 ll5VarB = bi1.B(b33Var8, ll5VarG0);
                    ff1.l.getClass();
                    b33Var8.e0();
                    if (b33Var8.T) {
                        b33Var8.l(p74.W0);
                    } else {
                        b33Var8.n0();
                    }
                    nl8.B(b33Var8, t.O0, ka1VarA);
                    nl8.B(b33Var8, t.N0, sb6VarM);
                    nl8.B(b33Var8, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var8);
                    nl8.B(b33Var8, t.M0, ll5VarB);
                    z69.b(un9.i(R.string.temu_waiting_friends, b33Var8), null, k76Var.e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var8.k(i89.b)).c, b33Var8, 0, 0, 130042);
                    String strK2 = wl1.k(16.0f, R.string.temu_menu_invite, b33Var8, b33Var8, il5Var);
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "add");
                    Object objP7 = b33Var8.P();
                    if (objP7 == zh0Var) {
                        objP7 = new xm8(zq5Var, (byte) 10);
                        b33Var8.k0(objP7);
                    }
                    n62.h(strK2, null, hl3VarF, false, 48.0f, (f13) objP7, b33Var8, 221184, 10);
                    b33Var8.q(true);
                    break;
                } else {
                    b33Var8.V();
                    break;
                }
            case 9:
                o59 o59Var = (o59) obj5;
                aq5 aq5Var = (aq5) obj4;
                ((Integer) obj3).getClass();
                b33 b33Var9 = (b33) ((lf1) obj2);
                b33Var9.b0(-102778667);
                Object objP8 = b33Var9.P();
                Object obj11 = objP8;
                if (objP8 == zh0Var) {
                    im1 im1VarS0 = mj7.s0(b33Var9);
                    b33Var9.k0(im1VarS0);
                    obj11 = im1VarS0;
                }
                im1 im1Var = (im1) obj11;
                Object objP9 = b33Var9.P();
                Object obj12 = objP9;
                if (objP9 == zh0Var) {
                    e86 e86VarN = n62.N(null);
                    b33Var9.k0(e86VarN);
                    obj12 = e86VarN;
                }
                zq5 zq5Var2 = (zq5) obj12;
                zq5 zq5VarT = n62.T(o59Var, b33Var9);
                boolean zG2 = b33Var9.g(aq5Var);
                Object objP10 = b33Var9.P();
                Object obj13 = objP10;
                if (zG2 || objP10 == zh0Var) {
                    rm8 rm8Var = new rm8((Object) zq5Var2, (Object) aq5Var, (byte) 12);
                    b33Var9.k0(rm8Var);
                    obj13 = rm8Var;
                }
                mj7.R(aq5Var, (h13) obj13, b33Var9);
                boolean zI4 = b33Var9.i(im1Var) | b33Var9.g(aq5Var) | b33Var9.g(zq5VarT);
                Object objP11 = b33Var9.P();
                Object obj14 = objP11;
                if (zI4 || objP11 == zh0Var) {
                    tk1 tk1Var = new tk1(im1Var, zq5Var2, aq5Var, zq5VarT);
                    b33Var9.k0(tk1Var);
                    obj14 = tk1Var;
                }
                ll5 ll5VarB2 = xt8.b(il5Var, aq5Var, (PointerInputEventHandler) obj14);
                b33Var9.q(false);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                List<String> list2 = (List) obj5;
                ln9 ln9Var = (ln9) obj4;
                lf1 lf1Var8 = (lf1) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((ut2) obj).getClass();
                b33 b33Var10 = (b33) lf1Var8;
                if (b33Var10.S(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    for (String str2 : list2) {
                        boolean zG3 = b33Var10.g(ln9Var) | b33Var10.g(str2);
                        Object objP12 = b33Var10.P();
                        if (zG3 || objP12 == zh0Var) {
                            objP12 = new w78(ln9Var, str2, (byte) 23);
                            b33Var10.k0(objP12);
                        }
                        c0a.c(str2, (f13) objP12, b33Var10, 0);
                    }
                    break;
                } else {
                    b33Var10.V();
                    break;
                }
            default:
                Integer num = (Integer) obj5;
                h13 h13Var3 = (h13) obj4;
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((ut2) obj).getClass();
                b33 b33Var11 = (b33) lf1Var9;
                if (b33Var11.S(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    String strI = un9.i(R.string.widget_accent_from_cover, b33Var11);
                    boolean z2 = num == null;
                    boolean zG4 = b33Var11.g(h13Var3);
                    Object objP13 = b33Var11.P();
                    if (zG4 || objP13 == zh0Var) {
                        objP13 = new ep1(h13Var3, (byte) 20);
                        b33Var11.k0(objP13);
                    }
                    nc1.b(strI, z2, (f13) objP13, b33Var11, 0);
                    Iterator it = ky9.q.iterator();
                    while (it.hasNext()) {
                        int iIntValue12 = ((Number) it.next()).intValue();
                        boolean z3 = (num != null && num.intValue() == iIntValue12) ? z : false;
                        ll5 ll5VarM = l68.m(il5Var, 34.0f);
                        fk7 fk7Var = hk7.a;
                        boolean z4 = z;
                        ll5 ll5VarH = bi1.h(rr5.B(ll5VarM, fk7Var), iIntValue12 << 32, oz.z);
                        float f = z3 ? 3.0f : 1.0f;
                        if (z3) {
                            b33Var11.b0(1932550040);
                            h13Var = h13Var3;
                            j = ((k76) b33Var11.k(i89.a)).e;
                        } else {
                            h13Var = h13Var3;
                            b33Var11.b0(1932550680);
                            j = ((k76) b33Var11.k(i89.a)).d;
                        }
                        b33Var11.q(false);
                        ll5 ll5VarJ = bi1.j(ll5VarH, f, j, fk7Var);
                        h13Var3 = h13Var;
                        boolean zG5 = b33Var11.g(h13Var3) | b33Var11.e(iIntValue12);
                        Object objP14 = b33Var11.P();
                        if (zG5 || objP14 == zh0Var) {
                            objP14 = new an3(h13Var3, iIntValue12, (byte) 5);
                            b33Var11.k0(objP14);
                        }
                        de0.a(eh9.Z(ll5VarJ, false, null, null, (f13) objP14, 15), b33Var11, 0);
                        z = z4;
                    }
                    break;
                } else {
                    b33Var11.V();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
