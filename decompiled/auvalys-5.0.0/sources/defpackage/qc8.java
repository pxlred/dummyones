package defpackage;

import java.io.IOException;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qc8 extends ww1 {
    public static final Set Y = rt.i1(new Integer[]{401, 403, 404, 410});
    public final ap8 X;

    public qc8(ap8 ap8Var) {
        ap8Var.getClass();
        this.X = ap8Var;
    }

    @Override // defpackage.ww1
    public final int O(int i) {
        return 1;
    }

    @Override // defpackage.ww1
    public final long P(yy2 yy2Var) {
        if (yy2Var.Y <= 1) {
            IOException iOException = (IOException) yy2Var.h0;
            iOException.getClass();
            vg3 vg3Var = iOException instanceof vg3 ? (vg3) iOException : null;
            Integer numValueOf = vg3Var != null ? Integer.valueOf(vg3Var.Z) : null;
            if (numValueOf != null && Y.contains(numValueOf)) {
                String lastPathSegment = ((qu4) yy2Var.Z).a.a.getLastPathSegment();
                if (lastPathSegment == null) {
                    return 800L;
                }
                this.X.g(lastPathSegment, true);
                return 800L;
            }
            if (!(iOException instanceof a67) && !(iOException instanceof qv5) && !(iOException instanceof rc6) && !(iOException instanceof u78)) {
                if (iOException instanceof tg3) {
                    return 1000L;
                }
                long jP = super.P(yy2Var);
                if (jP == -9223372036854775807L) {
                    return jP;
                }
                return 1000L;
            }
        }
        return -9223372036854775807L;
    }
}
