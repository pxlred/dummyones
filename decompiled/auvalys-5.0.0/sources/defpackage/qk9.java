package defpackage;

import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qk9 {
    public static final gd7 a = new gd7("^Auvalys-(\\d{1,9})\\.apk\\.part$");
    public static final gd7 b = new gd7("^Auvalys-(\\d{1,9})\\.apk$");

    public static mu1 a(String str) {
        Long lQ;
        Pattern patternCompile = Pattern.compile("^\\s*bytes\\s+(\\d+)-(\\d+)/(\\d+|\\*)\\s*$");
        patternCompile.getClass();
        if (str != null) {
            Matcher matcher = patternCompile.matcher(str);
            matcher.getClass();
            e75 e75Var = !matcher.matches() ? null : new e75(matcher, str);
            if (e75Var != null && (lQ = zp8.Q((String) ((c75) e75Var.a()).get(1))) != null) {
                long jLongValue = lQ.longValue();
                Long lQ2 = zp8.Q((String) ((c75) e75Var.a()).get(2));
                if (lQ2 != null) {
                    long jLongValue2 = lQ2.longValue();
                    if (jLongValue2 >= jLongValue) {
                        Long lQ3 = zp8.Q((String) ((c75) e75Var.a()).get(3));
                        mu1 mu1Var = new mu1();
                        mu1Var.a = jLongValue;
                        mu1Var.b = jLongValue2;
                        mu1Var.c = lQ3;
                        return mu1Var;
                    }
                }
            }
        }
        return null;
    }

    public static String b(long j, Locale locale) {
        if (j < 0) {
            j = 0;
        }
        return String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / 1000000.0d)}, 1));
    }
}
