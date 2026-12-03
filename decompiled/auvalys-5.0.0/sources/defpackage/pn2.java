package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pn2 implements Map.Entry, o44 {
    public final ai4 X;
    public final di4 Y;
    public pn2 Z;
    public pn2 h0;
    public boolean i0;

    public pn2(ai4 ai4Var, di4 di4Var) {
        this.X = ai4Var;
        this.Y = di4Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pn2) {
            pn2 pn2Var = (pn2) obj;
            return this.X.equals(pn2Var.X) && this.Y == pn2Var.Y;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.X;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.Y;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.Y.hashCode() + (this.X.hashCode() * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.X + ", value=" + this.Y + ")";
    }
}
