package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.util.Range;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.inputmethod.InputMethodManager;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class yq3 implements c6a, py8, qm7, kc0, z33, k23, wd2, io3, bs3, sq8, xi0 {
    public static final String[] h0 = {"name", "length", "last_touch_timestamp"};
    public final /* synthetic */ byte X;
    public Object Y;
    public Object Z;

    public yq3(byte b) {
        this.X = b;
        switch (b) {
            case 17:
                this.Y = EGL14.EGL_NO_CONTEXT;
                this.Z = new ArrayList();
                break;
            case 18:
                this.Y = new ip9(0);
                this.Z = new ip9(0);
                break;
            case 22:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.Y = byteArrayOutputStream;
                this.Z = new DataOutputStream(byteArrayOutputStream);
                break;
            case 25:
                this.Y = new HashMap();
                break;
            case 26:
                this.Y = new Object();
                this.Z = new ArrayList();
                break;
            default:
                jp0 jp0Var = new jp0();
                jp0Var.a = rw.w(ge2.X);
                this.Y = jp0Var;
                this.Z = new xd5((byte) 10);
                break;
        }
    }

    @Override // defpackage.kc0
    public tk4 A(wc5 wc5Var) {
        Uri uri;
        byte[] bArr;
        eq eqVar = (eq) this.Z;
        if (eqVar != null && (((uri = (Uri) eqVar.Z) != null && uri.equals(wc5Var.n)) || ((bArr = (byte[]) eqVar.Y) != null && Arrays.equals(bArr, wc5Var.k)))) {
            tk4 tk4Var = (tk4) ((eq) this.Z).h0;
            tk4Var.getClass();
            return tk4Var;
        }
        tk4 tk4VarA = ((kc0) this.Y).A(wc5Var);
        if (tk4VarA == null) {
            return null;
        }
        this.Z = new eq(wc5Var, tk4VarA);
        return tk4VarA;
    }

    @Override // defpackage.c6a
    public pz1 B(ul9 ul9Var) {
        byte b = this.X;
        ul9Var.getClass();
        switch (b) {
            case 3:
                ArrayList arrayListB0 = r55.b0(CaptureRequest.CONTROL_ZOOM_RATIO);
                if (Build.VERSION.SDK_INT >= 34) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_SETTINGS_OVERRIDE;
                    key.getClass();
                    arrayListB0.add(key);
                }
                return ul9Var.e(arrayListB0);
            default:
                return ul9Var.e(r55.Y(CaptureRequest.SCALER_CROP_REGION));
        }
    }

    @Override // defpackage.xi0
    public void C(int[] iArr) {
        iArr[0] = n();
    }

    @Override // defpackage.xi0
    public int D() {
        return (n() - K()) + 1;
    }

    @Override // defpackage.xi0
    public void E(int[] iArr) {
        int iT = y32.T((y84) i81.J0(U().p), U().t) + (-U().q);
        if (iT > 0) {
            iT = 0;
        }
        iArr[0] = Math.abs(iT);
    }

    @Override // defpackage.c6a
    public pz1 F(float f, ul9 ul9Var) {
        byte b = this.X;
        ul9Var.getClass();
        switch (b) {
            case 3:
                float fK = k();
                if (f > b() || fK > f) {
                    qi0.n("Failed requirement.");
                    return null;
                }
                g76[] g76VarArr = {new g76(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(f))};
                LinkedHashMap linkedHashMap = new LinkedHashMap(r65.g0(1));
                q65.k0(linkedHashMap, g76VarArr);
                int i = Build.VERSION.SDK_INT;
                if (i >= 34) {
                    kp0 kp0Var = lp0.i;
                    lp0 lp0Var = ((sp0) this.Y).b;
                    kp0Var.getClass();
                    lp0Var.getClass();
                    if (i >= 34) {
                        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES;
                        key.getClass();
                        int[] iArr = (int[]) ((uk0) lp0Var).h(key);
                        if (iArr != null && rt.t0(1, iArr)) {
                            linkedHashMap.put(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1);
                        }
                    }
                }
                return ul9Var.h(linkedHashMap, sl9.b);
            default:
                Rect rect = (Rect) this.Z;
                if (Math.abs(f) < Math.ulp(Math.abs(f)) * 2.0d) {
                    if (o32.P(5, "CXCP")) {
                        Log.w("CXCP", "ZoomCompat: Invalid zoom ratio of 0.0f passed in, defaulting to 1.0f");
                    }
                    f = 1.0f;
                }
                float fWidth = rect.width() / f;
                float fHeight = rect.height() / f;
                float fWidth2 = (rect.width() - fWidth) / 2.0f;
                float fHeight2 = (rect.height() - fHeight) / 2.0f;
                Map mapSingletonMap = Collections.singletonMap(CaptureRequest.SCALER_CROP_REGION, new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight)));
                mapSingletonMap.getClass();
                return ul9Var.h(mapSingletonMap, sl9.b);
        }
    }

    @Override // defpackage.xi0
    public Object G(int i) {
        int iK = K() + i;
        List list = U().p;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            y84 y84Var = (y84) obj;
            if ((U().t == q26.X ? y84Var.x : y84Var.y) == iK) {
                arrayList.add(obj);
            }
        }
        y84 y84Var2 = (y84) i81.L0(arrayList);
        return y84Var2 != null ? y84Var2.b : cj0.c;
    }

    @Override // defpackage.kc0
    public tk4 H(byte[] bArr) {
        byte[] bArr2;
        eq eqVar = (eq) this.Z;
        if (eqVar == null || (bArr2 = (byte[]) eqVar.Y) == null || !Arrays.equals(bArr2, bArr)) {
            tk4 tk4VarH = ((kc0) this.Y).H(bArr);
            this.Z = new eq(bArr, tk4VarH);
            return tk4VarH;
        }
        tk4 tk4Var = (tk4) ((eq) this.Z).h0;
        tk4Var.getClass();
        return tk4Var;
    }

    @Override // defpackage.wd2
    public boolean I(CharSequence charSequence, int i, int i2, lh9 lh9Var) {
        if ((lh9Var.c & 4) > 0) {
            return true;
        }
        if (((nj9) this.Y) == null) {
            this.Y = new nj9(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((ww1) this.Z).getClass();
        ((nj9) this.Y).setSpan(new mh9(lh9Var), i, i2, 33);
        return true;
    }

    @Override // defpackage.z33
    public h43 J(int i, int i2, int i3) {
        return new h43(i, k75.z(i), i2, i3);
    }

    @Override // defpackage.xi0
    public int K() {
        y84 y84Var = (y84) i81.J0(U().p);
        return U().t == q26.X ? y84Var.x : y84Var.y;
    }

    @Override // defpackage.sq8
    public boolean L() {
        return true;
    }

    @Override // defpackage.z33
    public EGLSurface M(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return k75.A(eGLContext, eGLDisplay);
    }

    @Override // defpackage.qm7
    public boolean N() {
        return ((qm7) this.Y).N();
    }

    public void O() {
        this.Y = null;
        this.Z = null;
    }

    @Override // defpackage.z33
    public void P(EGLDisplay eGLDisplay) throws k43 {
        ArrayList arrayList = (ArrayList) this.Z;
        for (int i = 0; i < arrayList.size(); i++) {
            k75.G((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        k75.q("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        k75.q("Error terminating display");
    }

    public boolean Q(int i) {
        return ((wq2) this.Y).a.get(i);
    }

    public void R(rt1 rt1Var) {
        synchronized (rt1Var) {
        }
        Handler handler = (Handler) this.Y;
        if (handler != null) {
            handler.post(new fb((Object) this, (Object) rt1Var, (byte) 6));
        }
    }

    public HashMap S() throws e71 {
        try {
            ((String) this.Z).getClass();
            Cursor cursorQuery = ((zi8) this.Y).getReadableDatabase().query((String) this.Z, h0, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    map.put(string, new pi0(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                cursorQuery.close();
                return map;
            } finally {
            }
        } catch (SQLException e) {
            throw new e71(e);
        }
    }

    public InputMethodManager T() {
        return (InputMethodManager) ((g84) this.Z).getValue();
    }

    public x84 U() {
        x84 x84Var = (x84) this.Y;
        if (x84Var != null) {
            return x84Var;
        }
        tt3.N0("layoutInfo");
        throw null;
    }

    public synchronized Map V() {
        Map mapUnmodifiableMap;
        mapUnmodifiableMap = (Map) this.Z;
        if (mapUnmodifiableMap == null) {
            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap((HashMap) this.Y));
            this.Z = mapUnmodifiableMap;
        }
        return mapUnmodifiableMap;
    }

    public void W(long j) throws e71 {
        zi8 zi8Var = (zi8) this.Y;
        try {
            String hexString = Long.toHexString(j);
            this.Z = "ExoPlayerCacheFileMetadata" + hexString;
            if (op9.a(zi8Var.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = zi8Var.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    op9.b(writableDatabase, 2, hexString);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + ((String) this.Z));
                    writableDatabase.execSQL("CREATE TABLE " + ((String) this.Z) + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e) {
            throw new e71(e);
        }
    }

    public void X() throws IOException {
        String str = (String) this.Y;
        if (((FileChannel) this.Z) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.Z = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.Z;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.Z = null;
            throw new IllegalStateException(u06.n("Unable to lock file: '", str, "'."), th);
        }
    }

    public AutofillId Y(long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return fq.f(jt0.j(this.Z), ((View) this.Y).getAutofillId(), j);
        }
        return null;
    }

    public void Z(nw2 nw2Var) {
        lj2 lj2Var = (lj2) this.Z;
        jm8 jm8Var = (jm8) this.Y;
        int i = nw2Var.b;
        if (i == 0) {
            lj2Var.execute(new m23(jm8Var, nw2Var.a, (byte) 1));
        } else {
            lj2Var.execute(new uj0(jm8Var, i));
        }
    }

    @Override // defpackage.xi0
    public r02 a() {
        return U().i;
    }

    public void a0(Set set) throws e71 {
        ((String) this.Z).getClass();
        try {
            SQLiteDatabase writableDatabase = ((zi8) this.Y).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete((String) this.Z, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e) {
            throw new e71(e);
        }
    }

    @Override // defpackage.sq8
    public tq8 apply() {
        return ((c84) this.Y).e(this.Z);
    }

    @Override // defpackage.c6a
    public float b() {
        switch (this.X) {
            case 3:
                Object upper = ((Range) this.Z).getUpper();
                upper.getClass();
                return ((Number) upper).floatValue();
            default:
                lp0 lp0Var = ((sp0) this.Y).b;
                CameraCharacteristics.Key key = CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM;
                key.getClass();
                Object objValueOf = Float.valueOf(1.0f);
                uk0 uk0Var = (uk0) lp0Var;
                uk0Var.getClass();
                Object objH = uk0Var.h(key);
                if (objH != null) {
                    objValueOf = objH;
                }
                Float f = (Float) objValueOf;
                float fFloatValue = f.floatValue();
                if (Math.abs(fFloatValue) >= Math.ulp(Math.abs(fFloatValue)) * 2.0d) {
                    return f.floatValue();
                }
                if (!o32.P(5, "CXCP")) {
                    return 1.0f;
                }
                Log.w("CXCP", "Invalid max zoom ratio of " + f + " detected, defaulting to 1.0f");
                return 1.0f;
        }
    }

    public void b0(long j, long j2, String str) throws SQLException, e71 {
        ((String) this.Z).getClass();
        try {
            SQLiteDatabase writableDatabase = ((zi8) this.Y).getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow((String) this.Z, null, contentValues);
        } catch (SQLException e) {
            throw new e71(e);
        }
    }

    @Override // defpackage.sq8
    public boolean c(nv5 nv5Var) {
        return true;
    }

    @Override // defpackage.xi0
    public boolean d() {
        return !U().p.isEmpty();
    }

    @Override // defpackage.k23
    public void e(Object obj) {
        it8 it8Var = (it8) obj;
        it8Var.getClass();
        ((jt8) ((r81) this.Z).X).c(it8Var);
    }

    @Override // defpackage.io3
    public void f() {
        synchronized (this.Y) {
            try {
                ArrayList arrayList = (ArrayList) this.Z;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jo3 jo3Var = (jo3) obj;
                    jo3Var.c.l(jo3Var.a, null);
                    jo3Var.b.a();
                }
                ((ArrayList) this.Z).clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xi0
    public int g() {
        x84 x84VarU = U();
        if (U().s == 0) {
            return -1;
        }
        return ((Number) x84VarU.l.b(Integer.valueOf(U().s - 1))).intValue();
    }

    @Override // defpackage.xi0
    public int h(int i) {
        int iK = K() + i;
        List list = U().p;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            y84 y84Var = (y84) obj;
            if ((U().t == q26.X ? y84Var.x : y84Var.y) == iK) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            iMax = Math.max(y32.b0((y84) arrayList.get(i3), U().t), iMax);
        }
        return iMax;
    }

    @Override // defpackage.k23
    public void i(Throwable th) {
        int i = ((at8) this.Y).f;
        if (i == 2 && (th instanceof CancellationException)) {
            o32.z("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
            return;
        }
        o32.f0("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + lo8.c(i), th);
    }

    @Override // defpackage.xi0
    public int j() {
        x84 x84VarU = U();
        return (int) (x84VarU.t == q26.X ? x84VarU.i() & 4294967295L : x84VarU.i() >> 32);
    }

    @Override // defpackage.c6a
    public float k() {
        switch (this.X) {
            case 3:
                Object lower = ((Range) this.Z).getLower();
                lower.getClass();
                return ((Number) lower).floatValue();
            default:
                return 1.0f;
        }
    }

    @Override // defpackage.io3
    public void l(int i, oz1 oz1Var, qo0 qo0Var) {
        oz1Var.getClass();
        synchronized (this.Y) {
            ((ArrayList) this.Z).add(new jo3(i, oz1Var, qo0Var));
        }
    }

    @Override // defpackage.xi0
    public void m(int[] iArr) {
        iArr[0] = K();
    }

    @Override // defpackage.xi0
    public int n() {
        y84 y84Var = (y84) i81.R0(U().p);
        return U().t == q26.X ? y84Var.x : y84Var.y;
    }

    @Override // defpackage.xi0
    public int o() {
        return U().s;
    }

    @Override // defpackage.py8
    public void onStart(ti3 ti3Var) {
        d76 d76VarJ;
        yk3 yk3Var = (yk3) this.Y;
        qx qxVar = (qx) this.Z;
        d76 d76VarL = ti3Var != null ? t32.l(ti3Var, yk3Var.a) : null;
        if (d76VarL == null && ((Boolean) y12.W(yk3Var, l80.r)).booleanValue() && (d76VarJ = qxVar.j()) != null) {
            d76VarL = d76VarJ;
        }
        qxVar.n(new nx(d76VarL));
    }

    @Override // defpackage.xi0
    public List p(int i, h13 h13Var) {
        wa4 wa4VarA;
        h94 h94Var = (h94) this.Z;
        if (h94Var == null) {
            tt3.N0("prefetchScope");
            throw null;
        }
        mi0 mi0Var = new mi0(h13Var, (byte) 7);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        k94 k94Var = h94Var.a;
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            boolean z = k94Var.a;
            e86 e86Var = k94Var.d;
            x84 x84Var = z ? k94Var.b : (x84) e86Var.getValue();
            if (x84Var != null) {
                yc7 yc7Var = new yc7();
                yc7Var.X = 1;
                List list = (List) x84Var.k.b(Integer.valueOf(i));
                int size = list.size();
                int i2 = 0;
                while (i2 < size) {
                    g76 g76Var = (g76) list.get(i2);
                    z88VarC = ww6.c();
                    h13VarE = z88VarC != null ? z88VarC.e() : null;
                    z88VarG = ww6.g(z88VarC);
                    try {
                        int i3 = size;
                        xa4 xa4Var = ((x84) e86Var.getValue()).n;
                        ww6.v(z88VarC, z88VarG, h13VarE);
                        xa4 xa4Var2 = xa4Var == null ? null : xa4Var;
                        if (xa4Var2 != null) {
                            int iIntValue = ((Number) g76Var.X).intValue();
                            long j = ((qi1) g76Var.Y).a;
                            ya4 ya4Var = k94.u;
                            wa4VarA = xa4Var2.a(iIntValue, j, false, new aa(arrayList2, yc7Var, list, mi0Var, i, x84Var));
                        } else {
                            wa4VarA = null;
                        }
                        if (wa4VarA != null) {
                            arrayList.add(wa4VarA);
                        }
                        i2++;
                        size = i3;
                    } finally {
                        ww6.v(z88VarC, z88VarG, h13VarE);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.z33
    public EGLContext q(EGLDisplay eGLDisplay, int i, int[] iArr) throws k43 {
        EGLContext eGLContextY = k75.y((EGLContext) this.Y, eGLDisplay, i, iArr);
        ((ArrayList) this.Z).add(eGLContextY);
        return eGLContextY;
    }

    @Override // defpackage.wd2
    public Object r() {
        return (nj9) this.Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #3 {all -> 0x00a4, blocks: (B:20:0x004a, B:22:0x004e, B:25:0x005f, B:29:0x0066, B:31:0x0073, B:33:0x007e, B:32:0x0079, B:27:0x0063, B:28:0x0065, B:45:0x009c, B:46:0x00a3, B:24:0x005a), top: B:73:0x004a, outer: #5, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c A[Catch: all -> 0x00a4, TRY_ENTER, TryCatch #3 {all -> 0x00a4, blocks: (B:20:0x004a, B:22:0x004e, B:25:0x005f, B:29:0x0066, B:31:0x0073, B:33:0x007e, B:32:0x0079, B:27:0x0063, B:28:0x0065, B:45:0x009c, B:46:0x00a3, B:24:0x005a), top: B:73:0x004a, outer: #5, inners: #0 }] */
    @Override // defpackage.qm7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pm7 s(String str) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        str.getClass();
        ro2 ro2Var = (ro2) this.Z;
        if (!str.equals(":memory:")) {
            str = ((zs1) ro2Var.d).a.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        kj2 kj2Var = new kj2(str, (ro2Var.b || ro2Var.c || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = kj2Var.a;
        reentrantLock.lock();
        yq3 yq3Var = kj2Var.b;
        if (yq3Var != null) {
            try {
                yq3Var.X();
                try {
                    try {
                        if (!ro2Var.c) {
                            throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                        }
                        pm7 pm7VarS = ((qm7) this.Y).s(str);
                        if (ro2Var.b) {
                            ro2.a(pm7VarS);
                            if (((zs1) ro2Var.d).g == kj7.Y) {
                                w02.Q(pm7VarS, "PRAGMA synchronous = NORMAL");
                            } else {
                                w02.Q(pm7VarS, "PRAGMA synchronous = FULL");
                            }
                            ((vj7) ro2Var.e).d(pm7VarS);
                        } else {
                            try {
                                ro2Var.c = true;
                                ro2Var.b(pm7VarS);
                                ro2Var.c = false;
                            } catch (Throwable th) {
                                ro2Var.c = false;
                                throw th;
                            }
                        }
                        if (yq3Var != null && (fileChannel2 = (FileChannel) yq3Var.Z) != null) {
                            try {
                                fileChannel2.close();
                                yq3Var.Z = null;
                            } finally {
                            }
                        }
                        return pm7VarS;
                    } catch (Throwable th2) {
                        if (yq3Var != null && (fileChannel = (FileChannel) yq3Var.Z) != null) {
                            try {
                                fileChannel.close();
                                yq3Var.Z = null;
                            } finally {
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        } else {
            if (!ro2Var.c) {
            }
        }
        try {
            if (z) {
                throw th;
            }
            throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.xi0
    public int t(int i) {
        return K() + i;
    }

    @Override // defpackage.bs3
    public yr3 toInstant() {
        throw new zr3(((String) this.Y) + " when parsing an Instant from \"" + sg0.q0(64, (String) this.Z) + '\"');
    }

    @Override // defpackage.xi0
    public int u(int i) {
        if (((List) U().k.b(Integer.valueOf(i))).isEmpty()) {
            return -1;
        }
        return (r0.size() + ((Number) ((g76) i81.J0(r0)).X).intValue()) - 1;
    }

    @Override // defpackage.kc0
    public tk4 v(Uri uri) {
        Uri uri2;
        eq eqVar = (eq) this.Z;
        if (eqVar == null || (uri2 = (Uri) eqVar.Z) == null || !uri2.equals(uri)) {
            tk4 tk4VarV = ((kc0) this.Y).v(uri);
            this.Z = new eq(uri, tk4VarV);
            return tk4VarV;
        }
        tk4 tk4Var = (tk4) ((eq) this.Z).h0;
        tk4Var.getClass();
        return tk4Var;
    }

    @Override // defpackage.xi0
    public void w(int[] iArr) {
        y84 y84Var = (y84) i81.R0(U().p);
        iArr[0] = Math.abs(((y32.b0(y84Var, U().t) + y32.T(y84Var, U().t)) + U().v) - U().r);
    }

    @Override // defpackage.z33
    public EGLSurface x(EGLDisplay eGLDisplay, Object obj, int i, boolean z) throws k43 {
        int[] iArr;
        int[] iArr2 = k75.x;
        if (i == 3 || i == 10) {
            iArr = k75.t;
        } else {
            if (i != 7 && i != 6) {
                qi0.n(u06.k(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = k75.u;
            if (!z) {
                if (i == 6) {
                    if (!k75.V()) {
                        throw new k43("BT.2020 PQ OpenGL output isn't supported.");
                    }
                    iArr2 = k75.v;
                } else {
                    if (!k75.W("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                        throw new k43("BT.2020 HLG OpenGL output isn't supported.");
                    }
                    iArr2 = k75.w;
                }
            }
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, k75.T(eGLDisplay, iArr), obj, iArr2, 0);
        k75.q("Error creating a new EGL surface");
        return eGLSurfaceEglCreateWindowSurface;
    }

    @Override // defpackage.io3
    public void y(oz1 oz1Var) {
        synchronized (this.Y) {
            ArrayList arrayList = (ArrayList) this.Z;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                jo3 jo3Var = (jo3) obj;
                jo3Var.getClass();
                if (tt3.o0(jo3Var.b, oz1Var)) {
                    oz1Var.a();
                }
            }
        }
    }

    @Override // defpackage.kc0
    public boolean z(String str) {
        return ((kc0) this.Y).z(str);
    }

    @Override // defpackage.sq8
    public void cancel() {
    }

    @Override // defpackage.py8
    public void onError(ti3 ti3Var) {
    }

    @Override // defpackage.py8
    public void onSuccess(ti3 ti3Var) {
    }

    public /* synthetic */ yq3(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    public /* synthetic */ yq3(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    public /* synthetic */ yq3(Object obj, Object obj2, boolean z, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }

    public yq3(sy5 sy5Var) {
        this.X = (byte) 6;
        this.Y = sy5Var;
        this.Z = o32.e(new w10((byte) 14));
    }

    public yq3(String str) {
        this.X = (byte) 23;
        this.Y = str.concat(".lck");
    }

    public /* synthetic */ yq3(byte b, boolean z) {
        this.X = b;
    }

    public yq3(View view) {
        this.X = (byte) 0;
        this.Y = view;
        this.Z = q42.I(fc4.Y, new il1(this, (byte) 14));
    }

    public yq3(ro2 ro2Var, qm7 qm7Var) {
        this.X = (byte) 7;
        qm7Var.getClass();
        this.Z = ro2Var;
        this.Y = qm7Var;
    }

    public yq3(Context context) {
        this.X = (byte) 15;
        this.Y = context.getApplicationContext();
        this.Z = new ju1((byte) 4);
    }

    public yq3(sp0 sp0Var) {
        this.X = (byte) 13;
        this.Y = sp0Var;
        lp0 lp0Var = sp0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        key.getClass();
        Object objH = ((uk0) lp0Var).h(key);
        objH.getClass();
        this.Z = (Rect) objH;
    }

    public yq3(wq2 wq2Var, SparseArray sparseArray) {
        this.X = (byte) 2;
        this.Y = wq2Var;
        SparseBooleanArray sparseBooleanArray = wq2Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int iB = wq2Var.b(i);
            ye yeVar = (ye) sparseArray.get(iB);
            yeVar.getClass();
            sparseArray2.append(iB, yeVar);
        }
        this.Z = sparseArray2;
    }

    public yq3(Set set) {
        this.X = (byte) 20;
        w02.L(!set.isEmpty());
        w02.K("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", wc2.e.containsAll(set));
        this.Z = qm3.k(set);
        this.Y = new cm3(4);
    }

    public yq3(List list) {
        this.X = (byte) 20;
        int i = qm3.Z;
        this.Z = new b68(-2);
        cm3 cm3Var = new cm3(4);
        cm3Var.d(list);
        this.Y = cm3Var;
    }
}
