package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nj1 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ nj1(byte b) {
        this.X = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x010d, code lost:
    
        if (r0 < 24) goto L63;
     */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        byte b = this.X;
        int i = 0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                nz7 nz7Var = (nz7) obj;
                nz7Var.getClass();
                nz7Var.b(R.string.explore_set_artist_description, null);
                return dj9Var;
            case 1:
                nz7 nz7Var2 = (nz7) obj;
                nz7Var2.getClass();
                nz7Var2.b(R.string.settings_links_row, null);
                return dj9Var;
            case 2:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                a34Var.a = false;
                return dj9Var;
            case 3:
                fv fvVar = (fv) obj;
                fvVar.getClass();
                return fvVar.a;
            case 4:
                fv fvVar2 = (fv) obj;
                fvVar2.getClass();
                String str = fvVar2.b;
                return str == null ? "" : str;
            case 5:
                fv fvVar3 = (fv) obj;
                fvVar3.getClass();
                String str2 = fvVar3.b;
                return str2 == null ? "" : str2;
            case 6:
                return dj9Var;
            case 7:
                xl1 xl1Var = (xl1) obj;
                if (xl1Var instanceof bm1) {
                    return (bm1) xl1Var;
                }
                return null;
            case 8:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                return dj9Var;
            case 9:
                String str3 = (String) obj;
                str3.getClass();
                if (str3.length() <= 300) {
                    return str3;
                }
                s22.t(300, 300);
                int length = str3.length();
                ArrayList arrayList = new ArrayList((length / 300) + (length % 300 == 0 ? 0 : 1));
                while (i >= 0 && i < length) {
                    int i2 = i + 300;
                    CharSequence charSequenceSubSequence = str3.subSequence(i, (i2 < 0 || i2 > length) ? length : i2);
                    charSequenceSubSequence.getClass();
                    arrayList.add(charSequenceSubSequence.toString());
                    i = i2;
                }
                return i81.Q0(arrayList, "\n", null, null, null, 62);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return "        ".concat(y06.b0((String) obj));
            case DictionaryEntry.READING /* 11 */:
                return tn1.a((String) obj);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                vo1 vo1Var = (vo1) obj;
                vo1Var.getClass();
                return Long.valueOf(vo1Var.a);
            case 13:
                String str4 = (String) obj;
                str4.getClass();
                return tn1.a(str4);
            case 14:
                return dj9Var;
            case 15:
                Throwable th = (Throwable) obj;
                th.getClass();
                Throwable cause = th.getCause();
                if (cause != th) {
                    return cause;
                }
                return null;
            case 16:
                String name = ((Thread) obj).getName();
                name.getClass();
                return name;
            case 17:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.i(ww7Var, 0);
                return dj9Var;
            case 18:
                jn jnVar = (jn) obj;
                jnVar.getClass();
                return jnVar.a(new pj1(qf2.c(rw.h0(200, 0, null, 6), 0.0f, 2), qf2.d(rw.h0(200, 0, null, 6), 0.0f, 2)), y76.m(null, 2));
            case 19:
                ww7 ww7Var2 = (ww7) obj;
                ww7Var2.getClass();
                uw7.b(ww7Var2);
                return dj9Var;
            case 20:
                e75 e75Var = (e75) obj;
                e75Var.getClass();
                return ((c75) e75Var.a()).get(1) + jp1.u.e((CharSequence) ((c75) e75Var.a()).get(2), new nj1((byte) 21));
            case 21:
                e75 e75Var2 = (e75) obj;
                e75Var2.getClass();
                return (CharSequence) ((c75) e75Var2.a()).get(1);
            case 22:
                e75 e75Var3 = (e75) obj;
                e75Var3.getClass();
                Object obj2 = ((c75) e75Var3.a()).get(1);
                String str5 = (String) ((c75) e75Var3.a()).get(2);
                return obj2 + "<path>." + rp8.v0('.', str5, str5);
            case 23:
                e75 e75Var4 = (e75) obj;
                e75Var4.getClass();
                Object obj3 = ((c75) e75Var4.a()).get(1);
                String str6 = (String) ((c75) e75Var4.a()).get(2);
                return obj3 + "<path>." + rp8.v0('.', str6, str6);
            case 24:
                e75 e75Var5 = (e75) obj;
                e75Var5.getClass();
                return ((c75) e75Var5.a()).get(1) + ": [removed]";
            case 25:
                e75 e75Var6 = (e75) obj;
                e75Var6.getClass();
                return ((c75) e75Var6.a()).get(1) + " [removed]";
            case 26:
                e75 e75Var7 = (e75) obj;
                e75Var7.getClass();
                return ((c75) e75Var7.a()).get(1) + ((c75) e75Var7.a()).get(2) + "[removed]";
            case 27:
                e75 e75Var8 = (e75) obj;
                e75Var8.getClass();
                String strC = e75Var8.c();
                if (strC.length() <= 512) {
                    if (zp8.N(strC, "r8-map-id-", false) && strC.length() - 10 <= 64) {
                        String strT = rp8.T(10, strC);
                        for (int i3 = 0; i3 < strT.length(); i3++) {
                            char cCharAt = strT.charAt(i3);
                            if (('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < 'g') || ('A' <= cCharAt && cCharAt < 'G'))) {
                            }
                        }
                        return strC;
                    }
                    if (jp1.s.d(strC)) {
                        return "[hex]";
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 < strC.length()) {
                            if (Character.isDigit(strC.charAt(i4))) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 < strC.length()) {
                                        if (Character.isLetter(strC.charAt(i5))) {
                                            if (zp8.N(strC, "/", false)) {
                                                Iterator it = rp8.r0(strC, new char[]{'/'}).iterator();
                                                if (!it.hasNext()) {
                                                    ju1.p();
                                                    return null;
                                                }
                                                int length2 = ((String) it.next()).length();
                                                while (it.hasNext()) {
                                                    int length3 = ((String) it.next()).length();
                                                    if (length2 < length3) {
                                                        length2 = length3;
                                                    }
                                                }
                                                break;
                                            }
                                        } else {
                                            i5++;
                                        }
                                    }
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                return "[b64]";
            case 28:
                e75 e75Var9 = (e75) obj;
                e75Var9.getClass();
                return ((c75) e75Var9.a()).get(1) + "?[removed]";
            default:
                e75 e75Var10 = (e75) obj;
                e75Var10.getClass();
                return ((c75) e75Var10.a()).get(1) + "?[removed]";
        }
    }
}
