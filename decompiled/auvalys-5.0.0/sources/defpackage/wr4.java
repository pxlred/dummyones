package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wr4 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ wr4(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        ze3 ze3Var;
        switch (this.X) {
            case 0:
                xo4 xo4Var = (xo4) obj;
                xo4Var.getClass();
                return Boolean.valueOf(xo4Var instanceof fu4);
            case 1:
                String str = (String) obj;
                str.getClass();
                gd7 gd7Var = fq4.a;
                return fq4.b(4, null, "room.end", str);
            case 2:
                xo4 xo4Var2 = (xo4) obj;
                xo4Var2.getClass();
                return Boolean.valueOf(xo4Var2 == ko4.a);
            case 3:
                xo4 xo4Var3 = (xo4) obj;
                xo4Var3.getClass();
                return Boolean.valueOf(xo4Var3 instanceof to4);
            case 4:
                xo4 xo4Var4 = (xo4) obj;
                xo4Var4.getClass();
                return Boolean.valueOf(xo4Var4 instanceof to4);
            case 5:
                np4 np4Var = (np4) obj;
                np4Var.getClass();
                return Long.valueOf(np4Var.d);
            case 6:
                np4 np4Var2 = (np4) obj;
                np4Var2.getClass();
                return np4Var2.a;
            case 7:
                ((im1) obj).getClass();
                return new dx0();
            case 8:
                ((k42) obj).getClass();
                sj8 sj8Var = zp4.a;
                zp4.c = true;
                return new ik((byte) 11);
            case 9:
                String str2 = (String) obj;
                str2.getClass();
                if (!rp8.e0(str2) && rp8.D0(str2).toString().length() <= 40) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((im1) obj).getClass();
                return new g06();
            case DictionaryEntry.READING /* 11 */:
                ((im1) obj).getClass();
                return new mx8();
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ms4 ms4Var = (ms4) obj;
                ms4Var.getClass();
                return ms4Var.a;
            case 13:
                return new st4(true, ((st4) obj).b);
            case 14:
                oc9 oc9Var = (oc9) obj;
                oc9Var.getClass();
                return oc9Var.a;
            case 15:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT songId FROM local_file WHERE missingSince IS NOT NULL");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(rm7VarZ0.X(0));
                    }
                    return arrayList;
                } finally {
                }
            case 16:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM local_file");
                try {
                    int iD = d6.D(rm7VarZ0, "songId");
                    int iD2 = d6.D(rm7VarZ0, "mediaId");
                    int iD3 = d6.D(rm7VarZ0, "uri");
                    int iD4 = d6.D(rm7VarZ0, "folder");
                    int iD5 = d6.D(rm7VarZ0, "fileName");
                    int iD6 = d6.D(rm7VarZ0, "volume");
                    int iD7 = d6.D(rm7VarZ0, "dateModified");
                    int iD8 = d6.D(rm7VarZ0, "durationSec");
                    int iD9 = d6.D(rm7VarZ0, "sizeBytes");
                    int iD10 = d6.D(rm7VarZ0, "missingSince");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new kv4(rm7VarZ0.X(iD), rm7VarZ0.getLong(iD2), rm7VarZ0.X(iD3), rm7VarZ0.X(iD4), rm7VarZ0.X(iD5), rm7VarZ0.X(iD6), rm7VarZ0.getLong(iD7), (int) rm7VarZ0.getLong(iD8), rm7VarZ0.getLong(iD9), rm7VarZ0.isNull(iD10) ? null : Long.valueOf(rm7VarZ0.getLong(iD10))));
                    }
                    return arrayList2;
                } finally {
                }
            case 17:
                od odVar = (od) obj;
                odVar.getClass();
                return odVar.a;
            case 18:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 19:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                n92.T0(r74Var, n69.G(new g76[]{new g76(Float.valueOf(0.0f), new p81(2305843004918726656L)), new g76(Float.valueOf(0.5f), new p81(0L))}, 0.0f, Float.intBitsToFloat((int) (r74Var.X.b() & 4294967295L)), 10), 0L, 0L, 0.0f, null, 0, 126);
                r74Var.d();
                float fD0 = r74Var.D0(1.0f);
                float f = fD0 / 2.0f;
                float fD02 = r74Var.D0(26.0f);
                n92.b0(r74Var, n69.u(r55.Z(new p81(-9151314447111815168L), new p81(1945555034729086976L), new p81(1513209470501519360L), new p81(5620492330663411712L)), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (r11.b() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (r11.b() >> 32))) << 32)), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (r11.b() >> 32)) - fD0) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (r11.b() & 4294967295L)) - fD0) & 4294967295L), (Float.floatToRawIntBits(fD02) << 32) | (Float.floatToRawIntBits(fD02) & 4294967295L), 0.0f, new bq8(fD0, 0.0f, 0, 0, null, 30), 208);
                return dj9.a;
            case 20:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                a34Var.d = true;
                return dj9.a;
            case 21:
                nz7 nz7Var = (nz7) obj;
                nz7Var.getClass();
                nz7Var.a(Integer.valueOf(R.string.look_group_theme), new wr4((byte) 23));
                nz7Var.a(Integer.valueOf(R.string.settings_sec_app_icon), new wr4((byte) 24));
                nz7Var.a(Integer.valueOf(R.string.settings_sec_navigation), new wr4((byte) 25));
                nz7Var.a(Integer.valueOf(R.string.look_group_player), new wr4((byte) 26));
                nz7Var.a(Integer.valueOf(R.string.look_group_mini), new wr4((byte) 22));
                return dj9.a;
            case 22:
                nz7 nz7Var2 = (nz7) obj;
                nz7Var2.getClass();
                nz7Var2.b(R.string.look_mini_background, null);
                return dj9.a;
            case 23:
                nz7 nz7Var3 = (nz7) obj;
                wl1.w(nz7Var3, R.string.look_page_theme, null, R.string.look_color, null);
                nz7Var3.b(R.string.look_display_style, null);
                nz7Var3.b(R.string.look_icon_style, null);
                nz7Var3.b(R.string.look_ios_motion, null);
                nz7Var3.b(R.string.look_density, null);
                return dj9.a;
            case 24:
                nz7 nz7Var4 = (nz7) obj;
                nz7Var4.getClass();
                nz7Var4.b(R.string.look_app_icon, null);
                nz7Var4.b(R.string.look_dynamic_icon_colors, Integer.valueOf(R.string.look_dynamic_icon_colors_desc));
                return dj9.a;
            case 25:
                nz7 nz7Var5 = (nz7) obj;
                wl1.w(nz7Var5, R.string.look_collapse_bar, null, R.string.look_slim_bar, null);
                nz7Var5.b(R.string.look_streak_home, null);
                nz7Var5.b(R.string.library_set_grid_size, null);
                return dj9.a;
            case 26:
                nz7 nz7Var6 = (nz7) obj;
                nz7Var6.getClass();
                nz7Var6.b(R.string.look_player_background, null);
                nz7Var6.b(R.string.look_hide_thumbnail, Integer.valueOf(R.string.look_hide_thumbnail_desc));
                nz7Var6.b(R.string.look_full_cover, null);
                nz7Var6.b(R.string.look_crop_art, Integer.valueOf(R.string.look_crop_art_desc));
                nz7Var6.b(R.string.look_button_colors, null);
                nz7Var6.b(R.string.look_slider_style, null);
                nz7Var6.b(R.string.look_swipe_song, null);
                nz7Var6.b(R.string.canvas_spotify, null);
                return dj9.a;
            case 27:
                o64 o64Var = (o64) obj;
                o64Var.getClass();
                return o64Var.a;
            case 28:
                vd6 vd6Var = (vd6) obj;
                if (vd6Var.K()) {
                    iz4 iz4Var = vd6Var.Y;
                    if (!iz4Var.s0) {
                        h13 h13VarG = vd6Var.X.g();
                        if (vd6Var.X.f() != null) {
                            iz4Var.n1();
                        } else if (h13VarG == null) {
                            iz4Var.l0 = null;
                            iz4Var.m0 = null;
                            iz4Var.k0 = null;
                            iz4Var.n1();
                        } else {
                            iz4Var.l0 = null;
                            iz4Var.m0 = null;
                            iz4Var.V0(vd6Var, 9223372034707292159L, 0L);
                            iz4Var.k0 = h13VarG;
                        }
                    }
                }
                return dj9.a;
            default:
                vd6 vd6Var2 = (vd6) obj;
                if (vd6Var2.K() && (ze3Var = vd6Var2.Z) != null) {
                    vd6Var2.Y.o1(ze3Var);
                }
                return dj9.a;
        }
    }
}
