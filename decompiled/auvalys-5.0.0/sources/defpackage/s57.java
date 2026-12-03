package defpackage;

import ai.onnxruntime.R;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Surface;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s57 implements n57, n98, pi7, ri7, ti7, vi7, us8 {
    public static volatile dn8 G0;
    public static volatile long H0;
    public static volatile LocalDate I0;
    public static volatile g38 h0;
    public final /* synthetic */ byte X;
    public static final s57 Y = new s57(0);
    public static final s57 Z = new s57(2);
    public static final s57 i0 = new s57(3);
    public static final s57 j0 = new s57(4);
    public static final s57 k0 = new s57(5);
    public static final s57 l0 = new s57(6);
    public static final s57 m0 = new s57(7);
    public static final s57 n0 = new s57(8);
    public static final s57 o0 = new s57(9);
    public static final s57 p0 = new s57(10);
    public static final s57 q0 = new s57(11);
    public static final s57 r0 = new s57(12);
    public static final s57 s0 = new s57(13);
    public static final s57 t0 = new s57(14);
    public static final ou7 u0 = new ou7(0);
    public static final ou7 v0 = new ou7(1);
    public static final ou7 w0 = new ou7(2);
    public static final ou7 x0 = new ou7(3);
    public static final s57 y0 = new s57(16);
    public static final s57 z0 = new s57(17);
    public static final s57 A0 = new s57(18);
    public static final s57 B0 = new s57(19);
    public static final s57 C0 = new s57(20);
    public static final s57 D0 = new s57(21);
    public static final s57 E0 = new s57(23);
    public static final s57 F0 = new s57(24);
    public static final s57 J0 = new s57(25);
    public static final s57 K0 = new s57(26);
    public static final s57 L0 = new s57(27);
    public static final s57 M0 = new s57(28);
    public static final s57 N0 = new s57(29);

    public /* synthetic */ s57(byte b) {
        this.X = b;
    }

    public static void A(Canvas canvas, float f, float f2, float f3, int i, float f4) {
        Paint paint = new Paint(5);
        x33 x33Var = x33.a;
        paint.setShader(new RadialGradient(f, f2, f3, x33.r(f4, i), x33.r(0.0f, i), Shader.TileMode.CLAMP));
        canvas.drawCircle(f, f2, f3, paint);
    }

    public static void E(ZipOutputStream zipOutputStream, String str, File file) throws IOException {
        zipOutputStream.putNextEntry(new ZipEntry(str));
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            l6a.r(fileInputStream, zipOutputStream, 8192);
            fileInputStream.close();
            zipOutputStream.closeEntry();
        } finally {
        }
    }

    public static void G(Context context) {
        Object tg7Var;
        if (new File(context.getFilesDir(), "restore_state").isFile()) {
            File databasePath = context.getDatabasePath("auvalys.db");
            File file = new File(wl1.n(databasePath.getPath(), ".restore"));
            File file2 = new File(wl1.n(databasePath.getPath(), ".old"));
            try {
                boolean zExists = file.exists();
                tg7Var = dj9.a;
                if (!zExists && databasePath.exists()) {
                    ArrayList arrayListA1 = i81.a1("-journal", i81.b1(r55.Y(""), q80.a));
                    int size = arrayListA1.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayListA1.get(i);
                        i++;
                        new File(databasePath.getPath() + ((String) obj) + ".old").delete();
                    }
                } else if (file2.exists()) {
                    I(context);
                } else {
                    tg7Var = Boolean.valueOf(file.delete());
                }
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                Log.e("AuvalysBackup", "recovering an interrupted restore failed", thA);
            }
            new File(context.getFilesDir(), "restore_state").delete();
        }
    }

    public static void I(Context context) {
        File databasePath = context.getDatabasePath("auvalys.db");
        new File(wl1.n(databasePath.getPath(), ".restore")).delete();
        ArrayList arrayListA1 = i81.a1("-journal", i81.b1(r55.Y(""), q80.a));
        int size = arrayListA1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListA1.get(i);
            i++;
            String str = (String) obj;
            File file = new File(um2.j(databasePath.getPath(), str, ".old"));
            if (file.exists()) {
                File file2 = new File(wl1.n(databasePath.getPath(), str));
                file2.delete();
                file.renameTo(file2);
            }
        }
        new File(context.getFilesDir(), "restore_state").delete();
    }

    public static void J(Canvas canvas, Bitmap bitmap, RectF rectF, int i) {
        if (bitmap == null) {
            Paint paint = new Paint(1);
            float f = rectF.left;
            float f2 = rectF.top;
            float f3 = rectF.right;
            float f4 = rectF.bottom;
            x33 x33Var = x33.a;
            paint.setShader(new LinearGradient(f, f2, f3, f4, x33.m(0.15f, i, -1), x33.m(0.45f, i, -16777216), Shader.TileMode.CLAMP));
            canvas.drawRoundRect(rectF, 56.0f, 56.0f, paint);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        float fMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        float fMax = Math.max(rectF.width(), rectF.height()) / fMin;
        Matrix matrix = new Matrix();
        matrix.setScale(fMax, fMax);
        matrix.postTranslate(rectF.left - (((bitmap.getWidth() - fMin) / 2.0f) * fMax), rectF.top - (((bitmap.getHeight() - fMin) / 2.0f) * fMax));
        bitmapShader.setLocalMatrix(matrix);
        Paint paint2 = new Paint(3);
        paint2.setShader(bitmapShader);
        canvas.drawRoundRect(rectF, 56.0f, 56.0f, paint2);
    }

    public static final ContentValues L(String str, String str2, String str3, String str4, xb8 xb8Var, boolean z, String str5, boolean z2) {
        String str6;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        if (z) {
            contentValues.put("mime_type", str2);
        }
        contentValues.put("relative_path", str5);
        contentValues.put("is_pending", (Integer) 1);
        if (z2) {
            contentValues.put("title", str3);
            if (str4 != null) {
                contentValues.put("artist", str4);
            }
            if (xb8Var != null && (str6 = xb8Var.f) != null) {
                contentValues.put("album", str6);
            }
        }
        return contentValues;
    }

    public static Object Q(bq bqVar, List list, fk1 fk1Var) {
        if (list.isEmpty()) {
            return ge2.X;
        }
        vb8 vb8VarA = bqVar.a().A();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((oc9) obj).a)) {
                arrayList.add(obj);
            }
        }
        return mj7.T0(bqVar.a(), new sv(arrayList, vb8VarA, null, (byte) 5), fk1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static as0 S(String str) {
        Object tg7Var;
        boolean zO0;
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            tg7Var = bh8.a.d(str);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        x34 x34Var = tg7Var instanceof x34 ? (x34) tg7Var : null;
        if (x34Var == null) {
            return null;
        }
        String strX = ym8.x((h34) x34Var.get("accessToken"));
        if (strX == null || rp8.e0(strX)) {
            strX = null;
        }
        String strX2 = ym8.x((h34) x34Var.get("clientId"));
        if (strX2 == null || rp8.e0(strX2)) {
            strX2 = null;
        }
        h34 h34Var = (h34) x34Var.get("isAnonymous");
        if (h34Var != null) {
            c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
            zO0 = tt3.o0(c44Var != null ? c44Var.a() : null, "true");
        } else {
            zO0 = false;
        }
        if (strX == null || strX2 == null) {
            return new as0(l, zO0);
        }
        Long lU = ym8.u((h34) x34Var.get("accessTokenExpirationTimestampMs"));
        if (lU == null) {
            jLongValue = jCurrentTimeMillis + 3600000;
        } else {
            l = lU.longValue() > jCurrentTimeMillis ? lU : null;
            if (l != null) {
                jLongValue = l.longValue();
            }
        }
        return new as0(new ci8(jLongValue, strX, strX2), zO0);
    }

    public static JSONObject T(qq5 qq5Var) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : qq5Var.a().entrySet()) {
            gu6 gu6Var = (gu6) entry.getKey();
            Object value = entry.getValue();
            List list = ts7.a;
            if (!ts7.a(gu6Var.a)) {
                JSONObject jSONObjectPut = new JSONObject().put("k", gu6Var.a);
                if (value instanceof Boolean) {
                    jSONObjectPut.put("t", "bool").put("v", ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    jSONObjectPut.put("t", "int").put("v", ((Number) value).intValue());
                } else if (value instanceof Long) {
                    jSONObjectPut.put("t", "long").put("v", ((Number) value).longValue());
                } else if (value instanceof Float) {
                    jSONObjectPut.put("t", "float").put("v", ((Number) value).floatValue());
                } else if (value instanceof Double) {
                    jSONObjectPut.put("t", "double").put("v", ((Number) value).doubleValue());
                } else if (value instanceof String) {
                    jSONObjectPut.put("t", "string").put("v", value);
                } else if (value instanceof Set) {
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("t", "set");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : (Iterable) value) {
                        if (obj instanceof String) {
                            arrayList.add(obj);
                        }
                    }
                    jSONObjectPut2.put("v", new JSONArray((Collection) arrayList));
                }
                jSONArray.put(jSONObjectPut);
            }
        }
        JSONObject jSONObjectPut3 = new JSONObject().put("prefs", jSONArray);
        jSONObjectPut3.getClass();
        return jSONObjectPut3;
    }

    public static void V(Context context, String str) throws IOException {
        File file = new File(context.getFilesDir(), "restore_state");
        File file2 = new File(context.getFilesDir(), "restore_state.tmp");
        kp2.B0(file2, str, cx0.a);
        if (file2.renameTo(file)) {
            return;
        }
        kp2.B0(file, str, cx0.a);
    }

    public static final void l(f13 f13Var, f13 f13Var2) {
        f13Var.a();
        f13Var2.a();
    }

    public static final void n(f13 f13Var, f13 f13Var2) {
        f13Var.a();
        f13Var2.a();
    }

    public static void p(bq bqVar, Context context) {
        Object tg7Var;
        File file = new File(context.getFilesDir(), "restore_settings.json");
        if (file.isFile()) {
            try {
                tg7Var = Integer.valueOf(((Number) y06.f0(de2.X, new ub7((Object) bqVar, (Object) file, (ek1) null, (byte) 3))).intValue());
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                Log.e("AuvalysBackup", "restored settings not written", thA);
            }
            file.delete();
        }
    }

    public static b89 r(int i, ax2 ax2Var) {
        ax2Var.getClass();
        return new b89(0L, hk8.h(i), ax2Var, dx2.a(aq.k0), 0L, null, 0, hk8.m(4294967296L, i * 1.38f), null, 16646105);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object u(ad7 ad7Var, ZoneId zoneId, ad7 ad7Var2, AuvalysDatabase auvalysDatabase, HashSet hashSet, fk1 fk1Var) {
        gn8 gn8Var;
        if (fk1Var instanceof gn8) {
            gn8Var = (gn8) fk1Var;
            int i = gn8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                gn8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                gn8Var = new gn8(fk1Var);
            }
        }
        Object objV = gn8Var.j0;
        int i2 = gn8Var.k0;
        if (i2 == 0) {
            x32.R(objV);
            long epochMilli = ((LocalDate) ad7Var.X).atStartOfDay(zoneId).toInstant().toEpochMilli();
            long epochMilli2 = ((LocalDate) ad7Var2.X).atStartOfDay(zoneId).toInstant().toEpochMilli();
            ua3 ua3VarR = auvalysDatabase.r();
            gn8Var.h0 = zoneId;
            gn8Var.i0 = hashSet;
            gn8Var.k0 = 1;
            objV = sd0.V(gn8Var, new x5((byte) 2, epochMilli, epochMilli2), ua3VarR.a, true, false);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hashSet = gn8Var.i0;
            zoneId = gn8Var.h0;
            x32.R(objV);
        }
        Iterator it = ((List) objV).iterator();
        while (it.hasNext()) {
            hashSet.add(Instant.ofEpochMilli(((ef6) it.next()).c).atZone(zoneId).toLocalDate());
        }
        return dj9.a;
    }

    public static r49 v(b91 b91Var, t79 t79Var) {
        r49 r49Var = b91Var.f0;
        if (r49Var == null) {
            r49 r49Var2 = new r49(f91.c(b91Var, 17), f91.c(b91Var, 17), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 17), f91.c(b91Var, 38), f91.c(b91Var, 38), f91.c(b91Var, 38), f91.c(b91Var, 38), f91.c(b91Var, 25), f91.c(b91Var, 1), t79Var, f91.c(b91Var, 25), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 1), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 18), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 1), f91.c(b91Var, 25), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 1), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 18), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 1), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 18), 0.38f), f91.c(b91Var, 18), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 18), 0.38f), f91.c(b91Var, 18));
            b91Var.f0 = r49Var2;
            return r49Var2;
        }
        if (tt3.o0(r49Var.k, t79Var)) {
            return r49Var;
        }
        r49 r49VarB = r49Var.b(r49Var.a, r49Var.b, r49Var.c, r49Var.d, r49Var.e, r49Var.f, r49Var.g, r49Var.h, r49Var.i, r49Var.j, t79Var, r49Var.l, r49Var.m, r49Var.n, r49Var.o, r49Var.p, r49Var.q, r49Var.r, r49Var.s, r49Var.t, r49Var.u, r49Var.v, r49Var.w, r49Var.x, r49Var.y, r49Var.z, r49Var.A, r49Var.B, r49Var.C, r49Var.D, r49Var.E, r49Var.F, r49Var.G, r49Var.H, r49Var.I, r49Var.J, r49Var.K, r49Var.L, r49Var.M, r49Var.N, r49Var.O, r49Var.P, r49Var.Q);
        b91Var.f0 = r49VarB;
        return r49VarB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object B(Context context, bq bqVar, h13 h13Var, f13 f13Var, fk1 fk1Var) throws cb7 {
        wb7 wb7Var;
        if (fk1Var instanceof wb7) {
            wb7Var = (wb7) fk1Var;
            int i = wb7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wb7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                wb7Var = new wb7(this, fk1Var);
            }
        }
        Object objG = wb7Var.h0;
        int i2 = wb7Var.j0;
        db7 db7Var = db7.j0;
        try {
            if (i2 == 0) {
                x32.R(objG);
                pv pvVar = new pv((Object) h13Var, (Object) bqVar, (Object) f13Var, (Object) context, (ek1) null, (byte) 6);
                wb7Var.j0 = 1;
                objG = r55.G(pvVar, wb7Var);
                jm1 jm1Var = jm1.X;
                if (objG == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(objG);
            }
            return (za7) objG;
        } catch (bb7 e) {
            int iOrdinal = e.X.ordinal();
            if (iOrdinal == 0) {
                db7Var = db7.Z;
            } else if (iOrdinal == 1) {
                db7Var = db7.h0;
            } else if (iOrdinal == 2) {
                db7Var = db7.i0;
            } else if (iOrdinal != 3) {
                k91.d();
                return null;
            }
            throw new cb7(db7Var, e);
        } catch (cb7 e2) {
            throw e2;
        } catch (OutOfMemoryError e3) {
            throw new cb7(db7Var, e3);
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            throw new cb7(db7Var, e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object C(bq bqVar, short[] sArr, int i, fk1 fk1Var) {
        xb7 xb7Var;
        char c;
        if (fk1Var instanceof xb7) {
            xb7Var = (xb7) fk1Var;
            int i2 = xb7Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xb7Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                xb7Var = new xb7(this, fk1Var);
            }
        }
        Object objX0 = xb7Var.j0;
        jm1 jm1Var = jm1.X;
        int i3 = xb7Var.l0;
        if (i3 == 0) {
            x32.R(objX0);
            px1 px1Var = w32.a;
            yb7 yb7Var = new yb7(i, sArr, null);
            xb7Var.h0 = bqVar;
            xb7Var.i0 = i;
            xb7Var.l0 = 1;
            objX0 = rr5.x0(px1Var, yb7Var, xb7Var);
            c = i;
            if (objX0 != jm1Var) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                x32.R(objX0);
                return objX0;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        char c2 = xb7Var.i0;
        bqVar = xb7Var.h0;
        x32.R(objX0);
        c = c2;
        i00 i00Var = (i00) objX0;
        Iterator it = i00Var.b.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) it.next()).size();
        }
        if (size == 0) {
            return ib7.a;
        }
        g38 g38Var = h0;
        if (g38Var == null) {
            synchronized (this) {
                g38Var = h0;
                if (g38Var == null) {
                    g38Var = new g38(bqVar.c);
                    h0 = g38Var;
                }
            }
        }
        xb7Var.h0 = null;
        xb7Var.i0 = c;
        xb7Var.l0 = 2;
        px1 px1Var2 = w32.a;
        Object objX02 = rr5.x0(mw1.Z, new sg6(i00Var, g38Var, null), xb7Var);
        return objX02 == jm1Var ? jm1Var : objX02;
    }

    public int D(int i, int i2, int i3, int i4) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object F(AuvalysDatabase auvalysDatabase, boolean z, fk1 fk1Var) {
        hn8 hn8Var;
        LocalDate localDate;
        Object dn8Var;
        Object tg7Var;
        if (fk1Var instanceof hn8) {
            hn8Var = (hn8) fk1Var;
            int i = hn8Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hn8Var.l0 = i - Integer.MIN_VALUE;
            } else {
                hn8Var = new hn8(this, fk1Var);
            }
        }
        Object obj = hn8Var.j0;
        Object obj2 = jm1.X;
        int i2 = hn8Var.l0;
        if (i2 == 0) {
            x32.R(obj);
            in8 in8Var = (in8) cn8.c.getValue();
            if (in8Var != null) {
                return new dn8(in8Var.a, in8Var.b());
            }
            LocalDate localDateNow = LocalDate.now();
            dn8 dn8Var2 = G0;
            if (!z && dn8Var2 != null && tt3.o0(I0, localDateNow) && System.currentTimeMillis() - H0 < 60000) {
                return dn8Var2;
            }
            try {
                localDateNow.getClass();
                hn8Var.h0 = localDateNow;
                hn8Var.i0 = dn8Var2;
                hn8Var.l0 = 1;
                Object objT = t(auvalysDatabase, localDateNow, hn8Var);
                if (objT == obj2) {
                    return obj2;
                }
                localDate = localDateNow;
                obj = objT;
                dn8Var = dn8Var2;
            } catch (Throwable th) {
                th = th;
                localDate = localDateNow;
                dn8Var = dn8Var2;
                tg7Var = new tg7(th);
                if (dn8Var == null) {
                }
                if (tg7Var instanceof tg7) {
                }
                dn8 dn8Var3 = (dn8) tg7Var;
                G0 = dn8Var3;
                H0 = System.currentTimeMillis();
                I0 = localDate;
                return dn8Var3;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dn8Var = hn8Var.i0;
            localDate = hn8Var.h0;
            try {
                x32.R(obj);
            } catch (Throwable th2) {
                th = th2;
                tg7Var = new tg7(th);
                if (dn8Var == null) {
                }
                if (tg7Var instanceof tg7) {
                }
                dn8 dn8Var32 = (dn8) tg7Var;
                G0 = dn8Var32;
                H0 = System.currentTimeMillis();
                I0 = localDate;
                return dn8Var32;
            }
        }
        tg7Var = (dn8) obj;
        if (dn8Var == null) {
            dn8Var = new dn8(0, false);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = dn8Var;
        }
        dn8 dn8Var322 = (dn8) tg7Var;
        G0 = dn8Var322;
        H0 = System.currentTimeMillis();
        I0 = localDate;
        return dn8Var322;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02d1, code lost:
    
        if (r10 != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x029a, code lost:
    
        if (r4.q1(r12, r0, r2) == r3) goto L87;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Path cross not found for [B:30:0x007c, B:29:0x007b], limit reached: 101 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02d9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0067 -> B:97:0x02d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:97:0x02d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x008e -> B:97:0x02d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0094 -> B:97:0x02d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f9 -> B:88:0x029d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x02a6 -> B:90:0x02ae). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object H(bq bqVar, JSONObject jSONObject, fk1 fk1Var) {
        wz7 wz7Var;
        int length;
        JSONArray jSONArray;
        yc7 yc7Var;
        int i;
        wz7 wz7Var2;
        bq bqVar2;
        bq bqVar3;
        String str;
        int i2;
        int i3;
        int i4;
        Object tg7Var;
        String str2;
        jm1 jm1Var;
        Throwable thA;
        if (fk1Var instanceof wz7) {
            wz7Var = (wz7) fk1Var;
            int i5 = wz7Var.p0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                wz7Var.p0 = i5 - Integer.MIN_VALUE;
            } else {
                wz7Var = new wz7(this, fk1Var);
            }
        }
        Object obj = wz7Var.n0;
        String str3 = null;
        switch (wz7Var.p0) {
            case 0:
                x32.R(obj);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("prefs");
                if (jSONArrayOptJSONArray == null) {
                    return new Integer(0);
                }
                yc7 yc7Var2 = new yc7();
                length = jSONArrayOptJSONArray.length();
                jSONArray = jSONArrayOptJSONArray;
                yc7Var = yc7Var2;
                i = 0;
                wz7Var2 = wz7Var;
                bqVar2 = bqVar;
                if (i >= length) {
                    return new Integer(yc7Var.X);
                }
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("k");
                    strOptString.getClass();
                    if (strOptString.length() <= 0) {
                        str2 = str3;
                    }
                    if (str2 != null && mg7.b.contains(str2) && !mg7.a.contains(str2) && !ts7.a(str2)) {
                        try {
                        } catch (Throwable th) {
                            bqVar3 = bqVar2;
                            wz7Var = wz7Var2;
                            int i6 = length;
                            int i7 = i;
                            str = str2;
                            length = i6;
                            i4 = i7;
                            tg7Var = new tg7(th);
                        }
                        String strOptString2 = jSONObjectOptJSONObject.optString("t");
                        if (strOptString2 != null) {
                            int iHashCode = strOptString2.hashCode();
                            byte b = 24;
                            jm1 jm1Var2 = jm1.X;
                            switch (iHashCode) {
                                case -891985903:
                                    if (!strOptString2.equals("string")) {
                                        break;
                                    } else {
                                        aj0 aj0Var = bqVar2.e;
                                        gu6 gu6Var = new gu6(str2);
                                        du6 du6Var = new du6(str2, "", new z66(gu6Var, "", b), new bu6(gu6Var, (byte) 2));
                                        String string = jSONObjectOptJSONObject.getString("v");
                                        wz7Var2.h0 = bqVar2;
                                        wz7Var2.i0 = jSONArray;
                                        wz7Var2.j0 = yc7Var;
                                        wz7Var2.k0 = str2;
                                        wz7Var2.l0 = i;
                                        wz7Var2.m0 = length;
                                        wz7Var2.p0 = 5;
                                        jm1Var = jm1Var2;
                                        break;
                                    }
                                case 104431:
                                    if (!strOptString2.equals("int")) {
                                        break;
                                    } else {
                                        aj0 aj0Var2 = bqVar2.e;
                                        gu6 gu6Var2 = new gu6(str2);
                                        du6 du6Var2 = new du6(str2, 0, new z66(gu6Var2, 0, b), new bu6(gu6Var2, (byte) 2));
                                        Integer num = new Integer(jSONObjectOptJSONObject.getInt("v"));
                                        wz7Var2.h0 = bqVar2;
                                        wz7Var2.i0 = jSONArray;
                                        wz7Var2.j0 = yc7Var;
                                        wz7Var2.k0 = str2;
                                        wz7Var2.l0 = i;
                                        wz7Var2.m0 = length;
                                        wz7Var2.p0 = 2;
                                        Object objQ1 = aj0Var2.q1(du6Var2, num, wz7Var2);
                                        jm1Var = jm1Var2;
                                        if (objQ1 == jm1Var) {
                                            return jm1Var;
                                        }
                                        bqVar3 = bqVar2;
                                        wz7Var = wz7Var2;
                                        i3 = length;
                                        i2 = i;
                                        str = str2;
                                        yc7Var.X++;
                                        tg7Var = dj9.a;
                                        int i8 = i2;
                                        length = i3;
                                        i4 = i8;
                                        thA = ug7.a(tg7Var);
                                        if (thA != null) {
                                            wl1.A("setting ", str, " not restored", "AuvalysBackup", thA);
                                        }
                                        i = i4;
                                        wz7Var2 = wz7Var;
                                        bqVar2 = bqVar3;
                                        break;
                                    }
                                case 113762:
                                    jm1Var = jm1Var2;
                                    if (!strOptString2.equals("set")) {
                                        break;
                                    } else {
                                        JSONArray jSONArray2 = jSONObjectOptJSONObject.getJSONArray("v");
                                        aj0 aj0Var3 = bqVar2.e;
                                        le2 le2Var = le2.X;
                                        gu6 gu6Var3 = new gu6(str2);
                                        du6 du6Var3 = new du6(str2, le2Var, new z66(gu6Var3, le2Var, b), new bu6(gu6Var3, (byte) 2));
                                        ps3 ps3VarN0 = v62.n0(0, jSONArray2.length());
                                        ArrayList arrayList = new ArrayList(j81.r0(ps3VarN0, 10));
                                        Iterator it = ps3VarN0.iterator();
                                        while (((os3) it).Z) {
                                            arrayList.add(jSONArray2.getString(((os3) it).nextInt()));
                                        }
                                        Set setX1 = i81.x1(arrayList);
                                        wz7Var2.h0 = bqVar2;
                                        wz7Var2.i0 = jSONArray;
                                        wz7Var2.j0 = yc7Var;
                                        wz7Var2.k0 = str2;
                                        wz7Var2.l0 = i;
                                        wz7Var2.m0 = length;
                                        wz7Var2.p0 = 6;
                                        if (aj0Var3.q1(du6Var3, setX1, wz7Var2) == jm1Var) {
                                            return jm1Var;
                                        }
                                        bqVar3 = bqVar2;
                                        wz7Var = wz7Var2;
                                        i3 = length;
                                        i2 = i;
                                        str = str2;
                                        yc7Var.X++;
                                        tg7Var = dj9.a;
                                        int i82 = i2;
                                        length = i3;
                                        i4 = i82;
                                        thA = ug7.a(tg7Var);
                                        if (thA != null) {
                                        }
                                        i = i4;
                                        wz7Var2 = wz7Var;
                                        bqVar2 = bqVar3;
                                        break;
                                    }
                                case 3029738:
                                    if (!strOptString2.equals("bool")) {
                                        break;
                                    } else {
                                        aj0 aj0Var4 = bqVar2.e;
                                        gu6 gu6Var4 = new gu6(str2);
                                        Boolean bool = Boolean.FALSE;
                                        du6 du6Var4 = new du6(str2, bool, new z66(gu6Var4, bool, b), new bu6(gu6Var4, (byte) 2));
                                        Boolean boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject.getBoolean("v"));
                                        wz7Var2.h0 = bqVar2;
                                        wz7Var2.i0 = jSONArray;
                                        wz7Var2.j0 = yc7Var;
                                        wz7Var2.k0 = str2;
                                        wz7Var2.l0 = i;
                                        wz7Var2.m0 = length;
                                        wz7Var2.p0 = 1;
                                        jm1Var = jm1Var2;
                                        if (aj0Var4.q1(du6Var4, boolValueOf, wz7Var2) == jm1Var) {
                                            return jm1Var;
                                        }
                                        bqVar3 = bqVar2;
                                        wz7Var = wz7Var2;
                                        i3 = length;
                                        i2 = i;
                                        str = str2;
                                        yc7Var.X++;
                                        tg7Var = dj9.a;
                                        int i822 = i2;
                                        length = i3;
                                        i4 = i822;
                                        thA = ug7.a(tg7Var);
                                        if (thA != null) {
                                        }
                                        i = i4;
                                        wz7Var2 = wz7Var;
                                        bqVar2 = bqVar3;
                                        break;
                                    }
                                case 3327612:
                                    if (!strOptString2.equals("long")) {
                                        break;
                                    } else {
                                        aj0 aj0Var5 = bqVar2.e;
                                        gu6 gu6Var5 = new gu6(str2);
                                        du6 du6Var5 = new du6(str2, 0L, new z66(gu6Var5, 0L, b), new bu6(gu6Var5, (byte) 2));
                                        Long l = new Long(jSONObjectOptJSONObject.getLong("v"));
                                        wz7Var2.h0 = bqVar2;
                                        wz7Var2.i0 = jSONArray;
                                        wz7Var2.j0 = yc7Var;
                                        wz7Var2.k0 = str2;
                                        wz7Var2.l0 = i;
                                        wz7Var2.m0 = length;
                                        wz7Var2.p0 = 3;
                                        jm1Var = jm1Var2;
                                        if (aj0Var5.q1(du6Var5, l, wz7Var2) == jm1Var) {
                                            return jm1Var;
                                        }
                                        bqVar3 = bqVar2;
                                        wz7Var = wz7Var2;
                                        i3 = length;
                                        i2 = i;
                                        str = str2;
                                        yc7Var.X++;
                                        tg7Var = dj9.a;
                                        int i8222 = i2;
                                        length = i3;
                                        i4 = i8222;
                                        thA = ug7.a(tg7Var);
                                        if (thA != null) {
                                        }
                                        i = i4;
                                        wz7Var2 = wz7Var;
                                        bqVar2 = bqVar3;
                                        break;
                                    }
                                case 97526364:
                                    if (!strOptString2.equals("float")) {
                                        break;
                                    } else {
                                        aj0 aj0Var6 = bqVar2.e;
                                        gu6 gu6Var6 = new gu6(str2);
                                        Float fValueOf = Float.valueOf(0.0f);
                                        du6 du6Var6 = new du6(str2, fValueOf, new z66(gu6Var6, fValueOf, b), new bu6(gu6Var6, (byte) 2));
                                        Float f = new Float((float) jSONObjectOptJSONObject.getDouble("v"));
                                        wz7Var2.h0 = bqVar2;
                                        wz7Var2.i0 = jSONArray;
                                        wz7Var2.j0 = yc7Var;
                                        wz7Var2.k0 = str2;
                                        wz7Var2.l0 = i;
                                        wz7Var2.m0 = length;
                                        wz7Var2.p0 = 4;
                                        Object objQ12 = aj0Var6.q1(du6Var6, f, wz7Var2);
                                        jm1Var = jm1Var2;
                                        if (objQ12 == jm1Var) {
                                            return jm1Var;
                                        }
                                        bqVar3 = bqVar2;
                                        wz7Var = wz7Var2;
                                        i3 = length;
                                        i2 = i;
                                        str = str2;
                                        yc7Var.X++;
                                        tg7Var = dj9.a;
                                        int i82222 = i2;
                                        length = i3;
                                        i4 = i82222;
                                        thA = ug7.a(tg7Var);
                                        if (thA != null) {
                                        }
                                        i = i4;
                                        wz7Var2 = wz7Var;
                                        bqVar2 = bqVar3;
                                        break;
                                    }
                            }
                        }
                        bqVar3 = bqVar2;
                        wz7Var = wz7Var2;
                        i3 = length;
                        i2 = i;
                        str = str2;
                        tg7Var = dj9.a;
                        int i822222 = i2;
                        length = i3;
                        i4 = i822222;
                        thA = ug7.a(tg7Var);
                        if (thA != null) {
                        }
                        i = i4;
                        wz7Var2 = wz7Var;
                        bqVar2 = bqVar3;
                    }
                }
                i++;
                str3 = null;
                if (i >= length) {
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                i3 = wz7Var.m0;
                i2 = wz7Var.l0;
                str = wz7Var.k0;
                yc7Var = wz7Var.j0;
                jSONArray = wz7Var.i0;
                bqVar3 = wz7Var.h0;
                try {
                    x32.R(obj);
                } catch (Throwable th2) {
                    tg7 tg7Var2 = new tg7(th2);
                    int i9 = i2;
                    length = i3;
                    i4 = i9;
                    tg7Var = tg7Var2;
                }
                yc7Var.X++;
                tg7Var = dj9.a;
                int i8222222 = i2;
                length = i3;
                i4 = i8222222;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                i = i4;
                wz7Var2 = wz7Var;
                bqVar2 = bqVar3;
                i++;
                str3 = null;
                if (i >= length) {
                }
                break;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object K(Context context, bq bqVar, String str, fk1 fk1Var) throws IOException {
        ln7 ln7Var;
        Context context2;
        bq bqVar2;
        String str2;
        File file;
        m62 m62Var;
        Context context3;
        String str3;
        xb8 xb8Var;
        String str4;
        String strI;
        int length;
        int i;
        String strE0;
        String str5;
        Uri uriInsert;
        String str6;
        String str7;
        String str8 = str;
        if (fk1Var instanceof ln7) {
            ln7Var = (ln7) fk1Var;
            int i2 = ln7Var.o0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ln7Var.o0 = i2 - Integer.MIN_VALUE;
            } else {
                ln7Var = new ln7(this, fk1Var);
            }
        }
        Object objD = ln7Var.m0;
        int i3 = ln7Var.o0;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objD);
            l52 l52VarP = bqVar.a().p();
            context2 = context;
            ln7Var.h0 = context2;
            bqVar2 = bqVar;
            ln7Var.i0 = bqVar2;
            ln7Var.j0 = str8;
            ln7Var.o0 = 1;
            objD = l52VarP.d(str8, ln7Var);
            if (objD != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            File file2 = ln7Var.l0;
            m62Var = ln7Var.k0;
            str3 = ln7Var.j0;
            context3 = ln7Var.h0;
            x32.R(objD);
            file = file2;
            xb8Var = (xb8) objD;
            if (xb8Var != null || (str7 = xb8Var.b) == null) {
                str4 = str3;
            } else {
                if (rp8.e0(str7)) {
                    str7 = null;
                }
                if (str7 != null) {
                    str4 = str7;
                }
            }
            String str9 = (xb8Var != null || (str6 = xb8Var.c) == null || rp8.e0(str6)) ? null : str6;
            l62 l62Var = l62.a;
            strI = l62.i(m62Var.j);
            str4.getClass();
            String strN = (str9 != null || rp8.e0(str9)) ? str4 : u06.n(str9, " - ", str4);
            StringBuilder sb = new StringBuilder();
            length = strN.length();
            for (i = 0; i < length; i++) {
                char cCharAt = strN.charAt(i);
                if (rp8.S("\\/:*?\"<>|", cCharAt) || Character.isISOControl(cCharAt)) {
                    cCharAt = '_';
                }
                sb.append(cCharAt);
            }
            strE0 = rp8.E0(rp8.D0(rp8.A0(120, rp8.E0(rp8.D0(sb.toString()).toString(), '.', ' '))).toString(), '.', ' ');
            if (strE0.length() == 0) {
                strE0 = "Auvalys";
            }
            String strN2 = u06.n(strE0, ".", strI);
            switch (strI.hashCode()) {
                case 108272:
                    if (strI.equals("mp3")) {
                        str5 = "audio/mpeg";
                        break;
                    } else {
                        str5 = "audio/mp4";
                        break;
                    }
                case 109967:
                    if (strI.equals("ogg")) {
                        str5 = "audio/ogg";
                        break;
                    }
                    break;
                case 3145576:
                    if (strI.equals("flac")) {
                        str5 = "audio/flac";
                        break;
                    }
                    break;
                case 3645337:
                    if (strI.equals("webm")) {
                        str5 = "audio/webm";
                        break;
                    }
                    break;
            }
            String str10 = str5;
            String strN3 = wl1.n(Environment.DIRECTORY_MUSIC, "/Auvalys");
            ContentResolver contentResolver = context3.getContentResolver();
            Uri contentUri = MediaStore.Audio.Media.getContentUri("external_primary");
            for (hg9 hg9Var : r55.Z(new hg9(contentUri, L(strN2, str10, str4, str9, xb8Var, true, strN3, true), strN3), new hg9(contentUri, L(strN2, str10, str4, str9, xb8Var, true, strN3, false), strN3), new hg9(contentUri, L(strN2, str10, str4, str9, xb8Var, false, strN3, false), strN3), new hg9(MediaStore.Downloads.getContentUri("external_primary"), L(strN2, str10, str4, str9, xb8Var, true, wl1.n(Environment.DIRECTORY_DOWNLOADS, "/Auvalys"), false), wl1.n(Environment.DIRECTORY_DOWNLOADS, "/Auvalys")), new hg9(MediaStore.Downloads.getContentUri("external_primary"), L(strN2, str10, str4, str9, xb8Var, false, wl1.n(Environment.DIRECTORY_DOWNLOADS, "/Auvalys"), false), wl1.n(Environment.DIRECTORY_DOWNLOADS, "/Auvalys")))) {
                Uri uri = (Uri) hg9Var.X;
                ContentValues contentValues = (ContentValues) hg9Var.Y;
                String str11 = (String) hg9Var.Z;
                try {
                    uriInsert = contentResolver.insert(uri, contentValues);
                } catch (Exception e) {
                    String message = e.getMessage();
                    StringBuilder sbO = um2.o("media store refused ", strN2, " in ", str11, ": ");
                    sbO.append(message);
                    Log.i("AuvalysSave", sbO.toString());
                    uriInsert = null;
                }
                if (uriInsert != null) {
                    try {
                        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                        if (outputStreamOpenOutputStream == null) {
                            throw new IOException("no output stream");
                        }
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                l6a.r(fileInputStream, outputStreamOpenOutputStream, 65536);
                                fileInputStream.close();
                                outputStreamOpenOutputStream.close();
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("is_pending", new Integer(0));
                                contentResolver.update(uriInsert, contentValues2, null, null);
                                return str11;
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Exception e2) {
                        Log.w("AuvalysSave", "writing " + strN2 + " failed", e2);
                        try {
                            tt3.q0(contentResolver.delete(uriInsert, null, null));
                            return null;
                        } catch (Throwable unused) {
                            return null;
                        }
                    }
                }
            }
            return null;
        }
        str8 = ln7Var.j0;
        bq bqVar3 = ln7Var.i0;
        Context context4 = ln7Var.h0;
        x32.R(objD);
        bqVar2 = bqVar3;
        context2 = context4;
        m62 m62Var2 = (m62) objD;
        if (m62Var2 != null && tt3.o0(m62Var2.b, "DONE") && (str2 = m62Var2.i) != null) {
            file = new File(str2);
            if (!file.isFile() || file.length() != m62Var2.d) {
                file = null;
            }
            if (file != null) {
                vb8 vb8VarA = bqVar2.a().A();
                ln7Var.h0 = context2;
                ln7Var.i0 = null;
                ln7Var.j0 = str8;
                ln7Var.k0 = m62Var2;
                ln7Var.l0 = file;
                ln7Var.o0 = 2;
                Object objC = vb8VarA.c(str8, ln7Var);
                if (objC != jm1Var) {
                    Context context5 = context2;
                    m62Var = m62Var2;
                    objD = objC;
                    context3 = context5;
                    str3 = str8;
                    xb8Var = (xb8) objD;
                    if (xb8Var != null) {
                        str4 = str3;
                    }
                    if (xb8Var != null) {
                    }
                    l62 l62Var2 = l62.a;
                    strI = l62.i(m62Var.j);
                    str4.getClass();
                    if (str9 != null) {
                    }
                    StringBuilder sb2 = new StringBuilder();
                    length = strN.length();
                    while (i < length) {
                    }
                    strE0 = rp8.E0(rp8.D0(rp8.A0(120, rp8.E0(rp8.D0(sb2.toString()).toString(), '.', ' '))).toString(), '.', ' ');
                    if (strE0.length() == 0) {
                    }
                    String strN22 = u06.n(strE0, ".", strI);
                    switch (strI.hashCode()) {
                        case 108272:
                            break;
                        case 109967:
                            break;
                        case 3145576:
                            break;
                        case 3645337:
                            break;
                    }
                    String str102 = str5;
                    String strN32 = wl1.n(Environment.DIRECTORY_MUSIC, "/Auvalys");
                    ContentResolver contentResolver2 = context3.getContentResolver();
                    Uri contentUri2 = MediaStore.Audio.Media.getContentUri("external_primary");
                    while (r1.hasNext()) {
                    }
                    return null;
                }
                return jm1Var;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object M(bq bqVar, List list, boolean z, fk1 fk1Var) {
        cd8 cd8Var;
        boolean z2;
        if (fk1Var instanceof cd8) {
            cd8Var = (cd8) fk1Var;
            int i = cd8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                cd8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                cd8Var = new cd8(this, fk1Var);
            }
        }
        Object obj = cd8Var.k0;
        int i2 = cd8Var.m0;
        dj9 dj9Var = dj9.a;
        if (i2 == 0) {
            x32.R(obj);
            if (!list.isEmpty()) {
                vb8 vb8VarA = bqVar.a().A();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((xb8) it.next()).a);
                }
                AuvalysDatabase auvalysDatabaseA = bqVar.a();
                dd8 dd8Var = new dd8(jCurrentTimeMillis, null, vb8VarA, arrayList, z);
                cd8Var.h0 = bqVar;
                cd8Var.i0 = list;
                cd8Var.j0 = z;
                cd8Var.m0 = 1;
                Object objT0 = mj7.T0(auvalysDatabaseA, dd8Var, cd8Var);
                jm1 jm1Var = jm1.X;
                if (objT0 == jm1Var) {
                    return jm1Var;
                }
                z2 = z;
            }
            return dj9Var;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z2 = cd8Var.j0;
        list = cd8Var.i0;
        bqVar = cd8Var.h0;
        x32.R(obj);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!n72.I((xb8) obj2)) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList2.isEmpty()) {
            rr5.Y(bqVar.b, null, null, new ed8(arrayList2, z2, null), 3);
            return dj9Var;
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object N(bq bqVar, List list, boolean z, fk1 fk1Var) {
        fd8 fd8Var;
        bq bqVar2;
        ArrayList arrayList;
        boolean z2;
        if (fk1Var instanceof fd8) {
            fd8Var = (fd8) fk1Var;
            int i = fd8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fd8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                fd8Var = new fd8(this, fk1Var);
            }
        }
        Object obj = fd8Var.k0;
        int i2 = fd8Var.m0;
        dj9 dj9Var = dj9.a;
        int i3 = 0;
        if (i2 == 0) {
            x32.R(obj);
            if (!list.isEmpty()) {
                vb8 vb8VarA = bqVar.a().A();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if ((((xb8) obj2).k != null) != z) {
                        arrayList2.add(obj2);
                    }
                }
                AuvalysDatabase auvalysDatabaseA = bqVar.a();
                gd8 gd8Var = new gd8(jCurrentTimeMillis, null, vb8VarA, arrayList2, z);
                fd8Var.h0 = bqVar;
                fd8Var.i0 = arrayList2;
                fd8Var.j0 = z;
                fd8Var.m0 = 1;
                Object objT0 = mj7.T0(auvalysDatabaseA, gd8Var, fd8Var);
                jm1 jm1Var = jm1.X;
                if (objT0 == jm1Var) {
                    return jm1Var;
                }
                bqVar2 = bqVar;
                arrayList = arrayList2;
                z2 = z;
            }
            return dj9Var;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z2 = fd8Var.j0;
        arrayList = fd8Var.i0;
        bq bqVar3 = fd8Var.h0;
        x32.R(obj);
        bqVar2 = bqVar3;
        ek1 ek1Var = null;
        if (z2) {
            Context context = bqVar2.a;
            ArrayList arrayList3 = new ArrayList(j81.r0(arrayList, 10));
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj3 = arrayList.get(i4);
                i4++;
                arrayList3.add(((xb8) obj3).a);
            }
            context.getClass();
            l62 l62Var = l62.a;
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                String str = (String) obj4;
                if (str == null || !zp8.N(str, "local:", false)) {
                    arrayList4.add(obj4);
                }
            }
            if (!arrayList4.isEmpty()) {
                ck1 ck1Var = bqVar2.b;
                px1 px1Var = w32.a;
                rr5.Y(ck1Var, mw1.Z, null, new as(bqVar2, context, arrayList4, ek1Var, (byte) 12), 2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj5 = arrayList.get(i6);
            i6++;
            if (!n72.I((xb8) obj5)) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList(j81.r0(arrayList5, 10));
        int size4 = arrayList5.size();
        while (i3 < size4) {
            Object obj6 = arrayList5.get(i3);
            i3++;
            arrayList6.add(((xb8) obj6).a);
        }
        if (!arrayList6.isEmpty()) {
            rr5.Y(bqVar2.b, null, null, new h04(arrayList6, z2, null), 3);
            return dj9Var;
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object O(Context context, Bitmap bitmap, String str, fk1 fk1Var) {
        k18 k18Var;
        Context context2;
        Bitmap bitmap2;
        if (fk1Var instanceof k18) {
            k18Var = (k18) fk1Var;
            int i = k18Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k18Var.l0 = i - Integer.MIN_VALUE;
            } else {
                k18Var = new k18(this, fk1Var);
            }
        }
        Object objX0 = k18Var.j0;
        int i2 = k18Var.l0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            ht6 ht6Var = new ht6(context, bitmap, str, ek1Var, (byte) 8, false);
            k18Var.h0 = context;
            k18Var.i0 = bitmap;
            k18Var.l0 = 1;
            objX0 = rr5.x0(mw1Var, ht6Var, k18Var);
            if (objX0 != jm1Var) {
                context2 = context;
                bitmap2 = bitmap;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objX0);
                return objX0;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bitmap2 = k18Var.i0;
        context2 = k18Var.h0;
        x32.R(objX0);
        Uri uri = (Uri) objX0;
        bitmap2.recycle();
        if (uri == null) {
            return Boolean.FALSE;
        }
        px1 px1Var2 = w32.a;
        q83 q83Var = q55.a;
        c70 c70Var = new c70(context2, uri, ek1Var, (byte) 4);
        k18Var.h0 = null;
        k18Var.i0 = null;
        k18Var.l0 = 2;
        Object objX02 = rr5.x0(q83Var, c70Var, k18Var);
        return objX02 == jm1Var ? jm1Var : objX02;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object P(Context context, String str, String str2, String str3, fk1 fk1Var) {
        l18 l18Var;
        if (fk1Var instanceof l18) {
            l18Var = (l18) fk1Var;
            int i = l18Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l18Var.k0 = i - Integer.MIN_VALUE;
            } else {
                l18Var = new l18(this, fk1Var);
            }
        }
        Object objX0 = l18Var.i0;
        int i2 = l18Var.k0;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            l18Var.h0 = context;
            l18Var.k0 = 1;
            objX0 = rr5.x0(w32.a, new zq0(context, str, str2, str3, null), l18Var);
            if (objX0 != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objX0);
                return objX0;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        context = l18Var.h0;
        x32.R(objX0);
        Bitmap bitmap = (Bitmap) objX0;
        if (bitmap == null) {
            return Boolean.FALSE;
        }
        l18Var.h0 = null;
        l18Var.k0 = 2;
        Object objO = O(context, bitmap, "Auvalys-Song", l18Var);
        return objO == obj ? obj : objO;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object R(bq bqVar, oc9 oc9Var, fk1 fk1Var) {
        hd8 hd8Var;
        if (fk1Var instanceof hd8) {
            hd8Var = (hd8) fk1Var;
            int i = hd8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hd8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                hd8Var = new hd8(this, fk1Var);
            }
        }
        Object objQ = hd8Var.h0;
        int i2 = hd8Var.j0;
        if (i2 == 0) {
            x32.R(objQ);
            List listY = r55.Y(oc9Var);
            hd8Var.j0 = 1;
            objQ = Q(bqVar, listY, hd8Var);
            jm1 jm1Var = jm1.X;
            if (objQ == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objQ);
        }
        return i81.J0((List) objQ);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00da A[Catch: all -> 0x00e0, TryCatch #1 {all -> 0x00e0, blocks: (B:52:0x00c9, B:54:0x00da, B:57:0x00e3, B:59:0x00ed, B:60:0x0100, B:62:0x0106, B:64:0x012a, B:66:0x0134, B:68:0x0149, B:69:0x0160, B:71:0x0166, B:72:0x0189, B:75:0x01a7, B:76:0x01ae), top: B:83:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ed A[Catch: all -> 0x00e0, TryCatch #1 {all -> 0x00e0, blocks: (B:52:0x00c9, B:54:0x00da, B:57:0x00e3, B:59:0x00ed, B:60:0x0100, B:62:0x0106, B:64:0x012a, B:66:0x0134, B:68:0x0149, B:69:0x0160, B:71:0x0166, B:72:0x0189, B:75:0x01a7, B:76:0x01ae), top: B:83:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a7 A[Catch: all -> 0x00e0, TRY_ENTER, TryCatch #1 {all -> 0x00e0, blocks: (B:52:0x00c9, B:54:0x00da, B:57:0x00e3, B:59:0x00ed, B:60:0x0100, B:62:0x0106, B:64:0x012a, B:66:0x0134, B:68:0x0149, B:69:0x0160, B:71:0x0166, B:72:0x0189, B:75:0x01a7, B:76:0x01ae), top: B:83:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object U(bq bqVar, File file, fk1 fk1Var) throws IOException {
        dn7 dn7Var;
        Object tg7Var;
        Context context;
        Throwable th;
        n85 n85Var;
        Object tg7Var2;
        File file2;
        File databasePath;
        if (fk1Var instanceof dn7) {
            dn7Var = (dn7) fk1Var;
            int i = dn7Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                dn7Var.l0 = i - Integer.MIN_VALUE;
            } else {
                dn7Var = new dn7(this, fk1Var);
            }
        }
        Object obj = dn7Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = dn7Var.l0;
        try {
            if (i2 == 0) {
                x32.R(obj);
                Context context2 = bqVar.a;
                try {
                    Cursor cursorW = bqVar.a().f().S().w("PRAGMA wal_checkpoint(FULL)");
                    try {
                        boolean zMoveToFirst = cursorW.moveToFirst();
                        cursorW.close();
                        tg7Var = Boolean.valueOf(zMoveToFirst);
                    } finally {
                    }
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("AuvalysSync", "checkpoint failed: ".concat(thA.getClass().getSimpleName()));
                }
                try {
                    n85Var = hl8.a;
                } catch (Throwable th3) {
                    context = context2;
                    th = th3;
                    tg7Var2 = new tg7(th);
                    Map map = (Map) (tg7Var2 instanceof tg7 ? null : tg7Var2);
                    ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file), 8192));
                    file2 = new File(context.getFilesDir(), "datastore/settings.preferences_pb");
                    if (file2.isFile()) {
                    }
                    databasePath = context.getDatabasePath("auvalys.db");
                    if (databasePath.isFile()) {
                    }
                }
                if (n85Var == null) {
                    context = context2;
                    tg7Var2 = null;
                    Map map2 = (Map) (tg7Var2 instanceof tg7 ? null : tg7Var2);
                    ZipOutputStream zipOutputStream2 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file), 8192));
                    file2 = new File(context.getFilesDir(), "datastore/settings.preferences_pb");
                    if (file2.isFile()) {
                        E(zipOutputStream2, "settings.preferences_pb", file2);
                    }
                    databasePath = context.getDatabasePath("auvalys.db");
                    if (databasePath.isFile()) {
                        throw new IllegalStateException("no database");
                    }
                    E(zipOutputStream2, "auvalys.db", databasePath);
                    for (String str : r55.Z("-wal", "-shm")) {
                        File file3 = new File(databasePath.getPath() + str);
                        if (file3.isFile() && file3.length() > 0) {
                            E(zipOutputStream2, "auvalys.db" + str, file3);
                        }
                    }
                    if (map2 != null) {
                        zipOutputStream2.putNextEntry(new ZipEntry("artist_name_aliases.json"));
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map2.entrySet()) {
                            String str2 = (String) entry.getKey();
                            String str3 = (String) entry.getValue();
                            str2.getClass();
                            c44 c44VarB = i34.b(str3);
                            c44VarB.getClass();
                        }
                        byte[] bytes = new x34(linkedHashMap).toString().getBytes(cx0.a);
                        bytes.getClass();
                        zipOutputStream2.write(bytes);
                        zipOutputStream2.closeEntry();
                    }
                    zipOutputStream2.close();
                    return dj9.a;
                }
                dn7Var.h0 = file;
                dn7Var.i0 = context2;
                dn7Var.l0 = 1;
                du6 du6Var = zt.a;
                Map mapB = zt.b((aj0) n85Var.Y);
                if (mapB == jm1Var) {
                    return jm1Var;
                }
                context = context2;
                obj = mapB;
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                context = dn7Var.i0;
                file = dn7Var.h0;
                try {
                    x32.R(obj);
                } catch (Throwable th4) {
                    th = th4;
                    tg7Var2 = new tg7(th);
                    Map map22 = (Map) (tg7Var2 instanceof tg7 ? null : tg7Var2);
                    ZipOutputStream zipOutputStream22 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file), 8192));
                    file2 = new File(context.getFilesDir(), "datastore/settings.preferences_pb");
                    if (file2.isFile()) {
                    }
                    databasePath = context.getDatabasePath("auvalys.db");
                    if (databasePath.isFile()) {
                    }
                }
            }
            file2 = new File(context.getFilesDir(), "datastore/settings.preferences_pb");
            if (file2.isFile()) {
            }
            databasePath = context.getDatabasePath("auvalys.db");
            if (databasePath.isFile()) {
            }
        } finally {
        }
        tg7Var2 = (Map) obj;
        Map map222 = (Map) (tg7Var2 instanceof tg7 ? null : tg7Var2);
        ZipOutputStream zipOutputStream222 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file), 8192));
    }

    @Override // defpackage.n57
    public float c(float f) {
        switch (this.X) {
            case 0:
                double d = f;
                return (float) (d < 0.031248d ? d / 16.0d : o42.r0(d, 1.8d));
            default:
                double d2 = f;
                return (float) (d2 <= 0.04045d ? d2 / 12.92d : o42.r0((d2 + 0.055d) / 1.055d, 2.4d));
        }
    }

    @Override // defpackage.n57
    public float d(float f) {
        switch (this.X) {
            case 0:
                double d = f;
                return (float) (d < 0.001953d ? d * 16.0d : o42.r0(d, 0.5555555555555556d));
            default:
                double d2 = f;
                return (float) (d2 <= 0.0031308d ? d2 * 12.92d : (o42.r0(d2, 0.4166666666666667d) * 1.055d) - 0.055d);
        }
    }

    @Override // defpackage.n98
    public boolean e(Object obj, Object obj2) {
        switch (this.X) {
            case 3:
                return obj == obj2;
            default:
                return tt3.o0(obj, obj2);
        }
    }

    @Override // defpackage.us8
    public Surface f() {
        return null;
    }

    @Override // defpackage.us8
    public boolean g(us8 us8Var) {
        return false;
    }

    public void h(boolean z, boolean z2, aq5 aq5Var, r49 r49Var, p08 p08Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-818661242);
        int i2 = i | (b33Var.h(z) ? 4 : 2) | (b33Var.h(z2) ? 32 : 16) | (b33Var.g(aq5Var) ? 256 : 128) | (b33Var.g(r49Var) ? 16384 : 8192) | (b33Var.g(p08Var) ? 131072 : 65536);
        if (b33Var.S(i2 & 1, (38347923 & i2) != 38347922)) {
            b33Var.X();
            if ((i & 1) != 0 && !b33Var.B()) {
                b33Var.V();
            }
            b33Var.r();
            de0.a(y06.L(il5.b, new rm8((Object) p08Var, (Object) new t49(new r84(w58.a(r49Var.a(z, z2, ((Boolean) o42.M(aq5Var, b33Var, (i2 >> 6) & 14).getValue()).booleanValue()), d6.g0(4, b33Var), null, b33Var, 0, 12), pj8.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 5)), (byte) 10)).c(new fp3(z, z2, aq5Var, r49Var, p08Var)), b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w11(this, z, z2, aq5Var, r49Var, p08Var, i);
        }
    }

    public void i(final String str, final v13 v13Var, final boolean z, final boolean z2, final aq5 aq5Var, final boolean z3, final v13 v13Var2, final v13 v13Var3, final p08 p08Var, final r49 r49Var, x46 x46Var, v13 v13Var4, lf1 lf1Var, final int i) {
        int i2;
        v13 v13Var5;
        boolean z4;
        boolean z5;
        b33 b33Var;
        final x46 x46Var2;
        final v13 v13Var6;
        int i3;
        x46 z46Var;
        int i4;
        v13 v13VarY;
        ce1 ce1Var;
        w57 w57Var = n69.q0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1806980801);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            v13Var5 = v13Var;
            i2 |= b33Var2.i(v13Var5) ? 32 : 16;
        } else {
            v13Var5 = v13Var;
        }
        if ((i & 384) == 0) {
            z4 = z;
            i2 |= b33Var2.h(z4) ? 256 : 128;
        } else {
            z4 = z;
        }
        if ((i & 3072) == 0) {
            z5 = z2;
            i2 |= b33Var2.h(z5) ? 2048 : 1024;
        } else {
            z5 = z2;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var2.g(w57Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var2.g(aq5Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= b33Var2.h(z3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= b33Var2.i(v13Var2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= b33Var2.i(v13Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= b33Var2.i(null) ? 536870912 : 268435456;
        }
        int i5 = 100663296 | (b33Var2.i(null) ? 4 : 2) | (b33Var2.i(null) ? 32 : 16) | (b33Var2.i(null) ? 256 : 128) | (b33Var2.i(null) ? 2048 : 1024) | (b33Var2.g(p08Var) ? 16384 : 8192) | (b33Var2.g(r49Var) ? 131072 : 65536) | 13107200;
        if (b33Var2.S(i2 & 1, ((i2 & 306783379) == 306783378 && (38347923 & i5) == 38347922) ? false : true)) {
            b33Var2.X();
            if ((i & 1) == 0 || b33Var2.B()) {
                if (v13Var2 == null) {
                    i3 = -3670017;
                    z46Var = new z46(16.0f, 16.0f, 16.0f, 16.0f);
                } else {
                    i3 = -3670017;
                    z46Var = new z46(16.0f, 8.0f, 16.0f, 8.0f);
                }
                i4 = i5 & i3;
                v13VarY = rw.Y(417908150, new uq(z4, z3, aq5Var, r49Var, p08Var), b33Var2);
            } else {
                b33Var2.V();
                i4 = i5 & (-3670017);
                z46Var = x46Var;
                v13VarY = v13Var4;
            }
            b33Var2.r();
            boolean z6 = ((i2 & 14) == 4) | ((i2 & 57344) == 16384);
            Object objP = b33Var2.P();
            if (z6 || objP == kf1.a) {
                objP = new wd9(new cp(str), fy5.a);
                b33Var2.k0(objP);
            }
            String str2 = ((wd9) objP).a.Y;
            l59 l59Var = new l59();
            if (v13Var2 == null) {
                b33Var2.b0(-1353189719);
                b33Var2.q(false);
                ce1Var = null;
            } else {
                b33Var2.b0(-1353189718);
                ce1 ce1VarY = rw.Y(1243762560, new sh5(v13Var2, (byte) 3), b33Var2);
                b33Var2.q(false);
                ce1Var = ce1VarY;
            }
            int i6 = i2 >> 12;
            int i7 = i4 << 18;
            b33Var = b33Var2;
            x46 x46Var3 = z46Var;
            nl8.a(str2, v13Var5, l59Var, ce1Var, v13Var3, z5, z, z3, aq5Var, x46Var3, r49Var, v13VarY, b33Var, (i2 & 112) | (57344 & i6) | (i6 & 458752) | (3670016 & i7) | (29360128 & i7) | (234881024 & i7) | (i7 & 1879048192), ((i2 >> 9) & 14) | ((i2 >> 3) & 112) | (i6 & 896) | ((i2 >> 6) & 7168) | (i4 & 458752) | 1572864);
            x46Var2 = x46Var3;
            v13Var6 = v13VarY;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            x46Var2 = x46Var;
            v13Var6 = v13Var4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: s49
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    this.X.i(str, v13Var, z, z2, aq5Var, z3, v13Var2, v13Var3, p08Var, r49Var, x46Var2, v13Var6, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public void j(Drawable drawable, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(257732500);
        int i2 = (b33Var.i(drawable) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            ll5 ll5VarM = l68.m(il5.b, xj1.e);
            boolean zI = b33Var.i(drawable);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new gs7((Object) drawable, (byte) 17);
                b33Var.k0(objP);
            }
            de0.a(y06.K(ll5VarM, (h13) objP), b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) this, (Object) drawable, i, (byte) 16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019a A[EDGE_INSN: B:88:0x019a->B:89:0x019b BREAK  A[LOOP:3: B:80:0x017d->B:118:?]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k(wp7 wp7Var, ArrayList arrayList, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        bq bqVar;
        boolean z;
        boolean z2;
        boolean z3;
        Object objP;
        wp7 wp7Var2 = wp7Var;
        wp7Var2.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1860510030);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? b33Var.g(wp7Var2) : b33Var.i(wp7Var2) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(arrayList) : b33Var.i(arrayList) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(f13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(f13Var2) ? 2048 : 1024;
        }
        int i3 = i2;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            bq bqVar2 = wp7Var2.a;
            Context context = (Context) b33Var.k(ch.b);
            pj8 pj8VarO0 = o42.o0(bqVar2, b33Var);
            ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                arrayList2.add(((oc9) obj).a);
            }
            boolean zG = b33Var.g(arrayList2);
            Object objP2 = b33Var.P();
            Object obj2 = kf1.a;
            if (zG || objP2 == obj2) {
                vb8 vb8VarA = bqVar2.a().A();
                List listM1 = i81.m1(arrayList2, 900);
                vb8VarA.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM song WHERE id IN (");
                bqVar = bqVar2;
                objP2 = t32.r(vb8VarA.a, new String[]{"song"}, new z5(fo0.q(listM1, sb, ")"), listM1, (byte) 14));
                b33Var.k0(objP2);
            } else {
                bqVar = bqVar2;
            }
            List list = (List) m52.m((js2) objP2, ge2.X, b33Var, 48, 6).getValue();
            int iG0 = r65.g0(j81.r0(list, 10));
            if (iG0 < 16) {
                iG0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
            for (Object obj3 : list) {
                linkedHashMap.put(((xb8) obj3).a, obj3);
            }
            if (arrayList.isEmpty()) {
                z = false;
                if (arrayList.isEmpty()) {
                    z2 = false;
                    String strH = un9.h(R.plurals.library_n_songs, arrayList.size(), new Object[]{Integer.valueOf(arrayList.size())}, b33Var);
                    z3 = ((i3 & 896) != 256) | ((i3 & 7168) != 2048);
                    objP = b33Var.P();
                    if (!z3 || objP == obj2) {
                        objP = new az3(f13Var, f13Var2, (byte) 10);
                        b33Var.k0(objP);
                    }
                    f13 f13Var3 = (f13) objP;
                    wp7Var2 = wp7Var;
                    e32.d(wp7Var2, f13Var3, rw.Y(-1596430291, new dp1(f13Var, context, wp7Var, arrayList, f13Var2, bqVar, z2, z, strH, arrayList2, pj8VarO0), b33Var), b33Var, 392 | (i3 & 14));
                } else {
                    if (!arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj4 = arrayList.get(i5);
                            i5++;
                            xb8 xb8Var = (xb8) linkedHashMap.get(((oc9) obj4).a);
                            if ((xb8Var != null ? xb8Var.l : null) == null) {
                                z2 = false;
                                break;
                            }
                        }
                    }
                    z2 = true;
                    String strH2 = un9.h(R.plurals.library_n_songs, arrayList.size(), new Object[]{Integer.valueOf(arrayList.size())}, b33Var);
                    z3 = ((i3 & 896) != 256) | ((i3 & 7168) != 2048);
                    objP = b33Var.P();
                    if (!z3) {
                        objP = new az3(f13Var, f13Var2, (byte) 10);
                        b33Var.k0(objP);
                        f13 f13Var32 = (f13) objP;
                        wp7Var2 = wp7Var;
                        e32.d(wp7Var2, f13Var32, rw.Y(-1596430291, new dp1(f13Var, context, wp7Var, arrayList, f13Var2, bqVar, z2, z, strH2, arrayList2, pj8VarO0), b33Var), b33Var, 392 | (i3 & 14));
                    }
                }
            } else {
                if (!arrayList.isEmpty()) {
                    int size3 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj5 = arrayList.get(i6);
                        i6++;
                        xb8 xb8Var2 = (xb8) linkedHashMap.get(((oc9) obj5).a);
                        if ((xb8Var2 != null ? xb8Var2.k : null) == null) {
                            z = false;
                            break;
                        }
                    }
                }
                z = true;
                if (arrayList.isEmpty()) {
                }
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new sb(this, wp7Var2, arrayList, f13Var, f13Var2, i, (byte) 9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01eb A[EDGE_INSN: B:120:0x01eb->B:121:0x01ec BREAK  A[LOOP:4: B:115:0x01da->B:201:?]] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0304  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m(final wp7 wp7Var, final ArrayList arrayList, final jv7 jv7Var, final String str, final List list, final List list2, final f13 f13Var, final f13 f13Var2, lf1 lf1Var, final int i) {
        int i2;
        b33 b33Var;
        zb7 zb7VarU;
        v13 v13Var;
        boolean z;
        final boolean z2;
        Object objP;
        final zq5 zq5Var;
        Object dkVar;
        ArrayList arrayList2;
        int i3;
        jv7Var.getClass();
        list.getClass();
        list2.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1987764153);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(wp7Var) : b33Var2.i(wp7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var2.g(arrayList) : b33Var2.i(arrayList) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.e(jv7Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? b33Var2.g(list) : b33Var2.i(list) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? b33Var2.g(list2) : b33Var2.i(list2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= b33Var2.i(f13Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= b33Var2.i(f13Var2) ? 8388608 : 4194304;
        }
        int i4 = i2;
        if (b33Var2.S(i4 & 1, (i4 & 4793491) != 4793490)) {
            final bq bqVar = wp7Var.a;
            Context context = (Context) b33Var2.k(ch.b);
            final pj8 pj8VarO0 = o42.o0(bqVar, b33Var2);
            Object objP2 = b33Var2.P();
            Object obj = kf1.a;
            if (objP2 == obj) {
                objP2 = n62.N(null);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            g76 g76Var = (g76) zq5Var2.getValue();
            if (g76Var == null) {
                b33Var2.b0(-1526711438);
                b33Var2.q(false);
                ArrayList arrayList3 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    arrayList3.add(n72.d0((xb8) obj2));
                }
                final ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Context context2 = context;
                    Object obj3 = arrayList.get(i6);
                    i6++;
                    ArrayList arrayList5 = arrayList3;
                    String str2 = ((xb8) obj3).a;
                    zq5 zq5Var3 = zq5Var2;
                    if (str2 != null) {
                        i3 = size2;
                        if (zp8.N(str2, "local:", false)) {
                        }
                        context = context2;
                        arrayList3 = arrayList5;
                        zq5Var2 = zq5Var3;
                        size2 = i3;
                    } else {
                        i3 = size2;
                    }
                    arrayList4.add(obj3);
                    context = context2;
                    arrayList3 = arrayList5;
                    zq5Var2 = zq5Var3;
                    size2 = i3;
                }
                final Context context3 = context;
                final ArrayList arrayList6 = arrayList3;
                zq5 zq5Var4 = zq5Var2;
                final ArrayList arrayList7 = new ArrayList(j81.r0(arrayList4, 10));
                int size3 = arrayList4.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj4 = arrayList4.get(i7);
                    i7++;
                    arrayList7.add(((xb8) obj4).a);
                }
                if (arrayList.isEmpty()) {
                    z = false;
                    if (arrayList.isEmpty()) {
                        z2 = false;
                        final String strH = un9.h(R.plurals.library_n_songs, arrayList.size(), new Object[]{Integer.valueOf(arrayList.size())}, b33Var2);
                        objP = b33Var2.P();
                        if (objP == obj) {
                            objP = n62.N(Boolean.FALSE);
                            b33Var2.k0(objP);
                        }
                        zq5Var = (zq5) objP;
                        if (((Boolean) zq5Var.getValue()).booleanValue()) {
                            b33Var2.b0(-1524914615);
                            b33Var2.q(false);
                            boolean z3 = ((i4 & 3670016) == 1048576) | ((i4 & 29360128) == 8388608);
                            Object objP3 = b33Var2.P();
                            if (z3 || objP3 == obj) {
                                objP3 = new az3(f13Var, f13Var2, (byte) 9);
                                b33Var2.k0(objP3);
                            }
                            final boolean z4 = z;
                            b33Var = b33Var2;
                            e32.d(wp7Var, (f13) objP3, rw.Y(-260380962, new x13() { // from class: aw7
                                @Override // defpackage.x13
                                public final Object d(Object obj5, Object obj6, Object obj7) {
                                    final h13 h13Var = (h13) obj5;
                                    lf1 lf1Var2 = (lf1) obj6;
                                    int iIntValue = ((Integer) obj7).intValue();
                                    h13Var.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= ((b33) lf1Var2).i(h13Var) ? 4 : 2;
                                    }
                                    b33 b33Var3 = (b33) lf1Var2;
                                    if (b33Var3.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        final jv7 jv7Var2 = jv7Var;
                                        final ArrayList arrayList8 = arrayList;
                                        final Context context4 = context3;
                                        final wp7 wp7Var2 = wp7Var;
                                        final ArrayList arrayList9 = arrayList6;
                                        final f13 f13Var3 = f13Var;
                                        final f13 f13Var4 = f13Var2;
                                        final List list3 = list2;
                                        final boolean z5 = z2;
                                        final bq bqVar2 = bqVar;
                                        final boolean z6 = z4;
                                        final ArrayList arrayList10 = arrayList7;
                                        final String str3 = strH;
                                        final String str4 = str;
                                        final List list4 = list;
                                        final ArrayList arrayList11 = arrayList4;
                                        final pj8 pj8Var = pj8VarO0;
                                        final zq5 zq5Var5 = zq5Var;
                                        kz7.q(f13Var3, null, rw.Y(-1859531397, new x13() { // from class: vv7
                                            @Override // defpackage.x13
                                            public final Object d(Object obj8, Object obj9, Object obj10) {
                                                Context context5;
                                                f13 f13Var5;
                                                f13 f13Var6;
                                                lf1 lf1Var3 = (lf1) obj9;
                                                int iIntValue2 = ((Integer) obj10).intValue();
                                                ((la1) obj8).getClass();
                                                b33 b33Var4 = (b33) lf1Var3;
                                                if (b33Var4.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                    jv7 jv7Var3 = jv7.h0;
                                                    final jv7 jv7Var4 = jv7Var2;
                                                    final boolean z7 = jv7Var4 == jv7Var3 || jv7Var4 == jv7.i0;
                                                    hl3 hl3Var = tq1.g;
                                                    e86 e86Var = di3.a;
                                                    hl3 hl3VarF = wl1.f(hl3Var, "play");
                                                    String strI = un9.i(R.string.menus_play, b33Var4);
                                                    final ArrayList arrayList12 = arrayList8;
                                                    boolean z8 = !arrayList12.isEmpty();
                                                    Context context6 = context4;
                                                    boolean zI = b33Var4.i(context6);
                                                    final wp7 wp7Var3 = wp7Var2;
                                                    boolean zI2 = zI | b33Var4.i(wp7Var3);
                                                    final ArrayList arrayList13 = arrayList9;
                                                    boolean zI3 = zI2 | b33Var4.i(arrayList13);
                                                    f13 f13Var7 = f13Var3;
                                                    boolean zG = zI3 | b33Var4.g(f13Var7);
                                                    f13 f13Var8 = f13Var4;
                                                    boolean zG2 = zG | b33Var4.g(f13Var8);
                                                    Object objP4 = b33Var4.P();
                                                    zh0 zh0Var = kf1.a;
                                                    if (zG2 || objP4 == zh0Var) {
                                                        objP4 = new xv7(context6, wp7Var3, arrayList13, f13Var7, f13Var8, (byte) 3);
                                                        context5 = context6;
                                                        b33Var4.k0(objP4);
                                                    } else {
                                                        context5 = context6;
                                                    }
                                                    b57 b57Var = new b57(hl3VarF, strI, z8, (f13) objP4, 8);
                                                    hl3 hl3VarF2 = wl1.f(tq1.k, "shuffle");
                                                    String strI2 = un9.i(R.string.menus_shuffle, b33Var4);
                                                    boolean z9 = !arrayList12.isEmpty();
                                                    boolean zI4 = b33Var4.i(context5) | b33Var4.i(wp7Var3) | b33Var4.i(arrayList13) | b33Var4.g(f13Var7) | b33Var4.g(f13Var8);
                                                    Object objP5 = b33Var4.P();
                                                    if (zI4 || objP5 == zh0Var) {
                                                        f13Var5 = f13Var8;
                                                        f13Var6 = f13Var7;
                                                        objP5 = new xv7(context5, wp7Var3, arrayList13, f13Var6, f13Var5, (byte) 4);
                                                        b33Var4.k0(objP5);
                                                    } else {
                                                        f13Var5 = f13Var8;
                                                        f13Var6 = f13Var7;
                                                    }
                                                    b57 b57Var2 = new b57(hl3VarF2, strI2, z9, (f13) objP5, 8);
                                                    hl3 hl3Var2 = cd4.a;
                                                    hl3 hl3VarI = cd4.i();
                                                    String strI3 = un9.i(R.string.menus_add_to_playlist, b33Var4);
                                                    boolean z10 = !arrayList12.isEmpty();
                                                    h13 h13Var2 = h13Var;
                                                    boolean zG3 = b33Var4.g(h13Var2) | b33Var4.i(arrayList12);
                                                    Object objP6 = b33Var4.P();
                                                    if (zG3 || objP6 == zh0Var) {
                                                        objP6 = new sf6(h13Var2, arrayList12, (byte) 28);
                                                        b33Var4.k0(objP6);
                                                    }
                                                    kz7.y(r55.Z(b57Var, b57Var2, new b57(hl3VarI, strI3, z10, (f13) objP6, 8)), 0, b33Var4, 0);
                                                    final List list5 = list3;
                                                    final boolean z11 = z5;
                                                    final bq bqVar3 = bqVar2;
                                                    final boolean z12 = z6;
                                                    final f13 f13Var9 = f13Var6;
                                                    final f13 f13Var10 = f13Var5;
                                                    final Context context7 = context5;
                                                    kz7.m(rw.Y(-1897032544, new x13() { // from class: yv7
                                                        /* JADX WARN: Removed duplicated region for block: B:17:0x0094  */
                                                        @Override // defpackage.x13
                                                        /*
                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                        */
                                                        public final Object d(Object obj11, Object obj12, Object obj13) {
                                                            b33 b33Var5;
                                                            f13 f13Var11;
                                                            Object obj14;
                                                            f13 f13Var12;
                                                            wp7 wp7Var4;
                                                            f13 f13Var13;
                                                            ArrayList arrayList14;
                                                            boolean z13;
                                                            b33 b33Var6;
                                                            Context context8;
                                                            f13 f13Var14;
                                                            bq bqVar4;
                                                            ArrayList arrayList15;
                                                            lf1 lf1Var4 = (lf1) obj12;
                                                            int iIntValue3 = ((Integer) obj13).intValue();
                                                            ((la1) obj11).getClass();
                                                            b33 b33Var7 = (b33) lf1Var4;
                                                            if (b33Var7.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                jv7 jv7Var5 = jv7.i0;
                                                                jv7 jv7Var6 = jv7Var4;
                                                                wp7 wp7Var5 = wp7Var3;
                                                                f13 f13Var15 = f13Var9;
                                                                f13 f13Var16 = f13Var10;
                                                                Object obj15 = kf1.a;
                                                                if (jv7Var6 == jv7Var5) {
                                                                    List list6 = list5;
                                                                    if (list6.isEmpty()) {
                                                                        b33Var5 = b33Var7;
                                                                        f13Var11 = f13Var16;
                                                                        obj14 = obj15;
                                                                        b33Var5.b0(-1316356414);
                                                                        b33Var5.q(false);
                                                                    } else {
                                                                        b33Var7.b0(-1316741775);
                                                                        hl3 hl3Var3 = cd4.a;
                                                                        hl3 hl3VarC = cd4.c();
                                                                        String strI4 = un9.i(R.string.menus_delete, b33Var7);
                                                                        boolean zI5 = b33Var7.i(wp7Var5) | b33Var7.i(list6) | b33Var7.g(f13Var15) | b33Var7.g(f13Var16);
                                                                        Object objP7 = b33Var7.P();
                                                                        if (zI5 || objP7 == obj15) {
                                                                            objP7 = new ii6(wp7Var5, list6, f13Var15, f13Var16);
                                                                            b33Var7.k0(objP7);
                                                                        }
                                                                        obj14 = obj15;
                                                                        f13Var11 = f13Var16;
                                                                        kz7.p(hl3VarC, strI4, null, false, 0L, null, null, true, (f13) objP7, b33Var7, 100663296, 252);
                                                                        b33Var5 = b33Var7;
                                                                        b33Var5.q(false);
                                                                    }
                                                                    boolean z14 = z7;
                                                                    Context context9 = context7;
                                                                    ArrayList arrayList16 = arrayList13;
                                                                    if (z14) {
                                                                        f13Var12 = f13Var11;
                                                                        wp7Var4 = wp7Var5;
                                                                        f13Var13 = f13Var15;
                                                                        arrayList14 = arrayList16;
                                                                        z13 = z14;
                                                                        b33Var6 = b33Var5;
                                                                        context8 = context9;
                                                                        b33Var6.b0(-1316033022);
                                                                        b33Var6.q(false);
                                                                    } else {
                                                                        b33Var5.b0(-1316312673);
                                                                        hl3 hl3VarD = n72.D();
                                                                        e86 e86Var2 = di3.a;
                                                                        hl3 hl3VarD2 = um2.d(hl3VarD, "playlist_play");
                                                                        String strI5 = un9.i(R.string.menus_play_next, b33Var5);
                                                                        boolean zI6 = b33Var5.i(context9) | b33Var5.i(wp7Var5) | b33Var5.i(arrayList16) | b33Var5.g(f13Var15) | b33Var5.g(f13Var11);
                                                                        Object objP8 = b33Var5.P();
                                                                        if (zI6 || objP8 == obj14) {
                                                                            f13 f13Var17 = f13Var11;
                                                                            Object xv7Var = new xv7(context9, wp7Var5, arrayList16, f13Var15, f13Var17, (byte) 5);
                                                                            wp7Var4 = wp7Var5;
                                                                            f13Var13 = f13Var15;
                                                                            f13Var12 = f13Var17;
                                                                            b33Var5.k0(xv7Var);
                                                                            objP8 = xv7Var;
                                                                        } else {
                                                                            f13Var12 = f13Var11;
                                                                            wp7Var4 = wp7Var5;
                                                                            f13Var13 = f13Var15;
                                                                        }
                                                                        z13 = z14;
                                                                        arrayList14 = arrayList16;
                                                                        b33 b33Var8 = b33Var5;
                                                                        context8 = context9;
                                                                        kz7.p(hl3VarD2, strI5, null, false, 0L, null, null, false, (f13) objP8, b33Var8, 0, 508);
                                                                        b33Var6 = b33Var8;
                                                                        b33Var6.q(false);
                                                                    }
                                                                    hl3 hl3Var4 = tq1.n;
                                                                    e86 e86Var3 = di3.a;
                                                                    hl3 hl3VarF3 = wl1.f(hl3Var4, "queue");
                                                                    String strI6 = un9.i(R.string.menus_add_to_queue, b33Var6);
                                                                    boolean zI7 = b33Var6.i(context8) | b33Var6.i(wp7Var4) | b33Var6.i(arrayList14) | b33Var6.g(f13Var13) | b33Var6.g(f13Var12);
                                                                    Object objP9 = b33Var6.P();
                                                                    if (zI7 || objP9 == obj14) {
                                                                        Context context10 = context8;
                                                                        f13 f13Var18 = f13Var12;
                                                                        Object xv7Var2 = new xv7(context10, wp7Var4, arrayList14, f13Var13, f13Var18, (byte) 6);
                                                                        f13Var14 = f13Var18;
                                                                        b33Var6.k0(xv7Var2);
                                                                        objP9 = xv7Var2;
                                                                    } else {
                                                                        f13Var14 = f13Var12;
                                                                    }
                                                                    b33 b33Var9 = b33Var6;
                                                                    kz7.p(hl3VarF3, strI6, null, false, 0L, null, null, false, (f13) objP9, b33Var9, 0, 508);
                                                                    b33 b33Var10 = b33Var9;
                                                                    bq bqVar5 = bqVar3;
                                                                    ArrayList arrayList17 = arrayList12;
                                                                    if (z13) {
                                                                        bqVar4 = bqVar5;
                                                                        arrayList15 = arrayList17;
                                                                        b33Var10.b0(-1315408062);
                                                                        b33Var10.q(false);
                                                                    } else {
                                                                        b33Var10.b0(-1315772281);
                                                                        boolean z15 = z11;
                                                                        hl3 hl3Var5 = z15 ? cd4.v : cd4.w;
                                                                        String strI7 = un9.i(z15 ? R.string.menus_remove_library : R.string.menus_add_library, b33Var10);
                                                                        boolean zI8 = b33Var10.i(bqVar5) | b33Var10.i(arrayList17) | b33Var10.h(z15) | b33Var10.g(f13Var13) | b33Var10.g(f13Var14);
                                                                        Object objP10 = b33Var10.P();
                                                                        if (zI8 || objP10 == obj14) {
                                                                            Object zv7Var = new zv7(bqVar5, arrayList17, z15, f13Var13, f13Var14, (byte) 0);
                                                                            b33Var10.k0(zv7Var);
                                                                            objP10 = zv7Var;
                                                                        }
                                                                        hl3 hl3Var6 = hl3Var5;
                                                                        bqVar4 = bqVar5;
                                                                        arrayList15 = arrayList17;
                                                                        kz7.p(hl3Var6, strI7, null, false, 0L, null, null, false, (f13) objP10, b33Var10, 0, 508);
                                                                        b33Var10 = b33Var10;
                                                                        b33Var10.q(false);
                                                                    }
                                                                    boolean z16 = z12;
                                                                    hl3 hl3Var7 = cd4.a;
                                                                    hl3 hl3VarF4 = z16 ? cd4.f() : cd4.g();
                                                                    String strI8 = un9.i(z16 ? R.string.menus_unlike_all : R.string.menus_like_all, b33Var10);
                                                                    boolean zI9 = b33Var10.i(bqVar4) | b33Var10.h(z16) | b33Var10.i(arrayList15) | b33Var10.g(f13Var13) | b33Var10.g(f13Var14);
                                                                    Object objP11 = b33Var10.P();
                                                                    if (zI9 || objP11 == obj14) {
                                                                        Object zv7Var2 = new zv7(bqVar4, z16, arrayList15, f13Var13, f13Var14);
                                                                        b33Var10.k0(zv7Var2);
                                                                        objP11 = zv7Var2;
                                                                    }
                                                                    kz7.p(hl3VarF4, strI8, null, false, 0L, null, null, false, (f13) objP11, b33Var10, 0, 508);
                                                                }
                                                            } else {
                                                                b33Var7.V();
                                                            }
                                                            return dj9.a;
                                                        }
                                                    }, b33Var4), b33Var4, 6);
                                                    kz7.m(rw.Y(-1824209833, new hz3(arrayList10, wp7Var3, str3, h13Var2, jv7Var4, context7, bqVar3, arrayList12, f13Var6, f13Var5, str4, list4, arrayList11, pj8Var, zq5Var5), b33Var4), b33Var4, 6);
                                                } else {
                                                    b33Var4.V();
                                                }
                                                return dj9.a;
                                            }
                                        }, b33Var3), b33Var3, 384, 2);
                                    } else {
                                        b33Var3.V();
                                    }
                                    return dj9.a;
                                }
                            }, b33Var), b33Var, 392 | (i4 & 14));
                        } else {
                            b33Var2.b0(-1525902523);
                            String strI = un9.i(R.string.menus_delete_uploads, b33Var2);
                            String strI2 = un9.i(R.string.menus_delete, b33Var2);
                            String strI3 = un9.i(R.string.library_cancel, b33Var2);
                            int i8 = i4 & 3670016;
                            int i9 = i4 & 29360128;
                            boolean z5 = (i8 == 1048576) | (i9 == 8388608);
                            Object objP4 = b33Var2.P();
                            if (z5 || objP4 == obj) {
                                objP4 = new i56((Object) zq5Var, (Object) f13Var, (Object) f13Var2, (byte) 19);
                                b33Var2.k0(objP4);
                            }
                            f13 f13Var3 = (f13) objP4;
                            boolean zI = (i8 == 1048576) | b33Var2.i(arrayList4) | ((i4 & 14) == 4 || ((i4 & 8) != 0 && b33Var2.i(wp7Var))) | (i9 == 8388608);
                            Object objP5 = b33Var2.P();
                            if (zI || objP5 == obj) {
                                arrayList2 = arrayList4;
                                dkVar = new dk((Object) arrayList2, (Object) wp7Var, (Object) zq5Var, (Object) zq5Var4, f13Var, (Object) f13Var2, (byte) 15);
                                b33Var2.k0(dkVar);
                            } else {
                                dkVar = objP5;
                                arrayList2 = arrayList4;
                            }
                            v62.f(strI, f13Var3, strI2, false, (f13) dkVar, strI3, false, true, false, null, rw.Y(1807432788, new gk5(arrayList2, (byte) 15), b33Var2), b33Var2, 12582912, 1864);
                            b33Var2.q(false);
                            zb7VarU = b33Var2.u();
                            if (zb7VarU == null) {
                                return;
                            }
                            final byte b = 1;
                            v13Var = new v13(this) { // from class: uv7
                                public final /* synthetic */ s57 Y;

                                {
                                    this.Y = this;
                                }

                                @Override // defpackage.v13
                                public final Object l(Object obj5, Object obj6) {
                                    byte b2 = b;
                                    dj9 dj9Var = dj9.a;
                                    int i10 = i;
                                    switch (b2) {
                                        case 0:
                                            ((Integer) obj6).getClass();
                                            int iT0 = o42.t0(i10 | 1);
                                            this.Y.m(wp7Var, arrayList, jv7Var, str, list, list2, f13Var, f13Var2, (lf1) obj5, iT0);
                                            break;
                                        case 1:
                                            ((Integer) obj6).getClass();
                                            int iT02 = o42.t0(i10 | 1);
                                            this.Y.m(wp7Var, arrayList, jv7Var, str, list, list2, f13Var, f13Var2, (lf1) obj5, iT02);
                                            break;
                                        default:
                                            ((Integer) obj6).getClass();
                                            int iT03 = o42.t0(i10 | 1);
                                            this.Y.m(wp7Var, arrayList, jv7Var, str, list, list2, f13Var, f13Var2, (lf1) obj5, iT03);
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                        }
                    } else {
                        if (!arrayList.isEmpty()) {
                            int size4 = arrayList.size();
                            int i10 = 0;
                            while (i10 < size4) {
                                Object obj5 = arrayList.get(i10);
                                i10++;
                                if (((xb8) obj5).l == null) {
                                    z2 = false;
                                    break;
                                }
                            }
                        }
                        z2 = true;
                        final String strH2 = un9.h(R.plurals.library_n_songs, arrayList.size(), new Object[]{Integer.valueOf(arrayList.size())}, b33Var2);
                        objP = b33Var2.P();
                        if (objP == obj) {
                        }
                        zq5Var = (zq5) objP;
                        if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        }
                    }
                } else {
                    if (!arrayList.isEmpty()) {
                        int size5 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList.get(i11);
                            i11++;
                            if (((xb8) obj6).k == null) {
                                z = false;
                                break;
                            }
                        }
                    }
                    z = true;
                    if (arrayList.isEmpty()) {
                    }
                }
            } else {
                b33Var2.b0(-1526711437);
                int iIntValue = ((Number) g76Var.X).intValue();
                int iIntValue2 = ((Number) g76Var.Y).intValue();
                v62.o(un9.i(R.string.menus_delete_uploads_title, b33Var2), un9.j(R.string.menus_deleting_progress, new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)}, b33Var2), Float.valueOf(iIntValue / (iIntValue2 < 1 ? 1 : iIntValue2)), null, null, b33Var2, 0, 24);
                b33Var2.q(false);
                zb7VarU = b33Var2.u();
                if (zb7VarU == null) {
                    return;
                }
                final byte b2 = 0;
                v13Var = new v13(this) { // from class: uv7
                    public final /* synthetic */ s57 Y;

                    {
                        this.Y = this;
                    }

                    @Override // defpackage.v13
                    public final Object l(Object obj52, Object obj62) {
                        byte b22 = b2;
                        dj9 dj9Var = dj9.a;
                        int i102 = i;
                        switch (b22) {
                            case 0:
                                ((Integer) obj62).getClass();
                                int iT0 = o42.t0(i102 | 1);
                                this.Y.m(wp7Var, arrayList, jv7Var, str, list, list2, f13Var, f13Var2, (lf1) obj52, iT0);
                                break;
                            case 1:
                                ((Integer) obj62).getClass();
                                int iT02 = o42.t0(i102 | 1);
                                this.Y.m(wp7Var, arrayList, jv7Var, str, list, list2, f13Var, f13Var2, (lf1) obj52, iT02);
                                break;
                            default:
                                ((Integer) obj62).getClass();
                                int iT03 = o42.t0(i102 | 1);
                                this.Y.m(wp7Var, arrayList, jv7Var, str, list, list2, f13Var, f13Var2, (lf1) obj52, iT03);
                                break;
                        }
                        return dj9Var;
                    }
                };
            }
            zb7VarU.d = v13Var;
        }
        b33Var = b33Var2;
        b33Var.V();
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b3 = 2;
            v13Var = new v13(this) { // from class: uv7
                public final /* synthetic */ s57 Y;

                {
                    this.Y = this;
                }

                @Override // defpackage.v13
                public final Object l(Object obj52, Object obj62) {
                    byte b22 = b3;
                    dj9 dj9Var = dj9.a;
                    int i102 = i;
                    switch (b22) {
                        case 0:
                            ((Integer) obj62).getClass();
                            int iT0 = o42.t0(i102 | 1);
                            this.Y.m(wp7Var, arrayList, jv7Var, str, list, list2, f13Var, f13Var2, (lf1) obj52, iT0);
                            break;
                        case 1:
                            ((Integer) obj62).getClass();
                            int iT02 = o42.t0(i102 | 1);
                            this.Y.m(wp7Var, arrayList, jv7Var, str, list, list2, f13Var, f13Var2, (lf1) obj52, iT02);
                            break;
                        default:
                            ((Integer) obj62).getClass();
                            int iT03 = o42.t0(i102 | 1);
                            this.Y.m(wp7Var, arrayList, jv7Var, str, list, list2, f13Var, f13Var2, (lf1) obj52, iT03);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (defpackage.rr5.x0(r6, r10, r0) == r4) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(Context context, bq bqVar, xi8 xi8Var, th6 th6Var, fk1 fk1Var) {
        qg7 qg7Var;
        if (fk1Var instanceof qg7) {
            qg7Var = (qg7) fk1Var;
            int i = qg7Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qg7Var.m0 = i - Integer.MIN_VALUE;
            } else {
                qg7Var = new qg7(this, fk1Var);
            }
        }
        Object obj = qg7Var.k0;
        int i2 = qg7Var.m0;
        Object[] objArr = 0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            q83 q83Var = q55.a;
            qd6 qd6Var = new qd6((Object) th6Var, (ek1) (objArr == true ? 1 : 0), (byte) 13);
            qg7Var.h0 = context;
            qg7Var.i0 = bqVar;
            qg7Var.j0 = xi8Var;
            qg7Var.m0 = 1;
            if (rr5.x0(q83Var, qd6Var, qg7Var) != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            context = qg7Var.h0;
            x32.R(obj);
            Context applicationContext = context.getApplicationContext();
            Intent launchIntentForPackage = applicationContext.getPackageManager().getLaunchIntentForPackage(applicationContext.getPackageName());
            new Handler(Looper.getMainLooper()).post(new vl5((Object) (launchIntentForPackage != null ? launchIntentForPackage.getComponent() : null), (Object) applicationContext, (byte) 10));
            return dj9.a;
        }
        xi8Var = qg7Var.j0;
        bqVar = qg7Var.i0;
        context = qg7Var.h0;
        x32.R(obj);
        px1 px1Var2 = w32.a;
        mw1 mw1Var = mw1.Z;
        ji6 ji6Var = new ji6(xi8Var, context, bqVar, (ek1) null);
        qg7Var.h0 = context;
        qg7Var.i0 = null;
        qg7Var.j0 = null;
        qg7Var.m0 = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object q(bq bqVar, String str, fk1 fk1Var) {
        bd8 bd8Var;
        au auVar;
        String str2;
        String str3;
        String str4 = str;
        if (fk1Var instanceof bd8) {
            bd8Var = (bd8) fk1Var;
            int i = bd8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bd8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                bd8Var = new bd8(this, fk1Var);
            }
        }
        Object obj = bd8Var.k0;
        int i2 = bd8Var.m0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            au auVarN = bqVar.a().n();
            bd8Var.h0 = str4;
            bd8Var.i0 = auVarN;
            bd8Var.m0 = 1;
            Object objV = sd0.V(bd8Var, new w5(str4, (byte) 22), auVarN.a, true, false);
            if (objV != jm1Var) {
                auVar = auVarN;
                obj = objV;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str5 = bd8Var.j0;
                x32.R(obj);
                return str5;
            }
            String str6 = bd8Var.j0;
            auVar = bd8Var.i0;
            String str7 = bd8Var.h0;
            x32.R(obj);
            str3 = str6;
            str2 = str7;
            if (obj == null) {
                bu buVar = new bu(str3, str2, null, false, null, System.currentTimeMillis(), false, 92);
                bd8Var.h0 = null;
                bd8Var.i0 = null;
                bd8Var.j0 = str3;
                bd8Var.m0 = 3;
                if (auVar.c(buVar, bd8Var) == jm1Var) {
                    return jm1Var;
                }
            }
            return str3;
        }
        au auVar2 = bd8Var.i0;
        String str8 = bd8Var.h0;
        x32.R(obj);
        auVar = auVar2;
        str4 = str8;
        bu buVar2 = (bu) obj;
        if (buVar2 != null && tt3.o0(buVar2.b, str4)) {
            return buVar2.a;
        }
        String strA = j39.a(str4);
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strA).replaceAll("_");
        strReplaceAll.getClass();
        String strConcat = "local:artist:edit:".concat(strReplaceAll);
        bd8Var.h0 = str4;
        bd8Var.i0 = auVar;
        bd8Var.j0 = strConcat;
        bd8Var.m0 = 2;
        Object objV2 = sd0.V(bd8Var, new w5(strConcat, (byte) 24), auVar.a, true, false);
        if (objV2 != jm1Var) {
            str2 = str4;
            str3 = strConcat;
            obj = objV2;
            if (obj == null) {
            }
            return str3;
        }
        return jm1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b3, code lost:
    
        if (defpackage.mj7.T0(r18, r1, r7) == r10) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object s(bq bqVar, String str, int i, long j, long j2, fk1 fk1Var) {
        lk8 lk8Var;
        bq bqVar2;
        String str2;
        int i2;
        long j3;
        long j4;
        AuvalysDatabase auvalysDatabase;
        if (fk1Var instanceof lk8) {
            lk8Var = (lk8) fk1Var;
            int i3 = lk8Var.p0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lk8Var.p0 = i3 - Integer.MIN_VALUE;
            } else {
                lk8Var = new lk8(this, fk1Var);
            }
        }
        lk8 lk8Var2 = lk8Var;
        Object obj = lk8Var2.n0;
        int i4 = lk8Var2.p0;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            x32.R(obj);
            AuvalysDatabase auvalysDatabaseA = bqVar.a();
            f2a f2aVarG = auvalysDatabaseA.G();
            bqVar2 = bqVar;
            lk8Var2.h0 = bqVar2;
            str2 = str;
            lk8Var2.i0 = str2;
            lk8Var2.j0 = auvalysDatabaseA;
            i2 = i;
            lk8Var2.k0 = i2;
            lk8Var2.l0 = j;
            j3 = j2;
            lk8Var2.m0 = j3;
            lk8Var2.p0 = 1;
            Object objC = f2aVarG.c(j, Long.MAX_VALUE, lk8Var2);
            if (objC != jm1Var) {
                j4 = j;
                auvalysDatabase = auvalysDatabaseA;
                obj = objC;
            }
            return jm1Var;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j5 = lk8Var2.m0;
        j4 = lk8Var2.l0;
        int i5 = lk8Var2.k0;
        auvalysDatabase = lk8Var2.j0;
        String str3 = lk8Var2.i0;
        bq bqVar3 = lk8Var2.h0;
        x32.R(obj);
        str2 = str3;
        bqVar2 = bqVar3;
        j3 = j5;
        i2 = i5;
        AuvalysDatabase auvalysDatabase2 = auvalysDatabase;
        mk8 mk8Var = new mk8(i81.m1((Iterable) obj, 100), auvalysDatabase2, str2, bqVar2, i2, j3, null);
        lk8Var2.h0 = null;
        lk8Var2.i0 = null;
        lk8Var2.j0 = null;
        lk8Var2.k0 = i2;
        lk8Var2.l0 = j4;
        lk8Var2.m0 = j3;
        lk8Var2.p0 = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ee -> B:36:0x00f6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ff -> B:38:0x0100). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object t(AuvalysDatabase auvalysDatabase, LocalDate localDate, fk1 fk1Var) {
        fn8 fn8Var;
        ZoneId zoneIdSystemDefault;
        HashSet hashSet;
        ad7 ad7Var;
        AuvalysDatabase auvalysDatabase2;
        ad7 ad7Var2;
        ad7 ad7Var3;
        boolean z;
        LocalDate localDateMinusDays;
        int i;
        LocalDate localDateMinusDays2 = localDate;
        if (fk1Var instanceof fn8) {
            fn8Var = (fn8) fk1Var;
            int i2 = fn8Var.s0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fn8Var.s0 = i2 - Integer.MIN_VALUE;
            } else {
                fn8Var = new fn8(this, fk1Var);
            }
        }
        fn8 fn8Var2 = fn8Var;
        Object obj = fn8Var2.q0;
        int i3 = fn8Var2.s0;
        LocalDate localDate2 = null;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(obj);
            zoneIdSystemDefault = ZoneId.systemDefault();
            hashSet = new HashSet();
            ad7 ad7Var4 = new ad7();
            LocalDate localDatePlusDays = localDateMinusDays2.plusDays(1L);
            ad7Var4.X = localDatePlusDays;
            ad7 ad7Var5 = new ad7();
            ad7Var5.X = localDatePlusDays.minusDays(45L);
            fn8Var2.h0 = auvalysDatabase;
            fn8Var2.i0 = localDateMinusDays2;
            fn8Var2.j0 = zoneIdSystemDefault;
            fn8Var2.k0 = hashSet;
            fn8Var2.l0 = ad7Var4;
            fn8Var2.m0 = ad7Var5;
            fn8Var2.s0 = 1;
            ad7Var = ad7Var5;
            if (u(ad7Var, zoneIdSystemDefault, ad7Var4, auvalysDatabase, hashSet, fn8Var2) != jm1Var) {
                auvalysDatabase2 = auvalysDatabase;
                ad7Var2 = ad7Var4;
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = fn8Var2.p0;
            z = fn8Var2.o0;
            LocalDate localDate3 = fn8Var2.n0;
            ad7 ad7Var6 = fn8Var2.m0;
            ad7Var3 = fn8Var2.l0;
            HashSet hashSet2 = fn8Var2.k0;
            ZoneId zoneId = fn8Var2.j0;
            AuvalysDatabase auvalysDatabase3 = fn8Var2.h0;
            x32.R(obj);
            AuvalysDatabase auvalysDatabase4 = auvalysDatabase3;
            HashSet hashSet3 = hashSet2;
            auvalysDatabase2 = auvalysDatabase4;
            localDateMinusDays = localDate3;
            ad7Var = ad7Var6;
            zoneIdSystemDefault = zoneId;
            hashSet = hashSet3;
            if (hashSet.contains(localDateMinusDays)) {
                i++;
                localDateMinusDays = localDateMinusDays.minusDays(1L);
                if (i <= 20000) {
                    localDate2 = null;
                    if (!localDateMinusDays.isBefore((ChronoLocalDate) ad7Var.X)) {
                        Object obj2 = ad7Var.X;
                        ad7Var3.X = obj2;
                        ad7Var.X = ((LocalDate) obj2).minusDays(45L);
                        fn8Var2.h0 = auvalysDatabase2;
                        fn8Var2.i0 = localDate2;
                        fn8Var2.j0 = zoneIdSystemDefault;
                        fn8Var2.k0 = hashSet;
                        fn8Var2.l0 = ad7Var3;
                        fn8Var2.m0 = ad7Var;
                        fn8Var2.n0 = localDateMinusDays;
                        fn8Var2.o0 = z;
                        fn8Var2.p0 = i;
                        fn8Var2.s0 = 2;
                        if (u(ad7Var, zoneIdSystemDefault, ad7Var3, auvalysDatabase2, hashSet, fn8Var2) != jm1Var) {
                            ad7 ad7Var7 = ad7Var;
                            localDate3 = localDateMinusDays;
                            auvalysDatabase4 = auvalysDatabase2;
                            hashSet2 = hashSet;
                            zoneId = zoneIdSystemDefault;
                            ad7Var6 = ad7Var7;
                            HashSet hashSet32 = hashSet2;
                            auvalysDatabase2 = auvalysDatabase4;
                            localDateMinusDays = localDate3;
                            ad7Var = ad7Var6;
                            zoneIdSystemDefault = zoneId;
                            hashSet = hashSet32;
                            if (hashSet.contains(localDateMinusDays)) {
                            }
                        }
                        return jm1Var;
                    }
                    if (hashSet.contains(localDateMinusDays)) {
                    }
                }
            }
            return new dn8(i, z);
        }
        ad7 ad7Var8 = fn8Var2.m0;
        ad7Var2 = fn8Var2.l0;
        HashSet hashSet4 = fn8Var2.k0;
        zoneIdSystemDefault = fn8Var2.j0;
        LocalDate localDate4 = fn8Var2.i0;
        auvalysDatabase2 = fn8Var2.h0;
        x32.R(obj);
        hashSet = hashSet4;
        ad7Var = ad7Var8;
        localDateMinusDays2 = localDate4;
        boolean zContains = hashSet.contains(localDateMinusDays2);
        if (!zContains) {
            localDateMinusDays2 = localDateMinusDays2.minusDays(1L);
        }
        if (!hashSet.contains(localDateMinusDays2)) {
            return new dn8(0, false);
        }
        ad7Var3 = ad7Var2;
        z = zContains;
        localDateMinusDays = localDateMinusDays2;
        i = 0;
        if (!localDateMinusDays.isBefore((ChronoLocalDate) ad7Var.X)) {
        }
    }

    public String toString() {
        switch (this.X) {
            case 3:
                return "ReferentialEqualityPolicy";
            case 19:
                return "Start";
            case 25:
                return "StructuralEqualityPolicy";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object w(bq bqVar, fk1 fk1Var) {
        nk8 nk8Var;
        if (fk1Var instanceof nk8) {
            nk8Var = (nk8) fk1Var;
            int i = nk8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                nk8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                nk8Var = new nk8(this, fk1Var);
            }
        }
        Object objX0 = nk8Var.h0;
        int i2 = nk8Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objX0);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            gb gbVar = new gb((Object) bqVar, ek1Var, (byte) 29);
            nk8Var.j0 = 1;
            objX0 = rr5.x0(mw1Var, gbVar, nk8Var);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX0);
        }
        return ((ug7) objX0).X;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object x(bq bqVar, boolean z, fk1 fk1Var) {
        ok8 ok8Var;
        if (fk1Var instanceof ok8) {
            ok8Var = (ok8) fk1Var;
            int i = ok8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ok8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                ok8Var = new ok8(this, fk1Var);
            }
        }
        Object objX0 = ok8Var.h0;
        int i2 = ok8Var.j0;
        if (i2 == 0) {
            x32.R(objX0);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            pk8 pk8Var = new pk8(bqVar, null, z);
            ok8Var.j0 = 1;
            objX0 = rr5.x0(mw1Var, pk8Var, ok8Var);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX0);
        }
        return ((ug7) objX0).X;
    }

    public long y(long j) {
        return -9223372036854775807L;
    }

    public float z(long j) {
        return 1.0f;
    }

    @Override // defpackage.us8
    public void a() {
    }

    @Override // defpackage.us8
    public void b() {
    }
}
