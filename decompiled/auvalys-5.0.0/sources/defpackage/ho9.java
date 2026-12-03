package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ho9 implements w44 {
    public static final ho9 a = new ho9();
    public static final tv6 b = new tv6("kotlin.uuid.Uuid", rv6.q);

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        String strR = pt1Var.r();
        strR.getClass();
        int length = strR.length();
        int i = 0;
        if (length == 32) {
            long j = 0;
            while (i < 16) {
                long j2 = j << 4;
                char cCharAt = strR.charAt(i);
                if ((cCharAt >>> '\b') == 0) {
                    long j3 = w93.b[cCharAt];
                    if (j3 >= 0) {
                        j = j2 | j3;
                        i++;
                    }
                }
                aq8.m(strR, i, "a hexadecimal digit");
                throw null;
            }
            long j4 = 0;
            for (int i2 = 16; i2 < 32; i2++) {
                long j5 = j4 << 4;
                char cCharAt2 = strR.charAt(i2);
                if ((cCharAt2 >>> '\b') == 0) {
                    long j6 = w93.b[cCharAt2];
                    if (j6 >= 0) {
                        j4 = j5 | j6;
                    }
                }
                aq8.m(strR, i2, "a hexadecimal digit");
                throw null;
            }
            if (j != 0 || j4 != 0) {
                return new go9(j, j4);
            }
        } else {
            if (length != 36) {
                StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                sb.append(strR.length() <= 64 ? strR : strR.substring(0, 64).concat("..."));
                sb.append("\" of length ");
                sb.append(strR.length());
                throw new IllegalArgumentException(sb.toString());
            }
            long j7 = 0;
            while (i < 8) {
                long j8 = j7 << 4;
                char cCharAt3 = strR.charAt(i);
                if ((cCharAt3 >>> '\b') == 0) {
                    long j9 = w93.b[cCharAt3];
                    if (j9 >= 0) {
                        j7 = j8 | j9;
                        i++;
                    }
                }
                aq8.m(strR, i, "a hexadecimal digit");
                throw null;
            }
            if (strR.charAt(8) != '-') {
                aq8.m(strR, 8, "'-' (hyphen)");
                throw null;
            }
            long j10 = 0;
            for (int i3 = 9; i3 < 13; i3++) {
                long j11 = j10 << 4;
                char cCharAt4 = strR.charAt(i3);
                if ((cCharAt4 >>> '\b') == 0) {
                    long j12 = w93.b[cCharAt4];
                    if (j12 >= 0) {
                        j10 = j11 | j12;
                    }
                }
                aq8.m(strR, i3, "a hexadecimal digit");
                throw null;
            }
            if (strR.charAt(13) != '-') {
                aq8.m(strR, 13, "'-' (hyphen)");
                throw null;
            }
            long j13 = 0;
            for (int i4 = 14; i4 < 18; i4++) {
                long j14 = j13 << 4;
                char cCharAt5 = strR.charAt(i4);
                if ((cCharAt5 >>> '\b') == 0) {
                    long j15 = w93.b[cCharAt5];
                    if (j15 >= 0) {
                        j13 = j14 | j15;
                    }
                }
                aq8.m(strR, i4, "a hexadecimal digit");
                throw null;
            }
            if (strR.charAt(18) != '-') {
                aq8.m(strR, 18, "'-' (hyphen)");
                throw null;
            }
            long j16 = 0;
            for (int i5 = 19; i5 < 23; i5++) {
                long j17 = j16 << 4;
                char cCharAt6 = strR.charAt(i5);
                if ((cCharAt6 >>> '\b') == 0) {
                    long j18 = w93.b[cCharAt6];
                    if (j18 >= 0) {
                        j16 = j17 | j18;
                    }
                }
                aq8.m(strR, i5, "a hexadecimal digit");
                throw null;
            }
            if (strR.charAt(23) != '-') {
                aq8.m(strR, 23, "'-' (hyphen)");
                throw null;
            }
            long j19 = 0;
            for (int i6 = 24; i6 < 36; i6++) {
                long j20 = j19 << 4;
                char cCharAt7 = strR.charAt(i6);
                if ((cCharAt7 >>> '\b') == 0) {
                    long j21 = w93.b[cCharAt7];
                    if (j21 >= 0) {
                        j19 = j20 | j21;
                    }
                }
                aq8.m(strR, i6, "a hexadecimal digit");
                throw null;
            }
            long j22 = (j7 << 32) | (j10 << 16) | j13;
            long j23 = (j16 << 48) | j19;
            if (j22 != 0 || j23 != 0) {
                return new go9(j22, j23);
            }
        }
        return go9.Z;
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        go9 go9Var = (go9) obj;
        go9Var.getClass();
        ep8Var.v(go9Var.toString());
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return b;
    }
}
