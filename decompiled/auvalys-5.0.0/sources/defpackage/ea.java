package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ea {
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public final long a;
    public final int b;
    public final int c;
    public final Uri[] d;
    public final fc5[] e;
    public final int[] f;
    public final long[] g;
    public final String[] h;
    public final fa[] i;
    public final long j;
    public final boolean k;
    public final boolean l;

    static {
        String str = ao9.a;
        m = Integer.toString(0, 36);
        n = Integer.toString(1, 36);
        o = Integer.toString(2, 36);
        p = Integer.toString(3, 36);
        q = Integer.toString(4, 36);
        r = Integer.toString(5, 36);
        s = Integer.toString(6, 36);
        t = Integer.toString(7, 36);
        u = Integer.toString(8, 36);
        v = Integer.toString(9, 36);
        w = Integer.toString(10, 36);
        x = Integer.toString(11, 36);
    }

    public ea(long j, int i, int i2, int[] iArr, fc5[] fc5VarArr, long[] jArr, long j2, boolean z, String[] strArr, fa[] faVarArr, boolean z2) {
        Uri uri;
        int i3 = 0;
        w02.A(iArr.length == fc5VarArr.length);
        w02.A(iArr.length == faVarArr.length);
        this.a = j;
        this.b = i;
        this.c = i2;
        this.f = iArr;
        this.e = fc5VarArr;
        this.g = jArr;
        this.j = j2;
        this.k = z;
        this.d = new Uri[fc5VarArr.length];
        while (true) {
            Uri[] uriArr = this.d;
            if (i3 >= uriArr.length) {
                this.h = strArr;
                this.i = faVarArr;
                this.l = z2;
                return;
            }
            fc5 fc5Var = fc5VarArr[i3];
            if (fc5Var == null) {
                uri = null;
            } else {
                bc5 bc5Var = fc5Var.b;
                bc5Var.getClass();
                uri = bc5Var.a;
            }
            uriArr[i3] = uri;
            i3++;
        }
    }

    public final int a(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.f;
            if (i3 >= iArr.length || this.k || (i2 = iArr[i3]) == 0 || i2 == 1) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ea.class != obj.getClass()) {
            return false;
        }
        ea eaVar = (ea) obj;
        return this.a == eaVar.a && this.b == eaVar.b && this.c == eaVar.c && Arrays.equals(this.e, eaVar.e) && Arrays.equals(this.f, eaVar.f) && Arrays.equals(this.g, eaVar.g) && this.j == eaVar.j && this.k == eaVar.k && Arrays.equals(this.h, eaVar.h) && Arrays.equals(this.i, eaVar.i) && this.l == eaVar.l;
    }

    public final int hashCode() {
        int i = ((this.b * 31) + this.c) * 31;
        long j = this.a;
        int iHashCode = (Arrays.hashCode(this.g) + ((Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((i + ((int) (j ^ (j >>> 32)))) * 31)) * 31)) * 31)) * 31;
        long j2 = this.j;
        return ((Arrays.hashCode(this.i) + ((((((iHashCode + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.k ? 1 : 0)) * 31) + Arrays.hashCode(this.h)) * 31)) * 31) + (this.l ? 1 : 0);
    }
}
