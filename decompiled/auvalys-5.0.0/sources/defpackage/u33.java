package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u33 extends oi3 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public u33(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u33.class != obj.getClass()) {
            return false;
        }
        u33 u33Var = (u33) obj;
        return Objects.equals(this.b, u33Var.b) && this.c.equals(u33Var.c) && this.d.equals(u33Var.d) && Arrays.equals(this.e, u33Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + u06.c(u06.c((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // defpackage.oi3
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
