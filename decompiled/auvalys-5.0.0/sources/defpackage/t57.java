package defpackage;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Build;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t57 extends b08 {
    public final List c;
    public final List d;
    public final long e;
    public final float f;

    public t57(List list, List list2, long j, float f) {
        this.c = list;
        this.d = list2;
        this.e = j;
        this.f = f;
    }

    @Override // defpackage.b08
    public final Shader b(long j) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j2 = this.e;
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            long jV = w02.V(j);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jV >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jV & 4294967295L));
        } else {
            int i = (int) (j2 >> 32);
            if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
                i = (int) (j >> 32);
            }
            fIntBitsToFloat = Float.intBitsToFloat(i);
            int i2 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
                i2 = (int) (j & 4294967295L);
            }
            fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        }
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
        float fB = this.f;
        if (fB == Float.POSITIVE_INFINITY) {
            fB = f68.b(j) / 2.0f;
        }
        float f = fB;
        List list = this.c;
        List list2 = this.d;
        y06.n0(list, list2);
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 29) {
            int size = list.size();
            long[] jArr = new long[size];
            while (i3 < size) {
                jArr[i3] = l6a.F(((p81) list.get(i3)).a);
                i3++;
            }
            return p53.a.b(jFloatToRawIntBits, f, jArr, list2 != null ? i81.p1(list2) : null, 0);
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits));
        int size2 = list.size();
        int[] iArr = new int[size2];
        while (i3 < size2) {
            iArr[i3] = k75.v0(((p81) list.get(i3)).a);
            i3++;
        }
        return new RadialGradient(fIntBitsToFloat3, fIntBitsToFloat4, f, iArr, y06.X(list2, list), s38.b1(0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t57)) {
            return false;
        }
        t57 t57Var = (t57) obj;
        return this.c.equals(t57Var.c) && tt3.o0(this.d, t57Var.d) && dy5.c(this.e, t57Var.e) && this.f == t57Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        List list = this.d;
        return Integer.hashCode(0) + yf9.b(this.f, wl1.c(this.e, (iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        long j = this.e;
        String str = "";
        String strN = (9223372034707292159L & j) != 9205357640488583168L ? u06.n("center=", dy5.h(j), ", ") : "";
        float f = this.f;
        if ((Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040) {
            str = "radius=" + f + ", ";
        }
        String strF = tm8.f(0);
        StringBuilder sb = new StringBuilder("RadialGradient(colors=");
        sb.append(this.c);
        sb.append(", stops=");
        sb.append(this.d);
        sb.append(", ");
        um2.v(sb, strN, str, "tileMode=", strF);
        sb.append(")");
        return sb.toString();
    }
}
