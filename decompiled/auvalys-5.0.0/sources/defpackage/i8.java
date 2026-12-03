package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i8 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;

    public /* synthetic */ i8(wp7 wp7Var, byte b) {
        this.X = b;
        this.Y = wp7Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        he2 he2Var = he2.X;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.Y;
        switch (b) {
            case 0:
                hl8.o(wp7Var, "spotify", he2Var);
                break;
            case 1:
                l0 l0Var = wp7Var.e;
                Map mapSingletonMap = Collections.singletonMap("id", "RDPN");
                mapSingletonMap.getClass();
                l0Var.b(new kk7("podcasts.episodes", mapSingletonMap));
                break;
            case 2:
                l0 l0Var2 = wp7Var.e;
                Map mapSingletonMap2 = Collections.singletonMap("id", "SE");
                mapSingletonMap2.getClass();
                l0Var2.b(new kk7("podcasts.episodes", mapSingletonMap2));
                break;
            case 3:
                wp7Var.e.b(new pk7("auvalys_profile", 2));
                break;
            case 4:
                um2.t("spotify_library", wp7Var.e);
                break;
            case 5:
                hl8.o(wp7Var, "recognition", he2Var);
                break;
            case 6:
                l0 l0Var3 = wp7Var.e;
                Map mapSingletonMap3 = Collections.singletonMap("id", "RDPN");
                mapSingletonMap3.getClass();
                l0Var3.b(new kk7("online_playlist", mapSingletonMap3));
                break;
            case 7:
                gs4.a.k();
                wp7Var.f.a();
                break;
            case 8:
                um2.t("live.room", wp7Var.e);
                break;
            case 9:
                wp7Var.f.a();
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                wp7Var.e.b(lk7.a);
                break;
            case DictionaryEntry.READING /* 11 */:
                um2.t("recognition_history", wp7Var.e);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                um2.t("explore.moods", wp7Var.e);
                break;
            case 13:
                um2.t("explore.charts", wp7Var.e);
                break;
            case 14:
                um2.t("explore.new", wp7Var.e);
                break;
            case 15:
                if (wp7Var != null) {
                    hl8.o(wp7Var, "recognition", he2Var);
                    break;
                }
                break;
            case 16:
                if (wp7Var != null) {
                    hl8.o(wp7Var, "recognition", he2Var);
                    break;
                }
                break;
            case 17:
                wp7Var.e.b(new pk7("pc_sync", 2));
                break;
            case 18:
                um2.t("spotify_signin", wp7Var.e);
                break;
            case 19:
                um2.t("you.recap", wp7Var.e);
                break;
            case 20:
                um2.t("you.stats", wp7Var.e);
                break;
            case 21:
                wp7Var.e.b(new pk7(null, 3));
                break;
            case 22:
                wp7Var.e.b(new pk7("about", 2));
                break;
            case 23:
                wp7Var.e.b(new pk7(null, 3));
                break;
            case 24:
                if (!hl8.o(wp7Var, "about", he2Var)) {
                    wp7Var.e.b(new pk7(null, 3));
                    break;
                }
                break;
            case 25:
                um2.t("you.history", wp7Var.e);
                break;
            case 26:
                um2.t("you.stats", wp7Var.e);
                break;
            case 27:
                hl8.o(wp7Var, "recognition", he2Var);
                break;
            default:
                hl8.o(wp7Var, "equalizer", he2Var);
                break;
        }
        return dj9Var;
    }
}
