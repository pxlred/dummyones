package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vl2 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String h0;

    public /* synthetic */ vl2(wp7 wp7Var, String str, String str2, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.Z = str;
        this.h0 = str2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        switch (this.X) {
            case 0:
                im1 im1Var = (im1) obj;
                im1Var.getClass();
                return new f5a(im1Var, new cm2(this.Y, this.Z, this.h0, null, (byte) 0));
            default:
                im1 im1Var2 = (im1) obj;
                im1Var2.getClass();
                wp7 wp7Var = this.Y;
                bq bqVar = wp7Var.a;
                Map map = wp7Var.d;
                String str = (String) map.get("name");
                if (str == null) {
                    str = this.h0;
                }
                qh8 qh8Var = new qh8(im1Var2, bqVar, this.Z, str, (String) map.get("owner"), (String) map.get("cover"));
                qh8Var.e();
                return qh8Var;
        }
    }
}
