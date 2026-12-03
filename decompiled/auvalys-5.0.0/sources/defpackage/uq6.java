package defpackage;

import ai.onnxruntime.R;
import android.os.SystemClock;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uq6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ it6 Y;

    public /* synthetic */ uq6(it6 it6Var, byte b) {
        this.X = b;
        this.Y = it6Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        byte b2 = 21;
        byte b3 = 1;
        dj9 dj9Var = dj9.a;
        it6 it6Var = this.Y;
        switch (b) {
            case 0:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), b3));
                break;
            case 1:
                o08 o08Var = (o08) obj;
                o08Var.getClass();
                it6Var.i(new xn6(o08Var, (byte) 1));
                break;
            case 2:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), (byte) 9));
                break;
            case 3:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), (byte) 0));
                break;
            case 4:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), (byte) 7));
                break;
            case 5:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), b2));
                break;
            case 6:
                it6Var.C(new gq6(((Float) obj).floatValue(), (byte) 24));
                break;
            case 7:
                bt btVar = (bt) obj;
                btVar.getClass();
                it6Var.getClass();
                it6Var.i(new z66(it6Var, btVar, b2));
                break;
            case 8:
                im2 im2Var = (im2) obj;
                im2Var.getClass();
                it6Var.getClass();
                fp6 fp6VarS = it6Var.s();
                fp6VarS.getClass();
                fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, null, null, null, im2Var, 0, null, null, 30719);
                if (!fp6VarA.equals(fp6VarS)) {
                    fp6 fp6Var = it6Var.I;
                    if (fp6Var != null) {
                        fp6VarS = fp6Var;
                    }
                    it6Var.M(fp6VarS);
                    it6Var.I = null;
                    it6Var.c0(fp6VarA);
                    it6Var.f();
                    break;
                }
                break;
            case 9:
                or6 or6Var = (or6) obj;
                or6Var.getClass();
                it6Var.getClass();
                it6Var.i(new xn6(or6Var, (byte) 6));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                if (!((Boolean) obj).booleanValue()) {
                    it6Var.E.i(Integer.valueOf(R.string.poster_msg_permission_denied));
                    break;
                } else {
                    it6Var.X();
                    break;
                }
            case DictionaryEntry.READING /* 11 */:
                it6Var.C(new mq6(((Float) obj).floatValue(), (byte) 5));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                fp6 fp6Var2 = (fp6) obj;
                fp6Var2.getClass();
                bt btVar2 = fp6Var2.d;
                it6Var.getClass();
                break;
            case 13:
                it6Var.w.setValue((ym5) obj);
                break;
            case 14:
                fp6 fp6Var3 = (fp6) obj;
                fp6Var3.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                d2a d2aVar = new d2a((int) jUptimeMillis, (int) (jUptimeMillis >> 32));
                dg2 dg2Var = bt.m0;
                ArrayList arrayList = new ArrayList();
                Iterator it = dg2Var.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((bt) next) != fp6Var3.d) {
                        arrayList.add(next);
                    }
                }
                bt btVar3 = (bt) i81.c1(arrayList, d2aVar);
                y43 y43Var = (y43) i81.c1(y43.m0, d2aVar);
                wy4 wy4Var = ((dz4) i81.c1(dz4.j0, d2aVar)).X;
                break;
            case 15:
                it6Var.o(null);
                break;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                Float fR = it6Var.r();
                it6Var.a0(Float.valueOf(Math.max(fR != null ? fR.floatValue() : 0.0f, fFloatValue)));
                break;
        }
        return dj9Var;
    }
}
