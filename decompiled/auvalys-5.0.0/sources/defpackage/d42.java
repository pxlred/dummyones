package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d42 {
    public final c42 a;

    static {
        new d42("", 0, 0);
    }

    public d42(String str, int i, int i2) {
        this.a = new c42(str, i, i2);
    }

    public static d42 a(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        String string;
        if (z) {
            int i7 = i / 2;
            int i8 = i2 / 2;
            StringBuilder sbU = u06.u("M0,", i8, " A", i7, ",");
            u06.v(i8, i, " 0 1,1 ", ",", sbU);
            u06.v(i8, i7, " A", ",", sbU);
            sbU.append(i8);
            sbU.append(" 0 1,1 0,");
            sbU.append(i8);
            sbU.append(" Z");
            string = sbU.toString();
        } else {
            StringBuilder sb = new StringBuilder("M ");
            int iMin = Math.min(i / 2, i2 / 2);
            int iMin2 = Math.min(iMin, i3);
            int iMin3 = Math.min(iMin, i4);
            int iMin4 = Math.min(iMin, i5);
            int iMin5 = Math.min(iMin, i6);
            sb.append(iMin2);
            sb.append(",0 L ");
            sb.append(i - iMin3);
            sb.append(",0");
            if (iMin3 > 0) {
                wl1.s(iMin3, iMin3, " A ", ",", sb);
                wl1.s(i, iMin3, " 0 0,1 ", ",", sb);
            }
            sb.append(" L ");
            sb.append(i);
            sb.append(",");
            sb.append(i2 - iMin4);
            if (iMin4 > 0) {
                wl1.s(iMin4, iMin4, " A ", ",", sb);
                sb.append(" 0 0,1 ");
                sb.append(i - iMin4);
                sb.append(",");
                sb.append(i2);
            }
            wl1.s(iMin5, i2, " L ", ",", sb);
            if (iMin5 > 0) {
                wl1.s(iMin5, iMin5, " A ", ",", sb);
                sb.append(" 0 0,1 0,");
                sb.append(i2 - iMin5);
            }
            if (iMin2 > 0) {
                wl1.s(iMin2, iMin2, " L 0,", " A ", sb);
                wl1.s(iMin2, iMin2, ",", " 0 0,1 ", sb);
                sb.append(",0");
            }
            sb.append(" Z");
            string = sb.toString();
        }
        return new d42(string, i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d42) {
            return this.a.equals(((d42) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
