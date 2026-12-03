package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b99 extends l67 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ao9.a;
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
    }

    public b99() {
        this.b = false;
        this.c = false;
    }

    @Override // defpackage.l67
    public final boolean b() {
        return this.b;
    }

    @Override // defpackage.l67
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(l67.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b99)) {
            return false;
        }
        b99 b99Var = (b99) obj;
        return this.c == b99Var.c && this.b == b99Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public b99(boolean z) {
        this.b = true;
        this.c = z;
    }
}
