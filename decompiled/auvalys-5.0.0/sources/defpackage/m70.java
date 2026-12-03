package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m70 extends x14 {
    public static final /* synthetic */ long l0 = vt.a.objectFieldOffset(m70.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final dt0 i0;
    public m42 j0;
    public final /* synthetic */ o70 k0;

    public m70(o70 o70Var, dt0 dt0Var) {
        this.k0 = o70Var;
        this.i0 = dt0Var;
    }

    @Override // defpackage.x14
    public final void n(Throwable th) throws p32 {
        dt0 dt0Var = this.i0;
        if (th != null) {
            ln0 ln0VarH = dt0Var.H(new hd1(th, false), null);
            if (ln0VarH != null) {
                dt0Var.G(ln0VarH);
                n70 n70Var = (n70) vt.a.getObjectVolatile(this, l0);
                if (n70Var != null) {
                    n70Var.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = o70.b;
        o70 o70Var = this.k0;
        if (atomicIntegerFieldUpdater.decrementAndGet(o70Var) == 0) {
            pz1[] pz1VarArr = o70Var.a;
            ArrayList arrayList = new ArrayList(pz1VarArr.length);
            for (pz1 pz1Var : pz1VarArr) {
                arrayList.add(pz1Var.l());
            }
            dt0Var.u(arrayList);
        }
    }
}
