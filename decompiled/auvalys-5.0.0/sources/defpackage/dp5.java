package defpackage;

import android.util.Log;
import android.view.View;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dp5 implements o65, k79, ue7, ui1, kz5, qk3 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ dp5(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.k79
    public float a(String str, kp6 kp6Var, float f, float f2) {
        z44 z44Var = (z44) this.Y;
        str.getClass();
        kp6Var.getClass();
        if (str.length() == 0) {
            return 0.0f;
        }
        return z44Var.M(kp6Var, f, f2).measureText(str);
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 6:
                fr8 fr8Var = (fr8) obj2;
                nq1 nq1Var = (nq1) obj;
                er8 er8Var = new er8(nq1Var.b, zh0.f(nq1Var.a, nq1Var.c));
                fr8Var.c.add(er8Var);
                long j = fr8Var.j;
                if (j == -9223372036854775807L || nq1Var.d >= j) {
                    fr8Var.g(er8Var);
                    break;
                }
                break;
            case 7:
                ((cm3) obj2).c((nq1) obj);
                break;
            default:
                ((kc2) obj2).b((gm2) obj);
                break;
        }
    }

    public void b() {
        v13 v13Var = (v13) this.Y;
        synchronized (g98.c) {
            g98.h = i81.Z0(g98.h, v13Var);
        }
    }

    @Override // defpackage.kz5
    public b0a c(View view, b0a b0aVar) {
        xw8 xw8Var = (xw8) this.Y;
        ArrayList arrayList = xw8Var.b;
        yz9 yz9Var = b0aVar.a;
        lr3 lr3VarB = lr3.b(yz9Var.i(519), yz9Var.i(64));
        lr3 lr3VarB2 = lr3.b(yz9Var.j(519), yz9Var.j(64));
        if (!lr3VarB.equals(xw8Var.c) || !lr3VarB2.equals(xw8Var.d)) {
            xw8Var.c = lr3VarB;
            xw8Var.d = lr3VarB2;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                sz6 sz6Var = (sz6) arrayList.get(size);
                sz6Var.c = lr3VarB;
                sz6Var.d = lr3VarB2;
                sz6Var.c();
            }
        }
        return b0aVar;
    }

    @Override // defpackage.o65
    public Object d(Object obj, Object obj2) {
        return x32.T(new k65(((cp5) this.Y).j0, obj), (List) ((Collection) obj2));
    }

    @Override // defpackage.qk3
    public void g(rk3 rk3Var) {
        Object objR;
        j6a j6aVar = (j6a) this.Y;
        try {
            nk3 nk3VarC = rk3Var.c();
            if (nk3VarC != null) {
                ka4 ka4Var = j6aVar.c;
                ka4Var.getClass();
                ak3 ak3VarY = nk3VarC.Y();
                en0 en0Var = ak3VarY instanceof fn0 ? ((fn0) ak3VarY).a : null;
                if (en0Var != null && ((en0Var.n() == cn0.j0 || en0Var.n() == cn0.h0) && en0Var.i() == bn0.i0 && en0Var.h() == dn0.h0)) {
                    synchronized (ka4Var.Z) {
                        try {
                            objR = ((ArrayDeque) ka4Var.Y).size() >= 3 ? ka4Var.R() : null;
                            ((ArrayDeque) ka4Var.Y).addFirst(nk3VarC);
                        } finally {
                        }
                    }
                    if (objR != null) {
                        ((nk3) objR).close();
                        return;
                    }
                    return;
                }
                nk3VarC.close();
            }
        } catch (IllegalStateException unused) {
            if (o32.P(6, "CXCP")) {
                Log.e("CXCP", "Failed to acquire latest image");
            }
        }
    }

    @Override // defpackage.ue7
    public void h(long j, i86 i86Var) {
        byte b = this.X;
        ut7 ut7Var = (ut7) this.Y;
        switch (b) {
            case 4:
                tt3.u0(j, i86Var, ut7Var.c);
                break;
            default:
                tt3.v0(j, i86Var, ut7Var.c);
                break;
        }
    }
}
