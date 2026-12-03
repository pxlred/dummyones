package com.materialkolor.ktx;

import defpackage.b33;
import defpackage.f75;
import defpackage.g75;
import defpackage.kf1;
import defpackage.lf1;
import defpackage.qb2;
import defpackage.zb2;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class MaterialDynamicColorsKt {
    public static final g75 getColors(qb2 qb2Var, lf1 lf1Var, int i) {
        qb2Var.getClass();
        zb2 zb2VarC = qb2Var.c(lf1Var);
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(zb2VarC);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            ((Boolean) qb2Var.d.getValue()).booleanValue();
            zb2VarC.getClass();
            objP = new g75();
            b33Var.k0(objP);
        }
        return (g75) objP;
    }

    public static final f75 getM3Colors(qb2 qb2Var, lf1 lf1Var, int i) {
        qb2Var.getClass();
        zb2 zb2VarC = qb2Var.c(lf1Var);
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(zb2VarC);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new f75();
            b33Var.k0(objP);
        }
        return (f75) objP;
    }
}
