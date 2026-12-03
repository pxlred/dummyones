package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class he0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final i86 f;
    public final i86 g;
    public int h;
    public int i;

    public he0(i86 i86Var, i86 i86Var2, boolean z) throws m86 {
        this.g = i86Var;
        this.f = i86Var2;
        this.e = z;
        i86Var2.N(12);
        this.a = i86Var2.E();
        i86Var.N(12);
        this.i = i86Var.E();
        d6.t("first_chunk must be 1", i86Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        i86 i86Var = this.f;
        this.d = z ? i86Var.G() : i86Var.C();
        if (this.b == this.h) {
            i86 i86Var2 = this.g;
            this.c = i86Var2.E();
            i86Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? i86Var2.E() - 1 : -1;
        }
        return true;
    }
}
