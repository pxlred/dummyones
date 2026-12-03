package defpackage;

import android.util.Pair;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s12 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ byte Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s12(t12 t12Var, int i, Object obj) {
        this.X = (byte) 0;
        this.Z = t12Var;
        this.Y = i;
        this.h0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        byte b2 = this.Y;
        Object obj = this.h0;
        Object obj2 = this.Z;
        switch (b) {
            case 0:
                ((xw6) ((t12) obj2).c).i(b2, obj);
                break;
            case 1:
                ea2 ea2Var = (ea2) obj2;
                ((fa2) obj).k(ea2Var.a, ea2Var.b, b2);
                break;
            default:
                Pair pair = (Pair) obj;
                ((eg5) obj2).Y.h.k(((Integer) pair.first).intValue(), (tf5) pair.second, b2);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s12(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = i;
    }
}
