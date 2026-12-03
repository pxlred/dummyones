package defpackage;

import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gm0 implements nm2, hm9 {
    public final /* synthetic */ byte X;
    public final mq5 Y;

    public gm0(byte b) {
        this.X = b;
        switch (b) {
            case 1:
                mq5 mq5VarV = mq5.v();
                this.Y = mq5VarV;
                i30 i30Var = ty8.L;
                Class cls = (Class) mq5VarV.a(i30Var, null);
                if (cls != null && !cls.equals(cs0.class)) {
                    df5.s("Invalid target class configuration for ", this, ": ", cls);
                    throw null;
                }
                mq5VarV.y(i30Var, cs0.class);
                i30 i30Var2 = ty8.K;
                if (mq5VarV.a(i30Var2, null) == null) {
                    mq5VarV.y(i30Var2, cs0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 2:
                this.Y = mq5.v();
                return;
            default:
                this.Y = mq5.v();
                return;
        }
    }

    public hm0 a() {
        return new hm0(k26.m(this.Y), (byte) 22);
    }

    public void b(wg1 wg1Var) {
        wg1Var.getClass();
        for (i30 i30Var : wg1Var.c()) {
            i30Var.getClass();
            this.Y.x(i30Var, wg1Var.i(i30Var), wg1Var.d(i30Var));
        }
    }

    @Override // defpackage.nm2
    public mq5 g() {
        switch (this.X) {
            case 0:
                throw null;
            case 1:
            default:
                return this.Y;
            case 2:
                throw null;
        }
    }

    @Override // defpackage.hm9
    public im9 k() {
        return new fo8(k26.m(this.Y));
    }

    public gm0(mq5 mq5Var) {
        this.X = (byte) 3;
        this.Y = mq5Var;
        i30 i30Var = ty8.L;
        Class cls = (Class) mq5Var.a(i30Var, null);
        if (cls != null && !cls.equals(eo8.class)) {
            df5.s("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        mq5Var.y(im9.b0, km9.i0);
        mq5Var.y(i30Var, eo8.class);
        i30 i30Var2 = ty8.K;
        if (mq5Var.a(i30Var2, null) == null) {
            mq5Var.y(i30Var2, eo8.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }
}
