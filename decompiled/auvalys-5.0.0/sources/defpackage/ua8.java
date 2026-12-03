package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ua8 {
    public static final p34 a = o32.e(new fs7((byte) 28));

    public static String a(String str) {
        Object tg7Var;
        String strA;
        String string;
        if (str == null || rp8.e0(str) || str.length() > 4096) {
            return null;
        }
        try {
            Object objD = a.d(str);
            tg7Var = objD instanceof x34 ? (x34) objD : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        x34 x34Var = (x34) tg7Var;
        if (x34Var == null) {
            return null;
        }
        Object obj = x34Var.get("error");
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var == null) {
            return null;
        }
        if (!c44Var.b()) {
            c44Var = null;
        }
        if (c44Var == null || (strA = c44Var.a()) == null || (string = rp8.D0(strA).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public static int b(gb8 gb8Var) {
        gb8Var.getClass();
        int iOrdinal = gb8Var.ordinal();
        return iOrdinal != 0 ? iOrdinal != 3 ? iOrdinal != 11 ? iOrdinal != 15 ? R.string.social_err_later : R.string.seal_short : R.string.social_err_need_account : R.string.social_err_identity : R.string.social_err_offline;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static gb8 c(int i, String str) {
        gb8 gb8Var = gb8.r0;
        if (i == 429) {
            return (str.length() < 512 && zp8.N(rp8.H0(str).toString(), "{", false) && tt3.o0(a(str), "too_soon")) ? gb8.o0 : gb8Var;
        }
        String strA = a(str);
        gb8 gb8Var2 = gb8.s0;
        gb8 gb8Var3 = gb8.q0;
        gb8 gb8Var4 = gb8.k0;
        gb8 gb8Var5 = gb8.h0;
        gb8 gb8Var6 = gb8.Z;
        gb8 gb8Var7 = gb8.i0;
        gb8 gb8Var8 = gb8.j0;
        if (strA != null) {
            switch (strA.hashCode()) {
                case -1633172604:
                    if (strA.equals("need_account")) {
                        return gb8.p0;
                    }
                    break;
                case -1625724613:
                    if (strA.equals("rate_limited")) {
                        return gb8Var;
                    }
                    break;
                case -994856342:
                    if (strA.equals("too_many")) {
                        return gb8.l0;
                    }
                    break;
                case -905826493:
                    if (strA.equals("server")) {
                        return gb8Var2;
                    }
                    break;
                case -776695664:
                    if (strA.equals("too_large")) {
                        return gb8Var3;
                    }
                    break;
                case -350385368:
                    if (strA.equals("reserved")) {
                        return gb8.n0;
                    }
                    break;
                case 3154575:
                    if (strA.equals("full")) {
                        return gb8Var4;
                    }
                    break;
                case 110124231:
                    if (strA.equals("taken")) {
                        return gb8.m0;
                    }
                    break;
                case 620910836:
                    if (strA.equals("unauthorized")) {
                        return gb8Var5;
                    }
                    break;
                case 1207582805:
                    if (strA.equals("bad_request")) {
                        return gb8Var6;
                    }
                    break;
                case 1503566841:
                    if (strA.equals("forbidden")) {
                        return gb8Var7;
                    }
                    break;
                case 1615526678:
                    if (strA.equals("not_found")) {
                        return gb8Var8;
                    }
                    break;
            }
        }
        if (i != 400) {
            if (i == 401) {
                return gb8Var5;
            }
            if (i == 403) {
                return gb8Var7;
            }
            if (i != 404) {
                if (i == 409) {
                    return gb8Var4;
                }
                if (i != 410) {
                    if (i == 413) {
                        return gb8Var3;
                    }
                    if (i != 422) {
                        return i != 429 ? gb8Var2 : gb8Var;
                    }
                }
            }
            return gb8Var8;
        }
        return gb8Var6;
    }
}
