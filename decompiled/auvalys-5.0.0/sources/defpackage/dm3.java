package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dm3 extends fm3 {
    public final transient int Z;
    public final transient int h0;
    public final /* synthetic */ fm3 i0;

    public dm3(fm3 fm3Var, int i, int i2) {
        this.i0 = fm3Var;
        this.Z = i;
        this.h0 = i2;
    }

    @Override // defpackage.zl3
    public final Object[] c() {
        return this.i0.c();
    }

    @Override // defpackage.zl3
    public final int e() {
        return this.i0.f() + this.Z + this.h0;
    }

    @Override // defpackage.zl3
    public final int f() {
        return this.i0.f() + this.Z;
    }

    @Override // defpackage.zl3
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        w02.D(i, this.h0);
        return this.i0.get(i + this.Z);
    }

    @Override // defpackage.fm3, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.fm3, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h0;
    }

    @Override // defpackage.fm3, java.util.List
    /* renamed from: t */
    public final fm3 subList(int i, int i2) {
        w02.I(i, i2, this.h0);
        int i3 = this.Z;
        return this.i0.subList(i + i3, i2 + i3);
    }

    @Override // defpackage.fm3, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
