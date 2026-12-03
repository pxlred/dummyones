package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Build;
import android.widget.Toast;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mz3 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ mz3(bq bqVar, f13 f13Var, oc9 oc9Var, boolean z, zq5 zq5Var) {
        this.Y = bqVar;
        this.j0 = f13Var;
        this.Z = oc9Var;
        this.h0 = z;
        this.i0 = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        boolean z = this.h0;
        dj9 dj9Var = dj9.a;
        Object obj = this.i0;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.j0;
        switch (b) {
            case 0:
                ((h13) obj4).b(new ch5(new cm2((bq) obj3, (oc9) obj2, (zq5) obj, null, (byte) 1), !z));
                break;
            case 1:
                bq bqVar = (bq) obj3;
                rr5.Y(bqVar.b, null, null, new u04(bqVar, (oc9) obj2, this.h0, (zq5) obj, (ek1) null), 3);
                ((f13) obj4).a();
                break;
            default:
                o18 o18Var = (o18) obj4;
                Context context = (Context) obj3;
                u55 u55Var = (u55) obj2;
                File file = (File) obj;
                if (y18.a[o18Var.a.ordinal()] != 1) {
                    if (!q42.Y(context, o18Var, d6.b0(context, file), z ? "image/png" : "video/mp4")) {
                        Toast.makeText(context, R.string.lyrics_share_no_whatsapp, 0).show();
                        break;
                    }
                } else {
                    context.getClass();
                    if (Build.VERSION.SDK_INT < 29 && st3.m(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        u55Var.T("android.permission.WRITE_EXTERNAL_STORAGE");
                        break;
                    } else {
                        s38.h0(context, file, z);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ mz3(h13 h13Var, boolean z, bq bqVar, oc9 oc9Var, zq5 zq5Var) {
        this.j0 = h13Var;
        this.h0 = z;
        this.Y = bqVar;
        this.Z = oc9Var;
        this.i0 = zq5Var;
    }

    public /* synthetic */ mz3(o18 o18Var, Context context, u55 u55Var, File file, boolean z) {
        this.j0 = o18Var;
        this.Y = context;
        this.Z = u55Var;
        this.i0 = file;
        this.h0 = z;
    }
}
