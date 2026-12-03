package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lt2 implements js2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ js2 Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ w13 h0;

    public /* synthetic */ lt2(js2 js2Var, Object obj, w13 w13Var, byte b) {
        this.X = b;
        this.Y = js2Var;
        this.Z = obj;
        this.h0 = w13Var;
    }

    @Override // defpackage.js2
    public final Object a(ks2 ks2Var, ek1 ek1Var) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        w13 w13Var = this.h0;
        Object obj = this.Z;
        js2 js2Var = this.Y;
        switch (b) {
            case 0:
                Object objS = y76.s(ek1Var, ks2Var, i40.i0, new ct2(w13Var, (ek1) null, (byte) 4), new js2[]{js2Var, (js2) obj});
                return objS == jm1Var ? objS : dj9Var;
            default:
                Object objA = js2Var.a(new io(ks2Var, (lj7) obj, (h13) w13Var, (byte) 3), ek1Var);
                return objA == jm1Var ? objA : dj9Var;
        }
    }
}
