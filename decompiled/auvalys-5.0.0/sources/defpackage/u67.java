package defpackage;

import java.nio.charset.CharacterCodingException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class u67 extends s1 {
    public final or1 k0;
    public int l0;
    public final dt m0;

    public u67(or1 or1Var, char[] cArr, c34 c34Var) throws CharacterCodingException {
        super(c34Var);
        this.k0 = or1Var;
        this.l0 = 128;
        this.m0 = new dt(cArr);
        E(0);
    }

    @Override // defpackage.s1
    public final String A(int i, int i2) {
        dt dtVar = this.m0;
        return zp8.E(dtVar.X, i, Math.min(i2, dtVar.Y));
    }

    public final void E(int i) throws CharacterCodingException {
        dt dtVar = this.m0;
        char[] cArr = dtVar.X;
        if (i != 0) {
            int i2 = this.Y;
            System.arraycopy(cArr, i2, cArr, 0, (i2 + i) - i2);
        }
        int i3 = dtVar.Y;
        while (true) {
            if (i == i3) {
                break;
            }
            or1 or1Var = this.k0;
            or1Var.getClass();
            int iA = ((bx0) or1Var.Y).a(cArr, i, i3 - i);
            if (iA == -1) {
                dtVar.Y = Math.min(dtVar.X.length, i);
                this.l0 = -1;
                break;
            }
            i += iA;
        }
        this.Y = 0;
    }

    @Override // defpackage.s1
    public final void c(int i, int i2) {
        ((StringBuilder) this.j0).append(this.m0.X, i, i2 - i);
    }

    @Override // defpackage.s1
    public boolean d() throws CharacterCodingException {
        o();
        int i = this.Y;
        while (true) {
            int iY = y(i);
            if (iY == -1) {
                this.Y = iY;
                return false;
            }
            char c = this.m0.X[iY];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.Y = iY;
                return s1.u(c);
            }
            i = iY + 1;
        }
    }

    @Override // defpackage.s1
    public final String f() throws CharacterCodingException {
        i('\"');
        int i = this.Y;
        dt dtVar = this.m0;
        int i2 = dtVar.Y;
        char[] cArr = dtVar.X;
        int i3 = i;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (cArr[i3] == '\"') {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            int iY = y(i);
            int i4 = this.Y;
            if (iY != -1) {
                return l(dtVar, i4, iY);
            }
            int i5 = i4 > 0 ? i4 - 1 : i4;
            s1.r(this, u06.n("Expected quotation mark '\"', but had '", (i4 == dtVar.Y || i5 < 0) ? "EOF" : String.valueOf(dtVar.X[i5]), "' instead"), i5, null, 4);
            throw null;
        }
        for (int i6 = i; i6 < i3; i6++) {
            if (cArr[i6] == '\\') {
                return l(dtVar, this.Y, i6);
            }
        }
        this.Y = i3 + 1;
        return zp8.E(cArr, i, Math.min(i3, dtVar.Y));
    }

    @Override // defpackage.s1
    public byte g() throws CharacterCodingException {
        o();
        int i = this.Y;
        while (true) {
            int iY = y(i);
            if (iY == -1) {
                this.Y = iY;
                return (byte) 10;
            }
            int i2 = iY + 1;
            byte bW = eh9.W(this.m0.X[iY]);
            if (bW != 3) {
                this.Y = i2;
                return bW;
            }
            i = i2;
        }
    }

    @Override // defpackage.s1
    public void i(char c) throws CharacterCodingException {
        o();
        int i = this.Y;
        while (true) {
            int iY = y(i);
            if (iY == -1) {
                this.Y = iY;
                D(c);
                throw null;
            }
            int i2 = iY + 1;
            char c2 = this.m0.X[iY];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.Y = i2;
                if (c2 == c) {
                    return;
                }
                D(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // defpackage.s1
    public final void o() throws CharacterCodingException {
        int i = this.m0.Y - this.Y;
        if (i > this.l0) {
            return;
        }
        E(i);
    }

    @Override // defpackage.s1
    public final CharSequence t() {
        return this.m0;
    }

    @Override // defpackage.s1
    public final int y(int i) throws CharacterCodingException {
        dt dtVar = this.m0;
        if (i < dtVar.Y) {
            return i;
        }
        this.Y = i;
        o();
        return (this.Y != 0 || dtVar.length() == 0) ? -1 : 0;
    }

    @Override // defpackage.s1
    public int z() throws CharacterCodingException {
        int iY;
        char c;
        int i = this.Y;
        while (true) {
            iY = y(i);
            if (iY == -1 || !((c = this.m0.X[iY]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i = iY + 1;
        }
        this.Y = iY;
        return iY;
    }
}
