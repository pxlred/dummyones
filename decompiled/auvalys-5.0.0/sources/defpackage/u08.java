package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u08 {
    public final fk7 a;
    public final fk7 b;
    public final fk7 c;
    public final fk7 d;
    public final fk7 e;
    public final fk7 f;
    public final fk7 g;
    public final fk7 h;

    public u08(fk7 fk7Var, fk7 fk7Var2, fk7 fk7Var3, fk7 fk7Var4, fk7 fk7Var5) {
        fk7 fk7Var6 = q08.e;
        fk7 fk7Var7 = q08.g;
        fk7 fk7Var8 = q08.h;
        this.a = fk7Var;
        this.b = fk7Var2;
        this.c = fk7Var3;
        this.d = fk7Var4;
        this.e = fk7Var5;
        this.f = fk7Var6;
        this.g = fk7Var7;
        this.h = fk7Var8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u08)) {
            return false;
        }
        u08 u08Var = (u08) obj;
        return tt3.o0(this.a, u08Var.a) && tt3.o0(this.b, u08Var.b) && tt3.o0(this.c, u08Var.c) && tt3.o0(this.d, u08Var.d) && tt3.o0(this.e, u08Var.e) && tt3.o0(this.f, u08Var.f) && tt3.o0(this.g, u08Var.g) && tt3.o0(this.h, u08Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", largeIncreased=" + this.f + ", extraLarge=" + this.e + ", extralargeIncreased=" + this.g + ", extraExtraLarge=" + this.h + ")";
    }

    public u08() {
        this(q08.a, q08.b, q08.c, q08.d, q08.f);
    }
}
