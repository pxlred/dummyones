package defpackage;

import ai.onnxruntime.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sf6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ sf6(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014a  */
    /* JADX WARN: Type inference failed for: r7v2, types: [jk7] */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        ClipboardManager clipboardManager;
        String strC;
        fv fvVar;
        String str;
        byte b = this.X;
        byte b2 = 5;
        byte b3 = 7;
        byte b4 = 0;
        byte b5 = 3;
        ek1 jk7Var = null;
        jk7Var = null;
        jk7Var = null;
        dj9 dj9Var = dj9.a;
        Object obj = this.Z;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                ((b86) obj).i(v62.B(((Number) ((pj8) obj2).getValue()).intValue(), 5, 120));
                break;
            case 1:
                th6 th6Var = (th6) obj2;
                th6Var.getClass();
                Context context = th6Var.a;
                context.getClass();
                y76.D(context).e.c1(xd8.a, (yd8) obj);
                break;
            case 2:
                th6 th6Var2 = (th6) obj2;
                int iH = ((b86) obj).h();
                th6Var2.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("minutes", iH);
                th6.r(th6Var2, "auvalys.SLEEP_START", bundle, null, 4);
                break;
            case 3:
                try {
                    ((oh6) obj2).d.b((g9) obj);
                    break;
                } catch (Throwable unused) {
                    break;
                }
            case 4:
                zq5 zq5Var = (zq5) obj;
                if (((th6) obj2).c() == null) {
                    zq5Var.setValue(Boolean.FALSE);
                    break;
                }
                break;
            case 5:
                ((aj0) obj2).c1(ce4.z, (km6) obj);
                break;
            case 6:
                ((zq5) obj).setValue((hk6) obj2);
                break;
            case 7:
                bq bqVar = (bq) obj2;
                nl6 nl6Var = nl6.a;
                bqVar.getClass();
                nl6.c.setValue(null);
                rr5.Y(bqVar.b, null, null, new gb(bqVar, (ek1) null, (String) obj), 3);
                break;
            case 8:
                bq bqVar2 = (bq) obj2;
                nl6 nl6Var2 = nl6.a;
                nl6.a();
                String str2 = ((dm6) obj).a;
                bqVar2.getClass();
                Context context2 = bqVar2.a;
                str2.getClass();
                ConcurrentHashMap concurrentHashMap = oj6.a;
                hr7 hr7Var = hr7.a;
                String strF = hr7Var.f();
                String strConcat = (strF == null || (strC = hr7Var.c("link.playlist")) == null) ? null : strF.concat(strC);
                String strConcat2 = strConcat != null ? strConcat.concat(str2) : null;
                if (strConcat2 != null && (clipboardManager = (ClipboardManager) context2.getSystemService(ClipboardManager.class)) != null) {
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("Auvalys", strConcat2));
                    } catch (Throwable unused2) {
                    }
                    e86 e86Var = jb9.a;
                    wl1.x(context2, R.string.share_pl_copied, null);
                    break;
                }
                break;
            case 9:
                fn6 fn6Var = (fn6) obj2;
                h13 h13Var = (h13) obj;
                zm6 zm6Var = (zm6) fn6Var.d.getValue();
                if (zm6Var != null && (fvVar = zm6Var.a.c) != null && (str = fvVar.b) != null) {
                    im1 im1Var = fn6Var.a;
                    px1 px1Var = w32.a;
                    rr5.Y(im1Var, mw1.Z, null, new o50((Object) fn6Var, (Object) str, jk7Var, (byte) 11), 2);
                    jk7Var = new jk7(str);
                }
                if (jk7Var != null) {
                    h13Var.b(jk7Var);
                    break;
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((it6) obj2).i(new xn6((pi4) obj, b5));
                break;
            case DictionaryEntry.READING /* 11 */:
                ((we1) obj2).d = (v13) obj;
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                du6 du6Var = (du6) obj;
                qq5 qq5Var = (qq5) ((e86) ((aj0) obj2).h0).getValue();
                if (qq5Var == null || (r0 = du6Var.c.b(qq5Var)) == null) {
                    break;
                }
                break;
            case 13:
                ((zq5) obj).setValue(Boolean.FALSE);
                ((pg5) obj2).c.a();
                break;
            case 14:
                ((f13) obj2).a();
                f13 f13Var = ((p27) obj).d;
                if (f13Var != null) {
                    f13Var.a();
                    break;
                }
                break;
            case 15:
                ((wp7) obj2).e.b(new ik7(((d67) obj).a));
                break;
            case 16:
                wp7 wp7Var = (wp7) obj;
                String str3 = ((e67) obj2).b;
                if (str3 != null) {
                    wp7Var.e.b(new jk7(str3));
                    break;
                }
                break;
            case 17:
                bq bqVar3 = (bq) obj2;
                ((zq5) obj).setValue(Boolean.FALSE);
                rr5.Y(bqVar3.b, null, null, new w50(bqVar3, jk7Var, b2), 3);
                break;
            case 18:
                uq5 uq5Var = (uq5) obj2;
                fg1 fg1Var = (fg1) obj;
                Object[] objArr = uq5Var.b;
                long[] jArr = uq5Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    fg1Var.z(objArr[(i << 3) + i3]);
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i == length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                break;
            case 19:
                gd7 gd7Var = (gd7) obj2;
                CharSequence charSequence = (CharSequence) obj;
                gd7Var.getClass();
                charSequence.getClass();
                Matcher matcher = gd7Var.X.matcher(charSequence);
                matcher.getClass();
                if (matcher.find(0)) {
                    break;
                }
                break;
            case 20:
                ((ad7) obj2).X = ((rk) obj).t0.a();
                break;
            case 21:
                break;
            case 22:
                ((ny3) obj2).b.b((yt) obj);
                break;
            case 23:
                tr7 tr7Var = (tr7) obj2;
                zq5 zq5Var2 = (zq5) obj;
                tr7Var.g.setValue(null);
                yi8 yi8Var = tr7Var.n;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                zq5Var2.setValue("");
                tr7Var.l("");
                break;
            case 24:
                tr7 tr7Var2 = (tr7) obj2;
                xg7 xg7Var = (xg7) obj;
                if (xg7Var != tr7Var2.c()) {
                    tr7Var2.h.setValue(xg7Var);
                    tr7Var2.f();
                    break;
                }
                break;
            case 25:
                ((tr7) obj2).j.setValue((p12) obj);
                break;
            case 26:
                ((ad7) obj2).X = dt1.M((du7) obj, od6.a);
                break;
            case 27:
                pv7 pv7Var = (pv7) obj2;
                long j2 = ((us3) ((zq5) obj).getValue()).a;
                nu7 nu7VarH = pv7Var.h();
                long jA = 9205357640488583168L;
                if (nu7VarH != null) {
                    m83 m83VarG = pv7Var.g();
                    int i4 = m83VarG == null ? -1 : qv7.a[m83VarG.ordinal()];
                    if (i4 != -1) {
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    k91.d();
                                    break;
                                } else {
                                    qi0.p("SelectionContainer does not support cursor");
                                    break;
                                }
                            } else {
                                jA = yd5.A(pv7Var, j2, nu7VarH.b);
                            }
                        } else {
                            jA = yd5.A(pv7Var, j2, nu7VarH.a);
                        }
                    }
                }
                break;
            case 28:
                ((h13) obj2).b(new ch5(new j56((ArrayList) obj, jk7Var, b3)));
                break;
            default:
                ((zq5) obj).setValue(((r28) obj2).a);
                break;
        }
        return dj9Var;
        return dj9Var;
    }
}
