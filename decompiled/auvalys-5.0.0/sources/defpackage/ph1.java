package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ph1 {
    public static final ph1 e;
    public static final ph1 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        g21 g21Var = g21.r;
        g21 g21Var2 = g21.s;
        g21 g21Var3 = g21.t;
        g21 g21Var4 = g21.l;
        g21 g21Var5 = g21.n;
        g21 g21Var6 = g21.m;
        g21 g21Var7 = g21.o;
        g21 g21Var8 = g21.q;
        g21 g21Var9 = g21.p;
        g21[] g21VarArr = {g21Var, g21Var2, g21Var3, g21Var4, g21Var5, g21Var6, g21Var7, g21Var8, g21Var9};
        g21[] g21VarArr2 = {g21Var, g21Var2, g21Var3, g21Var4, g21Var5, g21Var6, g21Var7, g21Var8, g21Var9, g21.j, g21.k, g21.h, g21.i, g21.f, g21.g, g21.e};
        oh1 oh1Var = new oh1();
        oh1Var.b((g21[]) Arrays.copyOf(g21VarArr, 9));
        bb9 bb9Var = bb9.TLS_1_3;
        bb9 bb9Var2 = bb9.TLS_1_2;
        oh1Var.d(bb9Var, bb9Var2);
        oh1Var.Z = true;
        oh1Var.a();
        oh1 oh1Var2 = new oh1();
        oh1Var2.b((g21[]) Arrays.copyOf(g21VarArr2, 16));
        oh1Var2.d(bb9Var, bb9Var2);
        oh1Var2.Z = true;
        e = oh1Var2.a();
        oh1 oh1Var3 = new oh1();
        oh1Var3.b((g21[]) Arrays.copyOf(g21VarArr2, 16));
        oh1Var3.d(bb9Var, bb9Var2, bb9.TLS_1_1, bb9.TLS_1_0);
        oh1Var3.Z = true;
        oh1Var3.a();
        f = new ph1(false, false, null, null);
    }

    public ph1(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(g21.b.m(str));
        }
        return i81.s1(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !zn9.j(strArr, sSLSocket.getEnabledProtocols(), ks5.Y)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || zn9.j(strArr2, sSLSocket.getEnabledCipherSuites(), g21.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(un9.c(str));
        }
        return i81.s1(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ph1)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ph1 ph1Var = (ph1) obj;
        boolean z = ph1Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, ph1Var.c) && Arrays.equals(this.d, ph1Var.d) && this.b == ph1Var.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
