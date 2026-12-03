package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zx8 implements gx7, la2 {
    public final gx7 a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public zx8(gx7 gx7Var, int i) {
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
        return i >= this.b ? this : new zx8(this.a, i);
    }

    @Override // defpackage.la2
    public final gx7 b(int i) {
        byte b = this.b;
        return i >= b ? ke2.a : new pq8(this.a, i, b);
    }

    @Override // defpackage.gx7
    public final Iterator iterator() {
        return new ja2(this);
    }
}
