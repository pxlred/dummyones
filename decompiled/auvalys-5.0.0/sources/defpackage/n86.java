package defpackage;

import java.lang.Character;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n86 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public n86(CharSequence charSequence, int i, Locale locale) {
        this.a = (byte) 3;
        this.d = charSequence;
        if (charSequence.length() < 0) {
            hq3.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            hq3.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = Math.max(0, -50);
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new yw0(charSequence, i));
    }

    public synchronized void a(long j, Object obj) {
        if (this.c > 0) {
            if (j <= ((long[]) this.d)[((this.b + r0) - 1) % ((Object[]) this.e).length]) {
                synchronized (this) {
                    this.b = 0;
                    this.c = 0;
                    Arrays.fill((Object[]) this.e, (Object) null);
                }
            }
        }
        d();
        int i = this.b;
        int i2 = this.c;
        Object[] objArr = (Object[]) this.e;
        int length = (i + i2) % objArr.length;
        ((long[]) this.d)[length] = j;
        objArr[length] = obj;
        this.c = i2 + 1;
    }

    public td9 b() {
        return new td9(this.b, this.c, (String) this.d, (String) this.e);
    }

    public void c(int i) {
        int i2 = this.b;
        int i3 = this.c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbU = u06.u("Invalid offset: ", i, ". Valid range is [", i2, " , ");
        sbU.append(i3);
        sbU.append("]");
        hq3.a(sbU.toString());
    }

    public void d() {
        int length = ((Object[]) this.e).length;
        if (this.c < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.b;
        int i3 = length - i2;
        System.arraycopy((long[]) this.d, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.e, this.b, objArr, 0, i3);
        int i4 = this.b;
        if (i4 > 0) {
            System.arraycopy((long[]) this.d, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.e, 0, objArr, i3, this.b);
        }
        this.d = jArr;
        this.e = objArr;
        this.b = 0;
    }

    public int e() {
        h21 h21Var = (h21) this.e;
        String str = (String) this.d;
        if (h21Var == null) {
            return str.length();
        }
        return (h21Var.Y - h21Var.e()) + (str.length() - (this.c - this.b));
    }

    public boolean f(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!qd2.d()) {
                    return false;
                }
                qd2 qd2VarA = qd2.a();
                if (qd2VarA.c() != 1 || qd2VarA.b(charSequence, i3) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean g(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return qp8.f(Character.codePointBefore((CharSequence) this.d, i));
    }

    public boolean h(int i) {
        c(i);
        if (!((BreakIterator) this.e).isBoundary(i)) {
            return false;
        }
        if (j(i) && j(i - 1) && j(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.d).length() - 1 || !(i(i) || i(i + 1));
    }

    public boolean i(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = i - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (tt3.o0(unicodeBlockOf, unicodeBlock) && tt3.o0(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return tt3.o0(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && tt3.o0(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    public boolean j(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!qd2.d()) {
                return false;
            }
            qd2 qd2VarA = qd2.a();
            if (qd2VarA.c() != 1 || qd2VarA.b(charSequence, i) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean k(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        return qp8.f(Character.codePointAt((CharSequence) this.d, i));
    }

    public int l(int i) {
        c(i);
        int iFollowing = ((BreakIterator) this.e).following(i);
        return (j(iFollowing + (-1)) && j(iFollowing) && !i(iFollowing)) ? l(iFollowing) : iFollowing;
    }

    public synchronized Object m() {
        return this.c == 0 ? null : o();
    }

    public synchronized Object n(long j) {
        Object objO;
        objO = null;
        while (this.c > 0 && j - ((long[]) this.d)[this.b] >= 0) {
            objO = o();
        }
        return objO;
    }

    public Object o() {
        w02.L(this.c > 0);
        Object[] objArr = (Object[]) this.e;
        int i = this.b;
        Object obj = objArr[i];
        objArr[i] = null;
        this.b = (i + 1) % objArr.length;
        this.c--;
        return obj;
    }

    public int p(int i) {
        c(i);
        int iPreceding = ((BreakIterator) this.e).preceding(i);
        return (j(iPreceding) && f(iPreceding) && !i(iPreceding)) ? p(iPreceding) : iPreceding;
    }

    public void q(int i, int i2, String str) {
        if (i > i2) {
            hq3.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            hq3.a("start must be non-negative, but was " + i);
        }
        h21 h21Var = (h21) this.e;
        if (h21Var == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            String str2 = (String) this.d;
            int i3 = i - iMin;
            str2.getClass();
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.d;
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            str3.getClass();
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            h21 h21Var2 = new h21((byte) 4);
            h21Var2.Y = iMax;
            h21Var2.i0 = cArr;
            h21Var2.Z = length;
            h21Var2.h0 = i4;
            this.e = h21Var2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > h21Var.Y - h21Var.e()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            q(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > h21Var.e()) {
            int iE = length2 - h21Var.e();
            int i9 = h21Var.Y;
            do {
                i9 *= 2;
            } while (i9 - h21Var.Y < iE);
            char[] cArr2 = new char[i9];
            System.arraycopy((char[]) h21Var.i0, 0, cArr2, 0, h21Var.Z);
            int i10 = h21Var.Y;
            int i11 = h21Var.h0;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            System.arraycopy((char[]) h21Var.i0, i11, cArr2, i13, (i12 + i11) - i11);
            h21Var.i0 = cArr2;
            h21Var.Y = i9;
            h21Var.h0 = i13;
        }
        int i14 = h21Var.Z;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) h21Var.i0;
            System.arraycopy(cArr3, i8, cArr3, h21Var.h0 - i15, i15);
            h21Var.Z = i7;
            h21Var.h0 -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int iE2 = h21Var.e() + i7;
            int iE3 = h21Var.e() + i8;
            int i16 = h21Var.h0;
            int i17 = iE2 - i16;
            char[] cArr4 = (char[]) h21Var.i0;
            System.arraycopy(cArr4, i16, cArr4, h21Var.Z, i17);
            i7 = h21Var.Z + i17;
            h21Var.Z = i7;
            h21Var.h0 = iE3;
        } else {
            h21Var.h0 = h21Var.e() + i8;
            h21Var.Z = i7;
        }
        str.getChars(0, str.length(), (char[]) h21Var.i0, i7);
        h21Var.Z = str.length() + h21Var.Z;
    }

    public void r(String str) {
        String strK = tj5.k(str);
        w02.C(strK == null || tj5.g(strK), "Not an audio MIME type: %s", strK);
        this.d = strK;
    }

    public void s(String str) {
        String strK = tj5.k(str);
        w02.C(strK == null || tj5.j(strK), "Not a video MIME type: %s", strK);
        this.e = strK;
    }

    public synchronized int t() {
        return this.c;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                h21 h21Var = (h21) this.e;
                String str = (String) this.d;
                if (h21Var == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.b);
                sb.append((char[]) h21Var.i0, 0, h21Var.Z);
                char[] cArr = (char[]) h21Var.i0;
                int i = h21Var.h0;
                sb.append(cArr, i, h21Var.Y - i);
                String str2 = (String) this.d;
                sb.append((CharSequence) str2, this.c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public n86() {
        this.a = (byte) 1;
        this.d = new long[10];
        this.e = new Object[10];
    }
}
