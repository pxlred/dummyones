package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jd6 implements ji5 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public jd6(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static jd6 d(i86 i86Var) {
        int iM = i86Var.m();
        String strK = tj5.k(i86Var.y(i86Var.m(), StandardCharsets.US_ASCII));
        String strY = i86Var.y(i86Var.m(), StandardCharsets.UTF_8);
        int iM2 = i86Var.m();
        int iM3 = i86Var.m();
        int iM4 = i86Var.m();
        int iM5 = i86Var.m();
        int iM6 = i86Var.m();
        byte[] bArr = new byte[iM6];
        i86Var.k(bArr, 0, iM6);
        return new jd6(iM, strK, strY, iM2, iM3, iM4, iM5, bArr);
    }

    @Override // defpackage.ji5
    public final void b(vc5 vc5Var) {
        vc5Var.a(this.a, this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jd6.class != obj.getClass()) {
            return false;
        }
        jd6 jd6Var = (jd6) obj;
        return this.a == jd6Var.a && this.b.equals(jd6Var.b) && this.c.equals(jd6Var.c) && this.d == jd6Var.d && this.e == jd6Var.e && this.f == jd6Var.f && this.g == jd6Var.g && Arrays.equals(this.h, jd6Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((u06.c(u06.c((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
