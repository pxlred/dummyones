package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class i34 {
    public static final cq3 a = kz7.h(np8.a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    public static final c44 a(Number number) {
        return number == null ? u34.INSTANCE : new r34(number, false);
    }

    public static final c44 b(String str) {
        return str == null ? u34.INSTANCE : new r34(str, true);
    }

    public static final void c(h34 h34Var, String str) {
        throw new IllegalArgumentException("Element " + dd7.a(h34Var.getClass()) + " is not a " + str);
    }

    public static final Boolean d(c44 c44Var) {
        String strA = c44Var.a();
        String[] strArr = mp8.a;
        strA.getClass();
        if (strA.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (strA.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final Integer e(c44 c44Var) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(h(c44Var));
        } catch (f34 unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    public static final x34 f(h34 h34Var) {
        h34Var.getClass();
        x34 x34Var = h34Var instanceof x34 ? (x34) h34Var : null;
        if (x34Var != null) {
            return x34Var;
        }
        c(h34Var, "JsonObject");
        throw null;
    }

    public static final c44 g(h34 h34Var) {
        c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
        if (c44Var != null) {
            return c44Var;
        }
        c(h34Var, "JsonPrimitive");
        throw null;
    }

    public static final long h(c44 c44Var) {
        kp8 kp8VarA = lp8.a(u24.d, c44Var.a());
        String str = kp8VarA.k0;
        long j = kp8VarA.j();
        if (kp8VarA.g() == 10) {
            return j;
        }
        int i = kp8VarA.Y;
        int i2 = i > 0 ? i - 1 : i;
        s1.r(kp8VarA, u06.n("Expected input to contain a single valid number, but got '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' after it"), i2, null, 4);
        throw null;
    }
}
