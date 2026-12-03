package defpackage;

import java.io.EOFException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pi3 implements jr8 {
    public final i86 X;

    public pi3(byte b) {
        switch (b) {
            case 1:
                this.X = new i86();
                break;
            default:
                this.X = new i86(10);
                break;
        }
    }

    @Override // defpackage.jr8
    public void E(byte[] bArr, int i, int i2, ir8 ir8Var, ui1 ui1Var) {
        kq1 kq1VarA;
        i86 i86Var = this.X;
        i86Var.L(i2 + i, bArr);
        i86Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (i86Var.a() > 0) {
            w02.z("Incomplete Mp4Webvtt Top Level box header found.", i86Var.a() >= 8);
            int iM = i86Var.m();
            if (i86Var.m() == 1987343459) {
                int i3 = iM - 8;
                CharSequence charSequenceF = null;
                jq1 jq1VarA = null;
                while (i3 > 0) {
                    w02.z("Incomplete vtt cue box header found.", i3 >= 8);
                    int iM2 = i86Var.m();
                    int iM3 = i86Var.m();
                    int i4 = iM2 - 8;
                    byte[] bArr2 = i86Var.a;
                    int i5 = i86Var.b;
                    String str = ao9.a;
                    String str2 = new String(bArr2, i5, i4, StandardCharsets.UTF_8);
                    i86Var.O(i4);
                    i3 = (i3 - 8) - i4;
                    if (iM3 == 1937011815) {
                        nx9 nx9Var = new nx9();
                        ox9.e(str2, nx9Var);
                        jq1VarA = nx9Var.a();
                    } else if (iM3 == 1885436268) {
                        charSequenceF = ox9.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (jq1VarA != null) {
                    jq1VarA.a = charSequenceF;
                    jq1VarA.b = null;
                    kq1VarA = jq1VarA.a();
                } else {
                    Pattern pattern = ox9.a;
                    nx9 nx9Var2 = new nx9();
                    nx9Var2.c = charSequenceF;
                    kq1VarA = nx9Var2.a().a();
                }
                arrayList.add(kq1VarA);
            } else {
                i86Var.O(iM - 8);
            }
        }
        ui1Var.accept(new nq1(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public li5 a(en2 en2Var, li3 li3Var, int i) {
        int i2 = 0;
        li5 li5VarI0 = null;
        loop0: while (true) {
            int i3 = 0;
            do {
                int i4 = i3 % 10;
                int i5 = i4 + 10;
                i86 i86Var = this.X;
                if (i4 == 0 && i3 != 0) {
                    byte[] bArr = i86Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i6 = i3 == 0 ? 10 : 1;
                try {
                    en2Var.z(i86Var.a, i5 - i6, i6);
                    i86Var.N(i4);
                    i86Var.M(i5);
                    if (i86Var.a() < 3) {
                        ju1.k(i86Var.b, i86Var.c);
                        return null;
                    }
                    int iD = i86Var.D();
                    int i7 = i86Var.b - 3;
                    i86Var.b = i7;
                    if (iD != 4801587) {
                        if (l6a.w(i86Var.i()) != -1) {
                            break loop0;
                        }
                        if (i3 == 0) {
                            i86Var.c(20);
                        }
                        i3++;
                    } else {
                        i86Var.O(6);
                        int iZ = i86Var.z();
                        int i8 = iZ + 10;
                        if (li5VarI0 == null) {
                            byte[] bArr2 = new byte[i8];
                            System.arraycopy(i86Var.a, i7, bArr2, 0, 10);
                            en2Var.z(bArr2, 10, iZ);
                            li5VarI0 = new ni3(li3Var).i0(i8, bArr2);
                        } else {
                            en2Var.n(iZ);
                        }
                        i2 += i8;
                    }
                } catch (EOFException unused) {
                }
            } while (i3 <= i);
        }
        en2Var.v();
        en2Var.n(i2);
        return li5VarI0;
    }
}
