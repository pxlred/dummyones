package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z37 implements h13 {
    public final /* synthetic */ h13 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ q27 i0;
    public final /* synthetic */ wb4 j0;

    public z37(h13 h13Var, int i, float f, boolean z, q27 q27Var, wb4 wb4Var) {
        this.X = h13Var;
        this.Y = i;
        this.Z = f;
        this.h0 = z;
        this.i0 = q27Var;
        this.j0 = wb4Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Object next;
        z63 z63Var = (z63) obj;
        z63Var.getClass();
        float fFloatValue = ((Number) this.X.b(Integer.valueOf(this.Y))).floatValue();
        z63Var.m(fFloatValue);
        float f = (1.0f - fFloatValue) * this.Z;
        float fH = 0.0f;
        boolean z = this.h0;
        if (z) {
            wb4 wb4Var = this.j0;
            wb4Var.getClass();
            q27 q27Var = this.i0;
            String str = (String) q27Var.a.getValue();
            if (str != null) {
                Iterator it = wb4Var.j().l.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((rb4) next).l.equals(str)) {
                        break;
                    }
                }
                if (((rb4) next) != null) {
                    fH = (q27Var.e.h() + q27Var.d.h()) - r5.p;
                }
            }
        }
        z63Var.f(f + fH);
        if (z) {
            z63Var.q(1.02f);
            z63Var.i(1.02f);
        }
        z63Var.W(2);
        return dj9.a;
    }
}
