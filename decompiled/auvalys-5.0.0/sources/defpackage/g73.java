package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g73 implements h73 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public g73(int i) {
        this.a = i;
        if (i > 0) {
            return;
        }
        jq3.a("Provided count should be larger than zero");
    }

    @Override // defpackage.h73
    public final ArrayList a(r02 r02Var, int i, int i2) {
        return o32.s(i, this.a, i2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g73) {
            return this.a == ((g73) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return -this.a;
    }
}
