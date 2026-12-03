package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yz3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ fk6 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ ArrayList i0;

    public /* synthetic */ yz3(f13 f13Var, fk6 fk6Var, Context context, ArrayList arrayList, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = fk6Var;
        this.h0 = context;
        this.i0 = arrayList;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = this.i0;
        Context context = this.h0;
        fk6 fk6Var = this.Z;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                f13Var.a();
                String str = fk6Var.e;
                String str2 = fk6Var.b;
                nl6 nl6Var = nl6.a;
                if (!fk6Var.f) {
                    String strConcat = str != null ? "https://music.youtube.com/playlist?list=".concat(str) : zg5.f(str2, arrayList);
                    context.getClass();
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", strConcat);
                    if (str2 != null) {
                        intent.putExtra("android.intent.extra.SUBJECT", str2);
                    }
                    try {
                        context.startActivity(Intent.createChooser(intent, null).addFlags(268435456));
                        break;
                    } catch (Throwable unused) {
                        break;
                    }
                } else {
                    String str3 = fk6Var.a;
                    str3.getClass();
                    nl6.f.setValue(null);
                    nl6.b.setValue(str3);
                    break;
                }
            default:
                f13Var.a();
                String str4 = fk6Var.e;
                String str5 = fk6Var.b;
                nl6 nl6Var2 = nl6.a;
                if (!fk6Var.f) {
                    String strConcat2 = str4 != null ? "https://music.youtube.com/playlist?list=".concat(str4) : zg5.f(str5, arrayList);
                    context.getClass();
                    Intent intent2 = new Intent("android.intent.action.SEND");
                    intent2.setType("text/plain");
                    intent2.putExtra("android.intent.extra.TEXT", strConcat2);
                    if (str5 != null) {
                        intent2.putExtra("android.intent.extra.SUBJECT", str5);
                    }
                    try {
                        context.startActivity(Intent.createChooser(intent2, null).addFlags(268435456));
                        break;
                    } catch (Throwable unused2) {
                        break;
                    }
                } else {
                    String str6 = fk6Var.a;
                    str6.getClass();
                    nl6.f.setValue(null);
                    nl6.b.setValue(str6);
                    break;
                }
        }
        return dj9Var;
        return dj9Var;
    }
}
