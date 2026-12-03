package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sy2 extends z3 implements e36 {
    public final int c;
    public final int d;
    public final my e;
    public final my f;
    public final py g;
    public final /* synthetic */ uy2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy2(uy2 uy2Var, int i, int i2, my myVar) {
        super((byte) 2);
        this.h = uy2Var;
        this.c = i;
        this.d = i2;
        this.e = myVar;
        this.f = rw.u(0);
        this.g = rw.w(null);
    }

    @Override // defpackage.e36
    public final void a(Object obj) throws Exception {
        Object obj2;
        ty2 ty2Var;
        q28 q28VarD;
        ty2 ty2Var2 = ty2.h0;
        i36 i36Var = (i36) (m36.a(obj) ? obj : null);
        if (i36Var != null) {
            if (i36Var instanceof q28) {
                q28VarD = q28.d((q28) i36Var);
            } else {
                q28 q28Var = (q28) i36Var.e(q28.class);
                q28VarD = q28Var != null ? q28.d(q28Var) : new q28(i36Var, new z44(i36Var), null);
            }
            if (((ed1) this.b).X(new m36(q28VarD))) {
                um2.s(q28VarD.e(dd9.class));
            } else {
                q28VarD.close();
            }
        } else {
            ((ed1) this.b).X(new m36(new n36(m36.a(obj) ? 1 : obj == null ? 2 : ((n36) obj).a)));
        }
        my myVar = this.e;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = my.b;
        if (atomicIntegerFieldUpdater.decrementAndGet(myVar) == 0) {
            Iterator it = this.h.j.iterator();
            it.getClass();
            if (it.hasNext()) {
                it.next().getClass();
                df5.b();
                return;
            }
            uy2 uy2Var = this.h;
            my myVar2 = uy2Var.i;
            myVar2.getClass();
            if (atomicIntegerFieldUpdater.decrementAndGet(myVar2) != 0) {
                return;
            }
            py pyVar = uy2Var.h;
            do {
                obj2 = pyVar.a;
                ty2 ty2Var3 = (ty2) obj2;
                int iOrdinal = ty2Var3.ordinal();
                if (iOrdinal == 0) {
                    ty2Var = ty2.Z;
                } else {
                    if (iOrdinal != 1) {
                        throw new IllegalStateException("Unexpected frame state for " + uy2Var + "! State is " + ty2Var3 + " ");
                    }
                    ty2Var = ty2Var2;
                }
            } while (!pyVar.a(obj2, ty2Var));
            Iterator it2 = uy2Var.j.iterator();
            it2.getClass();
            if (it2.hasNext()) {
                it2.next().getClass();
                df5.b();
            } else if (ty2Var == ty2Var2) {
                Iterator it3 = uy2Var.j.iterator();
                it3.getClass();
                if (it3.hasNext()) {
                    it3.next().getClass();
                    df5.b();
                }
            }
        }
    }
}
