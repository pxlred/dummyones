package defpackage;

import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zy3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ String i0;

    public /* synthetic */ zy3(f13 f13Var, Context context, String str, String str2, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = context;
        this.h0 = str;
        this.i0 = str2;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.i0;
        String str2 = this.h0;
        Context context = this.Z;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                f13Var.a();
                String strConcat = "https://music.youtube.com/playlist?list=".concat(rp8.m0(str2, "MPSP"));
                context.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", strConcat);
                if (str != null) {
                    intent.putExtra("android.intent.extra.SUBJECT", str);
                }
                try {
                    context.startActivity(Intent.createChooser(intent, null).addFlags(268435456));
                    break;
                } catch (Throwable unused) {
                    break;
                }
            case 1:
                f13Var.a();
                str2.getClass();
                String strConcat2 = "https://music.youtube.com/channel/".concat(str2);
                context.getClass();
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", strConcat2);
                if (str != null) {
                    intent2.putExtra("android.intent.extra.SUBJECT", str);
                }
                try {
                    context.startActivity(Intent.createChooser(intent2, null).addFlags(268435456));
                    break;
                } catch (Throwable unused2) {
                    break;
                }
            default:
                f13Var.a();
                str2.getClass();
                String strConcat3 = "https://music.youtube.com/channel/".concat(str2);
                context.getClass();
                Intent intent3 = new Intent("android.intent.action.SEND");
                intent3.setType("text/plain");
                intent3.putExtra("android.intent.extra.TEXT", strConcat3);
                if (str != null) {
                    intent3.putExtra("android.intent.extra.SUBJECT", str);
                }
                try {
                    context.startActivity(Intent.createChooser(intent3, null).addFlags(268435456));
                    break;
                } catch (Throwable unused3) {
                    break;
                }
        }
        return dj9Var;
        return dj9Var;
        return dj9Var;
    }
}
