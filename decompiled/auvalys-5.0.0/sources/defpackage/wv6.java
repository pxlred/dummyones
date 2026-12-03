package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wv6 extends oi3 {
    public final String b;
    public final byte[] c;

    public wv6(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wv6.class != obj.getClass()) {
            return false;
        }
        wv6 wv6Var = (wv6) obj;
        return this.b.equals(wv6Var.b) && Arrays.equals(this.c, wv6Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + u06.c(527, 31, this.b);
    }

    @Override // defpackage.oi3
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
