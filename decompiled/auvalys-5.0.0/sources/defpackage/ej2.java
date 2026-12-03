package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ej2 implements ji5 {
    public static final jx2 g;
    public static final jx2 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        ix2 ix2Var = new ix2();
        ix2Var.n = tj5.k("application/id3");
        g = new jx2(ix2Var);
        ix2 ix2Var2 = new ix2();
        ix2Var2.n = tj5.k("application/x-scte35");
        h = new jx2(ix2Var2);
    }

    public ej2(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // defpackage.ji5
    public final jx2 a() {
        switch (this.a) {
            case "urn:scte:scte35:2014:bin":
                return h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return g;
            default:
                return null;
        }
    }

    @Override // defpackage.ji5
    public final byte[] c() {
        if (a() != null) {
            return this.e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ej2.class != obj.getClass()) {
            return false;
        }
        ej2 ej2Var = (ej2) obj;
        return this.c == ej2Var.c && this.d == ej2Var.d && this.a.equals(ej2Var.a) && this.b.equals(ej2Var.b) && Arrays.equals(this.e, ej2Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int iC = u06.c(u06.c(527, 31, this.a), 31, this.b);
        long j = this.c;
        int i2 = (iC + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int iHashCode = Arrays.hashCode(this.e) + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        this.f = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }
}
