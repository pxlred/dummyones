package defpackage;

import android.content.Intent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ko3 {
    public static final sj8 a = k75.k(null);

    public static void a(Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        switch (action.hashCode()) {
            case -1173264947:
                if (!action.equals("android.intent.action.SEND")) {
                    return;
                }
                break;
            case -1173171990:
                if (!action.equals("android.intent.action.VIEW")) {
                    return;
                }
                break;
            case -473278653:
                if (!action.equals("com.auvalys.music.action.SEARCH")) {
                    return;
                }
                break;
            case 706111072:
                if (!action.equals("com.auvalys.music.action.LIBRARY")) {
                    return;
                }
                break;
            case 1865807226:
                if (!action.equals("android.nfc.action.NDEF_DISCOVERED")) {
                    return;
                }
                break;
            default:
                return;
        }
        sj8 sj8Var = a;
        sj8Var.getClass();
        sj8Var.n(null, intent);
    }
}
