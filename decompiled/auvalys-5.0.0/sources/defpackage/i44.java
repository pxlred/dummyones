package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i44 extends g44 {
    public final x34 j;
    public final List k;
    public final int l;
    public int m;

    public i44(u24 u24Var, x34 x34Var) {
        super(u24Var, x34Var, (String) null, 12);
        this.j = x34Var;
        List listS1 = i81.s1(x34Var.X.keySet());
        this.k = listS1;
        this.l = listS1.size() * 2;
        this.m = -1;
    }

    @Override // defpackage.g44, defpackage.t1
    public final h34 F(String str) {
        str.getClass();
        return this.m % 2 == 0 ? i34.b(str) : (h34) q65.h0(str, this.j);
    }

    @Override // defpackage.g44, defpackage.t1
    public final String R(tx7 tx7Var, int i) {
        tx7Var.getClass();
        return (String) this.k.get(i / 2);
    }

    @Override // defpackage.g44, defpackage.t1
    public final h34 T() {
        return this.j;
    }

    @Override // defpackage.g44
    /* renamed from: Y */
    public final x34 T() {
        return this.j;
    }

    @Override // defpackage.g44, defpackage.rf1
    public final int f(tx7 tx7Var) {
        tx7Var.getClass();
        int i = this.m;
        if (i >= this.l - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.m = i2;
        return i2;
    }

    @Override // defpackage.g44, defpackage.t1, defpackage.rf1
    public final void m(tx7 tx7Var) {
        tx7Var.getClass();
    }
}
