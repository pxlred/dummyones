package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sb4 implements x88 {
    public final /* synthetic */ wb4 a;

    public sb4(wb4 wb4Var) {
        this.a = wb4Var;
    }

    @Override // defpackage.x88
    public final float a(float f, float f2) {
        float fAbs = Math.abs(f2);
        List list = this.a.j().l;
        int i = 0;
        if (!list.isEmpty()) {
            int size = list.size();
            int size2 = list.size();
            int i2 = 0;
            while (i < size2) {
                i2 += ((rb4) list.get(i)).q;
                i++;
            }
            i = i2 / size;
        }
        float f3 = fAbs - i;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        return Math.signum(f2) * f3;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0094  */
    @Override // defpackage.x88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float b(float f) {
        wb4 wb4Var = this.a;
        List list = wb4Var.j().l;
        int size = list.size();
        float f2 = Float.NEGATIVE_INFINITY;
        float f3 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            rb4 rb4Var = (rb4) list.get(i);
            rb4 rb4Var2 = rb4Var != null ? rb4Var : null;
            if (rb4Var2 == null || !rb4Var2.w) {
                qb4 qb4VarJ = wb4Var.j();
                q26 q26Var = qb4VarJ.q;
                q26 q26Var2 = q26.X;
                qb4VarJ.i();
                int i2 = wb4Var.j().m;
                int i3 = wb4Var.j().r;
                int i4 = rb4Var.q;
                int i5 = rb4Var.p;
                int i6 = wb4Var.j().o;
                float f4 = i5 - 0.0f;
                if (f4 <= 0.0f && f4 > f2) {
                    f2 = f4;
                }
                if (f4 >= 0.0f && f4 < f3) {
                    f3 = f4;
                }
            }
        }
        char c = Math.abs(f) >= ((qb4) wb4Var.f.getValue()).i.D0(400.0f) ? f > 0.0f ? (char) 1 : (char) 2 : (char) 0;
        if (c == 0) {
            if (Math.abs(f3) <= Math.abs(f2)) {
                f2 = f3;
            }
        } else if (c != 1) {
            if (c != 2) {
                f2 = 0.0f;
            }
        }
        if (f2 == Float.POSITIVE_INFINITY || f2 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return f2;
    }
}
