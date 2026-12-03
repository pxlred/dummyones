package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ep8 {
    public final as0 a;
    public final u24 b;
    public final v1a c;
    public final ep8[] d;
    public final ww6 e;
    public final c34 f;
    public boolean g;
    public String h;
    public String i;

    public ep8(as0 as0Var, u24 u24Var, v1a v1aVar, ep8[] ep8VarArr) {
        as0Var.getClass();
        this.a = as0Var;
        this.b = u24Var;
        this.c = v1aVar;
        this.d = ep8VarArr;
        this.e = u24Var.b;
        this.f = u24Var.a;
        int iOrdinal = v1aVar.ordinal();
        if (ep8VarArr != null) {
            ep8 ep8Var = ep8VarArr[iOrdinal];
            if (ep8Var == null && ep8Var == this) {
                return;
            }
            ep8VarArr[iOrdinal] = this;
        }
    }

    public final ep8 a(tx7 tx7Var) {
        ep8 ep8Var;
        tx7Var.getClass();
        u24 u24Var = this.b;
        v1a v1aVarW = sp8.w(u24Var, tx7Var);
        char c = v1aVarW.X;
        as0 as0Var = this.a;
        as0Var.m(c);
        as0Var.X = true;
        String str = this.h;
        if (str != null) {
            String strA = this.i;
            if (strA == null) {
                strA = tx7Var.a();
            }
            as0Var.h();
            as0Var.q(str);
            as0Var.m(':');
            v(strA);
            this.h = null;
            this.i = null;
        }
        if (this.c == v1aVarW) {
            return this;
        }
        ep8[] ep8VarArr = this.d;
        return (ep8VarArr == null || (ep8Var = ep8VarArr[v1aVarW.ordinal()]) == null) ? new ep8(as0Var, u24Var, v1aVarW, ep8VarArr) : ep8Var;
    }

    public final void b(boolean z) {
        if (this.g) {
            v(String.valueOf(z));
        } else {
            ((jd1) this.a.Y).B(String.valueOf(z));
        }
    }

    public final void c(tx7 tx7Var, int i, boolean z) {
        tx7Var.getClass();
        h(tx7Var, i);
        b(z);
    }

    public final void d(byte b) {
        if (this.g) {
            v(String.valueOf((int) b));
        } else {
            this.a.i(b);
        }
    }

    public final void e(char c) {
        v(String.valueOf(c));
    }

    public final void f(double d) {
        if (this.g) {
            v(String.valueOf(d));
        } else {
            ((jd1) this.a.Y).B(String.valueOf(d));
        }
        if (Math.abs(d) > Double.MAX_VALUE) {
            throw new m34(e32.D(Double.valueOf(d), null), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        }
    }

    public final void g(tx7 tx7Var, int i, double d) {
        tx7Var.getClass();
        h(tx7Var, i);
        f(d);
    }

    public final void h(tx7 tx7Var, int i) {
        tx7Var.getClass();
        int iOrdinal = this.c.ordinal();
        as0 as0Var = this.a;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!as0Var.X) {
                as0Var.m(',');
            }
            as0Var.h();
            return;
        }
        if (iOrdinal == 2) {
            if (as0Var.X) {
                this.g = true;
                as0Var.h();
                return;
            }
            if (i % 2 == 0) {
                as0Var.m(',');
                as0Var.h();
            } else {
                as0Var.m(':');
                as0Var.s();
                z = false;
            }
            this.g = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!as0Var.X) {
                as0Var.m(',');
            }
            as0Var.h();
            st3.z(this.b, tx7Var);
            v(tx7Var.g(i));
            as0Var.m(':');
            as0Var.s();
            return;
        }
        if (i == 0) {
            this.g = true;
        }
        if (i == 1) {
            as0Var.m(',');
            as0Var.s();
            this.g = false;
        }
    }

    public final void i(float f) {
        if (this.g) {
            v(String.valueOf(f));
        } else {
            ((jd1) this.a.Y).B(String.valueOf(f));
        }
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw new m34(e32.D(Float.valueOf(f), null), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        }
    }

    public final void j(tx7 tx7Var, int i, float f) {
        tx7Var.getClass();
        h(tx7Var, i);
        i(f);
    }

    public final ep8 k(tx7 tx7Var) {
        tx7Var.getClass();
        boolean zA = fp8.a(tx7Var);
        v1a v1aVar = this.c;
        u24 u24Var = this.b;
        as0 nf1Var = this.a;
        if (zA) {
            if (!(nf1Var instanceof of1)) {
                nf1Var = new of1((jd1) nf1Var.Y, this.g);
            }
            return new ep8(nf1Var, u24Var, v1aVar, null);
        }
        if (tx7Var.h() && tx7Var.equals(i34.a)) {
            if (!(nf1Var instanceof nf1)) {
                nf1Var = new nf1((jd1) nf1Var.Y, this.g);
            }
            return new ep8(nf1Var, u24Var, v1aVar, null);
        }
        if (this.h != null) {
            this.i = tx7Var.a();
        }
        return this;
    }

    public final ep8 l(pv6 pv6Var, int i) {
        h(pv6Var, i);
        return k(pv6Var.j(i));
    }

    public final void m(int i) {
        if (this.g) {
            v(String.valueOf(i));
        } else {
            this.a.n(i);
        }
    }

    public final void n(int i, int i2, tx7 tx7Var) {
        tx7Var.getClass();
        h(tx7Var, i);
        m(i2);
    }

    public final void o(long j) {
        if (this.g) {
            v(String.valueOf(j));
        } else {
            this.a.o(j);
        }
    }

    public final void p(tx7 tx7Var, int i, long j) {
        tx7Var.getClass();
        h(tx7Var, i);
        o(j);
    }

    public final void q() {
        as0 as0Var = this.a;
        as0Var.getClass();
        ((jd1) as0Var.Y).B("null");
    }

    public final void r(tx7 tx7Var, int i, w44 w44Var, Object obj) {
        tx7Var.getClass();
        w44Var.getClass();
        if (obj != null || this.f.d) {
            tx7Var.getClass();
            w44Var.getClass();
            h(tx7Var, i);
            if (w44Var.d().c()) {
                t(w44Var, obj);
            } else if (obj == null) {
                q();
            } else {
                t(w44Var, obj);
            }
        }
    }

    public final void s(tx7 tx7Var, int i, w44 w44Var, Object obj) {
        tx7Var.getClass();
        w44Var.getClass();
        h(tx7Var, i);
        t(w44Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(w44 w44Var, Object obj) {
        String strU;
        w44 w44VarU;
        w44Var.getClass();
        u24 u24Var = this.b;
        c34 c34Var = u24Var.a;
        boolean z = w44Var instanceof kr7;
        j21 j21Var = c34Var.i;
        if (z) {
            strU = j21Var != j21.X ? o32.u(u24Var, w44Var.d()) : null;
        } else {
            int iOrdinal = j21Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    v62 v62VarE = w44Var.d().e();
                    if (tt3.o0(v62VarE, cq8.i) || tt3.o0(v62VarE, cq8.l)) {
                    }
                } else if (iOrdinal != 2) {
                    k91.d();
                    return;
                }
            }
        }
        if (z) {
            kr7 kr7Var = (kr7) w44Var;
            if (obj == null) {
                ju1.o("Value for serializer ", kr7Var.d(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.");
                return;
            }
            w44VarU = t32.u(kr7Var, this, obj);
        } else {
            w44VarU = w44Var;
        }
        if (strU != null) {
            tx7 tx7VarD = w44VarU.d();
            tx7VarD.getClass();
            st3.z(u24Var, tx7VarD);
            if (oz.a0(tx7VarD).contains(strU)) {
                String strA = w44Var.d().a();
                String strA2 = w44VarU.d().a();
                throw new m34(u06.s(um2.o("Class '", strA2, "' cannot be serialized ", (c34Var.i == j21.Y && tt3.o0(strA, strA2)) ? "in ALL_JSON_OBJECTS class discriminator mode" : yf9.f('\'', "as base class '", strA), " because it has property name that conflicts with JSON class discriminator '"), strU, "'."), "You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.");
            }
            v62 v62VarE2 = w44VarU.d().e();
            v62VarE2.getClass();
            if (v62VarE2 instanceof xx7) {
                qi0.p("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                return;
            }
            if (v62VarE2 instanceof rv6) {
                qi0.p("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                return;
            } else if (v62VarE2 instanceof bo6) {
                qi0.p("Actual serializer for polymorphic cannot be polymorphic itself");
                return;
            } else {
                String strA3 = w44VarU.d().a();
                this.h = strU;
                this.i = strA3;
            }
        }
        w44VarU.b(this, obj);
    }

    public final void u(short s) {
        if (this.g) {
            v(String.valueOf((int) s));
        } else {
            this.a.p(s);
        }
    }

    public final void v(String str) {
        str.getClass();
        this.a.q(str);
    }

    public final void w(tx7 tx7Var, int i, String str) {
        tx7Var.getClass();
        str.getClass();
        h(tx7Var, i);
        v(str);
    }

    public final void x(tx7 tx7Var) {
        tx7Var.getClass();
        as0 as0Var = this.a;
        as0Var.getClass();
        as0Var.X = false;
        as0Var.m(this.c.Y);
    }

    public final boolean y(tx7 tx7Var) {
        tx7Var.getClass();
        return this.f.a;
    }
}
