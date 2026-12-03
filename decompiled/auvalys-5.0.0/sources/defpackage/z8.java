package defpackage;

import android.view.Choreographer;
import android.view.KeyEvent;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z8 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ z8(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    private final Object e(Object obj) {
        eq2 eq2Var = (eq2) this.Y;
        Object obj2 = eq2Var.Y;
        dt0 dt0Var = (dt0) this.Z;
        synchronized (obj2) {
            ((ArrayList) eq2Var.Z).remove(dt0Var);
        }
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h13
    public final Object b(Object obj) {
        kc7 kc7Var;
        long j;
        z = false;
        z = false;
        boolean z = false;
        switch (this.X) {
            case 0:
                return ((a6) this.Y).b(((dg2) this.Z).get(((Number) obj).intValue()));
            case 1:
                int iIntValue = ((Number) obj).intValue();
                return ((n) this.Y).l(Integer.valueOf(iIntValue), ((List) this.Z).get(iIntValue));
            case 2:
                int iIntValue2 = ((Number) obj).intValue();
                return ((n) this.Y).l(Integer.valueOf(iIntValue2), ((List) this.Z).get(iIntValue2));
            case 3:
                zq3 zq3Var = (zq3) this.Y;
                synchronized (zq3Var.c) {
                    try {
                        zq3Var.e = true;
                        dr5 dr5Var = zq3Var.d;
                        Object[] objArr = dr5Var.X;
                        int i = dr5Var.Z;
                        for (int i2 = 0; i2 < i; i2++) {
                            ex5 ex5Var = (ex5) ((yw9) objArr[i2]).get();
                            if (ex5Var != null && (kc7Var = ex5Var.b) != null) {
                                kc7Var.closeConnection();
                                ex5Var.b = null;
                            }
                        }
                        zq3Var.d.g();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                q69 q69Var = ((zj) this.Z).Y;
                q69Var.b.set(null);
                q69Var.a.d();
                return dj9.a;
            case 4:
                yl ylVar = (yl) this.Y;
                zl zlVar = (zl) this.Z;
                synchronized (ylVar.i0) {
                    ylVar.k0.remove(zlVar);
                }
                return dj9.a;
            case 5:
                ((Choreographer) ((am) this.Y).Y).removeFrameCallback((zl) this.Z);
                return dj9.a;
            case 6:
                int iIntValue3 = ((Number) obj).intValue();
                return ((n) this.Y).l(Integer.valueOf(iIntValue3), ((List) this.Z).get(iIntValue3));
            case 7:
                int iIntValue4 = ((Number) obj).intValue();
                return ((n) this.Y).l(Integer.valueOf(iIntValue4), ((List) this.Z).get(iIntValue4));
            case 8:
                int iIntValue5 = ((Number) obj).intValue();
                return ((n) this.Y).l(Integer.valueOf(iIntValue5), ((List) this.Z).get(iIntValue5));
            case 9:
                int iIntValue6 = ((Number) obj).intValue();
                return ((n) this.Y).l(Integer.valueOf(iIntValue6), ((List) this.Z).get(iIntValue6));
            case DictionaryEntry.BASE_FORM /* 10 */:
                int iIntValue7 = ((Number) obj).intValue();
                return ((n) this.Y).l(Integer.valueOf(iIntValue7), ((List) this.Z).get(iIntValue7));
            case DictionaryEntry.READING /* 11 */:
                ((cp0) this.Y).P((rs0) this.Z);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ev9 ev9Var = (ev9) this.Y;
                ws0 ws0Var = (ws0) this.Z;
                ArrayList arrayList = ev9Var.Z;
                kv9 kv9Var = ev9Var.h0;
                synchronized (arrayList) {
                    arrayList.remove(ws0Var);
                    kv9Var.b(ws0Var);
                }
                return dj9.a;
            case 13:
                KeyEvent keyEvent = ((b54) obj).a;
                if (((rc4) this.Y).a() == o83.Y && keyEvent.getKeyCode() == 4 && i52.D(keyEvent) == 1) {
                    ((b69) this.Z).d(null);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 14:
                return ((nj1) this.Y).b(((List) this.Z).get(((Number) obj).intValue()));
            case 15:
                ((Boolean) obj).getClass();
                a30 a30Var = (a30) this.Y;
                String str = ((s20) this.Z).a;
                r98 r98Var = a30Var.j;
                if (r98Var.contains(str)) {
                    r98Var.remove(str);
                } else {
                    r98Var.add(str);
                }
                return dj9.a;
            case 16:
                return ((ah2) this.Y).b(((List) this.Z).get(((Number) obj).intValue()));
            case 17:
                return ((ah2) this.Y).b(((List) this.Z).get(((Number) obj).intValue()));
            case 18:
                return ((ah2) this.Y).b(((List) this.Z).get(((Number) obj).intValue()));
            case 19:
                int iIntValue8 = ((Number) obj).intValue();
                return ((ne1) this.Y).l(Integer.valueOf(iIntValue8), ((List) this.Z).get(iIntValue8));
            case 20:
                int iIntValue9 = ((Number) obj).intValue();
                return ((ne1) this.Y).l(Integer.valueOf(iIntValue9), ((List) this.Z).get(iIntValue9));
            case 21:
                d98 d98Var = (d98) obj;
                synchronized (g98.c) {
                    j = g98.e;
                    g98.e = 1 + j;
                }
                return new yq5(j, d98Var, (h13) this.Y, (h13) this.Z);
            case 22:
                int iIntValue10 = ((Number) obj).intValue();
                return ((v13) this.Y).l(Integer.valueOf(iIntValue10), ((List) this.Z).get(iIntValue10));
            case 23:
                int iIntValue11 = ((Number) obj).intValue();
                return ((ne1) this.Y).l(Integer.valueOf(iIntValue11), ((List) this.Z).get(iIntValue11));
            case 24:
                return ((sc3) this.Y).b(((List) this.Z).get(((Number) obj).intValue()));
            case 25:
                return ((sc3) this.Y).b(((List) this.Z).get(((Number) obj).intValue()));
            case 26:
                return e(obj);
            case 27:
                return ((ad4) this.Y).b(((List) this.Z).get(((Number) obj).intValue()));
            case 28:
                return ((ad4) this.Y).b(((List) this.Z).get(((Number) obj).intValue()));
            default:
                int iIntValue12 = ((Number) obj).intValue();
                return ((o84) this.Y).l(Integer.valueOf(iIntValue12), ((List) this.Z).get(iIntValue12));
        }
    }
}
