package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class k7 {
    public static final p34 a = o32.e(new a6((byte) 11));

    public static h34 a(String str) {
        Object tg7Var;
        if (rp8.e0(str) || str.length() > 2000000) {
            return null;
        }
        try {
            tg7Var = a.d(str);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        return (h34) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static m7 b(int i, String str) {
        String strA;
        String string;
        m7 m7Var = m7.m0;
        if (i == 429) {
            return m7Var;
        }
        String str2 = null;
        if (!rp8.e0(str) && str.length() <= 4096) {
            h34 h34VarA = a(str);
            x34 x34Var = h34VarA instanceof x34 ? (x34) h34VarA : null;
            if (x34Var != null) {
                Object obj = x34Var.get("error");
                c44 c44Var = obj instanceof c44 ? (c44) obj : null;
                if (c44Var != null) {
                    if (!c44Var.b()) {
                        c44Var = null;
                    }
                    if (c44Var != null && (strA = c44Var.a()) != null && (string = rp8.D0(strA).toString()) != null && string.length() > 0) {
                        str2 = string;
                    }
                }
            }
        }
        m7 m7Var2 = m7.p0;
        m7 m7Var3 = m7.l0;
        m7 m7Var4 = m7.h0;
        m7 m7Var5 = m7.n0;
        m7 m7Var6 = m7.Z;
        m7 m7Var7 = m7.j0;
        m7 m7Var8 = m7.k0;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1633172604:
                    if (str2.equals("need_account")) {
                        return m7.i0;
                    }
                    break;
                case -1625724613:
                    if (str2.equals("rate_limited")) {
                        return m7Var;
                    }
                    break;
                case -905826493:
                    if (str2.equals("server")) {
                        return m7Var2;
                    }
                    break;
                case -776695664:
                    if (str2.equals("too_large")) {
                        return m7Var3;
                    }
                    break;
                case 620910836:
                    if (str2.equals("unauthorized")) {
                        return m7Var4;
                    }
                    break;
                case 897052115:
                    if (str2.equals("storage_full")) {
                        return m7Var5;
                    }
                    break;
                case 1207582805:
                    if (str2.equals("bad_request")) {
                        return m7Var6;
                    }
                    break;
                case 1503566841:
                    if (str2.equals("forbidden")) {
                        return m7Var7;
                    }
                    break;
                case 1615526678:
                    if (str2.equals("not_found")) {
                        return m7Var8;
                    }
                    break;
                case 1729671978:
                    if (str2.equals("not_configured")) {
                        return m7.o0;
                    }
                    break;
            }
        }
        if (i != 400) {
            if (i == 401) {
                return m7Var4;
            }
            if (i == 403) {
                return m7Var7;
            }
            if (i == 404 || i == 410) {
                return m7Var8;
            }
            if (i == 413) {
                return m7Var3;
            }
            if (i != 422) {
                return i != 507 ? m7Var2 : m7Var5;
            }
        }
        return m7Var6;
    }

    public static Long c(String str) {
        String string;
        Long lQ;
        if (str == null || (string = rp8.D0(str).toString()) == null || (lQ = zp8.Q(string)) == null) {
            return null;
        }
        long jLongValue = lQ.longValue();
        if (0 > jLongValue || jLongValue >= 86401) {
            return null;
        }
        return lQ;
    }
}
