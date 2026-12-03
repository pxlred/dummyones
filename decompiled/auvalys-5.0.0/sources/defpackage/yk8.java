package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yk8 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ j67 Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ float i0;

    public /* synthetic */ yk8(j67 j67Var, wp7 wp7Var, Context context, float f) {
        this.Y = j67Var;
        this.Z = wp7Var;
        this.h0 = context;
        this.i0 = f;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        float f = this.i0;
        Context context = this.h0;
        wp7 wp7Var = this.Z;
        j67 j67Var = this.Y;
        lb4 lb4Var = (lb4) obj;
        switch (b) {
            case 0:
                lb4Var.getClass();
                List listM1 = i81.m1(j67Var.b, 100);
                lb4Var.c0(listM1.size(), new ls7(new mh8((byte) 3), listM1, (byte) 22), new vv4(listM1, (byte) 27), new ce1(2039820996, true, new gl8(listM1, context, f, wp7Var)));
                break;
            default:
                lb4Var.getClass();
                List listM12 = i81.m1(j67Var.c, 100);
                lb4Var.c0(listM12.size(), new ls7(new mh8((byte) 2), listM12, (byte) 23), new vv4(listM12, (byte) 28), new ce1(2039820996, true, new gl8(listM12, wp7Var, context, f)));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ yk8(j67 j67Var, Context context, float f, wp7 wp7Var) {
        this.Y = j67Var;
        this.h0 = context;
        this.i0 = f;
        this.Z = wp7Var;
    }
}
