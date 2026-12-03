package defpackage;

import ai.onnxruntime.R;
import com.auvalys.music.AuvalysApp;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wd8 implements qn2 {
    public static final wd8 a = new wd8();
    public static final kk7 b = new kk7("equalizer");

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        kh2.e(auvalysApp, bqVar);
        vd8.b(bqVar);
    }

    @Override // defpackage.qn2
    public final Map c() {
        return q65.i0(new g76("equalizer", gn6.f), new g76("equalizer_autoeq", gn6.g));
    }

    @Override // defpackage.qn2
    public final List e() {
        return r55.Z(new oh6("equalizer", (hl3) zf6.b.getValue(), R.string.sound_action_eq, new oq6((byte) 12), new tb8((byte) 18)), new oh6("sound_style", (hl3) zf6.c.getValue(), R.string.sound_style_title, new oq6((byte) 13), new tb8((byte) 19)), new oh6("system_equalizer", (hl3) zf6.e.getValue(), R.string.sound_action_system_eq, new rf4((byte) 27), new tb8((byte) 20)));
    }

    @Override // defpackage.qn2
    public final String getId() {
        return "sound";
    }
}
