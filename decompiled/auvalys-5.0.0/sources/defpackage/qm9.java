package defpackage;

import android.util.Log;
import android.view.Surface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qm9 {
    public final rm9 a;
    public final tp0 b;
    public final io3 c;
    public final ny7 d;
    public final Object e;
    public qz1 f;
    public final LinkedHashMap g;
    public LinkedHashMap h;
    public ed1 i;

    public qm9(rm9 rm9Var, tp0 tp0Var, io3 io3Var, ny7 ny7Var) {
        rm9Var.getClass();
        ny7Var.getClass();
        this.a = rm9Var;
        this.b = tp0Var;
        this.c = io3Var;
        this.d = ny7Var;
        this.e = new Object();
        this.g = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(qm9 qm9Var, fk1 fk1Var) {
        om9 om9Var;
        if (fk1Var instanceof om9) {
            om9Var = (om9) fk1Var;
            int i = om9Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                om9Var.j0 = i - Integer.MIN_VALUE;
            } else {
                om9Var = new om9(qm9Var, fk1Var);
            }
        }
        Object obj = om9Var.h0;
        jm1 jm1Var = jm1.X;
        int i2 = om9Var.j0;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            synchronized (qm9Var.e) {
                qz1 qz1Var = qm9Var.f;
                if (qz1Var == null || qm9Var.i != null) {
                    return Boolean.FALSE;
                }
                om9Var.j0 = 1;
                Object objG = qz1Var.g(om9Var);
                return objG == jm1Var ? jm1Var : objG;
            }
        } catch (CancellationException unused) {
            if (o32.P(5, "CXCP")) {
                Log.w("CXCP", "Surface setup was cancelled");
            }
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, long j, fk1 fk1Var) {
        pm9 pm9Var;
        if (fk1Var instanceof pm9) {
            pm9Var = (pm9) fk1Var;
            int i = pm9Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pm9Var.j0 = i - Integer.MIN_VALUE;
            } else {
                pm9Var = new pm9(this, fk1Var);
            }
        }
        Object objX = pm9Var.h0;
        int i2 = pm9Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objX);
            c07 c07Var = new c07((Object) list, ek1Var, (byte) 14);
            pm9Var.j0 = 1;
            objX = c0a.x(j, c07Var, pm9Var);
            jm1 jm1Var = jm1.X;
            if (objX == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX);
        }
        List list2 = (List) objX;
        return list2 == null ? ge2.X : list2;
    }

    public final void c(Surface surface) {
        oz1 oz1Var;
        surface.getClass();
        synchronized (this.e) {
            try {
                LinkedHashMap linkedHashMap = this.h;
                if (linkedHashMap != null && (oz1Var = (oz1) linkedHashMap.get(surface)) != null && !this.g.containsKey(surface)) {
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "SurfaceActive " + oz1Var + " in " + this);
                    }
                    this.g.put(surface, oz1Var);
                    try {
                        oz1Var.d();
                    } catch (nz1 e) {
                        if (o32.P(5, "CXCP")) {
                            Log.w("CXCP", "Error when " + surface + " going to increase the use count.", e);
                        }
                        this.d.b(e.X);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        Set setKeySet;
        mr0 mr0VarA = this.b.a();
        mr0VarA.getClass();
        synchronized (mr0VarA.a) {
            try {
                mr0VarA.c.add(this);
                LinkedHashMap linkedHashMap = mr0VarA.b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((Number) entry.getValue()).intValue() > 0) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                setKeySet = linkedHashMap2.keySet();
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            c((Surface) it.next());
        }
    }

    public final void e() {
        synchronized (this.e) {
            try {
                if (this.g.isEmpty() && this.h == null) {
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", this + " remove surface listener");
                    }
                    mr0 mr0VarA = this.b.a();
                    mr0VarA.getClass();
                    synchronized (mr0VarA.a) {
                        mr0VarA.c.remove(this);
                    }
                    ed1 ed1Var = this.i;
                    if (ed1Var != null) {
                        ed1Var.X(dj9.a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
