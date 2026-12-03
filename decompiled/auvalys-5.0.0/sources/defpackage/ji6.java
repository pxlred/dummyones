package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.downloads.DownloadService;
import com.auvalys.music.playback.PlaybackService;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ji6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public Object l0;
    public final /* synthetic */ Object m0;
    public Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji6(bq bqVar, f13 f13Var, xb8 xb8Var, xb8 xb8Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 12;
        this.m0 = bqVar;
        this.k0 = f13Var;
        this.l0 = xb8Var;
        this.n0 = xb8Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((ji6) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((ji6) o((ek1) obj2, (cr7) obj)).q(dj9Var);
            case 16:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((ji6) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                ji6 ji6Var = new ji6(this.l0, obj2, this.n0, ek1Var, (byte) 0);
                ji6Var.k0 = obj;
                return ji6Var;
            case 1:
                return new ji6(this.l0, obj2, this.n0, ek1Var, (byte) 1);
            case 2:
                return new ji6((List) this.k0, (bq) obj2, (zq5) this.l0, ek1Var);
            case 3:
                return new ji6(obj2, this.n0, ek1Var, (byte) 3);
            case 4:
                return new ji6(this.l0, obj2, this.n0, ek1Var, (byte) 4);
            case 5:
                ji6 ji6Var2 = new ji6(this.l0, obj2, this.n0, ek1Var, (byte) 5);
                ji6Var2.k0 = obj;
                return ji6Var2;
            case 6:
                ji6 ji6Var3 = new ji6((xi8) this.l0, (Context) this.n0, (bq) obj2, ek1Var);
                ji6Var3.k0 = obj;
                return ji6Var3;
            case 7:
                ji6 ji6Var4 = new ji6(this.l0, obj2, this.n0, ek1Var, (byte) 7);
                ji6Var4.k0 = obj;
                return ji6Var4;
            case 8:
                ji6 ji6Var5 = new ji6(this.l0, obj2, this.n0, ek1Var, (byte) 8);
                ji6Var5.k0 = obj;
                return ji6Var5;
            case 9:
                return new ji6((pv7) this.k0, (ad7) this.l0, (ad7) obj2, (zc7) this.n0, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new ji6((qh8) this.k0, (Context) this.l0, (String) obj2, (ArrayList) this.n0, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                ji6 ji6Var6 = new ji6(obj2, this.n0, ek1Var, (byte) 11);
                ji6Var6.k0 = obj;
                return ji6Var6;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new ji6((bq) obj2, (f13) this.k0, (xb8) this.l0, (xb8) this.n0, ek1Var);
            case 13:
                ji6 ji6Var7 = new ji6(this.l0, obj2, this.n0, ek1Var, (byte) 13);
                ji6Var7.k0 = obj;
                return ji6Var7;
            case 14:
                ji6 ji6Var8 = new ji6(this.l0, obj2, this.n0, ek1Var, (byte) 14);
                ji6Var8.k0 = obj;
                return ji6Var8;
            case 15:
                ji6 ji6Var9 = new ji6(obj2, this.n0, ek1Var, (byte) 15);
                ji6Var9.k0 = obj;
                return ji6Var9;
            case 16:
                return new ji6((ad7) this.k0, (fc7) this.l0, (bi4) obj2, (t0a) this.n0, ek1Var, (byte) 16);
            default:
                return new ji6((aj0) this.k0, (bk4) this.l0, (wp7) obj2, (Context) this.n0, ek1Var, (byte) 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d9  */
    /* JADX WARN: Type inference failed for: r2v101, types: [bi4] */
    /* JADX WARN: Type inference failed for: r2v102, types: [bi4] */
    /* JADX WARN: Type inference failed for: r2v104, types: [ei4] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:320:0x07ff -> B:322:0x0803). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x014c -> B:63:0x014e). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Exception {
        Object obj2;
        boolean z;
        Object tg7Var;
        Object objC;
        Object objF;
        ej6 ej6Var;
        zq5 zq5Var;
        Object objX0;
        Iterator it;
        Object objF2;
        it6 it6Var;
        Object objX02;
        ek1 ek1Var;
        Object tg7Var2;
        Object obj3;
        Object objK;
        q79 q79Var;
        Object objX03;
        zo5 zo5Var;
        c79 c79Var;
        String str;
        Object objN;
        Object objX04;
        Object tg7Var3;
        Object objO1;
        Object objL;
        cr7 cr7Var;
        gd9 gd9Var;
        Object objE1;
        ?? r7 = 0;
        ?? r72 = 0;
        boolean z2 = true;
        ek1 ek1Var2 = null;
        switch (this.i0) {
            case 0:
                oc9 oc9Var = (oc9) this.l0;
                jm1 jm1Var = jm1.X;
                boolean z3 = this.j0;
                try {
                    if (!z3) {
                        x32.R(obj);
                        vb8 vb8VarA = ((bq) this.m0).a().A();
                        String str2 = oc9Var.a;
                        obj2 = null;
                        try {
                            this.k0 = null;
                            z = true;
                            try {
                                this.j0 = true;
                                objC = vb8VarA.c(str2, this);
                                if (objC == jm1Var) {
                                    return jm1Var;
                                }
                            } catch (Throwable th) {
                                th = th;
                                tg7Var = new tg7(th);
                                if (!(tg7Var instanceof tg7)) {
                                }
                                ((zq5) this.n0).setValue(new om6(oc9Var, ((xb8) obj2) == null ? z : false));
                                return dj9.a;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = true;
                            tg7Var = new tg7(th);
                            if (!(tg7Var instanceof tg7)) {
                            }
                            ((zq5) this.n0).setValue(new om6(oc9Var, ((xb8) obj2) == null ? z : false));
                            return dj9.a;
                        }
                    } else {
                        if (!z3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objC = obj;
                        obj2 = null;
                        z = true;
                    }
                    tg7Var = (xb8) objC;
                } catch (Throwable th3) {
                    th = th3;
                    obj2 = null;
                }
                if (!(tg7Var instanceof tg7)) {
                    obj2 = tg7Var;
                }
                ((zq5) this.n0).setValue(new om6(oc9Var, ((xb8) obj2) == null ? z : false));
                return dj9.a;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    ej6 ej6Var2 = (ej6) this.l0;
                    ej6Var2.q = null;
                    String str3 = (String) this.m0;
                    if (str3 != null) {
                        ym1 ym1Var = ym1.a;
                        Context context = (Context) this.n0;
                        this.k0 = ej6Var2;
                        this.j0 = true;
                        objF = ym1Var.f(context, str3, 512, this);
                        if (objF == jm1Var2) {
                            return jm1Var2;
                        }
                        ej6Var = ej6Var2;
                    }
                    return dj9.a;
                }
                if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ej6Var = (ej6) this.k0;
                x32.R(obj);
                objF = obj;
                ej6Var.q = (Bitmap) objF;
                return dj9.a;
            case 2:
                List list = (List) this.k0;
                jm1 jm1Var3 = jm1.X;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    if (!list.isEmpty()) {
                        zq5Var = (zq5) this.l0;
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        k04 k04Var = new k04((bq) this.m0, null, list);
                        this.n0 = zq5Var;
                        this.j0 = true;
                        objX0 = rr5.x0(mw1Var, k04Var, this);
                        if (objX0 == jm1Var3) {
                            return jm1Var3;
                        }
                    }
                    return dj9.a;
                }
                if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zq5 zq5Var2 = (zq5) this.n0;
                x32.R(obj);
                zq5Var = zq5Var2;
                objX0 = obj;
                zq5Var.setValue((Set) objX0);
                return dj9.a;
            case 3:
                it6 it6Var2 = (it6) this.n0;
                jm1 jm1Var4 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    it = ((ArrayList) this.m0).iterator();
                    if (it.hasNext()) {
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    String str4 = (String) this.l0;
                    it = (Iterator) this.k0;
                    x32.R(obj);
                    Object objX05 = obj;
                    Bitmap bitmap = (Bitmap) objX05;
                    if (bitmap != null) {
                        it6Var2.S.put(str4, bitmap);
                        it6Var2.T.put(str4, bitmap.extractAlpha());
                    }
                    if (it.hasNext()) {
                        str4 = (String) it.next();
                        px1 px1Var2 = w32.a;
                        mw1 mw1Var2 = mw1.Z;
                        ts6 ts6Var = new ts6(it6Var2, str4, null, r7 == true ? 1 : 0);
                        this.k0 = it;
                        this.l0 = str4;
                        this.j0 = true;
                        objX05 = rr5.x0(mw1Var2, ts6Var, this);
                        if (objX05 == jm1Var4) {
                            return jm1Var4;
                        }
                        Bitmap bitmap2 = (Bitmap) objX05;
                        if (bitmap2 != null) {
                        }
                        if (it.hasNext()) {
                            it6Var2.R();
                            return dj9.a;
                        }
                    }
                }
            case 4:
                jm1 jm1Var5 = jm1.X;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    it6 it6Var3 = (it6) this.l0;
                    File file = (File) this.m0;
                    String str5 = (String) this.n0;
                    this.k0 = it6Var3;
                    this.j0 = true;
                    objF2 = it6Var3.F(file, str5, this);
                    if (objF2 == jm1Var5) {
                        return jm1Var5;
                    }
                    it6Var = it6Var3;
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it6Var = (it6) this.k0;
                    x32.R(obj);
                    objF2 = obj;
                }
                it6Var.o((jp6) objF2);
                return dj9.a;
            case 5:
                jm1 jm1Var6 = jm1.X;
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    im1 im1Var = (im1) this.k0;
                    px1 px1Var3 = w32.a;
                    q83 q83Var = q55.a.j0;
                    f81 f81Var = new f81(this.l0, this.m0, (Object) im1Var, this.n0, (ek1) null, (byte) 15);
                    this.j0 = true;
                    if (rr5.x0(q83Var, f81Var, this) == jm1Var6) {
                        return jm1Var6;
                    }
                } else {
                    if (!z8) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 6:
                im1 im1Var2 = (im1) this.k0;
                jm1 jm1Var7 = jm1.X;
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    Context context2 = (Context) this.n0;
                    try {
                        context2.stopService(new Intent(context2, (Class<?>) PlaybackService.class));
                    } catch (Throwable unused) {
                    }
                    Context context3 = (Context) this.n0;
                    try {
                        context3.stopService(new Intent(context3, (Class<?>) DownloadService.class));
                    } catch (Throwable unused2) {
                    }
                    nb nbVar = new nb((Context) this.n0, (ek1) null, (byte) 7);
                    this.k0 = im1Var2;
                    this.j0 = true;
                    if (c0a.x(5000L, nbVar, this) == jm1Var7) {
                        return jm1Var7;
                    }
                } else {
                    if (!z9) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                File file2 = ((xi8) this.l0).c;
                if (file2 != null) {
                    Context context4 = (Context) this.n0;
                    bq bqVar = (bq) this.m0;
                    File databasePath = context4.getDatabasePath("auvalys.db");
                    File file3 = new File(wl1.n(databasePath.getPath(), ".restore"));
                    kp2.v0(file2, file3, 4);
                    s57.V(context4, "swapping");
                    try {
                        aj0 aj0Var = bqVar.a().g;
                        synchronized (aj0Var) {
                            if (((AtomicBoolean) aj0Var.Z).compareAndSet(false, true)) {
                                while (((AtomicInteger) aj0Var.Y).get() != 0) {
                                }
                                ((ir6) aj0Var.X).a();
                                ((AtomicBoolean) aj0Var.h0).compareAndSet(false, true);
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                    ArrayList arrayListA1 = i81.a1("-journal", i81.b1(r55.Y(""), q80.a));
                    try {
                        int size = arrayListA1.size();
                        int i = 0;
                        while (i < size) {
                            Object obj4 = arrayListA1.get(i);
                            i++;
                            String str6 = (String) obj4;
                            File file4 = new File(databasePath.getPath() + str6);
                            File file5 = new File(databasePath.getPath() + str6 + ".old");
                            file5.delete();
                            if (file4.exists() && !file4.renameTo(file5)) {
                                throw new IOException("cannot move " + file4.getName());
                            }
                        }
                        if (!file3.renameTo(databasePath)) {
                            throw new IOException("cannot move the restored database in place");
                        }
                        s57.V(context4, "swapped");
                        int size2 = arrayListA1.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj5 = arrayListA1.get(i2);
                            i2++;
                            new File(um2.j(databasePath.getPath(), (String) obj5, ".old")).delete();
                        }
                        new File(context4.getFilesDir(), "restore_state").delete();
                    } catch (Exception e) {
                        s57.I(context4);
                        throw e;
                    }
                }
                JSONObject jSONObject = ((xi8) this.l0).b;
                if (jSONObject != null) {
                    File file6 = new File(((Context) this.n0).getFilesDir(), "restore_settings.json");
                    String string = jSONObject.toString();
                    string.getClass();
                    kp2.B0(file6, string, cx0.a);
                }
                Context context5 = (Context) this.n0;
                try {
                    context5.getClass();
                    File[] fileArrListFiles = new File(context5.getFilesDir(), "queue").listFiles();
                    if (fileArrListFiles != null) {
                        for (File file7 : fileArrListFiles) {
                            file7.delete();
                        }
                    }
                    context5.getSharedPreferences("episode_positions", 0).edit().clear().apply();
                } catch (Throwable unused4) {
                }
                return Boolean.valueOf(kp2.w0(((xi8) this.l0).a));
            case 7:
                jm1 jm1Var8 = jm1.X;
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    xl1 xl1VarK0 = ((im1) this.k0).H().k0(t.U0);
                    xl1VarK0.getClass();
                    bm1 bm1Var = (bm1) xl1VarK0;
                    lj7 lj7Var = (lj7) this.l0;
                    zl1 zl1VarI = bi1.I(bm1Var, new jd9(bm1Var));
                    zl1 zl1VarF0 = zl1VarI.f0(new p89(zl1VarI, lj7Var.i));
                    dt0 dt0Var = (dt0) this.m0;
                    wk6 wk6Var = (wk6) this.n0;
                    this.k0 = dt0Var;
                    this.j0 = true;
                    objX02 = rr5.x0(zl1VarF0, wk6Var, this);
                    if (objX02 == jm1Var8) {
                        return jm1Var8;
                    }
                    ek1Var = dt0Var;
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ek1Var = (ek1) this.k0;
                    x32.R(obj);
                    objX02 = obj;
                }
                ek1Var.u(objX02);
                return dj9.a;
            case 8:
                String str7 = (String) this.n0;
                Context context6 = (Context) this.l0;
                jm1 jm1Var9 = jm1.X;
                boolean z11 = this.j0;
                try {
                    if (!z11) {
                        x32.R(obj);
                        bq bqVar2 = (bq) this.m0;
                        s57 s57Var = s57.q0;
                        this.k0 = null;
                        this.j0 = true;
                        objK = s57Var.K(context6, bqVar2, str7, this);
                        if (objK == jm1Var9) {
                            return jm1Var9;
                        }
                    } else {
                        if (!z11) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objK = obj;
                    }
                    tg7Var2 = (String) objK;
                } catch (Throwable th4) {
                    tg7Var2 = new tg7(th4);
                }
                Throwable thA = ug7.a(tg7Var2);
                if (thA == null) {
                    obj3 = tg7Var2;
                } else {
                    wl1.A("saving ", str7, " failed", "AuvalysSave", thA);
                    obj3 = null;
                }
                String str8 = (String) obj3;
                Handler handler = io5.a;
                if (str8 == null) {
                    io5.a(context6, R.string.downloads_save_failed, new Object[0], false);
                } else {
                    io5.a(context6, R.string.downloads_saved_to, new Object[]{str8}, true);
                }
                return dj9.a;
            case 9:
                dj9 dj9Var = dj9.a;
                ad7 ad7Var = (ad7) this.m0;
                ad7 ad7Var2 = (ad7) this.l0;
                zc7 zc7Var = (zc7) this.n0;
                pv7 pv7Var = (pv7) this.k0;
                hw7 hw7Var = pv7Var.X;
                jm1 jm1Var10 = jm1.X;
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    qe6 qe6Var = pv7Var.y0;
                    if (qe6Var == null) {
                        q79Var = null;
                        if (q79Var != null) {
                            long j = q79Var.a;
                            if (!q79.a(j, ad7Var.X) && (zo5Var = (zo5) hw7Var.c.e(zc7Var.X)) != null && zo5Var.e() == ad7Var2.X && (c79Var = (c79) zo5Var.c.a()) != null) {
                                int i3 = (int) (j >> 32);
                                fu7 fu7Var = new fu7(e32.x(i3, c79Var), i3, zc7Var.X);
                                int i4 = (int) (j & 4294967295L);
                                bg7 bg7VarX = e32.x(i4, c79Var);
                                long j2 = zc7Var.X;
                                nu7 nu7Var = new nu7(fu7Var, new fu7(bg7VarX, i4, j2), false);
                                eq5 eq5Var = xx4.a;
                                eq5 eq5Var2 = new eq5();
                                eq5Var2.i(j2, nu7Var);
                                hw7Var.k.setValue(eq5Var2);
                                pv7Var.h0.b(nu7Var);
                                pv7Var.v0 = null;
                            }
                        }
                        return dj9Var;
                    }
                    CharSequence charSequence = (CharSequence) ad7Var2.X;
                    long j3 = ((q79) ad7Var.X).a;
                    this.j0 = true;
                    ue6 ue6Var = (ue6) qe6Var;
                    objX03 = (charSequence.length() == 0 || q79.c(j3)) ? null : rr5.x0(ue6Var.a, new re((Object) ue6Var, (Object) new te6(j3, null, ue6Var, charSequence), (ek1) null, (byte) 12), this);
                    if (objX03 == jm1Var10) {
                        return jm1Var10;
                    }
                } else {
                    if (!z12) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX03 = obj;
                }
                q79Var = (q79) objX03;
                if (q79Var != null) {
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                Context context7 = (Context) this.l0;
                qh8 qh8Var = (qh8) this.k0;
                jm1 jm1Var11 = jm1.X;
                boolean z13 = this.j0;
                try {
                    if (!z13) {
                        x32.R(obj);
                        String string2 = qh8Var.c.equals("spotify:collection:tracks") ? context7.getString(R.string.spotify_liked_suffix, (String) this.m0) : (String) qh8Var.d.getValue();
                        string2.getClass();
                        js5 js5Var = js5.D0;
                        bq bqVar3 = qh8Var.b;
                        String str9 = (String) qh8Var.f.getValue();
                        ArrayList arrayList = (ArrayList) this.n0;
                        this.j0 = true;
                        objN = js5Var.N(bqVar3, string2, str9, arrayList, "spotify", this);
                        if (objN == jm1Var11) {
                            return jm1Var11;
                        }
                    } else {
                        if (!z13) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objN = obj;
                    }
                    str = (String) objN;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused5) {
                    str = null;
                }
                qh8Var.m.setValue(Boolean.FALSE);
                qh8Var.n.setValue(str);
                Toast.makeText(context7, str != null ? R.string.spotify_saved : R.string.spotify_save_failed, 0).show();
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                fw6 fw6Var = (fw6) this.k0;
                jm1 jm1Var12 = jm1.X;
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    px1 px1Var4 = w32.a;
                    mw1 mw1Var3 = mw1.Z;
                    dl8 dl8Var = new dl8((wp7) this.m0, (zq5) this.n0, null, r72 == true ? 1 : 0);
                    this.k0 = null;
                    this.l0 = fw6Var;
                    this.j0 = true;
                    objX04 = rr5.x0(mw1Var3, dl8Var, this);
                    if (objX04 == jm1Var12) {
                        return jm1Var12;
                    }
                } else {
                    if (!z14) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fw6Var = (fw6) this.l0;
                    x32.R(obj);
                    objX04 = obj;
                }
                fw6Var.setValue(objX04);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                bq bqVar4 = (bq) this.m0;
                jm1 jm1Var13 = jm1.X;
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    px1 px1Var5 = w32.a;
                    mw1 mw1Var4 = mw1.Z;
                    v20 v20Var = new v20(bqVar4, (xb8) this.l0, (xb8) this.n0, null);
                    this.j0 = true;
                    if (rr5.x0(mw1Var4, v20Var, this) == jm1Var13) {
                        return jm1Var13;
                    }
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                x32.P(bqVar4.a, R.string.you_transfer_done, new Object[0]);
                ((f13) this.k0).a();
                return dj9.a;
            case 13:
                jm1 jm1Var14 = jm1.X;
                boolean z16 = this.j0;
                try {
                } catch (Throwable th5) {
                    tg7Var3 = new tg7(th5);
                }
                if (!z16) {
                    x32.R(obj);
                    ap8 ap8Var = (ap8) this.l0;
                    String str10 = (String) this.m0;
                    mr7 mr7Var = (mr7) this.n0;
                    aj0 aj0Var2 = ap8Var.a;
                    this.k0 = null;
                    this.j0 = true;
                    objO1 = aj0Var2.o1(str10, mr7Var, true, this);
                    if (objO1 == jm1Var14) {
                        return jm1Var14;
                    }
                } else {
                    if (!z16) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objO1 = obj;
                }
                tg7Var3 = (ur7) objO1;
                if (!(tg7Var3 instanceof tg7)) {
                    return tg7Var3;
                }
                return null;
            case 14:
                jm1 jm1Var15 = jm1.X;
                boolean z17 = this.j0;
                try {
                    if (!z17) {
                        x32.R(obj);
                        ap8 ap8Var2 = (ap8) this.l0;
                        String str11 = (String) this.m0;
                        String str12 = (String) this.n0;
                        this.k0 = null;
                        this.j0 = true;
                        Set set = ap8.p;
                        objL = ap8Var2.l(str11, str12, this);
                        if (objL == jm1Var15) {
                            return jm1Var15;
                        }
                    } else {
                        if (!z17) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objL = obj;
                    }
                } catch (Throwable unused6) {
                }
                return dj9.a;
            case 15:
                ad7 ad7Var3 = (ad7) this.n0;
                gd9 gd9Var2 = (gd9) this.m0;
                jm1 jm1Var16 = jm1.X;
                boolean z18 = this.j0;
                if (!z18) {
                    x32.R(obj);
                    cr7 cr7Var2 = (cr7) this.k0;
                    long jM = gd9Var2.f.m(((ed9) ad7Var3.X).a);
                    vj1 vj1Var = gd9Var2.f;
                    vj1Var.m(cr7Var2.a(1, vj1Var.l(jM)));
                    cr7Var = cr7Var2;
                    if (!((ed9) ad7Var3.X).c) {
                    }
                } else {
                    if (!z18) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ad7 ad7Var4 = (ad7) this.l0;
                    cr7 cr7Var3 = (cr7) this.k0;
                    x32.R(obj);
                    cr7 cr7Var4 = cr7Var3;
                    ad7 ad7Var5 = ad7Var4;
                    Object objG = obj;
                    ad7Var5.X = objG;
                    ed9 ed9Var = (ed9) ad7Var3.X;
                    yq3 yq3Var = (yq3) gd9Var2.e;
                    vj1 vj1Var2 = gd9Var2.f;
                    long j4 = ed9Var.b;
                    long j5 = ed9Var.a;
                    ((ip9) yq3Var.Y).a(j4, Float.intBitsToFloat((int) (j5 >> 32)));
                    ((ip9) yq3Var.Z).a(j4, Float.intBitsToFloat((int) (j5 & 4294967295L)));
                    ed9 ed9VarI = gd9.I(gd9Var2.h);
                    if (ed9VarI == null) {
                        yq3 yq3Var2 = (yq3) gd9Var2.e;
                        long j6 = ed9VarI.b;
                        long j7 = ed9VarI.a;
                        gd9Var = gd9Var2;
                        ((ip9) yq3Var2.Y).a(j6, Float.intBitsToFloat((int) (j7 >> 32)));
                        ((ip9) yq3Var2.Z).a(j6, Float.intBitsToFloat((int) (j7 & 4294967295L)));
                        ad7Var3.X = ((ed9) ad7Var3.X).a(ed9VarI);
                    } else {
                        gd9Var = gd9Var2;
                    }
                    vj1Var2.m(cr7Var4.a(1, vj1Var2.l(vj1Var2.m(((ed9) ad7Var3.X).a))));
                    z2 = true;
                    cr7Var = cr7Var4;
                    gd9Var2 = gd9Var;
                    ek1Var2 = null;
                    if (!((ed9) ad7Var3.X).c) {
                        hg0 hg0Var = gd9Var2.h;
                        this.k0 = cr7Var;
                        this.l0 = ad7Var3;
                        this.j0 = z2;
                        objG = r55.G(new vs4(hg0Var, ek1Var2, (byte) 11), this);
                        if (objG == jm1Var16) {
                            return jm1Var16;
                        }
                        cr7Var4 = cr7Var;
                        ad7Var5 = ad7Var3;
                        ad7Var5.X = objG;
                        ed9 ed9Var2 = (ed9) ad7Var3.X;
                        yq3 yq3Var3 = (yq3) gd9Var2.e;
                        vj1 vj1Var22 = gd9Var2.f;
                        long j42 = ed9Var2.b;
                        long j52 = ed9Var2.a;
                        ((ip9) yq3Var3.Y).a(j42, Float.intBitsToFloat((int) (j52 >> 32)));
                        ((ip9) yq3Var3.Z).a(j42, Float.intBitsToFloat((int) (j52 & 4294967295L)));
                        ed9 ed9VarI2 = gd9.I(gd9Var2.h);
                        if (ed9VarI2 == null) {
                        }
                        vj1Var22.m(cr7Var4.a(1, vj1Var22.l(vj1Var22.m(((ed9) ad7Var3.X).a))));
                        z2 = true;
                        cr7Var = cr7Var4;
                        gd9Var2 = gd9Var;
                        ek1Var2 = null;
                        if (!((ed9) ad7Var3.X).c) {
                            return dj9.a;
                        }
                    }
                }
            case 16:
                t0a t0aVar = (t0a) this.n0;
                ?? G = (bi4) this.m0;
                dj9 dj9Var2 = dj9.a;
                fc7 fc7Var = (fc7) this.l0;
                jm1 jm1Var17 = jm1.X;
                boolean z19 = this.j0;
                try {
                    if (!z19) {
                        x32.R(obj);
                        nm5 nm5Var = (nm5) ((ad7) this.k0).X;
                        if (nm5Var != null) {
                            nm5Var.Y = r55.h(fc7Var.x);
                        }
                        this.j0 = true;
                        ec7 ec7Var = new ec7(fc7Var, null);
                        zl1 zl1Var = this.Y;
                        zl1Var.getClass();
                        Object objX06 = rr5.x0(fc7Var.a, new cj(fc7Var, ec7Var, a52.H(zl1Var), null, (byte) 22), this);
                        if (objX06 != jm1Var17) {
                            objX06 = dj9Var2;
                        }
                        if (objX06 != jm1Var17) {
                            objX06 = dj9Var2;
                        }
                        if (objX06 == jm1Var17) {
                            return jm1Var17;
                        }
                    } else {
                        if (!z19) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return dj9Var2;
                } finally {
                    G.g().f(t0aVar);
                }
            default:
                Context context8 = (Context) this.n0;
                jm1 jm1Var18 = jm1.X;
                boolean z20 = this.j0;
                try {
                    if (!z20) {
                        x32.R(obj);
                        aj0 aj0Var3 = (aj0) this.k0;
                        String str13 = ((wj4) ((bk4) this.l0)).a;
                        this.j0 = true;
                        objE1 = aj0.e1(aj0Var3, null, str13, null, this, 12);
                        if (objE1 == jm1Var18) {
                            return jm1Var18;
                        }
                    } else {
                        if (!z20) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objE1 = obj;
                    }
                    x17 x17Var = (x17) objE1;
                    if (x17Var.a.isEmpty()) {
                        x32.P(context8, R.string.start_list_unavailable, new Object[0]);
                    } else {
                        th6.j(((wp7) this.m0).b, x17Var.a, 0, 4);
                    }
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    x32.Q(context8, x32.K(context8, e4));
                }
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji6(xi8 xi8Var, Context context, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 6;
        this.l0 = xi8Var;
        this.n0 = context;
        this.m0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji6(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.n0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji6(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
        this.n0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji6(Object obj, Object obj2, Object obj3, Object obj4, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
        this.n0 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji6(List list, bq bqVar, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.k0 = list;
        this.m0 = bqVar;
        this.l0 = zq5Var;
    }
}
