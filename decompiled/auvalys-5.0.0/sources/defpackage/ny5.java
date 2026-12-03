package defpackage;

import java.io.EOFException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ny5 {
    public boolean a;
    public int b;
    public int c;
    public final Object d;
    public final Object e;

    public ny5(byte b) {
        switch (b) {
            case 1:
                this.d = new u48[2];
                this.e = new c17((byte) 1);
                this.a = false;
                this.b = 0;
                this.c = 0;
                for (int i = 0; i < 2; i++) {
                    ((u48[]) this.d)[i] = new u48();
                }
                break;
            default:
                this.d = new oy5();
                this.e = new i86(0, new byte[65025]);
                this.b = -1;
                break;
        }
    }

    public int a(int i) {
        int i2;
        int i3 = 0;
        this.c = 0;
        do {
            int i4 = this.c;
            int i5 = i + i4;
            oy5 oy5Var = (oy5) this.d;
            if (i5 >= oy5Var.c) {
                break;
            }
            int[] iArr = oy5Var.f;
            this.c = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public boolean b(en2 en2Var) {
        int i;
        oy5 oy5Var = (oy5) this.d;
        i86 i86Var = (i86) this.e;
        w02.L(en2Var != null);
        if (this.a) {
            this.a = false;
            i86Var.K(0);
        }
        while (!this.a) {
            int i2 = this.b;
            if (i2 < 0) {
                if (oy5Var.b(en2Var, -1L) && oy5Var.a(en2Var, true)) {
                    int iA = oy5Var.d;
                    if ((oy5Var.a & 1) == 1 && i86Var.c == 0) {
                        iA += a(0);
                        i = this.c;
                    } else {
                        i = 0;
                    }
                    try {
                        en2Var.w(iA);
                        this.b = i;
                        i2 = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(i2);
            int i3 = this.b + this.c;
            if (iA2 > 0) {
                i86Var.c(i86Var.c + iA2);
                try {
                    en2Var.readFully(i86Var.a, i86Var.c, iA2);
                    i86Var.M(i86Var.c + iA2);
                    this.a = oy5Var.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == oy5Var.c) {
                i3 = -1;
            }
            this.b = i3;
        }
        return true;
    }
}
