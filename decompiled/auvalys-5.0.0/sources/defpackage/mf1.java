package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mf1 {
    public final b33 a;
    public ov0 b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final hs3 d = new hs3();
    public boolean e = true;
    public final ArrayList h = new ArrayList();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public mf1(b33 b33Var, ov0 ov0Var) {
        this.a = b33Var;
        this.b = ov0Var;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.h;
        if (n62.M(arrayList)) {
            n62.Q(arrayList);
        } else {
            this.g++;
        }
    }

    public final void b() {
        int i = this.g;
        if (i > 0) {
            h26 h26Var = this.b.w;
            h26Var.Y(e26.d);
            h26Var.h[h26Var.i - h26Var.f[h26Var.g - 1].b] = i;
            this.g = 0;
        }
        ArrayList arrayList = this.h;
        if (n62.M(arrayList)) {
            ov0 ov0Var = this.b;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i2 = 0; i2 < size; i2++) {
                objArr[i2] = arrayList.get(i2);
            }
            ov0Var.getClass();
            if (size != 0) {
                h26 h26Var2 = ov0Var.w;
                h26Var2.Y(h16.d);
                t32.K(h26Var2, 0, objArr);
            }
            arrayList.clear();
        }
    }

    public final void c() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                b();
                h26 h26Var = this.b.w;
                h26Var.Y(w16.d);
                int i3 = h26Var.i - h26Var.f[h26Var.g - 1].b;
                int[] iArr = h26Var.h;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.i = -1;
            } else {
                int i4 = this.k;
                int i5 = this.j;
                b();
                h26 h26Var2 = this.b.w;
                h26Var2.Y(s16.d);
                int i6 = h26Var2.i - h26Var2.f[h26Var2.g - 1].b;
                int[] iArr2 = h26Var2.h;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        n78 n78Var = this.a.H;
        int i = z ? n78Var.i : n78Var.g;
        int i2 = i - this.f;
        if (i2 < 0) {
            pf1.a("Tried to seek backward");
        }
        if (i2 > 0) {
            h26 h26Var = this.b.w;
            h26Var.Y(a16.d);
            h26Var.h[h26Var.i - h26Var.f[h26Var.g - 1].b] = i2;
            this.f = i;
        }
    }

    public final void e(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                pf1.a("Invalid remove index " + i);
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            c();
            this.i = i;
            this.l = i2;
        }
    }
}
