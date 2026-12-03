package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mc5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ lz7 Y;
    public final /* synthetic */ v85 Z;

    public /* synthetic */ mc5(lz7 lz7Var, v85 v85Var, byte b) {
        this.X = b;
        this.Y = lz7Var;
        this.Z = v85Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        v85 v85Var = this.Z;
        lz7 lz7Var = this.Y;
        switch (b) {
            case 0:
                try {
                    v85Var.f((m85) lz7Var.get());
                    break;
                } catch (InterruptedException | CancellationException | ExecutionException e) {
                    r55.q0("MLSLegacyStub", "Library operation failed", e);
                    v85Var.f(null);
                }
            default:
                try {
                    List list = (List) lz7Var.get();
                    v85Var.f(list == null ? null : kg5.g(list));
                    break;
                } catch (InterruptedException | CancellationException | ExecutionException e2) {
                    r55.q0("MLSLegacyStub", "Library operation failed", e2);
                    v85Var.f(null);
                    return;
                }
        }
    }
}
