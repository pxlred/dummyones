package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uz6 {
    public static final uz6 c = new uz6();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final n85 a = new n85((byte) 2);

    public final op7 a(Class cls) {
        sm2 sm2Var;
        op7 op7VarW;
        Class cls2;
        dt3.a("messageType", cls);
        ConcurrentHashMap concurrentHashMap = this.b;
        op7 op7Var = (op7) concurrentHashMap.get(cls);
        if (op7Var != null) {
            return op7Var;
        }
        Class cls3 = pp7.a;
        if (!l33.class.isAssignableFrom(cls) && (cls2 = pp7.a) != null && !cls2.isAssignableFrom(cls)) {
            qi0.n("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        o67 o67VarA = ((w55) this.a.Y).a(cls);
        if ((o67VarA.d & 2) == 2) {
            if (l33.class.isAssignableFrom(cls)) {
                op7VarW = new ii5(pp7.c, tm2.a, o67VarA.a);
            } else {
                hj9 hj9Var = pp7.b;
                sm2 sm2Var2 = tm2.b;
                if (sm2Var2 == null) {
                    qi0.p("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                op7VarW = new ii5(hj9Var, sm2Var2, o67VarA.a);
            }
        } else if (l33.class.isAssignableFrom(cls)) {
            op7VarW = hi5.w(o67VarA, hv5.b, nk4.b, pp7.c, wl1.D(o67VarA.a()) != 1 ? tm2.a : null, h65.b);
        } else {
            gv5 gv5Var = hv5.a;
            mk4 mk4Var = nk4.a;
            hj9 hj9Var2 = pp7.b;
            if (wl1.D(o67VarA.a()) != 1) {
                sm2 sm2Var3 = tm2.b;
                if (sm2Var3 == null) {
                    qi0.p("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                sm2Var = sm2Var3;
            } else {
                sm2Var = null;
            }
            op7VarW = hi5.w(o67VarA, gv5Var, mk4Var, hj9Var2, sm2Var, h65.a);
        }
        op7 op7Var2 = (op7) concurrentHashMap.putIfAbsent(cls, op7VarW);
        return op7Var2 != null ? op7Var2 : op7VarW;
    }
}
