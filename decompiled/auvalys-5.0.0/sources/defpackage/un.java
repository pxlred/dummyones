package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class un extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public Object o0;
    public /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(ye2 ye2Var, yk3 yk3Var, Object obj, j26 j26Var, u02 u02Var, lg5 lg5Var, r77 r77Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 4;
        this.k0 = ye2Var;
        this.l0 = yk3Var;
        this.p0 = obj;
        this.m0 = j26Var;
        this.n0 = u02Var;
        this.o0 = lg5Var;
        this.q0 = r77Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((un) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.q0;
        switch (b) {
            case 0:
                un unVar = new un((File) this.m0, (File) this.n0, (v13) obj2, ek1Var);
                unVar.p0 = obj;
                return unVar;
            case 1:
                return new un((String) this.k0, (uv) this.l0, (b66) this.m0, (bj1) this.n0, (List) this.o0, (kj4) this.p0, (Context) obj2, ek1Var, (byte) 1);
            case 2:
                un unVar2 = new un(this.k0, this.l0, this.m0, this.n0, this.o0, obj2, ek1Var, (byte) 2);
                unVar2.p0 = obj;
                return unVar2;
            case 3:
                return new un((ye2) this.k0, (ad7) this.l0, (ad7) this.m0, (yk3) this.n0, this.p0, (ad7) this.o0, (u02) obj2, ek1Var);
            case 4:
                return new un((ye2) this.k0, (yk3) this.l0, this.p0, (j26) this.m0, (u02) this.n0, (lg5) this.o0, (r77) obj2, ek1Var);
            case 5:
                un unVar3 = new un(this.k0, this.l0, this.m0, this.n0, this.o0, obj2, ek1Var, (byte) 5);
                unVar3.p0 = obj;
                return unVar3;
            case 6:
                un unVar4 = new un((ArrayList) this.n0, (lu1) this.o0, (yc8) obj2, ek1Var);
                unVar4.p0 = obj;
                return unVar4;
            case 7:
                un unVar5 = new un(this.k0, this.l0, this.m0, this.n0, this.o0, obj2, ek1Var, (byte) 7);
                unVar5.p0 = obj;
                return unVar5;
            case 8:
                return new un((xb8) this.k0, (bq) this.l0, (zq5) this.m0, (zq5) this.n0, (Context) this.o0, (zq5) this.p0, (zq5) obj2, ek1Var, (byte) 8);
            case 9:
                return new un((bq) this.k0, (pm6) this.l0, (List) this.m0, (zq5) this.n0, (f13) this.o0, (Context) this.p0, (zq5) obj2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                un unVar6 = new un(this.k0, this.l0, this.m0, this.n0, this.o0, obj2, ek1Var, (byte) 10);
                unVar6.p0 = obj;
                return unVar6;
            default:
                un unVar7 = new un((Context) this.o0, (fu8) obj2, ek1Var);
                unVar7.p0 = obj;
                return unVar7;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x024f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x01da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ca A[LOOP:3: B:80:0x01c8->B:81:0x01ca, LOOP_END] */
    /* JADX WARN: Type inference failed for: r14v1, types: [tg7] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:227:0x04fc -> B:228:0x04fe). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        File file;
        FileOutputStream fileOutputStream;
        boolean z;
        File file2;
        FileOutputStream fileOutputStream2;
        Throwable th;
        List list;
        Object objA;
        Object objX0;
        Object objC;
        boolean z2;
        s77 s77VarC;
        Object tg7Var;
        Object objS;
        Collection arrayList;
        Iterator it;
        Object tg7Var2;
        Long l;
        String strN;
        String str;
        cz czVar;
        Long l2;
        Object tg7Var3;
        Object objV;
        Object objG;
        Object objD;
        ?? tg7Var4;
        ArrayList arrayList2;
        AtomicReference atomicReference;
        yi8 yi8VarY;
        List list2;
        Object objG2;
        CancellationException cancellationException;
        int size;
        int i;
        switch (this.i0) {
            case 0:
                boolean z3 = false;
                Object tg7Var5 = jm1.X;
                boolean z4 = this.j0;
                try {
                } catch (Throwable th2) {
                    tg7Var5 = new tg7(th2);
                }
                if (!z4) {
                    x32.R(obj);
                    file = (File) this.m0;
                    File file3 = (File) this.n0;
                    v13 v13Var = (v13) this.q0;
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        this.p0 = null;
                        this.k0 = file;
                        this.l0 = file3;
                        this.o0 = fileOutputStream;
                        z = true;
                        this.j0 = true;
                        if (v13Var.l(fileOutputStream, this) != tg7Var5) {
                            file2 = file3;
                            fileOutputStream2 = fileOutputStream;
                            s38.w0(fileOutputStream2, null);
                            if (file.length() > 0) {
                                z3 = z;
                            }
                            tg7Var5 = Boolean.valueOf(z3);
                        }
                        return tg7Var5;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fileOutputStream2 = (FileOutputStream) this.o0;
                file2 = (File) this.l0;
                file = (File) this.k0;
                try {
                    x32.R(obj);
                    z = true;
                    s38.w0(fileOutputStream2, null);
                    if (file.length() > 0 && file.renameTo(file2)) {
                        z3 = z;
                    }
                    tg7Var5 = Boolean.valueOf(z3);
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = fileOutputStream2;
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        s38.w0(fileOutputStream, th);
                        throw th5;
                    }
                }
                Throwable thA = ug7.a(tg7Var5);
                if (thA != null) {
                    if (thA instanceof CancellationException) {
                        throw thA;
                    }
                    tg7Var5 = Boolean.FALSE;
                }
                return tg7Var5;
            case 1:
                b66 b66Var = (b66) this.m0;
                List list3 = (List) this.o0;
                bj1 bj1Var = (bj1) this.n0;
                uv uvVar = (uv) this.l0;
                jm1 jm1Var = jm1.X;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    String str2 = (String) this.k0;
                    if (str2 == null) {
                        list = null;
                        if (list == null && !list.isEmpty()) {
                            b66.b(b66Var, bj1Var.a(list), 0, 6);
                        } else if (list3.isEmpty()) {
                            b66.b(b66Var, bj1Var.a(list3), 0, 6);
                        } else {
                            kj4 kj4Var = (kj4) this.p0;
                            Context context = (Context) this.q0;
                            if (kj4Var != null) {
                                uvVar.d(context, kj4Var, b66Var, false);
                            } else {
                                x32.P(context, R.string.pages_nothing_to_play, new Object[0]);
                            }
                        }
                        return dj9.a;
                    }
                    this.j0 = true;
                    objA = uvVar.a(str2, this);
                    if (objA == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objA = obj;
                }
                list = (List) objA;
                if (list == null) {
                    if (list3.isEmpty()) {
                    }
                }
                return dj9.a;
            case 2:
                f13 f13Var = (f13) this.m0;
                Context context2 = (Context) this.l0;
                dj9 dj9Var = dj9.a;
                im1 im1Var = (im1) this.p0;
                jm1 jm1Var2 = jm1.X;
                boolean z6 = this.j0;
                ek1 ek1Var = null;
                if (!z6) {
                    x32.R(obj);
                    rr5.Y(im1Var, null, null, new o60((um) this.n0, ek1Var, (byte) 0), 3);
                    t14 t14VarZ = y12.Z(im1Var.H());
                    ew5 ew5Var = ew5.Y;
                    m0 m0Var = new m0(this.o0, this.q0, (Object) t14VarZ, ek1Var, (byte) 10);
                    this.p0 = null;
                    this.j0 = true;
                    objX0 = rr5.x0(ew5Var, m0Var, this);
                    if (objX0 == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX0 = obj;
                }
                a70 a70Var = (a70) objX0;
                if (a70Var != null) {
                    if (a70Var instanceof x60) {
                        ((zq5) this.k0).setValue(new d70(((x60) a70Var).a));
                    } else if (a70Var.equals(z60.a)) {
                        e86 e86Var = jb9.a;
                        String string = context2.getString(R.string.profile_photo_unreadable);
                        string.getClass();
                        jb9.b(string, null);
                        f13Var.a();
                    } else {
                        if (!a70Var.equals(y60.a)) {
                            k91.d();
                            return null;
                        }
                        e86 e86Var2 = jb9.a;
                        String string2 = context2.getString(R.string.profile_photo_too_large);
                        string2.getClass();
                        jb9.b(string2, null);
                        f13Var.a();
                    }
                }
                return dj9Var;
            case 3:
                jm1 jm1Var3 = jm1.X;
                boolean z7 = this.j0;
                if (z7) {
                    if (z7) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ye2 ye2Var = (ye2) this.k0;
                ee8 ee8Var = (ee8) ((ad7) this.l0).X;
                zd1 zd1Var = (zd1) ((ad7) this.m0).X;
                yk3 yk3Var = (yk3) this.n0;
                Object obj2 = this.p0;
                j26 j26Var = (j26) ((ad7) this.o0).X;
                u02 u02Var = (u02) this.q0;
                this.j0 = true;
                Object objB = ye2Var.b(ee8Var, zd1Var, yk3Var, obj2, j26Var, u02Var, this);
                return objB == jm1Var3 ? jm1Var3 : objB;
            case 4:
                jm1 jm1Var4 = jm1.X;
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    ye2 ye2Var2 = (ye2) this.k0;
                    yk3 yk3Var2 = (yk3) this.l0;
                    Object obj3 = this.p0;
                    j26 j26Var2 = (j26) this.m0;
                    u02 u02Var2 = (u02) this.n0;
                    this.j0 = true;
                    objC = ye2Var2.c(yk3Var2, obj3, j26Var2, u02Var2, this);
                    if (objC == jm1Var4) {
                        return jm1Var4;
                    }
                } else {
                    if (!z8) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objC = obj;
                }
                te2 te2Var = (te2) objC;
                fl flVar = ((ye2) this.k0).b;
                synchronized (flVar) {
                    try {
                        p77 p77Var = (p77) ((WeakReference) flVar.Y).get();
                        if (p77Var == null) {
                            flVar.h();
                        } else if (((Context) flVar.i0) == null) {
                            Context context3 = p77Var.a.a;
                            flVar.i0 = context3;
                            context3.registerComponentCallbacks((el) flVar.h0);
                        }
                    } finally {
                    }
                }
                cj4 cj4Var = ((ye2) this.k0).d;
                lg5 lg5Var = (lg5) this.o0;
                yk3 yk3Var3 = (yk3) this.l0;
                if (lg5Var == null || !yk3Var3.i.Y || !te2Var.a.d() || (s77VarC = ((p77) cj4Var.X).c()) == null) {
                    z2 = false;
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("coil#is_sampled", Boolean.valueOf(te2Var.b));
                    String str3 = te2Var.d;
                    if (str3 != null) {
                        linkedHashMap.put("coil#disk_cache_key", str3);
                    }
                    ti3 ti3Var = te2Var.a;
                    Map mapR = s55.R(linkedHashMap);
                    synchronized (s77VarC.c) {
                        long jC = ti3Var.c();
                        if (jC < 0) {
                            throw new IllegalStateException(("Image size must be non-negative: " + jC).toString());
                        }
                        s77VarC.a.b(lg5Var, ti3Var, mapR, jC);
                    }
                    z2 = true;
                }
                ti3 ti3Var2 = te2Var.a;
                yk3 yk3Var4 = (yk3) this.l0;
                zr1 zr1Var = te2Var.c;
                lg5 lg5Var2 = (lg5) this.o0;
                if (!z2) {
                    lg5Var2 = null;
                }
                String str4 = te2Var.d;
                boolean z9 = te2Var.b;
                r77 r77Var = (r77) this.q0;
                return new lr8(ti3Var2, yk3Var4, zr1Var, lg5Var2, str4, z9, r77Var != null && r77Var.Y);
            case 5:
                jm1 jm1Var5 = jm1.X;
                boolean z10 = this.j0;
                try {
                    if (!z10) {
                        x32.R(obj);
                        bq bqVar = (bq) this.n0;
                        String str5 = (String) this.o0;
                        zq5 zq5Var = (zq5) this.q0;
                        this.p0 = null;
                        this.j0 = true;
                        objS = kz7.s(bqVar, str5, zq5Var, this);
                        if (objS == jm1Var5) {
                            return jm1Var5;
                        }
                    } else {
                        if (!z10) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objS = obj;
                    }
                    tg7Var = (List) objS;
                } catch (Throwable th6) {
                    tg7Var = new tg7(th6);
                }
                if (ug7.a(tg7Var) != null) {
                    tg7Var = ge2.X;
                }
                List list4 = (List) tg7Var;
                if (list4.isEmpty()) {
                    Handler handler = io5.a;
                    io5.a((Context) this.k0, R.string.menus_msg_no_songs, new Object[0], false);
                } else {
                    ((h13) this.l0).b(new hh5((String) this.m0, list4, true));
                }
                return dj9.a;
            case 6:
                im1 im1Var2 = (im1) this.p0;
                jm1 jm1Var6 = jm1.X;
                boolean z11 = this.j0;
                ek1 ek1Var2 = null;
                if (!z11) {
                    x32.R(obj);
                    ArrayList arrayList3 = (ArrayList) this.n0;
                    lu1 lu1Var = (lu1) this.o0;
                    yc8 yc8Var = (yc8) this.q0;
                    ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
                    int size2 = arrayList3.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        arrayList4.add(rr5.v(im1Var2, null, new l15(lu1Var, (fe8) arrayList3.get(i2), yc8Var, ek1Var2, (byte) 1), 3));
                    }
                    arrayList = new ArrayList(j81.r0(arrayList4, 10));
                    it = arrayList4.iterator();
                    if (it.hasNext()) {
                    }
                } else {
                    if (!z11) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    arrayList = (Collection) this.m0;
                    Iterator it2 = (Iterator) this.l0;
                    Collection collection = (Collection) this.k0;
                    x32.R(obj);
                    Iterator it3 = it2;
                    Collection collection2 = collection;
                    Object objH0 = obj;
                    arrayList.add((List) objH0);
                    arrayList = collection2;
                    it = it3;
                    if (it.hasNext()) {
                        pz1 pz1Var = (pz1) it.next();
                        this.p0 = null;
                        Collection collection3 = arrayList;
                        this.k0 = collection3;
                        this.l0 = it;
                        this.m0 = collection3;
                        this.j0 = true;
                        objH0 = pz1Var.h0(this);
                        if (objH0 == jm1Var6) {
                            return jm1Var6;
                        }
                        it3 = it;
                        collection2 = arrayList;
                        arrayList.add((List) objH0);
                        arrayList = collection2;
                        it = it3;
                        if (it.hasNext()) {
                            return (List) arrayList;
                        }
                    }
                }
            case 7:
                xb8 xb8Var = (xb8) this.k0;
                im1 im1Var3 = (im1) this.p0;
                jm1 jm1Var7 = jm1.X;
                boolean z12 = this.j0;
                try {
                    if (!z12) {
                        x32.R(obj);
                        jv4 jv4VarS = ((bq) this.l0).a().s();
                        String str6 = xb8Var.a;
                        this.p0 = im1Var3;
                        this.j0 = true;
                        objV = sd0.V(this, new k52(str6, (byte) 27), jv4VarS.a, true, false);
                        if (objV == jm1Var7) {
                            return jm1Var7;
                        }
                    } else {
                        if (!z12) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objV = obj;
                    }
                    tg7Var2 = (kv4) objV;
                } catch (Throwable th7) {
                    tg7Var2 = new tg7(th7);
                }
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                kv4 kv4Var = (kv4) tg7Var2;
                zq5 zq5Var2 = (zq5) this.m0;
                if (kv4Var != null) {
                    l = new Long(kv4Var.i);
                    if (l.longValue() <= 0) {
                        l = null;
                    }
                }
                zq5Var2.setValue(l);
                zq5 zq5Var3 = (zq5) this.n0;
                if (kv4Var != null) {
                    strN = wl1.n(kv4Var.d, kv4Var.e);
                    if (rp8.e0(strN)) {
                        strN = null;
                    }
                }
                zq5Var3.setValue(strN);
                if (kv4Var == null || (str = kv4Var.c) == null) {
                    str = xb8Var.p;
                }
                zq5 zq5Var4 = (zq5) this.q0;
                if (str != null) {
                    Context context4 = (Context) this.o0;
                    if (kv4Var != null) {
                        try {
                            l2 = new Long(kv4Var.i);
                        } catch (Throwable th8) {
                            tg7Var3 = new tg7(th8);
                        }
                    } else {
                        l2 = null;
                    }
                    tg7Var3 = sg0.i0(context4, str, l2, kv4Var != null ? new Integer(kv4Var.h) : xb8Var.g);
                    czVar = (cz) (tg7Var3 instanceof tg7 ? null : tg7Var3);
                } else {
                    czVar = null;
                }
                zq5Var4.setValue(czVar);
                return dj9.a;
            case 8:
                jm1 jm1Var8 = jm1.X;
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    un unVar = new un(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, (ek1) null, (byte) 7);
                    this.j0 = true;
                    if (rr5.x0(mw1Var, unVar, this) == jm1Var8) {
                        return jm1Var8;
                    }
                } else {
                    if (!z13) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ((zq5) this.q0).setValue(Boolean.TRUE);
                return dj9.a;
            case 9:
                List list5 = (List) this.m0;
                pm6 pm6Var = (pm6) this.l0;
                jm1 jm1Var9 = jm1.X;
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    il6 il6Var = il6.a;
                    bq bqVar2 = (bq) this.k0;
                    String str7 = ((mm6) pm6Var).a;
                    ArrayList arrayList5 = new ArrayList(j81.r0(list5, 10));
                    Iterator it4 = list5.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(((xb8) it4.next()).a);
                    }
                    this.j0 = true;
                    objG = il6Var.g(bqVar2, str7, arrayList5, this);
                    if (objG == jm1Var9) {
                        return jm1Var9;
                    }
                } else {
                    if (!z14) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objG = obj;
                }
                Set set = (Set) objG;
                ((zq5) this.n0).setValue(Boolean.FALSE);
                if (set.isEmpty()) {
                    v62.b((bq) this.k0, (f13) this.o0, (Context) this.p0, ((mm6) pm6Var).a, list5, false);
                } else {
                    ((zq5) this.q0).setValue(new g76(((mm6) pm6Var).a, set));
                }
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                im1 im1Var4 = (im1) this.p0;
                jm1 jm1Var10 = jm1.X;
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    ig8 ig8Var = k.e;
                    if (ig8Var == null) {
                        qi0.p("Spotify not started");
                        return null;
                    }
                    String str8 = (String) this.k0;
                    this.p0 = im1Var4;
                    this.j0 = true;
                    objD = ig8Var.d(str8, this);
                    if (objD == jm1Var10) {
                        return jm1Var10;
                    }
                    if (((Boolean) objD).booleanValue()) {
                    }
                    return dj9.a;
                }
                if (!z15) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objD = obj;
                if (((Boolean) objD).booleanValue()) {
                    Toast.makeText((Context) this.m0, R.string.spotify_signin_store_failed, 1).show();
                    zq5 zq5Var5 = (zq5) this.o0;
                    List list6 = ih8.a;
                    Boolean bool = Boolean.FALSE;
                    zq5Var5.setValue(bool);
                    ((zq5) this.q0).setValue(bool);
                    WebView webView = (WebView) ((zq5) this.n0).getValue();
                    if (webView != null) {
                        webView.setVisibility(0);
                    }
                } else {
                    try {
                        CookieManager.getInstance().flush();
                    } catch (Throwable unused) {
                    }
                    ((wp7) this.l0).f.a();
                }
                return dj9.a;
            default:
                im1 im1Var5 = (im1) this.p0;
                jm1 jm1Var11 = jm1.X;
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    ed1 ed1Var = new ed1();
                    AtomicReference atomicReference2 = new AtomicReference(null);
                    List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                    List listY = r55.Y(null);
                    Context context5 = (Context) this.o0;
                    Iterable iterable = ge2.X;
                    ConnectivityManager connectivityManager = (ConnectivityManager) context5.getSystemService(ConnectivityManager.class);
                    if (connectivityManager != null) {
                        try {
                            Network[] allNetworks = connectivityManager.getAllNetworks();
                            allNetworks.getClass();
                            tg7Var4 = new ArrayList();
                            for (Network network : allNetworks) {
                                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                                if (networkCapabilities != null && !networkCapabilities.hasTransport(4) && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3))) {
                                    tg7Var4.add(network);
                                }
                            }
                        } catch (Throwable th9) {
                            tg7Var4 = new tg7(th9);
                        }
                        if (!(tg7Var4 instanceof tg7)) {
                            iterable = tg7Var4;
                        }
                        iterable = (List) iterable;
                    }
                    ArrayList arrayListB1 = i81.b1(listY, iterable);
                    List list7 = qu8.a;
                    ArrayList arrayListB = qu8.b(((fu8) this.q0).a);
                    if (arrayListB.isEmpty()) {
                        throw new zg1();
                    }
                    fu8 fu8Var = (fu8) this.q0;
                    arrayList2 = new ArrayList();
                    int size3 = arrayListB.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj4 = arrayListB.get(i3);
                        i3++;
                        String str9 = (String) obj4;
                        ArrayList arrayList6 = new ArrayList(j81.r0(arrayListB1, 10));
                        int size4 = arrayListB1.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            int i5 = i4 + 1;
                            Network network2 = (Network) arrayListB1.get(i4);
                            px1 px1Var2 = w32.a;
                            AtomicReference atomicReference3 = atomicReference2;
                            arrayList6.add(rr5.Y(im1Var5, mw1.Z, null, new p5(listSynchronizedList, network2, str9, fu8Var, atomicReference3, ed1Var, null), 2));
                            arrayListB1 = arrayListB1;
                            atomicReference2 = atomicReference3;
                            arrayListB = arrayListB;
                            size4 = size4;
                            ed1Var = ed1Var;
                            i4 = i5;
                        }
                        n81.v0(arrayList2, arrayList6);
                        atomicReference2 = atomicReference2;
                    }
                    atomicReference = atomicReference2;
                    ed1 ed1Var2 = ed1Var;
                    yi8VarY = rr5.Y(im1Var5, null, null, new ub7((Object) arrayList2, (Object) ed1Var2, (ek1) null, (byte) 22), 3);
                    try {
                        this.p0 = im1Var5;
                        this.k0 = atomicReference;
                        this.l0 = listSynchronizedList;
                        this.m0 = arrayList2;
                        this.n0 = yi8VarY;
                        this.j0 = true;
                        objG2 = ed1Var2.g(this);
                        if (objG2 == jm1Var11) {
                            return jm1Var11;
                        }
                        list2 = listSynchronizedList;
                    } catch (Throwable th10) {
                        th = th10;
                        list2 = listSynchronizedList;
                        cancellationException = null;
                        yi8VarY.j(cancellationException);
                        size = arrayList2.size();
                        i = 0;
                        while (i < size) {
                        }
                        list2.getClass();
                        synchronized (list2) {
                        }
                    }
                } else {
                    if (!z16) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yi8VarY = (yi8) this.n0;
                    arrayList2 = (ArrayList) this.m0;
                    list2 = (List) this.l0;
                    AtomicReference atomicReference4 = (AtomicReference) this.k0;
                    try {
                        x32.R(obj);
                        atomicReference = atomicReference4;
                        objG2 = obj;
                    } catch (Throwable th11) {
                        th = th11;
                        cancellationException = null;
                        yi8VarY.j(cancellationException);
                        size = arrayList2.size();
                        i = 0;
                        while (i < size) {
                            Object obj5 = arrayList2.get(i);
                            i++;
                            ((t14) obj5).j(cancellationException);
                        }
                        list2.getClass();
                        synchronized (list2) {
                            try {
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj6 : list2) {
                                    if (((Socket) obj6) != null) {
                                        arrayList7.add(obj6);
                                    }
                                }
                                int size5 = arrayList7.size();
                                int i6 = 0;
                                while (i6 < size5) {
                                    Object obj7 = arrayList7.get(i6);
                                    i6++;
                                    try {
                                        ((Socket) obj7).close();
                                    } catch (Throwable unused2) {
                                    }
                                }
                            } finally {
                            }
                        }
                        throw th;
                    }
                }
                try {
                    Socket socket = (Socket) objG2;
                    yi8VarY.j(null);
                    int size6 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size6) {
                        Object obj8 = arrayList2.get(i7);
                        i7++;
                        ((t14) obj8).j(null);
                    }
                    Socket socket2 = (Socket) atomicReference.get();
                    list2.getClass();
                    synchronized (list2) {
                        try {
                            ArrayList arrayList8 = new ArrayList();
                            for (Object obj9 : list2) {
                                if (((Socket) obj9) != socket2) {
                                    arrayList8.add(obj9);
                                }
                            }
                            int size7 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size7) {
                                Object obj10 = arrayList8.get(i8);
                                i8++;
                                try {
                                    ((Socket) obj10).close();
                                } catch (Throwable unused3) {
                                }
                            }
                        } catch (Throwable th12) {
                            throw th12;
                        }
                    }
                    return socket;
                } catch (Throwable th13) {
                    th = th13;
                    cancellationException = null;
                    yi8VarY.j(cancellationException);
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                    }
                    list2.getClass();
                    synchronized (list2) {
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(ye2 ye2Var, ad7 ad7Var, ad7 ad7Var2, yk3 yk3Var, Object obj, ad7 ad7Var3, u02 u02Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.k0 = ye2Var;
        this.l0 = ad7Var;
        this.m0 = ad7Var2;
        this.n0 = yk3Var;
        this.p0 = obj;
        this.o0 = ad7Var3;
        this.q0 = u02Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(Context context, fu8 fu8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 11;
        this.o0 = context;
        this.q0 = fu8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(File file, File file2, v13 v13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.m0 = file;
        this.n0 = file2;
        this.q0 = v13Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ un(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
        this.n0 = obj4;
        this.o0 = obj5;
        this.q0 = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ un(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
        this.n0 = obj4;
        this.o0 = obj5;
        this.p0 = obj6;
        this.q0 = obj7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(ArrayList arrayList, lu1 lu1Var, yc8 yc8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 6;
        this.n0 = arrayList;
        this.o0 = lu1Var;
        this.q0 = yc8Var;
    }
}
