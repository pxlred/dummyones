package defpackage;

import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xi3 implements hm9 {
    public final /* synthetic */ byte X;
    public final mq5 Y;

    public xi3(mq5 mq5Var, byte b) {
        this.X = b;
        switch (b) {
            case 1:
                this.Y = mq5Var;
                i30 i30Var = ty8.L;
                Class cls = (Class) mq5Var.a(i30Var, null);
                if (cls != null && !cls.equals(tj3.class)) {
                    df5.s("Invalid target class configuration for ", this, ": ", cls);
                    throw null;
                }
                mq5Var.y(im9.b0, km9.X);
                mq5Var.y(i30Var, tj3.class);
                i30 i30Var2 = ty8.K;
                if (mq5Var.a(i30Var2, null) == null) {
                    mq5Var.y(i30Var2, tj3.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 2:
                this.Y = mq5Var;
                i30 i30Var3 = ty8.L;
                Class cls2 = (Class) mq5Var.a(i30Var3, null);
                if (cls2 != null && !cls2.equals(lv6.class)) {
                    df5.s("Invalid target class configuration for ", this, ": ", cls2);
                    throw null;
                }
                mq5Var.y(im9.b0, km9.Y);
                mq5Var.y(i30Var3, lv6.class);
                i30 i30Var4 = ty8.K;
                if (mq5Var.a(i30Var4, null) == null) {
                    mq5Var.y(i30Var4, lv6.class.getCanonicalName() + "-" + UUID.randomUUID());
                }
                i30 i30Var5 = gk3.w;
                if (((Integer) mq5Var.a(i30Var5, -1)).intValue() == -1) {
                    mq5Var.y(i30Var5, 2);
                    return;
                }
                return;
            default:
                this.Y = mq5Var;
                i30 i30Var6 = ty8.L;
                Class cls3 = (Class) mq5Var.a(i30Var6, null);
                if (cls3 != null && !cls3.equals(aj3.class)) {
                    df5.s("Invalid target class configuration for ", this, ": ", cls3);
                    throw null;
                }
                mq5Var.y(im9.b0, km9.Z);
                mq5Var.y(i30Var6, aj3.class);
                i30 i30Var7 = ty8.K;
                if (mq5Var.a(i30Var7, null) == null) {
                    mq5Var.y(i30Var7, aj3.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    @Override // defpackage.nm2
    public final mq5 g() {
        switch (this.X) {
        }
        return this.Y;
    }

    @Override // defpackage.hm9
    public final im9 k() {
        byte b = this.X;
        mq5 mq5Var = this.Y;
        switch (b) {
            case 0:
                return new fj3(k26.m(mq5Var));
            case 1:
                return new uj3(k26.m(mq5Var));
            default:
                return new mv6(k26.m(mq5Var));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xi3(byte b) {
        this(mq5.v(), (byte) 0);
        this.X = b;
        switch (b) {
            case 1:
                this(mq5.v(), (byte) 1);
                break;
            case 2:
                this(mq5.v(), (byte) 2);
                break;
            default:
                break;
        }
    }
}
