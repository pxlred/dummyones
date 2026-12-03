package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sz3 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ bq Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ f13 i0;

    public /* synthetic */ sz3(bq bqVar, f13 f13Var, Context context, String str) {
        this.Z = bqVar;
        this.i0 = f13Var;
        this.Y = context;
        this.h0 = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        String str = this.h0;
        bq bqVar = this.Z;
        dj9 dj9Var = dj9.a;
        Context context = this.Y;
        f13 f13Var = this.i0;
        switch (b) {
            case 0:
                rr5.Y(bqVar.b, null, null, new pv(context, bqVar, str, null), 3);
                f13Var.a();
                break;
            case 1:
                List listY = r55.Y(str);
                context.getClass();
                bqVar.getClass();
                l62 l62Var = l62.a;
                if (!listY.isEmpty()) {
                    Context applicationContext = context.getApplicationContext();
                    ck1 ck1Var = bqVar.b;
                    px1 px1Var = w32.a;
                    rr5.Y(ck1Var, mw1.Z, null, new f81(bqVar, null, applicationContext, listY), 2);
                }
                Handler handler = io5.a;
                io5.a(context, R.string.menus_msg_removed_cache, new Object[0], false);
                f13Var.a();
                break;
            case 2:
                f13Var.a();
                context.getClass();
                bq bqVar2 = this.Z;
                bqVar2.getClass();
                String str2 = this.h0;
                str2.getClass();
                l62 l62Var2 = l62.a;
                Context applicationContext2 = context.getApplicationContext();
                applicationContext2.getClass();
                if (Build.VERSION.SDK_INT >= 29) {
                    ck1 ck1Var2 = bqVar2.b;
                    px1 px1Var2 = w32.a;
                    rr5.Y(ck1Var2, mw1.Z, null, new ji6(applicationContext2, bqVar2, str2, (ek1) null, (byte) 8), 2);
                    break;
                } else {
                    Handler handler2 = io5.a;
                    io5.a(applicationContext2, R.string.downloads_save_needs_android10, new Object[0], false);
                    break;
                }
            default:
                f13Var.a();
                rr5.Y(bqVar.b, null, null, new k56(context, str, null, (byte) 0), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ sz3(f13 f13Var, bq bqVar, Context context, String str) {
        this.i0 = f13Var;
        this.Z = bqVar;
        this.Y = context;
        this.h0 = str;
    }

    public /* synthetic */ sz3(f13 f13Var, Context context, bq bqVar, String str) {
        this.i0 = f13Var;
        this.Y = context;
        this.Z = bqVar;
        this.h0 = str;
    }

    public /* synthetic */ sz3(Context context, bq bqVar, String str, f13 f13Var) {
        this.Y = context;
        this.Z = bqVar;
        this.h0 = str;
        this.i0 = f13Var;
    }
}
