package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zf0 implements jw9 {
    public Object X = jg0.p;
    public dt0 Y;
    public final /* synthetic */ hg0 Z;

    public zf0(hg0 hg0Var) {
        this.Z = hg0Var;
    }

    @Override // defpackage.jw9
    public final void a(qt7 qt7Var, int i) {
        dt0 dt0Var = this.Y;
        if (dt0Var != null) {
            dt0Var.a(qt7Var, i);
        }
    }

    public final Object b(fk1 fk1Var) {
        jw0 jw0VarI;
        Boolean bool;
        Object obj = this.X;
        boolean z = true;
        if (obj == jg0.p || obj == jg0.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = hg0.m0;
            hg0 hg0Var = this.Z;
            jw0 jw0Var = (jw0) atomicReferenceFieldUpdater.get(hg0Var);
            while (true) {
                if (hg0Var.z()) {
                    this.X = jg0.l;
                    Throwable thQ = hg0Var.q();
                    if (thQ != null) {
                        int i = si8.a;
                        throw thQ;
                    }
                    z = false;
                } else {
                    long andIncrement = hg0.i0.getAndIncrement(hg0Var);
                    long j = jg0.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (jw0Var.h0 != j2) {
                        jw0VarI = hg0Var.i(j2, jw0Var);
                        if (jw0VarI == null) {
                            continue;
                        }
                    } else {
                        jw0VarI = jw0Var;
                    }
                    Object objM = hg0Var.M(jw0VarI, i2, andIncrement, null);
                    ln0 ln0Var = jg0.m;
                    w wVar = null;
                    if (objM == ln0Var) {
                        qi0.p("unreachable");
                        return null;
                    }
                    ln0 ln0Var2 = jg0.o;
                    if (objM == ln0Var2) {
                        if (andIncrement < hg0Var.v()) {
                            jw0VarI.a();
                        }
                        jw0Var = jw0VarI;
                    } else {
                        if (objM == jg0.n) {
                            hg0 hg0Var2 = this.Z;
                            dt0 dt0VarH = rw.H(a52.N(fk1Var));
                            try {
                                this.Y = dt0VarH;
                                Object objM2 = hg0Var2.M(jw0VarI, i2, andIncrement, this);
                                h13 h13Var = hg0Var2.Y;
                                if (objM2 == ln0Var) {
                                    a(jw0VarI, i2);
                                } else {
                                    if (objM2 == ln0Var2) {
                                        if (andIncrement < hg0Var2.v()) {
                                            jw0VarI.a();
                                        }
                                        jw0 jw0Var2 = (jw0) hg0.m0.get(hg0Var2);
                                        while (true) {
                                            if (hg0Var2.z()) {
                                                dt0 dt0Var = this.Y;
                                                dt0Var.getClass();
                                                this.Y = null;
                                                this.X = jg0.l;
                                                Throwable thQ2 = hg0Var.q();
                                                if (thQ2 == null) {
                                                    dt0Var.u(Boolean.FALSE);
                                                } else {
                                                    dt0Var.u(new tg7(thQ2));
                                                }
                                            } else {
                                                long andIncrement2 = hg0.i0.getAndIncrement(hg0Var2);
                                                long j3 = jg0.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (jw0Var2.h0 != j4) {
                                                    jw0 jw0VarI2 = hg0Var2.i(j4, jw0Var2);
                                                    if (jw0VarI2 != null) {
                                                        jw0Var2 = jw0VarI2;
                                                    }
                                                }
                                                Object objM3 = hg0Var2.M(jw0Var2, i3, andIncrement2, this);
                                                if (objM3 == jg0.m) {
                                                    a(jw0Var2, i3);
                                                    break;
                                                }
                                                if (objM3 == jg0.o) {
                                                    if (andIncrement2 < hg0Var2.v()) {
                                                        jw0Var2.a();
                                                    }
                                                } else {
                                                    if (objM3 == jg0.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    jw0Var2.a();
                                                    this.X = objM3;
                                                    this.Y = null;
                                                    bool = Boolean.TRUE;
                                                    if (h13Var != null) {
                                                        wVar = new w(h13Var, objM3, (byte) 8);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        jw0VarI.a();
                                        this.X = objM2;
                                        this.Y = null;
                                        bool = Boolean.TRUE;
                                        if (h13Var != null) {
                                            wVar = new w(h13Var, objM2, (byte) 8);
                                        }
                                    }
                                    dt0VarH.C(bool, wVar);
                                }
                                return dt0VarH.o();
                            } catch (Throwable th) {
                                dt0VarH.A();
                                throw th;
                            }
                        }
                        jw0VarI.a();
                        this.X = objM;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public final Object c() {
        Object obj = this.X;
        ln0 ln0Var = jg0.p;
        if (obj == ln0Var) {
            qi0.p("`hasNext()` has not been invoked");
            return null;
        }
        this.X = ln0Var;
        if (obj != jg0.l) {
            return obj;
        }
        Throwable thS = this.Z.s();
        int i = si8.a;
        throw thS;
    }
}
