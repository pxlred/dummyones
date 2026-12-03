package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ln0 implements wd2, j23 {
    public final /* synthetic */ byte X;
    public String Y;

    public ln0(String str, byte b) {
        this.X = b;
        switch (b) {
            case 3:
                str.getClass();
                this.Y = str;
                break;
            default:
                str.getClass();
                this.Y = str;
                break;
        }
    }

    public static ln0 b(i86 i86Var) {
        String str;
        i86Var.O(2);
        int iA = i86Var.A();
        int i = iA >> 1;
        byte b = 1;
        int iA2 = ((i86Var.A() >> 3) & 31) | ((iA & 1) << 5);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        sb.append(iA2 < 10 ? ".0" : ".");
        sb.append(iA2);
        return new ln0(b, sb.toString(), false);
    }

    public static CharSequence c(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // defpackage.wd2
    public boolean I(CharSequence charSequence, int i, int i2, lh9 lh9Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.Y)) {
            return true;
        }
        lh9Var.c = (lh9Var.c & 3) | 4;
        return false;
    }

    public void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(c(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.Y);
                    sb.append(c(it.next()));
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.j23
    public void e(Object obj) {
    }

    @Override // defpackage.j23
    public void i(Throwable th) {
        r55.q0("MediaNtfMng", "custom command " + this.Y + " produced an error: " + th.getMessage(), th);
    }

    public String toString() {
        switch (this.X) {
            case 6:
                return "<" + this.Y + '>';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ln0(byte b, String str, boolean z) {
        this.X = b;
        this.Y = str;
    }

    @Override // defpackage.wd2
    public Object r() {
        return this;
    }
}
