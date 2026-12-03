package defpackage;

import ai.onnxruntime.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.MainActivity;
import com.auvalys.music.feature.update.UpdateService;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class jl8 {
    public static hl3 a;

    public static b15 a(yc8 yc8Var, b15 b15Var) {
        Collection<g76> collection;
        yc8Var.getClass();
        if (b15Var == null) {
            return null;
        }
        List list = b15Var.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!rp8.e0(((k05) obj).a)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < 4) {
            return null;
        }
        if (b15Var.b()) {
            ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                arrayList2.add(Long.valueOf(((k05) obj2).b));
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                ArrayList arrayList3 = new ArrayList();
                Object next = it.next();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    arrayList3.add(new g76(next, next2));
                    next = next2;
                }
                collection = arrayList3;
            } else {
                collection = ge2.X;
            }
            if (!collection.isEmpty()) {
                for (g76 g76Var : collection) {
                    if (((Number) g76Var.Y).longValue() < ((Number) g76Var.X).longValue()) {
                        return null;
                    }
                }
            }
            Long lE = zr8.e(yc8Var);
            if (lE != null && ((Number) i81.R0(arrayList2)).longValue() > lE.longValue() + 2000) {
                return null;
            }
        }
        return b15Var;
    }

    public static boolean b(Context context) {
        Object tg7Var;
        try {
            tg7Var = Boolean.valueOf(new xw5(context).b.areNotificationsEnabled());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object obj = Boolean.FALSE;
        if (tg7Var instanceof tg7) {
            tg7Var = obj;
        }
        return ((Boolean) tg7Var).booleanValue();
    }

    public static sw5 c(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager != null && notificationManager.getNotificationChannel("auvalys_updates") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("auvalys_updates", context.getString(R.string.update_channel), 2);
            notificationChannel.setShowBadge(false);
            notificationChannel.setSound(null, null);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        sw5 sw5Var = new sw5(context, "auvalys_updates");
        sw5Var.u.icon = R.drawable.ic_notification;
        sw5Var.v = true;
        return sw5Var;
    }

    public static final long d() {
        return Thread.currentThread().getId();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e(Context context, fc5 fc5Var) {
        bc5 bc5Var = fc5Var.b;
        if (bc5Var == null) {
            return null;
        }
        String str = bc5Var.b;
        Uri uri = bc5Var.a;
        if (str == null) {
            if (Objects.equals(uri.getScheme(), "content")) {
                return context.getContentResolver().getType(uri);
            }
            String path = uri.getPath();
            if (path == null) {
                return null;
            }
            int iLastIndexOf = path.lastIndexOf(".");
            if (iLastIndexOf >= 0) {
                char c = 1;
                if (iLastIndexOf < path.length() - 1) {
                    String strD1 = s38.d1(path.substring(iLastIndexOf + 1));
                    strD1.getClass();
                    switch (strD1.hashCode()) {
                        case 96870:
                            if (!strD1.equals("arw")) {
                                c = 65535;
                                break;
                            } else {
                                c = 0;
                                break;
                            }
                        case 97669:
                            if (!strD1.equals("bmp")) {
                            }
                            break;
                        case 98723:
                            if (strD1.equals("cr2")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 99453:
                            if (strD1.equals("dib")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 102340:
                            if (strD1.equals("gif")) {
                                c = 4;
                                break;
                            }
                            break;
                        case 104085:
                            if (strD1.equals("ico")) {
                                c = 5;
                                break;
                            }
                            break;
                        case 104430:
                            if (strD1.equals("k25")) {
                                c = 6;
                                break;
                            }
                            break;
                        case 105133:
                            if (strD1.equals("jfi")) {
                                c = 7;
                                break;
                            }
                            break;
                        case 105223:
                            if (strD1.equals("jif")) {
                                c = '\b';
                                break;
                            }
                            break;
                        case 105439:
                            if (strD1.equals("jpe")) {
                                c = '\t';
                                break;
                            }
                            break;
                        case 105441:
                            if (strD1.equals("jpg")) {
                                c = '\n';
                                break;
                            }
                            break;
                        case 111145:
                            if (strD1.equals("png")) {
                                c = 11;
                                break;
                            }
                            break;
                        case 112680:
                            if (strD1.equals("raw")) {
                                c = '\f';
                                break;
                            }
                            break;
                        case 114276:
                            if (strD1.equals("svg")) {
                                c = '\r';
                                break;
                            }
                            break;
                        case 114833:
                            if (strD1.equals("tif")) {
                                c = 14;
                                break;
                            }
                            break;
                        case 3006482:
                            if (strD1.equals("avif")) {
                                c = 15;
                                break;
                            }
                            break;
                        case 3198679:
                            if (strD1.equals("heic")) {
                                c = 16;
                                break;
                            }
                            break;
                        case 3198682:
                            if (strD1.equals("heif")) {
                                c = 17;
                                break;
                            }
                            break;
                        case 3259225:
                            if (strD1.equals("jfif")) {
                                c = 18;
                                break;
                            }
                            break;
                        case 3268712:
                            if (strD1.equals("jpeg")) {
                                c = 19;
                                break;
                            }
                            break;
                        case 3542678:
                            if (strD1.equals("svgz")) {
                                c = 20;
                                break;
                            }
                            break;
                        case 3559925:
                            if (strD1.equals("tiff")) {
                                c = 21;
                                break;
                            }
                            break;
                        case 3645340:
                            if (strD1.equals("webp")) {
                                c = 22;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 2:
                        case 6:
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            return "image/raw";
                        case 1:
                        case 3:
                            return "image/bmp";
                        case 4:
                            return "image/gif";
                        case 5:
                            return "image/x-icon";
                        case 7:
                        case '\b':
                        case '\t':
                        case DictionaryEntry.BASE_FORM /* 10 */:
                        case 18:
                        case 19:
                            return "image/jpeg";
                        case DictionaryEntry.READING /* 11 */:
                            return "image/png";
                        case '\r':
                        case 20:
                            return "image/svg+xml";
                        case 14:
                        case 21:
                            return "image/tiff";
                        case 15:
                            return "image/avif";
                        case 16:
                            return "image/heic";
                        case 17:
                            return "image/heif";
                        case 22:
                            return "image/webp";
                        default:
                            return null;
                    }
                }
            }
        }
        return str;
    }

    public static int f(String str) {
        int iF = tj5.f(str);
        if (iF == 4) {
            return 2;
        }
        return iF;
    }

    public static final hl3 g() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Sync", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(12.0f, 4.0f, 12.0f, 2.21f);
        w86VarG.e(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        w86VarG.i(-2.8f, 2.79f);
        w86VarG.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        w86VarG.i(2.79f, 2.79f);
        w86VarG.e(0.32f, 0.31f, 0.86f, 0.09f, 0.86f, -0.36f);
        w86VarG.h(12.0f, 6.0f);
        w86VarG.e(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        w86VarG.e(0.0f, 0.79f, -0.15f, 1.56f, -0.44f, 2.25f);
        w86VarG.e(-0.15f, 0.36f, -0.04f, 0.77f, 0.23f, 1.04f);
        w86VarG.e(0.51f, 0.51f, 1.37f, 0.33f, 1.64f, -0.34f);
        w86VarG.e(0.37f, -0.91f, 0.57f, -1.91f, 0.57f, -2.95f);
        w86VarG.e(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        w86VarG.c();
        w86VarG.j(12.0f, 18.0f);
        w86VarG.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        w86VarG.e(0.0f, -0.79f, 0.15f, -1.56f, 0.44f, -2.25f);
        w86VarG.e(0.15f, -0.36f, 0.04f, -0.77f, -0.23f, -1.04f);
        w86VarG.e(-0.51f, -0.51f, -1.37f, -0.33f, -1.64f, 0.34f);
        w86VarG.d(4.2f, 9.96f, 4.0f, 10.96f, 4.0f, 12.0f);
        w86VarG.e(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        w86VarG.n(1.79f);
        w86VarG.e(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        w86VarG.i(2.79f, -2.79f);
        w86VarG.e(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        w86VarG.i(-2.79f, -2.79f);
        w86VarG.e(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
        w86VarG.h(12.0f, 18.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static float h(jx2 jx2Var, fm3 fm3Var) {
        int i = jx2Var.A;
        int i2 = jx2Var.w;
        int i3 = jx2Var.v;
        int i4 = i % 180;
        int i5 = i4 == 0 ? i3 : i2;
        int i6 = i4 == 0 ? i2 : i3;
        float f = 0.0f;
        for (int i7 = 0; i7 < fm3Var.size(); i7++) {
            cd2 cd2Var = (cd2) fm3Var.get(i7);
            if (!(cd2Var instanceof y33)) {
                return -1.0f;
            }
            y33 y33Var = (y33) cd2Var;
            if (cd2Var instanceof ap7) {
                float f2 = ((ap7) cd2Var).a;
                if (f2 % 90.0f != 0.0f) {
                    return -1.0f;
                }
                f += f2;
                float f3 = f % 180.0f;
                i5 = f3 == 0.0f ? i3 : i2;
                i6 = f3 == 0.0f ? i2 : i3;
            } else if (!y33Var.e(i5, i6)) {
                return -1.0f;
            }
        }
        float f4 = f % 360.0f;
        if (f4 % 90.0f == 0.0f) {
            return f4;
        }
        return -1.0f;
    }

    public static cx1 i(bq bqVar, Context context) {
        Object tg7Var;
        bqVar.getClass();
        Context applicationContext = context.getApplicationContext();
        gw1 gw1Var = new gw1(new ty5(bqVar.c));
        qb8 qb8Var = qb8.a;
        applicationContext.getClass();
        Context applicationContext2 = applicationContext.getApplicationContext();
        applicationContext2.getClass();
        qb8.i(applicationContext2);
        Object bv1Var = new bv1(new bv1(applicationContext2, gw1Var), new nv5(applicationContext, bqVar, (byte) 4));
        ArrayList arrayListC = eo2.c();
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            try {
                tg7Var = ((qi6) obj).b(context, bqVar, (yr1) bv1Var);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (!(tg7Var instanceof tg7)) {
                bv1Var = tg7Var;
            }
        }
        return new cx1((yr1) bv1Var);
    }

    public static void j(h69 h69Var, t12 t12Var, c79 c79Var, x64 x64Var, t69 t69Var, boolean z, gy5 gy5Var) {
        if (z) {
            int iN = gy5Var.n(q79.e(h69Var.b));
            String str = u49.a;
            qc7 qc7VarB = iN < c79Var.a.a.Y.length() ? c79Var.b(iN) : iN != 0 ? c79Var.b(iN - 1) : new qc7(0.0f, 0.0f, 1.0f, (int) (u49.a((b89) t12Var.c, (r02) t12Var.d, (zv2) t12Var.e) & 4294967295L));
            float f = qc7VarB.b;
            float f2 = qc7VarB.a;
            long jM0 = x64Var.m0((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
            qc7 qc7VarK = n62.k((Float.floatToRawIntBits(Float.intBitsToFloat((int) (jM0 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jM0 >> 32))) << 32), (Float.floatToRawIntBits(qc7VarB.c - f2) << 32) | (Float.floatToRawIntBits(qc7VarB.d - f) & 4294967295L));
            if (tt3.o0((t69) t69Var.a.b.get(), t69Var)) {
                t69Var.b.h(qc7VarK);
            }
        }
    }

    public static PendingIntent k(int i, Context context) {
        PendingIntent activity = PendingIntent.getActivity(context, i, new Intent(context, (Class<?>) MainActivity.class).setAction("com.auvalys.music.action.UPDATE").addFlags(603979776), 201326592);
        activity.getClass();
        return activity;
    }

    public static yy2 l(String str) throws ProtocolException, NumberFormatException {
        int i;
        String strSubstring;
        boolean zN = zp8.N(str, "HTTP/1.", false);
        wz6 wz6Var = wz6.HTTP_1_0;
        if (zN) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                wz6Var = wz6.HTTP_1_1;
            }
        } else {
            if (!zp8.N(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new yy2(wz6Var, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static final String m(x34 x34Var, String... strArr) {
        String str;
        int length = strArr.length;
        int i = 0;
        while (true) {
            str = null;
            if (i < length) {
                String strI = zr8.i((h34) x34Var.get(strArr[i]));
                if (strI != null && !rp8.e0(strI)) {
                    str = strI;
                }
                if (str != null) {
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return str;
    }

    public static void n(Context context, int i, Notification notification) {
        if (b(context)) {
            try {
                new xw5(context).a(i, notification);
            } catch (Throwable unused) {
            }
        }
    }

    public static Notification o(UpdateService updateService, String str, long j, long j2, PendingIntent pendingIntent) {
        Locale locale = updateService.getResources().getConfiguration().getLocales().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
        }
        sw5 sw5VarC = c(updateService);
        sw5VarC.e = sw5.c(str);
        sw5VarC.d(2, true);
        sw5VarC.d(8, true);
        sw5VarC.p = "progress";
        sw5VarC.g = k(2, updateService);
        if (j2 > 0) {
            gd7 gd7Var = qk9.a;
            locale.getClass();
            sw5VarC.f = sw5.c(updateService.getString(R.string.update_progress, qk9.b(j, locale), qk9.b(j2, locale)));
            int iB = v62.B((int) ((j2 <= 0 ? 0.0f : (float) (v62.C(j, 0L, j2) / j2)) * 100.0f), 0, 100);
            sw5VarC.l = (byte) 100;
            sw5VarC.m = iB;
            sw5VarC.n = false;
        } else {
            sw5VarC.l = (byte) 0;
            sw5VarC.m = 0;
            sw5VarC.n = true;
        }
        if (pendingIntent != null) {
            sw5VarC.a(updateService.getString(R.string.look_cancel), pendingIntent);
        }
        Notification notificationB = sw5VarC.b();
        notificationB.getClass();
        return notificationB;
    }

    public static Uri p(Context context, File file, String str, bs9 bs9Var) throws IOException {
        boolean z = bs9Var.Z;
        String str2 = bs9Var.Y;
        File file2 = new File(Environment.getExternalStoragePublicDirectory(z ? Environment.DIRECTORY_PICTURES : Environment.DIRECTORY_MOVIES), "Auvalys");
        if (!file2.isDirectory() && !file2.mkdirs()) {
            return null;
        }
        File file3 = new File(file2, u06.n(str, ".", str2));
        int i = 1;
        while (file3.exists()) {
            file3 = new File(file2, str + "-" + i + "." + str2);
            i++;
        }
        kp2.v0(file, file3, 6);
        try {
            MediaScannerConnection.scanFile(context.getApplicationContext(), new String[]{file3.getAbsolutePath()}, new String[]{bs9Var.X}, null);
        } catch (Throwable unused) {
        }
        return Uri.fromFile(file3);
    }

    public static Uri q(Context context, File file, String str, bs9 bs9Var) {
        long jR;
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str + "." + bs9Var.Y);
        contentValues.put("mime_type", bs9Var.X);
        boolean z = bs9Var.Z;
        contentValues.put("relative_path", (z ? Environment.DIRECTORY_PICTURES : Environment.DIRECTORY_MOVIES) + "/Auvalys/");
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = contentResolver.insert(z ? MediaStore.Images.Media.getContentUri("external_primary") : MediaStore.Video.Media.getContentUri("external_primary"), contentValues);
        if (uriInsert == null) {
            return null;
        }
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert, "w");
            if (outputStreamOpenOutputStream != null) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        jR = l6a.r(fileInputStream, outputStreamOpenOutputStream, 8192);
                        fileInputStream.close();
                        outputStreamOpenOutputStream.close();
                    } finally {
                    }
                } finally {
                }
            } else {
                jR = 0;
            }
            if (jR <= 0) {
                throw new IllegalStateException("nothing written");
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValues2, null, null);
            return uriInsert;
        } catch (Throwable th) {
            try {
                contentResolver.delete(uriInsert, null, null);
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public static Uri r(Context context, File file, String str, bs9 bs9Var) {
        context.getClass();
        file.getClass();
        try {
            return Build.VERSION.SDK_INT >= 29 ? q(context, file, str, bs9Var) : p(context, file, str, bs9Var);
        } catch (Throwable th) {
            Log.w("AuvalysVideo", "saving failed", th);
            return null;
        }
    }

    public static void s(rf0 rf0Var, byte[] bArr) {
        long j;
        rf0Var.getClass();
        bArr.getClass();
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = rf0Var.i0;
            int i2 = rf0Var.j0;
            int i3 = rf0Var.k0;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
            long j2 = rf0Var.h0;
            tf0 tf0Var = rf0Var.X;
            tf0Var.getClass();
            if (j2 == tf0Var.Y) {
                qi0.p("no more bytes");
                return;
            }
            j = rf0Var.h0;
        } while (rf0Var.j(j == -1 ? 0L : j + (rf0Var.k0 - rf0Var.j0)) != -1);
    }
}
