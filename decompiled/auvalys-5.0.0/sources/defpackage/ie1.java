package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie1 implements x13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ ie1(byte b) {
        this.X = b;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        hl3 hl3VarX;
        byte b = this.X;
        do3 do3Var = p74.W0;
        int i = 2;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        int i2 = 0;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    z69.b(un9.i(R.string.sound_eq_reset, b33Var), null, ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).k, b33Var, 0, 0, 131066);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    mi2.h(R.string.sound_eq_profiles, 30.7f, 9.8f, b33Var2, 432);
                    break;
                }
            case 2:
                boolean z = false;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                if ((iIntValue3 & 17) != 16) {
                    z = true;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, z)) {
                    b33Var3.V();
                    break;
                } else {
                    z69.b(un9.i(R.string.sound_eq_profiles_empty, b33Var3), rr5.h0(il5Var, 24.0f, 0.0f, 2), ((k76) b33Var3.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(i89.b)).e, b33Var3, 48, 0, 131064);
                    break;
                }
            case 3:
                boolean z2 = false;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                if ((iIntValue4 & 17) != 16) {
                    z2 = true;
                }
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, z2)) {
                    b33Var4.V();
                    break;
                } else {
                    z69.b(un9.i(R.string.sound_eq_autoeq_no_results, b33Var4), rr5.g0(il5Var, 20.0f, 16.0f), ((k76) b33Var4.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(i89.b)).d, b33Var4, 48, 0, 131064);
                    break;
                }
            case 4:
                boolean z3 = false;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                if ((iIntValue5 & 17) != 16) {
                    z3 = true;
                }
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, z3)) {
                    b33Var5.V();
                    break;
                } else {
                    e86 e86Var = di3.a;
                    if (di3.b() != gi3.Z || (hl3VarX = n62.x("replay")) == null) {
                        hl3VarX = tq1.s;
                    }
                    fi3.a(hl3VarX, null, l68.m(il5Var, 18.0f), 0L, b33Var5, 432, 8);
                    z69.b(fo0.n(6.0f, R.string.retry, b33Var5, b33Var5, il5Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var5.k(i89.b)).k, b33Var5, 0, 0, 131070);
                    break;
                }
                break;
            case 5:
                boolean z4 = false;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                if ((iIntValue6 & 17) != 16) {
                    z4 = true;
                }
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, z4)) {
                    b33Var6.V();
                    break;
                } else {
                    e86 e86Var2 = di3.a;
                    fi3.a(wl1.f(null, "copy"), null, l68.m(il5Var, 18.0f), 0L, b33Var6, 432, 8);
                    z69.b(fo0.n(6.0f, R.string.look_copy, b33Var6, b33Var6, il5Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var6.k(i89.b)).k, b33Var6, 0, 0, 131070);
                    break;
                }
            case 6:
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    b33Var7.V();
                    break;
                } else {
                    int i3 = 0;
                    while (i3 < i) {
                        el7 el7VarA = cl7.a(rw.c, t.s0, b33Var7, i2);
                        int iHashCode = Long.hashCode(b33Var7.U);
                        sb6 sb6VarM = b33Var7.m();
                        ll5 ll5VarB = bi1.B(b33Var7, il5Var);
                        ff1.l.getClass();
                        b33Var7.e0();
                        if (b33Var7.T) {
                            b33Var7.l(do3Var);
                        } else {
                            b33Var7.n0();
                        }
                        nl8.B(b33Var7, ne1Var4, el7VarA);
                        nl8.B(b33Var7, ne1Var3, sb6VarM);
                        nl8.B(b33Var7, ne1Var2, Integer.valueOf(iHashCode));
                        nl8.y(b33Var7);
                        nl8.B(b33Var7, ne1Var, ll5VarB);
                        b33Var7.b0(-939854609);
                        int i4 = 0;
                        while (i4 < i) {
                            e84 e84Var = new e84(1.0f, true);
                            b85 b85VarC = de0.c(t.j0, false);
                            il5 il5Var2 = il5Var;
                            int iHashCode2 = Long.hashCode(b33Var7.U);
                            sb6 sb6VarM2 = b33Var7.m();
                            ll5 ll5VarB2 = bi1.B(b33Var7, e84Var);
                            ff1.l.getClass();
                            b33Var7.e0();
                            if (b33Var7.T) {
                                b33Var7.l(do3Var);
                            } else {
                                b33Var7.n0();
                            }
                            nl8.B(b33Var7, ne1Var4, b85VarC);
                            nl8.B(b33Var7, ne1Var3, sb6VarM2);
                            nl8.B(b33Var7, ne1Var2, Integer.valueOf(iHashCode2));
                            nl8.y(b33Var7);
                            nl8.B(b33Var7, ne1Var, ll5VarB2);
                            gf8.k(null, b33Var7, 0);
                            b33Var7.q(true);
                            i4++;
                            il5Var = il5Var2;
                            i = 2;
                        }
                        b33Var7.q(false);
                        b33Var7.q(true);
                        i3++;
                        i = 4;
                        i2 = 0;
                        i = 2;
                    }
                    break;
                }
            case 7:
                lf1 lf1Var8 = (lf1) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var8 = (b33) lf1Var8;
                if (!b33Var8.S(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    b33Var8.V();
                    break;
                }
                break;
            case 8:
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((oe0) obj).getClass();
                b33 b33Var9 = (b33) lf1Var9;
                if (!b33Var9.S(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    b33Var9.V();
                    break;
                }
                break;
            case 9:
                lf1 lf1Var10 = (lf1) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var10 = (b33) lf1Var10;
                if (!b33Var10.S(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    b33Var10.V();
                    break;
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                lf1 lf1Var11 = (lf1) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var11 = (b33) lf1Var11;
                if (!b33Var11.S(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    b33Var11.V();
                    break;
                } else {
                    a52.b(0, b33Var11);
                    break;
                }
            case DictionaryEntry.READING /* 11 */:
                yz7 yz7Var = (yz7) obj;
                lf1 lf1Var12 = (lf1) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                yz7Var.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= (iIntValue12 & 8) == 0 ? ((b33) lf1Var12).g(yz7Var) : ((b33) lf1Var12).i(yz7Var) ? 4 : 2;
                }
                b33 b33Var12 = (b33) lf1Var12;
                if (!b33Var12.S(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    b33Var12.V();
                    break;
                } else {
                    ky3.d(yz7Var, b33Var12, (iIntValue12 & 14) | 8);
                    break;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                lf1 lf1Var13 = (lf1) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var13 = (b33) lf1Var13;
                if (!b33Var13.S(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    b33Var13.V();
                    break;
                } else {
                    z69.b(un9.i(R.string.island_cancel, b33Var13), null, ((k76) b33Var13.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b33Var13, 0, 0, 262138);
                    break;
                }
            case 13:
                lf1 lf1Var14 = (lf1) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var14 = (b33) lf1Var14;
                if (!b33Var14.S(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    b33Var14.V();
                    break;
                } else {
                    z69.b(un9.i(R.string.island_ok, b33Var14), null, ((k76) b33Var14.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b33Var14, 0, 0, 262138);
                    break;
                }
            case 14:
                lf1 lf1Var15 = (lf1) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var15 = (b33) lf1Var15;
                if (!b33Var15.S(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    b33Var15.V();
                    break;
                }
                break;
            case 15:
                lf1 lf1Var16 = (lf1) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var16 = (b33) lf1Var16;
                if (!b33Var16.S(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    b33Var16.V();
                    break;
                }
                break;
            case 16:
                lf1 lf1Var17 = (lf1) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var17 = (b33) lf1Var17;
                if (!b33Var17.S(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    b33Var17.V();
                    break;
                }
                break;
            case 17:
                lf1 lf1Var18 = (lf1) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((oe0) obj).getClass();
                b33 b33Var18 = (b33) lf1Var18;
                if (!b33Var18.S(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    b33Var18.V();
                    break;
                }
                break;
            case 18:
                lf1 lf1Var19 = (lf1) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var19 = (b33) lf1Var19;
                if (!b33Var19.S(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    b33Var19.V();
                    break;
                }
                break;
            case 19:
                lf1 lf1Var20 = (lf1) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var20 = (b33) lf1Var20;
                if (!b33Var20.S(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    b33Var20.V();
                    break;
                } else {
                    o42.j(un9.i(R.string.library_no_results, b33Var20), null, b33Var20, 0);
                    break;
                }
            case 20:
                lf1 lf1Var21 = (lf1) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var21 = (b33) lf1Var21;
                if (!b33Var21.S(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    b33Var21.V();
                    break;
                } else {
                    oz.t(un9.i(R.string.library_empty_channels, b33Var21), b33Var21, 0);
                    break;
                }
            case 21:
                lf1 lf1Var22 = (lf1) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var22 = (b33) lf1Var22;
                if (!b33Var22.S(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    b33Var22.V();
                    break;
                } else {
                    oz.t(un9.i(R.string.library_empty_episodes, b33Var22), b33Var22, 0);
                    break;
                }
            case 22:
                lf1 lf1Var23 = (lf1) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var23 = (b33) lf1Var23;
                if (!b33Var23.S(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    b33Var23.V();
                    break;
                } else {
                    n62.m(un9.i(R.string.live_active, b33Var23), rr5.j0(il5.b, 4.0f, 12.0f, 0.0f, 0.0f, 12), b33Var23, 48);
                    break;
                }
            case 23:
                lf1 lf1Var24 = (lf1) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var24 = (b33) lf1Var24;
                if (!b33Var24.S(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    b33Var24.V();
                    break;
                } else {
                    ll5 ll5VarF0 = rr5.f0(l68.f(il5Var, 1.0f), 24.0f);
                    b85 b85VarC2 = de0.c(t.n0, false);
                    int iHashCode3 = Long.hashCode(b33Var24.U);
                    sb6 sb6VarM3 = b33Var24.m();
                    ll5 ll5VarB3 = bi1.B(b33Var24, ll5VarF0);
                    ff1.l.getClass();
                    b33Var24.e0();
                    if (b33Var24.T) {
                        b33Var24.l(do3Var);
                    } else {
                        b33Var24.n0();
                    }
                    nl8.B(b33Var24, t.O0, b85VarC2);
                    nl8.B(b33Var24, t.N0, sb6VarM3);
                    nl8.B(b33Var24, t.P0, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var24);
                    nl8.B(b33Var24, t.M0, ll5VarB3);
                    r55.g(null, b33Var24, 0);
                    b33Var24.q(true);
                    break;
                }
            case 24:
                lf1 lf1Var25 = (lf1) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var25 = (b33) lf1Var25;
                if (!b33Var25.S(iIntValue25 & 1, (iIntValue25 & 17) != 16)) {
                    b33Var25.V();
                    break;
                } else {
                    dt1.t(un9.i(R.string.social_err_later, b33Var25), b33Var25, 0);
                    break;
                }
            case 25:
                lf1 lf1Var26 = (lf1) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var26 = (b33) lf1Var26;
                if (!b33Var26.S(iIntValue26 & 1, (iIntValue26 & 17) != 16)) {
                    b33Var26.V();
                    break;
                } else {
                    dt1.t(un9.i(R.string.live_active_empty, b33Var26), b33Var26, 0);
                    break;
                }
            case 26:
                lf1 lf1Var27 = (lf1) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var27 = (b33) lf1Var27;
                if (!b33Var27.S(iIntValue27 & 1, (iIntValue27 & 17) != 16)) {
                    b33Var27.V();
                    break;
                } else {
                    o42.j(un9.i(R.string.local_empty, b33Var27), null, b33Var27, 0);
                    break;
                }
            case 27:
                lf1 lf1Var28 = (lf1) obj2;
                int iIntValue28 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var28 = (b33) lf1Var28;
                if (!b33Var28.S(iIntValue28 & 1, (iIntValue28 & 17) != 16)) {
                    b33Var28.V();
                    break;
                } else {
                    st3.i(un9.i(R.string.library_tab_albums, b33Var28), b33Var28, 0);
                    break;
                }
            case 28:
                lf1 lf1Var29 = (lf1) obj2;
                int iIntValue29 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var29 = (b33) lf1Var29;
                if (!b33Var29.S(iIntValue29 & 1, (iIntValue29 & 17) != 16)) {
                    b33Var29.V();
                    break;
                } else {
                    st3.i(un9.i(R.string.library_tab_songs, b33Var29), b33Var29, 0);
                    break;
                }
            default:
                lf1 lf1Var30 = (lf1) obj2;
                int iIntValue30 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var30 = (b33) lf1Var30;
                if (!b33Var30.S(iIntValue30 & 1, (iIntValue30 & 17) != 16)) {
                    b33Var30.V();
                    break;
                } else {
                    o42.j(un9.i(R.string.local_empty, b33Var30), null, b33Var30, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
