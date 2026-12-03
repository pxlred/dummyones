package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q33 {
    public final p33 a;
    public final int[] b;

    public q33(p33 p33Var, int[] iArr) {
        if (iArr.length == 0) {
            w57.a();
            throw null;
        }
        this.a = p33Var;
        int length = iArr.length;
        int i = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.b = iArr;
            return;
        }
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.b = new int[]{0};
            return;
        }
        int i2 = length - i;
        int[] iArr2 = new int[i2];
        this.b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, i2);
    }

    public final q33 a(q33 q33Var) {
        p33 p33Var = q33Var.a;
        p33 p33Var2 = this.a;
        if (!p33Var2.equals(p33Var)) {
            qi0.n("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (e()) {
            return q33Var;
        }
        if (q33Var.e()) {
            return this;
        }
        int[] iArr = q33Var.b;
        int[] iArr2 = this.b;
        if (iArr2.length > iArr.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = iArr2[i - length] ^ iArr[i];
        }
        return new q33(p33Var2, iArr3);
    }

    public final int b(int i) {
        if (i == 0) {
            return c(0);
        }
        int[] iArr = this.b;
        if (i != 1) {
            int iC = iArr[0];
            int length = iArr.length;
            for (int i2 = 1; i2 < length; i2++) {
                iC = this.a.c(i, iC) ^ iArr[i2];
            }
            return iC;
        }
        int i3 = 0;
        for (int i4 : iArr) {
            p33 p33Var = p33.h;
            i3 ^= i4;
        }
        return i3;
    }

    public final int c(int i) {
        return this.b[(r1.length - 1) - i];
    }

    public final int d() {
        return this.b.length - 1;
    }

    public final boolean e() {
        return this.b[0] == 0;
    }

    public final q33 f(int i) {
        p33 p33Var = this.a;
        if (i == 0) {
            return p33Var.c;
        }
        if (i == 1) {
            return this;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = p33Var.c(iArr[i2], i);
        }
        return new q33(p33Var, iArr2);
    }

    public final q33 g(q33 q33Var) {
        p33 p33Var = q33Var.a;
        p33 p33Var2 = this.a;
        if (!p33Var2.equals(p33Var)) {
            qi0.n("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (e() || q33Var.e()) {
            return p33Var2.c;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = q33Var.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = iArr3[i4] ^ p33Var2.c(i2, iArr2[i3]);
            }
        }
        return new q33(p33Var2, iArr3);
    }

    public final q33 h(int i, int i2) {
        if (i < 0) {
            w57.a();
            return null;
        }
        p33 p33Var = this.a;
        if (i2 == 0) {
            return p33Var.c;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = p33Var.c(iArr[i3], i2);
        }
        return new q33(p33Var, iArr2);
    }

    public final String toString() {
        if (e()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(d() * 8);
        for (int iD = d(); iD >= 0; iD--) {
            int iC = c(iD);
            if (iC != 0) {
                if (iC < 0) {
                    if (iD == d()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    iC = -iC;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iD == 0 || iC != 1) {
                    p33 p33Var = this.a;
                    if (iC == 0) {
                        p33Var.getClass();
                        w57.a();
                        return null;
                    }
                    int i = p33Var.b[iC];
                    if (i == 0) {
                        sb.append('1');
                    } else if (i == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(i);
                    }
                }
                if (iD != 0) {
                    if (iD == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iD);
                    }
                }
            }
        }
        return sb.toString();
    }
}
