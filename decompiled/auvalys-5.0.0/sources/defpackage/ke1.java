package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ke1 implements x13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ ke1(byte b) {
        this.X = b;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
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
                    z69.b(un9.i(R.string.playlists_cover_choose, b33Var), null, ((k76) b33Var.k(i89.a)).h, 0L, ax2.k0, 0L, null, 0L, 0, false, 0, 0, null, b33Var, 1572864, 0, 262074);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    z69.b(un9.i(R.string.playlists_cover_remove, b33Var2), null, ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b33Var2, 0, 0, 262138);
                    break;
                }
            case 2:
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    fi3.a(jl8.g(), null, l68.m(il5Var, 20.0f), 0L, b33Var3, 432, 8);
                    z69.b(fo0.n(8.0f, R.string.core_resync, b33Var3, b33Var3, il5Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(i89.b)).k, b33Var3, 0, 0, 131070);
                    break;
                }
            case 3:
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    b33Var4.V();
                    break;
                } else {
                    fi3.a(mj7.B0(), un9.i(R.string.lyrics_cancel, b33Var4), l68.m(il5Var, 20.0f), 0L, b33Var4, 384, 8);
                    break;
                }
            case 4:
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    b33Var5.V();
                    break;
                } else {
                    fi3.a(o42.R(), null, l68.m(il5Var, 20.0f), 0L, b33Var5, 432, 8);
                    z69.b(fo0.n(8.0f, R.string.lyrics_share, b33Var5, b33Var5, il5Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var5.k(i89.b)).k, b33Var5, 0, 0, 131070);
                    break;
                }
            case 5:
                yz7 yz7Var = (yz7) obj;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                yz7Var.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= (iIntValue6 & 8) == 0 ? ((b33) lf1Var6).g(yz7Var) : ((b33) lf1Var6).i(yz7Var) ? 4 : 2;
                }
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    b33Var6.V();
                    break;
                } else {
                    s35.a.e(yz7Var, b33Var6, 56 | (iIntValue6 & 14));
                    break;
                }
            case 6:
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    b33Var7.V();
                    break;
                } else {
                    z69.b(un9.i(R.string.lyrics_reset, b33Var7), null, ((k76) b33Var7.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, b33Var7, 0, 24576, 245754);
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
                } else {
                    z69.b(un9.i(R.string.lyrics_cancel, b33Var8), null, ((k76) b33Var8.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, b33Var8, 0, 27648, 237562);
                    break;
                }
            case 8:
                yz7 yz7Var2 = (yz7) obj;
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                yz7Var2.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= (iIntValue9 & 8) == 0 ? ((b33) lf1Var9).g(yz7Var2) : ((b33) lf1Var9).i(yz7Var2) ? 4 : 2;
                }
                b33 b33Var9 = (b33) lf1Var9;
                if (!b33Var9.S(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    b33Var9.V();
                    break;
                } else {
                    yd5.p(yz7Var2, b33Var9, (iIntValue9 & 14) | 8);
                    break;
                }
            case 9:
                lf1 lf1Var10 = (lf1) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var10 = (b33) lf1Var10;
                if (!b33Var10.S(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    b33Var10.V();
                    break;
                } else {
                    o42.j(un9.i(R.string.local_empty, b33Var10), null, b33Var10, 0);
                    break;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                lf1 lf1Var11 = (lf1) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var11 = (b33) lf1Var11;
                if (!b33Var11.S(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    b33Var11.V();
                    break;
                } else {
                    r55.l(0, b33Var11);
                    break;
                }
            case DictionaryEntry.READING /* 11 */:
                lf1 lf1Var12 = (lf1) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var12 = (b33) lf1Var12;
                if (!b33Var12.S(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    b33Var12.V();
                    break;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                yz7 yz7Var3 = (yz7) obj;
                lf1 lf1Var13 = (lf1) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                yz7Var3.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= (iIntValue13 & 8) == 0 ? ((b33) lf1Var13).g(yz7Var3) : ((b33) lf1Var13).i(yz7Var3) ? 4 : 2;
                }
                b33 b33Var13 = (b33) lf1Var13;
                if (!b33Var13.S(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    b33Var13.V();
                    break;
                } else {
                    kb6.a.b(yz7Var3, b33Var13, 56 | (iIntValue13 & 14));
                    break;
                }
            case 13:
                yz7 yz7Var4 = (yz7) obj;
                lf1 lf1Var14 = (lf1) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                yz7Var4.getClass();
                if ((iIntValue14 & 6) == 0) {
                    iIntValue14 |= (iIntValue14 & 8) == 0 ? ((b33) lf1Var14).g(yz7Var4) : ((b33) lf1Var14).i(yz7Var4) ? 4 : 2;
                }
                b33 b33Var14 = (b33) lf1Var14;
                if (!b33Var14.S(iIntValue14 & 1, (iIntValue14 & 19) != 18)) {
                    b33Var14.V();
                    break;
                } else {
                    xg6.b(yz7Var4, b33Var14, (iIntValue14 & 14) | 8);
                    break;
                }
            case 14:
                lf1 lf1Var15 = (lf1) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((oe0) obj).getClass();
                b33 b33Var15 = (b33) lf1Var15;
                if (!b33Var15.S(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    b33Var15.V();
                    break;
                } else {
                    hl3 hl3Var = cd4.a;
                    fi3.a(cd4.g(), null, l68.m(il5Var, 40.0f), ((k76) b33Var15.k(i89.a)).e, b33Var15, 432, 0);
                    break;
                }
            case 15:
                lf1 lf1Var16 = (lf1) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var16 = (b33) lf1Var16;
                if (!b33Var16.S(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    b33Var16.V();
                    break;
                } else {
                    z69.b(un9.i(R.string.playlists_skip_duplicates, b33Var16), null, ((k76) b33Var16.k(i89.a)).h, 0L, ax2.k0, 0L, null, 0L, 0, false, 0, 0, null, b33Var16, 1572864, 0, 262074);
                    break;
                }
            case 16:
                lf1 lf1Var17 = (lf1) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var17 = (b33) lf1Var17;
                if (!b33Var17.S(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    b33Var17.V();
                    break;
                } else {
                    r55.j(un9.i(R.string.podcasts_empty, b33Var17), null, b33Var17, 0);
                    break;
                }
            case 17:
                lf1 lf1Var18 = (lf1) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var18 = (b33) lf1Var18;
                if (!b33Var18.S(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    b33Var18.V();
                    break;
                } else {
                    o47.n(un9.i(R.string.look_queue_similar, b33Var18), null, b33Var18, 0, 2);
                    break;
                }
            case 18:
                lf1 lf1Var19 = (lf1) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var19 = (b33) lf1Var19;
                if (!b33Var19.S(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    b33Var19.V();
                    break;
                } else {
                    ll5 ll5VarF0 = rr5.f0(l68.f(il5Var, 1.0f), 48.0f);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var19.U);
                    sb6 sb6VarM = b33Var19.m();
                    ll5 ll5VarB = bi1.B(b33Var19, ll5VarF0);
                    ff1.l.getClass();
                    b33Var19.e0();
                    if (b33Var19.T) {
                        b33Var19.l(p74.W0);
                    } else {
                        b33Var19.n0();
                    }
                    nl8.B(b33Var19, t.O0, b85VarC);
                    nl8.B(b33Var19, t.N0, sb6VarM);
                    nl8.B(b33Var19, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var19);
                    nl8.B(b33Var19, t.M0, ll5VarB);
                    r55.b(null, 0.0f, 0L, b33Var19, 0, 7);
                    b33Var19.q(true);
                    break;
                }
            case 19:
                lf1 lf1Var20 = (lf1) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var20 = (b33) lf1Var20;
                if (!b33Var20.S(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    b33Var20.V();
                    break;
                } else {
                    d6.j(b33Var20, l68.h(il5Var, 16.0f));
                    break;
                }
            case 20:
                yz7 yz7Var5 = (yz7) obj;
                lf1 lf1Var21 = (lf1) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                yz7Var5.getClass();
                if ((iIntValue21 & 6) == 0) {
                    iIntValue21 |= (iIntValue21 & 8) == 0 ? ((b33) lf1Var21).g(yz7Var5) : ((b33) lf1Var21).i(yz7Var5) ? 4 : 2;
                }
                b33 b33Var21 = (b33) lf1Var21;
                if (!b33Var21.S(iIntValue21 & 1, (iIntValue21 & 19) != 18)) {
                    b33Var21.V();
                    break;
                } else {
                    bj7.a(yz7Var5, b33Var21, (iIntValue21 & 14) | 8);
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
                    z69.b(un9.i(R.string.search_from_link, b33Var22), rr5.i0(il5Var, 20.0f, 8.0f, 20.0f, 12.0f), ((k76) b33Var22.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var22.k(i89.b)).b, b33Var22, 0, 0, 131064);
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
                    d6.j(b33Var23, l68.h(il5Var, 8.0f));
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
                    d6.j(b33Var24, l68.h(il5Var, 8.0f));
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
                    gf8.v(8, 6, b33Var25, null);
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
                    gf8.v(8, 6, b33Var26, null);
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
                    gf8.e(un9.i(R.string.search_no_results, b33Var27), rr5.j0(il5.b, 0.0f, 48.0f, 0.0f, 0.0f, 13), b33Var27, 48, 0);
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
                    ps7.m(un9.i(R.string.search_top_result, b33Var28), b33Var28, 0);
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
                    gf8.e(un9.i(R.string.search_no_results, b33Var29), rr5.j0(il5.b, 0.0f, 48.0f, 0.0f, 0.0f, 13), b33Var29, 48, 0);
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
                    gf8.v(3, 6, b33Var30, null);
                    break;
                }
        }
        return dj9Var;
    }
}
