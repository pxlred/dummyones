package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b13 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ b13(Object obj, float f, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = f;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Z;
        switch (b) {
            case 0:
                ej6 ej6Var = (ej6) obj2;
                float f = ((y70) obj).c;
                ej6Var.i();
                rr5.Y(ej6Var.a, null, null, new g3(ej6Var, this.Y, f, null, (byte) 2), 3);
                return dj9Var;
            default:
                Object objG = ((s47) obj2).a.g(ek1Var, new Float(yf9.i(((y70) obj).c, 0.35f, 1.0f, this.Y)));
                return objG == jm1.X ? objG : dj9Var;
        }
    }
}
