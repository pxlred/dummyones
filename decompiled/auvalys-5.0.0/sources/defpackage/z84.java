package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z84 {
    public final int a;
    public final y84[] b;
    public final h1a c;
    public final List d;
    public final int e;
    public final int f;
    public final int g;

    public z84(int i, y84[] y84VarArr, h1a h1aVar, List list, int i2) {
        this.a = i;
        this.b = y84VarArr;
        this.c = h1aVar;
        this.d = list;
        this.e = i2;
        int iMax = 0;
        for (y84 y84Var : y84VarArr) {
            iMax = Math.max(iMax, y84Var.n);
        }
        this.f = iMax;
        int i3 = iMax + this.e;
        this.g = i3 >= 0 ? i3 : 0;
    }

    public final y84[] a(int i, int i2, int i3) {
        y84[] y84VarArr = this.b;
        int length = y84VarArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            y84 y84Var = y84VarArr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((i73) this.d.get(i5)).a;
            y84Var.n(i, ((int[]) this.c.b)[i6], i2, i3, this.a, i6);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return y84VarArr;
    }
}
