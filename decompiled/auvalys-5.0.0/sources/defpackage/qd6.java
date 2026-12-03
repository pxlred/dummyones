package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.text.TextPaint;
import android.util.Log;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.poster.PosterActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qd6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd6(ek1 ek1Var, Set set, oj8 oj8Var) {
        super(2, ek1Var);
        this.i0 = (byte) 29;
        this.j0 = set;
        this.k0 = oj8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x01e0 A[EDGE_INSN: B:283:0x01e0->B:92:0x01e0 BREAK  A[LOOP:1: B:18:0x0087->B:286:0x0087], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c8  */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        String strC;
        zg3 zg3VarC;
        Object tg7Var;
        p87 p87Var;
        Map linkedHashMap;
        h34 h34Var;
        boolean z;
        String strC2;
        Object tg7Var2;
        p87 p87Var2;
        p87 p87Var3;
        ArrayList arrayList;
        zg3 zg3VarC2;
        Object tg7Var3;
        ?? arrayList2;
        h34 h34Var2;
        String str;
        String strA;
        String str2;
        h34 h34Var3;
        yg3 yg3Var;
        x32.R(obj);
        p34 p34Var = s87.a;
        bq bqVar = (bq) this.j0;
        ArrayList arrayList3 = (ArrayList) this.k0;
        ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList3.get(i);
            i++;
            arrayList4.add(((e67) obj2).c);
        }
        he2 he2Var = he2.X;
        ge2 ge2Var = ge2.X;
        p34 p34Var2 = s87.a;
        String str3 = "en";
        hr7 hr7Var = hr7.a;
        String strC3 = hr7Var.c("wiki.api");
        if (strC3 != null && (strC = hr7Var.c("wiki.query")) != null) {
            String strC4 = hr7Var.c("ua.wiki");
            String strL = strC4 != null ? zp8.L(strC4, "{v}", "5.0.0") : null;
            if (strL != null) {
                ry5 ry5VarA = bqVar.c.a();
                String str4 = strC;
                ry5VarA.a(8L, TimeUnit.SECONDS);
                sy5 sy5Var = new sy5(ry5VarA);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                int size2 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        String str5 = str4;
                        he2 he2Var2 = he2Var;
                        Collection collectionValues = linkedHashMap2.values();
                        collectionValues.getClass();
                        List listS1 = i81.s1(i81.w1(j81.s0(collectionValues)));
                        if (listS1.isEmpty()) {
                            linkedHashMap = he2Var2;
                        } else {
                            String strA2 = tp8.A("\n        SELECT ?item ?kind ?country ?genreLabel WHERE {\n          VALUES ?item { " + i81.Q0(listS1, " ", null, null, new n07((byte) 13), 30) + " }\n          ?item wdt:P136 ?genre .\n          ?genre rdfs:label ?genreLabel . FILTER(LANG(?genreLabel) = \"en\")\n          OPTIONAL { ?item wdt:P31 ?kind . }\n          OPTIONAL { ?item wdt:P27|wdt:P495 ?country . }\n        }\n        ");
                            try {
                                yg3 yg3Var2 = new yg3();
                                yg3Var2.f(null, str5);
                                zg3VarC = yg3Var2.c();
                            } catch (IllegalArgumentException unused) {
                                zg3VarC = null;
                            }
                            if (zg3VarC == null) {
                                return null;
                            }
                            yg3 yg3VarF = zg3VarC.f();
                            yg3VarF.b("query", strA2);
                            yg3VarF.b("format", "json");
                            try {
                                tg7Var = s87.a(strL, sy5Var, yg3VarF.c().h);
                            } catch (Throwable th) {
                                tg7Var = new tg7(th);
                            }
                            if (tg7Var instanceof tg7) {
                                tg7Var = null;
                            }
                            String str6 = (String) tg7Var;
                            if (str6 != null) {
                                le2 le2Var = le2.X;
                                h34 h34Var4 = (h34) i34.f(p34Var2.d(str6)).get("results");
                                if (h34Var4 == null || (h34Var = (h34) i34.f(h34Var4).get("bindings")) == null) {
                                    p87Var = null;
                                    linkedHashMap = he2Var2;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(r65.g0(linkedHashMap2.size()));
                                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                        Object key = entry.getKey();
                                        String str7 = (String) entry.getKey();
                                        List list = (List) entry.getValue();
                                        try {
                                            uk5 uk5Var = uk5.a;
                                            str7.getClass();
                                            synchronized (uk5.b) {
                                                tg7Var2 = uk5.c.b(str7);
                                            }
                                        } catch (Throwable th2) {
                                            tg7Var2 = new tg7(th2);
                                        }
                                        if (tg7Var2 instanceof tg7) {
                                            tg7Var2 = p87Var;
                                        }
                                        d64 d64Var = (d64) tg7Var2;
                                        int i3 = d64Var == null ? -1 : q87.a[d64Var.ordinal()];
                                        r26 r26Var = i3 != -1 ? i3 != 1 ? i3 != 2 ? (i3 == 3 || i3 == 4 || i3 == 5) ? r26.X : r26.h0 : r26.Z : r26.Y : r26.i0;
                                        list.getClass();
                                        ArrayList arrayList5 = new ArrayList();
                                        Iterator it = list.iterator();
                                        while (it.hasNext()) {
                                            p87 p87Var4 = (p87) linkedHashMap.get((String) it.next());
                                            if (p87Var4 == null || !p87Var4.a) {
                                                p87Var4 = p87Var;
                                            } else {
                                                List list2 = p87Var4.c;
                                                if (!list2.isEmpty()) {
                                                    Iterator it2 = list2.iterator();
                                                    while (it2.hasNext()) {
                                                        if (y12.I((String) it2.next(), r26.i0) != null) {
                                                            break;
                                                        }
                                                    }
                                                    p87Var4 = p87Var;
                                                }
                                            }
                                            if (p87Var4 != null) {
                                                arrayList5.add(p87Var4);
                                            }
                                        }
                                        if (arrayList5.isEmpty()) {
                                            p87Var2 = p87Var;
                                        } else if (r26Var != r26.i0) {
                                            int size3 = arrayList5.size();
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 >= size3) {
                                                    p87Var3 = p87Var;
                                                    break;
                                                }
                                                p87Var3 = arrayList5.get(i4);
                                                i4++;
                                                if (((p87) p87Var3).b == r26Var) {
                                                    break;
                                                }
                                            }
                                            p87Var2 = p87Var3;
                                            if (p87Var2 == null) {
                                                p87Var2 = (p87) i81.J0(arrayList5);
                                            }
                                        }
                                        linkedHashMap3.put(key, p87Var2 != null ? new o87(jCurrentTimeMillis, p87Var2.b, p87Var2.c) : new o87(jCurrentTimeMillis, r26.i0, ge2Var));
                                    }
                                    return linkedHashMap3;
                                }
                                w24 w24Var = h34Var instanceof w24 ? (w24) h34Var : null;
                                if (w24Var == null) {
                                    i34.c(h34Var, "JsonArray");
                                    throw null;
                                }
                                HashMap map = new HashMap();
                                HashMap map2 = new HashMap();
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                for (h34 h34Var5 : w24Var.X) {
                                    x34 x34Var = h34Var5 instanceof x34 ? (x34) h34Var5 : null;
                                    if (x34Var != null && (strC2 = s87.c(x34Var, "item")) != null) {
                                        String strV0 = rp8.v0('/', strC2, strC2);
                                        String strC5 = s87.c(x34Var, "kind");
                                        if (strC5 != null) {
                                            String strV02 = rp8.v0('/', strC5, strC5);
                                            Object hashSet = map.get(strV0);
                                            if (hashSet == null) {
                                                hashSet = new HashSet();
                                                map.put(strV0, hashSet);
                                            }
                                            ((Collection) hashSet).add(strV02);
                                        }
                                        String strC6 = s87.c(x34Var, "country");
                                        if (strC6 != null) {
                                            String strV03 = rp8.v0('/', strC6, strC6);
                                            Object hashSet2 = map2.get(strV0);
                                            if (hashSet2 == null) {
                                                hashSet2 = new HashSet();
                                                map2.put(strV0, hashSet2);
                                            }
                                            ((Collection) hashSet2).add(strV03);
                                        }
                                        String strC7 = s87.c(x34Var, "genreLabel");
                                        if (strC7 != null) {
                                            Object linkedHashSet = linkedHashMap4.get(strV0);
                                            if (linkedHashSet == null) {
                                                linkedHashSet = new LinkedHashSet();
                                                linkedHashMap4.put(strV0, linkedHashSet);
                                            }
                                            ((Collection) linkedHashSet).add(strC7);
                                        }
                                    }
                                }
                                linkedHashMap = new LinkedHashMap(r65.g0(linkedHashMap4.size()));
                                for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                                    Object key2 = entry2.getKey();
                                    String str8 = (String) entry2.getKey();
                                    LinkedHashSet linkedHashSet2 = (LinkedHashSet) entry2.getValue();
                                    Set set = (Set) map2.get(str8);
                                    if (set == null) {
                                        set = le2Var;
                                    }
                                    r26 r26Var2 = set.contains("Q252") ? r26.X : set.contains("Q884") ? r26.Y : set.contains("Q17") ? r26.Z : !set.isEmpty() ? r26.h0 : r26.i0;
                                    Set set2 = (Set) map.get(str8);
                                    if (set2 == null) {
                                        set2 = le2Var;
                                    }
                                    Set set3 = set2;
                                    if ((set3 instanceof Collection) && set3.isEmpty()) {
                                        z = false;
                                    } else {
                                        Iterator it3 = set3.iterator();
                                        while (it3.hasNext()) {
                                            if (s87.c.contains((String) it3.next())) {
                                                z = true;
                                                break;
                                            }
                                        }
                                        z = false;
                                    }
                                    linkedHashMap.put(key2, new p87(z, r26Var2, i81.s1(linkedHashSet2)));
                                }
                            }
                        }
                        p87Var = null;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        LinkedHashMap linkedHashMap32 = new LinkedHashMap(r65.g0(linkedHashMap2.size()));
                        while (r8.hasNext()) {
                        }
                        return linkedHashMap32;
                    }
                    int i5 = i2 + 1;
                    String str9 = str4;
                    String str10 = (String) arrayList4.get(i2);
                    try {
                        yg3Var = new yg3();
                        arrayList = arrayList4;
                    } catch (IllegalArgumentException unused2) {
                        arrayList = arrayList4;
                    }
                    try {
                        yg3Var.f(null, strC3);
                        zg3VarC2 = yg3Var.c();
                    } catch (IllegalArgumentException unused3) {
                        zg3VarC2 = null;
                        if (zg3VarC2 != null) {
                        }
                    }
                    if (zg3VarC2 != null) {
                        break;
                    }
                    yg3 yg3VarF2 = zg3VarC2.f();
                    he2 he2Var3 = he2Var;
                    yg3VarF2.b("action", "wbsearchentities");
                    yg3VarF2.b("search", str10);
                    yg3VarF2.b("language", str3);
                    yg3VarF2.b("uselang", str3);
                    yg3VarF2.b("type", "item");
                    yg3VarF2.b("limit", "7");
                    yg3VarF2.b("format", "json");
                    yg3VarF2.b("maxlag", "5");
                    try {
                        tg7Var3 = s87.a(strL, sy5Var, yg3VarF2.c().h);
                    } catch (Throwable th3) {
                        tg7Var3 = new tg7(th3);
                    }
                    if (tg7Var3 instanceof tg7) {
                        tg7Var3 = null;
                    }
                    String str11 = (String) tg7Var3;
                    if (str11 == null) {
                        arrayList4 = arrayList;
                        i2 = i5;
                        str4 = str9;
                        he2Var = he2Var3;
                    } else {
                        str10.getClass();
                        Object obj3 = i34.f(p34Var2.d(str11)).get("search");
                        w24 w24Var2 = obj3 instanceof w24 ? (w24) obj3 : null;
                        if (w24Var2 == null) {
                            arrayList2 = ge2Var;
                        } else {
                            arrayList2 = new ArrayList();
                            Iterator it4 = w24Var2.X.iterator();
                            while (it4.hasNext()) {
                                h34 h34Var6 = (h34) it4.next();
                                Iterator it5 = it4;
                                x34 x34Var2 = h34Var6 instanceof x34 ? (x34) h34Var6 : null;
                                if (x34Var2 == null || (h34Var2 = (h34) x34Var2.get("id")) == null) {
                                    str = str3;
                                } else {
                                    c44 c44VarG = i34.g(h34Var2);
                                    str = str3;
                                    String strA3 = c44VarG instanceof u34 ? null : c44VarG.a();
                                    if (strA3 != null) {
                                        Object obj4 = x34Var2.get("match");
                                        String str12 = strA3;
                                        x34 x34Var3 = obj4 instanceof x34 ? (x34) obj4 : null;
                                        if (x34Var3 == null || (h34Var3 = (h34) x34Var3.get("text")) == null) {
                                            h34 h34Var7 = (h34) x34Var2.get("label");
                                            if (h34Var7 != null) {
                                                c44 c44VarG2 = i34.g(h34Var7);
                                                strA = c44VarG2 instanceof u34 ? null : c44VarG2.a();
                                                if (strA == null && zp8.G(rp8.D0(strA).toString(), rp8.D0(str10).toString())) {
                                                    str2 = str12;
                                                }
                                            }
                                        } else {
                                            c44 c44VarG3 = i34.g(h34Var3);
                                            String strA4 = c44VarG3 instanceof u34 ? null : c44VarG3.a();
                                            if (strA4 != null) {
                                                strA = strA4;
                                            }
                                            if (strA == null) {
                                            }
                                        }
                                    }
                                    if (str2 == null) {
                                        arrayList2.add(str2);
                                    }
                                    it4 = it5;
                                    str3 = str;
                                }
                                str2 = null;
                                if (str2 == null) {
                                }
                                it4 = it5;
                                str3 = str;
                            }
                        }
                        String str13 = str3;
                        linkedHashMap2.put(str10, arrayList2);
                        arrayList4 = arrayList;
                        i2 = i5;
                        str4 = str9;
                        he2Var = he2Var3;
                        str3 = str13;
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Resources.NotFoundException, CameraAccessException, IOException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 1:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 9:
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                break;
            case DictionaryEntry.READING /* 11 */:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                break;
            case 13:
                break;
            case 14:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 15:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 16:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 17:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 18:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 19:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 20:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 21:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 22:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 23:
                break;
            case 24:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 25:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 26:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 27:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 28:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((qd6) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                return new qd6((hb2) this.j0, (qj0) obj2, ek1Var, (byte) 0);
            case 1:
                return new qd6((g9) this.j0, (List) obj2, ek1Var, (byte) 1);
            case 2:
                return new qd6((mr6) this.j0, (wc6) obj2, ek1Var, (byte) 2);
            case 3:
                return new qd6((it6) this.j0, (Uri) obj2, ek1Var, (byte) 3);
            case 4:
                return new qd6((tr6) this.j0, (it6) obj2, ek1Var, (byte) 4);
            case 5:
                return new qd6((it6) this.j0, (ls9) obj2, ek1Var, (byte) 5);
            case 6:
                return new qd6((it6) this.j0, (gm8) obj2, ek1Var, (byte) 6);
            case 7:
                return new qd6((it6) this.j0, (gp6) obj2, ek1Var, (byte) 7);
            case 8:
                return new qd6((Context) this.j0, (File) obj2, ek1Var, (byte) 8);
            case 9:
                return new qd6((Context) this.j0, (in8) obj2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new qd6((d70) this.j0, (rp1) obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new qd6((j27) this.j0, (io7) obj2, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new qd6((bq) this.j0, (ArrayList) obj2, ek1Var, (byte) 12);
            case 13:
                qd6 qd6Var = new qd6(obj2, ek1Var, (byte) 13);
                qd6Var.j0 = obj;
                return qd6Var;
            case 14:
                return new qd6((qc6) this.j0, (t41) obj2, ek1Var, (byte) 14);
            case 15:
                return new qd6((qc6) this.j0, (t41) obj2, ek1Var, (byte) 15);
            case 16:
                return new qd6((qc6) this.j0, (s4) obj2, ek1Var, (byte) 16);
            case 17:
                return new qd6((qc6) this.j0, (p70) obj2, ek1Var, (byte) 17);
            case 18:
                return new qd6((qc6) this.j0, (x41) obj2, ek1Var, (byte) 18);
            case 19:
                return new qd6((qc6) this.j0, (v41) obj2, ek1Var, (byte) 19);
            case 20:
                return new qd6((qc6) this.j0, (t41) obj2, ek1Var, (byte) 20);
            case 21:
                return new qd6((qc6) this.j0, (kb) obj2, ek1Var, (byte) 21);
            case 22:
                return new qd6((qc6) this.j0, (kb) obj2, ek1Var, (byte) 22);
            case 23:
                qd6 qd6Var2 = new qd6(obj2, ek1Var, (byte) 23);
                qd6Var2.j0 = obj;
                return qd6Var2;
            case 24:
                return new qd6((tr7) this.j0, (zq5) obj2, ek1Var, (byte) 24);
            case 25:
                return new qd6((a28) this.j0, (Context) obj2, ek1Var, (byte) 25);
            case 26:
                qd6 qd6Var3 = new qd6(obj2, ek1Var, (byte) 26);
                qd6Var3.j0 = obj;
                return qd6Var3;
            case 27:
                return new qd6((ig8) this.j0, (zq5) obj2, ek1Var, (byte) 27);
            case 28:
                return new qd6((eh8) this.j0, (zq5) obj2, ek1Var, (byte) 28);
            default:
                return new qd6(ek1Var, (Set) this.j0, (oj8) obj2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Resources.NotFoundException, CameraAccessException, IOException {
        xo0 xo0VarF;
        Object tg7Var;
        File file;
        FileOutputStream fileOutputStream;
        Bitmap bitmap;
        y01 y01Var;
        Object tg7Var2;
        File file2;
        BitmapFactory.Options options;
        int i;
        Activity activity;
        String string;
        Object tg7Var3;
        oj8 oj8Var;
        byte b = 25;
        byte b2 = 21;
        byte b3 = 2;
        byte b4 = 3;
        boolean z = false;
        byte b5 = 1;
        ek1 byteArray = null;
        byteArray = null;
        Object obj2 = null;
        byteArray = null;
        switch (this.i0) {
            case 0:
                qj0 qj0Var = (qj0) this.k0;
                hb2 hb2Var = (hb2) this.j0;
                x32.R(obj);
                try {
                    String[] cameraIdList = ((CameraManager) hb2Var.j).getCameraIdList();
                    cameraIdList.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (String str : cameraIdList) {
                        try {
                            str.getClass();
                            xo0VarF = y06.F(str);
                        } catch (IllegalArgumentException e) {
                            Log.w("PipePresenceSrc", "Could not create CameraIdentifier for system ID: " + str, e);
                            xo0VarF = null;
                        }
                        if (xo0VarF != null) {
                            arrayList.add(xo0VarF);
                        }
                    }
                    Log.d("PipePresenceSrc", "[FetchData] Refreshed camera list from hardware: " + arrayList);
                    hb2Var.g(arrayList, null);
                    qj0Var.a(arrayList);
                } catch (Exception e2) {
                    Log.e("PipePresenceSrc", "[FetchData] Failed to refresh camera list from hardware.", e2);
                    hb2Var.g(null, e2);
                    qj0Var.c(e2);
                }
                return dj9.a;
            case 1:
                x32.R(obj);
                Context context = ((g9) this.j0).a;
                List list = (List) this.k0;
                ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((fc5) it.next()).a);
                }
                context.getClass();
                if (!arrayList2.isEmpty()) {
                    try {
                        int i2 = PosterActivity.A0;
                        Intent intentPutStringArrayListExtra = new Intent(context, (Class<?>) PosterActivity.class).putStringArrayListExtra("songs", new ArrayList<>(i81.m1(i81.s1(i81.w1(arrayList2)), 600)));
                        intentPutStringArrayListExtra.getClass();
                        context.startActivity(intentPutStringArrayListExtra);
                    } catch (Throwable unused) {
                    }
                }
                return dj9.a;
            case 2:
                x32.R(obj);
                mr6 mr6Var = (mr6) this.j0;
                mr6Var.a();
                Bitmap bitmap2 = ((wc6) this.k0).a;
                File file3 = new File(mr6Var.a, "photo.jpg");
                try {
                    file = new File(file3.getParentFile(), file3.getName() + ".part");
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                try {
                    bitmap2.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                    fileOutputStream.close();
                    file3.delete();
                    tg7Var = Boolean.valueOf(file.renameTo(file3));
                    Boolean bool = Boolean.FALSE;
                    boolean z2 = tg7Var instanceof tg7;
                    Object obj3 = tg7Var;
                    if (z2) {
                        obj3 = bool;
                    }
                    return (Boolean) obj3;
                } finally {
                }
            case 3:
                x32.R(obj);
                return (lt9) nl8.L(((it6) this.j0).b, (Uri) this.k0, new nk9((byte) 29));
            case 4:
                x32.R(obj);
                String str2 = ((tr6) this.j0).d;
                if (str2 == null) {
                    return null;
                }
                it6 it6Var = (it6) this.k0;
                x33 x33Var = x33.a;
                return x33.k(it6Var.b, x33.o(544, str2), 544);
            case 5:
                x32.R(obj);
                it6 it6Var2 = (it6) this.j0;
                boolean z3 = ((ls9) this.k0) != null;
                Bitmap bitmap3 = it6Var2.L;
                Bitmap bitmap4 = it6Var2.N;
                if (bitmap3 != null) {
                    Bitmap bitmapC = it6Var2.e0.c(bitmap3);
                    if (bitmapC == null) {
                        bitmapC = bitmap3;
                    }
                    bitmap = bitmapC;
                } else {
                    bitmap = null;
                }
                Bitmap bitmapG = (bitmap == null || bitmap4 == null || it6Var2.s().n != null) ? null : jc6.g(bitmap, bitmap4);
                if (bitmap3 != null) {
                    bitmap.getClass();
                    y01Var = new y01(bitmap, bitmap3.getWidth(), bitmap3.getHeight(), bitmapG, it6Var2.s().n == null ? bitmap4 : null);
                } else {
                    y01Var = null;
                }
                return new ne7(it6Var2.J, it6Var2.K, y01Var, it6Var2.Q, new HashMap(it6Var2.S), new HashMap(it6Var2.T), (qu0) it6Var2.U.getValue(), it6Var2.R, z3);
            case 6:
                x32.R(obj);
                Application application = ((it6) this.j0).b;
                String str3 = ((gm8) this.k0).a;
                try {
                    File file4 = new File(application.getFilesDir(), "poster_stickers");
                    file4.mkdirs();
                    file2 = new File(file4, str3.concat(".png"));
                    options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(file2.getAbsolutePath(), options);
                    i = 1;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                while (true) {
                    int i3 = i * 2;
                    if (Math.max(options.outWidth, options.outHeight) / i3 < 160) {
                        String absolutePath = file2.getAbsolutePath();
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i;
                        tg7Var2 = BitmapFactory.decodeFile(absolutePath, options2);
                        return (Bitmap) (tg7Var2 instanceof tg7 ? null : tg7Var2);
                    }
                    i = i3;
                }
            case 7:
                x32.R(obj);
                Application application2 = ((it6) this.j0).b;
                gp6 gp6Var = (gp6) this.k0;
                return jl8.r(application2, gp6Var.b, u06.m("Auvalys-Poster-", new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date())), gp6Var.d);
            case 8:
                x32.R(obj);
                Context context2 = (Context) this.j0;
                Uri uriC = FileProvider.c(context2, context2.getPackageName() + ".files", (File) this.k0);
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("image/png");
                intent.putExtra("android.intent.extra.STREAM", uriC);
                intent.setClipData(ClipData.newRawUri(null, uriC));
                intent.addFlags(1);
                Intent intentCreateChooser = Intent.createChooser(intent, context2.getString(R.string.you_share_title));
                Context baseContext = context2;
                while (true) {
                    if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else if (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        baseContext.getClass();
                    } else {
                        activity = null;
                    }
                }
                if (activity == null) {
                    intentCreateChooser.addFlags(268435456);
                }
                context2.startActivity(intentCreateChooser);
                return dj9.a;
            case 9:
                int[] iArr = oz.r;
                int[] iArr2 = oz.s;
                x32.R(obj);
                Context context3 = (Context) this.j0;
                in8 in8Var = (in8) this.k0;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1080, 1920, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                int i4 = in8Var.a;
                fr2 fr2Var = i4 > 0 ? (fr2) lr2.a.get(in8Var.a()) : lr2.b;
                int iV0 = k75.v0(fr2Var.d);
                int iV02 = k75.v0(fr2Var.c);
                Paint paint = new Paint(1);
                canvas.drawColor(-16250869);
                paint.setShader(new RadialGradient(540.0f, 620.0f, 820.0f, new int[]{js5.n(iV0, 117), js5.n(iV0, 34), 0}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
                fr2 fr2Var2 = fr2Var;
                canvas.drawRect(0.0f, 0.0f, 1080.0f, 1920.0f, paint);
                paint.setShader(null);
                Random random = new Random(1080L);
                for (int i5 = 0; i5 < 90; i5++) {
                    paint.setColor(Color.argb(random.nextInt(75) + 25, 255, 255, 255));
                    canvas.drawCircle(random.nextFloat() * 1080.0f, random.nextFloat() * 1920.0f, (random.nextFloat() * 2.6f) + 1.2f, paint);
                }
                TextPaint textPaint = new TextPaint(1);
                textPaint.setTextAlign(Paint.Align.CENTER);
                Typeface typeface = Typeface.DEFAULT;
                textPaint.setTypeface(Typeface.create(typeface, 1));
                textPaint.setLetterSpacing(0.28f);
                textPaint.setTextSize(38.0f);
                textPaint.setColor(Color.argb(190, 255, 255, 255));
                canvas.drawText(context3.getString(R.string.you_poster_streak_heading), 540.0f, 170.0f, textPaint);
                String string2 = context3.getString(iArr2[in8Var.a()]);
                string2.getClass();
                textPaint.setLetterSpacing(0.04f);
                textPaint.setTextSize(42.0f);
                float fMeasureText = textPaint.measureText(string2) / 2.0f;
                RectF rectF = new RectF((540.0f - fMeasureText) - 44.0f, 214.0f, fMeasureText + 540.0f + 44.0f, 296.0f);
                paint.setColor(js5.n(iV0, 72));
                canvas.drawRoundRect(rectF, 41.0f, 41.0f, paint);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(3.0f);
                paint.setColor(js5.n(iV02, 176));
                canvas.drawRoundRect(rectF, 41.0f, 41.0f, paint);
                paint.setStyle(Paint.Style.FILL);
                textPaint.setColor(js5.A(0.35f, iV02));
                canvas.drawText(string2, 540.0f, 270.0f, textPaint);
                js5.x(canvas, fr2Var2, i4 > 0, 330.0f, 336.0f, 420.0f, 520.0f);
                textPaint.setTypeface(Typeface.create("sans-serif-black", 0));
                textPaint.setLetterSpacing(-0.02f);
                textPaint.setTextSize(330.0f);
                textPaint.setShader(new LinearGradient(0.0f, 960.0f, 0.0f, 1220.0f, -1, js5.A(0.1f, iV02), Shader.TileMode.CLAMP));
                canvas.drawText(String.valueOf(i4), 540.0f, 1220.0f, textPaint);
                textPaint.setShader(null);
                textPaint.setTypeface(typeface);
                textPaint.setLetterSpacing(0.0f);
                textPaint.setTextSize(50.0f);
                textPaint.setColor(Color.argb(205, 255, 255, 255));
                canvas.drawText(context3.getResources().getQuantityString(R.plurals.you_days_in_row, i4), 540.0f, 1300.0f, textPaint);
                RectF rectF2 = new RectF(80.0f, 1360.0f, 525.0f, 1548.0f);
                String string3 = context3.getString(R.string.you_poster_longest);
                string3.getClass();
                js5.R(canvas, paint, textPaint, rectF2, string3, String.valueOf(in8Var.c));
                RectF rectF3 = new RectF(555.0f, 1360.0f, 1000.0f, 1548.0f);
                String string4 = context3.getString(R.string.you_poster_days_listened);
                string4.getClass();
                js5.R(canvas, paint, textPaint, rectF3, string4, String.valueOf(in8Var.d));
                int i6 = 0;
                while (i6 < 10) {
                    float f = (i6 * 92.0f) + 126.0f;
                    boolean z4 = i4 >= iArr[i6] && (i6 > 0 || i4 == 0);
                    js5.x(canvas, (z4 || i6 == 0) ? (fr2) lr2.a.get(i6) : lr2.b, z4 || i6 == 0, f - 22.0f, 1608.0f, 44.0f, 54.0f);
                    if (i6 == in8Var.a()) {
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setStrokeWidth(3.0f);
                        paint.setColor(Color.argb(220, 255, 255, 255));
                        canvas.drawCircle(f, 1636.0f, 40.0f, paint);
                        paint.setStyle(Paint.Style.FILL);
                    }
                    i6++;
                }
                textPaint.setTextSize(38.0f);
                textPaint.setColor(Color.argb(170, 255, 255, 255));
                Integer numC = in8Var.c();
                if (numC != null) {
                    int iIntValue = numC.intValue();
                    int i7 = iArr[iIntValue] - i4;
                    string = context3.getResources().getQuantityString(R.plurals.you_streak_next, i7, context3.getString(iArr2[iIntValue]), Integer.valueOf(i7));
                    string.getClass();
                } else {
                    string = context3.getString(R.string.you_streak_all);
                    string.getClass();
                }
                canvas.drawText(string, 540.0f, 1745.0f, textPaint);
                textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                textPaint.setLetterSpacing(0.0f);
                textPaint.setTextSize(50.0f);
                textPaint.setColor(-1);
                textPaint.setTextAlign(Paint.Align.LEFT);
                String string5 = context3.getString(R.string.app_name);
                string5.getClass();
                float fMeasureText2 = 540.0f - ((textPaint.measureText(string5) + 106.0f) / 2.0f);
                canvas.save();
                canvas.translate(fMeasureText2, 1786.0f);
                lt0 lt0Var = new lt0();
                v02 v02VarG = w02.g();
                y64 y64Var = y64.X;
                wf wfVarA = xf.a(canvas);
                kt0 kt0Var = lt0Var.X;
                r02 r02Var = kt0Var.a;
                y64 y64Var2 = kt0Var.b;
                it0 it0Var = kt0Var.c;
                long j = kt0Var.d;
                kt0Var.a = v02VarG;
                kt0Var.b = y64Var;
                kt0Var.c = wfVarA;
                kt0Var.d = (Float.floatToRawIntBits(84.0f) << 32) | (Float.floatToRawIntBits(84.0f) & 4294967295L);
                wfVarA.i();
                mj7.x0(lt0Var);
                wfVarA.q();
                kt0Var.a = r02Var;
                kt0Var.b = y64Var2;
                kt0Var.c = it0Var;
                kt0Var.d = j;
                canvas.restore();
                canvas.drawText(string5, fMeasureText2 + 84.0f + 22.0f, 1846.0f, textPaint);
                textPaint.setTextAlign(Paint.Align.CENTER);
                return bitmapCreateBitmap;
            case DictionaryEntry.BASE_FORM /* 10 */:
                x32.R(obj);
                Bitmap bitmap5 = ((d70) this.j0).a;
                rp1 rp1Var = (rp1) this.k0;
                int i8 = rp1Var.c;
                try {
                    int iMin = Math.min(i8, 512);
                    if (iMin < 1) {
                        iMin = 1;
                    }
                    int iMin2 = Math.min(i8, 512);
                    if (iMin2 >= 1) {
                        b5 = iMin2;
                    }
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, b5, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap2.getClass();
                    try {
                        int width = bitmapCreateBitmap2.getWidth();
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                        canvas2.drawColor(-1);
                        int i9 = rp1Var.a;
                        int i10 = rp1Var.b;
                        canvas2.drawBitmap(bitmap5, new Rect(i9, i10, i9 + i8, i8 + i10), new Rect(0, 0, width, width), new Paint(3));
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
                        if (bitmapCreateBitmap2.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream)) {
                            byteArray = byteArrayOutputStream.toByteArray();
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                } catch (OutOfMemoryError unused2) {
                }
                return byteArray;
            case DictionaryEntry.READING /* 11 */:
                x32.R(obj);
                ((j27) this.j0).f.L((io7) this.k0);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return s(obj);
            case 13:
                x32.R(obj);
                th6 th6Var = (th6) this.k0;
                if (th6Var != null) {
                    try {
                        y95 y95VarB = th6Var.b();
                        if (y95VarB != null) {
                            y95VarB.stop();
                            y95VarB.t();
                        }
                    } catch (Throwable th3) {
                        tg7Var3 = new tg7(th3);
                    }
                }
                if (th6Var != null) {
                    th6Var.o();
                    obj2 = dj9.a;
                }
                tg7Var3 = obj2;
                return new ug7(tg7Var3);
            case 14:
                x32.R(obj);
                sd0.I(((qc6) this.j0).a, "SELECT * FROM album WHERE savedAt IS NOT NULL ORDER BY id", new xn6((t41) this.k0, (byte) 18));
                return dj9.a;
            case 15:
                x32.R(obj);
                sd0.I(((qc6) this.j0).a, "SELECT * FROM artist WHERE followedAt IS NOT NULL ORDER BY id", new xn6((t41) this.k0, (byte) 19));
                return dj9.a;
            case 16:
                x32.R(obj);
                sd0.I(((qc6) this.j0).a, "SELECT songId, source, synced, plain, offsetMs, pinned, romanize FROM lyrics WHERE pinned = 1 OR offsetMs != 0 OR romanize = 0 ORDER BY songId", new xn6((s4) this.k0, (byte) 20));
                return dj9.a;
            case 17:
                x32.R(obj);
                sd0.I(((qc6) this.j0).a, "SELECT songId, source, pickedAt FROM lyrics_pick ORDER BY songId", new xn6((p70) this.k0, b2));
                return dj9.a;
            case 18:
                x32.R(obj);
                sd0.I(((qc6) this.j0).a, "SELECT * FROM speed_dial_pin ORDER BY id", new xn6((x41) this.k0, (byte) 22));
                return dj9.a;
            case 19:
                x32.R(obj);
                Cursor cursorW = ((qc6) this.j0).a.a().f().O().w("SELECT songId, startedAt, playedMs FROM play_event ORDER BY songId, startedAt, id");
                v41 v41Var = (v41) this.k0;
                while (cursorW.moveToNext()) {
                    try {
                        if (!cursorW.isNull(0)) {
                            String string6 = cursorW.getString(0);
                            string6.getClass();
                            v41Var.d(string6, new Long(cursorW.getLong(1)), new Long(cursorW.getLong(2)));
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            s38.w0(cursorW, th4);
                            throw th5;
                        }
                    }
                }
                cursorW.close();
                return dj9.a;
            case 20:
                x32.R(obj);
                sd0.I(((qc6) this.j0).a, "SELECT * FROM podcast WHERE savedAt IS NOT NULL ORDER BY id", new xn6((t41) this.k0, (byte) 23));
                return dj9.a;
            case 21:
                x32.R(obj);
                sd0.I(((qc6) this.j0).a, "SELECT songId, day, at FROM play_removal ORDER BY songId, day, at", new xn6((kb) this.k0, (byte) 24));
                return dj9.a;
            case 22:
                x32.R(obj);
                sd0.I(((qc6) this.j0).a, "SELECT id, title, artistNames, artistIds, albumId, albumTitle, durationSec, thumbnailUrl, explicit, isVideo, likedAt, addedAt, blocked, uploaded, episode FROM song WHERE likedAt IS NOT NULL OR addedAt IS NOT NULL OR blocked = 1 OR id IN (SELECT songId FROM play_event) OR id IN (SELECT songId FROM playlist_song WHERE playlistId NOT LIKE 'auto:%' AND playlistId NOT LIKE 'stats:%') OR id IN (SELECT songId FROM lyrics_pick) OR id IN (SELECT songId FROM lyrics WHERE pinned = 1 OR offsetMs != 0 OR romanize = 0) OR id IN (SELECT songId FROM play_removal) ORDER BY id", new xn6((kb) this.k0, b));
                return dj9.a;
            case 23:
                x32.R(obj);
                xl1 xl1VarK0 = ((im1) this.j0).H().k0(t.U0);
                xl1VarK0.getClass();
                bm1 bm1Var = (bm1) xl1VarK0;
                ed1 ed1Var = new ed1();
                rr5.X(f53.X, bm1Var, lm1.h0, new ys5(ed1Var, (v13) this.k0, byteArray, b2));
                while (!ed1Var.V()) {
                    try {
                        return y06.f0(bm1Var, new da3(ed1Var, byteArray, b5));
                    } catch (InterruptedException unused3) {
                    }
                }
                return ed1Var.I();
            case 24:
                x32.R(obj);
                zq5 zq5Var = (zq5) this.k0;
                Map map = ps7.a;
                String str4 = (String) zq5Var.getValue();
                tr7 tr7Var = (tr7) this.j0;
                if (tt3.o0(str4, tr7Var.e())) {
                    tr7Var.g();
                } else {
                    tr7Var.l((String) zq5Var.getValue());
                }
                return dj9.a;
            case 25:
                x32.R(obj);
                if (((a28) this.j0).x.h() > 0) {
                    Toast.makeText((Context) this.k0, R.string.lyrics_video_failed, 0).show();
                }
                return dj9.a;
            case 26:
                x32.R(obj);
                im1 im1Var = (im1) this.j0;
                p28 p28Var = (p28) this.k0;
                lu1 lu1Var = p28Var.c;
                lu1 lu1Var2 = p28Var.c;
                if (lu1Var.l()) {
                    rr5.Y(im1Var, null, null, new o28(p28Var, byteArray, z ? (byte) 1 : (byte) 0), 3);
                }
                if (lu1Var2.m()) {
                    rr5.Y(im1Var, null, null, new o28(p28Var, byteArray, b5), 3);
                }
                if (lu1Var2.n()) {
                    rr5.Y(im1Var, null, null, new o28(p28Var, byteArray, b3), 3);
                }
                if (((Boolean) ((e86) lu1Var2.i0).getValue()).booleanValue()) {
                    rr5.Y(im1Var, null, null, new o28(p28Var, byteArray, b4), 3);
                }
                return dj9.a;
            case 27:
                x32.R(obj);
                if (((Boolean) ((zq5) this.k0).getValue()).booleanValue()) {
                    ((ig8) this.j0).h();
                }
                return dj9.a;
            case 28:
                x32.R(obj);
                eh8 eh8Var = (eh8) this.j0;
                int i11 = eh8Var.f;
                zq5 zq5Var2 = (zq5) this.k0;
                if (i11 != ((Number) zq5Var2.getValue()).intValue()) {
                    eh8Var.a(eh8Var.f >= 0);
                    eh8Var.f = ((Number) zq5Var2.getValue()).intValue();
                }
                return dj9.a;
            default:
                x32.R(obj);
                if (!((Set) this.j0).isEmpty()) {
                    ny7 ny7Var = new ny7((Set) this.j0, true);
                    ly7 ly7VarA = ((ky7) ny7Var.d.getValue()).c() ? ny7Var.a() : null;
                    if (ly7VarA != null) {
                        int i12 = ly7VarA.g.c;
                        Integer numValueOf = i12 != -1 ? Integer.valueOf(i12) : null;
                        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 1;
                        synchronized (((oj8) this.k0).h0) {
                            oj8Var = (oj8) this.k0;
                            if (oj8Var.m0 != iIntValue2) {
                                oj8Var.m0 = iIntValue2;
                                z = true;
                            }
                        }
                        if (z) {
                            oj8Var.f();
                        }
                    }
                }
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qd6(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qd6(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
        this.k0 = obj2;
    }
}
