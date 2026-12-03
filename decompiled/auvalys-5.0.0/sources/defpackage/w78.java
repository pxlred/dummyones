package defpackage;

import ai.onnxruntime.R;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w78 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ w78(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x019c  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        long jFloatToRawIntBits;
        long j;
        d79 d79VarD;
        rc4 rc4Var;
        cp cpVar;
        tc tcVar;
        byte b = this.X;
        byte b2 = 10;
        final byte b3 = 4;
        int i = -1;
        ek1 ek1Var = null;
        final byte b4 = 2;
        final byte b5 = 3;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        final byte b6 = 1;
        dj9 dj9Var = dj9.a;
        Object obj = this.Z;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                v45 v45Var = (v45) obj;
                long jH = ((u45) obj2).a.h();
                int iE = v45Var.e(jH);
                if (iE >= 0 || ((iE = v45Var.c(jH)) >= 0 && jH - v45Var.f(iE) < 3000)) {
                    i = iE;
                }
                break;
            case 1:
                f88 f88Var = (f88) obj2;
                mn2 mn2Var = (mn2) obj;
                if (!tt3.o0(f88Var, mn2Var.a)) {
                    n81.x0(mn2Var.b, new gs7(f88Var, b2));
                    zb7 zb7Var = mn2Var.c;
                    if (zb7Var != null) {
                        zb7Var.b();
                        break;
                    }
                }
                break;
            case 2:
                ji0 ji0Var = new ji0();
                ji0Var.a = qb8.a.d((Context) obj2);
                ji0Var.d = (gw1) obj;
                ji0Var.e = (byte) 2;
                break;
            case 3:
                ku7 ku7Var = (ku7) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ku7Var.d(ku7Var.c().size() != arrayList.size() ? i81.x1(arrayList) : le2.X);
                break;
            case 4:
                break;
            case 5:
                th6 th6Var = ((wp7) obj2).b;
                List list = ((j67) obj).a;
                ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((f67) it.next()).f);
                }
                th6.j(th6Var, arrayList2, 0, 4);
                break;
            case 6:
                List list2 = (List) obj;
                i30 i30Var = cp8.a;
                lp0 lp0Var = ((ms8) obj2).a;
                lp0Var.getClass();
                if (Build.VERSION.SDK_INT >= 33) {
                    CameraCharacteristics.Key key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                    key.getClass();
                    long[] jArr = (long[]) ((uk0) lp0Var).h(key);
                    if (jArr != null && jArr.length != 0) {
                        HashSet hashSet = new HashSet();
                        for (long j2 : jArr) {
                            hashSet.add(Long.valueOf(j2));
                        }
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = true;
                            } else if (!hashSet.contains(Long.valueOf(((rs8) it2.next()).c.X))) {
                            }
                        }
                    }
                }
                break;
            case 7:
                u55 u55Var = (u55) obj2;
                try {
                    String name = ((nv8) obj).c.getName();
                    name.getClass();
                    u55Var.T(name);
                    break;
                } catch (Throwable unused) {
                    break;
                }
            case 8:
                vv8 vv8Var = (vv8) obj2;
                final jv8 jv8Var = (jv8) obj;
                p34 p34Var = av8.a;
                jv8Var.getClass();
                y34 y34Var = new y34();
                s22.b0(y34Var, "type", "snapshot");
                s22.a0(y34Var, "version", 1);
                y34 y34Var2 = new y34();
                s22.a0(y34Var2, "version", 1);
                s22.b0(y34Var2, "platform", "android");
                final byte b7 = false ? (byte) 1 : (byte) 0;
                s22.c0(y34Var2, "songs", new h13() { // from class: e98
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        byte b8 = b7;
                        dj9 dj9Var2 = dj9.a;
                        jv8 jv8Var2 = jv8Var;
                        x24 x24Var = (x24) obj3;
                        switch (b8) {
                            case 0:
                                x24Var.getClass();
                                for (kv8 kv8Var : jv8Var2.a) {
                                    y34 y34Var3 = new y34();
                                    s22.b0(y34Var3, "id", kv8Var.a);
                                    s22.b0(y34Var3, "title", kv8Var.b);
                                    s22.b0(y34Var3, "artists", kv8Var.c);
                                    String str = kv8Var.d;
                                    if (str != null) {
                                        s22.b0(y34Var3, "artistId", str);
                                    }
                                    String str2 = kv8Var.e;
                                    if (str2 != null) {
                                        s22.b0(y34Var3, "album", str2);
                                    }
                                    String str3 = kv8Var.f;
                                    if (str3 != null) {
                                        s22.b0(y34Var3, "albumId", str3);
                                    }
                                    Integer num = kv8Var.g;
                                    if (num != null) {
                                        s22.a0(y34Var3, "duration", Integer.valueOf(num.intValue()));
                                    }
                                    String str4 = kv8Var.h;
                                    if (str4 != null) {
                                        s22.b0(y34Var3, "thumbnail", str4);
                                    }
                                    x24Var.a.add(y34Var3.a());
                                }
                                break;
                            case 1:
                                x24Var.getClass();
                                for (tu8 tu8Var : jv8Var2.b) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    c44 c44VarB = i34.b(tu8Var.a);
                                    c44VarB.getClass();
                                    c44 c44VarA = i34.a(Long.valueOf(tu8Var.b));
                                    c44VarA.getClass();
                                    x24Var.a.add(new x34(linkedHashMap));
                                }
                                break;
                            case 2:
                                x24Var.getClass();
                                for (zu8 zu8Var : jv8Var2.c) {
                                    y34 y34Var4 = new y34();
                                    s22.b0(y34Var4, "syncId", zu8Var.a);
                                    s22.b0(y34Var4, "name", zu8Var.b);
                                    Long l = zu8Var.c;
                                    if (l != null) {
                                        s22.a0(y34Var4, "createdAt", Long.valueOf(l.longValue()));
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList arrayList4 = zu8Var.d;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj4 = arrayList4.get(i2);
                                        i2++;
                                        c44 c44VarB2 = i34.b((String) obj4);
                                        c44VarB2.getClass();
                                        arrayList3.add(c44VarB2);
                                    }
                                    y34Var4.b(new w24(arrayList3), "songIds");
                                    String str5 = zu8Var.e;
                                    if (str5 != null) {
                                        s22.b0(y34Var4, "browseId", str5);
                                    }
                                    x24Var.a.add(y34Var4.a());
                                }
                                break;
                            case 3:
                                x24Var.getClass();
                                for (cv8 cv8Var : jv8Var2.d) {
                                    y34 y34Var5 = new y34();
                                    String str6 = cv8Var.a;
                                    s22.b0(y34Var5, "kind", str6);
                                    s22.b0(y34Var5, "id", cv8Var.b);
                                    String str7 = cv8Var.c;
                                    if (str7 != null) {
                                        s22.b0(y34Var5, "title", str7);
                                    }
                                    String str8 = cv8Var.d;
                                    if (str8 != null) {
                                        s22.b0(y34Var5, str6.equals("playlist") ? "author" : "artists", str8);
                                    }
                                    String str9 = cv8Var.e;
                                    if (str9 != null) {
                                        s22.b0(y34Var5, "thumbnail", str9);
                                    }
                                    String str10 = cv8Var.f;
                                    if (str10 != null) {
                                        s22.b0(y34Var5, str6.equals("album") ? "playlistId" : "browseId", str10);
                                    }
                                    Integer num2 = cv8Var.g;
                                    if (num2 != null) {
                                        s22.a0(y34Var5, "year", Integer.valueOf(num2.intValue()));
                                    }
                                    x24Var.a.add(y34Var5.a());
                                }
                                break;
                            default:
                                x24Var.getClass();
                                for (yu8 yu8Var : jv8Var2.e) {
                                    y34 y34Var6 = new y34();
                                    s22.b0(y34Var6, "id", yu8Var.a);
                                    s22.a0(y34Var6, "time", Long.valueOf(yu8Var.b));
                                    s22.a0(y34Var6, "ms", Long.valueOf(yu8Var.c));
                                    x24Var.a.add(y34Var6.a());
                                }
                                break;
                        }
                        return dj9Var2;
                    }
                });
                s22.c0(y34Var2, "liked", new h13() { // from class: e98
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        byte b8 = b6;
                        dj9 dj9Var2 = dj9.a;
                        jv8 jv8Var2 = jv8Var;
                        x24 x24Var = (x24) obj3;
                        switch (b8) {
                            case 0:
                                x24Var.getClass();
                                for (kv8 kv8Var : jv8Var2.a) {
                                    y34 y34Var3 = new y34();
                                    s22.b0(y34Var3, "id", kv8Var.a);
                                    s22.b0(y34Var3, "title", kv8Var.b);
                                    s22.b0(y34Var3, "artists", kv8Var.c);
                                    String str = kv8Var.d;
                                    if (str != null) {
                                        s22.b0(y34Var3, "artistId", str);
                                    }
                                    String str2 = kv8Var.e;
                                    if (str2 != null) {
                                        s22.b0(y34Var3, "album", str2);
                                    }
                                    String str3 = kv8Var.f;
                                    if (str3 != null) {
                                        s22.b0(y34Var3, "albumId", str3);
                                    }
                                    Integer num = kv8Var.g;
                                    if (num != null) {
                                        s22.a0(y34Var3, "duration", Integer.valueOf(num.intValue()));
                                    }
                                    String str4 = kv8Var.h;
                                    if (str4 != null) {
                                        s22.b0(y34Var3, "thumbnail", str4);
                                    }
                                    x24Var.a.add(y34Var3.a());
                                }
                                break;
                            case 1:
                                x24Var.getClass();
                                for (tu8 tu8Var : jv8Var2.b) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    c44 c44VarB = i34.b(tu8Var.a);
                                    c44VarB.getClass();
                                    c44 c44VarA = i34.a(Long.valueOf(tu8Var.b));
                                    c44VarA.getClass();
                                    x24Var.a.add(new x34(linkedHashMap));
                                }
                                break;
                            case 2:
                                x24Var.getClass();
                                for (zu8 zu8Var : jv8Var2.c) {
                                    y34 y34Var4 = new y34();
                                    s22.b0(y34Var4, "syncId", zu8Var.a);
                                    s22.b0(y34Var4, "name", zu8Var.b);
                                    Long l = zu8Var.c;
                                    if (l != null) {
                                        s22.a0(y34Var4, "createdAt", Long.valueOf(l.longValue()));
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList arrayList4 = zu8Var.d;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj4 = arrayList4.get(i2);
                                        i2++;
                                        c44 c44VarB2 = i34.b((String) obj4);
                                        c44VarB2.getClass();
                                        arrayList3.add(c44VarB2);
                                    }
                                    y34Var4.b(new w24(arrayList3), "songIds");
                                    String str5 = zu8Var.e;
                                    if (str5 != null) {
                                        s22.b0(y34Var4, "browseId", str5);
                                    }
                                    x24Var.a.add(y34Var4.a());
                                }
                                break;
                            case 3:
                                x24Var.getClass();
                                for (cv8 cv8Var : jv8Var2.d) {
                                    y34 y34Var5 = new y34();
                                    String str6 = cv8Var.a;
                                    s22.b0(y34Var5, "kind", str6);
                                    s22.b0(y34Var5, "id", cv8Var.b);
                                    String str7 = cv8Var.c;
                                    if (str7 != null) {
                                        s22.b0(y34Var5, "title", str7);
                                    }
                                    String str8 = cv8Var.d;
                                    if (str8 != null) {
                                        s22.b0(y34Var5, str6.equals("playlist") ? "author" : "artists", str8);
                                    }
                                    String str9 = cv8Var.e;
                                    if (str9 != null) {
                                        s22.b0(y34Var5, "thumbnail", str9);
                                    }
                                    String str10 = cv8Var.f;
                                    if (str10 != null) {
                                        s22.b0(y34Var5, str6.equals("album") ? "playlistId" : "browseId", str10);
                                    }
                                    Integer num2 = cv8Var.g;
                                    if (num2 != null) {
                                        s22.a0(y34Var5, "year", Integer.valueOf(num2.intValue()));
                                    }
                                    x24Var.a.add(y34Var5.a());
                                }
                                break;
                            default:
                                x24Var.getClass();
                                for (yu8 yu8Var : jv8Var2.e) {
                                    y34 y34Var6 = new y34();
                                    s22.b0(y34Var6, "id", yu8Var.a);
                                    s22.a0(y34Var6, "time", Long.valueOf(yu8Var.b));
                                    s22.a0(y34Var6, "ms", Long.valueOf(yu8Var.c));
                                    x24Var.a.add(y34Var6.a());
                                }
                                break;
                        }
                        return dj9Var2;
                    }
                });
                s22.c0(y34Var2, "playlists", new h13() { // from class: e98
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        byte b8 = b4;
                        dj9 dj9Var2 = dj9.a;
                        jv8 jv8Var2 = jv8Var;
                        x24 x24Var = (x24) obj3;
                        switch (b8) {
                            case 0:
                                x24Var.getClass();
                                for (kv8 kv8Var : jv8Var2.a) {
                                    y34 y34Var3 = new y34();
                                    s22.b0(y34Var3, "id", kv8Var.a);
                                    s22.b0(y34Var3, "title", kv8Var.b);
                                    s22.b0(y34Var3, "artists", kv8Var.c);
                                    String str = kv8Var.d;
                                    if (str != null) {
                                        s22.b0(y34Var3, "artistId", str);
                                    }
                                    String str2 = kv8Var.e;
                                    if (str2 != null) {
                                        s22.b0(y34Var3, "album", str2);
                                    }
                                    String str3 = kv8Var.f;
                                    if (str3 != null) {
                                        s22.b0(y34Var3, "albumId", str3);
                                    }
                                    Integer num = kv8Var.g;
                                    if (num != null) {
                                        s22.a0(y34Var3, "duration", Integer.valueOf(num.intValue()));
                                    }
                                    String str4 = kv8Var.h;
                                    if (str4 != null) {
                                        s22.b0(y34Var3, "thumbnail", str4);
                                    }
                                    x24Var.a.add(y34Var3.a());
                                }
                                break;
                            case 1:
                                x24Var.getClass();
                                for (tu8 tu8Var : jv8Var2.b) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    c44 c44VarB = i34.b(tu8Var.a);
                                    c44VarB.getClass();
                                    c44 c44VarA = i34.a(Long.valueOf(tu8Var.b));
                                    c44VarA.getClass();
                                    x24Var.a.add(new x34(linkedHashMap));
                                }
                                break;
                            case 2:
                                x24Var.getClass();
                                for (zu8 zu8Var : jv8Var2.c) {
                                    y34 y34Var4 = new y34();
                                    s22.b0(y34Var4, "syncId", zu8Var.a);
                                    s22.b0(y34Var4, "name", zu8Var.b);
                                    Long l = zu8Var.c;
                                    if (l != null) {
                                        s22.a0(y34Var4, "createdAt", Long.valueOf(l.longValue()));
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList arrayList4 = zu8Var.d;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj4 = arrayList4.get(i2);
                                        i2++;
                                        c44 c44VarB2 = i34.b((String) obj4);
                                        c44VarB2.getClass();
                                        arrayList3.add(c44VarB2);
                                    }
                                    y34Var4.b(new w24(arrayList3), "songIds");
                                    String str5 = zu8Var.e;
                                    if (str5 != null) {
                                        s22.b0(y34Var4, "browseId", str5);
                                    }
                                    x24Var.a.add(y34Var4.a());
                                }
                                break;
                            case 3:
                                x24Var.getClass();
                                for (cv8 cv8Var : jv8Var2.d) {
                                    y34 y34Var5 = new y34();
                                    String str6 = cv8Var.a;
                                    s22.b0(y34Var5, "kind", str6);
                                    s22.b0(y34Var5, "id", cv8Var.b);
                                    String str7 = cv8Var.c;
                                    if (str7 != null) {
                                        s22.b0(y34Var5, "title", str7);
                                    }
                                    String str8 = cv8Var.d;
                                    if (str8 != null) {
                                        s22.b0(y34Var5, str6.equals("playlist") ? "author" : "artists", str8);
                                    }
                                    String str9 = cv8Var.e;
                                    if (str9 != null) {
                                        s22.b0(y34Var5, "thumbnail", str9);
                                    }
                                    String str10 = cv8Var.f;
                                    if (str10 != null) {
                                        s22.b0(y34Var5, str6.equals("album") ? "playlistId" : "browseId", str10);
                                    }
                                    Integer num2 = cv8Var.g;
                                    if (num2 != null) {
                                        s22.a0(y34Var5, "year", Integer.valueOf(num2.intValue()));
                                    }
                                    x24Var.a.add(y34Var5.a());
                                }
                                break;
                            default:
                                x24Var.getClass();
                                for (yu8 yu8Var : jv8Var2.e) {
                                    y34 y34Var6 = new y34();
                                    s22.b0(y34Var6, "id", yu8Var.a);
                                    s22.a0(y34Var6, "time", Long.valueOf(yu8Var.b));
                                    s22.a0(y34Var6, "ms", Long.valueOf(yu8Var.c));
                                    x24Var.a.add(y34Var6.a());
                                }
                                break;
                        }
                        return dj9Var2;
                    }
                });
                s22.c0(y34Var2, "saved", new h13() { // from class: e98
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        byte b8 = b5;
                        dj9 dj9Var2 = dj9.a;
                        jv8 jv8Var2 = jv8Var;
                        x24 x24Var = (x24) obj3;
                        switch (b8) {
                            case 0:
                                x24Var.getClass();
                                for (kv8 kv8Var : jv8Var2.a) {
                                    y34 y34Var3 = new y34();
                                    s22.b0(y34Var3, "id", kv8Var.a);
                                    s22.b0(y34Var3, "title", kv8Var.b);
                                    s22.b0(y34Var3, "artists", kv8Var.c);
                                    String str = kv8Var.d;
                                    if (str != null) {
                                        s22.b0(y34Var3, "artistId", str);
                                    }
                                    String str2 = kv8Var.e;
                                    if (str2 != null) {
                                        s22.b0(y34Var3, "album", str2);
                                    }
                                    String str3 = kv8Var.f;
                                    if (str3 != null) {
                                        s22.b0(y34Var3, "albumId", str3);
                                    }
                                    Integer num = kv8Var.g;
                                    if (num != null) {
                                        s22.a0(y34Var3, "duration", Integer.valueOf(num.intValue()));
                                    }
                                    String str4 = kv8Var.h;
                                    if (str4 != null) {
                                        s22.b0(y34Var3, "thumbnail", str4);
                                    }
                                    x24Var.a.add(y34Var3.a());
                                }
                                break;
                            case 1:
                                x24Var.getClass();
                                for (tu8 tu8Var : jv8Var2.b) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    c44 c44VarB = i34.b(tu8Var.a);
                                    c44VarB.getClass();
                                    c44 c44VarA = i34.a(Long.valueOf(tu8Var.b));
                                    c44VarA.getClass();
                                    x24Var.a.add(new x34(linkedHashMap));
                                }
                                break;
                            case 2:
                                x24Var.getClass();
                                for (zu8 zu8Var : jv8Var2.c) {
                                    y34 y34Var4 = new y34();
                                    s22.b0(y34Var4, "syncId", zu8Var.a);
                                    s22.b0(y34Var4, "name", zu8Var.b);
                                    Long l = zu8Var.c;
                                    if (l != null) {
                                        s22.a0(y34Var4, "createdAt", Long.valueOf(l.longValue()));
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList arrayList4 = zu8Var.d;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj4 = arrayList4.get(i2);
                                        i2++;
                                        c44 c44VarB2 = i34.b((String) obj4);
                                        c44VarB2.getClass();
                                        arrayList3.add(c44VarB2);
                                    }
                                    y34Var4.b(new w24(arrayList3), "songIds");
                                    String str5 = zu8Var.e;
                                    if (str5 != null) {
                                        s22.b0(y34Var4, "browseId", str5);
                                    }
                                    x24Var.a.add(y34Var4.a());
                                }
                                break;
                            case 3:
                                x24Var.getClass();
                                for (cv8 cv8Var : jv8Var2.d) {
                                    y34 y34Var5 = new y34();
                                    String str6 = cv8Var.a;
                                    s22.b0(y34Var5, "kind", str6);
                                    s22.b0(y34Var5, "id", cv8Var.b);
                                    String str7 = cv8Var.c;
                                    if (str7 != null) {
                                        s22.b0(y34Var5, "title", str7);
                                    }
                                    String str8 = cv8Var.d;
                                    if (str8 != null) {
                                        s22.b0(y34Var5, str6.equals("playlist") ? "author" : "artists", str8);
                                    }
                                    String str9 = cv8Var.e;
                                    if (str9 != null) {
                                        s22.b0(y34Var5, "thumbnail", str9);
                                    }
                                    String str10 = cv8Var.f;
                                    if (str10 != null) {
                                        s22.b0(y34Var5, str6.equals("album") ? "playlistId" : "browseId", str10);
                                    }
                                    Integer num2 = cv8Var.g;
                                    if (num2 != null) {
                                        s22.a0(y34Var5, "year", Integer.valueOf(num2.intValue()));
                                    }
                                    x24Var.a.add(y34Var5.a());
                                }
                                break;
                            default:
                                x24Var.getClass();
                                for (yu8 yu8Var : jv8Var2.e) {
                                    y34 y34Var6 = new y34();
                                    s22.b0(y34Var6, "id", yu8Var.a);
                                    s22.a0(y34Var6, "time", Long.valueOf(yu8Var.b));
                                    s22.a0(y34Var6, "ms", Long.valueOf(yu8Var.c));
                                    x24Var.a.add(y34Var6.a());
                                }
                                break;
                        }
                        return dj9Var2;
                    }
                });
                s22.c0(y34Var2, "plays", new h13() { // from class: e98
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        byte b8 = b3;
                        dj9 dj9Var2 = dj9.a;
                        jv8 jv8Var2 = jv8Var;
                        x24 x24Var = (x24) obj3;
                        switch (b8) {
                            case 0:
                                x24Var.getClass();
                                for (kv8 kv8Var : jv8Var2.a) {
                                    y34 y34Var3 = new y34();
                                    s22.b0(y34Var3, "id", kv8Var.a);
                                    s22.b0(y34Var3, "title", kv8Var.b);
                                    s22.b0(y34Var3, "artists", kv8Var.c);
                                    String str = kv8Var.d;
                                    if (str != null) {
                                        s22.b0(y34Var3, "artistId", str);
                                    }
                                    String str2 = kv8Var.e;
                                    if (str2 != null) {
                                        s22.b0(y34Var3, "album", str2);
                                    }
                                    String str3 = kv8Var.f;
                                    if (str3 != null) {
                                        s22.b0(y34Var3, "albumId", str3);
                                    }
                                    Integer num = kv8Var.g;
                                    if (num != null) {
                                        s22.a0(y34Var3, "duration", Integer.valueOf(num.intValue()));
                                    }
                                    String str4 = kv8Var.h;
                                    if (str4 != null) {
                                        s22.b0(y34Var3, "thumbnail", str4);
                                    }
                                    x24Var.a.add(y34Var3.a());
                                }
                                break;
                            case 1:
                                x24Var.getClass();
                                for (tu8 tu8Var : jv8Var2.b) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    c44 c44VarB = i34.b(tu8Var.a);
                                    c44VarB.getClass();
                                    c44 c44VarA = i34.a(Long.valueOf(tu8Var.b));
                                    c44VarA.getClass();
                                    x24Var.a.add(new x34(linkedHashMap));
                                }
                                break;
                            case 2:
                                x24Var.getClass();
                                for (zu8 zu8Var : jv8Var2.c) {
                                    y34 y34Var4 = new y34();
                                    s22.b0(y34Var4, "syncId", zu8Var.a);
                                    s22.b0(y34Var4, "name", zu8Var.b);
                                    Long l = zu8Var.c;
                                    if (l != null) {
                                        s22.a0(y34Var4, "createdAt", Long.valueOf(l.longValue()));
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList arrayList4 = zu8Var.d;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj4 = arrayList4.get(i2);
                                        i2++;
                                        c44 c44VarB2 = i34.b((String) obj4);
                                        c44VarB2.getClass();
                                        arrayList3.add(c44VarB2);
                                    }
                                    y34Var4.b(new w24(arrayList3), "songIds");
                                    String str5 = zu8Var.e;
                                    if (str5 != null) {
                                        s22.b0(y34Var4, "browseId", str5);
                                    }
                                    x24Var.a.add(y34Var4.a());
                                }
                                break;
                            case 3:
                                x24Var.getClass();
                                for (cv8 cv8Var : jv8Var2.d) {
                                    y34 y34Var5 = new y34();
                                    String str6 = cv8Var.a;
                                    s22.b0(y34Var5, "kind", str6);
                                    s22.b0(y34Var5, "id", cv8Var.b);
                                    String str7 = cv8Var.c;
                                    if (str7 != null) {
                                        s22.b0(y34Var5, "title", str7);
                                    }
                                    String str8 = cv8Var.d;
                                    if (str8 != null) {
                                        s22.b0(y34Var5, str6.equals("playlist") ? "author" : "artists", str8);
                                    }
                                    String str9 = cv8Var.e;
                                    if (str9 != null) {
                                        s22.b0(y34Var5, "thumbnail", str9);
                                    }
                                    String str10 = cv8Var.f;
                                    if (str10 != null) {
                                        s22.b0(y34Var5, str6.equals("album") ? "playlistId" : "browseId", str10);
                                    }
                                    Integer num2 = cv8Var.g;
                                    if (num2 != null) {
                                        s22.a0(y34Var5, "year", Integer.valueOf(num2.intValue()));
                                    }
                                    x24Var.a.add(y34Var5.a());
                                }
                                break;
                            default:
                                x24Var.getClass();
                                for (yu8 yu8Var : jv8Var2.e) {
                                    y34 y34Var6 = new y34();
                                    s22.b0(y34Var6, "id", yu8Var.a);
                                    s22.a0(y34Var6, "time", Long.valueOf(yu8Var.b));
                                    s22.a0(y34Var6, "ms", Long.valueOf(yu8Var.c));
                                    x24Var.a.add(y34Var6.a());
                                }
                                break;
                        }
                        return dj9Var2;
                    }
                });
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = jv8Var.f.iterator();
                while (it3.hasNext()) {
                    c44 c44VarB = i34.b((String) it3.next());
                    c44VarB.getClass();
                    arrayList3.add(c44VarB);
                }
                y34Var2.b(new w24(arrayList3), "searches");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : jv8Var.g.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    str.getClass();
                    c44 c44VarB2 = i34.b(str2);
                    c44VarB2.getClass();
                }
                y34Var2.b(new x34(linkedHashMap), "aliases");
                y34Var.b(y34Var2.a(), "snapshot");
                vv8Var.b(y34Var.a().toString());
                break;
            case 9:
                wh5 wh5Var = (wh5) obj;
                p34 p34Var2 = av8.a;
                wh5Var.getClass();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                c44 c44VarB3 = i34.b("done");
                c44VarB3.getClass();
                gs7 gs7Var = new gs7((Object) wh5Var, (byte) 13);
                y34 y34Var3 = new y34();
                gs7Var.b(y34Var3);
                ((vv8) obj2).b(new x34(linkedHashMap2).toString());
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                o09 o09Var = (o09) obj2;
                f09 f09Var = (f09) obj;
                gs7 gs7Var2 = new gs7((Object) f09Var, (byte) 15);
                ek1 ek1Var2 = null;
                ll llVar = new ll(o09Var, f09Var, ek1Var2, (byte) 16);
                if (!o09Var.a()) {
                    o09Var.d(true);
                    rr5.Y(o09Var.b, null, null, new qo8(llVar, o09Var, gs7Var2, ek1Var2, (byte) 4), 3);
                    break;
                }
                break;
            case DictionaryEntry.READING /* 11 */:
                l0 l0Var = ((wp7) obj2).e;
                u6 u6Var = u6.a;
                u6.c((bq) obj, new qg8((Object) l0Var, (byte) 5), false);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Context context = (Context) obj2;
                String str3 = ((s09) obj).b;
                ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
                if (clipboardManager != null) {
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText(context.getString(R.string.temu_title), str3));
                    } catch (Throwable unused2) {
                    }
                    if (Build.VERSION.SDK_INT < 33) {
                        e86 e86Var = jb9.a;
                        wl1.x(context, R.string.temu_invite_copied, null);
                        break;
                    }
                }
                break;
            case 13:
                ((zq5) obj).setValue(((h19) obj2).a);
                break;
            case 14:
                Context context2 = (Context) obj2;
                TextClassification textClassification = (TextClassification) obj;
                String text = textClassification.getText();
                yr8.i(PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                break;
            case 15:
                rr5.Y((im1) obj2, null, lm1.h0, new qg5((h13) obj, ek1Var, (byte) 6), 1);
                break;
            case 16:
                b69 b69Var = (b69) obj2;
                long j3 = ((us3) ((zq5) obj).getValue()).a;
                dy5 dy5VarG = b69Var.g();
                if (dy5VarG != null) {
                    long j4 = dy5VarG.a;
                    cp cpVarK = b69Var.k();
                    if (cpVarK == null || cpVarK.Y.length() == 0) {
                        jFloatToRawIntBits = 9205357640488583168L;
                    } else {
                        m83 m83Var = (m83) b69Var.q.getValue();
                        int i2 = m83Var == null ? -1 : d69.a[m83Var.ordinal()];
                        if (i2 != -1) {
                            if (i2 == 1 || i2 == 2) {
                                long j5 = b69Var.l().b;
                                int i3 = q79.c;
                                j = j5 >> 32;
                            } else if (i2 != 3) {
                                k91.d();
                                break;
                            } else {
                                long j6 = b69Var.l().b;
                                int i4 = q79.c;
                                j = j6 & 4294967295L;
                            }
                            int i5 = (int) j;
                            rc4 rc4Var2 = b69Var.d;
                            if (rc4Var2 != null && (d79VarD = rc4Var2.d()) != null && (rc4Var = b69Var.d) != null && (cpVar = (cp) rc4Var.a.b) != null) {
                                int iB = v62.B(b69Var.b.n(i5), 0, cpVar.Y.length());
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (d79VarD.d(j4) >> 32));
                                c79 c79Var = d79VarD.a;
                                oo5 oo5Var = c79Var.b;
                                int iD = oo5Var.d(iB);
                                float fG = c79Var.g(iD);
                                float fH = c79Var.h(iD);
                                float fA = v62.A(fIntBitsToFloat, Math.min(fG, fH), Math.max(fG, fH));
                                if (us3.a(j3, 0L) || Math.abs(fIntBitsToFloat - fA) <= ((int) (j3 >> 32)) / 2) {
                                    float f = oo5Var.f(iD);
                                    jFloatToRawIntBits = (Float.floatToRawIntBits(fA) << 32) | (Float.floatToRawIntBits(((oo5Var.b(iD) - f) / 2.0f) + f) & 4294967295L);
                                }
                            }
                        }
                    }
                }
                break;
            case 17:
                fl9 fl9Var = (fl9) obj;
                nj4 nj4Var = (nj4) ((bp) obj2).a;
                if (nj4Var instanceof mj4) {
                    tc tcVar2 = ((mj4) nj4Var).c;
                    if (tcVar2 != null) {
                        tcVar2.k(nj4Var);
                        break;
                    } else {
                        try {
                            String str4 = ((mj4) nj4Var).a;
                            bm bmVar = (bm) fl9Var;
                            bmVar.getClass();
                            try {
                                bmVar.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str4)));
                                break;
                            } catch (ActivityNotFoundException e) {
                                throw new IllegalArgumentException(u06.n("Can't open ", str4, "."), e);
                            }
                        } catch (IllegalArgumentException unused3) {
                            break;
                        }
                    }
                } else if ((nj4Var instanceof lj4) && (tcVar = ((lj4) nj4Var).c) != null) {
                    tcVar.k(nj4Var);
                    break;
                }
                break;
            case 18:
                ((aj0) obj2).c1(cz4.l, (zz7) obj);
                break;
            case 19:
                ((aj0) obj2).c1(cz4.m, ((aq) obj).X);
                break;
            case 20:
                ((h13) obj2).b((j89) obj);
                break;
            case 21:
                yp0 yp0Var = (yp0) obj;
                Executor executor = ((rp0) ((jd1) obj2).Z).a;
                if (executor == null) {
                    ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1, new rl(-3, ul.b(ul.b, "CXCP-Camera-E")));
                    executorServiceNewFixedThreadPool.getClass();
                    yp0Var.a(wp0.Z, new xx8(executorServiceNewFixedThreadPool, b5));
                    break;
                }
                break;
            case 22:
                ca9 ca9Var = (ca9) obj;
                ((h13) obj2).b(Integer.valueOf(ca9Var.e() + (ca9Var.l() * 60)));
                break;
            default:
                String str5 = (String) obj;
                str5.getClass();
                ((ln9) obj2).b.setValue(str5);
                break;
        }
        return dj9Var;
        return dj9Var;
        return dj9Var;
    }

    public /* synthetic */ w78(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj2;
        this.Z = obj3;
    }
}
