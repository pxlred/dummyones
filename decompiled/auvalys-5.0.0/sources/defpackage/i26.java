package defpackage;

import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i26 extends x1 implements RandomAccess {
    public final ci0[] X;
    public final int[] Y;

    public i26(ci0[] ci0VarArr, int[] iArr) {
        this.X = ci0VarArr;
        this.Y = iArr;
    }

    @Override // defpackage.u0
    public final int a() {
        return this.X.length;
    }

    @Override // defpackage.u0, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ci0) {
            return super.contains((ci0) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.X[i];
    }

    @Override // defpackage.x1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ci0) {
            return super.indexOf((ci0) obj);
        }
        return -1;
    }

    @Override // defpackage.x1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ci0) {
            return super.lastIndexOf((ci0) obj);
        }
        return -1;
    }
}
