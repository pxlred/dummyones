package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g33 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) throws NumberFormatException {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            String str2 = ao9.a;
            int i = Integer.parseInt(strGroup, 16);
            int i2 = Integer.parseInt(matcher.group(2), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.a = i;
            this.b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(li5 li5Var) {
        ji5 ji5Var;
        li5Var.getClass();
        cm3 cm3VarJ = fm3.j();
        ji5[] ji5VarArr = li5Var.a;
        int length = ji5VarArr.length;
        int i = 0;
        while (true) {
            ji5 ji5Var2 = null;
            if (i >= length) {
                break;
            }
            ji5 ji5Var3 = ji5VarArr[i];
            if (jb1.class.isAssignableFrom(ji5Var3.getClass())) {
                ji5 ji5Var4 = (ji5) jb1.class.cast(ji5Var3);
                if (((jb1) ji5Var4).c.equals("iTunSMPB")) {
                    ji5Var2 = ji5Var4;
                }
            }
            if (ji5Var2 != null) {
                cm3VarJ.c(ji5Var2);
            }
            i++;
        }
        xt2 xt2VarListIterator = cm3VarJ.f().listIterator(0);
        while (xt2VarListIterator.hasNext()) {
            if (a(((jb1) xt2VarListIterator.next()).d)) {
                return;
            }
        }
        cm3 cm3VarJ2 = fm3.j();
        for (ji5 ji5Var5 : ji5VarArr) {
            if (ft3.class.isAssignableFrom(ji5Var5.getClass())) {
                ji5Var = (ji5) ft3.class.cast(ji5Var5);
                ft3 ft3Var = (ft3) ji5Var;
                if (!(ft3Var.b.equals("com.apple.iTunes") && ft3Var.c.equals("iTunSMPB"))) {
                    ji5Var = null;
                }
            }
            if (ji5Var != null) {
                cm3VarJ2.c(ji5Var);
            }
        }
        xt2 xt2VarListIterator2 = cm3VarJ2.f().listIterator(0);
        while (xt2VarListIterator2.hasNext() && !a(((ft3) xt2VarListIterator2.next()).d)) {
        }
    }
}
