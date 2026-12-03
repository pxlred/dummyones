package com.materialkolor.ktx;

import defpackage.ah;
import defpackage.g93;
import defpackage.h13;
import defpackage.ib2;
import defpackage.m91;
import defpackage.v62;
import defpackage.zb2;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class DynamicColorKt {
    public static final long getColor(ib2 ib2Var, zb2 zb2Var) {
        ib2Var.getClass();
        zb2Var.getClass();
        h13 h13Var = ib2Var.j;
        HashMap map = ib2Var.k;
        g93 g93VarE = (g93) map.get(zb2Var);
        if (g93VarE == null) {
            g93VarE = (zb2Var.l == m91.h0 ? ah.e : ah.d).e(ib2Var, zb2Var);
            if (map.size() > 4) {
                map.clear();
            }
            map.put(zb2Var, g93VarE);
        }
        int iB = g93VarE.a;
        Double d = h13Var != null ? (Double) h13Var.b(zb2Var) : null;
        if (h13Var != null && d != null) {
            iB = (iB & 16777215) | (v62.B((int) Math.rint(d.doubleValue() * 255.0d), 0, 255) << 24);
        }
        return iB << 32;
    }
}
