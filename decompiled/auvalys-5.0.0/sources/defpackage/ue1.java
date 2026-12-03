package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ue1 extends RuntimeException {
    public final lq5 X;
    public final lq5 Y;
    public final xp5 Z;
    public final int h0;

    public ue1(lq5 lq5Var, lq5 lq5Var2, xp5 xp5Var, int i, Exception exc) {
        super(exc);
        this.X = lq5Var;
        this.Y = lq5Var2;
        this.Z = xp5Var;
        this.h0 = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List listY;
        kx7 kx7VarH = m52.H(new te1(this, null));
        if (kx7VarH.hasNext()) {
            Object next = kx7VarH.next();
            if (kx7VarH.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (kx7VarH.hasNext()) {
                    arrayList.add(kx7VarH.next());
                }
                listY = arrayList;
            } else {
                listY = r55.Y(next);
            }
        } else {
            listY = ge2.X;
        }
        return tp8.B("\n            |Failed to execute op number " + this.h0 + ":\n            |" + i81.Q0(i81.n1(50, listY), "\n", null, null, null, 62) + "\n            ");
    }
}
