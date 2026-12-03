package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class li8 implements hq2 {
    public final float a;
    public final float b;
    public final Object c;

    public li8(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // defpackage.qo
    public final uo9 a(bh9 bh9Var) {
        Object obj = this.c;
        return new tc7(this.a, this.b, obj == null ? null : (wo) bh9Var.a.b(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof li8) {
            li8 li8Var = (li8) obj;
            if (li8Var.a == this.a && li8Var.b == this.b && tt3.o0(li8Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + yf9.b(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ li8(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
