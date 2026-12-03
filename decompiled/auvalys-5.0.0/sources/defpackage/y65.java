package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y65 extends vx2 {
    public static final Object i = new Object();
    public final /* synthetic */ byte f = 0;
    public final Object g;
    public final Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y65(lf8 lf8Var, la9 la9Var, la9 la9Var2) {
        super(la9Var);
        this.h = lf8Var;
        this.g = la9Var2;
    }

    @Override // defpackage.vx2, defpackage.la9
    public int b(Object obj) {
        Object obj2;
        switch (this.f) {
            case 0:
                if (i == obj && (obj2 = this.h) != null) {
                    obj = obj2;
                }
                return this.e.b(obj);
            default:
                return super.b(obj);
        }
    }

    @Override // defpackage.vx2, defpackage.la9
    public final ia9 f(int i2, ia9 ia9Var, boolean z) {
        byte b = this.f;
        Object obj = this.h;
        switch (b) {
            case 0:
                this.e.f(i2, ia9Var, z);
                if (Objects.equals(ia9Var.b, obj) && z) {
                    ia9Var.b = i;
                }
                return ia9Var;
            default:
                lf8 lf8Var = (lf8) obj;
                long j = lf8Var.m;
                ia9 ia9VarF = ((la9) this.g).f(i2, ia9Var, z);
                w02.K("SpeedChangingMediaSource does not support Period instances starting after their Window.", ia9VarF.e <= 0);
                if (ia9VarF.d != -9223372036854775807L) {
                    w02.L(j == (-ia9VarF.e));
                    ia9VarF.d = lf8.C(ia9VarF.d, lf8Var.l, j);
                }
                return ia9VarF;
        }
    }

    @Override // defpackage.vx2, defpackage.la9
    public Object l(int i2) {
        switch (this.f) {
            case 0:
                Object objL = this.e.l(i2);
                return Objects.equals(objL, this.h) ? i : objL;
            default:
                return super.l(i2);
        }
    }

    @Override // defpackage.vx2, defpackage.la9
    public final ka9 m(int i2, ka9 ka9Var, long j) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                this.e.m(i2, ka9Var, j);
                if (Objects.equals(ka9Var.a, obj)) {
                    ka9Var.a = ka9.o;
                }
                return ka9Var;
            default:
                ka9 ka9VarM = ((la9) obj).m(i2, ka9Var, j);
                w02.K("SpeedChangingMediaSource does not support multiple Period instances per Window.", ka9VarM.l == ka9VarM.m);
                long j2 = ka9VarM.k;
                if (j2 != -9223372036854775807L) {
                    ka9VarM.k = ((lf8) this.h).l.v(j2);
                }
                return ka9VarM;
        }
    }

    public y65(la9 la9Var, Object obj, Object obj2) {
        super(la9Var);
        this.g = obj;
        this.h = obj2;
    }
}
