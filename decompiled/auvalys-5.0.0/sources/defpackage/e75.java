package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e75 {
    public final Matcher a;
    public final CharSequence b;
    public final d75 c;
    public c75 d;

    public e75(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new d75(this, (byte) 0);
    }

    public final List a() {
        c75 c75Var = this.d;
        if (c75Var != null) {
            return c75Var;
        }
        c75 c75Var2 = new c75(this);
        this.d = c75Var2;
        return c75Var2;
    }

    public final ps3 b() {
        Matcher matcher = this.a;
        return v62.n0(matcher.start(), matcher.end());
    }

    public final String c() {
        String strGroup = this.a.group();
        strGroup.getClass();
        return strGroup;
    }

    public final e75 d() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        if (matcher2.find(iEnd)) {
            return new e75(matcher2, charSequence);
        }
        return null;
    }
}
