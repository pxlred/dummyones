package defpackage;

import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class st extends x1 implements RandomAccess {
    public final /* synthetic */ int[] X;

    public st(int[] iArr) {
        this.X = iArr;
    }

    @Override // defpackage.u0
    public final int a() {
        return this.X.length;
    }

    @Override // defpackage.u0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return rt.t0(((Number) obj).intValue(), this.X);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return Integer.valueOf(this.X[i]);
    }

    @Override // defpackage.x1, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            return rt.P0(((Number) obj).intValue(), this.X);
        }
        return -1;
    }

    @Override // defpackage.u0, java.util.Collection
    public final boolean isEmpty() {
        return this.X.length == 0;
    }

    @Override // defpackage.x1, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Number) obj).intValue();
            int[] iArr = this.X;
            int length = iArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (iIntValue == iArr[length]) {
                        return length;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
        }
        return -1;
    }
}
