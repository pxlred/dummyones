package defpackage;

import ai.onnxruntime.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class um3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ zq5 h0;

    public /* synthetic */ um3(Context context, zq5 zq5Var, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = zq5Var;
        this.h0 = zq5Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0109  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object tg7Var;
        String str;
        ClipboardManager clipboardManager;
        ClipData primaryClip;
        CharSequence charSequenceCoerceToText;
        String string;
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText2;
        String string2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.h0;
        zq5 zq5Var2 = this.Z;
        Context context = this.Y;
        switch (b) {
            case 0:
                Object systemService = context.getSystemService("clipboard");
                ClipboardManager clipboardManager2 = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                ClipData primaryClip2 = clipboardManager2 != null ? clipboardManager2.getPrimaryClip() : null;
                if (primaryClip2 == null) {
                    string = null;
                } else {
                    if (primaryClip2.getItemCount() <= 0) {
                        primaryClip2 = null;
                    }
                    if (primaryClip2 != null && (itemAt = primaryClip2.getItemAt(0)) != null && (charSequenceCoerceToText2 = itemAt.coerceToText(context)) != null && (string2 = charSequenceCoerceToText2.toString()) != null) {
                        string = rp8.D0(string2).toString();
                    }
                }
                if (string != null && string.length() != 0) {
                    zq5Var2.setValue(string);
                    zq5Var.setValue(null);
                    break;
                } else {
                    Toast.makeText(context, R.string.imports_clipboard_empty, 0).show();
                    break;
                }
                break;
            case 1:
                String str2 = ((String) zq5Var2.getValue()) + " " + ((String) zq5Var.getValue()) + " lyrics";
                try {
                    try {
                        context.startActivity(new Intent("android.intent.action.WEB_SEARCH").putExtra("query", str2).addFlags(268435456));
                        break;
                    } catch (RuntimeException unused) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/search?q=" + Uri.encode(str2))).addFlags(268435456));
                        break;
                    }
                } catch (RuntimeException unused2) {
                    break;
                }
            default:
                try {
                    clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (clipboardManager != null && (primaryClip = clipboardManager.getPrimaryClip()) != null) {
                    tg7Var = (primaryClip.getItemCount() == 0 || (charSequenceCoerceToText = primaryClip.getItemAt(0).coerceToText(context)) == null) ? null : charSequenceCoerceToText.toString();
                    if (tg7Var instanceof tg7) {
                        tg7Var = null;
                    }
                    str = (String) tg7Var;
                    if (str == null && !rp8.e0(str)) {
                        zq5Var2.setValue(rp8.D0(str).toString());
                        zq5Var.setValue(null);
                        break;
                    } else {
                        Toast.makeText(context, R.string.sync_clipboard_empty, 0).show();
                        break;
                    }
                }
                str = null;
                if (str == null) {
                    Toast.makeText(context, R.string.sync_clipboard_empty, 0).show();
                }
                break;
        }
        return dj9Var;
        return dj9Var;
    }
}
