package defpackage;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class t1 implements d34, pt1, rf1 {
    public final ArrayList a = new ArrayList();
    public boolean b;
    public final u24 c;
    public final String d;
    public final c34 e;

    public t1(u24 u24Var, String str) {
        this.c = u24Var;
        this.d = str;
        this.e = u24Var.a;
    }

    @Override // defpackage.rf1
    public final double A(tx7 tx7Var, int i) {
        tx7Var.getClass();
        return K(S(tx7Var, i));
    }

    @Override // defpackage.pt1
    public final short B() {
        return P(U());
    }

    @Override // defpackage.pt1
    public final float C() {
        return L(U());
    }

    @Override // defpackage.rf1
    public final long D(tx7 tx7Var, int i) {
        tx7Var.getClass();
        return O(S(tx7Var, i));
    }

    @Override // defpackage.pt1
    public final double E() {
        return K(U());
    }

    public abstract h34 F(String str);

    public final h34 G() {
        h34 h34VarF;
        String str = (String) i81.S0(this.a);
        return (str == null || (h34VarF = F(str)) == null) ? T() : h34VarF;
    }

    public final boolean H(Object obj) {
        String str = (String) obj;
        str.getClass();
        h34 h34VarF = F(str);
        if (!(h34VarF instanceof c44)) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of boolean", W(str), null, this.c.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
        }
        c44 c44Var = (c44) h34VarF;
        try {
            Boolean boolD = i34.d(c44Var);
            if (boolD != null) {
                return boolD.booleanValue();
            }
            X(c44Var, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(c44Var, "boolean", str);
            throw null;
        }
    }

    public final byte I(Object obj) {
        String str = (String) obj;
        str.getClass();
        h34 h34VarF = F(str);
        if (!(h34VarF instanceof c44)) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of byte", W(str), null, this.c.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
        }
        c44 c44Var = (c44) h34VarF;
        try {
            long jH = i34.h(c44Var);
            Byte bValueOf = (-128 > jH || jH > 127) ? null : Byte.valueOf((byte) jH);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            X(c44Var, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(c44Var, "byte", str);
            throw null;
        }
    }

    public final char J(Object obj) {
        String str = (String) obj;
        str.getClass();
        h34 h34VarF = F(str);
        if (!(h34VarF instanceof c44)) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of char", W(str), null, this.c.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
        }
        c44 c44Var = (c44) h34VarF;
        try {
            String strA = c44Var.a();
            strA.getClass();
            int length = strA.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strA.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            X(c44Var, "char", str);
            throw null;
        }
    }

    public final double K(Object obj) throws NumberFormatException {
        String str = (String) obj;
        str.getClass();
        h34 h34VarF = F(str);
        boolean z = h34VarF instanceof c44;
        u24 u24Var = this.c;
        if (!z) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of double", W(str), null, u24Var.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
        }
        c44 c44Var = (c44) h34VarF;
        try {
            cq3 cq3Var = i34.a;
            double d = Double.parseDouble(c44Var.a());
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            throw new f34(e32.m(-1, e32.D(Double.valueOf(d), str), null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", u24Var.a.j ? e32.C(G().toString(), -1).toString() : null));
        } catch (IllegalArgumentException unused) {
            X(c44Var, "double", str);
            throw null;
        }
    }

    public final float L(Object obj) throws NumberFormatException {
        String str = (String) obj;
        str.getClass();
        h34 h34VarF = F(str);
        boolean z = h34VarF instanceof c44;
        u24 u24Var = this.c;
        if (!z) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of float", W(str), null, u24Var.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
        }
        c44 c44Var = (c44) h34VarF;
        try {
            cq3 cq3Var = i34.a;
            float f = Float.parseFloat(c44Var.a());
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            throw new f34(e32.m(-1, e32.D(Float.valueOf(f), str), null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", u24Var.a.j ? e32.C(G().toString(), -1).toString() : null));
        } catch (IllegalArgumentException unused) {
            X(c44Var, "float", str);
            throw null;
        }
    }

    public final pt1 M(Object obj, tx7 tx7Var) {
        String str = (String) obj;
        str.getClass();
        tx7Var.getClass();
        if (!fp8.a(tx7Var)) {
            this.a.add(str);
            return this;
        }
        h34 h34VarF = F(str);
        String strA = tx7Var.a();
        boolean z = h34VarF instanceof c44;
        u24 u24Var = this.c;
        if (z) {
            return new e34(lp8.a(u24Var, ((c44) h34VarF).a()), u24Var);
        }
        throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of " + strA, W(str), null, u24Var.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
    }

    public final int N(Object obj) {
        String str = (String) obj;
        str.getClass();
        h34 h34VarF = F(str);
        if (!(h34VarF instanceof c44)) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of int", W(str), null, this.c.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
        }
        c44 c44Var = (c44) h34VarF;
        try {
            long jH = i34.h(c44Var);
            Integer numValueOf = (-2147483648L > jH || jH > 2147483647L) ? null : Integer.valueOf((int) jH);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            X(c44Var, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(c44Var, "int", str);
            throw null;
        }
    }

    public final long O(Object obj) {
        String str = (String) obj;
        str.getClass();
        h34 h34VarF = F(str);
        if (h34VarF instanceof c44) {
            c44 c44Var = (c44) h34VarF;
            try {
                return i34.h(c44Var);
            } catch (IllegalArgumentException unused) {
                this.X(c44Var, "long", str);
                throw null;
            }
        }
        throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of long", W(str), null, this.c.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
    }

    public final short P(Object obj) {
        String str = (String) obj;
        str.getClass();
        h34 h34VarF = F(str);
        if (!(h34VarF instanceof c44)) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of short", W(str), null, this.c.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
        }
        c44 c44Var = (c44) h34VarF;
        try {
            long jH = i34.h(c44Var);
            Short shValueOf = (-32768 > jH || jH > 32767) ? null : Short.valueOf((short) jH);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            X(c44Var, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(c44Var, "short", str);
            throw null;
        }
    }

    public final String Q(Object obj) {
        String str = (String) obj;
        str.getClass();
        h34 h34VarF = F(str);
        boolean z = h34VarF instanceof c44;
        u24 u24Var = this.c;
        if (!z) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of string", W(str), null, u24Var.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
        }
        c44 c44Var = (c44) h34VarF;
        if (!(c44Var instanceof r34)) {
            throw new f34(e32.m(-1, u06.n("Expected string value for a non-null key '", str, "', got null literal instead"), W(str), "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", u24Var.a.j ? e32.C(G().toString(), -1).toString() : null));
        }
        r34 r34Var = (r34) c44Var;
        if (r34Var.X || u24Var.a.c) {
            return r34Var.Y;
        }
        throw new f34(e32.m(-1, u06.n("String literal for value of key '", str, "' should be quoted"), W(str), "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", u24Var.a.j ? e32.C(G().toString(), -1).toString() : null));
    }

    public String R(tx7 tx7Var, int i) {
        tx7Var.getClass();
        return tx7Var.g(i);
    }

    public final String S(tx7 tx7Var, int i) {
        tx7Var.getClass();
        String strR = R(tx7Var, i);
        strR.getClass();
        return strR;
    }

    public abstract h34 T();

    public final Object U() {
        ArrayList arrayList = this.a;
        Object objRemove = arrayList.remove(arrayList.size() - 1);
        this.b = true;
        return objRemove;
    }

    public final String V() {
        ArrayList arrayList = this.a;
        return arrayList.isEmpty() ? "$" : i81.Q0(arrayList, ".", "$.", null, null, 60);
    }

    public final String W(String str) {
        str.getClass();
        return V() + '.' + str;
    }

    public final void X(c44 c44Var, String str, String str2) {
        throw new f34(e32.m(-1, "Failed to parse literal '" + c44Var + "' as " + (zp8.N(str, "i", false) ? "an " : "a ").concat(str) + " value", W(str2), null, this.c.a.j ? e32.C(G().toString(), -1).toString() : null));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    @Override // defpackage.pt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(w44 w44Var) {
        String strA;
        w44Var.getClass();
        if (!(w44Var instanceof kr7)) {
            return w44Var.a(this);
        }
        kr7 kr7Var = (kr7) w44Var;
        tx7 tx7VarD = kr7Var.d();
        u24 u24Var = this.c;
        String strU = o32.u(u24Var, tx7VarD);
        h34 h34VarG = G();
        String strA2 = kr7Var.d().a();
        if (!(h34VarG instanceof x34)) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(x34.class).c() + ", but had " + dd7.a(h34VarG.getClass()).c() + " as the serialized body of " + strA2, V(), null, u24Var.a.j ? e32.C(h34VarG.toString(), -1).toString() : null));
        }
        x34 x34Var = (x34) h34VarG;
        h34 h34Var = (h34) x34Var.get(strU);
        if (h34Var != null) {
            c44 c44VarG = i34.g(h34Var);
            strA = c44VarG instanceof u34 ? null : c44VarG.a();
        }
        try {
            return tm8.e(u24Var, strU, x34Var, t32.t((kr7) w44Var, this, strA));
        } catch (yx7 e) {
            String message = e.getMessage();
            message.getClass();
            throw new f34(e32.m(-1, message, null, null, u24Var.a.j ? e32.C(x34Var.toString(), -1).toString() : null));
        }
    }

    @Override // defpackage.rf1
    public final pt1 b(pv6 pv6Var, int i) {
        return M(S(pv6Var, i), pv6Var.j(i));
    }

    @Override // defpackage.pt1
    public final boolean c() {
        return H(U());
    }

    @Override // defpackage.pt1
    public final char d() {
        return J(U());
    }

    @Override // defpackage.rf1
    public final float e(tx7 tx7Var, int i) {
        tx7Var.getClass();
        return L(S(tx7Var, i));
    }

    @Override // defpackage.rf1
    public final char g(pv6 pv6Var, int i) {
        return J(S(pv6Var, i));
    }

    @Override // defpackage.d34
    public final h34 h() {
        return G();
    }

    @Override // defpackage.rf1
    public final byte i(pv6 pv6Var, int i) {
        return I(S(pv6Var, i));
    }

    @Override // defpackage.rf1
    public final String j(tx7 tx7Var, int i) {
        tx7Var.getClass();
        return Q(S(tx7Var, i));
    }

    @Override // defpackage.pt1
    public final int k() {
        return N(U());
    }

    @Override // defpackage.rf1
    public final short l(pv6 pv6Var, int i) {
        return P(S(pv6Var, i));
    }

    public void m(tx7 tx7Var) {
        tx7Var.getClass();
    }

    @Override // defpackage.rf1
    public final ww6 n() {
        return this.c.b;
    }

    @Override // defpackage.pt1
    public final pt1 o(tx7 tx7Var) {
        tx7Var.getClass();
        if (i81.S0(this.a) != null) {
            return M(U(), tx7Var);
        }
        return new d44(this.c, T(), this.d).o(tx7Var);
    }

    @Override // defpackage.rf1
    public final Object p(tx7 tx7Var, int i, w44 w44Var, Object obj) {
        tx7Var.getClass();
        w44Var.getClass();
        this.a.add(S(tx7Var, i));
        w44Var.getClass();
        Object objA = a(w44Var);
        if (!this.b) {
            U();
        }
        this.b = false;
        return objA;
    }

    @Override // defpackage.rf1
    public final int q(tx7 tx7Var, int i) {
        tx7Var.getClass();
        return N(S(tx7Var, i));
    }

    @Override // defpackage.pt1
    public final String r() {
        return Q(U());
    }

    @Override // defpackage.pt1
    public rf1 s(tx7 tx7Var) {
        tx7Var.getClass();
        h34 h34VarG = G();
        v62 v62VarE = tx7Var.e();
        boolean zO0 = tt3.o0(v62VarE, cq8.j);
        u24 u24Var = this.c;
        if (zO0 || (v62VarE instanceof bo6)) {
            String strA = tx7Var.a();
            if (h34VarG instanceof w24) {
                return new h44(u24Var, (w24) h34VarG);
            }
            throw new f34(e32.m(-1, "Expected " + dd7.a(w24.class).c() + ", but had " + dd7.a(h34VarG.getClass()).c() + " as the serialized body of " + strA, V(), null, u24Var.a.j ? e32.C(h34VarG.toString(), -1).toString() : null));
        }
        if (!tt3.o0(v62VarE, cq8.k)) {
            String strA2 = tx7Var.a();
            if (h34VarG instanceof x34) {
                return new g44(u24Var, (x34) h34VarG, this.d, 8);
            }
            throw new f34(e32.m(-1, "Expected " + dd7.a(x34.class).c() + ", but had " + dd7.a(h34VarG.getClass()).c() + " as the serialized body of " + strA2, V(), null, u24Var.a.j ? e32.C(h34VarG.toString(), -1).toString() : null));
        }
        tx7 tx7VarI = sp8.i(tx7Var.j(0), u24Var.b);
        v62 v62VarE2 = tx7VarI.e();
        if (!(v62VarE2 instanceof rv6) && !tt3.o0(v62VarE2, xx7.i)) {
            throw e32.a(tx7VarI);
        }
        String strA3 = tx7Var.a();
        if (h34VarG instanceof x34) {
            return new i44(u24Var, (x34) h34VarG);
        }
        throw new f34(e32.m(-1, "Expected " + dd7.a(x34.class).c() + ", but had " + dd7.a(h34VarG.getClass()).c() + " as the serialized body of " + strA3, V(), null, u24Var.a.j ? e32.C(h34VarG.toString(), -1).toString() : null));
    }

    @Override // defpackage.pt1
    public final int t(tx7 tx7Var) {
        tx7Var.getClass();
        String str = (String) U();
        str.getClass();
        h34 h34VarF = F(str);
        String strA = tx7Var.a();
        boolean z = h34VarF instanceof c44;
        u24 u24Var = this.c;
        if (z) {
            return st3.s(tx7Var, u24Var, ((c44) h34VarF).a(), "");
        }
        throw new f34(e32.m(-1, "Expected " + dd7.a(c44.class).c() + ", but had " + dd7.a(h34VarF.getClass()).c() + " as the serialized body of " + strA, W(str), null, u24Var.a.j ? e32.C(h34VarF.toString(), -1).toString() : null));
    }

    @Override // defpackage.pt1
    public final long u() {
        return O(U());
    }

    @Override // defpackage.pt1
    public boolean v() {
        return !(G() instanceof u34);
    }

    @Override // defpackage.rf1
    public final Object w(tx7 tx7Var, int i, w44 w44Var, Object obj) {
        tx7Var.getClass();
        w44Var.getClass();
        this.a.add(S(tx7Var, i));
        Object objA = (w44Var.d().c() || v()) ? a(w44Var) : null;
        if (!this.b) {
            U();
        }
        this.b = false;
        return objA;
    }

    @Override // defpackage.d34
    public final u24 x() {
        return this.c;
    }

    @Override // defpackage.rf1
    public final boolean y(tx7 tx7Var, int i) {
        tx7Var.getClass();
        return H(S(tx7Var, i));
    }

    @Override // defpackage.pt1
    public final byte z() {
        return I(U());
    }
}
