package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class t89 {
    public static final /* synthetic */ long b = vt.a.objectFieldOffset(t89.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public bj2[] a;

    public final void a(bj2 bj2Var) {
        bj2Var.d((cj2) this);
        bj2[] bj2VarArr = this.a;
        if (bj2VarArr == null) {
            bj2VarArr = new bj2[4];
            this.a = bj2VarArr;
        } else if (b() >= bj2VarArr.length) {
            bj2VarArr = (bj2[]) Arrays.copyOf(bj2VarArr, b() * 2);
            this.a = bj2VarArr;
        }
        int iB = b();
        vt.a.putIntVolatile(this, b, iB + 1);
        bj2VarArr[iB] = bj2Var;
        bj2Var.Y = iB;
        d(iB);
    }

    public final int b() {
        return vt.a.getIntVolatile(this, b);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bj2 c(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        vt.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            e(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                bj2 bj2Var = objArr[i];
                bj2Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (bj2Var.compareTo(obj) < 0) {
                    e(i, i2);
                    d(i2);
                } else {
                    while (true) {
                        int i3 = i * 2;
                        int i4 = i3 + 1;
                        if (i4 >= b()) {
                            break;
                        }
                        Object[] objArr2 = this.a;
                        objArr2.getClass();
                        int i5 = i3 + 2;
                        if (i5 < b()) {
                            Comparable comparable = objArr2[i5];
                            comparable.getClass();
                            Object obj2 = objArr2[i4];
                            obj2.getClass();
                            if (comparable.compareTo(obj2) >= 0) {
                                i5 = i4;
                            }
                            Comparable comparable2 = objArr2[i];
                            comparable2.getClass();
                            Comparable comparable3 = objArr2[i5];
                            comparable3.getClass();
                            if (comparable2.compareTo(comparable3) <= 0) {
                                break;
                            }
                            e(i, i5);
                            i = i5;
                        }
                    }
                }
            }
        }
        bj2 bj2Var2 = objArr[b()];
        bj2Var2.getClass();
        bj2Var2.d(null);
        bj2Var2.Y = -1;
        objArr[b()] = null;
        return bj2Var2;
    }

    public final void d(int i) {
        while (i > 0) {
            bj2[] bj2VarArr = this.a;
            bj2VarArr.getClass();
            int i2 = (i - 1) / 2;
            bj2 bj2Var = bj2VarArr[i2];
            bj2Var.getClass();
            bj2 bj2Var2 = bj2VarArr[i];
            bj2Var2.getClass();
            if (bj2Var.compareTo(bj2Var2) <= 0) {
                return;
            }
            e(i, i2);
            i = i2;
        }
    }

    public final void e(int i, int i2) {
        bj2[] bj2VarArr = this.a;
        bj2VarArr.getClass();
        bj2 bj2Var = bj2VarArr[i2];
        bj2Var.getClass();
        bj2 bj2Var2 = bj2VarArr[i];
        bj2Var2.getClass();
        bj2VarArr[i] = bj2Var;
        bj2VarArr[i2] = bj2Var2;
        bj2Var.Y = i;
        bj2Var2.Y = i2;
    }
}
