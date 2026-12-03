package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class me8 implements Cloneable {
    public /* synthetic */ int[] X;
    public /* synthetic */ Object[] Y;
    public /* synthetic */ int Z;

    public me8() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.X = new int[i4];
        this.Y = new Object[i4];
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final me8 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        me8 me8Var = (me8) objClone;
        me8Var.X = (int[]) this.X.clone();
        me8Var.Y = (Object[]) this.Y.clone();
        return me8Var;
    }

    public final void b(int i, Object obj) {
        int iX = l80.x(this.Z, i, this.X);
        if (iX >= 0) {
            this.Y[iX] = obj;
            return;
        }
        int i2 = ~iX;
        int i3 = this.Z;
        if (i2 < i3) {
            Object[] objArr = this.Y;
            if (objArr[i2] == st3.q) {
                this.X[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.X.length) {
            int i4 = (i3 + 1) * 4;
            int i5 = 4;
            while (true) {
                if (i5 >= 32) {
                    break;
                }
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
                i5++;
            }
            int i7 = i4 / 4;
            this.X = Arrays.copyOf(this.X, i7);
            this.Y = Arrays.copyOf(this.Y, i7);
        }
        int i8 = this.Z;
        if (i8 - i2 != 0) {
            int[] iArr = this.X;
            int i9 = i2 + 1;
            rt.x0(i9, i2, i8, iArr, iArr);
            Object[] objArr2 = this.Y;
            rt.y0(i9, i2, this.Z, objArr2, objArr2);
        }
        this.X[i2] = i;
        this.Y[i2] = obj;
        this.Z++;
    }

    public final Object c(int i) {
        Object[] objArr = this.Y;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        int i = this.Z;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.Z;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.X[i3]);
            sb.append('=');
            Object objC = c(i3);
            if (objC != this) {
                sb.append(objC);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
