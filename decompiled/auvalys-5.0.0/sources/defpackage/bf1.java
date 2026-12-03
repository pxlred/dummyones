package defpackage;

import android.os.CancellationSignal;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf1 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yi8) obj).j(null);
                break;
            default:
                b69 b69Var = (b69) obj;
                if (b69Var != null) {
                    rc4 rc4Var = b69Var.d;
                    if (rc4Var != null) {
                        rc4Var.e(q79.b);
                    }
                    rc4 rc4Var2 = b69Var.d;
                    if (rc4Var2 != null) {
                        rc4Var2.f(q79.b);
                        break;
                    }
                }
                break;
        }
    }
}
