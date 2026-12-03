package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ut7 {
    public final /* synthetic */ byte a;
    public final List b;
    public final vc9[] c;
    public final o80 d;

    public ut7(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new vc9[list.size()];
                o80 o80Var = new o80(new dp5(this, (byte) 12));
                this.d = o80Var;
                o80Var.f(3);
                break;
            default:
                this.b = list;
                this.c = new vc9[list.size()];
                this.d = new o80(new dp5(this, (byte) 4));
                break;
        }
    }

    public void a(long j, i86 i86Var) {
        if (i86Var.a() < 9) {
            return;
        }
        int iM = i86Var.m();
        int iM2 = i86Var.m();
        int iA = i86Var.A();
        if (iM == 434 && iM2 == 1195456820 && iA == 3) {
            this.d.a(j, i86Var);
        }
    }

    public final void b(fn2 fn2Var, pg9 pg9Var) {
        byte b = this.a;
        List list = this.b;
        vc9[] vc9VarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < vc9VarArr.length; i++) {
                    pg9Var.a();
                    pg9Var.b();
                    vc9 vc9VarE = fn2Var.E(pg9Var.d, 3);
                    jx2 jx2Var = (jx2) list.get(i);
                    String str = jx2Var.o;
                    w02.C("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = jx2Var.a;
                    if (str2 == null) {
                        pg9Var.b();
                        str2 = pg9Var.e;
                    }
                    ix2 ix2Var = new ix2();
                    ix2Var.a = str2;
                    ix2Var.m = tj5.k("video/mp2t");
                    ix2Var.n = tj5.k(str);
                    ix2Var.e = jx2Var.e;
                    ix2Var.d = jx2Var.d;
                    ix2Var.K = jx2Var.L;
                    ix2Var.q = jx2Var.r;
                    fo0.v(ix2Var, vc9VarE);
                    vc9VarArr[i] = vc9VarE;
                }
                break;
            default:
                for (int i2 = 0; i2 < vc9VarArr.length; i2++) {
                    pg9Var.a();
                    pg9Var.b();
                    vc9 vc9VarE2 = fn2Var.E(pg9Var.d, 3);
                    jx2 jx2Var2 = (jx2) list.get(i2);
                    String str3 = jx2Var2.o;
                    w02.C("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    ix2 ix2Var2 = new ix2();
                    pg9Var.b();
                    ix2Var2.a = pg9Var.e;
                    ix2Var2.m = tj5.k("video/mp2t");
                    ix2Var2.n = tj5.k(str3);
                    ix2Var2.e = jx2Var2.e;
                    ix2Var2.d = jx2Var2.d;
                    ix2Var2.K = jx2Var2.L;
                    ix2Var2.q = jx2Var2.r;
                    fo0.v(ix2Var2, vc9VarE2);
                    vc9VarArr[i2] = vc9VarE2;
                }
                break;
        }
    }
}
