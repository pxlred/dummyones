package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lv9 {
    public final int a;
    public final int b;
    public final sm3 c;
    public final String d;

    public lv9(int i, int i2, sm3 sm3Var, String str) {
        this.a = i;
        this.b = i2;
        this.c = sm3Var;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv9)) {
            return false;
        }
        lv9 lv9Var = (lv9) obj;
        return this.a == lv9Var.a && this.b == lv9Var.b && this.c == lv9Var.c && this.d.equals(lv9Var.d);
    }

    public final int hashCode() {
        int iD = fo0.d(this.b, Integer.hashCode(this.a) * 31, 31);
        sm3 sm3Var = this.c;
        return this.d.hashCode() + ((iD + (sm3Var != null ? sm3Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("ViewfinderSurfaceRequest(width=", this.a, ", height=", this.b, ", implementationMode=");
        sbU.append(this.c);
        sbU.append(", requestId=");
        sbU.append(this.d);
        sbU.append(")");
        return sbU.toString();
    }
}
