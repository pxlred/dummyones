package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vm implements pj8 {
    public final im1 X;
    public um Y;
    public yi8 Z;
    public final e86 h0;

    public vm(Object obj, bh9 bh9Var, qo qoVar, Object obj2, String str, im1 im1Var) {
        this.X = im1Var;
        this.Y = new um(obj, bh9Var, obj2, str);
        if (obj2 != null && (qoVar instanceof li8)) {
            tt3.o0(((li8) qoVar).c, obj2);
        }
        this.h0 = n62.N(null);
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        Object value;
        pj8 pj8Var = (pj8) this.h0.getValue();
        return (pj8Var == null || (value = pj8Var.getValue()) == null) ? this.Y.e() : value;
    }
}
