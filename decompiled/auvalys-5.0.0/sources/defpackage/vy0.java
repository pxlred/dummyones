package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vy0 implements f13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ vy0(bq bqVar, Context context, f13 f13Var, long j) {
        this.h0 = bqVar;
        this.Y = context;
        this.i0 = f13Var;
        this.Z = j;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        Object obj = this.i0;
        Context context = this.Y;
        Object obj2 = this.h0;
        switch (b) {
            case 0:
                long j = this.Z;
                zy0 zy0Var = new zy0(context, (String) obj2, j);
                return new lz0((gx9) obj, new yy0(j, new xy0(4, zy0Var, zy0.class, "readAt", "readAt(J[BII)I", 0, (byte) 1), new de(0, zy0Var, zy0.class, "close", "close()V", 0, (byte) 7)));
            default:
                bq bqVar = (bq) obj2;
                ck1 ck1Var = bqVar.b;
                px1 px1Var = w32.a;
                rr5.Y(ck1Var, mw1.Z, null, new lu0(bqVar, this.Z, (ek1) null, (byte) 3), 2);
                Handler handler = io5.a;
                io5.a(context, R.string.menus_msg_removed_history, new Object[0], false);
                ((f13) obj).a();
                return dj9.a;
        }
    }

    public /* synthetic */ vy0(Context context, String str, long j, gx9 gx9Var) {
        this.Y = context;
        this.h0 = str;
        this.Z = j;
        this.i0 = gx9Var;
    }
}
