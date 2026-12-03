package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nk5 {
    public final gl5 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ z44 e;

    public nk5(z44 z44Var, gl5 gl5Var, int i, int i2, int i3) {
        this.e = z44Var;
        this.a = gl5Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        gl5 gl5Var = this.a;
        gl5 gl5Var2 = gl5.BYTE;
        int i = this.d;
        if (gl5Var != gl5Var2) {
            return i;
        }
        eq2 eq2Var = (eq2) this.e.h0;
        bc2 bc2Var = (bc2) eq2Var.Z;
        String str = (String) eq2Var.Y;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(bc2Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        gl5 gl5Var = this.a;
        sb.append(gl5Var);
        sb.append('(');
        eq2 eq2Var = (eq2) this.e.h0;
        if (gl5Var == gl5.ECI) {
            bc2 bc2Var = (bc2) eq2Var.Z;
            sb.append(bc2Var.a[this.c].charset().displayName());
        } else {
            String str = (String) eq2Var.Y;
            int i = this.d;
            int i2 = this.b;
            String strSubstring = str.substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < strSubstring.length(); i3++) {
                if (strSubstring.charAt(i3) < ' ' || strSubstring.charAt(i3) > '~') {
                    sb2.append('.');
                } else {
                    sb2.append(strSubstring.charAt(i3));
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}
