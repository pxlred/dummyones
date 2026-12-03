package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k54 {
    public static final k54 e = new k54(0, 0, 0, 127);
    public final int a;
    public final Boolean b;
    public final int c;
    public final int d;

    public k54(int i, int i2, int i3, int i4) {
        Boolean bool = Boolean.FALSE;
        i = (i4 & 1) != 0 ? -1 : i;
        bool = (i4 & 2) != 0 ? null : bool;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? -1 : i3;
        this.a = i;
        this.b = bool;
        this.c = i2;
        this.d = i3;
    }

    public final ol3 a(boolean z) {
        int i = this.a;
        j54 j54Var = new j54(i);
        if (i == -1) {
            j54Var = null;
        }
        int i2 = j54Var != null ? j54Var.a : 0;
        Boolean bool = this.b;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i3 = this.c;
        l54 l54Var = new l54(i3);
        if (i3 == 0) {
            l54Var = null;
        }
        int i4 = l54Var != null ? l54Var.a : 1;
        int i5 = this.d;
        nl3 nl3Var = i5 != -1 ? new nl3(i5) : null;
        return new ol3(z, i2, zBooleanValue, i4, nl3Var != null ? nl3Var.a : 1, vw4.Z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k54)) {
            return false;
        }
        k54 k54Var = (k54) obj;
        return this.a == k54Var.a && tt3.o0(this.b, k54Var.b) && this.c == k54Var.c && this.d == k54Var.d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Boolean bool = this.b;
        return fo0.d(this.d, fo0.d(this.c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 29791);
    }

    public final String toString() {
        String strA = j54.a(this.a);
        String strA2 = l54.a(this.c);
        String strA3 = nl3.a(this.d);
        StringBuilder sb = new StringBuilder("KeyboardOptions(capitalization=");
        sb.append(strA);
        sb.append(", autoCorrectEnabled=");
        sb.append(this.b);
        sb.append(", keyboardType=");
        return um2.l(sb, strA2, ", imeAction=", strA3, ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)");
    }
}
