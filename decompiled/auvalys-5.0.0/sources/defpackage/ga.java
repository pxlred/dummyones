package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ga {
    public static final ga f = new ga(new ea[0], 0, -9223372036854775807L, 0);
    public static final ea g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public final int a;
    public final long b;
    public final long c;
    public final int d;
    public final ea[] e;

    static {
        ea eaVar = new ea(0L, -1, -1, new int[0], new fc5[0], new long[0], 0L, false, new String[0], new fa[0], false);
        int[] iArr = eaVar.f;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = eaVar.g;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        fc5[] fc5VarArr = (fc5[]) Arrays.copyOf(eaVar.e, 0);
        String[] strArr = (String[]) Arrays.copyOf(eaVar.h, 0);
        fa[] faVarArr = eaVar.i;
        g = new ea(eaVar.a, 0, eaVar.c, iArrCopyOf, fc5VarArr, jArrCopyOf, eaVar.j, eaVar.k, strArr, (fa[]) Arrays.copyOf(faVarArr, Math.max(0, faVarArr.length)), eaVar.l);
        String str = ao9.a;
        h = Integer.toString(1, 36);
        i = Integer.toString(2, 36);
        j = Integer.toString(3, 36);
        k = Integer.toString(4, 36);
    }

    public ga(ea[] eaVarArr, long j2, long j3, int i2) {
        this.b = j2;
        this.c = j3;
        this.a = eaVarArr.length + i2;
        this.e = eaVarArr;
        this.d = i2;
    }

    public final ea a(int i2) {
        int i3 = this.d;
        return i2 < i3 ? g : this.e[i2 - i3];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ga.class != obj.getClass()) {
            return false;
        }
        ga gaVar = (ga) obj;
        return this.a == gaVar.a && this.b == gaVar.b && this.c == gaVar.c && this.d == gaVar.d && Arrays.equals(this.e, gaVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + (((((((this.a * 961) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + this.d) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb.append(this.b);
        sb.append(", adGroups=[");
        int i2 = 0;
        while (true) {
            ea[] eaVarArr = this.e;
            if (i2 >= eaVarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=");
            sb.append(eaVarArr[i2].a);
            sb.append(", ads=[");
            for (int i3 = 0; i3 < eaVarArr[i2].f.length; i3++) {
                sb.append("ad(state=");
                int i4 = eaVarArr[i2].f[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append('S');
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(eaVarArr[i2].g[i3]);
                sb.append(')');
                if (i3 < eaVarArr[i2].f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < eaVarArr.length - 1) {
                sb.append(", ");
            }
            i2++;
        }
    }
}
