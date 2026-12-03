package defpackage;

import ai.onnxruntime.R;
import com.auvalys.music.AuvalysApp;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d15 implements qn2 {
    public static final d15 a = new d15();

    @Override // defpackage.qn2
    public final qi6 a() {
        return vh6.c;
    }

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        i52.e = mj7.c;
        i52.f = mj7.d;
    }

    @Override // defpackage.qn2
    public final List d() {
        s35 s35Var = s35.a;
        hl3 hl3Var = tq1.q;
        e86 e86Var = di3.a;
        hl3 hl3VarF = wl1.f(hl3Var, "lyrics");
        ArrayList arrayListM0 = s22.m0(new n15((byte) 10));
        ce1 ce1Var = eh9.c;
        pz7 pz7Var = pz7.i0;
        xz7 xz7Var = new xz7("lyrics", pz7Var, R.string.settings_part_lyrics, hl3VarF, 10, null, arrayListM0, ce1Var, 32);
        hl3 hl3Var2 = o15.g;
        ArrayList arrayList = new ArrayList();
        Integer numValueOf = Integer.valueOf(R.string.lyrics_tr_group_provider);
        arrayList.add(new oz7(R.string.lyrics_tr_provider, null, numValueOf));
        arrayList.add(new oz7(R.string.lyrics_tr_base_url, null, numValueOf));
        Integer numValueOf2 = Integer.valueOf(R.string.lyrics_tr_group_key);
        arrayList.add(new oz7(R.string.lyrics_tr_key, null, numValueOf2));
        arrayList.add(new oz7(R.string.lyrics_tr_model, null, numValueOf2));
        arrayList.add(new oz7(R.string.lyrics_tr_formality, null, numValueOf2));
        Integer numValueOf3 = Integer.valueOf(R.string.lyrics_tr_group_mode);
        arrayList.add(new oz7(R.string.lyrics_tr_mode, null, numValueOf3));
        arrayList.add(new oz7(R.string.lyrics_tr_prompt, null, numValueOf3));
        arrayList.add(new oz7(R.string.lyrics_tr_language, null, numValueOf3));
        xz7 xz7Var2 = new xz7("lyrics_translation", pz7Var, R.string.lyrics_tr_title, hl3Var2, 20, null, arrayList, ah.h, 32);
        hl3 hl3Var3 = o15.j;
        ArrayList arrayList2 = new ArrayList();
        Integer numValueOf4 = Integer.valueOf(R.string.lyrics_roman_options);
        arrayList2.add(new oz7(R.string.lyrics_roman_as_main, null, numValueOf4));
        arrayList2.add(new oz7(R.string.lyrics_roman_per_line, null, numValueOf4));
        arrayList2.add(new oz7(R.string.lyrics_roman_all, null, Integer.valueOf(R.string.lyrics_roman_languages)));
        return r55.Z(xz7Var, xz7Var2, new xz7("lyrics_romanization", pz7Var, R.string.lyrics_roman_title, hl3Var3, 30, null, arrayList2, y76.f, 32));
    }

    @Override // defpackage.qn2
    public final List e() {
        e86 e86Var = di3.a;
        return r55.Y(new oh6("share_video", wl1.f(null, "video"), R.string.lyrics_share_video, new rf4((byte) 27), new vz4((byte) 13)));
    }

    @Override // defpackage.qn2
    public final String getId() {
        return "lyrics";
    }
}
