package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gd7 implements Serializable {
    public final Pattern X;

    public gd7(String str, int i) {
        Pattern patternCompile = Pattern.compile(str, 66);
        patternCompile.getClass();
        this.X = patternCompile;
    }

    public static e75 a(gd7 gd7Var, CharSequence charSequence) {
        gd7Var.getClass();
        Matcher matcher = gd7Var.X.matcher(charSequence);
        matcher.getClass();
        if (matcher.find(0)) {
            return new e75(matcher, charSequence);
        }
        return null;
    }

    public static v42 b(gd7 gd7Var, CharSequence charSequence) {
        gd7Var.getClass();
        charSequence.getClass();
        if (charSequence.length() >= 0) {
            return new v42((byte) 2, fd7.l0, new sf6(gd7Var, charSequence, (byte) 19));
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + charSequence.length());
    }

    public final e75 c(String str) {
        str.getClass();
        Matcher matcher = this.X.matcher(str);
        matcher.getClass();
        if (matcher.matches()) {
            return new e75(matcher, str);
        }
        return null;
    }

    public final boolean d(CharSequence charSequence) {
        charSequence.getClass();
        return this.X.matcher(charSequence).matches();
    }

    public final String e(CharSequence charSequence, h13 h13Var) {
        charSequence.getClass();
        Matcher matcher = this.X.matcher(charSequence);
        matcher.getClass();
        int i = 0;
        e75 e75Var = !matcher.find(0) ? null : new e75(matcher, charSequence);
        if (e75Var == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, i, e75Var.b().X);
            sb.append((CharSequence) h13Var.b(e75Var));
            i = e75Var.b().Y + 1;
            e75Var = e75Var.d();
            if (i >= length) {
                break;
            }
        } while (e75Var != null);
        if (i < length) {
            sb.append(charSequence, i, length);
        }
        return sb.toString();
    }

    public final String f(CharSequence charSequence, String str) {
        charSequence.getClass();
        String strReplaceAll = this.X.matcher(charSequence).replaceAll(str);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final List g(String str) {
        str.getClass();
        int iEnd = 0;
        rp8.p0(0);
        Matcher matcher = this.X.matcher(str);
        if (!matcher.find()) {
            return r55.Y(str.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        do {
            arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
        } while (matcher.find());
        arrayList.add(str.subSequence(iEnd, str.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.X.toString();
        string.getClass();
        return string;
    }

    public gd7(String str) {
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.X = patternCompile;
    }
}
