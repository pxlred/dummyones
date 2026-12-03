package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class g44 extends t1 {
    public final x34 f;
    public final tx7 g;
    public int h;
    public boolean i;

    public g44(u24 u24Var, x34 x34Var, String str, int i) {
        super(u24Var, (i & 4) != 0 ? null : str);
        this.f = x34Var;
        this.g = null;
    }

    @Override // defpackage.t1
    public h34 F(String str) {
        str.getClass();
        return (h34) q65.h0(str, T());
    }

    @Override // defpackage.t1
    public String R(tx7 tx7Var, int i) {
        tx7Var.getClass();
        u24 u24Var = this.c;
        st3.z(u24Var, tx7Var);
        String strG = tx7Var.g(i);
        if (this.e.h && !T().X.keySet().contains(strG)) {
            k12 k12Var = u24Var.c;
            ww1 ww1Var = st3.l;
            by1 by1Var = new by1(tx7Var, u24Var, (byte) 27);
            ConcurrentHashMap concurrentHashMap = k12Var.a;
            Map map = (Map) concurrentHashMap.get(tx7Var);
            Object obj = null;
            Object objA = map != null ? map.get(ww1Var) : null;
            if (objA == null) {
                objA = null;
            }
            if (objA == null) {
                objA = by1Var.a();
                Object concurrentHashMap2 = concurrentHashMap.get(tx7Var);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(tx7Var, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(ww1Var, objA);
            }
            Map map2 = (Map) objA;
            Iterator it = T().X.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Integer num = (Integer) map2.get((String) next);
                if (num != null && num.intValue() == i) {
                    obj = next;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return strG;
    }

    @Override // defpackage.t1
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public x34 T() {
        return this.f;
    }

    public final boolean Z(tx7 tx7Var, int i) {
        boolean z = (this.c.a.d || tx7Var.k(i) || !tx7Var.j(i).c()) ? false : true;
        this.i = z;
        return z;
    }

    @Override // defpackage.rf1
    public int f(tx7 tx7Var) {
        tx7Var.getClass();
        while (this.h < tx7Var.f()) {
            int i = this.h;
            this.h = i + 1;
            String strS = S(tx7Var, i);
            int i2 = this.h - 1;
            this.i = false;
            if (T().containsKey(strS) || Z(tx7Var, i2)) {
                if (this.e.f) {
                    boolean zK = tx7Var.k(i2);
                    tx7 tx7VarJ = tx7Var.j(i2);
                    if (!zK || tx7VarJ.c() || !(((h34) T().get(strS)) instanceof u34)) {
                        if (tt3.o0(tx7VarJ.e(), xx7.i) && (!tx7VarJ.c() || !(((h34) T().get(strS)) instanceof u34))) {
                            h34 h34Var = (h34) T().get(strS);
                            String strA = null;
                            c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
                            if (c44Var != null) {
                                cq3 cq3Var = i34.a;
                                if (!(c44Var instanceof u34)) {
                                    strA = c44Var.a();
                                }
                            }
                            if (strA != null) {
                                u24 u24Var = this.c;
                                int iR = st3.r(tx7VarJ, u24Var, strA);
                                boolean z = !u24Var.a.d && tx7VarJ.c();
                                if (iR != -3 || ((!zK && !z) || Z(tx7Var, i2))) {
                                }
                            }
                        }
                    }
                }
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.t1, defpackage.rf1
    public void m(tx7 tx7Var) {
        Set setS0;
        tx7Var.getClass();
        u24 u24Var = this.c;
        if (st3.v(u24Var, tx7Var) || (tx7Var.e() instanceof bo6)) {
            return;
        }
        st3.z(u24Var, tx7Var);
        if (this.e.h) {
            Set setA0 = oz.a0(tx7Var);
            k12 k12Var = u24Var.c;
            ww1 ww1Var = st3.l;
            Map map = (Map) k12Var.a.get(tx7Var);
            Object obj = map != null ? map.get(ww1Var) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = le2.X;
            }
            setS0 = kz7.s0(setA0, setKeySet);
        } else {
            setS0 = oz.a0(tx7Var);
        }
        for (String str : T().X.keySet()) {
            if (!setS0.contains(str) && !tt3.o0(str, this.d)) {
                throw new f34(e32.m(-1, yf9.f('\'', "Encountered an unknown key '", str), V(), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.", u24Var.a.j ? e32.C(T().toString(), -1).toString() : null));
            }
        }
    }

    @Override // defpackage.t1, defpackage.pt1
    public final rf1 s(tx7 tx7Var) {
        tx7Var.getClass();
        tx7 tx7Var2 = this.g;
        if (tx7Var != tx7Var2) {
            return super.s(tx7Var);
        }
        h34 h34VarG = G();
        String strA = tx7Var2.a();
        boolean z = h34VarG instanceof x34;
        u24 u24Var = this.c;
        if (z) {
            return new g44(u24Var, (x34) h34VarG, this.d, tx7Var2);
        }
        throw new f34(e32.m(-1, "Expected " + dd7.a(x34.class).c() + ", but had " + dd7.a(h34VarG.getClass()).c() + " as the serialized body of " + strA, V(), null, u24Var.a.j ? e32.C(h34VarG.toString(), -1).toString() : null));
    }

    @Override // defpackage.t1, defpackage.pt1
    public final boolean v() {
        return !this.i && super.v();
    }

    public g44(u24 u24Var, x34 x34Var, String str, tx7 tx7Var) {
        super(u24Var, str);
        this.f = x34Var;
        this.g = tx7Var;
    }
}
