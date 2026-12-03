package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h44 extends t1 {
    public final w24 f;
    public final int g;
    public int h;

    public h44(u24 u24Var, w24 w24Var) {
        super(u24Var, null);
        this.f = w24Var;
        this.g = w24Var.X.size();
        this.h = -1;
    }

    @Override // defpackage.t1
    public final h34 F(String str) throws NumberFormatException {
        str.getClass();
        return (h34) this.f.X.get(Integer.parseInt(str));
    }

    @Override // defpackage.t1
    public final String R(tx7 tx7Var, int i) {
        tx7Var.getClass();
        return String.valueOf(i);
    }

    @Override // defpackage.t1
    public final h34 T() {
        return this.f;
    }

    @Override // defpackage.rf1
    public final int f(tx7 tx7Var) {
        tx7Var.getClass();
        int i = this.h;
        if (i >= this.g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.h = i2;
        return i2;
    }
}
