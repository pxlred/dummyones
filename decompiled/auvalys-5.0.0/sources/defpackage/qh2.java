package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qh2 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ wp7 Z;

    public /* synthetic */ qh2(Context context, wp7 wp7Var, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = wp7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        wp7 wp7Var = this.Z;
        Context context = this.Y;
        switch (b) {
            case 0:
                im1 im1Var = (im1) obj;
                im1Var.getClass();
                context.getClass();
                return new a30(context, new w20(context, wp7Var.a.c), im1Var);
            default:
                String str = (String) obj;
                str.getClass();
                e86 e86Var = jb9.a;
                String string = context.getString(R.string.share_pl_saved);
                string.getClass();
                String string2 = context.getString(R.string.share_pl_open);
                string2.getClass();
                jb9.a(string, string2, new bw4(wp7Var, str, (byte) 3));
                return dj9.a;
        }
    }
}
