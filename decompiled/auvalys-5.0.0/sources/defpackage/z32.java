package defpackage;

import android.os.Build;
import android.view.DisplayCutout;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z32 {
    public final DisplayCutout a;

    public z32(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final lr3 a() {
        return Build.VERSION.SDK_INT >= 30 ? lr3.d(k4.f(this.a)) : lr3.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z32.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((z32) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
