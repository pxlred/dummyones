package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yp implements nj0 {
    public long X;
    public final Object Y;
    public final Object Z;

    public yp(long j, jd1 jd1Var) {
        this.X = j;
        this.Y = jd1Var;
        ie0 ie0Var = new ie0();
        ie0Var.h0 = this;
        ie0Var.Z = new LinkedHashMap(0, 0.75f, true);
        ie0Var.X = j;
        if (j > 0) {
            this.Z = ie0Var;
        } else {
            qi0.n("maxSize <= 0");
            throw null;
        }
    }

    public void a(long j, long j2) {
        ((ip9) this.Y).a(j, Float.intBitsToFloat((int) (j2 >> 32)));
        ((ip9) this.Z).a(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public void b(lg5 lg5Var, ti3 ti3Var, Map map, long j) {
        ie0 ie0Var = (ie0) this.Z;
        long j2 = ie0Var.X;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ie0Var.Z;
        if (j > j2) {
            Object objRemove = linkedHashMap.remove(lg5Var);
            if (objRemove != null) {
                ie0Var.Y = ie0Var.g() - ie0Var.j(lg5Var, objRemove);
                ie0Var.d(lg5Var, objRemove, null);
            }
            ((jd1) this.Y).y(lg5Var, ti3Var, map, j);
            return;
        }
        v77 v77Var = new v77(ti3Var, map, j);
        Object objPut = linkedHashMap.put(lg5Var, v77Var);
        ie0Var.Y = ie0Var.j(lg5Var, v77Var) + ie0Var.g();
        if (objPut != null) {
            ie0Var.Y = ie0Var.g() - ie0Var.j(lg5Var, objPut);
            ie0Var.d(lg5Var, objPut, v77Var);
        }
        ie0Var.l(ie0Var.X);
    }

    @Override // defpackage.nj0
    public void s(e77 e77Var, kg7 kg7Var) {
        rg3 og3Var;
        dt0 dt0Var = (dt0) this.Y;
        try {
            ya4 ya4Var = (ya4) this.Z;
            long j = this.X;
            try {
                ya4Var.getClass();
                og3Var = ya4.N(kg7Var, j);
                kg7Var.close();
            } finally {
            }
        } catch (IOException e) {
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            og3Var = new og3(u06.n(simpleName, ": ", message));
        }
        if (dt0Var.p() instanceof mw5) {
            dt0Var.u(og3Var);
        }
    }

    @Override // defpackage.nj0
    public void y(e77 e77Var, IOException iOException) {
        dt0 dt0Var = (dt0) this.Y;
        if (dt0Var.p() instanceof mw5) {
            String simpleName = iOException.getClass().getSimpleName();
            String message = iOException.getMessage();
            if (message == null) {
                message = "";
            }
            dt0Var.u(new og3(u06.n(simpleName, ": ", message)));
        }
    }

    public yp(String str, long j, xi xiVar) {
        this.Y = str;
        this.X = j;
        this.Z = xiVar;
    }

    public yp() {
        this.Y = new ip9();
        this.Z = new ip9();
    }

    public yp(dt0 dt0Var, ya4 ya4Var, long j) {
        this.Y = dt0Var;
        this.Z = ya4Var;
        this.X = j;
    }

    public yp(long j, String str, ArrayList arrayList) {
        str.getClass();
        this.Y = str;
        this.X = j;
        this.Z = arrayList;
    }
}
