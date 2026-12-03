package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s34 implements w44 {
    public static final s34 a = new s34();
    public static final tv6 b;

    static {
        rv6 rv6Var = rv6.q;
        if (rp8.e0("kotlinx.serialization.json.JsonLiteral")) {
            qi0.n("Blank serial names are prohibited");
            return;
        }
        Object it = ((c65) uv6.a.values()).iterator();
        while (((z55) it).hasNext()) {
            w44 w44Var = (w44) ((x55) it).next();
            if ("kotlinx.serialization.json.JsonLiteral".equals(w44Var.d().a())) {
                qi0.n(tp8.A("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists " + dd7.a(w44Var.getClass()).c() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
                return;
            }
        }
        b = new tv6("kotlinx.serialization.json.JsonLiteral", rv6Var);
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        d34 d34VarE = w22.e(pt1Var);
        h34 h34VarH = d34VarE.h();
        if (h34VarH instanceof r34) {
            return (r34) h34VarH;
        }
        throw new f34(e32.m(-1, "Unexpected JSON element, expected JsonLiteral, had " + dd7.a(h34VarH.getClass()), null, null, d34VarE.x().a.j ? e32.C(h34VarH.toString(), -1).toString() : null));
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        r34 r34Var = (r34) obj;
        r34Var.getClass();
        String str = r34Var.Y;
        w22.f(ep8Var);
        if (r34Var.X) {
            ep8Var.v(str);
            return;
        }
        Long lQ = zp8.Q(str);
        if (lQ != null) {
            ep8Var.o(lQ.longValue());
            return;
        }
        di9 di9VarN = or8.n(str);
        if (di9VarN != null) {
            ep8Var.k(hi9.b).o(di9VarN.X);
            return;
        }
        Double D = yp8.D(str);
        if (D != null) {
            ep8Var.f(D.doubleValue());
            return;
        }
        Boolean boolB0 = rp8.B0(str);
        if (boolB0 != null) {
            ep8Var.b(boolB0.booleanValue());
        } else {
            ep8Var.v(str);
        }
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return b;
    }
}
