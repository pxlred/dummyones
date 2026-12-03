package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ki3 implements ji5 {
    public final byte[] a;
    public final String b;
    public final String c;

    public ki3(String str, String str2, byte[] bArr) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.ji5
    public final void b(vc5 vc5Var) {
        String str = this.b;
        if (str != null) {
            vc5Var.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ki3.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((ki3) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return u06.p(um2.o("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
