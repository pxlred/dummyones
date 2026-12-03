package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class km3 extends zl3 {
    public final gm3 Y;

    public km3(gm3 gm3Var) {
        this.Y = gm3Var;
    }

    @Override // defpackage.zl3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.Y.c(entry.getKey(), entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: h */
    public final jj9 iterator() {
        return new jm3(this.Y);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.Y.j0;
    }
}
