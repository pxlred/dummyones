package defpackage;

import ai.onnxruntime.R;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class a50 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ zq5 h0;

    public /* synthetic */ a50(h13 h13Var, zq5 zq5Var, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = zq5Var;
        this.h0 = zq5Var2;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.h0;
        zq5 zq5Var2 = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                zq5Var2.setValue(Boolean.TRUE);
                Boolean bool = (Boolean) zq5Var.getValue();
                bool.booleanValue();
                h13Var.b(bool);
                return dj9Var;
            default:
                List list = lu8.a;
                ku8 ku8VarA = lu8.a((String) zq5Var2.getValue());
                if (ku8VarA instanceof iu8) {
                    h13Var.b(((iu8) ku8VarA).a);
                    return dj9Var;
                }
                if (ku8VarA.equals(ju8.a)) {
                    zq5Var.setValue(Integer.valueOf(R.string.sync_wrong_version));
                    return dj9Var;
                }
                if (ku8VarA.equals(hu8.a)) {
                    zq5Var.setValue(Integer.valueOf(R.string.sync_not_local));
                    return dj9Var;
                }
                if (ku8VarA.equals(gu8.a)) {
                    zq5Var.setValue(Integer.valueOf(R.string.sync_not_a_code));
                    return dj9Var;
                }
                k91.d();
                return null;
        }
    }
}
