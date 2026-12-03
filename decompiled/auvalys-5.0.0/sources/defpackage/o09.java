package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o09 {
    public final bq a;
    public final im1 b;
    public final l0 c;
    public final eo3 d;
    public final e86 e;
    public final e86 f;
    public final e86 g;

    public o09(bq bqVar, im1 im1Var, l0 l0Var, eo3 eo3Var) {
        bqVar.getClass();
        this.a = bqVar;
        this.b = im1Var;
        this.c = l0Var;
        this.d = eo3Var;
        this.e = n62.N(i09.a);
        this.f = n62.N(Boolean.FALSE);
        this.g = n62.N(null);
    }

    public final boolean a() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r10 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, v09 v09Var, fk1 fk1Var) {
        k09 k09Var;
        n29 n29Var;
        Context context;
        String str2;
        v09 v09Var2;
        Object obj;
        Collection collection;
        if (fk1Var instanceof k09) {
            k09Var = (k09) fk1Var;
            int i = k09Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k09Var.l0 = i - Integer.MIN_VALUE;
            } else {
                k09Var = new k09(this, fk1Var);
            }
        }
        Object obj2 = k09Var.j0;
        int i2 = k09Var.l0;
        bq bqVar = this.a;
        Object obj3 = jm1.X;
        if (i2 == 0) {
            x32.R(obj2);
            if (v09Var == null) {
                n29 n29Var2 = n29.a;
                k09Var.h0 = str;
                k09Var.l0 = 1;
                Object objG = n29Var2.g(bqVar, str, k09Var);
                obj = objG;
            } else {
                n29Var = n29.a;
                context = bqVar.a;
                k09Var.h0 = str;
                k09Var.i0 = v09Var;
                k09Var.l0 = 2;
                if (n29Var.j(context, k09Var) != obj3) {
                    v09 v09Var3 = v09Var;
                    str2 = str;
                    v09Var2 = v09Var3;
                    collection = ((x19) n29.c.getValue()).a;
                    if (collection == null) {
                    }
                    if (collection.isEmpty()) {
                    }
                    return dj9.a;
                }
            }
            return obj3;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v09Var2 = k09Var.i0;
            str2 = k09Var.h0;
            x32.R(obj2);
            collection = ((x19) n29.c.getValue()).a;
            if (collection == null) {
                collection = ge2.X;
            }
            if (collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (tt3.o0(((s09) it.next()).a, v09Var2.a)) {
                        f(i09.a);
                        this.d.l(v09Var2.a, Boolean.FALSE);
                        break;
                    }
                }
                f(new h09(str2, v09Var2));
            } else {
                f(new h09(str2, v09Var2));
            }
            return dj9.a;
        }
        str = k09Var.h0;
        x32.R(obj2);
        obj = obj2;
        v09Var = (v09) obj;
        n29Var = n29.a;
        context = bqVar.a;
        k09Var.h0 = str;
        k09Var.i0 = v09Var;
        k09Var.l0 = 2;
        if (n29Var.j(context, k09Var) != obj3) {
        }
        return obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (g(r0) == r7) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(f09 f09Var, fk1 fk1Var) throws va8 {
        l09 l09Var;
        s09 s09Var;
        if (fk1Var instanceof l09) {
            l09Var = (l09) fk1Var;
            int i = l09Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l09Var.k0 = i - Integer.MIN_VALUE;
            } else {
                l09Var = new l09(this, fk1Var);
            }
        }
        Object objC = l09Var.i0;
        int i2 = l09Var.k0;
        dj9 dj9Var = dj9.a;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objC);
            if (tt3.o0(f09Var, d09.a)) {
                n29 n29Var = n29.a;
                l09Var.k0 = 1;
                objC = n29Var.c(this.a, l09Var);
                if (objC != obj) {
                }
            } else {
                if (!(f09Var instanceof e09)) {
                    k91.d();
                    return null;
                }
                String str = ((e09) f09Var).a;
                l09Var.k0 = 3;
                if (b(str, null, l09Var) != obj) {
                    return dj9Var;
                }
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(objC);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s09Var = l09Var.h0;
            x32.R(objC);
            f(i09.a);
            this.d.l(s09Var.a, Boolean.TRUE);
            return dj9Var;
        }
        x32.R(objC);
        s09Var = (s09) objC;
        l09Var.h0 = s09Var;
        l09Var.k0 = 2;
    }

    public final void d(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }

    public final void e(String str) {
        this.g.setValue(str);
    }

    public final void f(j09 j09Var) {
        this.e.setValue(j09Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fk1 fk1Var) {
        m09 m09Var;
        if (fk1Var instanceof m09) {
            m09Var = (m09) fk1Var;
            int i = m09Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m09Var.j0 = i - Integer.MIN_VALUE;
            } else {
                m09Var = new m09(this, fk1Var);
            }
        }
        Object obj = m09Var.h0;
        int i2 = m09Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            n09 n09Var = new n09(rr5.v(this.a.b, null, new ub7(this, ek1Var, (byte) 24), 3), ek1Var, (byte) 0);
            m09Var.j0 = 1;
            Object objX = c0a.x(20000L, n09Var, m09Var);
            jm1 jm1Var = jm1.X;
            if (objX == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }
}
