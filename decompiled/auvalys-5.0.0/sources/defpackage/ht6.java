package defpackage;

import ai.onnxruntime.R;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.pm.PackageInstaller;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.recognition.RecognitionService;
import com.auvalys.music.feature.update.UpdateInstallReceiver;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ht6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht6(String str, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 17;
        this.k0 = str;
        this.j0 = zq5Var;
        this.l0 = zq5Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x024d A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:36:0x00f0, B:40:0x0106, B:44:0x0145, B:46:0x017c, B:48:0x0188, B:50:0x01a2, B:52:0x01d1, B:67:0x022d, B:69:0x024d, B:71:0x025e, B:72:0x0262, B:74:0x0269, B:76:0x0274, B:80:0x0287, B:82:0x028b, B:83:0x028d, B:84:0x0296, B:86:0x029e, B:87:0x02b6, B:89:0x02bf, B:55:0x01de, B:56:0x01e5, B:61:0x01ea, B:62:0x01ed, B:63:0x01ee, B:65:0x0221, B:90:0x02c3, B:91:0x02ca, B:96:0x02cf, B:97:0x02d2, B:98:0x02d3, B:99:0x02da, B:104:0x02df, B:105:0x02e2, B:43:0x0120, B:51:0x01ce, B:59:0x01e8, B:64:0x021a, B:45:0x0175, B:102:0x02dd, B:94:0x02cd), top: B:117:0x00f0, outer: #0, inners: #2, #3, #4, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0269 A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:36:0x00f0, B:40:0x0106, B:44:0x0145, B:46:0x017c, B:48:0x0188, B:50:0x01a2, B:52:0x01d1, B:67:0x022d, B:69:0x024d, B:71:0x025e, B:72:0x0262, B:74:0x0269, B:76:0x0274, B:80:0x0287, B:82:0x028b, B:83:0x028d, B:84:0x0296, B:86:0x029e, B:87:0x02b6, B:89:0x02bf, B:55:0x01de, B:56:0x01e5, B:61:0x01ea, B:62:0x01ed, B:63:0x01ee, B:65:0x0221, B:90:0x02c3, B:91:0x02ca, B:96:0x02cf, B:97:0x02d2, B:98:0x02d3, B:99:0x02da, B:104:0x02df, B:105:0x02e2, B:43:0x0120, B:51:0x01ce, B:59:0x01e8, B:64:0x021a, B:45:0x0175, B:102:0x02dd, B:94:0x02cd), top: B:117:0x00f0, outer: #0, inners: #2, #3, #4, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x029e A[Catch: all -> 0x0102, LOOP:4: B:84:0x0296->B:86:0x029e, LOOP_END, TryCatch #1 {all -> 0x0102, blocks: (B:36:0x00f0, B:40:0x0106, B:44:0x0145, B:46:0x017c, B:48:0x0188, B:50:0x01a2, B:52:0x01d1, B:67:0x022d, B:69:0x024d, B:71:0x025e, B:72:0x0262, B:74:0x0269, B:76:0x0274, B:80:0x0287, B:82:0x028b, B:83:0x028d, B:84:0x0296, B:86:0x029e, B:87:0x02b6, B:89:0x02bf, B:55:0x01de, B:56:0x01e5, B:61:0x01ea, B:62:0x01ed, B:63:0x01ee, B:65:0x0221, B:90:0x02c3, B:91:0x02ca, B:96:0x02cf, B:97:0x02d2, B:98:0x02d3, B:99:0x02da, B:104:0x02df, B:105:0x02e2, B:43:0x0120, B:51:0x01ce, B:59:0x01e8, B:64:0x021a, B:45:0x0175, B:102:0x02dd, B:94:0x02cd), top: B:117:0x00f0, outer: #0, inners: #2, #3, #4, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02bf A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:36:0x00f0, B:40:0x0106, B:44:0x0145, B:46:0x017c, B:48:0x0188, B:50:0x01a2, B:52:0x01d1, B:67:0x022d, B:69:0x024d, B:71:0x025e, B:72:0x0262, B:74:0x0269, B:76:0x0274, B:80:0x0287, B:82:0x028b, B:83:0x028d, B:84:0x0296, B:86:0x029e, B:87:0x02b6, B:89:0x02bf, B:55:0x01de, B:56:0x01e5, B:61:0x01ea, B:62:0x01ed, B:63:0x01ee, B:65:0x0221, B:90:0x02c3, B:91:0x02ca, B:96:0x02cf, B:97:0x02d2, B:98:0x02d3, B:99:0x02da, B:104:0x02df, B:105:0x02e2, B:43:0x0120, B:51:0x01ce, B:59:0x01e8, B:64:0x021a, B:45:0x0175, B:102:0x02dd, B:94:0x02cd), top: B:117:0x00f0, outer: #0, inners: #2, #3, #4, #5, #6, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object A(Object obj) {
        Bitmap bitmapCreateBitmap;
        Object tg7Var;
        String str;
        String strA0;
        boolean z;
        Bitmap bitmapCreateScaledBitmap;
        int size;
        int i;
        ArrayList arrayList;
        Object obj2;
        x32.R(obj);
        i1a i1aVar = (i1a) this.j0;
        int[] iArr = i1aVar.d;
        byte[] bArr = i1aVar.e;
        int i2 = i1aVar.a;
        int i3 = i1aVar.b;
        bArr.getClass();
        int i4 = -1;
        int i5 = i3;
        int i6 = i2;
        int i7 = -1;
        for (int i8 = 0; i8 < i3; i8++) {
            int i9 = i8 * i2;
            for (int i10 = 0; i10 < i2; i10++) {
                if ((bArr[i9 + i10] & 255) > 8) {
                    if (i10 < i6) {
                        i6 = i10;
                    }
                    if (i10 > i4) {
                        i4 = i10;
                    }
                    if (i8 < i5) {
                        i5 = i8;
                    }
                    if (i8 > i7) {
                        i7 = i8;
                    }
                }
            }
        }
        Rect rect = i4 < 0 ? null : new Rect(Math.max(0, i6 - 2), Math.max(0, i5 - 2), Math.min(i2, i4 + 3), Math.min(i3, i7 + 3));
        if (rect == null) {
            bitmapCreateBitmap = null;
        } else {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int[] iArr2 = new int[iWidth * iHeight];
            for (int i11 = 0; i11 < iHeight; i11++) {
                for (int i12 = 0; i12 < iWidth; i12++) {
                    int i13 = ((rect.top + i11) * i2) + rect.left + i12;
                    iArr2[(i11 * iWidth) + i12] = (iArr[i13] & 16777215) | ((bArr[i13] & 255) << 24);
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(iArr2, iWidth, iHeight, Bitmap.Config.ARGB_8888);
        }
        if (bitmapCreateBitmap == null) {
            return "";
        }
        i1a i1aVar2 = (i1a) this.j0;
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i1aVar2.c, i1aVar2.a, i1aVar2.b, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap2.getClass();
        Context context = (Context) this.k0;
        i1a i1aVar3 = (i1a) this.j0;
        int i14 = i1aVar3.a;
        int i15 = i1aVar3.b;
        byte[] bArr2 = i1aVar3.e;
        hm8 hm8Var = new hm8(Arrays.copyOf(bArr2, bArr2.length), i14, i15);
        boolean z2 = ((i1a) this.j0).g;
        String str2 = ((am8) ((zq5) this.l0).getValue()).e;
        context.getClass();
        synchronized (rr5.D) {
            if (str2 == null) {
                try {
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    strA0 = rp8.A0(12, string);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
            } else {
                strA0 = str2;
            }
            File fileH = rr5.H(context);
            int iMax = Math.max(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
            if (iMax <= 1024) {
                bitmapCreateScaledBitmap = bitmapCreateBitmap;
                z = z2;
            } else {
                float f = 1024.0f / iMax;
                z = z2;
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, Math.max(1, (int) (bitmapCreateBitmap.getWidth() * f)), Math.max(1, (int) (bitmapCreateBitmap.getHeight() * f)), true);
                bitmapCreateScaledBitmap.getClass();
            }
            File file = new File(fileH, strA0.concat(".png"));
            Bitmap bitmap = bitmapCreateBitmap;
            Context context2 = context;
            File file2 = new File(file.getParentFile(), file.getName() + ".part");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                bitmapCreateScaledBitmap.compress(compressFormat, 100, fileOutputStream);
                fileOutputStream.close();
                file.delete();
                if (!file2.renameTo(file)) {
                    throw new IllegalStateException("rename failed");
                }
                new File(fileH, strA0.concat(".orig.png")).delete();
                new File(fileH, strA0.concat(".orig.jpg")).delete();
                if (z) {
                    File file3 = new File(fileH, strA0.concat(".orig.png"));
                    File file4 = new File(file3.getParentFile(), file3.getName() + ".part");
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file4);
                    try {
                        bitmapCreateBitmap2.compress(compressFormat, 100, fileOutputStream2);
                        fileOutputStream2.close();
                        file3.delete();
                        if (!file4.renameTo(file3)) {
                            throw new IllegalStateException("rename failed");
                        }
                        rr5.z0(new File(fileH, strA0.concat(".mask")), hm8Var);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ArrayList arrayListB0 = rr5.b0(context2);
                        ArrayList arrayList2 = new ArrayList();
                        size = arrayListB0.size();
                        i = 0;
                        while (i < size) {
                            Object obj3 = arrayListB0.get(i);
                            i++;
                            if (!((gm8) obj3).a.equals(strA0)) {
                                arrayList2.add(obj3);
                            }
                        }
                        arrayList = new ArrayList(arrayList2);
                        if (str2 != null) {
                            ArrayList arrayListB02 = rr5.b0(context2);
                            int size2 = arrayListB02.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size2) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = arrayListB02.get(i16);
                                i16++;
                                if (((gm8) obj2).a.equals(strA0)) {
                                    break;
                                }
                            }
                            gm8 gm8Var = (gm8) obj2;
                            if (gm8Var != null) {
                                jCurrentTimeMillis = gm8Var.b;
                            }
                        }
                        arrayList.add(0, new gm8(strA0, jCurrentTimeMillis));
                        while (arrayList.size() > 60) {
                            Context context3 = context2;
                            rr5.F(context3, ((gm8) arrayList.remove(arrayList.size() - 1)).a);
                            context2 = context3;
                        }
                        rr5.y0(context2, arrayList);
                        tg7Var = strA0;
                        if (bitmapCreateScaledBitmap != bitmap) {
                            bitmapCreateScaledBitmap.recycle();
                            tg7Var = strA0;
                        }
                    } finally {
                    }
                } else {
                    File file5 = new File(fileH, strA0.concat(".orig.jpg"));
                    File file6 = new File(file5.getParentFile(), file5.getName() + ".part");
                    FileOutputStream fileOutputStream3 = new FileOutputStream(file6);
                    try {
                        bitmapCreateBitmap2.compress(Bitmap.CompressFormat.JPEG, 92, fileOutputStream3);
                        fileOutputStream3.close();
                        file5.delete();
                        if (!file6.renameTo(file5)) {
                            throw new IllegalStateException("rename failed");
                        }
                        rr5.z0(new File(fileH, strA0.concat(".mask")), hm8Var);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        ArrayList arrayListB03 = rr5.b0(context2);
                        ArrayList arrayList22 = new ArrayList();
                        size = arrayListB03.size();
                        i = 0;
                        while (i < size) {
                        }
                        arrayList = new ArrayList(arrayList22);
                        if (str2 != null) {
                        }
                        arrayList.add(0, new gm8(strA0, jCurrentTimeMillis2));
                        while (arrayList.size() > 60) {
                        }
                        rr5.y0(context2, arrayList);
                        tg7Var = strA0;
                        if (bitmapCreateScaledBitmap != bitmap) {
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                boolean z3 = tg7Var instanceof tg7;
                Object obj4 = tg7Var;
                if (z3) {
                    obj4 = null;
                }
                str = (String) obj4;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object B(Object obj) {
        int i;
        int i2;
        boolean[] zArr;
        int[] iArr;
        x32.R(obj);
        i1a i1aVar = (i1a) this.j0;
        int[] iArr2 = i1aVar.c;
        int[] iArr3 = i1aVar.d;
        int i3 = 0;
        System.arraycopy(iArr2, 0, iArr3, 0, iArr3.length);
        int i4 = i1aVar.a;
        int i5 = i1aVar.b;
        float fH = ((a86) this.k0).h();
        float fH2 = ((a86) this.l0).h();
        float fA = 8.0f + (v62.A(fH, 0.0f, 1.0f) * 92.0f);
        ArrayList arrayListW = nl8.w(6, nl8.g(i4, i5, iArr3));
        int i6 = i4 * i5;
        boolean[] zArr2 = new boolean[i6];
        byte[] bArr = new byte[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            bArr[i7] = (byte) (iArr3[i7] >>> 24);
        }
        if (!arrayListW.isEmpty()) {
            ArrayDeque arrayDeque = new ArrayDeque();
            int i8 = 0;
            while (i8 < i4) {
                nl8.i(zArr2, iArr3, fA, arrayDeque, arrayListW, i8);
                int i9 = i8;
                nl8.i(zArr2, iArr3, fA, arrayDeque, arrayListW, ((i5 - 1) * i4) + i9);
                i8 = i9 + 1;
            }
            int i10 = 0;
            while (true) {
                i = 1;
                if (i10 >= i5) {
                    break;
                }
                int i11 = i10 * i4;
                nl8.i(zArr2, iArr3, fA, arrayDeque, arrayListW, i11);
                nl8.i(zArr2, iArr3, fA, arrayDeque, arrayListW, (i11 + i4) - 1);
                i10++;
            }
            while (true) {
                i2 = 2;
                if (arrayDeque.isEmpty()) {
                    break;
                }
                Integer num = (Integer) arrayDeque.removeFirst();
                int iIntValue = num.intValue() % i4;
                int iIntValue2 = num.intValue() / i4;
                int i12 = iArr3[num.intValue()];
                int i13 = 0;
                while (i13 < 4) {
                    int i14 = iIntValue + (i13 != 0 ? i13 != i ? 0 : -1 : i);
                    boolean z = i;
                    if (i13 != 2) {
                        i = i13 != 3 ? 0 : -1;
                    }
                    int i15 = iIntValue2 + i;
                    if (i14 >= 0 && i15 >= 0 && i14 < i4 && i15 < i5) {
                        int i16 = (i15 * i4) + i14;
                        if (!zArr2[i16]) {
                            int i17 = iArr3[i16];
                            float fH3 = nl8.h(i17, arrayListW);
                            if (fH3 <= fA || (nl8.k(i17, i12) <= 0.35f * fA && fH3 <= 1.6f * fA)) {
                                zArr2[i16] = z;
                                arrayDeque.add(Integer.valueOf(i16));
                            }
                        }
                    }
                    i13++;
                    i = z ? 1 : 0;
                }
            }
            boolean z2 = i;
            for (int i18 = 0; i18 < i6; i18++) {
                if (zArr2[i18]) {
                    bArr[i18] = 0;
                }
            }
            int i19 = 0;
            while (i19 < i5) {
                int i20 = i3;
                while (i20 < i4) {
                    int i21 = (i19 * i4) + i20;
                    if (zArr2[i21]) {
                        zArr = zArr2;
                        iArr = iArr3;
                    } else {
                        int i22 = i3;
                        int i23 = -1;
                        while (i23 < i2) {
                            int i24 = -1;
                            while (i24 < i2) {
                                int i25 = i20 + i24;
                                int i26 = i19 + i23;
                                if (i25 >= 0 && i25 < i4 && i26 >= 0 && i26 < i5 && zArr2[(i26 * i4) + i25]) {
                                    i22 = z2 ? 1 : 0;
                                }
                                i24++;
                                i2 = 2;
                            }
                            i23++;
                            i2 = 2;
                        }
                        if (i22 != 0) {
                            int i27 = iArr3[i21];
                            int iIntValue3 = ((Number) arrayListW.get(0)).intValue();
                            int size = arrayListW.size();
                            float f = Float.MAX_VALUE;
                            int i28 = 0;
                            while (i28 < size) {
                                Object obj2 = arrayListW.get(i28);
                                i28++;
                                boolean[] zArr3 = zArr2;
                                int iIntValue4 = ((Number) obj2).intValue();
                                float fK = nl8.k(i27, iIntValue4);
                                if (fK < f) {
                                    iIntValue3 = iIntValue4;
                                    f = fK;
                                }
                                zArr2 = zArr3;
                            }
                            zArr = zArr2;
                            float fA2 = v62.A(f / (1.8f * fA), 0.15f, 1.0f);
                            if (fA2 < 1.0f) {
                                iArr = iArr3;
                                iArr[i21] = (nl8.I(fA2, (i27 >> 8) & 255, (iIntValue3 >> 8) & 255) << 8) | (i27 & (-16777216)) | (nl8.I(fA2, (i27 >> 16) & 255, (iIntValue3 >> 16) & 255) << 16) | nl8.I(fA2, i27 & 255, iIntValue3 & 255);
                                bArr[i21] = (byte) k75.m0((bArr[i21] & 255) * fA2);
                            }
                        } else {
                            zArr = zArr2;
                        }
                        iArr = iArr3;
                    }
                    i20++;
                    iArr3 = iArr;
                    zArr2 = zArr;
                    i3 = 0;
                    i2 = 2;
                }
                i19++;
                i3 = 0;
                i2 = 2;
            }
            int i29 = 16;
            int iMax = Math.max(24, i6 / 2500);
            boolean[] zArr4 = new boolean[i6];
            ArrayDeque arrayDeque2 = new ArrayDeque();
            ArrayList arrayList = new ArrayList();
            int i30 = 0;
            while (i30 < i6) {
                if (!zArr4[i30] && (bArr[i30] & 255) >= i29) {
                    arrayList.clear();
                    zArr4[i30] = z2;
                    arrayDeque2.add(Integer.valueOf(i30));
                    while (!arrayDeque2.isEmpty()) {
                        Integer num2 = (Integer) arrayDeque2.removeFirst();
                        arrayList.add(num2);
                        int iIntValue5 = num2.intValue() % i4;
                        int iIntValue6 = num2.intValue() / i4;
                        if (iIntValue5 > 0) {
                            nl8.J(num2.intValue() - 1, bArr, zArr4, arrayDeque2);
                        }
                        int i31 = i4 - 1;
                        if (iIntValue5 < i31) {
                            nl8.J(num2.intValue() + 1, bArr, zArr4, arrayDeque2);
                        }
                        if (iIntValue6 > 0) {
                            nl8.J(num2.intValue() - i4, bArr, zArr4, arrayDeque2);
                        }
                        int i32 = i5 - 1;
                        if (iIntValue6 < i32) {
                            nl8.J(num2.intValue() + i4, bArr, zArr4, arrayDeque2);
                        }
                        if (arrayList.size() >= iMax && arrayDeque2.size() > 0 && arrayList.size() > iMax * 4) {
                            while (!arrayDeque2.isEmpty()) {
                                Integer num3 = (Integer) arrayDeque2.removeFirst();
                                int iIntValue7 = num3.intValue() % i4;
                                int iIntValue8 = num3.intValue() / i4;
                                if (iIntValue7 > 0) {
                                    nl8.J(num3.intValue() - 1, bArr, zArr4, arrayDeque2);
                                }
                                if (iIntValue7 < i31) {
                                    nl8.J(num3.intValue() + 1, bArr, zArr4, arrayDeque2);
                                }
                                if (iIntValue8 > 0) {
                                    nl8.J(num3.intValue() - i4, bArr, zArr4, arrayDeque2);
                                }
                                if (iIntValue8 < i32) {
                                    nl8.J(num3.intValue() + i4, bArr, zArr4, arrayDeque2);
                                }
                            }
                        }
                    }
                    if (arrayList.size() < iMax) {
                        Iterator it = arrayList.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            Object next = it.next();
                            next.getClass();
                            bArr[((Number) next).intValue()] = 0;
                        }
                    }
                }
                i30++;
                i29 = 16;
            }
            if (fH2 > 0.01f) {
                int iB = u06.b(fH2, 4.0f, z2 ? 1 : 0);
                int[] iArr4 = new int[i6];
                for (int i33 = 0; i33 < i6; i33++) {
                    iArr4[i33] = (bArr[i33] & 255) << 24;
                }
                int[] iArr5 = new int[i6];
                x33 x33Var = x33.a;
                x33.c(i4, i5, iB, iArr4, iArr5);
                x33.d(i4, i5, iB, iArr5, iArr4);
                for (int i34 = 0; i34 < i6; i34++) {
                    boolean z3 = bArr[i34] & 255;
                    int i35 = iArr4[i34] >>> 24;
                    if (z3 != 0 || i35 >= 128) {
                        bArr[i34] = (byte) i35;
                    }
                }
            }
        }
        return bArr;
    }

    private final Object E(Object obj) {
        x32.R(obj);
        sm8 sm8Var = (sm8) this.j0;
        om8 om8Var = (om8) this.k0;
        Bitmap bitmap = (Bitmap) this.l0;
        File file = (File) sm8Var.c.a();
        if (file != null) {
            try {
                File file2 = new File(file, "enhance-hd.jpg.part");
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                    fileOutputStream.close();
                    new File(file, "enhance-hd.jpg").delete();
                    file2.renameTo(new File(file, "enhance-hd.jpg"));
                    kp2.B0(new File(file, "enhance-hd.txt"), sm8.a(om8Var), cx0.a);
                } finally {
                }
            } catch (Throwable unused) {
            }
        }
        return dj9.a;
    }

    private final Object F(Object obj) {
        zq5 zq5Var = (zq5) this.j0;
        x32.R(obj);
        String str = (String) this.k0;
        dj9 dj9Var = dj9.a;
        if (str == null) {
            return dj9Var;
        }
        ku8 ku8VarA = lu8.a(str);
        if (ku8VarA instanceof iu8) {
            zq5Var.setValue(null);
            ((zq5) this.l0).setValue(new dl5(((iu8) ku8VarA).a, true));
            return dj9Var;
        }
        if (ku8VarA.equals(ju8.a)) {
            zq5Var.setValue(new Integer(R.string.sync_wrong_version));
            return dj9Var;
        }
        if (ku8VarA.equals(hu8.a)) {
            zq5Var.setValue(new Integer(R.string.sync_not_local));
            return dj9Var;
        }
        if (ku8VarA.equals(gu8.a)) {
            zq5Var.setValue(new Integer(R.string.sync_not_a_code));
            return dj9Var;
        }
        k91.d();
        return null;
    }

    private final Object H(Object obj) {
        x32.R(obj);
        if (tt3.o0(((wp7) this.j0).d.get("invite"), "1")) {
            g06 g06Var = (g06) this.k0;
            if (!g06Var.a) {
                g06Var.a = true;
                ((zq5) this.l0).setValue(Boolean.TRUE);
            }
        }
        return dj9.a;
    }

    private final Object I(Object obj) {
        Object tg7Var;
        x32.R(obj);
        Context context = (Context) this.k0;
        Map map = (Map) this.l0;
        try {
            context.getClass();
            map.getClass();
            File file = new File(new File(context.getFilesDir(), "temu"), "summary.json");
            p34 p34Var = z09.a;
            np8 np8Var = np8.a;
            t.A(file, p34Var.c(y76.j(b39.Companion.serializer()), map));
            tg7Var = dj9.a;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("AuvalysTemu", "summary not saved: ".concat(thA.getClass().getSimpleName()));
        }
        return new ug7(tg7Var);
    }

    private final Object J(Object obj) {
        x32.R(obj);
        String strP = op8.p((String) ((wp7) this.j0).d.get("join"));
        if (strP != null) {
            g06 g06Var = (g06) this.k0;
            if (!g06Var.a) {
                g06Var.a = true;
                o09 o09Var = (o09) this.l0;
                e09 e09Var = new e09(strP);
                if (!o09Var.a()) {
                    u6 u6Var = u6.a;
                    u6.c(o09Var.a, new w78(o09Var, e09Var, (byte) 10), false);
                }
            }
        }
        return dj9.a;
    }

    private final Object K(Object obj) {
        ca9 ca9Var = (ca9) this.l0;
        xe xeVar = (xe) this.k0;
        x32.R(obj);
        bd7 bd7Var = (bd7) this.j0;
        Boolean bool = bd7Var.a;
        Boolean bool2 = Boolean.TRUE;
        if (tt3.o0(bool, bool2)) {
            xeVar.c(ca9Var.l());
            xeVar.d(ca9Var.e());
        }
        bd7Var.a = bool2;
        return dj9.a;
    }

    private final Object L(Object obj) throws Exception {
        FileInputStream fileInputStream;
        long length;
        x32.R(obj);
        Context context = (Context) this.j0;
        File file = (File) this.k0;
        long j = ((mk9) this.l0).a;
        context.getClass();
        file.getClass();
        PackageInstaller packageInstaller = context.getPackageManager().getPackageInstaller();
        packageInstaller.getClass();
        Iterator<PackageInstaller.SessionInfo> it = packageInstaller.getMySessions().iterator();
        while (it.hasNext()) {
            try {
                packageInstaller.abandonSession(it.next().getSessionId());
            } catch (Throwable unused) {
            }
        }
        PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
        sessionParams.setAppPackageName(context.getPackageName());
        sessionParams.setSize(file.length());
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            sessionParams.setRequireUserAction(2);
        }
        int iCreateSession = packageInstaller.createSession(sessionParams);
        try {
            PackageInstaller.Session sessionOpenSession = packageInstaller.openSession(iCreateSession);
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    length = file.length();
                    fileInputStream = fileInputStream2;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                }
                try {
                    OutputStream outputStreamOpenWrite = sessionOpenSession.openWrite("Auvalys.apk", 0L, length);
                    try {
                        outputStreamOpenWrite.getClass();
                        l6a.r(fileInputStream, outputStreamOpenWrite, 8192);
                        sessionOpenSession.fsync(outputStreamOpenWrite);
                        outputStreamOpenWrite.close();
                        fileInputStream.close();
                        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("update_state", 0);
                        sharedPreferences.getClass();
                        sharedPreferences.edit().putLong("pending_code", j).putInt("session_id", iCreateSession).commit();
                        Intent action = new Intent(context, (Class<?>) UpdateInstallReceiver.class).setAction("com.auvalys.music.action.UPDATE_INSTALL_STATUS");
                        action.getClass();
                        IntentSender intentSender = PendingIntent.getBroadcast(context, iCreateSession, action, (i >= 31 ? 33554432 : 0) | 134217728).getIntentSender();
                        intentSender.getClass();
                        sessionOpenSession.commit(intentSender);
                        sessionOpenSession.close();
                        return new Integer(iCreateSession);
                    } finally {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        s38.w0(fileInputStream, th3);
                        throw th4;
                    }
                }
            } finally {
            }
        } catch (Exception e) {
            try {
                packageInstaller.abandonSession(iCreateSession);
            } catch (Throwable unused2) {
            }
            SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences("update_state", 0);
            sharedPreferences2.getClass();
            sharedPreferences2.edit().remove("pending_code").remove("session_id").commit();
            if ((e instanceof IOException) || (e instanceof SecurityException)) {
                throw e;
            }
            throw new IOException("install session failed", e);
        }
    }

    private final Object M(Object obj) {
        x32.R(obj);
        Application application = (Application) this.k0;
        try {
            n69.s(application);
        } catch (Throwable unused) {
        }
        try {
            n69.D(application, ((Boolean) ((bq) this.l0).e.T0(pk9.a)).booleanValue());
        } catch (Throwable unused2) {
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        ArrayList arrayList;
        Set setX1;
        Object tg7Var;
        String str;
        Object next;
        aj0 aj0Var = (aj0) this.k0;
        ArrayList arrayList2 = (ArrayList) this.l0;
        x32.R(obj);
        int i = 0;
        try {
            Iterable<String> iterable = (Iterable) aj0Var.T0(p25.p);
            ArrayList arrayList3 = new ArrayList();
            for (String str2 : iterable) {
                dg2 dg2Var = aj7.s0;
                dg2Var.getClass();
                u1 u1Var = new u1(dg2Var, (byte) 0);
                while (true) {
                    if (!u1Var.hasNext()) {
                        next = null;
                        break;
                    }
                    next = u1Var.next();
                    if (((aj7) next).X.equals(str2)) {
                        break;
                    }
                }
                aj7 aj7Var = (aj7) next;
                if (aj7Var != null) {
                    arrayList3.add(aj7Var);
                }
            }
            setX1 = i81.x1(arrayList3);
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                throw th;
            }
            Log.w("AuvalysRoman", "romanization failed", th);
            arrayList = new ArrayList(j81.r0(arrayList2, 10));
            int size = arrayList2.size();
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                arrayList.add(null);
            }
        }
        if (setX1.isEmpty()) {
            ArrayList arrayList4 = new ArrayList(j81.r0(arrayList2, 10));
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj3 = arrayList2.get(i2);
                i2++;
                arrayList4.add(null);
            }
            return arrayList4;
        }
        boolean zBooleanValue = ((Boolean) aj0Var.T0(p25.o)).booleanValue();
        aj7 aj7VarS = zBooleanValue ? null : q42.s(i81.Q0(arrayList2, "\n", null, null, null, 62));
        arrayList = new ArrayList(j81.r0(arrayList2, 10));
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            int i4 = i3 + 1;
            String str3 = (String) arrayList2.get(i3);
            if (!rp8.e0(str3)) {
                aj7 aj7VarS2 = zBooleanValue ? q42.s(str3) : aj7VarS;
                if (aj7VarS2 == null || !setX1.contains(aj7VarS2)) {
                    str = null;
                } else {
                    try {
                        tg7Var = q42.W(str3, aj7VarS2);
                    } catch (Throwable th2) {
                        tg7Var = new tg7(th2);
                    }
                    if (tg7Var instanceof tg7) {
                        tg7Var = null;
                    }
                    str = (String) tg7Var;
                    if (str == null || rp8.e0(str) || str.equals(str3)) {
                    }
                }
            }
            arrayList.add(str);
            i3 = i4;
        }
        return arrayList;
    }

    private final Object t(Object obj) {
        String str;
        x32.R(obj);
        pj8 pj8Var = (pj8) this.l0;
        Map map = ps7.a;
        if (((Boolean) pj8Var.getValue()).booleanValue()) {
            hh7 hh7Var = (hh7) this.j0;
            if ((hh7Var instanceof fh7) && ((fh7) hh7Var).b != null) {
                tr7 tr7Var = (tr7) this.k0;
                e86 e86Var = tr7Var.i;
                aj0 aj0Var = tr7Var.d;
                hh7 hh7Var2 = (hh7) e86Var.getValue();
                fh7 fh7Var = hh7Var2 instanceof fh7 ? (fh7) hh7Var2 : null;
                if (fh7Var != null && (str = fh7Var.b) != null && !fh7Var.c) {
                    xg7 xg7VarC = tr7Var.c();
                    e86Var.setValue(fh7.a(fh7Var, true, 3));
                    aj0Var.getClass();
                    rr5.Y(tr7Var.a, null, null, new qm4(tr7Var, xg7VarC, fh7Var, new bj1(((Boolean) aj0Var.T0(ij1.c)).booleanValue(), ((Boolean) aj0Var.T0(ij1.d)).booleanValue(), ((Boolean) aj0Var.T0(ij1.g)).booleanValue()), ((Boolean) aj0Var.T0(ij1.e)).booleanValue(), str, null), 3);
                }
            }
        }
        return dj9.a;
    }

    private final Object v(Object obj) {
        Object tg7Var;
        x32.R(obj);
        ai8 ai8Var = (ai8) this.l0;
        String str = (String) this.k0;
        try {
            ai8Var.a.mkdirs();
            byte[] bArrC = ai8.c(str);
            if (bArrC == null) {
                byte[] bytes = str.getBytes(cx0.a);
                bytes.getClass();
                bArrC = rt.V0(new byte[]{0}, bytes);
            }
            ai8Var.h(bArrC);
            ai8Var.f(str);
            tg7Var = Boolean.TRUE;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA == null) {
            return tg7Var;
        }
        Log.w("AuvalysSpotify", "could not store sign-in: ".concat(thA.getClass().getSimpleName()));
        return Boolean.FALSE;
    }

    private final Object w(Object obj) {
        x32.R(obj);
        if (((j5a) ((zq5) this.k0).getValue()) == null && !((Boolean) ((wp7) this.j0).a.e.T0(l7.d)).booleanValue()) {
            ((zq5) this.l0).setValue(Boolean.TRUE);
        }
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [ge2] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    private final Object y(Object obj) {
        ?? arrayList;
        List list;
        im1 im1Var = (im1) this.j0;
        x32.R(obj);
        j67 j67Var = (j67) this.k0;
        ek1 ek1Var = null;
        if (j67Var == null || (list = j67Var.b) == null) {
            arrayList = 0;
        } else {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = ((e67) it.next()).b;
                if (str != null) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList == 0) {
            arrayList = ge2.X;
        }
        if (!arrayList.isEmpty()) {
            px1 px1Var = w32.a;
            rr5.Y(im1Var, mw1.Z, null, new el8((bq) this.l0, arrayList, ek1Var, (byte) 0), 2);
        }
        return dj9.a;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws pg7, IOException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                break;
            case 1:
                ((ht6) o((ek1) obj2, (qq5) obj)).q(dj9Var);
                break;
            case 2:
                ((ht6) o((ek1) obj2, (dj9) obj)).q(dj9Var);
                break;
            case 3:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 8:
                break;
            case 9:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case DictionaryEntry.READING /* 11 */:
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 13:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 17:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 18:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 19:
                break;
            case 20:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 21:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 22:
                break;
            case 23:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            default:
                ((ht6) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        Object obj3 = this.k0;
        switch (b) {
            case 0:
                return new ht6((it6) this.j0, (String) obj3, (List) obj2, ek1Var, (byte) 0);
            case 1:
                ht6 ht6Var = new ht6(obj3, obj2, ek1Var, (byte) 1);
                ht6Var.j0 = obj;
                return ht6Var;
            case 2:
                return new ht6((ad7) this.j0, (ad7) obj3, (ad7) obj2, ek1Var, (byte) 2);
            case 3:
                ht6 ht6Var2 = new ht6(obj3, obj2, ek1Var, (byte) 3);
                ht6Var2.j0 = obj;
                return ht6Var2;
            case 4:
                ht6 ht6Var3 = new ht6(obj2, (String) obj3, ek1Var, (byte) 4);
                ht6Var3.j0 = obj;
                return ht6Var3;
            case 5:
                return new ht6((Context) this.j0, (Uri) obj3, (bq) obj2, ek1Var, (byte) 5);
            case 6:
                ht6 ht6Var4 = new ht6(obj3, obj2, ek1Var, (byte) 6);
                ht6Var4.j0 = obj;
                return ht6Var4;
            case 7:
                return new ht6((hh7) this.j0, (tr7) obj3, (pj8) obj2, ek1Var, (byte) 7);
            case 8:
                return new ht6((Context) this.j0, (Bitmap) obj2, (String) obj3, ek1Var, (byte) 8, false);
            case 9:
                return new ht6((r98) this.j0, (List) obj2, (zq5) obj3, ek1Var, (byte) 9, false);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new ht6((qh8) this.j0, (zq5) obj3, (b86) obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                ht6 ht6Var5 = new ht6(obj2, (String) obj3, ek1Var, (byte) 11);
                ht6Var5.j0 = obj;
                return ht6Var5;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new ht6((wp7) this.j0, (zq5) obj3, (zq5) obj2, ek1Var, (byte) 12);
            case 13:
                ht6 ht6Var6 = new ht6(obj3, obj2, ek1Var, (byte) 13);
                ht6Var6.j0 = obj;
                return ht6Var6;
            case 14:
                return new ht6((i1a) this.j0, (Context) obj3, (zq5) obj2, ek1Var, (byte) 14);
            case 15:
                return new ht6((i1a) this.j0, (a86) obj3, (a86) obj2, ek1Var, (byte) 15);
            case 16:
                return new ht6((sm8) this.j0, (om8) obj3, (Bitmap) obj2, ek1Var, (byte) 16);
            case 17:
                return new ht6((String) obj3, (zq5) this.j0, (zq5) obj2, ek1Var);
            case 18:
                return new ht6((wp7) this.j0, (g06) obj3, (zq5) obj2, ek1Var, (byte) 18);
            case 19:
                ht6 ht6Var7 = new ht6(obj3, obj2, ek1Var, (byte) 19);
                ht6Var7.j0 = obj;
                return ht6Var7;
            case 20:
                return new ht6((wp7) this.j0, (g06) obj3, (o09) obj2, ek1Var, (byte) 20);
            case 21:
                return new ht6((bd7) this.j0, (xe) obj3, (ca9) obj2, ek1Var, (byte) 21);
            case 22:
                return new ht6((Context) this.j0, (File) obj3, (mk9) obj2, ek1Var, (byte) 22);
            case 23:
                ht6 ht6Var8 = new ht6(obj3, obj2, ek1Var, (byte) 23);
                ht6Var8.j0 = obj;
                return ht6Var8;
            default:
                ht6 ht6Var9 = new ht6(obj3, obj2, ek1Var, (byte) 24);
                ht6Var9.j0 = obj;
                return ht6Var9;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0478 A[Catch: all -> 0x027c, TryCatch #17 {all -> 0x027c, blocks: (B:133:0x0225, B:136:0x022f, B:158:0x0261, B:161:0x0267, B:164:0x026d, B:167:0x0274, B:168:0x027b, B:188:0x02ab, B:191:0x02b4, B:193:0x02bc, B:237:0x040d, B:260:0x0458, B:261:0x045b, B:262:0x045c, B:263:0x0461, B:187:0x02a5, B:264:0x0462, B:265:0x0467, B:157:0x025b, B:266:0x0468, B:267:0x046f, B:268:0x0470, B:269:0x0477, B:270:0x0478, B:271:0x047d, B:132:0x021f, B:194:0x02bf, B:198:0x02d6, B:201:0x033a, B:216:0x0393, B:236:0x03fd, B:254:0x044e, B:255:0x0451, B:258:0x0454, B:259:0x0457, B:202:0x0341, B:203:0x0346, B:205:0x034c, B:207:0x0364, B:211:0x0373, B:212:0x037a, B:214:0x0380, B:217:0x039d, B:218:0x03a2, B:220:0x03a8, B:225:0x03b7, B:230:0x03cc, B:223:0x03b1, B:231:0x03d4, B:232:0x03db, B:234:0x03e1, B:252:0x044c, B:256:0x0452, B:141:0x023c, B:149:0x024f, B:155:0x0257, B:156:0x025a, B:171:0x027f, B:179:0x0295, B:185:0x02a1, B:186:0x02a4, B:129:0x0215), top: B:475:0x0215, inners: #13, #29, #32, #34 }] */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws pg7, IOException {
        List list;
        Object tg7Var;
        kg7 kg7VarE;
        t77 t77Var;
        ZipInputStream zipInputStream;
        Throwable th;
        Object objValueOf;
        Object string;
        Object objValueOf2;
        int iIntValue;
        Object string2;
        Cursor cursorRawQuery;
        File file;
        og7 og7Var;
        ng7 ng7Var;
        JSONObject jSONObject;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        ZipInputStream zipInputStream2;
        byte b = this.i0;
        int i = 0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.l0;
        Object obj3 = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                p34 p34Var = mr6.b;
                Application application = ((it6) this.j0).b;
                String str = (String) obj3;
                n62.s(application, str);
                if (str != null) {
                    File file2 = new File(application.getCacheDir(), "poster");
                    file2.mkdirs();
                    File file3 = new File(file2, str);
                    if (!file3.isDirectory()) {
                        file3 = null;
                    }
                    mr6 mr6Var = file3 != null ? new mr6(file3) : null;
                    if (mr6Var != null) {
                        return mr6Var;
                    }
                }
                Iterable iterable = (List) obj2;
                if (iterable == null) {
                    iterable = ge2.X;
                }
                File file4 = new File(application.getCacheDir(), "poster");
                file4.mkdirs();
                String string3 = UUID.randomUUID().toString();
                string3.getClass();
                File file5 = new File(file4, rp8.A0(16, string3));
                file5.mkdirs();
                mr6 mr6Var2 = new mr6(file5);
                mr6Var2.d("sources.txt", i81.Q0(i81.m1(i81.s1(i81.w1(iterable)), 600), "\n", null, null, null, 62));
                return mr6Var2;
            case 1:
                qq5 qq5Var = (qq5) this.j0;
                x32.R(obj);
                ((du6) obj3).d.l(qq5Var, obj2);
                return dj9Var;
            case 2:
                x32.R(obj);
                ((ad7) this.j0).X = null;
                ((ad7) obj3).X = null;
                ((ad7) obj2).X = null;
                return dj9Var;
            case 3:
                im1 im1Var = (im1) this.j0;
                x32.R(obj);
                j67 j67Var = (j67) ((zq5) obj3).getValue();
                if (j67Var != null && (list = j67Var.b) != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str2 = ((e67) it.next()).b;
                        if (str2 != null) {
                            arrayList.add(str2);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        px1 px1Var = w32.a;
                        rr5.Y(im1Var, mw1.Z, null, new ys5(obj2, (Object) arrayList, (ek1) null, (byte) 17), 2);
                    }
                }
                return dj9Var;
            case 4:
                x32.R(obj);
                String str3 = (String) obj3;
                try {
                    ry5 ry5VarA = y76.D((RecognitionService) obj2).c.a();
                    Duration durationOfMillis = Duration.ofMillis(1500L);
                    durationOfMillis.getClass();
                    ry5VarA.b(durationOfMillis);
                    sy5 sy5Var = new sy5(ry5VarA);
                    r81 r81Var = new r81((byte) 14);
                    r81Var.P(str3);
                    kg7VarE = new e77(sy5Var, r81Var.m(), false).e();
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                try {
                    byte[] bArrJ = (!kg7VarE.j() || (t77Var = kg7VarE.k0) == null) ? null : t77Var.j();
                    kg7VarE.close();
                    if (bArrJ == null) {
                        tg7Var = null;
                    } else {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length, options);
                        int i2 = 1;
                        while (true) {
                            int i3 = i2 * 2;
                            if (options.outWidth / i3 >= 200 && options.outHeight / i3 >= 200) {
                                i2 = i3;
                            }
                        }
                        int length = bArrJ.length;
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i2;
                        ?? DecodeByteArray = BitmapFactory.decodeByteArray(bArrJ, 0, length, options2);
                        if (DecodeByteArray == 0) {
                            tg7Var = null;
                        } else {
                            double width = DecodeByteArray.getWidth();
                            tg7Var = DecodeByteArray;
                            if (width > 300.0d) {
                                tg7Var = Bitmap.createScaledBitmap(DecodeByteArray, 200, (DecodeByteArray.getHeight() * 200) / DecodeByteArray.getWidth(), true);
                            }
                        }
                    }
                    if (tg7Var instanceof tg7) {
                        return null;
                    }
                    return tg7Var;
                } finally {
                }
            case 5:
                og7 og7Var2 = og7.Y;
                x32.R(obj);
                Context context = (Context) this.j0;
                File file6 = new File(context.getCacheDir(), "restore");
                kp2.w0(file6);
                file6.mkdirs();
                HashMap map = new HashMap();
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream((Uri) obj3);
                og7 og7Var3 = og7.X;
                if (inputStreamOpenInputStream == null) {
                    throw new pg7(og7Var3);
                }
                ng7 ng7Var2 = new ng7();
                try {
                    ?? zipInputStream3 = new ZipInputStream(inputStreamOpenInputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStreamOpenInputStream : new BufferedInputStream(inputStreamOpenInputStream, 8192));
                    boolean z = false;
                    boolean z2 = false;
                    JSONObject jSONObject2 = null;
                    JSONArray jSONArray3 = null;
                    while (true) {
                        try {
                            ZipEntry nextEntry = zipInputStream3.getNextEntry();
                            if (nextEntry == null) {
                                zipInputStream3.close();
                                File file7 = new File(file6, "auvalys.db");
                                if (!file7.isFile() || file7.length() <= 0) {
                                    file7 = null;
                                }
                                if (z && !z2 && file7 == null) {
                                    kp2.w0(file6);
                                    throw new pg7(og7.j0);
                                }
                                if (jSONObject2 == null && file7 == null) {
                                    throw new pg7(og7Var3);
                                }
                                if (!z2) {
                                    Log.i("AuvalysBackup", "backup without a manifest, reading it anyway");
                                }
                                ArrayList arrayList2 = new ArrayList();
                                if (jSONArray3 != null) {
                                    int length2 = jSONArray3.length();
                                    for (int i4 = i; i4 < length2; i4++) {
                                        JSONObject jSONObjectOptJSONObject = jSONArray3.optJSONObject(i4);
                                        if (jSONObjectOptJSONObject != null && (file = (File) map.get(jSONObjectOptJSONObject.optString("entry"))) != null) {
                                            arrayList2.add(new g76(jSONObjectOptJSONObject.optString("url"), file));
                                        }
                                    }
                                }
                                int i5 = 1;
                                if (file7 != null) {
                                    bq bqVar = (bq) obj2;
                                    try {
                                        objValueOf = Integer.valueOf(bqVar.a().f().O().p());
                                    } catch (Throwable th3) {
                                    }
                                    Object objValueOf3 = Integer.valueOf(i);
                                    if (objValueOf instanceof tg7) {
                                        objValueOf = objValueOf3;
                                    }
                                    int iIntValue2 = ((Number) objValueOf).intValue();
                                    try {
                                        Cursor cursorW = bqVar.a().f().O().w("SELECT identity_hash FROM room_master_table WHERE id = 42");
                                        try {
                                            string = cursorW.moveToFirst() ? cursorW.getString(i) : null;
                                            cursorW.close();
                                        } finally {
                                        }
                                    } catch (Throwable th4) {
                                    }
                                    if (string instanceof tg7) {
                                        string = null;
                                    }
                                    String str4 = (String) string;
                                    try {
                                        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file7.getPath(), null, i);
                                        try {
                                            try {
                                                objValueOf2 = Integer.valueOf(sQLiteDatabaseOpenDatabase.getVersion());
                                            } finally {
                                                if (objValueOf2 instanceof tg7) {
                                                }
                                                iIntValue = ((Number) objValueOf2).intValue();
                                                if (iIntValue > 0) {
                                                }
                                            }
                                            if (objValueOf2 instanceof tg7) {
                                                objValueOf2 = -1;
                                            }
                                            iIntValue = ((Number) objValueOf2).intValue();
                                            if (iIntValue > 0) {
                                                throw new pg7(og7Var2);
                                            }
                                            if (iIntValue > iIntValue2) {
                                                throw new pg7(og7.Z);
                                            }
                                            if (iIntValue < iIntValue2) {
                                                throw new pg7(og7.h0);
                                            }
                                            try {
                                                Cursor cursorRawQuery2 = sQLiteDatabaseOpenDatabase.rawQuery("SELECT identity_hash FROM room_master_table WHERE id = 42", null);
                                                try {
                                                    string2 = cursorRawQuery2.moveToFirst() ? cursorRawQuery2.getString(i) : null;
                                                    cursorRawQuery2.close();
                                                } finally {
                                                }
                                            } catch (Throwable th5) {
                                            }
                                            if (string2 instanceof tg7) {
                                                string2 = null;
                                            }
                                            String str5 = (String) string2;
                                            if (str5 == null) {
                                                throw new pg7(og7Var2);
                                            }
                                            if (str4 != null && !str5.equals(str4)) {
                                                throw new pg7(og7.i0);
                                            }
                                            try {
                                                cursorRawQuery = sQLiteDatabaseOpenDatabase.rawQuery("SELECT COUNT(*) FROM sqlite_master WHERE type IN ('trigger', 'view')", null);
                                            } catch (Throwable th6) {
                                            }
                                            try {
                                                int i6 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(i) : i;
                                                cursorRawQuery.close();
                                                Object objValueOf4 = Integer.valueOf(i6);
                                                if (objValueOf4 instanceof tg7) {
                                                    objValueOf4 = 1;
                                                }
                                                if (((Number) objValueOf4).intValue() > 0) {
                                                    throw new pg7(og7Var2);
                                                }
                                                sQLiteDatabaseOpenDatabase.beginTransaction();
                                                try {
                                                    File file8 = new File(context.getFilesDir(), "playlist_covers");
                                                    file8.mkdirs();
                                                    int size = arrayList2.size();
                                                    int i7 = i;
                                                    while (i7 < size) {
                                                        Object obj4 = arrayList2.get(i7);
                                                        i7++;
                                                        g76 g76Var = (g76) obj4;
                                                        String str6 = (String) g76Var.X;
                                                        File file9 = (File) g76Var.Y;
                                                        String strA0 = rp8.A0(5, rp8.v0('.', str6, "jpg"));
                                                        File file10 = new File(file8, "restored-" + UUID.randomUUID() + "." + strA0);
                                                        kp2.v0(file9, file10, 4);
                                                        sQLiteDatabaseOpenDatabase.execSQL("UPDATE playlist SET thumbnailUrl = ? WHERE thumbnailUrl = ?", new String[]{"file://" + file10.getAbsolutePath(), str6});
                                                    }
                                                    Cursor cursorRawQuery3 = sQLiteDatabaseOpenDatabase.rawQuery("SELECT id, thumbnailUrl FROM playlist WHERE thumbnailUrl LIKE 'file://%'", null);
                                                    try {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        while (cursorRawQuery3.moveToNext()) {
                                                            String string4 = cursorRawQuery3.getString(i5);
                                                            string4.getClass();
                                                            if (!new File(rp8.m0(string4, "file://")).isFile()) {
                                                                arrayList3.add(cursorRawQuery3.getString(0));
                                                            }
                                                            i5 = 1;
                                                        }
                                                        Iterator it2 = arrayList3.iterator();
                                                        it2.getClass();
                                                        while (it2.hasNext()) {
                                                            Object next = it2.next();
                                                            next.getClass();
                                                            sQLiteDatabaseOpenDatabase.execSQL("UPDATE playlist SET thumbnailUrl = NULL WHERE id = ?", new String[]{(String) next});
                                                        }
                                                        cursorRawQuery3.close();
                                                        Cursor cursorRawQuery4 = sQLiteDatabaseOpenDatabase.rawQuery("SELECT songId, filePath FROM download WHERE state = 'DONE'", null);
                                                        try {
                                                            ArrayList arrayList4 = new ArrayList();
                                                            while (cursorRawQuery4.moveToNext()) {
                                                                String string5 = cursorRawQuery4.isNull(1) ? null : cursorRawQuery4.getString(1);
                                                                if (string5 == null || !new File(rp8.m0(string5, "file://")).isFile()) {
                                                                    arrayList4.add(cursorRawQuery4.getString(0));
                                                                }
                                                            }
                                                            Iterator it3 = arrayList4.iterator();
                                                            it3.getClass();
                                                            while (it3.hasNext()) {
                                                                Object next2 = it3.next();
                                                                next2.getClass();
                                                                String str7 = (String) next2;
                                                                sQLiteDatabaseOpenDatabase.execSQL("DELETE FROM download WHERE songId = ?", new String[]{str7});
                                                                sQLiteDatabaseOpenDatabase.execSQL("UPDATE song SET localUri = NULL WHERE id = ? AND id NOT LIKE 'local:%'", new String[]{str7});
                                                            }
                                                            cursorRawQuery4.close();
                                                            sQLiteDatabaseOpenDatabase.execSQL("UPDATE download SET state = 'QUEUED', bytes = 0 WHERE state = 'RUNNING'");
                                                            sQLiteDatabaseOpenDatabase.execSQL("DELETE FROM cached_song");
                                                            sQLiteDatabaseOpenDatabase.setTransactionSuccessful();
                                                            sQLiteDatabaseOpenDatabase.endTransaction();
                                                            try {
                                                                Cursor cursorRawQuery5 = sQLiteDatabaseOpenDatabase.rawQuery("PRAGMA wal_checkpoint(TRUNCATE)", null);
                                                                try {
                                                                    cursorRawQuery5.moveToFirst();
                                                                    cursorRawQuery5.close();
                                                                } finally {
                                                                }
                                                            } catch (Throwable unused) {
                                                            }
                                                            sQLiteDatabaseOpenDatabase.close();
                                                            Iterator it4 = q80.a.iterator();
                                                            while (it4.hasNext()) {
                                                                new File(wl1.n(file7.getPath(), (String) it4.next())).delete();
                                                            }
                                                        } catch (Throwable th7) {
                                                            try {
                                                                throw th7;
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        try {
                                                            throw th8;
                                                        } finally {
                                                        }
                                                    }
                                                } finally {
                                                    sQLiteDatabaseOpenDatabase.endTransaction();
                                                }
                                            } finally {
                                                try {
                                                    throw th;
                                                } finally {
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            sQLiteDatabaseOpenDatabase.close();
                                        }
                                    } catch (Exception e) {
                                        Log.w("AuvalysBackup", "staged database does not open", e);
                                        throw new pg7(og7Var2);
                                    }
                                }
                                return new xi8(file6, jSONObject2, file7, arrayList2);
                            }
                            int i8 = ng7Var2.a + 1;
                            ng7Var2.a = i8;
                            if (i8 > 10000) {
                                throw new e71("too many entries");
                            }
                            String name = nextEntry.getName();
                            if (!nextEntry.isDirectory()) {
                                name.getClass();
                                if (!rp8.R(name, "..", false)) {
                                    if (name.equals("manifest.json")) {
                                        try {
                                            List list2 = q80.a;
                                            og7Var = og7Var2;
                                            String strOptString = new JSONObject(new String(t32.G(zipInputStream3, ng7Var2), cx0.a)).optString("format");
                                            if (tt3.o0(strOptString, "auvalys-backup") || i81.D0(q80.b, strOptString)) {
                                                z2 = true;
                                                zipInputStream3 = zipInputStream3;
                                            } else {
                                                z2 = false;
                                                zipInputStream3 = zipInputStream3;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            zipInputStream = zipInputStream3;
                                            try {
                                                throw th;
                                            } catch (Throwable th11) {
                                                s38.w0(zipInputStream, th);
                                                throw th11;
                                            }
                                        }
                                    } else {
                                        og7Var = og7Var2;
                                        if (name.equals("settings.json")) {
                                            jSONObject2 = new JSONObject(new String(t32.G(zipInputStream3, ng7Var2), cx0.a));
                                            zipInputStream3 = zipInputStream3;
                                        } else if (name.equals("covers.json")) {
                                            jSONArray3 = new JSONArray(new String(t32.G(zipInputStream3, ng7Var2), cx0.a));
                                            zipInputStream3 = zipInputStream3;
                                        } else if (zp8.N(name, "database/", false)) {
                                            List list3 = q80.a;
                                            String strA = q80.a(rp8.m0(name, "database/"));
                                            if (strA != null) {
                                                ng7 ng7Var3 = ng7Var2;
                                                zipInputStream = zipInputStream3;
                                                try {
                                                    zipInputStream3 = new FileOutputStream(new File(file6, strA));
                                                    jSONObject = jSONObject2;
                                                    jSONArray2 = jSONArray3;
                                                    try {
                                                        long jQ = t32.q(zipInputStream, zipInputStream3, 1610612736L, ng7Var3, false);
                                                        zipInputStream2 = zipInputStream;
                                                        ng7Var2 = ng7Var3;
                                                        zipInputStream3.close();
                                                        tt3.r0(jQ);
                                                        jSONArray = jSONArray2;
                                                        ng7Var = ng7Var2;
                                                        zipInputStream = zipInputStream2;
                                                        jSONArray3 = jSONArray;
                                                        jSONObject2 = jSONObject;
                                                        zipInputStream3 = zipInputStream;
                                                        ng7Var2 = ng7Var;
                                                    } catch (Throwable th12) {
                                                        zipInputStream3 = zipInputStream;
                                                    }
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    th = th;
                                                    throw th;
                                                }
                                            } else {
                                                jSONObject = jSONObject2;
                                                ng7Var = ng7Var2;
                                                zipInputStream = zipInputStream3;
                                                jSONArray = jSONArray3;
                                                jSONArray3 = jSONArray;
                                                jSONObject2 = jSONObject;
                                                zipInputStream3 = zipInputStream;
                                                ng7Var2 = ng7Var;
                                            }
                                        } else {
                                            jSONObject = jSONObject2;
                                            jSONArray2 = jSONArray3;
                                            if (name.equals("song.db")) {
                                                jSONArray3 = jSONArray2;
                                                jSONObject2 = jSONObject;
                                                og7Var2 = og7Var;
                                                i = 0;
                                                z = true;
                                            } else {
                                                zipInputStream2 = zipInputStream3;
                                                if (zp8.N(name, "covers/", false)) {
                                                    int i9 = ng7Var2.c + 1;
                                                    ng7Var2.c = i9;
                                                    if (i9 > 2000) {
                                                        throw new e71("too many covers");
                                                    }
                                                    int size2 = map.size();
                                                    StringBuilder sb = new StringBuilder();
                                                    jSONArray = jSONArray2;
                                                    sb.append("cover-");
                                                    sb.append(size2);
                                                    File file11 = new File(file6, sb.toString());
                                                    ng7Var = ng7Var2;
                                                    zipInputStream = zipInputStream3;
                                                    try {
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file11);
                                                        try {
                                                            t32.q(zipInputStream, fileOutputStream, 25165824L, ng7Var, true);
                                                            fileOutputStream.close();
                                                            map.put(name, file11);
                                                        } finally {
                                                            try {
                                                                throw th;
                                                            } finally {
                                                                s38.w0(fileOutputStream, th);
                                                            }
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                        th = th;
                                                        throw th;
                                                    }
                                                } else {
                                                    jSONArray = jSONArray2;
                                                    ng7Var = ng7Var2;
                                                    zipInputStream = zipInputStream2;
                                                }
                                                jSONArray3 = jSONArray;
                                                jSONObject2 = jSONObject;
                                                zipInputStream3 = zipInputStream;
                                                ng7Var2 = ng7Var;
                                            }
                                        }
                                    }
                                    og7Var2 = og7Var;
                                    i = 0;
                                }
                            }
                            og7Var = og7Var2;
                            ng7Var = ng7Var2;
                            zipInputStream = zipInputStream3;
                            jSONObject = jSONObject2;
                            jSONArray = jSONArray3;
                            jSONArray3 = jSONArray;
                            jSONObject2 = jSONObject;
                            zipInputStream3 = zipInputStream;
                            ng7Var2 = ng7Var;
                            og7Var2 = og7Var;
                            i = 0;
                        } catch (Throwable th15) {
                            th = th15;
                            zipInputStream = zipInputStream3;
                        }
                    }
                } catch (pg7 e2) {
                    kp2.w0(file6);
                    throw e2;
                } catch (Exception e3) {
                    Log.w("AuvalysBackup", "reading backup failed", e3);
                    kp2.w0(file6);
                    throw new pg7(og7Var3);
                }
                break;
            case 6:
                return s(obj);
            case 7:
                return t(obj);
            case 8:
                x32.R(obj);
                return u02.w((Context) this.j0, (Bitmap) obj2, u02.z((String) obj3), dl3.PNG);
            case 9:
                r98 r98Var = (r98) this.j0;
                x32.R(obj);
                if (((String) ((zq5) obj3).getValue()) == null) {
                    r98Var.clear();
                    r98Var.addAll((List) obj2);
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                x32.R(obj);
                zq5 zq5Var = (zq5) obj3;
                b86 b86Var = (b86) obj2;
                if (((Number) zq5Var.getValue()).intValue() != b86Var.h()) {
                    b86Var.i(((Number) zq5Var.getValue()).intValue());
                    ((qh8) this.j0).e();
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                return v(obj);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return w(obj);
            case 13:
                return y(obj);
            case 14:
                return A(obj);
            case 15:
                return B(obj);
            case 16:
                return E(obj);
            case 17:
                return F(obj);
            case 18:
                return H(obj);
            case 19:
                return I(obj);
            case 20:
                return J(obj);
            case 21:
                return K(obj);
            case 22:
                return L(obj);
            case 23:
                return M(obj);
            default:
                x32.R(obj);
                if (((ln9) obj3).e()) {
                    try {
                        kv2.a((kv2) obj2);
                    } catch (Throwable unused2) {
                    }
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht6(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
        this.k0 = obj2;
        this.l0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht6(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b, boolean z) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
        this.l0 = obj2;
        this.k0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht6(Object obj, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht6(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
    }
}
