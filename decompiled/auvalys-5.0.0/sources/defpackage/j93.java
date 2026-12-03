package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j93 extends l67 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ao9.a;
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
    }

    public j93() {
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
        bundle.putInt(l67.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j93)) {
            return false;
        }
        j93 j93Var = (j93) obj;
        return this.c == j93Var.c && this.b == j93Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public j93(boolean z) {
        this.b = true;
        this.c = z;
    }
}
