package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class u24 {
    public static final t24 d = new t24(new c34(false, false, false, true, "    ", false, "type", true, j21.Z, true), y76.v);
    public final c34 a;
    public final ww6 b;
    public final k12 c = new k12((byte) 0);

    public u24(c34 c34Var, ww6 ww6Var) {
        this.a = c34Var;
        this.b = ww6Var;
    }

    public final Object a(w44 w44Var, h34 h34Var) {
        pt1 d44Var;
        w44Var.getClass();
        h34Var.getClass();
        if (h34Var instanceof x34) {
            d44Var = new g44(this, (x34) h34Var, (String) null, 12);
        } else if (h34Var instanceof w24) {
            d44Var = new h44(this, (w24) h34Var);
        } else {
            if (!(h34Var instanceof r34) && !h34Var.equals(u34.INSTANCE)) {
                k91.d();
                return null;
            }
            d44Var = new d44(this, (c44) h34Var, null);
        }
        return d44Var.a(w44Var);
    }

    public final Object b(w44 w44Var, String str) {
        w44Var.getClass();
        str.getClass();
        kp8 kp8VarA = lp8.a(this, str);
        Object objA = new dp8(this, v1a.Z, kp8VarA, w44Var.d(), null).a(w44Var);
        kp8VarA.p();
        return objA;
    }

    public final String c(w44 w44Var, Object obj) {
        char[] cArr;
        w44Var.getClass();
        jd1 jd1Var = new jd1((byte) 2, false);
        nw0 nw0Var = nw0.c;
        synchronized (nw0Var) {
            et etVar = nw0Var.a;
            cArr = null;
            char[] cArr2 = (char[]) (etVar.isEmpty() ? null : etVar.removeLast());
            if (cArr2 != null) {
                nw0Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        jd1Var.Z = cArr;
        try {
            new ep8(new as0(jd1Var), this, v1a.Z, new ep8[v1a.l0.a()]).t(w44Var, obj);
            return jd1Var.toString();
        } finally {
            jd1Var.t();
        }
    }

    public final h34 d(String str) {
        str.getClass();
        return (h34) b(k34.a, str);
    }
}
