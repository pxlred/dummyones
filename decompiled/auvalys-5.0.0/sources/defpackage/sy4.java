package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sy4 implements Cloneable {
    public /* synthetic */ boolean X;
    public /* synthetic */ long[] Y;
    public /* synthetic */ Object[] Z;
    public /* synthetic */ int h0;

    public sy4(int i) {
        if (i == 0) {
            this.Y = l80.p;
            this.Z = l80.q;
            return;
        }
        int i2 = i * 8;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 8;
        this.Y = new long[i5];
        this.Z = new Object[i5];
    }

    public final Object a(long j) {
        Object obj;
        int iY = l80.y(this.Y, this.h0, j);
        if (iY < 0 || (obj = this.Z[iY]) == s55.m) {
            return null;
        }
        return obj;
    }

    public final long b(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.h0)) {
            qi0.n(u06.k(i, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.X) {
            long[] jArr = this.Y;
            Object[] objArr = this.Z;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != s55.m) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.X = false;
            this.h0 = i3;
        }
        return this.Y[i];
    }

    public final void c(long j, Object obj) {
        Object obj2 = s55.m;
        int iY = l80.y(this.Y, this.h0, j);
        if (iY >= 0) {
            this.Z[iY] = obj;
            return;
        }
        int i = ~iY;
        int i2 = this.h0;
        if (i < i2) {
            Object[] objArr = this.Z;
            if (objArr[i] == obj2) {
                this.Y[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.X) {
            long[] jArr = this.Y;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.Z;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.X = false;
                this.h0 = i3;
                i = ~l80.y(this.Y, i3, j);
            }
        }
        int i5 = this.h0;
        if (i5 >= this.Y.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            this.Y = Arrays.copyOf(this.Y, i9);
            this.Z = Arrays.copyOf(this.Z, i9);
        }
        int i10 = this.h0;
        if (i10 - i != 0) {
            long[] jArr2 = this.Y;
            int i11 = i + 1;
            rt.z0(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.Z;
            rt.y0(i11, i, this.h0, objArr3, objArr3);
        }
        this.Y[i] = j;
        this.Z[i] = obj;
        this.h0++;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        sy4 sy4Var = (sy4) objClone;
        sy4Var.Y = (long[]) this.Y.clone();
        sy4Var.Z = (Object[]) this.Z.clone();
        return sy4Var;
    }

    public final void d(long j) {
        int iY = l80.y(this.Y, this.h0, j);
        if (iY >= 0) {
            Object[] objArr = this.Z;
            Object obj = objArr[iY];
            Object obj2 = s55.m;
            if (obj != obj2) {
                objArr[iY] = obj2;
                this.X = true;
            }
        }
    }

    public final int e() {
        if (this.X) {
            int i = this.h0;
            long[] jArr = this.Y;
            Object[] objArr = this.Z;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != s55.m) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.X = false;
            this.h0 = i2;
        }
        return this.h0;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.h0)) {
            qi0.n(u06.k(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.X) {
            long[] jArr = this.Y;
            Object[] objArr = this.Z;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != s55.m) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.X = false;
            this.h0 = i3;
        }
        return this.Z[i];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.h0 * 28);
        sb.append('{');
        int i = this.h0;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(b(i2));
            sb.append('=');
            Object objF = f(i2);
            if (objF != sb) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ sy4() {
        this(10);
    }
}
