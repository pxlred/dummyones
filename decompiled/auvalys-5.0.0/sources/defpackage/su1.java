package defpackage;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class su1 {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public su1(h1a h1aVar, int i, int i2, u84 u84Var, f94 f94Var) {
        this.f = h1aVar;
        this.c = h1aVar;
        this.a = i;
        this.b = i2;
        this.d = u84Var;
        this.e = f94Var;
    }

    public long a(int i, int i2) {
        int i3;
        h1a h1aVar = (h1a) this.c;
        int[] iArr = (int[]) h1aVar.a;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = (int[]) h1aVar.b;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 < 0) {
            iq3.a("width must be >= 0");
        }
        return ri1.h(i3, i3, 0, Integer.MAX_VALUE);
    }

    public z84 b(int i) {
        hq1 hq1VarC = ((f94) this.e).c(i);
        int i2 = hq1VarC.a;
        int size = hq1VarC.b.size();
        int i3 = 0;
        y84[] y84VarArr = new y84[size];
        int i4 = 0;
        int i5 = (size == 0 || i2 + size == this.a) ? 0 : this.b;
        while (true) {
            List list = hq1VarC.b;
            if (i3 >= size) {
                return new z84(i, y84VarArr, (h1a) this.f, list, i5);
            }
            int i6 = (int) ((i73) list.get(i3)).a;
            int i7 = i5;
            y84 y84VarW = ((u84) this.d).w(i2 + i3, i4, i6, i7, a(i4, i6));
            i5 = i7;
            i4 += i6;
            y84VarArr[i3] = y84VarW;
            i3++;
        }
    }

    public boolean c() {
        return Objects.equals(((jx2) this.c).o, "audio/raw");
    }

    public su1(jx2 jx2Var, jx2 jx2Var2, int i, int i2, xz xzVar, yz yzVar) {
        this.c = jx2Var;
        this.d = jx2Var2;
        this.a = i;
        this.b = i2;
        this.e = xzVar;
        this.f = yzVar;
    }
}
