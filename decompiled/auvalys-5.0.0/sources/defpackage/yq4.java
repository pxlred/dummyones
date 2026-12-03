package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yq4 implements h13 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ m27 Y;
    public final /* synthetic */ wb4 Z;

    public yq4(boolean z, m27 m27Var, wb4 wb4Var) {
        this.X = z;
        this.Y = m27Var;
        this.Z = wb4Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Object next;
        z63 z63Var = (z63) obj;
        z63Var.getClass();
        if (this.X) {
            m27 m27Var = this.Y;
            m27Var.getClass();
            wb4 wb4Var = this.Z;
            wb4Var.getClass();
            String str = (String) m27Var.a.getValue();
            float fH = 0.0f;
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
                    fH = (m27Var.f.h() + m27Var.e.h()) - r3.p;
                }
            }
            z63Var.f(fH);
            z63Var.q(1.02f);
            z63Var.i(1.02f);
        }
        return dj9.a;
    }
}
