package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dk4 extends v0 {
    public final w44 a;
    public final w44 b;
    public final ck4 c;

    public dk4(w44 w44Var, w44 w44Var2) {
        w44Var2.getClass();
        this.a = w44Var;
        this.b = w44Var2;
        this.c = new ck4(w44Var.d(), w44Var2.d());
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        h(obj);
        ck4 ck4Var = this.c;
        ep8 ep8VarA = ep8Var.a(ck4Var);
        Iterator itG = g(obj);
        int i = 0;
        while (itG.hasNext()) {
            Map.Entry entry = (Map.Entry) itG.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            ep8VarA.s(ck4Var, i, this.a, key);
            i += 2;
            ep8VarA.s(ck4Var, i2, this.b, value);
        }
        ep8VarA.x(ck4Var);
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return this.c;
    }

    @Override // defpackage.v0
    public final int f(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap.size() * 2;
    }

    @Override // defpackage.v0
    public final Iterator g(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.entrySet().iterator();
    }

    @Override // defpackage.v0
    public final int h(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.size();
    }

    @Override // defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        w44 w44Var = this.a;
        ck4 ck4Var = this.c;
        Object objP = rf1Var.p(ck4Var, i, w44Var, null);
        int iF = rf1Var.f(ck4Var);
        if (iF != i + 1) {
            qi0.m(u06.j(i, iF, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objP);
        w44 w44Var2 = this.b;
        map.put(objP, (!zContainsKey || (w44Var2.d().e() instanceof rv6)) ? rf1Var.p(ck4Var, iF, w44Var2, null) : rf1Var.p(ck4Var, iF, w44Var2, q65.h0(objP, map)));
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        throw null;
    }

    @Override // defpackage.v0
    public final Object l(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap;
    }
}
