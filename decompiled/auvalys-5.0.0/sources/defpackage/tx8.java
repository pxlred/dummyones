package defpackage;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tx8 extends t1a {
    public final String l;
    public final k12 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx8(ga0 ga0Var, String str, k12 k12Var) {
        super(ga0Var);
        str.getClass();
        this.l = str;
        this.m = k12Var;
    }

    @Override // defpackage.ga0
    public final gd5 b(tf5 tf5Var, be beVar, long j) {
        beVar.getClass();
        long j2 = tf5Var.d;
        String str = this.l;
        str.getClass();
        ConcurrentHashMap concurrentHashMap = this.m.a;
        concurrentHashMap.put(Long.valueOf(j2), str);
        if (concurrentHashMap.size() > 128) {
            Set setKeySet = concurrentHashMap.keySet();
            setKeySet.getClass();
            Iterator it = i81.m1(i81.j1(setKeySet), concurrentHashMap.size() - 96).iterator();
            while (it.hasNext()) {
                concurrentHashMap.remove((Long) it.next());
            }
        }
        gd5 gd5VarB = this.k.b(tf5Var, beVar, j);
        gd5VarB.getClass();
        return gd5VarB;
    }
}
