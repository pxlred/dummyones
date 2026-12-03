package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class bi0 implements Iterable, Serializable {
    public static final bi0 Z = new bi0(dt3.b);
    public static final zh0 h0;
    public int X = 0;
    public final byte[] Y;

    static {
        h0 = ef.a() ? new zh0((byte) 2) : new zh0((byte) 0);
    }

    public bi0(byte[] bArr) {
        bArr.getClass();
        this.Y = bArr;
    }

    public static int b(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            ju1.m(u06.l("Beginning index: ", i, " < 0"));
            return 0;
        }
        if (i2 < i) {
            ju1.m(u06.j(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        ju1.m(u06.j(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static bi0 c(byte[] bArr, int i, int i2) {
        byte[] bArrCopyOfRange;
        b(i, i + i2, bArr.length);
        switch (h0.X) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2 + i);
                break;
            default:
                bArrCopyOfRange = new byte[i2];
                System.arraycopy(bArr, i, bArrCopyOfRange, 0, i2);
                break;
        }
        return new bi0(bArrCopyOfRange);
    }

    public byte a(int i) {
        return this.Y[i];
    }

    public void e(int i, byte[] bArr) {
        System.arraycopy(this.Y, 0, bArr, 0, i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bi0) || size() != ((bi0) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof bi0)) {
            return obj.equals(this);
        }
        bi0 bi0Var = (bi0) obj;
        int i = this.X;
        int i2 = bi0Var.X;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > bi0Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > bi0Var.size()) {
            StringBuilder sbN = um2.n("Ran off end of other: 0, ", size, ", ");
            sbN.append(bi0Var.size());
            throw new IllegalArgumentException(sbN.toString());
        }
        byte[] bArr = bi0Var.Y;
        int iF = f() + size;
        int iF2 = f();
        int iF3 = bi0Var.f();
        while (iF2 < iF) {
            if (this.Y[iF2] != bArr[iF3]) {
                return false;
            }
            iF2++;
            iF3++;
        }
        return true;
    }

    public int f() {
        return 0;
    }

    public byte g(int i) {
        return this.Y[i];
    }

    public final int hashCode() {
        int i = this.X;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iF = f();
        int i2 = size;
        for (int i3 = iF; i3 < iF + size; i3++) {
            i2 = (i2 * 31) + this.Y[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.X = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new yh0(this);
    }

    public int size() {
        return this.Y.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = lp8.d(this);
        } else {
            int iB = b(0, 47, size());
            strConcat = lp8.d(iB == 0 ? Z : new ai0(this.Y, f(), iB)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return u06.s(sb, strConcat, "\">");
    }
}
