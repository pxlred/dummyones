package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rf4 implements x13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ rf4(byte b) {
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
        byte b = this.X;
        int i10 = R.string.library_filter_library;
        int i11 = R.string.look_bg_theme;
        int i12 = R.string.library_sort_name;
        he2 he2Var = he2.X;
        l36 l36Var = l36.Y;
        String strH = null;
        switch (b) {
            case 0:
                eu euVar = (eu) obj;
                ((Integer) obj3).getClass();
                euVar.getClass();
                b33 b33Var = (b33) ((lf1) obj2);
                b33Var.b0(-816034932);
                if (euVar == eu.X) {
                    i10 = R.string.library_filter_liked;
                }
                String strI = un9.i(i10, b33Var);
                b33Var.q(false);
                return strI;
            case 1:
                zb8 zb8Var = (zb8) obj;
                ((Integer) obj3).getClass();
                zb8Var.getClass();
                b33 b33Var2 = (b33) ((lf1) obj2);
                b33Var2.b0(987332499);
                int iOrdinal = zb8Var.ordinal();
                if (iOrdinal == 0) {
                    i = R.string.library_filter_liked;
                } else if (iOrdinal == 1) {
                    i = R.string.library_filter_library;
                } else if (iOrdinal == 2) {
                    i = R.string.library_filter_uploaded;
                } else {
                    if (iOrdinal != 3) {
                        k91.d();
                        return null;
                    }
                    i = R.string.library_filter_downloaded;
                }
                String strI2 = un9.i(i, b33Var2);
                b33Var2.q(false);
                return strI2;
            case 2:
                dd4 dd4Var = (dd4) obj;
                ((Integer) obj3).getClass();
                dd4Var.getClass();
                b33 b33Var3 = (b33) ((lf1) obj2);
                b33Var3.b0(-1267482718);
                int iOrdinal2 = dd4Var.ordinal();
                if (iOrdinal2 == 0) {
                    i2 = R.string.library_settings_title;
                } else if (iOrdinal2 == 1) {
                    i2 = R.string.library_tab_playlists;
                } else if (iOrdinal2 == 2) {
                    i2 = R.string.library_tab_songs;
                } else if (iOrdinal2 == 3) {
                    i2 = R.string.library_tab_albums;
                } else if (iOrdinal2 == 4) {
                    i2 = R.string.library_tab_artists;
                } else {
                    if (iOrdinal2 != 5) {
                        k91.d();
                        return null;
                    }
                    i2 = R.string.library_tab_podcasts;
                }
                String strI3 = un9.i(i2, b33Var3);
                b33Var3.q(false);
                return strI3;
            case 3:
                j73 j73Var = (j73) obj;
                ((Integer) obj3).getClass();
                j73Var.getClass();
                b33 b33Var4 = (b33) ((lf1) obj2);
                b33Var4.b0(331406310);
                String strI4 = un9.i(j73Var == j73.X ? R.string.library_grid_big : R.string.library_grid_small, b33Var4);
                b33Var4.q(false);
                return strI4;
            case 4:
                na naVar = (na) obj;
                ((Integer) obj3).getClass();
                naVar.getClass();
                b33 b33Var5 = (b33) ((lf1) obj2);
                b33Var5.b0(-1469118941);
                String strI5 = un9.i(naVar == na.X ? R.string.library_add_beginning : R.string.library_add_end, b33Var5);
                b33Var5.q(false);
                return strI5;
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                ((Integer) obj3).getClass();
                b33 b33Var6 = (b33) ((lf1) obj2);
                b33Var6.b0(-1336641462);
                String strI6 = un9.i(iIntValue == 0 ? R.string.live_tab_rooms : R.string.live_tab_chat, b33Var6);
                b33Var6.q(false);
                return strI6;
            case 6:
                ag2 ag2Var = (ag2) obj;
                ((Integer) obj3).getClass();
                ag2Var.getClass();
                b33 b33Var7 = (b33) ((lf1) obj2);
                b33Var7.b0(124006909);
                int iOrdinal3 = ag2Var.ordinal();
                if (iOrdinal3 == 0) {
                    i12 = R.string.library_sort_custom;
                } else if (iOrdinal3 == 1) {
                    i12 = R.string.library_sort_added;
                } else if (iOrdinal3 != 2) {
                    if (iOrdinal3 == 3) {
                        i12 = R.string.library_sort_artist;
                    } else {
                        if (iOrdinal3 != 4) {
                            k91.d();
                            return null;
                        }
                        i12 = R.string.library_sort_play_time;
                    }
                }
                String strI7 = un9.i(i12, b33Var7);
                b33Var7.q(false);
                return strI7;
            case 7:
                xj5 xj5Var = (xj5) obj;
                ((Integer) obj3).getClass();
                xj5Var.getClass();
                b33 b33Var8 = (b33) ((lf1) obj2);
                b33Var8.b0(-1905454970);
                int iOrdinal4 = xj5Var.ordinal();
                if (iOrdinal4 != 0) {
                    if (iOrdinal4 == 1) {
                        i11 = R.string.look_bg_transparent;
                    } else if (iOrdinal4 == 2) {
                        i11 = R.string.look_bg_blur;
                    } else if (iOrdinal4 == 3) {
                        i11 = R.string.look_bg_gradient;
                    } else {
                        if (iOrdinal4 != 4) {
                            k91.d();
                            return null;
                        }
                        i11 = R.string.look_bg_black;
                    }
                }
                String strI8 = un9.i(i11, b33Var8);
                b33Var8.q(false);
                return strI8;
            case 8:
                x81 x81Var = (x81) obj;
                ((Integer) obj3).getClass();
                x81Var.getClass();
                b33 b33Var9 = (b33) ((lf1) obj2);
                b33Var9.b0(-1166775518);
                int iOrdinal5 = x81Var.ordinal();
                if (iOrdinal5 == 0) {
                    i3 = R.string.look_color_neutral;
                } else if (iOrdinal5 == 1) {
                    i3 = R.string.look_color_cover;
                } else {
                    if (iOrdinal5 != 2) {
                        k91.d();
                        return null;
                    }
                    i3 = R.string.look_color_custom;
                }
                String strI9 = un9.i(i3, b33Var9);
                b33Var9.q(false);
                return strI9;
            case 9:
                e42 e42Var = (e42) obj;
                ((Integer) obj3).getClass();
                e42Var.getClass();
                b33 b33Var10 = (b33) ((lf1) obj2);
                b33Var10.b0(1868279020);
                String strI10 = un9.i(e42Var == e42.Y ? R.string.look_style_glass : R.string.look_style_flat, b33Var10);
                b33Var10.q(false);
                return strI10;
            case DictionaryEntry.BASE_FORM /* 10 */:
                gi3 gi3Var = (gi3) obj;
                ((Integer) obj3).getClass();
                gi3Var.getClass();
                b33 b33Var11 = (b33) ((lf1) obj2);
                b33Var11.b0(-156917096);
                int iOrdinal6 = gi3Var.ordinal();
                if (iOrdinal6 == 0) {
                    i4 = R.string.look_icons_line;
                } else if (iOrdinal6 == 1) {
                    i4 = R.string.look_icons_ios;
                } else {
                    if (iOrdinal6 != 2) {
                        k91.d();
                        return null;
                    }
                    i4 = R.string.look_icons_round;
                }
                String strI11 = un9.i(i4, b33Var11);
                b33Var11.q(false);
                return strI11;
            case DictionaryEntry.READING /* 11 */:
                ph6 ph6Var = (ph6) obj;
                ((Integer) obj3).getClass();
                ph6Var.getClass();
                b33 b33Var12 = (b33) ((lf1) obj2);
                b33Var12.b0(-64744868);
                int iOrdinal7 = ph6Var.ordinal();
                if (iOrdinal7 != 0) {
                    if (iOrdinal7 == 1) {
                        i11 = R.string.look_bg_gradient;
                    } else {
                        if (iOrdinal7 != 2) {
                            k91.d();
                            return null;
                        }
                        i11 = R.string.look_bg_blur;
                    }
                }
                String strI12 = un9.i(i11, b33Var12);
                b33Var12.q(false);
                return strI12;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                qh6 qh6Var = (qh6) obj;
                ((Integer) obj3).getClass();
                qh6Var.getClass();
                b33 b33Var13 = (b33) ((lf1) obj2);
                b33Var13.b0(563505137);
                int iOrdinal8 = qh6Var.ordinal();
                if (iOrdinal8 == 0) {
                    i5 = R.string.look_buttons_default;
                } else if (iOrdinal8 == 1) {
                    i5 = R.string.look_buttons_primary;
                } else {
                    if (iOrdinal8 != 2) {
                        k91.d();
                        return null;
                    }
                    i5 = R.string.look_buttons_tertiary;
                }
                String strI13 = un9.i(i5, b33Var13);
                b33Var13.q(false);
                return strI13;
            case 13:
                o79 o79Var = (o79) obj;
                ((Integer) obj3).getClass();
                o79Var.getClass();
                b33 b33Var14 = (b33) ((lf1) obj2);
                b33Var14.b0(1291076104);
                int iOrdinal9 = o79Var.ordinal();
                if (iOrdinal9 == 0) {
                    i6 = R.string.lyrics_position_left;
                } else if (iOrdinal9 == 1) {
                    i6 = R.string.lyrics_position_center;
                } else {
                    if (iOrdinal9 != 2) {
                        k91.d();
                        return null;
                    }
                    i6 = R.string.lyrics_position_right;
                }
                String strI14 = un9.i(i6, b33Var14);
                b33Var14.q(false);
                return strI14;
            case 14:
                b18 b18Var = (b18) obj;
                ((Integer) obj3).getClass();
                b18Var.getClass();
                b33 b33Var15 = (b33) ((lf1) obj2);
                b33Var15.b0(-951564284);
                String strI15 = un9.i(b18Var.X, b33Var15);
                b33Var15.q(false);
                return strI15;
            case 15:
                e85 e85Var = (e85) obj;
                x75 x75Var = (x75) obj2;
                qi1 qi1Var = (qi1) obj3;
                e85Var.getClass();
                x75Var.getClass();
                ud6 ud6VarS = x75Var.S(ri1.b(0, 0, 0, qi1.g(qi1Var.a), 7));
                int iH = qi1.h(qi1Var.a);
                int i13 = ud6VarS.X;
                if (iH > i13) {
                    iH = i13;
                }
                return e85Var.c0(iH >= 0 ? iH : 0, ud6VarS.Y, he2Var, new ac4(ud6VarS, qi1Var, (byte) 17));
            case 16:
                tw4 tw4Var = (tw4) obj;
                ((Integer) obj3).getClass();
                tw4Var.getClass();
                b33 b33Var16 = (b33) ((lf1) obj2);
                b33Var16.b0(1845683130);
                int iOrdinal10 = tw4Var.ordinal();
                if (iOrdinal10 != 0) {
                    if (iOrdinal10 == 1) {
                        i12 = R.string.library_sort_artist;
                    } else {
                        if (iOrdinal10 != 2) {
                            k91.d();
                            return null;
                        }
                        i12 = R.string.library_sort_added;
                    }
                }
                String strI16 = un9.i(i12, b33Var16);
                b33Var16.q(false);
                return strI16;
            case 17:
                bb6 bb6Var = (bb6) obj;
                ((Integer) obj3).intValue();
                bb6Var.getClass();
                b33 b33Var17 = (b33) ((lf1) obj2);
                b33Var17.b0(1508217067);
                String strI17 = gb6.i(bb6Var, b33Var17);
                b33Var17.q(false);
                return strI17;
            case 18:
                bb6 bb6Var2 = (bb6) obj;
                ((Integer) obj3).getClass();
                bb6Var2.getClass();
                b33 b33Var18 = (b33) ((lf1) obj2);
                b33Var18.b0(565166);
                String strI18 = un9.i(gb6.h(bb6Var2), b33Var18);
                b33Var18.q(false);
                return strI18;
            case 19:
                e85 e85Var2 = (e85) obj;
                x75 x75Var2 = (x75) obj2;
                e85Var2.getClass();
                x75Var2.getClass();
                ud6 ud6VarS2 = x75Var2.S(((qi1) obj3).a);
                int iM0 = e85Var2.M0(6.5f);
                int i14 = ud6VarS2.X;
                int i15 = ud6VarS2.Y - iM0;
                return e85Var2.c0(i14, i15 >= 0 ? i15 : 0, he2Var, new u4(ud6VarS2, iM0, (byte) 3));
            case 20:
                th6 th6Var = (th6) obj;
                int iIntValue2 = ((Integer) obj3).intValue();
                th6Var.getClass();
                b33 b33Var19 = (b33) ((lf1) obj2);
                b33Var19.b0(-1943615101);
                rf6.a.a(th6Var, b33Var19, (iIntValue2 & 14) | 56);
                boolean z = !tt3.o0((e78) m52.n(yf6.b, b33Var19).getValue(), d78.a);
                b33Var19.q(false);
                return Boolean.valueOf(z);
            case 21:
                l36 l36Var2 = (l36) obj;
                ((Integer) obj3).getClass();
                l36Var2.getClass();
                b33 b33Var20 = (b33) ((lf1) obj2);
                b33Var20.b0(-1995245808);
                String strI19 = un9.i(l36Var2 == l36Var ? R.string.output_precision_float : R.string.output_precision_16, b33Var20);
                b33Var20.q(false);
                return strI19;
            case 22:
                l36 l36Var3 = (l36) obj;
                ((Integer) obj3).getClass();
                l36Var3.getClass();
                b33 b33Var21 = (b33) ((lf1) obj2);
                b33Var21.b0(-1784873429);
                if (l36Var3 == l36Var) {
                    strH = um2.h(b33Var21, -1571412993, R.string.output_precision_float_desc, b33Var21, false);
                } else {
                    b33Var21.b0(-1469106478);
                    b33Var21.q(false);
                }
                b33Var21.q(false);
                return strH;
            case 23:
                rz4 rz4Var = (rz4) obj;
                ((Integer) obj3).getClass();
                rz4Var.getClass();
                b33 b33Var22 = (b33) ((lf1) obj2);
                b33Var22.b0(-1974225000);
                String strI20 = un9.i(rz4Var.Y, b33Var22);
                b33Var22.q(false);
                return strI20;
            case 24:
                xn8 xn8Var = (xn8) obj;
                ((Integer) obj3).getClass();
                xn8Var.getClass();
                b33 b33Var23 = (b33) ((lf1) obj2);
                b33Var23.b0(180099147);
                int iOrdinal11 = xn8Var.ordinal();
                if (iOrdinal11 == 0) {
                    i7 = R.string.playback_quality_high;
                } else if (iOrdinal11 == 1) {
                    i7 = R.string.playback_quality_medium;
                } else {
                    if (iOrdinal11 != 2) {
                        k91.d();
                        return null;
                    }
                    i7 = R.string.playback_quality_low;
                }
                String strI21 = un9.i(i7, b33Var23);
                b33Var23.q(false);
                return strI21;
            case 25:
                xn8 xn8Var2 = (xn8) obj;
                ((Integer) obj3).getClass();
                xn8Var2.getClass();
                b33 b33Var24 = (b33) ((lf1) obj2);
                b33Var24.b0(1241318800);
                int iOrdinal12 = xn8Var2.ordinal();
                if (iOrdinal12 == 0) {
                    i8 = R.string.playback_quality_high_desc;
                } else if (iOrdinal12 == 1) {
                    i8 = R.string.playback_quality_medium_desc;
                } else {
                    if (iOrdinal12 != 2) {
                        k91.d();
                        return null;
                    }
                    i8 = R.string.playback_quality_low_desc;
                }
                String strI22 = un9.i(i8, b33Var24);
                b33Var24.q(false);
                return strI22;
            case 26:
                fa3 fa3Var = (fa3) obj;
                ((Integer) obj3).getClass();
                fa3Var.getClass();
                b33 b33Var25 = (b33) ((lf1) obj2);
                b33Var25.b0(1018740403);
                int iOrdinal13 = fa3Var.ordinal();
                if (iOrdinal13 == 0) {
                    i9 = R.string.hifi_very_high;
                } else if (iOrdinal13 == 1) {
                    i9 = R.string.hifi_lossless;
                } else {
                    if (iOrdinal13 != 2) {
                        k91.d();
                        return null;
                    }
                    i9 = R.string.hifi_hires;
                }
                String strI23 = un9.i(i9, b33Var25);
                b33Var25.q(false);
                return strI23;
            case 27:
                ((Integer) obj3).intValue();
                ((th6) obj).getClass();
                b33 b33Var26 = (b33) ((lf1) obj2);
                b33Var26.b0(356950200);
                b33Var26.q(false);
                return Boolean.FALSE;
            case 28:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((Integer) obj3).getClass();
                b33 b33Var27 = (b33) ((lf1) obj2);
                b33Var27.b0(-717634294);
                String strI24 = un9.i(zBooleanValue ? R.string.poster_motion_on : R.string.poster_motion_off, b33Var27);
                b33Var27.q(false);
                return strI24;
            default:
                br1 br1Var = (br1) obj;
                ((Integer) obj3).getClass();
                br1Var.getClass();
                b33 b33Var28 = (b33) ((lf1) obj2);
                b33Var28.b0(499410552);
                String strI25 = un9.i(br1Var == br1.X ? R.string.poster_cut_fast : R.string.poster_cut_fine, b33Var28);
                b33Var28.q(false);
                return strI25;
        }
    }
}
