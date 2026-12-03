package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h26 extends x32 {
    public int g;
    public int i;
    public int k;
    public i05[] f = new i05[16];
    public int[] h = new int[16];
    public Object[] j = new Object[16];

    public final void V() {
        this.g = 0;
        this.i = 0;
        Arrays.fill(this.j, 0, this.k, (Object) null);
        this.k = 0;
    }

    public final void W(ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        if (this.g != 0) {
            h21 h21Var = new h21(this);
            h26 h26Var = (h26) h21Var.i0;
            while (true) {
                i05 i05Var = h26Var.f[h21Var.Y];
                w23 w23VarB = i05Var.b(h21Var);
                ps psVar2 = psVar;
                r78 r78Var2 = r78Var;
                fe7 fe7Var2 = fe7Var;
                g26 g26Var2 = g26Var;
                try {
                    i05Var.a(h21Var, psVar2, r78Var2, fe7Var2, g26Var2);
                    int i = h21Var.Y;
                    int i2 = h26Var.g;
                    if (i < i2) {
                        i05 i05Var2 = h26Var.f[i];
                        h21Var.Z += i05Var2.b;
                        h21Var.h0 += i05Var2.c;
                        int i3 = i + 1;
                        h21Var.Y = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        psVar = psVar2;
                        r78Var = r78Var2;
                        fe7Var = fe7Var2;
                        g26Var = g26Var2;
                    } else {
                        break;
                    }
                } finally {
                }
            }
        }
        V();
    }

    public final boolean X() {
        return this.g == 0;
    }

    public final void Y(i05 i05Var) {
        int i = this.g;
        i05[] i05VarArr = this.f;
        if (i == i05VarArr.length) {
            i05[] i05VarArr2 = new i05[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(i05VarArr, 0, i05VarArr2, 0, i);
            this.f = i05VarArr2;
        }
        int i2 = this.i;
        int i3 = i05Var.b;
        int i4 = i05Var.c;
        int i5 = i2 + i3;
        int[] iArr = this.h;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            rt.x0(0, 0, length, iArr, iArr2);
            this.h = iArr2;
        }
        int i7 = this.k + i4;
        Object[] objArr = this.j;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.j = objArr2;
        }
        i05[] i05VarArr3 = this.f;
        int i9 = this.g;
        this.g = i9 + 1;
        i05VarArr3[i9] = i05Var;
        this.i += i05Var.b;
        this.k += i4;
    }
}
