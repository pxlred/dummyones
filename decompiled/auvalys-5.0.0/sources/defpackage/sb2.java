package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sb2 {
    public static final sb2 c = new sb2(0, 0);
    public static final sb2 d = new sb2(1, 8);
    public static final sb2 e = new sb2(3, 10);
    public static final sb2 f = new sb2(4, 10);
    public static final sb2 g = new sb2(5, 10);
    public static final sb2 h = new sb2(6, 10);
    public static final sb2 i = new sb2(6, 8);
    public final int a;
    public final int b;

    public sb2(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    public final boolean a() {
        int i2;
        return b() && (i2 = this.a) != 1 && i2 != 1001 && this.b == 10;
    }

    public final boolean b() {
        int i2 = this.a;
        return (i2 == 0 || i2 == 2 || this.b == 0) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sb2) {
            sb2 sb2Var = (sb2) obj;
            if (this.a == sb2Var.a && this.b == sb2Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DynamicRange@");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("{encoding=");
        int i2 = this.a;
        if (i2 != 1001) {
            switch (i2) {
                case 0:
                    str = "UNSPECIFIED";
                    break;
                case 1:
                    str = "SDR";
                    break;
                case 2:
                    str = "HDR_UNSPECIFIED";
                    break;
                case 3:
                    str = "HLG";
                    break;
                case 4:
                    str = "HDR10";
                    break;
                case 5:
                    str = "HDR10_PLUS";
                    break;
                case 6:
                    str = "DOLBY_VISION";
                    break;
                case 7:
                    str = "HLG_SMPTE_2094_50";
                    break;
                case 8:
                    str = "HDR10_SMPTE_2094_50";
                    break;
                case 9:
                    str = "HDR10_PLUS_SMPTE_2094_50";
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    str = "DOLBY_VISION_SMPTE_2094_50";
                    break;
                default:
                    str = "<Unknown>";
                    break;
            }
        } else {
            str = "SDR_SMPTE_2094_50";
        }
        sb.append(str);
        sb.append(", bitDepth=");
        return u06.p(sb, this.b, "}");
    }
}
