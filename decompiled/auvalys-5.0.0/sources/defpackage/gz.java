package defpackage;

import android.media.AudioFocusRequest;
import android.os.Handler;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gz {
    public final int a;
    public final dz b;
    public final Handler c;
    public final ty d;
    public final boolean e;
    public final AudioFocusRequest f;

    public gz(int i, dz dzVar, Handler handler, ty tyVar, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = tyVar;
        this.e = z;
        this.b = dzVar;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(tyVar.c()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(dzVar, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gz) {
            gz gzVar = (gz) obj;
            if (this.a == gzVar.a && this.e == gzVar.e && this.b == gzVar.b && this.c.equals(gzVar.c) && Objects.equals(this.d, gzVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }
}
