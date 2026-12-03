package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gi6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ fc5 h0;

    public /* synthetic */ gi6(f13 f13Var, Context context, fc5 fc5Var, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = context;
        this.h0 = fc5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        fc5 fc5Var = this.h0;
        Context context = this.Z;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                f13Var.a();
                fc5Var.getClass();
                m52.o(context, "link", "https://music.youtube.com/watch?v=" + fc5Var.a);
                e86 e86Var = jb9.a;
                wl1.x(context, R.string.look_copied, null);
                break;
            default:
                f13Var.a();
                tt3.M0(context, fc5Var);
                break;
        }
        return dj9Var;
    }
}
