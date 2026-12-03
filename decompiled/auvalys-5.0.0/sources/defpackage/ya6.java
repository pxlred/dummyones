package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ya6 extends l67 {
    public static final String c;
    public final float b;

    static {
        String str = ao9.a;
        c = Integer.toString(1, 36);
    }

    public ya6(float f) {
        w02.z("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // defpackage.l67
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // defpackage.l67
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(l67.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ya6) {
            return this.b == ((ya6) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public ya6() {
        this.b = -1.0f;
    }
}
