package defpackage;

import ai.onnxruntime.R;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fe implements qn2 {
    public static final fe b = new fe(0);
    public static final fe c = new fe(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ fe(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.qn2
    public final List e() {
        byte b2 = 27;
        switch (this.a) {
            case 0:
                return r55.Y(new oh6("ambient", ah1.c, R.string.ambient_open, new rf4(b2), new a6((byte) 21)));
            default:
                return r55.Y(new oh6("share_song_card", vp6.b, R.string.share_song_card, new rf4(b2), new fs7((byte) 16)));
        }
    }

    @Override // defpackage.qn2
    public final String getId() {
        switch (this.a) {
            case 0:
                return "ambient";
            default:
                return "share";
        }
    }
}
