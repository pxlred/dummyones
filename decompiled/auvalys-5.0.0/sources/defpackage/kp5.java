package defpackage;

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kp5 implements qr9 {
    public final /* synthetic */ byte a;
    public final cr9 b;

    public kp5() {
        this.a = (byte) 1;
        this.b = new fh6();
    }

    @Override // defpackage.qr9
    public final sr9 a(Context context, v81 v81Var, qi0 qi0Var, rr9 rr9Var, Executor executor, long j, boolean z) {
        switch (this.a) {
            case 0:
                return new lp5(qi0Var, v81Var, this.b, rr9Var, context, executor, z);
            default:
                try {
                    return ((qr9) SingleInputVideoGraph$Factory.class.getConstructor(cr9.class).newInstance((fh6) this.b)).a(context, v81Var, qi0Var, rr9Var, executor, j, z);
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
        }
    }

    public kp5(cr9 cr9Var) {
        this.a = (byte) 0;
        this.b = cr9Var;
    }
}
