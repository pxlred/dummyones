package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class y90 {
    public static final w90 d;
    public final v90 a;
    public final Character b;
    public volatile y90 c;

    static {
        new x90("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new x90("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new y90("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new y90("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new w90(new v90("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y90(v90 v90Var, Character ch) {
        boolean z;
        this.a = v90Var;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = v90Var.g;
            z = cCharValue >= bArr.length || bArr[cCharValue] == -1;
        }
        w02.C(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(StringBuilder sb, byte[] bArr, int i, int i2) {
        w02.I(i, i + i2, bArr.length);
        v90 v90Var = this.a;
        int i3 = v90Var.f;
        int i4 = v90Var.d;
        int i5 = 0;
        w02.A(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) * 8) - i4;
        while (i5 < i2 * 8) {
            sb.append(v90Var.b[((int) (j >>> (i7 - i5))) & v90Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < v90Var.f * 8) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        w02.I(0, i, bArr.length);
        while (i2 < i) {
            v90 v90Var = this.a;
            a(sb, bArr, i2, Math.min(v90Var.f, i - i2));
            i2 += v90Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y90) {
            y90 y90Var = (y90) obj;
            if (this.a.equals(y90Var.a) && Objects.equals(this.b, y90Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) ^ this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        v90 v90Var = this.a;
        sb.append(v90Var);
        if (8 % v90Var.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public y90(String str, String str2) {
        this(new v90(str, str2.toCharArray()), (Character) '=');
    }
}
