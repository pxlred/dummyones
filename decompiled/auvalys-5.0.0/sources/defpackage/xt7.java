package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xt7 implements zs0, jw9 {
    public static final /* synthetic */ long j0 = vt.a.objectFieldOffset(xt7.class.getDeclaredField("state$volatile"));
    public static final /* synthetic */ int k0 = 0;
    public final zl1 X;
    public Object Z;
    private volatile /* synthetic */ Object state$volatile = s55.o;
    public ArrayList Y = new ArrayList(2);
    public int h0 = -1;
    public Object i0 = s55.r;

    public xt7(zl1 zl1Var) {
        this.X = zl1Var;
    }

    public static Object d(xt7 xt7Var, fk1 fk1Var) {
        return vt.a.getObjectVolatile(xt7Var, j0) instanceof vt7 ? xt7Var.c(fk1Var) : xt7Var.e(fk1Var);
    }

    @Override // defpackage.jw9
    public final void a(qt7 qt7Var, int i) {
        this.Z = qt7Var;
        this.h0 = i;
    }

    @Override // defpackage.zs0
    public final void b(Throwable th) {
        xt7 xt7Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = j0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == s55.p) {
                return;
            }
            ln0 ln0Var = s55.q;
            while (true) {
                Unsafe unsafe2 = vt.a;
                xt7Var = this;
                if (unsafe2.compareAndSwapObject(xt7Var, j0, objectVolatile, ln0Var)) {
                    ArrayList arrayList = xt7Var.Y;
                    if (arrayList == null) {
                        return;
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((vt7) obj).a();
                    }
                    xt7Var.i0 = s55.r;
                    xt7Var.Y = null;
                    return;
                }
                if (unsafe2.getObjectVolatile(xt7Var, j) != objectVolatile) {
                    break;
                } else {
                    this = xt7Var;
                }
            }
            this = xt7Var;
        }
    }

    public final Object c(fk1 fk1Var) {
        Unsafe unsafe = vt.a;
        long j = j0;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        objectVolatile.getClass();
        vt7 vt7Var = (vt7) objectVolatile;
        Object obj = vt7Var.d;
        Object obj2 = this.i0;
        ArrayList arrayList = this.Y;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                vt7 vt7Var2 = (vt7) obj3;
                if (vt7Var2 != vt7Var) {
                    vt7Var2.a();
                }
            }
            vt.a.putObjectVolatile(this, j, s55.p);
            this.i0 = s55.r;
            this.Y = null;
        }
        Object objD = vt7Var.c.d(vt7Var.a, obj, obj2);
        w13 w13Var = vt7Var.e;
        return obj == s55.s ? ((h13) w13Var).b(fk1Var) : ((v13) w13Var).l(objD, fk1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fk1 fk1Var) throws p32 {
        wt7 wt7Var;
        Object obj;
        dt0 dt0Var;
        if (fk1Var instanceof wt7) {
            wt7Var = (wt7) fk1Var;
            int i = wt7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wt7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                wt7Var = new wt7(this, fk1Var);
            }
        }
        wt7 wt7Var2 = wt7Var;
        Object obj2 = wt7Var2.h0;
        int i2 = wt7Var2.j0;
        Object obj3 = jm1.X;
        if (i2 == 0) {
            x32.R(obj2);
            wt7Var2.j0 = 1;
            dt0 dt0Var2 = new dt0(1, a52.N(wt7Var2));
            dt0Var2.q();
            loop0: while (true) {
                Unsafe unsafe = vt.a;
                long j = j0;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                dt0 dt0Var3 = dt0Var2;
                ln0 ln0Var = s55.o;
                obj = dj9.a;
                if (objectVolatile == ln0Var) {
                    dt0 dt0Var4 = dt0Var3;
                    while (true) {
                        Unsafe unsafe2 = vt.a;
                        dt0Var = dt0Var4;
                        if (unsafe2.compareAndSwapObject(this, j0, objectVolatile, dt0Var4)) {
                            dt0Var.t(this);
                            break loop0;
                        }
                        if (unsafe2.getObjectVolatile(this, j) != objectVolatile) {
                            break;
                        }
                        dt0Var4 = dt0Var;
                    }
                    dt0Var2 = dt0Var;
                } else {
                    dt0Var = dt0Var3;
                    if (objectVolatile instanceof List) {
                        while (true) {
                            Unsafe unsafe3 = vt.a;
                            if (unsafe3.compareAndSwapObject(this, j0, objectVolatile, ln0Var)) {
                                Iterator it = ((Iterable) objectVolatile).iterator();
                                while (it.hasNext()) {
                                    vt7 vt7VarF = f(it.next());
                                    vt7VarF.getClass();
                                    vt7VarF.g = null;
                                    vt7VarF.h = -1;
                                    i(vt7VarF, true);
                                }
                            } else if (unsafe3.getObjectVolatile(this, j) != objectVolatile) {
                                break;
                            }
                        }
                        dt0Var2 = dt0Var;
                    } else {
                        if (!(objectVolatile instanceof vt7)) {
                            ju1.n("unexpected state: ", objectVolatile);
                            return null;
                        }
                        vt7 vt7Var = (vt7) objectVolatile;
                        Object obj4 = this.i0;
                        x13 x13Var = vt7Var.f;
                        dt0Var.C(obj, x13Var != null ? (x13) x13Var.d(this, vt7Var.d, obj4) : null);
                    }
                }
            }
            Object objO = dt0Var.o();
            if (objO == obj3) {
                obj = objO;
            }
            if (obj != obj3) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj2);
                return obj2;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj2);
        wt7Var2.j0 = 2;
        Object objC = c(wt7Var2);
        return objC == obj3 ? obj3 : objC;
    }

    public final vt7 f(Object obj) {
        ArrayList arrayList = this.Y;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj3 = arrayList.get(i);
            i++;
            if (((vt7) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        vt7 vt7Var = (vt7) obj2;
        if (vt7Var != null) {
            return vt7Var;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(aj0 aj0Var, v13 v13Var) {
        i(new vt7(this, aj0Var.X, (x13) aj0Var.Y, (x13) aj0Var.Z, null, (vt8) v13Var, (x13) aj0Var.h0), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(ka4 ka4Var, h13 h13Var) {
        i(new vt7(this, (g24) ka4Var.Y, (x13) ka4Var.Z, wj0.Z, s55.s, (vt8) h13Var, null), false);
    }

    public final void i(vt7 vt7Var, boolean z) {
        Object obj = vt7Var.a;
        Unsafe unsafe = vt.a;
        long j = j0;
        if (unsafe.getObjectVolatile(this, j) instanceof vt7) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.Y;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((vt7) obj2).a == obj) {
                        df5.l("Cannot use select clauses on the same object: ", obj);
                        return;
                    }
                }
            }
        }
        vt7Var.b.d(obj, this, vt7Var.d);
        if (this.i0 != s55.r) {
            vt.a.putObjectVolatile(this, j, vt7Var);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.Y;
            arrayList2.getClass();
            arrayList2.add(vt7Var);
        }
        vt7Var.g = this.Z;
        vt7Var.h = this.h0;
        this.Z = null;
        this.h0 = -1;
    }

    public final boolean j(Object obj, Object obj2) {
        return k(obj, obj2) == 0;
    }

    public final int k(Object obj, Object obj2) {
        xt7 xt7Var;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Unsafe unsafe3 = vt.a;
            long j = j0;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (objectVolatile instanceof ct0) {
                vt7 vt7VarF = this.f(obj);
                if (vt7VarF != null) {
                    x13 x13Var = vt7VarF.f;
                    x13 x13Var2 = x13Var != null ? (x13) x13Var.d(this, vt7VarF.d, obj2) : null;
                    while (true) {
                        Unsafe unsafe4 = vt.a;
                        xt7Var = this;
                        if (unsafe4.compareAndSwapObject(xt7Var, j0, objectVolatile, vt7VarF)) {
                            ct0 ct0Var = (ct0) objectVolatile;
                            xt7Var.i0 = obj2;
                            ln0 ln0VarX = ct0Var.x(dj9.a, x13Var2);
                            if (ln0VarX == null) {
                                xt7Var.i0 = s55.r;
                                return 2;
                            }
                            ct0Var.G(ln0VarX);
                            return 0;
                        }
                        if (unsafe4.getObjectVolatile(xt7Var, j) != objectVolatile) {
                            break;
                        }
                        this = xt7Var;
                    }
                } else {
                    continue;
                }
            } else {
                xt7Var = this;
                if (tt3.o0(objectVolatile, s55.p) || (objectVolatile instanceof vt7)) {
                    return 3;
                }
                if (tt3.o0(objectVolatile, s55.q)) {
                    return 2;
                }
                if (tt3.o0(objectVolatile, s55.o)) {
                    List listY = r55.Y(obj);
                    do {
                        unsafe2 = vt.a;
                        if (unsafe2.compareAndSwapObject(xt7Var, j0, objectVolatile, listY)) {
                            return 1;
                        }
                    } while (unsafe2.getObjectVolatile(xt7Var, j) == objectVolatile);
                } else {
                    if (!(objectVolatile instanceof List)) {
                        ju1.n("Unexpected state: ", objectVolatile);
                        return 0;
                    }
                    ArrayList arrayListA1 = i81.a1(obj, (Collection) objectVolatile);
                    do {
                        unsafe = vt.a;
                        if (unsafe.compareAndSwapObject(xt7Var, j0, objectVolatile, arrayListA1)) {
                            return 1;
                        }
                    } while (unsafe.getObjectVolatile(xt7Var, j) == objectVolatile);
                }
            }
            this = xt7Var;
        }
    }
}
