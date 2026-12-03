package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f85 {
    public final int a;
    public final List b;
    public final long c;
    public final Object d;
    public final mb0 e;
    public final y64 f;
    public final boolean g = false;
    public final int h;
    public final int[] i;
    public int j;
    public int k;

    public f85(int i, int i2, List list, long j, Object obj, mb0 mb0Var, y64 y64Var) {
        this.a = i;
        this.b = list;
        this.c = j;
        this.d = obj;
        this.e = mb0Var;
        this.f = y64Var;
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            ud6 ud6Var = (ud6) list.get(i3);
            iMax = Math.max(iMax, !this.g ? ud6Var.Y : ud6Var.X);
        }
        this.h = iMax;
        this.i = new int[this.b.size() * 2];
        this.k = Integer.MIN_VALUE;
    }

    public final void a(int i) {
        this.j += i;
        int[] iArr = this.i;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            boolean z = this.g;
            if ((z && i2 % 2 == 1) || (!z && i2 % 2 == 0)) {
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    public final void b(int i, int i2, int i3) {
        int i4;
        this.j = i;
        boolean z = this.g;
        this.k = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            ud6 ud6Var = (ud6) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.i;
            if (z) {
                iArr[i6] = Math.round((1.0f + (this.f != y64.X ? 0.0f * (-1.0f) : 0.0f)) * ((i2 - ud6Var.X) / 2.0f));
                iArr[i6 + 1] = i;
                i4 = ud6Var.Y;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                mb0 mb0Var = this.e;
                if (mb0Var == null) {
                    throw um2.c("null verticalAlignment");
                }
                iArr[i7] = mb0Var.a(ud6Var.Y, i3);
                i4 = ud6Var.X;
            }
            i += i4;
        }
    }
}
