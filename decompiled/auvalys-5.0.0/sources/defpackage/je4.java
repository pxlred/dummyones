package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class je4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ je4(h13 h13Var, Object obj, Object obj2, float f, byte b) {
        this.X = b;
        this.Z = h13Var;
        this.h0 = obj;
        this.i0 = obj2;
        this.Y = f;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = 2;
        switch (this.X) {
            case 0:
                h13 h13Var = (h13) this.Z;
                ya4 ya4Var = (ya4) this.h0;
                k94 k94Var = (k94) this.i0;
                float f = this.Y;
                p84 p84Var = (p84) obj;
                p84Var.getClass();
                p84.a0(p84Var, "head", new ad4((byte) 29), new ce1(-766820984, true, new pe4(ya4Var, k94Var, f, b)), 4);
                h13Var.b(p84Var);
                break;
            case 1:
                float[] fArr = (float[]) this.Z;
                float f2 = this.Y;
                mx0 mx0Var = (mx0) this.h0;
                yp4 yp4Var = (yp4) this.i0;
                x64 x64Var = (x64) obj;
                x64Var.getClass();
                long jR = x64Var.R(0L);
                int i = (int) (jR >> 32);
                fArr[0] = Float.intBitsToFloat(i) - f2;
                int i2 = (int) (jR & 4294967295L);
                fArr[1] = Float.intBitsToFloat(i2) - f2;
                fArr[2] = Float.intBitsToFloat(i) + ((int) (x64Var.D() >> 32)) + f2;
                fArr[3] = Float.intBitsToFloat(i2) + ((int) (x64Var.D() & 4294967295L)) + f2;
                if (tt3.o0(mx0Var.a, yp4Var.a)) {
                    mx0Var.b.setValue(new ah5(fArr[0], fArr[1], fArr[2], fArr[3]));
                }
                break;
            case 2:
                h13 h13Var2 = (h13) this.Z;
                h13 h13Var3 = (h13) this.h0;
                x31 x31Var = (x31) this.i0;
                h13Var2.b(h13Var3.b(Float.valueOf((((Float) obj).floatValue() * this.Y) + x31Var.a)));
                break;
            default:
                ArrayList arrayList = (ArrayList) this.Z;
                float f3 = this.Y;
                wp7 wp7Var = (wp7) this.h0;
                bq bqVar = (bq) this.i0;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4Var.c0(arrayList.size(), new ls7(new hg8((byte) 8), arrayList, (byte) 24), new lk(arrayList, (byte) 3), new ce1(802480018, true, new gl8(arrayList, f3, wp7Var, bqVar)));
                break;
        }
        return dj9.a;
    }

    public /* synthetic */ je4(Object obj, float f, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = f;
        this.h0 = obj2;
        this.i0 = obj3;
    }
}
