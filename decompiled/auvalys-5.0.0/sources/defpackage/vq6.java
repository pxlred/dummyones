package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.view.TextureView;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vq6 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ vq6(byte b) {
        this.X = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x014f  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        String str;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return yq6.v(((Float) obj).floatValue());
            case 1:
                return yq6.v(((Float) obj).floatValue());
            case 2:
                return yq6.v(((Float) obj).floatValue());
            case 3:
                return yq6.v(((Float) obj).floatValue());
            case 4:
                return yq6.u(((Float) obj).floatValue());
            case 5:
                return yq6.v(((Float) obj).floatValue());
            case 6:
                return yq6.u(((Float) obj).floatValue());
            case 7:
                return yq6.u(((Float) obj).floatValue());
            case 8:
                return yq6.u(((Float) obj).floatValue());
            case 9:
                return yq6.v(((Float) obj).floatValue());
            case DictionaryEntry.BASE_FORM /* 10 */:
                or6 or6Var = (or6) obj;
                or6Var.getClass();
                short s = or6Var.X;
                short s2 = or6Var.Y;
                return s < s2 ? vp6.e : s > s2 ? vp6.f : vp6.g;
            case DictionaryEntry.READING /* 11 */:
                tr6 tr6Var = (tr6) obj;
                tr6Var.getClass();
                return tr6Var.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                a34Var.a = false;
                return dj9Var;
            case 13:
                Context context = (Context) obj;
                context.getClass();
                return new TextureView(context);
            case 14:
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                dd6 dd6Var = fp6Var.h;
                return fp6.a(fp6Var, null, null, null, null, null, null, 0.0f, new dd6(dd6Var.f, dd6Var.g, dd6Var.h, dd6Var.i, 1567), null, null, null, null, 0, null, null, 24447);
            case 15:
                fp6 fp6Var2 = (fp6) obj;
                fp6Var2.getClass();
                c53 c53Var = fp6Var2.e;
                return fp6.a(fp6Var2, null, null, null, null, new c53(c53Var.k, 3071, c53Var.m), null, 0.0f, null, null, null, null, null, 0, null, null, 32751);
            case 16:
                fp6 fp6Var3 = (fp6) obj;
                return fp6.a(fp6Var3, null, null, null, null, null, null, 0.0f, dd6.a(fp6Var3.h, 1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f, 0.0f, null, false, null, 2016), null, null, null, null, 0, null, null, 24447);
            case 17:
                ((Context) obj).getClass();
                return ge2.X;
            case 18:
                return yv6.b;
            case 19:
                Context context2 = (Context) obj;
                List<ResolveInfo> listQueryIntentActivities = context2.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0);
                ArrayList arrayList = new ArrayList(listQueryIntentActivities.size());
                int size = listQueryIntentActivities.size();
                for (int i = 0; i < size; i++) {
                    ResolveInfo resolveInfo = listQueryIntentActivities.get(i);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (!context2.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported && ((str = activityInfo.permission) == null || context2.checkSelfPermission(str) == 0)) {
                            arrayList.add(resolveInfo);
                        }
                    }
                }
                return arrayList;
            case 20:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                a34Var2.b = false;
                a34Var2.e = true;
                return dj9Var;
            case 21:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 22:
                n54 n54Var = (n54) obj;
                n54Var.a = (short) 6000;
                Float fValueOf = Float.valueOf(90.0f);
                n54Var.a(fValueOf, 300).b = new iq1(0.05f, 0.7f, 0.1f, 1.0f);
                n54Var.a(fValueOf, 1500);
                Float fValueOf2 = Float.valueOf(180.0f);
                n54Var.a(fValueOf2, 1800);
                n54Var.a(fValueOf2, 3000);
                Float fValueOf3 = Float.valueOf(270.0f);
                n54Var.a(fValueOf3, 3300);
                n54Var.a(fValueOf3, 4500);
                Float fValueOf4 = Float.valueOf(360.0f);
                n54Var.a(fValueOf4, 4800);
                n54Var.a(fValueOf4, 6000);
                return dj9Var;
            case 23:
                uw7.k((ww7) obj, ty6.d);
                return dj9Var;
            case 24:
                ((List) obj).getClass();
                return dj9Var;
            case 25:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.b(ww7Var);
                return dj9Var;
            case 26:
                jn jnVar = (jn) obj;
                jnVar.getClass();
                return jnVar.a(new pj1(qf2.c(rw.h0(220, 60, null, 4), 0.0f, 2), qf2.d(rw.h0(120, 0, null, 6), 0.0f, 2)), y76.m(new i07((byte) 2), 1));
            case 27:
                ((ww7) obj).getClass();
                return dj9Var;
            case 28:
                ww7 ww7Var2 = (ww7) obj;
                ww7Var2.getClass();
                uw7.b(ww7Var2);
                return dj9Var;
            default:
                hx6 hx6Var = (hx6) obj;
                hx6Var.getClass();
                return dd7.a(hx6Var.getClass());
        }
    }
}
