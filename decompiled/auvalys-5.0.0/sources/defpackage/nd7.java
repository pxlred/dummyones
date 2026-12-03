package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nd7 extends fm3 {
    public final transient Object[] Z;
    public final transient boolean h0;
    public final transient int i0;

    /* JADX WARN: Multi-variable type inference failed */
    public nd7(Object[] objArr, int i, int i2) {
        this.Z = objArr;
        this.h0 = i;
        this.i0 = i2;
    }

    @Override // defpackage.zl3
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        w02.D(i, this.i0);
        Object obj = this.Z[(i * 2) + (this.h0 ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.i0;
    }
}
