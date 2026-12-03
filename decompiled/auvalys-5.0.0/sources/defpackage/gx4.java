package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gx4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ v05[] Y;

    public /* synthetic */ gx4(v05[] v05VarArr, byte b) {
        this.X = b;
        this.Y = v05VarArr;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        boolean z = false;
        v05[] v05VarArr = this.Y;
        switch (b) {
            case 0:
                v05 v05Var = v05VarArr[0];
                if (v05Var != null && v05Var.e(System.nanoTime())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                v05 v05Var2 = v05VarArr[0];
                if (v05Var2 != null && v05Var2.e(System.nanoTime())) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
