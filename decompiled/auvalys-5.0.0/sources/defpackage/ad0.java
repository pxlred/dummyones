package defpackage;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ad0 extends s81 {
    public final long b;
    public final int c;

    /* JADX WARN: Illegal instructions before constructor call */
    public ad0(long j, int i) {
        ColorFilter porterDuffColorFilter;
        if (Build.VERSION.SDK_INT >= 29) {
            nf.g();
            porterDuffColorFilter = nf.d(k75.v0(j), eh9.G0(i));
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(k75.v0(j), eh9.H0(i));
        }
        super(porterDuffColorFilter);
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad0)) {
            return false;
        }
        ad0 ad0Var = (ad0) obj;
        return di9.a(this.b, ad0Var.b) && this.c == ad0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return u06.o("BlendModeColorFilter(color=", p81.i(this.b), ", blendMode=", ah.Q(this.c), ")");
    }
}
