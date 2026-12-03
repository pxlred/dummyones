package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ip4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ ip4(f13 f13Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                if (str.length() <= 120) {
                    zq5Var.setValue(str);
                    f13Var.a();
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    zq5Var.setValue(uri);
                    break;
                } else {
                    f13Var.a();
                    break;
                }
            default:
                f68 f68Var = (f68) obj;
                float fFloatValue = ((Number) f13Var.a()).floatValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (f68Var.a >> 32)) * fFloatValue;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (f68Var.a & 4294967295L)) * fFloatValue;
                if (Float.intBitsToFloat((int) (((f68) zq5Var.getValue()).a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((f68) zq5Var.getValue()).a & 4294967295L)) != fIntBitsToFloat2) {
                    zq5Var.setValue(new f68((Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)));
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
