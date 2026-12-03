package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e33 {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final yp5 e;
    public final sw8 f;

    public e33(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            qt6.a("Invalid start index");
        }
        this.d = new ArrayList();
        yp5 yp5Var = new yp5();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            c54 c54Var = (c54) this.a.get(i3);
            int i4 = c54Var.c;
            int i5 = c54Var.d;
            yp5Var.i(i4, new m73(i3, i2, i5));
            i2 += i5;
        }
        this.e = yp5Var;
        this.f = new sw8(new lr(this, (byte) 3));
    }

    public final boolean a(int i, int i2) {
        m73 m73Var;
        int i3;
        int i4;
        yp5 yp5Var = this.e;
        m73 m73Var2 = (m73) yp5Var.b(i);
        if (m73Var2 == null) {
            return false;
        }
        int i5 = m73Var2.b;
        int i6 = i2 - m73Var2.c;
        m73Var2.c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = yp5Var.c;
        long[] jArr = yp5Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (m73Var = (m73) objArr[(i7 << 3) + i9]).b) >= i5 && m73Var != m73Var2 && (i4 = i3 + i6) >= 0) {
                        m73Var.b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
