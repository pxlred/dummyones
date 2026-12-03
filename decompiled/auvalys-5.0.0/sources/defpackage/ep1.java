package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ep1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;

    public /* synthetic */ ep1(h13 h13Var, byte b) {
        this.X = b;
        this.Y = h13Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        ko1 ko1Var = ko1.Z;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                h13Var.b(ko1.X);
                break;
            case 1:
                h13Var.b(ko1.Y);
                break;
            case 2:
                h13Var.b(ko1Var);
                break;
            case 3:
                h13Var.b(ko1Var);
                break;
            case 4:
                h13Var.b("");
                break;
            case 5:
                h13Var.b(new kk7("explore.moods"));
                break;
            case 6:
                a65 a65Var = new a65();
                a65Var.put("id", "FEmusic_library_non_music_audio_list");
                h13Var.b(new kk7("explore.plain", a65Var.b()));
                break;
            case 7:
                Map mapSingletonMap = Collections.singletonMap("id", "SE");
                mapSingletonMap.getClass();
                h13Var.b(new kk7("podcasts.episodes", mapSingletonMap));
                break;
            case 8:
                h13Var.b(new kk7("account.page"));
                break;
            case 9:
                h13Var.b(null);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                h13Var.b(0);
                break;
            case DictionaryEntry.READING /* 11 */:
                h13Var.b(Boolean.TRUE);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                h13Var.b(Boolean.FALSE);
                break;
            case 13:
                h13Var.b(0L);
                break;
            case 14:
                h13Var.b(nm6.a);
                break;
            case 15:
                h13Var.b(le2.X);
                break;
            case 16:
                h13Var.b(Boolean.FALSE);
                break;
            case 17:
                h13Var.b(Boolean.TRUE);
                break;
            case 18:
                h13Var.b(0);
                break;
            case 19:
                h13Var.b("");
                break;
            default:
                h13Var.b(null);
                break;
        }
        return dj9Var;
    }
}
