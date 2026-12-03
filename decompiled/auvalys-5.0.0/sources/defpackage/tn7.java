package defpackage;

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tn7 implements qn7, qo7 {
    public final /* synthetic */ rn7 X;
    public ei4 Y;
    public ka4 Z;

    public tn7(rn7 rn7Var) {
        this.X = rn7Var;
        Object objE = rn7Var.e("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objE instanceof Bundle ? (Bundle) objE : null;
        if (bundle != null && this.Z == null) {
            ka4 ka4Var = new ka4(new xb5(this, new vy5(this, (byte) 21)));
            this.Z = ka4Var;
            ka4Var.b0(bundle);
        }
        rn7Var.a("androidx.savedstate.SavedStateRegistry", new vy5(this, (byte) 20));
    }

    @Override // defpackage.qn7
    public final pn7 a(String str, f13 f13Var) {
        return this.X.a(str, f13Var);
    }

    @Override // defpackage.qn7
    public final boolean c(Object obj) {
        return this.X.c(obj);
    }

    @Override // defpackage.qn7
    public final Map d() {
        return this.X.d();
    }

    @Override // defpackage.qn7
    public final Object e(String str) {
        return this.X.e(str);
    }

    @Override // defpackage.qo7
    public final ya4 f() {
        ka4 ka4Var = this.Z;
        if (ka4Var == null) {
            ka4 ka4Var2 = new ka4(new xb5(this, new vy5(this, (byte) 21)));
            this.Z = ka4Var2;
            ka4Var2.b0(null);
            ka4Var = ka4Var2;
        }
        return (ya4) ka4Var.Z;
    }

    @Override // defpackage.bi4
    public final ei4 g() {
        ei4 ei4Var = this.Y;
        if (ei4Var != null) {
            return ei4Var;
        }
        ei4 ei4Var2 = new ei4(this, false);
        this.Y = ei4Var2;
        return ei4Var2;
    }
}
