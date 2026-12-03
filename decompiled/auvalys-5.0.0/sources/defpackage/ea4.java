package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ea4 {
    public qi1 b;
    public int c;
    public int d;
    public int f;
    public int g;
    public final /* synthetic */ ga4 h;
    public ca4[] a = s38.t;
    public int e = 1;

    public ea4(ga4 ga4Var) {
        this.h = ga4Var;
    }

    public static void b(ea4 ea4Var, oa4 oa4Var, im1 im1Var, t63 t63Var, int i, int i2, boolean z) {
        ea4Var.h.getClass();
        long jG = oa4Var.g(0);
        ea4Var.a(oa4Var, im1Var, t63Var, i, i2, (int) (!z ? jG & 4294967295L : jG >> 32));
    }

    public final void a(oa4 oa4Var, im1 im1Var, t63 t63Var, int i, int i2, int i3) {
        ca4[] ca4VarArr;
        ca4[] ca4VarArr2 = this.a;
        int length = ca4VarArr2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                this.f = i;
                this.g = i2;
                break;
            } else {
                ca4 ca4Var = ca4VarArr2[i4];
                if (ca4Var != null && ca4Var.g) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        int size = oa4Var.e().size();
        int length2 = this.a.length;
        while (true) {
            ca4VarArr = this.a;
            if (size >= length2) {
                break;
            }
            ca4 ca4Var2 = ca4VarArr[size];
            if (ca4Var2 != null) {
                ca4Var2.c();
            }
            size++;
        }
        if (ca4VarArr.length != oa4Var.e().size()) {
            this.a = (ca4[]) Arrays.copyOf(this.a, oa4Var.e().size());
        }
        this.b = new qi1(oa4Var.d());
        this.c = i3;
        this.d = oa4Var.h();
        this.e = oa4Var.b();
        int size2 = oa4Var.e().size();
        for (int i5 = 0; i5 < size2; i5++) {
            Object objZ = ((ud6) oa4Var.e().get(i5)).Z();
            q94 q94Var = objZ instanceof q94 ? (q94) objZ : null;
            ca4[] ca4VarArr3 = this.a;
            if (q94Var == null) {
                ca4 ca4Var3 = ca4VarArr3[i5];
                if (ca4Var3 != null) {
                    ca4Var3.c();
                }
                this.a[i5] = null;
            } else {
                ca4 ca4Var4 = ca4VarArr3[i5];
                if (ca4Var4 == null) {
                    ca4Var4 = new ca4(im1Var, t63Var, new il1(this.h, (byte) 19));
                    this.a[i5] = ca4Var4;
                }
                ca4Var4.d = q94Var.s0;
                ca4Var4.e = q94Var.t0;
                ca4Var4.f = q94Var.u0;
            }
        }
    }
}
