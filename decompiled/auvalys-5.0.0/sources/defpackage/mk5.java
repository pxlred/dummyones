package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mk5 {
    public final gl5 a;
    public final int b;
    public final int c;
    public final int d;
    public final mk5 e;
    public final int f;

    public mk5(eq2 eq2Var, gl5 gl5Var, int i, int i2, int i3, mk5 mk5Var, np9 np9Var) {
        this.a = gl5Var;
        this.b = i;
        gl5 gl5Var2 = gl5.BYTE;
        int i4 = (gl5Var == gl5Var2 || mk5Var == null) ? i2 : mk5Var.c;
        this.c = i4;
        this.d = i3;
        this.e = mk5Var;
        boolean z = false;
        int iA = mk5Var != null ? mk5Var.f : 0;
        if ((gl5Var == gl5Var2 && mk5Var == null && i4 != 0) || (mk5Var != null && i4 != mk5Var.c)) {
            z = true;
        }
        iA = (mk5Var == null || gl5Var != mk5Var.a || z) ? iA + gl5Var.a(np9Var) + 4 : iA;
        int iOrdinal = gl5Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                iA += i3 != 1 ? 11 : 6;
            } else if (iOrdinal == 4) {
                iA += ((String) eq2Var.Y).substring(i, i3 + i).getBytes(((bc2) eq2Var.Z).a[i2].charset()).length * 8;
                if (z) {
                    iA += 12;
                }
            } else if (iOrdinal == 6) {
                iA += 13;
            }
        } else {
            iA += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = iA;
    }
}
