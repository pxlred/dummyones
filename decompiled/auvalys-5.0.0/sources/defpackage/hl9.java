package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hl9 extends oi3 {
    public final String b;
    public final String c;

    public hl9(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hl9.class != obj.getClass()) {
            return false;
        }
        hl9 hl9Var = (hl9) obj;
        return this.a.equals(hl9Var.a) && Objects.equals(this.b, hl9Var.b) && this.c.equals(hl9Var.c);
    }

    public final int hashCode() {
        int iC = u06.c(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((iC + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.oi3
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
