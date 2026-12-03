package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pk5 extends kl5 implements gg1, h74 {
    public LinkedHashMap s0;

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        float f = ((d72) dt1.M(this, zs3.c)).X;
        if (f < 0.0f) {
            f = 0.0f;
        }
        ud6 ud6VarS = x75Var.S(j);
        boolean z = this.r0 && !Float.isNaN(f) && d72.a(f, 0.0f) > 0;
        int iM0 = !Float.isNaN(f) ? e85Var.M0(f) : 0;
        int iMax = ud6VarS.X;
        if (z) {
            iMax = Math.max(iMax, iM0);
        }
        int iMax2 = ud6VarS.Y;
        if (z) {
            iMax2 = Math.max(iMax2, iM0);
        }
        if (z) {
            LinkedHashMap linkedHashMap = this.s0;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.s0 = linkedHashMap;
            }
            sp9 sp9Var = zs3.b;
            int iRound = Math.round((iM0 - ud6VarS.X) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(sp9Var, Integer.valueOf(iRound));
            we3 we3Var = zs3.a;
            int iRound2 = Math.round((iM0 - ud6VarS.Y) / 2.0f);
            linkedHashMap.put(we3Var, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map map = this.s0;
        if (map == null) {
            map = he2.X;
        }
        return e85Var.c0(iMax, iMax2, map, new rr3(iMax, ud6VarS, iMax2));
    }
}
