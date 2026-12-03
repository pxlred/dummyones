package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ru implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ ru(Context context, String str, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object tg7Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        dj9 dj9Var2 = null;
        String str = this.Z;
        Context context = this.Y;
        switch (b) {
            case 0:
                String strM = u06.m("https://music.youtube.com/channel/", str);
                gd7 gd7Var = a66.a;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("Auvalys", strM));
                        dj9Var2 = dj9Var;
                    }
                    tg7Var = Boolean.valueOf(dj9Var2 != null);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Boolean bool = Boolean.FALSE;
                boolean z = tg7Var instanceof tg7;
                Object obj = tg7Var;
                if (z) {
                    obj = bool;
                }
                if (((Boolean) obj).booleanValue()) {
                    x32.P(context, R.string.pages_link_copied, new Object[0]);
                    break;
                }
                break;
            case 1:
                Object systemService = context.getSystemService("clipboard");
                ClipboardManager clipboardManager2 = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                if (clipboardManager2 != null) {
                    clipboardManager2.setPrimaryClip(ClipData.newPlainText("Auvalys", str));
                }
                Toast.makeText(context, R.string.imports_copied, 0).show();
                break;
            case 2:
                String string = context.getString(R.string.live_invite_text, str);
                string.getClass();
                try {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", string);
                    Intent intentCreateChooser = Intent.createChooser(intent, null);
                    if (!(context instanceof Activity)) {
                        intentCreateChooser.addFlags(268435456);
                    }
                    context.startActivity(intentCreateChooser);
                    break;
                } catch (Throwable unused) {
                    break;
                }
            default:
                String string2 = context.getString(R.string.temu_invite_text, str);
                string2.getClass();
                try {
                    Intent intent2 = new Intent("android.intent.action.SEND");
                    intent2.setType("text/plain");
                    intent2.putExtra("android.intent.extra.TEXT", string2);
                    Intent intentCreateChooser2 = Intent.createChooser(intent2, null);
                    if (!(context instanceof Activity)) {
                        intentCreateChooser2.addFlags(268435456);
                    }
                    context.startActivity(intentCreateChooser2);
                    break;
                } catch (Throwable unused2) {
                    break;
                }
        }
        return dj9Var;
        return dj9Var;
    }
}
