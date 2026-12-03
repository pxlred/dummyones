package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xa4 {
    public final h13 a;
    public eq2 c;
    public int f;
    public final z44 b = new z44((byte) 11);
    public int d = -1;
    public int e = -1;

    public xa4(h13 h13Var) {
        this.a = h13Var;
    }

    public final wa4 a(int i, long j, boolean z, h13 h13Var) {
        eq2 eq2Var = this.c;
        if (eq2Var == null) {
            return sa2.a;
        }
        tu6 tu6Var = (tu6) eq2Var.h0;
        boolean z2 = tu6Var instanceof ok;
        su6 su6Var = new su6(eq2Var, i, this.b, h13Var);
        su6Var.d = new qi1(j);
        if (!z2) {
            tu6Var.a(su6Var);
        } else if (z) {
            ok okVar = (ok) tu6Var;
            okVar.Y.add(new vv6(1, su6Var));
            if (!okVar.Z) {
                okVar.Z = true;
                okVar.X.post(okVar);
            }
        } else {
            ok okVar2 = (ok) tu6Var;
            okVar2.Y.add(new vv6(0, su6Var));
            if (!okVar2.Z) {
                okVar2.Z = true;
                okVar2.X.post(okVar2);
            }
        }
        eh9.J0("compose:lazy:schedule_prefetch:index", i);
        return su6Var;
    }
}
