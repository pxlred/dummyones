package defpackage;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w75 implements ji5 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public w75(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                w02.A(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                w02.A(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                w02.A(z);
                break;
            case "auxiliary.tracks.map":
                w02.A(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    public final ArrayList d() {
        w02.K("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(bArr[i + 2]));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w75.class == obj.getClass()) {
            w75 w75Var = (w75) obj;
            if (this.a.equals(w75Var.a) && Arrays.equals(this.b, w75Var.b) && this.c == w75Var.c && this.d == w75Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + u06.c(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String string;
        boolean z;
        int i = this.d;
        if (i != 0) {
            if (i == 1) {
                string = ao9.o(this.b);
            } else if (i == 23) {
                string = String.valueOf(Float.intBitsToFloat(i52.u(this.b)));
            } else if (i == 67) {
                string = String.valueOf(i52.u(this.b));
            } else if (i == 75) {
                string = String.valueOf(Byte.toUnsignedInt(this.b[0]));
            } else if (i != 78) {
                byte[] bArr = this.b;
                String str = ao9.a;
                w90 w90Var = y90.d;
                y90 w90Var2 = w90Var.c;
                if (w90Var2 == null) {
                    v90 v90Var = w90Var.a;
                    char[] cArr = v90Var.b;
                    int length = cArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        if (s38.L0(cArr[i2])) {
                            int length2 = cArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    z = false;
                                    break;
                                }
                                char c = cArr[i3];
                                if (c >= 'a' && c <= 'z') {
                                    z = true;
                                    break;
                                }
                                i3++;
                            }
                            w02.K("Cannot call lowerCase() on a mixed-case alphabet", !z);
                            char[] cArr2 = new char[cArr.length];
                            for (int i4 = 0; i4 < cArr.length; i4++) {
                                char c2 = cArr[i4];
                                if (s38.L0(c2)) {
                                    c2 = (char) (c2 ^ ' ');
                                }
                                cArr2[i4] = c2;
                            }
                            v90 v90Var2 = new v90(u06.s(new StringBuilder(), v90Var.a, ".lowerCase()"), cArr2);
                            if (v90Var.h) {
                                byte[] bArr2 = v90Var2.g;
                                if (v90Var2.h) {
                                    v90Var = v90Var2;
                                } else {
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length);
                                    for (int i5 = 65; i5 <= 90; i5++) {
                                        int i6 = i5 | 32;
                                        byte b = bArr2[i5];
                                        byte b2 = bArr2[i6];
                                        if (b == -1) {
                                            bArrCopyOf[i5] = b2;
                                        } else {
                                            char c3 = (char) i5;
                                            char c4 = (char) i6;
                                            if (!(b2 == -1)) {
                                                qi0.p(qp8.g("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c3), Character.valueOf(c4)));
                                                return null;
                                            }
                                            bArrCopyOf[i6] = b;
                                        }
                                    }
                                    v90Var = new v90(u06.s(new StringBuilder(), v90Var2.a, ".ignoreCase()"), v90Var2.b, bArrCopyOf, true);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                    w90Var2 = v90Var == w90Var.a ? w90Var : new w90(v90Var);
                    w90Var.c = w90Var2;
                }
                int length3 = bArr.length;
                w02.I(0, length3, bArr.length);
                v90 v90Var3 = w90Var2.a;
                int i7 = v90Var3.e;
                int i8 = v90Var3.f;
                RoundingMode roundingMode = RoundingMode.CEILING;
                StringBuilder sb = new StringBuilder(o32.A(length3, i8) * i7);
                try {
                    w90Var2.b(sb, bArr, length3);
                    string = sb.toString();
                } catch (IOException e) {
                    throw new AssertionError(e);
                }
            } else {
                string = String.valueOf(new i86(this.b).G());
            }
        } else if (this.a.equals("auxiliary.tracks.map")) {
            ArrayList arrayListD = d();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("track types = ");
            new ln0(String.valueOf(','), (byte) 3).a(sb2, arrayListD.iterator());
            string = sb2.toString();
        }
        return "mdta: key=" + this.a + ", value=" + string;
    }
}
