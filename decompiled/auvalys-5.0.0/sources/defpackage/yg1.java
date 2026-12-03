package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yg1 extends hg0 {
    public final xf0 w0;

    public yg1(int i, xf0 xf0Var, h13 h13Var) {
        super(i, h13Var);
        this.w0 = xf0Var;
        if (xf0Var == xf0.X) {
            ju1.o("This implementation does not support suspension for senders, use ", dd7.a(hg0.class).c(), " instead");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        qi0.m(u06.l("Buffered channel capacity must be at least 1, but ", i, " was specified"));
        throw null;
    }

    @Override // defpackage.hg0
    public final boolean B() {
        return this.w0 == xf0.Y;
    }

    public final Object Q(Object obj, boolean z) {
        h13 h13Var;
        id1 id1VarO;
        xf0 xf0Var = this.w0;
        xf0 xf0Var2 = xf0.Z;
        dj9 dj9Var = dj9.a;
        jw9 jw9Var = null;
        if (xf0Var == xf0Var2) {
            Object objB = super.b(obj);
            if (!(objB instanceof hw0) || (objB instanceof gw0)) {
                return objB;
            }
            if (z && (h13Var = this.Y) != null && (id1VarO = s22.o(h13Var, obj, null)) != null) {
                throw id1VarO;
            }
        } else {
            Object obj2 = obj;
            Object obj3 = jg0.d;
            jw0 jw0Var = (jw0) hg0.l0.get(this);
            while (true) {
                long andIncrement = hg0.h0.getAndIncrement(this);
                long j = 1152921504606846975L & andIncrement;
                boolean zY = y(andIncrement, false);
                int i = jg0.b;
                long j2 = i;
                long j3 = j / j2;
                jw9 jw9Var2 = jw9Var;
                int i2 = (int) (j % j2);
                if (jw0Var.h0 != j3) {
                    jw0 jw0VarL = l(j3, jw0Var);
                    if (jw0VarL != null) {
                        jw0Var = jw0VarL;
                    } else {
                        if (zY) {
                            return new gw0(u());
                        }
                        jw9Var = jw9Var2;
                    }
                }
                int iN = N(jw0Var, i2, obj2, j, obj3, zY);
                if (iN == 0) {
                    jw0Var.a();
                    return dj9Var;
                }
                if (iN == 1) {
                    break;
                }
                if (iN != 2) {
                    if (iN == 3) {
                        qi0.p("unexpected");
                        return jw9Var2;
                    }
                    if (iN == 4) {
                        if (j < t()) {
                            jw0Var.a();
                        }
                        return new gw0(u());
                    }
                    if (iN == 5) {
                        jw0Var.a();
                    }
                    obj2 = obj;
                    jw9Var = jw9Var2;
                } else {
                    if (zY) {
                        jw0Var.i();
                        return new gw0(u());
                    }
                    jw9 jw9Var3 = obj3 instanceof jw9 ? (jw9) obj3 : jw9Var2;
                    if (jw9Var3 != null) {
                        jw9Var3.a(jw0Var, i2 + i);
                    }
                    g((jw0Var.h0 * j2) + i2);
                }
            }
        }
        return dj9Var;
    }

    @Override // defpackage.hg0, defpackage.ex7
    public final Object a(ek1 ek1Var, Object obj) throws Throwable {
        id1 id1VarO;
        if (!(Q(obj, true) instanceof gw0)) {
            return dj9.a;
        }
        h13 h13Var = this.Y;
        if (h13Var == null || (id1VarO = s22.o(h13Var, obj, null)) == null) {
            throw u();
        }
        x32.e(id1VarO, u());
        throw id1VarO;
    }

    @Override // defpackage.hg0, defpackage.ex7
    public final Object b(Object obj) {
        return Q(obj, false);
    }
}
