package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pq8 implements gx7, la2 {
    public final gx7 a;
    public final int b;
    public final int c;

    public pq8(gx7 gx7Var, int i, int i2) {
        gx7Var.getClass();
        this.a = gx7Var;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            qi0.m(u06.k(i, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 < 0) {
            qi0.m(u06.k(i2, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        qi0.m(u06.j(i2, i, "endIndex should be not less than startIndex, but was ", " < "));
        throw null;
    }

    @Override // defpackage.la2
    public final gx7 a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? this : new pq8(this.a, i3, i + i3);
    }

    @Override // defpackage.la2
    public final gx7 b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? ke2.a : new pq8(this.a, i3 + i, i2);
    }

    @Override // defpackage.gx7
    public final Iterator iterator() {
        return new n33(this);
    }
}
