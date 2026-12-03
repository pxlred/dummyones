package defpackage;

import java.io.IOException;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class as8 implements pm7 {
    public final bz2 X;

    public as8(bz2 bz2Var) {
        bz2Var.getClass();
        this.X = bz2Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.X.close();
    }

    @Override // defpackage.pm7
    public final boolean i0() {
        return this.X.i0();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ca  */
    @Override // defpackage.pm7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rm7 z0(String str) {
        es8 es8Var;
        int i;
        str.getClass();
        bz2 bz2Var = this.X;
        s57 s57Var = null;
        if (!bz2Var.isOpen()) {
            w02.B0(21, "connection is closed");
            throw null;
        }
        String upperCase = rp8.D0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iB0 = 0;
            loop0: while (iB0 < length) {
                char cCharAt = upperCase.charAt(iB0);
                if (tt3.s0(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iB02 = iB0 + 1;
                            if (upperCase.charAt(iB02) == '*') {
                                do {
                                    iB02 = rp8.b0(upperCase, '*', iB02 + 1, 4);
                                    if (iB02 >= 0) {
                                        i = iB02 + 1;
                                        if (i >= length) {
                                            break;
                                        }
                                    } else {
                                        break loop0;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iB0 = iB02 + 2;
                            }
                        }
                        i2 = iB0;
                        break;
                    }
                    if (upperCase.charAt(iB0 + 1) == '-') {
                        iB0 = rp8.b0(upperCase, '\n', iB0 + 2, 4);
                        if (iB0 < 0) {
                            break;
                        }
                    } else {
                        i2 = iB0;
                        break;
                    }
                }
                iB0++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new fs8(bz2Var, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    es8Var = null;
                    break;
                } else if (!rp8.R(upperCase, "EXCLUSIVE", false)) {
                    if (!rp8.R(upperCase, "IMMEDIATE", false)) {
                        es8Var = es8.i0;
                        break;
                    } else {
                        es8Var = es8.h0;
                        break;
                    }
                } else {
                    es8Var = es8.Z;
                    break;
                }
            case 66913:
                if (strSubstring.equals("COM")) {
                    es8Var = es8.X;
                    break;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                }
                break;
            case 81327:
                if (strSubstring.equals("ROL") && !rp8.R(upperCase, " TO ", false)) {
                    es8Var = es8.Y;
                    break;
                }
                break;
        }
        if (es8Var != null) {
            return new fs8(bz2Var, str, es8Var);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (rp8.R(rp8.u0(lowerCase, "journal_mode", ""), "=", false)) {
                s57Var = s57.K0;
            }
        }
        if (s57Var != null) {
            return new fs8(bz2Var, str, new gs8(bz2Var, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new fs8(bz2Var, str) : new gs8(bz2Var, str);
    }
}
