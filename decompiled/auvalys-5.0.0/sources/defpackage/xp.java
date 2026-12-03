package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xp extends oi3 {
    public final String b;
    public final String c;
    public final int d;
    public final byte[] e;

    public xp(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override // defpackage.ji5
    public final void b(vc5 vc5Var) {
        vc5Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xp.class != obj.getClass()) {
            return false;
        }
        xp xpVar = (xp) obj;
        return this.d == xpVar.d && this.b.equals(xpVar.b) && Objects.equals(this.c, xpVar.c) && Arrays.equals(this.e, xpVar.e);
    }

    public final int hashCode() {
        int iC = u06.c((527 + this.d) * 31, 31, this.b);
        String str = this.c;
        return Arrays.hashCode(this.e) + ((iC + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.oi3
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
