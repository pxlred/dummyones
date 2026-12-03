package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ka2 implements gx7, la2 {
    public final gx7 a;
    public final int b;

    public ka2(gx7 gx7Var, int i) {
        gx7Var.getClass();
        this.a = gx7Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        qi0.k(i, 46, "count must be non-negative, but was ");
        throw null;
    }

    @Override // defpackage.la2
    public final gx7 a(int i) {
        int i2 = this.b;
        int i3 = i2 + i;
        return i3 < 0 ? new zx8(this, i) : new pq8(this.a, i2, i3);
    }

    @Override // defpackage.la2
    public final gx7 b(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new ka2(this, i) : new ka2(this.a, i2);
    }

    @Override // defpackage.gx7
    public final Iterator iterator() {
        return new ja2(this);
    }
}
