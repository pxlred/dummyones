package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cj8 extends l67 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = ao9.a;
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
    }

    public cj8(float f, int i) {
        boolean z = false;
        w02.z("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        w02.z("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // defpackage.l67
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // defpackage.l67
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(l67.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cj8)) {
            return false;
        }
        cj8 cj8Var = (cj8) obj;
        return this.b == cj8Var.b && this.c == cj8Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public cj8(int i) {
        w02.z("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
