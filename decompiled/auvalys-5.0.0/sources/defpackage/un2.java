package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class un2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ vn2 Y;

    public /* synthetic */ un2(vn2 vn2Var, byte b) {
        this.X = b;
        this.Y = vn2Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        vn2 vn2Var = this.Y;
        float[] fArr = (float[]) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                fArr.getClass();
                vn2Var.q.a(iIntValue, fArr);
                vn2Var.e.d(fArr, iIntValue, new un2(vn2Var, (byte) 1));
                break;
            default:
                fArr.getClass();
                vn2Var.I.a(iIntValue, fArr);
                break;
        }
        return dj9Var;
    }
}
