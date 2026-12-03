package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ma implements rl2 {
    public final sc9 a;
    public final int b;
    public final int[] c;
    public final jx2[] d;
    public int e;
    public final /* synthetic */ byte f;

    public ma(sc9 sc9Var, int[] iArr, byte b) {
        jx2[] jx2VarArr;
        this.f = b;
        w02.L(iArr.length > 0);
        sc9Var.getClass();
        jx2[] jx2VarArr2 = sc9Var.d;
        this.a = sc9Var;
        int length = iArr.length;
        this.b = length;
        this.d = new jx2[length];
        int i = 0;
        while (true) {
            int length2 = iArr.length;
            jx2VarArr = this.d;
            if (i >= length2) {
                break;
            }
            jx2VarArr[i] = jx2VarArr2[iArr[i]];
            i++;
        }
        Arrays.sort(jx2VarArr, new tg((byte) 3));
        this.c = new int[this.b];
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            if (i2 >= i3) {
                long[] jArr = new long[i3];
                return;
            }
            int[] iArr2 = this.c;
            jx2 jx2Var = this.d[i2];
            int i4 = 0;
            while (true) {
                if (i4 >= jx2VarArr2.length) {
                    i4 = -1;
                    break;
                } else if (jx2Var == jx2VarArr2[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
            iArr2[i2] = i4;
            i2++;
        }
    }

    public static void m(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            cm3 cm3Var = (cm3) arrayList.get(i);
            if (cm3Var != null) {
                cm3Var.c(new la(j, jArr[i]));
            }
        }
    }

    @Override // defpackage.rl2
    public final sc9 a() {
        return this.a;
    }

    @Override // defpackage.rl2
    public final jx2 c(int i) {
        return this.d[i];
    }

    @Override // defpackage.rl2
    public void d() {
        byte b = this.f;
    }

    @Override // defpackage.rl2
    public final int e(int i) {
        return this.c[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ma maVar = (ma) obj;
            if (this.a.equals(maVar.a) && Arrays.equals(this.c, maVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.rl2
    public void f() {
        byte b = this.f;
    }

    @Override // defpackage.rl2
    public final int g() {
        return this.c[0];
    }

    @Override // defpackage.rl2
    public final jx2 h() {
        return this.d[0];
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        this.e = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.rl2
    public void i(float f) {
        byte b = this.f;
    }

    @Override // defpackage.rl2
    public final int l(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.rl2
    public final int length() {
        return this.c.length;
    }

    private final void n() {
    }

    private final void p() {
    }

    public final void o() {
    }

    public final void q() {
    }

    private final void r(float f) {
    }

    @Override // defpackage.rl2
    public final void b(boolean z) {
    }

    public final void s(float f) {
    }
}
