package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jd7 extends fm3 {
    public static final jd7 i0 = new jd7(0, new Object[0]);
    public final transient Object[] Z;
    public final transient int h0;

    public jd7(int i, Object[] objArr) {
        this.Z = objArr;
        this.h0 = i;
    }

    @Override // defpackage.fm3, defpackage.zl3
    public final int b(int i, Object[] objArr) {
        Object[] objArr2 = this.Z;
        int i2 = this.h0;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.zl3
    public final Object[] c() {
        return this.Z;
    }

    @Override // defpackage.zl3
    public final int e() {
        return this.h0;
    }

    @Override // defpackage.zl3
    public final int f() {
        return 0;
    }

    @Override // defpackage.zl3
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        w02.D(i, this.h0);
        Object obj = this.Z[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h0;
    }
}
