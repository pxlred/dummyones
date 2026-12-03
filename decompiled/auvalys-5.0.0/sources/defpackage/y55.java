package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y55 implements Map.Entry, q44 {
    public final a65 X;
    public final int Y;
    public final int Z;

    public y55(a65 a65Var, int i) {
        this.X = a65Var;
        this.Y = i;
        this.Z = a65Var.l0;
    }

    public final void a() {
        if (this.X.l0 != this.Z) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return tt3.o0(entry.getKey(), getKey()) && tt3.o0(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.X.X[this.Y];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.X.Y;
        objArr.getClass();
        return objArr[this.Y];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        a65 a65Var = this.X;
        a65Var.c();
        Object[] objArr = a65Var.Y;
        if (objArr == null) {
            int length = a65Var.X.length;
            if (length < 0) {
                qi0.n("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            a65Var.Y = objArr;
        }
        int i = this.Y;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
