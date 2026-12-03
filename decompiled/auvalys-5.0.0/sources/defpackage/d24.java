package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class d24 extends h23 implements x13 {
    public static final d24 l0 = new d24(3, g24.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        g24 g24Var = (g24) obj;
        xt7 xt7Var = (xt7) obj2;
        int i = g24.Z;
        while (true) {
            Object objQ = g24Var.Q();
            if (!(objQ instanceof lo3)) {
                if (!(objQ instanceof hd1)) {
                    objQ = dt1.q0(objQ);
                }
                xt7Var.i0 = objQ;
            } else if (g24Var.j0(objQ) >= 0) {
                xt7Var.Z = y12.j0(g24Var, true, new b24(g24Var, xt7Var));
                break;
            }
        }
        return dj9.a;
    }
}
