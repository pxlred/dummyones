package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ry2 extends z3 implements e36 {
    public final /* synthetic */ uy2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry2(uy2 uy2Var) {
        super((byte) 2);
        this.c = uy2Var;
    }

    @Override // defpackage.e36
    public final void a(Object obj) {
        Object obj2;
        ty2 ty2Var;
        ty2 ty2Var2 = ty2.h0;
        ((ed1) this.b).X(new m36(obj));
        uy2 uy2Var = this.c;
        py pyVar = uy2Var.h;
        do {
            obj2 = pyVar.a;
            ty2 ty2Var3 = (ty2) obj2;
            int iOrdinal = ty2Var3.ordinal();
            if (iOrdinal == 0) {
                ty2Var = ty2.Y;
            } else {
                if (iOrdinal != 2) {
                    throw new IllegalStateException("Unexpected frame state for " + uy2Var + "! State is " + ty2Var3 + " ");
                }
                ty2Var = ty2Var2;
            }
        } while (!pyVar.a(obj2, ty2Var));
        Iterator it = uy2Var.j.iterator();
        it.getClass();
        if (it.hasNext()) {
            it.next().getClass();
            df5.b();
        } else if (ty2Var == ty2Var2) {
            Iterator it2 = uy2Var.j.iterator();
            it2.getClass();
            if (it2.hasNext()) {
                it2.next().getClass();
                df5.b();
            }
        }
    }
}
