package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class kp8 extends s1 {
    public final String k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp8(String str, c34 c34Var) {
        super(c34Var);
        str.getClass();
        this.k0 = str;
    }

    @Override // defpackage.s1
    public boolean d() {
        int i = this.Y;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = this.k0;
            if (i >= str.length()) {
                this.Y = i;
                return false;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.Y = i;
                return s1.u(cCharAt);
            }
            i++;
        }
    }

    @Override // defpackage.s1
    public final String f() {
        i('\"');
        int i = this.Y;
        String str = this.k0;
        int iB0 = rp8.b0(str, '\"', i, 4);
        if (iB0 == -1) {
            m();
            int i2 = this.Y;
            s1.r(this, u06.n("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        for (int i3 = i; i3 < iB0; i3++) {
            if (str.charAt(i3) == '\\') {
                return l(str, this.Y, i3);
            }
        }
        this.Y = iB0 + 1;
        return str.substring(i, iB0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r4.Y = r3.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
    
        return 10;
     */
    @Override // defpackage.s1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte g() {
        int i = this.Y;
        while (true) {
            String str = this.k0;
            if (i == -1 || i >= str.length()) {
                break;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.Y = i2;
                return eh9.W(cCharAt);
            }
            i = i2;
        }
    }

    @Override // defpackage.s1
    public void i(char c) {
        int i = this.Y;
        if (i == -1) {
            D(c);
            throw null;
        }
        while (true) {
            String str = this.k0;
            if (i >= str.length()) {
                this.Y = -1;
                D(c);
                throw null;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.Y = i2;
                if (cCharAt == c) {
                    return;
                }
                D(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // defpackage.s1
    public final CharSequence t() {
        return this.k0;
    }

    @Override // defpackage.s1
    public final String v(String str, boolean z) {
        str.getClass();
        int i = this.Y;
        try {
            if (g() == 6 && tt3.o0(x(z), str)) {
                this.i0 = null;
                if (g() == 5) {
                    return x(z);
                }
            }
            return null;
        } finally {
            this.Y = i;
            this.i0 = null;
        }
    }

    @Override // defpackage.s1
    public final int y(int i) {
        if (i < this.k0.length()) {
            return i;
        }
        return -1;
    }

    @Override // defpackage.s1
    public int z() {
        char cCharAt;
        int i = this.Y;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = this.k0;
            if (i >= str.length() || !((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i++;
        }
        this.Y = i;
        return i;
    }
}
