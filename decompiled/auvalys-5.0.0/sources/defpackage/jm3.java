package defpackage;

import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jm3 extends jj9 {
    public final jj9 X;
    public Object Y = null;
    public jj9 Z = i14.h0;

    public jm3(gm3 gm3Var) {
        this.X = gm3Var.i0.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Z.hasNext() || this.X.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.Z.hasNext()) {
            Map.Entry entry = (Map.Entry) this.X.next();
            this.Y = entry.getKey();
            this.Z = ((zl3) entry.getValue()).iterator();
        }
        Object obj = this.Y;
        Objects.requireNonNull(obj);
        return new am3(obj, this.Z.next());
    }
}
