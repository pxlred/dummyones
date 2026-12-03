package defpackage;

import ai.onnxruntime.R;
import android.os.Build;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pt0 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ aj0 Y;

    public /* synthetic */ pt0(aj0 aj0Var, int i) {
        this.X = (byte) 0;
        this.Y = aj0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        g76 g76VarP0;
        String strH;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                oz.d(this.Y, (lf1) obj, o42.t0(49));
                break;
            case 1:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    u02 u02Var = u02.A0;
                    aj0 aj0Var = this.Y;
                    u02Var.e(aj0Var, b33Var, 48);
                    u02Var.d(aj0Var, b33Var, 48);
                    u02Var.h(aj0Var, b33Var, 48);
                    du6 du6Var = ij1.k;
                    Integer numValueOf = Integer.valueOf(R.string.explore_set_stats_playlists_desc);
                    e86 e86Var = di3.a;
                    am7.m(aj0Var, du6Var, R.string.explore_set_stats_playlists, numValueOf, wl1.f(null, "chart"), false, false, null, false, null, b33Var, 0, 8160);
                    am7.m(aj0Var, cz4.x, R.string.look_swipe_songs, null, wl1.f(null, "swipe"), false, false, null, false, null, b33Var, 0, 8168);
                    u02Var.g(aj0Var, b33Var, 48);
                    break;
                }
            case 2:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    du6 du6Var2 = ij1.h;
                    e86 e86Var2 = di3.a;
                    am7.m(this.Y, du6Var2, R.string.explore_set_artist_description, null, wl1.f(null, "info"), false, false, null, false, null, b33Var2, 0, 8168);
                    break;
                }
            case 3:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    du6 du6Var3 = ij1.c;
                    hl3 hl3VarS = l80.S("explicit");
                    aj0 aj0Var2 = this.Y;
                    am7.m(aj0Var2, du6Var3, R.string.explore_set_hide_explicit, null, hl3VarS, false, false, null, false, null, b33Var3, 0, 8168);
                    am7.m(aj0Var2, ij1.d, R.string.explore_set_hide_video, null, l80.K(null, "slow_video"), false, false, null, false, null, b33Var3, 0, 8168);
                    am7.m(aj0Var2, ij1.e, R.string.explore_set_hide_search_videos, null, l80.K(tq1.a, "search"), false, false, null, false, null, b33Var3, 0, 8168);
                    am7.m(aj0Var2, ij1.f, R.string.explore_set_prefer_audio, null, l80.K(tq1.r, "music"), false, false, null, false, null, b33Var3, 0, 8168);
                    am7.m(aj0Var2, ij1.g, R.string.explore_set_hide_shorts, null, l80.K(null, "hide_image"), false, false, null, false, null, b33Var3, 0, 8168);
                    break;
                }
            case 4:
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var4.V();
                    break;
                } else {
                    du6 du6Var4 = cz4.w;
                    oe1 oe1Var = new oe1((byte) 3);
                    e86 e86Var3 = di3.a;
                    hl3 hl3VarF = wl1.f(null, "nav_bar");
                    aj0 aj0Var3 = this.Y;
                    am7.c(aj0Var3, du6Var4, R.string.look_default_tab, gj8.Z, oe1Var, hl3VarF, false, false, null, null, b33Var4, 0, 4032);
                    am7.m(aj0Var3, ij1.i, R.string.explore_set_home_random, null, wl1.f(tq1.k, "shuffle"), false, false, null, false, null, b33Var4, 0, 8168);
                    am7.c(aj0Var3, ij1.j, R.string.explore_set_quick_picks, i81.s1(a57.h0), new oe1((byte) 4), wl1.f(null, "home_outline"), false, false, null, null, b33Var4, 0, 4032);
                    break;
                }
            case 5:
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    b33Var5.V();
                    break;
                } else {
                    du6 du6Var5 = cz4.o;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = xj5.k0.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((xj5) next) != xj5.Z || Build.VERSION.SDK_INT >= 31) {
                            arrayList.add(next);
                        }
                    }
                    rf4 rf4Var = new rf4((byte) 7);
                    e86 e86Var4 = di3.a;
                    am7.c(this.Y, du6Var5, R.string.look_mini_background, arrayList, rf4Var, wl1.f(null, "gradient"), false, true, null, null, b33Var5, 100663296, 3776);
                    break;
                }
            case 6:
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    b33Var6.V();
                    break;
                } else {
                    du6 du6Var6 = dg6.D;
                    hl3 hl3VarK = l80.K(null, "bluetooth");
                    aj0 aj0Var4 = this.Y;
                    am7.m(aj0Var4, du6Var6, R.string.playback_resume_bluetooth, null, hl3VarK, false, false, null, false, null, b33Var6, 0, 8168);
                    am7.m(aj0Var4, dg6.B, R.string.playback_stop_on_task_clear, null, l80.S("clear_all"), false, false, null, false, null, b33Var6, 0, 8168);
                    am7.m(aj0Var4, dg6.C, R.string.playback_pause_on_mute, null, l80.K(null, "volume_off"), false, false, null, false, null, b33Var6, 0, 8168);
                    am7.m(aj0Var4, dg6.E, R.string.playback_keep_playing_games, null, l80.U(), false, false, null, false, null, b33Var6, 0, 8168);
                    am7.m(aj0Var4, cz4.A, R.string.look_keep_screen_on, null, l80.K(null, "screenshot"), false, false, null, false, null, b33Var6, 0, 8168);
                    am7.m(aj0Var4, dg6.F, R.string.playback_video_mode, null, l80.K(null, "slow_video"), false, false, null, false, null, b33Var6, 0, 8168);
                    am7.m(aj0Var4, dg6.G, R.string.playback_video_autoplay, null, l80.K(null, "slow_video"), false, false, null, false, null, b33Var6, 0, 8168);
                    break;
                }
            case 7:
                lf1 lf1Var7 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    b33Var7.V();
                    break;
                } else {
                    du6 du6Var7 = dg6.I;
                    rf4 rf4Var2 = new rf4((byte) 21);
                    e86 e86Var5 = di3.a;
                    hl3 hl3VarF2 = wl1.f(null, "graphic_eq");
                    rf4 rf4Var3 = new rf4((byte) 22);
                    aj0 aj0Var5 = this.Y;
                    am7.c(aj0Var5, du6Var7, R.string.output_precision, l36.h0, rf4Var2, hl3VarF2, false, true, rf4Var3, null, b33Var7, 100663296, 3264);
                    am7.m(aj0Var5, dg6.J, R.string.output_prefer_usb, Integer.valueOf(R.string.output_prefer_usb_desc), wl1.f(null, "link"), false, false, null, false, null, b33Var7, 0, 8160);
                    zq5 zq5VarN = m52.n(yf6.p, b33Var7);
                    Object objP = b33Var7.P();
                    if (objP == kf1.a) {
                        objP = Character.valueOf(DecimalFormatSymbols.getInstance().getDecimalSeparator());
                        b33Var7.k0(objP);
                    }
                    char cCharValue = ((Character) objP).charValue();
                    k36 k36Var = (k36) zq5VarN.getValue();
                    if (k36Var == null) {
                        b33Var7.b0(-396989955);
                        b33Var7.q(false);
                        g76VarP0 = null;
                    } else {
                        b33Var7.b0(-396989954);
                        g76VarP0 = y12.p0(k36Var, cCharValue, b33Var7);
                        b33Var7.q(false);
                    }
                    String strI = un9.i(R.string.output_now, b33Var7);
                    if (g76VarP0 != null) {
                        strH = g76VarP0.X + "\n" + g76VarP0.Y;
                    } else {
                        strH = null;
                    }
                    if (strH == null) {
                        strH = um2.h(b33Var7, -428441612, R.string.output_now_none, b33Var7, false);
                    } else {
                        b33Var7.b0(-428443038);
                        b33Var7.q(false);
                    }
                    am7.e(strI, strH, wl1.f(null, "info"), null, false, b33Var7, 0, 24);
                    break;
                }
            case 8:
                lf1 lf1Var8 = (lf1) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                b33 b33Var8 = (b33) lf1Var8;
                if (!b33Var8.S(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    b33Var8.V();
                    break;
                } else {
                    du6 du6Var8 = dg6.o;
                    hl3 hl3VarS2 = l80.S("queue_music");
                    aj0 aj0Var6 = this.Y;
                    am7.m(aj0Var6, du6Var8, R.string.playback_persistent_queue, null, hl3VarS2, false, false, null, false, null, b33Var8, 0, 8168);
                    am7.m(aj0Var6, dg6.p, R.string.playback_auto_load_more, null, l80.K(null, "playlist_add"), false, false, null, false, null, b33Var8, 0, 8168);
                    am7.m(aj0Var6, dg6.q, R.string.playback_auto_radio, Integer.valueOf(R.string.playback_auto_radio_desc), l80.K(tq1.o, "radio"), false, false, null, false, null, b33Var8, 0, 8160);
                    am7.m(aj0Var6, dg6.r, R.string.playback_autoplay, null, l80.K(null, "skip_next"), false, false, null, false, null, b33Var8, 0, 8168);
                    du6 du6Var9 = dg6.s;
                    hl3 hl3Var = tq1.l;
                    am7.m(aj0Var6, du6Var9, R.string.playback_autoplay_no_repeat, null, l80.K(hl3Var, "repeat"), false, false, null, false, null, b33Var8, 0, 8168);
                    am7.m(aj0Var6, dg6.t, R.string.playback_no_autoload_repeat_all, null, l80.K(hl3Var, "repeat"), false, false, null, false, null, b33Var8, 0, 8168);
                    am7.m(aj0Var6, dg6.v, R.string.playback_similar_content, null, l80.K(null, "similar"), false, false, null, false, null, b33Var8, 0, 8168);
                    am7.m(aj0Var6, dg6.w, R.string.playback_persistent_shuffle, Integer.valueOf(R.string.playback_persistent_shuffle_desc), l80.X(), false, false, null, false, null, b33Var8, 0, 8160);
                    am7.m(aj0Var6, dg6.x, R.string.playback_remember_shuffle_repeat, Integer.valueOf(R.string.playback_remember_shuffle_repeat_desc), l80.K(hl3Var, "repeat"), false, false, null, false, null, b33Var8, 0, 8160);
                    am7.m(aj0Var6, dg6.y, R.string.playback_shuffle_list_first, Integer.valueOf(R.string.playback_shuffle_list_first_desc), l80.X(), false, false, null, false, null, b33Var8, 0, 8160);
                    am7.m(aj0Var6, dg6.z, R.string.playback_no_duplicates, Integer.valueOf(R.string.playback_no_duplicates_desc), l80.S("queue_music"), false, false, null, false, null, b33Var8, 0, 8160);
                    am7.m(aj0Var6, dg6.A, R.string.playback_auto_skip_error, null, l80.K(null, "skip_next"), false, false, null, false, null, b33Var8, 0, 8168);
                    break;
                }
            default:
                lf1 lf1Var9 = (lf1) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                b33 b33Var9 = (b33) lf1Var9;
                if (!b33Var9.S(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    b33Var9.V();
                    break;
                } else {
                    du6 du6Var10 = p25.n;
                    hl3 hl3Var2 = tq1.n;
                    e86 e86Var6 = di3.a;
                    hl3 hl3VarF3 = wl1.f(hl3Var2, "queue");
                    aj0 aj0Var7 = this.Y;
                    am7.m(aj0Var7, du6Var10, R.string.lyrics_roman_as_main, null, hl3VarF3, false, true, null, false, null, b33Var9, 100663296, 7912);
                    am7.m(aj0Var7, p25.o, R.string.lyrics_roman_per_line, null, wl1.f(null, "info"), false, true, null, false, null, b33Var9, 100663296, 7912);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ pt0(aj0 aj0Var, byte b) {
        this.X = b;
        this.Y = aj0Var;
    }
}
