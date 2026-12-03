package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o84 implements v13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ o84(byte b) {
        this.X = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                break;
            case 1:
                k94 k94Var = (k94) obj2;
                break;
            case 2:
                wb4 wb4Var = (wb4) obj2;
                break;
            case 3:
                Map mapD = ((bc4) obj2).d();
                if (mapD.isEmpty()) {
                }
                break;
            case 4:
                ((Integer) obj).intValue();
                xb8 xb8Var = (xb8) obj2;
                xb8Var.getClass();
                break;
            case 5:
                ((Integer) obj).intValue();
                xb8 xb8Var2 = (xb8) obj2;
                xb8Var2.getClass();
                break;
            case 6:
                ((Integer) obj2).intValue();
                ((e94) obj).getClass();
                break;
            case 7:
                ((Integer) obj2).intValue();
                ((e94) obj).getClass();
                break;
            case 8:
                ((Integer) obj2).intValue();
                ((e94) obj).getClass();
                break;
            case 9:
                vj6 vj6Var = j39.c;
                String str = ((ec) obj).b;
                String str2 = ((ec) obj2).b;
                vj6Var.getClass();
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj).getClass();
                o27 o27Var = (o27) obj2;
                o27Var.getClass();
                break;
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj).intValue();
                xb8 xb8Var3 = (xb8) obj2;
                xb8Var3.getClass();
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj).intValue();
                xb8 xb8Var4 = (xb8) obj2;
                xb8Var4.getClass();
                break;
            case 13:
                vj6 vj6Var2 = j39.c;
                String str3 = ((od) obj).b;
                String str4 = ((od) obj2).b;
                vj6Var2.getClass();
                break;
            case 14:
                ok6 ok6Var = (ok6) obj2;
                vj6 vj6Var3 = j39.c;
                String str5 = ((ok6) obj).a.f;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = ok6Var.a.f;
                String str7 = str6 != null ? str6 : "";
                vj6Var3.getClass();
                break;
            case 15:
                ((Integer) obj2).getClass();
                tt3.i(o42.t0(1), (lf1) obj);
                break;
            case 16:
                ((Integer) obj2).getClass();
                d6.l(o42.t0(1), (lf1) obj);
                break;
            case 17:
                ((Float) obj2).floatValue();
                ((rn6) obj).a();
                break;
            case 18:
                ((Integer) obj).intValue();
                xb8 xb8Var5 = (xb8) obj2;
                xb8Var5.getClass();
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                int iIntValue = ((Integer) obj).intValue();
                sp5 sp5Var = (sp5) obj2;
                sp5Var.getClass();
                break;
            case 24:
                int iIntValue2 = ((Integer) obj).intValue();
                oc9 oc9Var = (oc9) obj2;
                oc9Var.getClass();
                break;
            case 25:
                int iIntValue3 = ((Integer) obj).intValue();
                oc9 oc9Var2 = (oc9) obj2;
                oc9Var2.getClass();
                break;
            case 26:
                Canvas canvas = (Canvas) obj;
                RectF rectF = (RectF) obj2;
                canvas.getClass();
                rectF.getClass();
                x33 x33Var = x33.a;
                q50 q50Var = new q50(-6211184134979584L, -6211184134979584L);
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                lt0 lt0Var = new lt0();
                v02 v02VarG = w02.g();
                wf wfVarA = xf.a(canvas);
                float fWidth = rectF.width();
                kt0 kt0Var = lt0Var.X;
                r02 r02Var = kt0Var.a;
                y64 y64Var = kt0Var.b;
                it0 it0Var = kt0Var.c;
                long j = kt0Var.d;
                kt0Var.a = v02VarG;
                kt0Var.b = y64.X;
                kt0Var.c = wfVarA;
                kt0Var.d = (Float.floatToRawIntBits(rectF.height()) & 4294967295L) | (Float.floatToRawIntBits(fWidth) << 32);
                wfVarA.i();
                mj7.w0(lt0Var, q50Var, Math.min(rectF.width(), rectF.height()) / 420.0f, 0L, 0.0f, null, 60);
                wfVarA.q();
                kt0Var.a = r02Var;
                kt0Var.b = y64Var;
                kt0Var.c = it0Var;
                kt0Var.d = j;
                canvas.restore();
                break;
            case 27:
                ((Float) obj).getClass();
                ((Float) obj2).getClass();
                break;
            case 28:
                ((Float) obj).getClass();
                ((Float) obj2).getClass();
                break;
            default:
                ((Float) obj).getClass();
                ((Float) obj2).getClass();
                break;
        }
        return Float.valueOf(0.0f);
    }

    public /* synthetic */ o84(int i, byte b) {
        this.X = b;
    }
}
