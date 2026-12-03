package defpackage;

import android.database.SQLException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mo6 implements md9, n67 {
    public final zh0 a;
    public final vh1 b;
    public final boolean c;
    public final et d;
    public volatile boolean e;

    public mo6(zh0 zh0Var, vh1 vh1Var, boolean z) {
        zh0Var.getClass();
        this.a = zh0Var;
        this.b = vh1Var;
        this.c = z;
        this.d = new et();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fo6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, h13 h13Var, fk1 fk1Var) {
        lo6 lo6Var;
        vh1 vh1Var;
        if (fk1Var instanceof lo6) {
            lo6Var = (lo6) fk1Var;
            int i = lo6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lo6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                lo6Var = new lo6(this, fk1Var);
            }
        }
        Object obj = lo6Var.k0;
        jm1 jm1Var = jm1.X;
        int i2 = lo6Var.m0;
        if (i2 == 0) {
            x32.R(obj);
            if (this.e) {
                w02.B0(21, "Connection is recycled");
                throw null;
            }
            zl1 zl1Var = lo6Var.Y;
            zl1Var.getClass();
            gh1 gh1Var = (gh1) zl1Var.k0(this.a);
            if (gh1Var == null || gh1Var.Y != this) {
                w02.B0(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            vh1Var = this.b;
            lo6Var.h0 = str;
            lo6Var.i0 = h13Var;
            lo6Var.j0 = vh1Var;
            lo6Var.m0 = 1;
            if (vh1Var.Y.d(lo6Var) == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vh1 vh1Var2 = lo6Var.j0;
            h13Var = lo6Var.i0;
            String str2 = lo6Var.h0;
            x32.R(obj);
            vh1Var = vh1Var2;
            str = str2;
        }
        try {
            go6 go6Var = new go6(this, this.b.z0(str));
            try {
                Object objB = h13Var.b(go6Var);
                r55.D(go6Var, null);
                return objB;
            } finally {
            }
        } finally {
            vh1Var.j(null);
        }
    }

    @Override // defpackage.md9
    public final Boolean b(ek1 ek1Var) {
        if (this.e) {
            w02.B0(21, "Connection is recycled");
            throw null;
        }
        zl1 zl1Var = ((fk1) ek1Var).Y;
        zl1Var.getClass();
        gh1 gh1Var = (gh1) zl1Var.k0(this.a);
        if (gh1Var != null && gh1Var.Y == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.X.i0());
        }
        w02.B0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // defpackage.n67
    public final pm7 c() {
        return this.b;
    }

    @Override // defpackage.md9
    public final Object d(ld9 ld9Var, v13 v13Var, vt8 vt8Var) {
        if (this.e) {
            w02.B0(21, "Connection is recycled");
            throw null;
        }
        zl1 zl1Var = vt8Var.Y;
        zl1Var.getClass();
        gh1 gh1Var = (gh1) zl1Var.k0(this.a);
        if (gh1Var != null && gh1Var.Y == this) {
            return g(ld9Var, v13Var, vt8Var);
        }
        w02.B0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ld9 ld9Var, fk1 fk1Var) {
        io6 io6Var;
        vh1 vh1Var;
        et etVar = this.d;
        if (fk1Var instanceof io6) {
            io6Var = (io6) fk1Var;
            int i = io6Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                io6Var.l0 = i - Integer.MIN_VALUE;
            } else {
                io6Var = new io6(this, fk1Var);
            }
        }
        Object obj = io6Var.j0;
        int i2 = io6Var.l0;
        vh1 vh1Var2 = this.b;
        if (i2 == 0) {
            x32.R(obj);
            io6Var.h0 = ld9Var;
            io6Var.i0 = vh1Var2;
            io6Var.l0 = 1;
            Object objD = vh1Var2.Y.d(io6Var);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
            vh1Var = vh1Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vh1 vh1Var3 = io6Var.i0;
            ld9 ld9Var2 = io6Var.h0;
            x32.R(obj);
            vh1Var = vh1Var3;
            ld9Var = ld9Var2;
        }
        try {
            int i3 = etVar.Z;
            if (etVar.isEmpty()) {
                int iOrdinal = ld9Var.ordinal();
                if (iOrdinal == 0) {
                    w02.Q(vh1Var2, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    w02.Q(vh1Var2, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new id1();
                    }
                    w02.Q(vh1Var2, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                w02.Q(vh1Var2, "SAVEPOINT '" + i3 + '\'');
            }
            etVar.addLast(new ho6(i3));
            dj9 dj9Var = dj9.a;
            vh1Var.j(null);
            return dj9Var;
        } catch (Throwable th) {
            vh1Var.j(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(boolean z, fk1 fk1Var) {
        jo6 jo6Var;
        vh1 vh1Var;
        et etVar = this.d;
        if (fk1Var instanceof jo6) {
            jo6Var = (jo6) fk1Var;
            int i = jo6Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jo6Var.l0 = i - Integer.MIN_VALUE;
            } else {
                jo6Var = new jo6(this, fk1Var);
            }
        }
        Object obj = jo6Var.j0;
        int i2 = jo6Var.l0;
        vh1 vh1Var2 = this.b;
        if (i2 == 0) {
            x32.R(obj);
            jo6Var.i0 = vh1Var2;
            jo6Var.h0 = z;
            jo6Var.l0 = 1;
            Object objD = vh1Var2.Y.d(jo6Var);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
            vh1Var = vh1Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = jo6Var.h0;
            vh1Var = jo6Var.i0;
            x32.R(obj);
        }
        try {
            if (etVar.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            ho6 ho6Var = (ho6) n81.y0(etVar);
            if (z) {
                ho6Var.getClass();
                if (etVar.isEmpty()) {
                    w02.Q(vh1Var2, "END TRANSACTION");
                } else {
                    w02.Q(vh1Var2, "RELEASE SAVEPOINT '" + ho6Var.a + '\'');
                }
            } else if (etVar.isEmpty()) {
                w02.Q(vh1Var2, "ROLLBACK TRANSACTION");
            } else {
                w02.Q(vh1Var2, "ROLLBACK TRANSACTION TO SAVEPOINT '" + ho6Var.a + '\'');
            }
            dj9 dj9Var = dj9.a;
            vh1Var.j(null);
            return dj9Var;
        } catch (Throwable th) {
            vh1Var.j(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ld9 ld9Var, v13 v13Var, fk1 fk1Var) throws Throwable {
        ko6 ko6Var;
        SQLException e;
        Throwable th;
        if (fk1Var instanceof ko6) {
            ko6Var = (ko6) fk1Var;
            int i = ko6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ko6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                ko6Var = new ko6(this, fk1Var);
            }
        }
        Object objL = ko6Var.k0;
        int i2 = ko6Var.m0;
        boolean z = true;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objL);
                if (ld9Var == null) {
                    ld9Var = ld9.X;
                }
                ko6Var.h0 = v13Var;
                ko6Var.m0 = 1;
                if (e(ld9Var, ko6Var) != jm1Var) {
                }
            }
            if (i2 == 1) {
                v13Var = (v13) ko6Var.h0;
                x32.R(objL);
            } else {
                if (i2 == 2) {
                    z = ko6Var.j0;
                    x32.R(objL);
                    ko6Var.h0 = objL;
                    ko6Var.m0 = 3;
                    this = f(z, ko6Var);
                    return this != jm1Var ? jm1Var : objL;
                }
                if (i2 == 3 || i2 == 4) {
                    Object obj = ko6Var.h0;
                    x32.R(objL);
                    return obj;
                }
                if (i2 != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = ko6Var.i0;
                th = (Throwable) ko6Var.h0;
                try {
                    x32.R(objL);
                    throw th;
                } catch (SQLException e2) {
                    e = e2;
                    if (th != null) {
                    }
                }
            }
            o86 o86Var = new o86(this, (byte) 1);
            ko6Var.h0 = null;
            ko6Var.j0 = true;
            ko6Var.m0 = 2;
            objL = v13Var.l(o86Var, ko6Var);
            if (objL != jm1Var) {
                ko6Var.h0 = objL;
                ko6Var.m0 = 3;
                this = f(z, ko6Var);
                if (this != jm1Var) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                throw th;
            } catch (Throwable th3) {
                try {
                    ko6Var.h0 = th;
                    ko6Var.i0 = th3;
                    ko6Var.m0 = 5;
                    if (this.f(false, ko6Var) != jm1Var) {
                        throw th3;
                    }
                } catch (SQLException e3) {
                    e = e3;
                    th = th3;
                    if (th != null) {
                        throw e;
                    }
                    x32.e(th, e);
                    throw th;
                }
            }
        }
    }
}
