package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cs3 implements w44 {
    public static final cs3 a = new cs3();
    public static final tv6 b = new tv6("kotlin.time.Instant", rv6.q);

    /* JADX WARN: Removed duplicated region for block: B:196:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0482  */
    @Override // defpackage.w44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(pt1 pt1Var) {
        int i;
        bs3 bs3VarD0;
        int i2;
        int iE;
        int i3;
        char cCharAt;
        char cCharAt2;
        yr3 yr3Var = yr3.Z;
        String strR = pt1Var.r();
        strR.getClass();
        byte b2 = 27;
        if (strR.length() == 0) {
            bs3VarD0 = new yq3("An empty string is not a valid Instant", strR, (byte) 27);
        } else {
            char cCharAt3 = strR.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i4 = i;
            while (i4 < strR.length() && '0' <= (cCharAt2 = strR.charAt(i4)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (strR.charAt(i4) - '0');
                i4++;
            }
            int i5 = i4 - i;
            if (i5 > 10) {
                bs3VarD0 = sg0.e0(strR, "Expected at most 10 digits for the year number, got " + i5 + " digits");
            } else if (i5 == 10 && strR.charAt(i) >= '2') {
                bs3VarD0 = sg0.e0(strR, "Expected at most 9 digits for the year number or year 1000000000, got " + i5 + " digits");
            } else if (i5 < 4) {
                bs3VarD0 = sg0.e0(strR, "The year number must be padded to 4 digits, got " + i5 + " digits");
            } else if (cCharAt3 == '+' && i5 == 4) {
                bs3VarD0 = sg0.e0(strR, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (cCharAt3 != ' ' || i5 == 4) {
                if (cCharAt3 == '-') {
                    iCharAt = -iCharAt;
                }
                int i6 = i4 + 16;
                if (strR.length() < i6) {
                    bs3VarD0 = sg0.e0(strR, "The input string is too short");
                } else {
                    yq3 yq3VarD0 = sg0.d0(i4, new sc3((byte) 23), strR, "'-'");
                    if (yq3VarD0 == null) {
                        bs3VarD0 = sg0.d0(i4 + 3, new sc3((byte) 24), strR, "'-'");
                        if (bs3VarD0 == null && (bs3VarD0 = sg0.d0(i4 + 6, new sc3((byte) 25), strR, "'T' or 't'")) == null && (bs3VarD0 = sg0.d0(i4 + 9, new sc3((byte) 26), strR, "':'")) == null && (bs3VarD0 = sg0.d0(i4 + 12, new sc3(b2), strR, "':'")) == null) {
                            int[] iArr = sg0.l;
                            int i7 = 0;
                            while (true) {
                                byte b3 = 28;
                                if (i7 < 10) {
                                    yq3VarD0 = sg0.d0(iArr[i7] + i4, new sc3(b3), strR, "an ASCII digit");
                                    if (yq3VarD0 != null) {
                                        break;
                                    }
                                    i7++;
                                } else {
                                    int iF0 = sg0.f0(i4 + 1, strR);
                                    int iF02 = sg0.f0(i4 + 4, strR);
                                    int iF03 = sg0.f0(i4 + 7, strR);
                                    int iF04 = sg0.f0(i4 + 10, strR);
                                    int iF05 = sg0.f0(i4 + 13, strR);
                                    int i8 = i4 + 15;
                                    if (strR.charAt(i8) == '.') {
                                        i8 = i6;
                                        int iCharAt2 = 0;
                                        while (i8 < strR.length() && '0' <= (cCharAt = strR.charAt(i8)) && cCharAt < ':') {
                                            iCharAt2 = (iCharAt2 * 10) + (strR.charAt(i8) - '0');
                                            i8++;
                                        }
                                        int i9 = i8 - i6;
                                        if (1 > i9 || i9 >= 10) {
                                            bs3VarD0 = sg0.e0(strR, "1..9 digits are supported for the fraction of the second, got " + i9 + " digits");
                                        } else {
                                            i2 = iCharAt2 * sg0.k[9 - i9];
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                    if (i8 >= strR.length()) {
                                        bs3VarD0 = sg0.e0(strR, "The UTC offset at the end of the string is missing");
                                    } else {
                                        char cCharAt4 = strR.charAt(i8);
                                        if (cCharAt4 == '+' || cCharAt4 == '-') {
                                            int length = strR.length() - i8;
                                            if (length > 9) {
                                                bs3VarD0 = sg0.e0(strR, "The UTC offset string \"" + sg0.q0(16, strR.subSequence(i8, strR.length()).toString()) + "\" is too long");
                                            } else if (length % 3 != 0) {
                                                bs3VarD0 = sg0.e0(strR, "Invalid UTC offset string \"" + strR.subSequence(i8, strR.length()).toString() + '\"');
                                            } else {
                                                int[] iArr2 = sg0.m;
                                                int i10 = 0;
                                                for (int i11 = 2; i10 < i11; i11 = 2) {
                                                    int i12 = i8 + iArr2[i10];
                                                    if (i12 >= strR.length()) {
                                                        break;
                                                    }
                                                    if (strR.charAt(i12) != ':') {
                                                        StringBuilder sbN = um2.n("Expected ':' at index ", i12, ", got '");
                                                        sbN.append(strR.charAt(i12));
                                                        sbN.append('\'');
                                                        bs3VarD0 = sg0.e0(strR, sbN.toString());
                                                        break;
                                                    }
                                                    i10++;
                                                }
                                                int[] iArr3 = sg0.n;
                                                int i13 = 0;
                                                while (i13 < 6 && (i3 = iArr3[i13] + i8) < strR.length()) {
                                                    char cCharAt5 = strR.charAt(i3);
                                                    int[] iArr4 = iArr3;
                                                    if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                                        StringBuilder sbN2 = um2.n("Expected an ASCII digit at index ", i3, ", got '");
                                                        sbN2.append(strR.charAt(i3));
                                                        sbN2.append('\'');
                                                        bs3VarD0 = sg0.e0(strR, sbN2.toString());
                                                        break;
                                                    }
                                                    i13++;
                                                    iArr3 = iArr4;
                                                }
                                                int iF06 = sg0.f0(i8 + 1, strR);
                                                int iF07 = length > 3 ? sg0.f0(i8 + 4, strR) : 0;
                                                int iF08 = length > 6 ? sg0.f0(i8 + 7, strR) : 0;
                                                if (iF07 > 59) {
                                                    bs3VarD0 = sg0.e0(strR, "Expected offset-minute-of-hour in 0..59, got " + iF07);
                                                } else if (iF08 > 59) {
                                                    bs3VarD0 = sg0.e0(strR, "Expected offset-second-of-minute in 0..59, got " + iF08);
                                                } else if (iF06 <= 17 || (iF06 == 18 && iF07 == 0 && iF08 == 0)) {
                                                    iE = fo0.e(iF07, 60, iF06 * 3600, iF08) * (cCharAt4 == '-' ? -1 : 1);
                                                    if (1 <= iF0 || iF0 >= 13) {
                                                        bs3VarD0 = sg0.e0(strR, "Expected a month number in 1..12, got " + iF0);
                                                    } else if (1 > iF02) {
                                                        StringBuilder sbU = u06.u("Expected a valid day-of-month for month ", iF0, " of year ", iCharAt, ", got ");
                                                        sbU.append(iF02);
                                                        bs3VarD0 = sg0.e0(strR, sbU.toString());
                                                    } else {
                                                        int i14 = iCharAt & 3;
                                                        if (iF02 <= (iF0 != 2 ? (iF0 == 4 || iF0 == 6 || iF0 == 9 || iF0 == 11) ? 30 : 31 : i14 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                            if (iF03 > 23) {
                                                                bs3VarD0 = sg0.e0(strR, "Expected hour in 0..23, got " + iF03);
                                                            } else if (iF04 > 59) {
                                                                bs3VarD0 = sg0.e0(strR, "Expected minute-of-hour in 0..59, got " + iF04);
                                                            } else if (iF05 > 59) {
                                                                bs3VarD0 = sg0.e0(strR, "Expected second-of-minute in 0..59, got " + iF05);
                                                            } else {
                                                                long j = iCharAt;
                                                                long j2 = 365 * j;
                                                                long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + (((iF0 * 367) - 362) / 12) + (iF02 - 1);
                                                                if (iF0 > 2) {
                                                                    j3 = (i14 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                                }
                                                                bs3VarD0 = new as3((((j3 - 719528) * 86400) + fo0.e(iF04, 60, iF03 * 3600, iF05)) - iE, i2);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    bs3VarD0 = sg0.e0(strR, "Expected an offset in -18:00..+18:00, got " + strR.subSequence(i8, strR.length()).toString());
                                                }
                                            }
                                        } else if (cCharAt4 == 'Z' || cCharAt4 == 'z') {
                                            int i15 = i8 + 1;
                                            if (strR.length() == i15) {
                                                iE = 0;
                                                if (1 <= iF0) {
                                                    bs3VarD0 = sg0.e0(strR, "Expected a month number in 1..12, got " + iF0);
                                                }
                                            } else {
                                                bs3VarD0 = sg0.e0(strR, "Extra text after the instant at position " + i15);
                                            }
                                        } else {
                                            bs3VarD0 = sg0.e0(strR, "Expected the UTC offset at position " + i8 + ", got '" + cCharAt4 + '\'');
                                        }
                                    }
                                }
                            }
                            bs3VarD0 = yq3VarD0;
                        }
                    } else {
                        bs3VarD0 = yq3VarD0;
                    }
                }
            } else {
                bs3VarD0 = sg0.e0(strR, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return bs3VarD0.toInstant();
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        yr3 yr3Var = (yr3) obj;
        yr3Var.getClass();
        ep8Var.v(yr3Var.toString());
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return b;
    }
}
