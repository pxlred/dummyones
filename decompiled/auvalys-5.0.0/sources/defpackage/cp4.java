package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cp4 {
    public static final bp4 Companion = new bp4();
    public final String a;
    public final String b;

    public /* synthetic */ cp4(String str, int i, String str2) {
        this.a = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp4)) {
            return false;
        }
        cp4 cp4Var = (cp4) obj;
        return tt3.o0(this.a, cp4Var.a) && tt3.o0(this.b, cp4Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return u06.o("LiveHostInfo(username=", this.a, ", name=", this.b, ")");
    }

    public cp4() {
        this.a = null;
        this.b = "";
    }
}
