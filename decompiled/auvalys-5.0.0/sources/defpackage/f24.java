package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class f24 extends h23 implements x13 {
    public static final f24 l0 = new f24(3, g24.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        Object objQ;
        dj9 dj9Var;
        g24 g24Var = (g24) obj;
        xt7 xt7Var = (xt7) obj2;
        int i = g24.Z;
        do {
            objQ = g24Var.Q();
            boolean z = objQ instanceof lo3;
            dj9Var = dj9.a;
            if (!z) {
                xt7Var.i0 = dj9Var;
                return dj9Var;
            }
        } while (g24Var.j0(objQ) < 0);
        xt7Var.Z = y12.j0(g24Var, true, new c24(g24Var, xt7Var));
        return dj9Var;
    }
}
