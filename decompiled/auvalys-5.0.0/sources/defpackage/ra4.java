package defpackage;

import ai.onnxruntime.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ra4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ ra4(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object jk7Var;
        byte b = 10;
        boolean z = true;
        ek1 ek1Var = null;
        switch (this.X) {
            case 0:
                j12 j12Var = (j12) this.Y;
                v66 v66Var = (v66) this.Z;
                k66 k66Var = (k66) j12Var.getValue();
                break;
            case 1:
                break;
            case 2:
                ((wp7) this.Y).e.b((kk7) this.Z);
                break;
            case 3:
                ((h13) ((ya4) this.Y).Y).b((dd4) this.Z);
                break;
            case 4:
                im1 im1Var = (im1) this.Y;
                zq5 zq5Var = (zq5) this.Z;
                zq5Var.setValue(Boolean.TRUE);
                rr5.Y(im1Var, null, null, new d7(zq5Var, ek1Var, b), 3);
                break;
            case 5:
                fh4 fh4Var = (fh4) this.Y;
                wb4 wb4Var = fh4Var.f;
                wb4 wb4Var2 = fh4Var.g;
                zq5 zq5Var2 = (zq5) this.Z;
                int iOrdinal = ((dd4) zq5Var2.getValue()).ordinal();
                if (iOrdinal == 2) {
                    break;
                } else if (iOrdinal == 5) {
                    break;
                } else {
                    k94 k94VarA = fh4Var.a((dd4) zq5Var2.getValue());
                    break;
                }
            case 6:
                ((aj0) this.Y).c1(ce4.B, Integer.valueOf(v62.B(k75.m0(((a86) this.Z).h()), 1, 100)));
                break;
            case 7:
                yz7 yz7Var = (yz7) this.Y;
                ih4 ih4Var = (ih4) this.Z;
                l0 l0Var = yz7Var.a.e;
                Map mapSingletonMap = Collections.singletonMap("id", ih4Var.a);
                mapSingletonMap.getClass();
                l0Var.b(new kk7("about_licence", mapSingletonMap));
                break;
            case 8:
                mx0 mx0Var = (mx0) this.Y;
                ((zq5) this.Z).setValue(null);
                mx0Var.a = null;
                mx0Var.b.setValue(null);
                break;
            case 9:
                xk7 xk7Var = (xk7) this.Y;
                gp4 gp4Var = (gp4) this.Z;
                if (xk7Var != null) {
                    xk7Var.b.b(gp4Var);
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((xk7) this.Y).e.b((yp4) this.Z);
                break;
            case DictionaryEntry.READING /* 11 */:
                ((xk7) this.Y).a.b(((vl4) this.Z).a);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((xk7) this.Y).d.b(((mr4) this.Z).a);
                break;
            case 13:
                h13 h13Var = (h13) this.Y;
                zt5 zt5Var = (zt5) this.Z;
                dj9 dj9Var = dj9.a;
                if (h13Var != null) {
                    h13Var.b(new kk7("live.room"));
                } else if (zt5Var != null) {
                    zt5Var.d(new kk7("live.room"));
                }
                break;
            case 14:
                ((g9) this.Y).d.b((kk7) this.Z);
                break;
            case 15:
                m52.f((th6) this.Z, (o27) this.Y);
                break;
            case 16:
                Context context = (Context) this.Y;
                String str = ((js4) this.Z).b;
                context.getClass();
                str.getClass();
                ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
                if (clipboardManager != null) {
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("Auvalys", str));
                    } catch (Throwable unused) {
                    }
                }
                if (Build.VERSION.SDK_INT < 33) {
                    e86 e86Var = jb9.a;
                    wl1.x(context, R.string.temu_invite_copied, null);
                }
                break;
            case 17:
                Context context2 = (Context) this.Y;
                f13 f13Var = (f13) this.Z;
                sl4 sl4Var = sl4.a;
                bq bqVarD = y76.D(context2);
                rr5.Y(bqVarD.b, null, null, new i6(bqVarD, ek1Var, (byte) 16), 3);
                f13Var.a();
                break;
            case 18:
                pj8 pj8Var = (pj8) this.Y;
                pj8 pj8Var2 = (pj8) this.Z;
                e86 e86Var2 = w05.a;
                Boolean bool = (Boolean) pj8Var.getValue();
                bool.getClass();
                w05.e.setValue(bool);
                Boolean bool2 = (Boolean) pj8Var2.getValue();
                bool2.getClass();
                w05.f.setValue(bool2);
                break;
            case 19:
                w65 w65Var = (w65) this.Y;
                v65 v65Var = (v65) this.Z;
                r02 r02Var = eh9.A0(v65Var).C0;
                v65Var.w0.h();
                int iH = v65Var.x0.h();
                w65Var.getClass();
                break;
            case 20:
                fv fvVar = (fv) this.Y;
                wp7 wp7Var = (wp7) this.Z;
                String str2 = fvVar.b;
                if (str2 != null) {
                    l0 l0Var2 = wp7Var.e;
                    if (zp8.N(str2, "local:", false)) {
                        Map mapSingletonMap2 = Collections.singletonMap("id", str2);
                        mapSingletonMap2.getClass();
                        jk7Var = new kk7("local_artist", mapSingletonMap2);
                    } else {
                        jk7Var = new jk7(str2);
                    }
                    l0Var2.b(jk7Var);
                }
                break;
            case 21:
                ((oh5) this.Y).a.setValue((ArrayList) this.Z);
                break;
            case 22:
                um umVar = (um) this.Y;
                if (!ot5.f((zq5) this.Z) && ((Number) umVar.e()).floatValue() <= 5.0E-4f) {
                    z = false;
                }
                break;
            case 23:
                z44 z44Var = (z44) this.Y;
                ac7 ac7Var = (ac7) this.Z;
                if (((ny) z44Var.Y).get() == 0) {
                    ac7Var.a();
                }
                break;
            case 24:
                break;
            case 25:
                ((bq) this.Y).e.c1(gw4.c, Boolean.valueOf(!((Boolean) ((pj8) this.Z).getValue()).booleanValue()));
                break;
            case 26:
                ku7 ku7Var = (ku7) this.Y;
                List list = (List) this.Z;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((rk4) it.next()).a);
                }
                ku7Var.getClass();
                ku7Var.a.setValue(Boolean.TRUE);
                ku7Var.d(i81.x1(arrayList));
                ku7Var.c = -1;
                break;
            case 27:
                z83 z83Var = (z83) this.Y;
                zt5 zt5Var2 = (zt5) this.Z;
                ((de6) z83Var).a(0);
                zt5Var2.b();
                break;
            case 28:
                f13 f13Var2 = (f13) this.Y;
                oc9 oc9Var = (oc9) this.Z;
                f13Var2.a();
                bh5 bh5Var = new bh5(null, null, null, false, null, 63);
                oc9Var.getClass();
                u02.G0 = new g76(oc9Var, bh5Var);
                b14.c(oc9Var);
                break;
            default:
                ((h13) this.Y).b(((d39) this.Z).b);
                break;
        }
        return dj9.a;
    }
}
