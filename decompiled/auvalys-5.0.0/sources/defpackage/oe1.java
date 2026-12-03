package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe1 implements x13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ oe1(byte b) {
        this.X = b;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        byte b = this.X;
        ru0 ru0Var = ru0.Y;
        int i12 = R.string.library_sort_count;
        dj9 dj9Var = dj9.a;
        int i13 = R.string.library_sort_added;
        switch (b) {
            case 0:
                la1 la1Var = (la1) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                la1Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(la1Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    am7.h(0, b33Var);
                    il5 il5Var = il5.b;
                    ll5 ll5VarH = wl1.h(il5Var, 24.0f, b33Var, il5Var, 1.0f);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    tt3.G(6, b33Var, false);
                    wl1.v(b33Var, true, il5Var, 24.0f, b33Var);
                    l89.a.c(la1Var, b33Var, (iIntValue & 14) | 48);
                    d6.j(b33Var, l68.h(il5Var, 140.0f));
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                ll5 ll5Var = (ll5) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ll5Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(ll5Var) ? 4 : 2;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    y06.j(20.0f, ll5Var, b33Var3, ((iIntValue3 << 3) & 112) | 6, 0);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 3:
                gj8 gj8Var = (gj8) obj;
                ((Integer) obj3).getClass();
                gj8Var.getClass();
                b33 b33Var4 = (b33) ((lf1) obj2);
                b33Var4.b0(451319391);
                int iOrdinal = gj8Var.ordinal();
                if (iOrdinal == 0) {
                    i = R.string.look_tab_home;
                } else if (iOrdinal == 1) {
                    i = R.string.look_tab_search;
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    i = R.string.look_tab_library;
                }
                String strI = un9.i(i, b33Var4);
                b33Var4.q(false);
                return strI;
            case 4:
                a57 a57Var = (a57) obj;
                ((Integer) obj3).getClass();
                a57Var.getClass();
                b33 b33Var5 = (b33) ((lf1) obj2);
                b33Var5.b0(1478601419);
                String strI2 = un9.i(a57Var == a57.X ? R.string.explore_set_quick_mode : R.string.explore_set_last_song_mode, b33Var5);
                b33Var5.q(false);
                return strI2;
            case 5:
                mo1 mo1Var = (mo1) obj;
                ((Integer) obj3).getClass();
                mo1Var.getClass();
                b33 b33Var6 = (b33) ((lf1) obj2);
                b33Var6.b0(214375488);
                int iOrdinal2 = mo1Var.ordinal();
                if (iOrdinal2 == 0) {
                    i2 = R.string.crash_mode_always;
                } else if (iOrdinal2 == 1) {
                    i2 = R.string.crash_mode_ask;
                } else {
                    if (iOrdinal2 != 2) {
                        k91.d();
                        return null;
                    }
                    i2 = R.string.crash_mode_never;
                }
                String strI3 = un9.i(i2, b33Var6);
                b33Var6.q(false);
                return strI3;
            case 6:
                hf2 hf2Var = (hf2) obj;
                ((Integer) obj3).getClass();
                hf2Var.getClass();
                b33 b33Var7 = (b33) ((lf1) obj2);
                b33Var7.b0(884640142);
                int iOrdinal3 = hf2Var.ordinal();
                if (iOrdinal3 == 0) {
                    i3 = R.string.poster_enhance_off;
                } else if (iOrdinal3 == 1) {
                    i3 = R.string.poster_enhance_sharp;
                } else {
                    if (iOrdinal3 != 2) {
                        k91.d();
                        return null;
                    }
                    i3 = R.string.poster_enhance_hd;
                }
                String strI4 = un9.i(i3, b33Var7);
                b33Var7.q(false);
                return strI4;
            case 7:
                e85 e85Var = (e85) obj;
                x75 x75Var = (x75) obj2;
                e85Var.getClass();
                x75Var.getClass();
                int iM0 = e85Var.M0(72.0f);
                ud6 ud6VarS = x75Var.S(((qi1) obj3).a);
                int i14 = ud6VarS.X;
                int i15 = ud6VarS.Y - iM0;
                return e85Var.c0(i14, i15 >= 0 ? i15 : 0, he2.X, new u4(ud6VarS, iM0, (byte) 2));
            case 8:
                ((Integer) obj3).intValue();
                b33 b33Var8 = (b33) ((lf1) obj2);
                b33Var8.b0(254994098);
                b33Var8.q(false);
                return null;
            case 9:
                ly3 ly3Var = (ly3) obj;
                ((Integer) obj3).getClass();
                ly3Var.getClass();
                b33 b33Var9 = (b33) ((lf1) obj2);
                b33Var9.b0(1094988883);
                int iOrdinal4 = ly3Var.ordinal();
                if (iOrdinal4 == 0) {
                    i4 = R.string.island_style_classic;
                } else if (iOrdinal4 == 1) {
                    i4 = R.string.island_style_glass;
                } else if (iOrdinal4 == 2) {
                    i4 = R.string.island_style_cover;
                } else if (iOrdinal4 == 3) {
                    i4 = R.string.island_style_light;
                } else if (iOrdinal4 == 4) {
                    i4 = R.string.island_style_liquid;
                } else {
                    if (iOrdinal4 != 5) {
                        k91.d();
                        return null;
                    }
                    i4 = R.string.island_style_custom;
                }
                String strI5 = un9.i(i4, b33Var9);
                b33Var9.q(false);
                return strI5;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ly3 ly3Var2 = (ly3) obj;
                ((Integer) obj3).getClass();
                ly3Var2.getClass();
                b33 b33Var10 = (b33) ((lf1) obj2);
                b33Var10.b0(661025202);
                int iOrdinal5 = ly3Var2.ordinal();
                if (iOrdinal5 == 0) {
                    i5 = R.string.island_style_classic_desc;
                } else if (iOrdinal5 == 1) {
                    i5 = R.string.island_style_glass_desc;
                } else if (iOrdinal5 == 2) {
                    i5 = R.string.island_style_cover_desc;
                } else if (iOrdinal5 == 3) {
                    i5 = R.string.island_style_light_desc;
                } else if (iOrdinal5 == 4) {
                    i5 = R.string.island_style_liquid_desc;
                } else {
                    if (iOrdinal5 != 5) {
                        k91.d();
                        return null;
                    }
                    i5 = R.string.island_style_custom_desc;
                }
                String strI6 = un9.i(i5, b33Var10);
                b33Var10.q(false);
                return strI6;
            case DictionaryEntry.READING /* 11 */:
                k53 k53Var = (k53) obj;
                ((Integer) obj3).getClass();
                k53Var.getClass();
                b33 b33Var11 = (b33) ((lf1) obj2);
                b33Var11.b0(-1928462248);
                int iOrdinal6 = k53Var.ordinal();
                if (iOrdinal6 == 0) {
                    i6 = R.string.island_glow_cover;
                } else if (iOrdinal6 == 1) {
                    i6 = R.string.island_glow_accent;
                } else {
                    if (iOrdinal6 != 2) {
                        k91.d();
                        return null;
                    }
                    i6 = R.string.island_white;
                }
                String strI7 = un9.i(i6, b33Var11);
                b33Var11.q(false);
                return strI7;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                in1 in1Var = (in1) obj;
                ((Integer) obj3).getClass();
                in1Var.getClass();
                b33 b33Var12 = (b33) ((lf1) obj2);
                b33Var12.b0(-536376352);
                String strI8 = un9.i(in1Var == in1.Y ? R.string.island_shape_circle : R.string.island_shape_rounded, b33Var12);
                b33Var12.q(false);
                return strI8;
            case 13:
                ay8 ay8Var = (ay8) obj;
                ((Integer) obj3).getClass();
                ay8Var.getClass();
                b33 b33Var13 = (b33) ((lf1) obj2);
                b33Var13.b0(2129336627);
                int iOrdinal7 = ay8Var.ordinal();
                if (iOrdinal7 == 0) {
                    i7 = R.string.island_tap_expand;
                } else if (iOrdinal7 == 1) {
                    i7 = R.string.island_tap_open;
                } else {
                    if (iOrdinal7 != 2) {
                        k91.d();
                        return null;
                    }
                    i7 = R.string.island_tap_play;
                }
                String strI9 = un9.i(i7, b33Var13);
                b33Var13.q(false);
                return strI9;
            case 14:
                gy4 gy4Var = (gy4) obj;
                ((Integer) obj3).getClass();
                gy4Var.getClass();
                b33 b33Var14 = (b33) ((lf1) obj2);
                b33Var14.b0(-1438604768);
                String strI10 = un9.i(gy4Var == gy4.Y ? R.string.island_long_hide : R.string.island_long_drag, b33Var14);
                b33Var14.q(false);
                return strI10;
            case 15:
                lh2 lh2Var = (lh2) obj;
                ((Integer) obj3).getClass();
                lh2Var.getClass();
                b33 b33Var15 = (b33) ((lf1) obj2);
                b33Var15.b0(-615941083);
                int iOrdinal8 = lh2Var.ordinal();
                if (iOrdinal8 == 0) {
                    i8 = R.string.island_eq_bars;
                } else if (iOrdinal8 == 1) {
                    i8 = R.string.island_eq_dots;
                } else {
                    if (iOrdinal8 != 2) {
                        k91.d();
                        return null;
                    }
                    i8 = R.string.island_eq_wave;
                }
                String strI11 = un9.i(i8, b33Var15);
                b33Var15.q(false);
                return strI11;
            case 16:
                sg2 sg2Var = (sg2) obj;
                ((Integer) obj3).getClass();
                sg2Var.getClass();
                b33 b33Var16 = (b33) ((lf1) obj2);
                b33Var16.b0(1349277494);
                String strI12 = un9.i(sg2Var == sg2.Y ? R.string.island_white : R.string.island_eq_cover, b33Var16);
                b33Var16.q(false);
                return strI12;
            case 17:
                yo6 yo6Var = (yo6) obj;
                ((Integer) obj3).getClass();
                yo6Var.getClass();
                b33 b33Var17 = (b33) ((lf1) obj2);
                b33Var17.b0(116291194);
                String strI13 = un9.i(yo6Var == yo6.Y ? R.string.island_mode_attached : R.string.island_mode_floating, b33Var17);
                b33Var17.q(false);
                return strI13;
            case 18:
                ld6 ld6Var = (ld6) obj;
                ((Integer) obj3).getClass();
                ld6Var.getClass();
                b33 b33Var18 = (b33) ((lf1) obj2);
                b33Var18.b0(223258273);
                int iOrdinal9 = ld6Var.ordinal();
                if (iOrdinal9 == 0) {
                    i9 = R.string.island_content_cover_eq;
                } else if (iOrdinal9 == 1) {
                    i9 = R.string.island_content_cover;
                } else if (iOrdinal9 == 2) {
                    i9 = R.string.island_content_eq;
                } else if (iOrdinal9 == 3) {
                    i9 = R.string.island_content_title;
                } else if (iOrdinal9 == 4) {
                    i9 = R.string.island_content_lyric;
                } else {
                    if (iOrdinal9 != 5) {
                        k91.d();
                        return null;
                    }
                    i9 = R.string.island_content_lyric_only;
                }
                String strI14 = un9.i(i9, b33Var18);
                b33Var18.q(false);
                return strI14;
            case 19:
                ru0 ru0Var2 = (ru0) obj;
                ((Integer) obj3).getClass();
                ru0Var2.getClass();
                b33 b33Var19 = (b33) ((lf1) obj2);
                b33Var19.b0(1436586409);
                String strI15 = un9.i(ru0Var2 == ru0Var ? R.string.island_layout_row : R.string.island_layout_card, b33Var19);
                b33Var19.q(false);
                return strI15;
            case 20:
                gh0 gh0Var = (gh0) obj;
                ((Integer) obj3).getClass();
                gh0Var.getClass();
                b33 b33Var20 = (b33) ((lf1) obj2);
                b33Var20.b0(2059217153);
                String strI16 = un9.i(gh0Var == gh0.Y ? R.string.island_button_outline : R.string.island_button_filled, b33Var20);
                b33Var20.q(false);
                return strI16;
            case 21:
                ru0 ru0Var3 = (ru0) obj;
                ((Integer) obj3).getClass();
                ru0Var3.getClass();
                b33 b33Var21 = (b33) ((lf1) obj2);
                b33Var21.b0(1002622728);
                String strI17 = un9.i(ru0Var3 == ru0Var ? R.string.island_layout_row_desc : R.string.island_layout_card_desc, b33Var21);
                b33Var21.q(false);
                return strI17;
            case 22:
                fc fcVar = (fc) obj;
                ((Integer) obj3).getClass();
                fcVar.getClass();
                b33 b33Var22 = (b33) ((lf1) obj2);
                b33Var22.b0(-1953969680);
                int iOrdinal10 = fcVar.ordinal();
                if (iOrdinal10 == 0) {
                    i10 = R.string.library_filter_liked;
                } else if (iOrdinal10 == 1) {
                    i10 = R.string.library_filter_library;
                } else {
                    if (iOrdinal10 != 2) {
                        k91.d();
                        return null;
                    }
                    i10 = R.string.library_filter_uploaded;
                }
                String strI18 = un9.i(i10, b33Var22);
                b33Var22.q(false);
                return strI18;
            case 23:
                km6 km6Var = (km6) obj;
                ((Integer) obj3).intValue();
                km6Var.getClass();
                b33 b33Var23 = (b33) ((lf1) obj2);
                b33Var23.b0(-318766175);
                String strH0 = v62.h0(km6Var, b33Var23);
                b33Var23.q(false);
                return strH0;
            case 24:
                jv jvVar = (jv) obj;
                ((Integer) obj3).getClass();
                jvVar.getClass();
                b33 b33Var24 = (b33) ((lf1) obj2);
                b33Var24.b0(-2081865726);
                int iOrdinal11 = jvVar.ordinal();
                if (iOrdinal11 == 0) {
                    i12 = R.string.library_sort_added;
                } else if (iOrdinal11 == 1) {
                    i12 = R.string.library_sort_name;
                } else if (iOrdinal11 != 2) {
                    if (iOrdinal11 != 3) {
                        k91.d();
                        return null;
                    }
                    i12 = R.string.library_sort_play_time;
                }
                String strI19 = un9.i(i12, b33Var24);
                b33Var24.q(false);
                return strI19;
            case 25:
                ym6 ym6Var = (ym6) obj;
                ((Integer) obj3).getClass();
                ym6Var.getClass();
                b33 b33Var25 = (b33) ((lf1) obj2);
                b33Var25.b0(-1979427185);
                int iOrdinal12 = ym6Var.ordinal();
                if (iOrdinal12 == 0) {
                    i11 = R.string.library_filter_episodes;
                } else if (iOrdinal12 == 1) {
                    i11 = R.string.library_filter_channels;
                } else {
                    if (iOrdinal12 != 2) {
                        k91.d();
                        return null;
                    }
                    i11 = R.string.library_filter_downloaded;
                }
                String strI20 = un9.i(i11, b33Var25);
                b33Var25.q(false);
                return strI20;
            case 26:
                jd8 jd8Var = (jd8) obj;
                ((Integer) obj3).intValue();
                jd8Var.getClass();
                b33 b33Var26 = (b33) ((lf1) obj2);
                b33Var26.b0(1511705181);
                String strP0 = oz.P0(jd8Var, b33Var26);
                b33Var26.q(false);
                return strP0;
            case 27:
                jd8 jd8Var2 = (jd8) obj;
                ((Integer) obj3).intValue();
                jd8Var2.getClass();
                b33 b33Var27 = (b33) ((lf1) obj2);
                b33Var27.b0(192644115);
                String strP02 = oz.P0(jd8Var2, b33Var27);
                b33Var27.q(false);
                return strP02;
            case 28:
                zd zdVar = (zd) obj;
                ((Integer) obj3).getClass();
                zdVar.getClass();
                b33 b33Var28 = (b33) ((lf1) obj2);
                b33Var28.b0(716743002);
                int iOrdinal13 = zdVar.ordinal();
                if (iOrdinal13 != 0) {
                    if (iOrdinal13 == 1) {
                        i13 = R.string.library_sort_name;
                    } else {
                        if (iOrdinal13 != 2) {
                            k91.d();
                            return null;
                        }
                        i13 = R.string.library_sort_updated;
                    }
                }
                String strI21 = un9.i(i13, b33Var28);
                b33Var28.q(false);
                return strI21;
            default:
                cd cdVar = (cd) obj;
                ((Integer) obj3).getClass();
                cdVar.getClass();
                b33 b33Var29 = (b33) ((lf1) obj2);
                b33Var29.b0(-813185094);
                switch (cdVar.ordinal()) {
                    case 0:
                        i12 = R.string.library_sort_added;
                        break;
                    case 1:
                        i12 = R.string.library_sort_name;
                        break;
                    case 2:
                        i12 = R.string.library_sort_artist;
                        break;
                    case 3:
                        i12 = R.string.library_sort_year;
                        break;
                    case 4:
                        break;
                    case 5:
                        i12 = R.string.library_sort_length;
                        break;
                    case 6:
                        i12 = R.string.library_sort_play_time;
                        break;
                    default:
                        k91.d();
                        return null;
                }
                String strI22 = un9.i(i12, b33Var29);
                b33Var29.q(false);
                return strI22;
        }
    }
}
