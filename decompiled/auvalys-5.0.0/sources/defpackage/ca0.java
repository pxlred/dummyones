package defpackage;

import defpackage.fa0;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
abstract class ca0<N extends fa0> extends pl5 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ca0)) {
            return false;
        }
        ca0 ca0Var = (ca0) obj;
        return di9.a(h(), ca0Var.h()) && di9.a(l(), ca0Var.l()) && tt3.o0(k(), ca0Var.k()) && tt3.o0(m(), ca0Var.m()) && d72.b(i(), ca0Var.i()) && d72.b(o(), ca0Var.o()) && d72.b(n(), ca0Var.n());
    }

    public abstract long h();

    public int hashCode() {
        return Float.hashCode(n()) + yf9.b(o(), yf9.b(i(), (m().hashCode() + ((k().hashCode() + wl1.c(l(), Long.hashCode(h()) * 31, 31)) * 31)) * 31, 31), 31);
    }

    public abstract float i();

    public abstract bq8 k();

    public abstract long l();

    public abstract bq8 m();

    public abstract float n();

    public abstract float o();

    public final void p(fa0 fa0Var) {
        long jH = h();
        if (!di9.a(fa0Var.u0, jH)) {
            fa0Var.u0 = jH;
            fa0Var.u1();
        }
        long jL = l();
        if (!di9.a(fa0Var.v0, jL)) {
            fa0Var.v0 = jL;
            fa0Var.u1();
        }
        bq8 bq8VarK = k();
        if (!tt3.o0(fa0Var.w0, bq8VarK)) {
            fa0Var.w0 = bq8VarK;
            fa0Var.v1();
        }
        bq8 bq8VarM = m();
        if (!tt3.o0(fa0Var.x0, bq8VarM)) {
            fa0Var.x0 = bq8VarM;
            fa0Var.v1();
        }
        float fI = i();
        if (!d72.b(fa0Var.y0, fI)) {
            fa0Var.y0 = fI;
            fa0Var.v1();
        }
        float fO = o();
        if (!d72.b(fa0Var.z0, fO)) {
            fa0Var.z0 = fO;
            fa0Var.x1();
            fa0Var.v1();
        }
        float fN = n();
        if (d72.b(fa0Var.A0, fN)) {
            return;
        }
        fa0Var.A0 = fN;
        fa0Var.x1();
        fa0Var.v1();
    }
}
