package defpackage;

import com.auvalys.music.playback.PlaybackService;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uh6 implements qi6 {
    public final /* synthetic */ byte a;

    public /* synthetic */ uh6(byte b) {
        this.a = b;
    }

    @Override // defpackage.qi6
    public final void a() {
        switch (this.a) {
            case 0:
                el2 el2Var = vh6.a;
                vh6.a = null;
                Iterator it = vh6.b.iterator();
                it.getClass();
                while (it.hasNext()) {
                    try {
                        ((h13) it.next()).b(null);
                    } catch (Throwable unused) {
                    }
                }
                break;
            default:
                try {
                    fy9.b();
                    break;
                } catch (Throwable unused2) {
                    return;
                }
        }
    }

    @Override // defpackage.qi6
    public final void c(PlaybackService playbackService, bq bqVar, el2 el2Var) {
        switch (this.a) {
            case 0:
                el2 el2Var2 = vh6.a;
                vh6.a = el2Var;
                Iterator it = vh6.b.iterator();
                it.getClass();
                while (it.hasNext()) {
                    try {
                        ((h13) it.next()).b(el2Var);
                    } catch (Throwable unused) {
                    }
                }
                break;
            default:
                try {
                    fy9.a(playbackService, el2Var);
                    break;
                } catch (Throwable unused2) {
                    return;
                }
        }
    }
}
