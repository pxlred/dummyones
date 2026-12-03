package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kd7 extends fm3 {
    public final /* synthetic */ ld7 Z;

    public kd7(ld7 ld7Var) {
        this.Z = ld7Var;
    }

    @Override // defpackage.zl3
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ld7 ld7Var = this.Z;
        w02.D(i, ld7Var.k0);
        Object[] objArr = ld7Var.i0;
        int i2 = i * 2;
        boolean z = ld7Var.j0;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Z.k0;
    }
}
