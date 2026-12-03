package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sv3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float[] Y;

    public /* synthetic */ sv3(float[] fArr, byte b) {
        this.X = b;
        this.Y = fArr;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        float[] fArr = this.Y;
        switch (b) {
            case 0:
                x64 x64Var = (x64) obj;
                x64Var.getClass();
                long jR = x64Var.R(0L);
                fArr[0] = Float.intBitsToFloat((int) (jR >> 32));
                fArr[1] = Float.intBitsToFloat((int) (4294967295L & jR));
                break;
            case 1:
                x64 x64Var2 = (x64) obj;
                x64Var2.getClass();
                long jR2 = x64Var2.R(0L);
                fArr[0] = Float.intBitsToFloat((int) (jR2 >> 32));
                fArr[1] = Float.intBitsToFloat((int) (4294967295L & jR2));
                break;
            case 2:
                break;
            case 3:
                x64 x64Var3 = (x64) obj;
                x64Var3.getClass();
                long jR3 = x64Var3.R(0L);
                fArr[0] = Float.intBitsToFloat((int) (jR3 >> 32));
                fArr[1] = Float.intBitsToFloat((int) (4294967295L & jR3));
                break;
            default:
                x64 x64Var4 = (x64) obj;
                x64Var4.getClass();
                long jR4 = x64Var4.R(0L);
                fArr[0] = Float.intBitsToFloat((int) (jR4 >> 32));
                fArr[1] = Float.intBitsToFloat((int) (4294967295L & jR4));
                break;
        }
        return dj9Var;
    }
}
