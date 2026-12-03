package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q66 implements x88 {
    public final /* synthetic */ v66 a;
    public final /* synthetic */ w b;
    public final /* synthetic */ p66 c;

    public q66(v66 v66Var, w wVar, p66 p66Var) {
        this.a = v66Var;
        this.b = wVar;
        this.c = p66Var;
    }

    @Override // defpackage.x88
    public final float a(float f, float f2) {
        v66 v66Var = this.a;
        int iO = v66Var.o();
        e86 e86Var = v66Var.m;
        int i = ((n66) e86Var.getValue()).c + iO;
        if (i == 0) {
            return 0.0f;
        }
        int i2 = v66Var.e;
        if (f < 0.0f) {
            i2++;
        }
        int iB = v62.B(((int) (f2 / i)) + i2, 0, v66Var.n());
        v66Var.o();
        int i3 = ((n66) e86Var.getValue()).c;
        long j = i2;
        this.c.getClass();
        long j2 = j - 1;
        if (j2 < 0) {
            j2 = 0;
        }
        int i4 = (int) j2;
        long j3 = j + 1;
        if (j3 > 2147483647L) {
            j3 = 2147483647L;
        }
        int iAbs = Math.abs((v62.B(v62.B(iB, i4, (int) j3), 0, v66Var.n()) - i2) * i) - i;
        int i5 = iAbs >= 0 ? iAbs : 0;
        if (i5 == 0) {
            return i5;
        }
        return Math.signum(f) * i5;
    }

    @Override // defpackage.x88
    public final float b(float f) {
        v66 v66Var = this.a;
        s57 s57Var = v66Var.m().n;
        List list = v66Var.m().a;
        int size = list.size();
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            f85 f85Var = (f85) list.get(i);
            int iS = e32.s(v66Var.m());
            int i2 = -v66Var.m().f;
            int i3 = v66Var.m().d;
            int i4 = v66Var.m().b;
            int i5 = f85Var.j;
            v66Var.n();
            float fD = i5 - s57Var.D(iS, i4, i2, i3);
            if (fD <= 0.0f && fD > f3) {
                f3 = fD;
            }
            if (fD >= 0.0f && fD < f2) {
                f2 = fD;
            }
        }
        if (f3 == Float.NEGATIVE_INFINITY) {
            f3 = f2;
        }
        if (f2 == Float.POSITIVE_INFINITY) {
            f2 = f3;
        }
        if (!v66Var.d()) {
            if (x32.z(v66Var, f)) {
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                f2 = 0.0f;
            }
        }
        if (!v66Var.b()) {
            f3 = 0.0f;
            if (!x32.z(v66Var, f)) {
                f2 = 0.0f;
            }
        }
        Float fValueOf = Float.valueOf(f3);
        Float fValueOf2 = Float.valueOf(f2);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = ((Number) this.b.d(Float.valueOf(f), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
        if (fFloatValue3 != fFloatValue && fFloatValue3 != fFloatValue2 && fFloatValue3 != 0.0f) {
            jq3.c("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
        }
        if (fFloatValue3 == Float.POSITIVE_INFINITY || fFloatValue3 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return fFloatValue3;
    }
}
