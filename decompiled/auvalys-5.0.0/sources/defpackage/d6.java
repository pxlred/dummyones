package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.IconCompat;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.text.Normalizer;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d6 {
    public static hl3 b;
    public static hl3 c;
    public static hl3 d;
    public static hl3 e;
    public static float f;
    public static sj g;
    public static float h;
    public static bq8 i;
    public static hl3 j;
    public final /* synthetic */ byte a;

    public /* synthetic */ d6(byte b2) {
        this.a = b2;
    }

    public static ki5 A(Class cls, String str) {
        ki5 ki5Var;
        HashMap map = ki5.c;
        synchronized (map) {
            try {
                Object ki5Var2 = map.get(str);
                if (ki5Var2 == null) {
                    ki5Var2 = new ki5(cls, str);
                    map.put(str, ki5Var2);
                }
                ki5Var = (ki5) ki5Var2;
                if (!ki5Var.b.equals(cls)) {
                    throw new IllegalStateException(("Key '" + str + "' already exists with a different type: " + ki5Var.b.getName() + " (requested: " + cls.getName() + ")").toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ki5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int B(byte[] bArr, int i2, int i3, int i4, int i5, int[] iArr, int[] iArr2, boolean z, boolean z2) {
        iArr2[0] = i4;
        iArr[i4] = i5;
        int i6 = 0;
        int i7 = 1;
        while (i7 > 0) {
            i7--;
            int i8 = iArr2[i7];
            i6++;
            int i9 = i8 % i2;
            int i10 = i8 / i2;
            for (int i11 = -1; i11 < 2; i11++) {
                for (int i12 = -1; i12 < 2; i12++) {
                    if ((i12 != 0 || i11 != 0) && (z2 || i12 == 0 || i11 == 0)) {
                        int i13 = i9 + i12;
                        int i14 = i10 + i11;
                        if (i13 >= 0 && i14 >= 0 && i13 < i2) {
                            if (i14 < i3) {
                                int i15 = (i14 * i2) + i13;
                                if (iArr[i15] == 0) {
                                    if (((bArr[i15] & 255) > 127) == z) {
                                        iArr[i15] = i5;
                                        iArr2[i7] = i15;
                                        i7++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return i6;
    }

    public static final hq2 C(en5 en5Var, int i2) {
        return i2 == 0 ? en5Var.f() : i2 == 1 ? en5Var.c() : i2 == 2 ? en5Var.e() : i2 == 3 ? en5Var.d() : i2 == 4 ? en5Var.b() : i2 == 5 ? en5Var.a() : en5Var.f();
    }

    public static final int D(rm7 rm7Var, String str) {
        rm7Var.getClass();
        int iN = y12.N(rm7Var, str);
        if (iN >= 0) {
            return iN;
        }
        int columnCount = rm7Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(rm7Var.getColumnName(i2));
        }
        w57.j("Column '", str, "' does not exist. Available columns: [", i81.Q0(arrayList, null, null, null, null, 63), 93);
        return 0;
    }

    public static final hl3 E() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.DragHandle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(19.0f, 9.0f);
        w86Var.f(5.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(14.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        um2.x(w86Var, 5.0f, 15.0f, 14.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.f(5.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static Object F(AbstractCollection abstractCollection, Object obj) {
        Iterator it = abstractCollection.iterator();
        return it.hasNext() ? it.next() : obj;
    }

    public static final hl3 G() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.FrontHand", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(18.5f, 14.5f);
        w86VarD.e(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        w86VarD.i(0.0f, 0.0f);
        w86VarD.e(-1.51f, 0.0f, -2.77f, 1.12f, -2.97f, 2.58f);
        w86VarD.d(15.0f, 17.82f, 14.78f, 18.0f, 14.54f, 18.0f);
        w86VarD.e(-0.3f, 0.0f, -0.54f, -0.27f, -0.5f, -0.57f);
        w86VarD.e(0.26f, -1.77f, 1.68f, -3.17f, 3.46f, -3.4f);
        w86VarD.i(0.0f, -10.78f);
        w86VarD.d(17.5f, 2.56f, 16.94f, 2.0f, 16.25f, 2.0f);
        w86VarD.d(15.56f, 2.0f, 15.0f, 2.56f, 15.0f, 3.25f);
        w86VarD.n(7.25f);
        w86VarD.e(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        w86VarD.k(14.0f, 10.78f, 14.0f, 10.5f);
        w86VarD.m(1.25f);
        w86VarD.d(14.0f, 0.56f, 13.44f, 0.0f, 12.75f, 0.0f);
        w86VarD.k(11.5f, 0.56f, 11.5f, 1.25f);
        w86VarD.n(9.25f);
        w86VarD.e(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        w86VarD.l(-0.5f, -0.22f, -0.5f, -0.5f);
        w86VarD.m(2.75f);
        w86VarD.e(0.0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f);
        w86VarD.k(8.0f, 2.06f, 8.0f, 2.75f);
        w86VarD.n(8.75f);
        w86VarD.d(8.0f, 11.78f, 7.78f, 12.0f, 7.5f, 12.0f);
        w86VarD.k(7.0f, 11.78f, 7.0f, 11.5f);
        w86VarD.m(5.75f);
        w86VarD.d(7.0f, 5.06f, 6.44f, 4.5f, 5.75f, 4.5f);
        w86VarD.k(4.5f, 5.06f, 4.5f, 5.75f);
        w86VarD.n(10.0f);
        w86VarD.e(0.0f, 4.56f, 3.69f, 8.25f, 8.25f, 8.25f);
        w86VarD.k(21.0f, 20.31f, 21.0f, 15.75f);
        w86VarD.n(-6.5f);
        w86VarD.d(21.0f, 8.56f, 20.44f, 8.0f, 19.75f, 8.0f);
        w86VarD.k(18.5f, 8.56f, 18.5f, 9.25f);
        w86VarD.m(14.5f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static Object H(Iterable iterable) {
        Object next;
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        ju1.p();
        return null;
    }

    public static final hl3 I() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.LinearScale", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(17.0f, 7.0f);
        w86VarD.e(-2.41f, 0.0f, -4.43f, 1.72f, -4.9f, 4.0f);
        w86VarD.f(6.79f);
        w86VarD.d(6.4f, 10.12f, 5.52f, 9.5f, 4.5f, 9.5f);
        w86VarD.d(3.12f, 9.5f, 2.0f, 10.62f, 2.0f, 12.0f);
        w86VarD.l(1.12f, 2.5f, 2.5f, 2.5f);
        w86VarD.e(1.02f, 0.0f, 1.9f, -0.62f, 2.29f, -1.5f);
        w86VarD.g(5.31f);
        w86VarD.e(0.46f, 2.28f, 2.48f, 4.0f, 4.9f, 4.0f);
        w86VarD.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        w86VarD.k(19.76f, 7.0f, 17.0f, 7.0f);
        w86VarD.c();
        w86VarD.j(17.0f, 15.0f);
        w86VarD.e(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
        w86VarD.l(1.35f, -3.0f, 3.0f, -3.0f);
        w86VarD.l(3.0f, 1.35f, 3.0f, 3.0f);
        w86VarD.k(18.65f, 15.0f, 17.0f, 15.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static int J(int i2) {
        if (i2 == 20) {
            return 63750;
        }
        if (i2 == 30) {
            return 2250000;
        }
        switch (i2) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return 100000;
            case DictionaryEntry.READING /* 11 */:
                return 16000;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return 7000;
            default:
                switch (i2) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static final hl3 K() {
        hl3 hl3Var = e;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.QrCode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(5.0f, 11.0f);
        w86Var.g(4.0f);
        w86Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var.m(5.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var.f(5.0f);
        w86Var.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        w86Var.n(4.0f);
        w86Var.d(3.0f, 10.1f, 3.9f, 11.0f, 5.0f, 11.0f);
        w86Var.c();
        w86Var.j(5.0f, 5.0f);
        w86Var.g(4.0f);
        w86Var.n(4.0f);
        w86Var.f(5.0f);
        w86Var.m(5.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86Var2 = new w86();
        w86Var2.j(5.0f, 21.0f);
        w86Var2.g(4.0f);
        w86Var2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var2.n(-4.0f);
        w86Var2.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var2.f(5.0f);
        w86Var2.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86Var2.n(4.0f);
        w86Var2.d(3.0f, 20.1f, 3.9f, 21.0f, 5.0f, 21.0f);
        w86Var2.c();
        w86Var2.j(5.0f, 15.0f);
        w86Var2.g(4.0f);
        w86Var2.n(4.0f);
        w86Var2.f(5.0f);
        w86Var2.m(15.0f);
        w86Var2.c();
        gl3.c(gl3Var, w86Var2.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var3 = new nb8(-72057594037927936L);
        w86 w86Var3 = new w86();
        w86Var3.j(13.0f, 5.0f);
        w86Var3.n(4.0f);
        w86Var3.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var3.g(4.0f);
        w86Var3.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var3.m(5.0f);
        w86Var3.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var3.g(-4.0f);
        w86Var3.d(13.9f, 3.0f, 13.0f, 3.9f, 13.0f, 5.0f);
        w86Var3.c();
        w86Var3.j(19.0f, 9.0f);
        w86Var3.g(-4.0f);
        w86Var3.m(5.0f);
        w86Var3.g(4.0f);
        w86Var3.m(9.0f);
        w86Var3.c();
        gl3.c(gl3Var, w86Var3.a, 0, nb8Var3, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var4 = new nb8(-72057594037927936L);
        w86 w86Var4 = new w86();
        w86Var4.j(21.0f, 20.5f);
        w86Var4.n(-1.0f);
        w86Var4.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        w86Var4.g(-1.0f);
        w86Var4.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        w86Var4.n(1.0f);
        w86Var4.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        w86Var4.g(1.0f);
        w86Var4.d(20.78f, 21.0f, 21.0f, 20.78f, 21.0f, 20.5f);
        w86Var4.c();
        gl3.c(gl3Var, w86Var4.a, 0, nb8Var4, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var5 = new nb8(-72057594037927936L);
        w86 w86Var5 = new w86();
        w86Var5.j(13.0f, 13.5f);
        w86Var5.n(1.0f);
        w86Var5.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        w86Var5.g(1.0f);
        w86Var5.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        w86Var5.n(-1.0f);
        w86Var5.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        w86Var5.g(-1.0f);
        w86Var5.d(13.22f, 13.0f, 13.0f, 13.22f, 13.0f, 13.5f);
        w86Var5.c();
        gl3.c(gl3Var, w86Var5.a, 0, nb8Var5, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var6 = new nb8(-72057594037927936L);
        w86 w86Var6 = new w86();
        w86Var6.j(16.5f, 15.0f);
        w86Var6.g(-1.0f);
        w86Var6.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        w86Var6.n(1.0f);
        w86Var6.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        w86Var6.g(1.0f);
        w86Var6.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        w86Var6.n(-1.0f);
        w86Var6.d(17.0f, 15.22f, 16.78f, 15.0f, 16.5f, 15.0f);
        w86Var6.c();
        gl3.c(gl3Var, w86Var6.a, 0, nb8Var6, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var7 = new nb8(-72057594037927936L);
        w86 w86Var7 = new w86();
        w86Var7.j(13.0f, 17.5f);
        w86Var7.n(1.0f);
        w86Var7.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        w86Var7.g(1.0f);
        w86Var7.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        w86Var7.n(-1.0f);
        w86Var7.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        w86Var7.g(-1.0f);
        w86Var7.d(13.22f, 17.0f, 13.0f, 17.22f, 13.0f, 17.5f);
        w86Var7.c();
        gl3.c(gl3Var, w86Var7.a, 0, nb8Var7, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var8 = new nb8(-72057594037927936L);
        w86 w86Var8 = new w86();
        w86Var8.j(15.5f, 21.0f);
        w86Var8.g(1.0f);
        w86Var8.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        w86Var8.n(-1.0f);
        w86Var8.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        w86Var8.g(-1.0f);
        w86Var8.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        w86Var8.n(1.0f);
        w86Var8.d(15.0f, 20.78f, 15.22f, 21.0f, 15.5f, 21.0f);
        w86Var8.c();
        gl3.c(gl3Var, w86Var8.a, 0, nb8Var8, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var9 = new nb8(-72057594037927936L);
        w86 w86Var9 = new w86();
        w86Var9.j(17.5f, 19.0f);
        w86Var9.g(1.0f);
        w86Var9.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        w86Var9.n(-1.0f);
        w86Var9.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        w86Var9.g(-1.0f);
        w86Var9.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        w86Var9.n(1.0f);
        w86Var9.d(17.0f, 18.78f, 17.22f, 19.0f, 17.5f, 19.0f);
        w86Var9.c();
        gl3.c(gl3Var, w86Var9.a, 0, nb8Var9, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var10 = new nb8(-72057594037927936L);
        w86 w86Var10 = new w86();
        w86Var10.j(18.5f, 13.0f);
        w86Var10.g(-1.0f);
        w86Var10.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        w86Var10.n(1.0f);
        w86Var10.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        w86Var10.g(1.0f);
        w86Var10.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        w86Var10.n(-1.0f);
        w86Var10.d(19.0f, 13.22f, 18.78f, 13.0f, 18.5f, 13.0f);
        w86Var10.c();
        gl3.c(gl3Var, w86Var10.a, 0, nb8Var10, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var11 = new nb8(-72057594037927936L);
        w86 w86Var11 = new w86();
        w86Var11.j(19.5f, 17.0f);
        w86Var11.g(1.0f);
        w86Var11.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        w86Var11.n(-1.0f);
        w86Var11.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        w86Var11.g(-1.0f);
        w86Var11.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        w86Var11.n(1.0f);
        w86Var11.d(19.0f, 16.78f, 19.22f, 17.0f, 19.5f, 17.0f);
        w86Var11.c();
        gl3.c(gl3Var, w86Var11.a, 0, nb8Var11, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        e = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 L() {
        hl3 hl3Var = j;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.SkipPrevious", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(7.0f, 6.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(10.0f);
        w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarD.l(-1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.h(6.0f, 7.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.c();
        w86VarD.j(10.66f, 12.82f);
        w86VarD.i(5.77f, 4.07f);
        w86VarD.e(0.66f, 0.47f, 1.58f, -0.01f, 1.58f, -0.82f);
        w86VarD.h(18.01f, 7.93f);
        w86VarD.e(0.0f, -0.81f, -0.91f, -1.28f, -1.58f, -0.82f);
        w86VarD.i(-5.77f, 4.07f);
        w86VarD.e(-0.57f, 0.4f, -0.57f, 1.24f, 0.0f, 1.64f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        j = hl3VarD;
        return hl3VarD;
    }

    public static final int N(tx7 tx7Var, tx7[] tx7VarArr) {
        tx7VarArr.getClass();
        int iHashCode = (tx7Var.a().hashCode() * 31) + Arrays.hashCode(tx7VarArr);
        int iF = tx7Var.f();
        int i2 = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iF > 0)) {
                break;
            }
            int i3 = iF - 1;
            int i4 = i2 * 31;
            String strA = tx7Var.j(tx7Var.f() - iF).a();
            if (strA != null) {
                iHashCode2 = strA.hashCode();
            }
            i2 = i4 + iHashCode2;
            iF = i3;
        }
        int iF2 = tx7Var.f();
        int iHashCode3 = 1;
        while (true) {
            if (!(iF2 > 0)) {
                return (((iHashCode * 31) + i2) * 31) + iHashCode3;
            }
            int i5 = iF2 - 1;
            int i6 = iHashCode3 * 31;
            v62 v62VarE = tx7Var.j(tx7Var.f() - iF2).e();
            iHashCode3 = i6 + (v62VarE != null ? v62VarE.hashCode() : 0);
            iF2 = i5;
        }
    }

    public static final void O(h74 h74Var) {
        eh9.A0(h74Var).E();
    }

    public static boolean P(String str) {
        String str2 = Build.MANUFACTURER;
        str2.getClass();
        if (str2.equalsIgnoreCase(str)) {
            return true;
        }
        String str3 = Build.BRAND;
        str3.getClass();
        return str3.equalsIgnoreCase(str);
    }

    public static boolean Q() {
        if (Build.VERSION.SDK_INT >= 31 && "Spreadtrum".equalsIgnoreCase(Build.SOC_MANUFACTURER)) {
            return true;
        }
        String str = Build.HARDWARE;
        str.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        if (zp8.N(lowerCase, "ums", false)) {
            return true;
        }
        if (P("Itel")) {
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            if (zp8.N(lowerCase2, "sp", false)) {
                return true;
            }
        }
        return false;
    }

    public static String R(String str) {
        str.getClass();
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        strNormalize.getClass();
        String lowerCase = vz7.b.f(strNormalize, "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return rp8.D0(vz7.c.f(lowerCase, " ")).toString();
    }

    public static i93 S(Map map) {
        map.getClass();
        String[] strArr = new String[map.size() * 2];
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String string = rp8.D0(str).toString();
            String string2 = rp8.D0(str2).toString();
            u(string);
            x(string2, string);
            strArr[i2] = string;
            strArr[i2 + 1] = string2;
            i2 += 2;
        }
        return new i93(strArr);
    }

    public static i93 T(String... strArr) {
        if (strArr.length % 2 != 0) {
            qi0.n("Expected alternating header names and values");
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr2[i3];
            if (str == null) {
                qi0.n("Headers cannot be null");
                return null;
            }
            strArr2[i3] = rp8.D0(str).toString();
        }
        int iZ = m52.z(0, strArr2.length - 1, 2);
        if (iZ >= 0) {
            while (true) {
                String str2 = strArr2[i2];
                String str3 = strArr2[i2 + 1];
                u(str2);
                x(str3, str2);
                if (i2 == iZ) {
                    break;
                }
                i2 += 2;
            }
        }
        return new i93(strArr2);
    }

    public static int[] U(long[] jArr) {
        jArr.getClass();
        long jC1 = rt.c1(jArr);
        if (jC1 <= 0) {
            return new int[jArr.length];
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j2 : jArr) {
            arrayList.add(Double.valueOf((j2 * 100.0d) / jC1));
        }
        int length = jArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = (int) ((Number) arrayList.get(i2)).doubleValue();
        }
        int iB1 = 100 - rt.b1(iArr);
        Iterator it = i81.k1(rt.N0(jArr), new uw(arrayList, iArr)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iB1 <= 0) {
                break;
            }
            iArr[iIntValue] = iArr[iIntValue] + 1;
            iB1--;
        }
        return iArr;
    }

    public static final Uri V(Context context, Bitmap bitmap) throws IOException {
        File file = new File(a0(context), fo0.p(System.currentTimeMillis(), "auvalys_lyrics_", ".png"));
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
            return b0(context, file);
        } finally {
        }
    }

    public static final y89 W(kl5 kl5Var, h13 h13Var) {
        p74 p74VarA0 = eh9.A0(kl5Var);
        int i2 = p74VarA0.Y;
        sc7 rectManager = ((rg) s74.a(p74VarA0)).getRectManager();
        z89 z89Var = rectManager.d;
        z89Var.getClass();
        yp5 yp5Var = z89Var.a;
        y89 y89Var = new y89(z89Var, i2, kl5Var, h13Var);
        Object objB = yp5Var.b(i2);
        if (objB == null) {
            yp5Var.i(i2, y89Var);
            objB = y89Var;
        }
        y89 y89Var2 = (y89) objB;
        if (y89Var2 != y89Var) {
            while (true) {
                y89 y89Var3 = y89Var2.d;
                if (y89Var3 == null) {
                    break;
                }
                y89Var2 = y89Var3;
            }
            y89Var2.d = y89Var;
        }
        p74 p74VarA02 = eh9.A0(kl5Var.X);
        if (p74VarA02.k0 != -4) {
            yy2 yy2Var = rectManager.c;
            int iD = rectManager.d(p74VarA02);
            long[] jArr = (long[]) yy2Var.Z;
            int i3 = iD + 2;
            jArr[i3] = (jArr[i3] & 8070450532247928831L) | (-8070450532247928832L);
        }
        rectManager.f = true;
        rectManager.j();
        return y89Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object X(wp7 wp7Var, fk6 fk6Var, fk1 fk1Var) {
        ew4 ew4Var;
        if (fk1Var instanceof ew4) {
            ew4Var = (ew4) fk1Var;
            int i2 = ew4Var.i0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ew4Var.i0 = i2 - Integer.MIN_VALUE;
            } else {
                ew4Var = new ew4(fk1Var);
            }
        }
        Object obj = ew4Var.h0;
        int i3 = ew4Var.i0;
        ek1 ek1Var = null;
        if (i3 == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            gb gbVar = new gb((Object) fk6Var, (Object) wp7Var, ek1Var, (byte) 12);
            ew4Var.i0 = 1;
            Object objX0 = rr5.x0(mw1Var, gbVar, ew4Var);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    public static void Y(int[] iArr, int i2, int i3, float f2, float f3, float[] fArr) {
        int i4 = i2 - 1;
        float fA = v62.A(f2 - 0.5f, 0.0f, i4);
        int i5 = i3 - 1;
        float fA2 = v62.A(f3 - 0.5f, 0.0f, i5);
        int i6 = (int) fA;
        int i7 = (int) fA2;
        int iMin = Math.min(i4, i6 + 1);
        int iMin2 = Math.min(i5, i7 + 1);
        float f4 = fA - i6;
        float f5 = fA2 - i7;
        int i8 = i7 * i2;
        int i9 = iArr[i8 + i6];
        int i10 = iArr[i8 + iMin];
        int i11 = iMin2 * i2;
        int i12 = iArr[i6 + i11];
        int i13 = iArr[i11 + iMin];
        for (int i14 = 0; i14 < 3; i14++) {
            int i15 = 16 - (i14 * 8);
            float f6 = ((((i10 >> i15) & 255) - r1) * f4) + ((i9 >> i15) & 255);
            fArr[i14] = (((((((i13 >> i15) & 255) - r4) * f4) + ((i12 >> i15) & 255)) - f6) * f5) + f6;
        }
    }

    public static final ll5 Z(ll5 ll5Var) {
        return nw7.b(ll5Var, false, new fs7((byte) 7));
    }

    public static final void a(final wp7 wp7Var, final fk6 fk6Var, final boolean z, final f13 f13Var, lf1 lf1Var, final int i2) {
        fk6 fk6Var2;
        Object obj;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-442575353);
        int i3 = i2 | (b33Var.i(wp7Var) ? 4 : 2) | (b33Var.g(fk6Var) ? 32 : 16) | (b33Var.h(z) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            bq bqVar = wp7Var.a;
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj2 = objP;
            if (objP == zh0Var) {
                e86 e86VarN = n62.N(null);
                b33Var.k0(e86VarN);
                obj2 = e86VarN;
            }
            zq5 zq5Var = (zq5) obj2;
            Object objP2 = b33Var.P();
            Object obj3 = objP2;
            if (objP2 == zh0Var) {
                e86 e86VarN2 = n62.N(Boolean.FALSE);
                b33Var.k0(e86VarN2);
                obj3 = e86VarN2;
            }
            zq5 zq5Var2 = (zq5) obj3;
            q9 q9Var = new q9((byte) 3);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                ip4 ip4Var = new ip4(f13Var, zq5Var, b);
                b33Var.k0(ip4Var);
                obj = ip4Var;
            } else {
                obj = objP3;
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) obj, b33Var, 0);
            Uri uri = (Uri) zq5Var.getValue();
            if (uri != null) {
                b33Var.b0(787750492);
                int i4 = i3 & 14;
                int i5 = ((i4 == 4 || b33Var.i(wp7Var)) ? (char) 1 : (char) 0) | (b33Var.i(bqVar) ? 1 : 0) | ((i3 & 112) != 32 ? (byte) 0 : (byte) 1) | (b33Var.i(context) ? 1 : 0);
                Object objP4 = b33Var.P();
                if (i5 != 0 || objP4 == zh0Var) {
                    aa aaVar = new aa((Object) bqVar, (Object) f13Var, (Object) wp7Var, (Object) fk6Var, (Object) context, (byte) 9);
                    b33Var.k0(aaVar);
                    objP4 = aaVar;
                }
                b(wp7Var, uri, f13Var, (h13) objP4, b33Var, i4 | 392);
                b33Var.q(false);
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    zb7VarU.d = new v13(wp7Var, fk6Var, z, f13Var, i2, b2) { // from class: xv4
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ wp7 Y;
                        public final /* synthetic */ fk6 Z;
                        public final /* synthetic */ boolean h0;
                        public final /* synthetic */ f13 i0;

                        {
                            this.X = b2;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj4, Object obj5) {
                            byte b3 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int iT0 = o42.t0(3081);
                                    d6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj4, iT0);
                                    break;
                                case 1:
                                    ((Integer) obj5).getClass();
                                    int iT02 = o42.t0(3081);
                                    d6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj4, iT02);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int iT03 = o42.t0(3081);
                                    d6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj4, iT03);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            b33Var.b0(788026299);
            b33Var.q(false);
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                zb7 zb7VarU2 = b33Var.u();
                if (zb7VarU2 != null) {
                    final byte b3 = 1;
                    zb7VarU2.d = new v13(wp7Var, fk6Var, z, f13Var, i2, b3) { // from class: xv4
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ wp7 Y;
                        public final /* synthetic */ fk6 Z;
                        public final /* synthetic */ boolean h0;
                        public final /* synthetic */ f13 i0;

                        {
                            this.X = b3;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj4, Object obj5) {
                            byte b32 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b32) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int iT0 = o42.t0(3081);
                                    d6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj4, iT0);
                                    break;
                                case 1:
                                    ((Integer) obj5).getClass();
                                    int iT02 = o42.t0(3081);
                                    d6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj4, iT02);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int iT03 = o42.t0(3081);
                                    d6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj4, iT03);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            if (z) {
                b33Var.b0(788088392);
                fk6Var2 = fk6Var;
                v62.f(un9.i(R.string.playlists_cover_title, b33Var), f13Var, null, false, null, un9.i(R.string.library_cancel, b33Var), false, false, false, null, rw.Y(-1814676348, new kx3((Object) u55VarI0, (Object) bqVar, (Object) wp7Var, (Object) fk6Var, (Object) f13Var, zq5Var2, (byte) 2), b33Var), b33Var, 48, 2012);
                b33Var.q(false);
            } else {
                fk6Var2 = fk6Var;
                b33Var.b0(788841940);
                String strI = un9.i(R.string.playlists_cover_title, b33Var);
                String strI2 = un9.i(R.string.playlists_cover_choose, b33Var);
                boolean zI = b33Var.i(u55VarI0);
                Object objP5 = b33Var.P();
                Object obj4 = objP5;
                if (zI || objP5 == zh0Var) {
                    wh2 wh2Var = new wh2(u55VarI0, zq5Var2, b);
                    b33Var.k0(wh2Var);
                    obj4 = wh2Var;
                }
                v62.f(strI, f13Var, strI2, false, (f13) obj4, un9.i(R.string.library_cancel, b33Var), false, false, false, null, rw.Y(677380429, new w0(fk6Var2, (byte) 26), b33Var), b33Var, 48, 1992);
                b33Var.q(false);
            }
        } else {
            fk6Var2 = fk6Var;
            b33Var.V();
        }
        zb7 zb7VarU3 = b33Var.u();
        if (zb7VarU3 != null) {
            final byte b4 = 2;
            final fk6 fk6Var3 = fk6Var2;
            zb7VarU3.d = new v13(wp7Var, fk6Var3, z, f13Var, i2, b4) { // from class: xv4
                public final /* synthetic */ byte X;
                public final /* synthetic */ wp7 Y;
                public final /* synthetic */ fk6 Z;
                public final /* synthetic */ boolean h0;
                public final /* synthetic */ f13 i0;

                {
                    this.X = b4;
                }

                @Override // defpackage.v13
                public final Object l(Object obj42, Object obj5) {
                    byte b32 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b32) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int iT0 = o42.t0(3081);
                            d6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj42, iT0);
                            break;
                        case 1:
                            ((Integer) obj5).getClass();
                            int iT02 = o42.t0(3081);
                            d6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj42, iT02);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int iT03 = o42.t0(3081);
                            d6.a(this.Y, this.Z, this.h0, this.i0, (lf1) obj42, iT03);
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    public static final File a0(Context context) {
        context.getClass();
        File file = new File(context.getCacheDir(), "lyrics_share");
        file.mkdirs();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (System.currentTimeMillis() - file2.lastModified() > 3600000) {
                    file2.delete();
                }
            }
        }
        return file;
    }

    public static final void b(wp7 wp7Var, Uri uri, f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        Bitmap bitmap;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-140992806);
        int i3 = (b33Var2.i(wp7Var) ? 4 : 2) | i2 | (b33Var2.i(uri) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= b33Var2.i(f13Var) ? 256 : 128;
        }
        int i4 = i3 | (b33Var2.i(h13Var) ? 2048 : 1024);
        if (b33Var2.S(i4 & 1, (i4 & 1171) != 1170)) {
            Context context = (Context) b33Var2.k(ch.b);
            boolean zI = b33Var2.i(context) | b33Var2.i(uri);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            ek1 ek1Var = null;
            if (zI || objP == zh0Var) {
                objP = new yb((Object) context, (Object) uri, ek1Var, (byte) 21);
                b33Var2.k0(objP);
            }
            Bitmap bitmap2 = (Bitmap) i52.P(null, uri, (v13) objP, b33Var2, (i4 & 112) | 6).getValue();
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = wl1.i(1.0f, b33Var2);
            }
            a86 a86Var = (a86) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = n62.N(new dy5(0L));
                b33Var2.k0(objP3);
            }
            zq5 zq5Var = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                objP4 = wl1.i(1.0f, b33Var2);
            }
            a86 a86Var2 = (a86) objP4;
            String strI = un9.i(R.string.playlists_cover_crop, b33Var2);
            String strI2 = un9.i(R.string.library_ok, b33Var2);
            boolean z = bitmap2 != null;
            boolean zI2 = ((i4 & 14) == 4 || b33Var2.i(wp7Var)) | b33Var2.i(bitmap2) | ((i4 & 7168) == 2048) | ((i4 & 896) == 256);
            Object objP5 = b33Var2.P();
            if (zI2 || objP5 == zh0Var) {
                bitmap = bitmap2;
                u01 u01Var = new u01(bitmap, wp7Var, h13Var, f13Var, a86Var2, a86Var, zq5Var);
                b33Var2.k0(u01Var);
                objP5 = u01Var;
            } else {
                bitmap = bitmap2;
            }
            b33Var = b33Var2;
            v62.f(strI, f13Var, strI2, z, (f13) objP5, un9.i(R.string.library_cancel, b33Var2), false, false, false, null, rw.Y(-920309628, new gh4(a86Var2, bitmap, a86Var, zq5Var, (byte) 22), b33Var2), b33Var, (i4 >> 3) & 112, 1984);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 2, i2, wp7Var, uri, f13Var, h13Var);
        }
    }

    public static final Uri b0(Context context, File file) {
        context.getClass();
        Uri uriC = FileProvider.c(context, context.getPackageName() + ".lyricsshare", file);
        uriC.getClass();
        return uriC;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x01e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0272 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0440  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(ll5 ll5Var, wb4 wb4Var, final x46 x46Var, final boolean z, final boolean z2, final tr2 tr2Var, final boolean z3, final i46 i46Var, lb0 lb0Var, at atVar, mb0 mb0Var, xs xsVar, final h13 h13Var, lf1 lf1Var, final int i2, final int i3, final int i4) {
        int i5;
        lb0 lb0Var2;
        int i6;
        int i7;
        int i8;
        int i9;
        ll5 ll5Var2;
        wb4 wb4Var2;
        b33 b33Var;
        final at atVar2;
        final mb0 mb0Var2;
        final lb0 lb0Var3;
        final xs xsVar2;
        at atVar3;
        mb0 mb0Var3;
        int i10;
        xs xsVar3;
        int i11;
        zq5 zq5VarT;
        boolean z4;
        Object objP;
        zh0 zh0Var;
        int i12;
        t44 t44Var;
        boolean z5;
        Object objP2;
        Object objP3;
        im1 im1Var;
        t63 t63Var;
        jm8 jm8Var;
        int i13;
        boolean zE;
        Object objP4;
        lb0 lb0Var4;
        zh0 zh0Var2;
        b33 b33Var2;
        int i14;
        int i15;
        boolean z6;
        at atVar4;
        xs xsVar4;
        wb4 wb4Var3;
        t44 t44Var2;
        boolean z7;
        ll5 ll5VarH0;
        boolean z8;
        Object objP5;
        boolean z9 = z;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(924924659);
        if ((i2 & 6) == 0) {
            i5 = (b33Var3.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= b33Var3.g(wb4Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= b33Var3.g(x46Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= b33Var3.h(z9) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= b33Var3.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= b33Var3.g(tr2Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= b33Var3.h(z3) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= b33Var3.g(i46Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= 33554432;
        }
        int i16 = i4 & 512;
        if (i16 != 0) {
            i5 |= 805306368;
            lb0Var2 = lb0Var;
        } else {
            lb0Var2 = lb0Var;
            if ((i2 & 805306368) == 0) {
                i5 |= b33Var3.g(lb0Var2) ? 536870912 : 268435456;
            }
        }
        int i17 = i4 & 1024;
        if (i17 != 0) {
            i7 = i3 | 6;
            i6 = i17;
        } else if ((i3 & 6) == 0) {
            i6 = i17;
            i7 = i3 | (b33Var3.g(atVar) ? 4 : 2);
        } else {
            i6 = i17;
            i7 = i3;
        }
        int i18 = i4 & 2048;
        if (i18 != 0) {
            i7 |= 48;
            i8 = i18;
        } else if ((i3 & 48) == 0) {
            i8 = i18;
            i7 |= b33Var3.g(mb0Var) ? 32 : 16;
        } else {
            i8 = i18;
        }
        int i19 = i7;
        int i20 = i4 & 4096;
        if (i20 != 0) {
            i9 = i19 | 384;
        } else if ((i3 & 384) == 0) {
            i9 = i19 | (b33Var3.g(xsVar) ? 256 : 128);
        } else {
            i9 = i19;
        }
        if ((i3 & 3072) == 0) {
            i9 |= b33Var3.i(h13Var) ? 2048 : 1024;
        }
        int i21 = i9;
        if (b33Var3.S(i5 & 1, ((i5 & 306783379) == 306783378 && (i21 & 1171) == 1170) ? false : true)) {
            b33Var3.X();
            if ((i2 & 1) == 0 || b33Var3.B()) {
                int i22 = i5 & (-234881025);
                if (i16 != 0) {
                    lb0Var2 = null;
                }
                atVar3 = i6 != 0 ? null : atVar;
                mb0Var3 = i8 != 0 ? null : mb0Var;
                i10 = i22;
                if (i20 != 0) {
                    xsVar3 = null;
                }
                b33Var3.r();
                int i23 = i10 >> 3;
                i11 = i23 & 14;
                int i24 = ((i21 >> 6) & 112) | i11;
                zq5VarT = n62.T(h13Var, b33Var3);
                int i25 = i10;
                z4 = (((i24 & 14) ^ 6) <= 4 && b33Var3.g(wb4Var)) || (i24 & 6) == 4;
                objP = b33Var3.P();
                zh0Var = kf1.a;
                if (z4 || objP == zh0Var) {
                    o94 o94Var = new o94();
                    i12 = i11;
                    o94Var.a = new b86(Integer.MAX_VALUE);
                    o94Var.b = new b86(Integer.MAX_VALUE);
                    s57 s57Var = s57.i0;
                    ay3 ay3Var = new ay3(zq5VarT, (byte) 8);
                    z44 z44Var = o98.a;
                    objP = new r84(new j12(new wz3(new j12(ay3Var, s57Var), wb4Var, o94Var, (byte) 2), s57Var), pj8.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2);
                    b33Var3.k0(objP);
                } else {
                    i12 = i11;
                }
                t44Var = (t44) objP;
                int i26 = i25 >> 9;
                int i27 = i12 | (i26 & 112);
                z5 = ((((i27 & 112) ^ 48) > 32 && b33Var3.h(z2)) || (i27 & 48) == 32) | ((((i27 & 14) ^ 6) <= 4 && b33Var3.g(wb4Var)) || (i27 & 6) == 4);
                objP2 = b33Var3.P();
                if (z5 || objP2 == zh0Var) {
                    objP2 = new db4(wb4Var, z2);
                    b33Var3.k0(objP2);
                }
                bb4 bb4Var = (bb4) objP2;
                objP3 = b33Var3.P();
                if (objP3 == zh0Var) {
                    objP3 = mj7.s0(b33Var3);
                    b33Var3.k0(objP3);
                }
                im1Var = (im1) objP3;
                t63Var = (t63) b33Var3.k(jg1.h);
                jm8Var = ((Boolean) b33Var3.k(jg1.z)).booleanValue() ? null : km8.a;
                i13 = i25 & 112;
                int i28 = i21 << 18;
                int i29 = (i25 & 65520) | (i26 & 3670016) | (i28 & 29360128) | (i28 & 234881024) | ((i21 << 27) & 1879048192);
                zE = ((((i29 & 896) ^ 384) > 256 && b33Var3.g(x46Var)) || (i29 & 384) == 256) | ((((i29 & 112) ^ 48) <= 32 && b33Var3.g(wb4Var)) || (i29 & 48) == 32) | ((((i29 & 7168) ^ 3072) > 2048 && b33Var3.h(z9)) || (i29 & 3072) == 2048) | ((((57344 & i29) ^ 24576) > 16384 && b33Var3.h(z2)) || (i29 & 24576) == 16384) | b33Var3.e(0) | ((((i29 & 3670016) ^ 1572864) > 1048576 && b33Var3.g(lb0Var2)) || (i29 & 1572864) == 1048576) | ((((i29 & 29360128) ^ 12582912) > 8388608 && b33Var3.g(mb0Var3)) || (i29 & 12582912) == 8388608) | ((((i29 & 234881024) ^ 100663296) > 67108864 && b33Var3.g(xsVar3)) || (i29 & 100663296) == 67108864) | ((((i29 & 1879048192) ^ 805306368) > 536870912 && b33Var3.g(atVar3)) || (i29 & 805306368) == 536870912) | b33Var3.g(t63Var) | b33Var3.g(jm8Var);
                objP4 = b33Var3.P();
                if (zE || objP4 == zh0Var) {
                    xs xsVar5 = xsVar3;
                    lb0Var4 = lb0Var2;
                    zh0Var2 = zh0Var;
                    b33Var2 = b33Var3;
                    i14 = i13;
                    i15 = 4;
                    pb4 pb4Var = new pb4(wb4Var, z2, x46Var, z9, t44Var, atVar3, xsVar5, im1Var, t63Var, jm8Var, lb0Var4, mb0Var3);
                    z6 = z2;
                    atVar4 = atVar3;
                    xsVar4 = xsVar5;
                    wb4Var3 = wb4Var;
                    t44Var2 = t44Var;
                    z9 = z9;
                    b33Var2.k0(pb4Var);
                    objP4 = pb4Var;
                } else {
                    t44Var2 = t44Var;
                    i14 = i13;
                    xsVar4 = xsVar3;
                    b33Var2 = b33Var3;
                    zh0Var2 = zh0Var;
                    lb0Var4 = lb0Var2;
                    i15 = 4;
                    z6 = z2;
                    atVar4 = atVar3;
                    wb4Var3 = wb4Var;
                }
                ma4 ma4Var = (ma4) objP4;
                q26 q26Var = !z6 ? q26.X : q26.Y;
                if (z3) {
                    z7 = false;
                    b33Var2.b0(-2076718545);
                    b33Var2.q(false);
                    ll5VarH0 = il5.b;
                } else {
                    b33Var2.b0(-2077147368);
                    boolean zE2 = ((((i23 & 14) ^ 6) > i15 && b33Var2.g(wb4Var3)) || (i23 & 6) == i15) | b33Var2.e(0);
                    Object objP6 = b33Var2.P();
                    if (zE2 || objP6 == zh0Var2) {
                        objP6 = new ib4(wb4Var3);
                        b33Var2.k0(objP6);
                    }
                    ll5VarH0 = mj7.H0((ib4) objP6, wb4Var3.p, z9, q26Var);
                    z7 = false;
                    b33Var2.q(false);
                }
                z8 = i14 != 32 ? z7 : true;
                objP5 = b33Var2.P();
                if (!z8 || objP5 == zh0Var2) {
                    objP5 = new yv(wb4Var3, (byte) 8);
                    b33Var2.k0(objP5);
                }
                ll5Var2 = ll5Var;
                t44 t44Var3 = t44Var2;
                wb4 wb4Var4 = wb4Var3;
                ll5 ll5VarK0 = tt3.K0(eh9.o0(ah.F(ll5Var2.c(wb4Var3.m).c(wb4Var3.n), t44Var2, bb4Var, q26Var, z3, z9).c(ll5VarH0), wb4Var3.o), wb4Var4, q26Var, i46Var, z3, z, tr2Var, wb4Var3.g, i52.T(z9, z6, (f13) objP5, b33Var2, i26 & 126));
                wb4Var2 = wb4Var4;
                b33Var = b33Var2;
                f72.c(t44Var3, ll5VarK0, wb4Var2.q, ma4Var, b33Var, 0);
                atVar2 = atVar4;
                lb0Var3 = lb0Var4;
                mb0Var2 = mb0Var3;
                xsVar2 = xsVar4;
            } else {
                b33Var3.V();
                atVar3 = atVar;
                mb0Var3 = mb0Var;
                i10 = i5 & (-234881025);
            }
            xsVar3 = xsVar;
            b33Var3.r();
            int i232 = i10 >> 3;
            i11 = i232 & 14;
            int i242 = ((i21 >> 6) & 112) | i11;
            zq5VarT = n62.T(h13Var, b33Var3);
            int i252 = i10;
            if (((i242 & 14) ^ 6) <= 4) {
                objP = b33Var3.P();
                zh0Var = kf1.a;
                if (z4) {
                    o94 o94Var2 = new o94();
                    i12 = i11;
                    o94Var2.a = new b86(Integer.MAX_VALUE);
                    o94Var2.b = new b86(Integer.MAX_VALUE);
                    s57 s57Var2 = s57.i0;
                    ay3 ay3Var2 = new ay3(zq5VarT, (byte) 8);
                    z44 z44Var2 = o98.a;
                    objP = new r84(new j12(new wz3(new j12(ay3Var2, s57Var2), wb4Var, o94Var2, (byte) 2), s57Var2), pj8.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2);
                    b33Var3.k0(objP);
                    t44Var = (t44) objP;
                    int i262 = i252 >> 9;
                    int i272 = i12 | (i262 & 112);
                    if (((i272 & 14) ^ 6) <= 4) {
                        if (((i272 & 112) ^ 48) > 32) {
                            z5 = ((((i272 & 112) ^ 48) > 32 && b33Var3.h(z2)) || (i272 & 48) == 32) | ((((i272 & 14) ^ 6) <= 4 && b33Var3.g(wb4Var)) || (i272 & 6) == 4);
                            objP2 = b33Var3.P();
                            if (z5) {
                                objP2 = new db4(wb4Var, z2);
                                b33Var3.k0(objP2);
                                bb4 bb4Var2 = (bb4) objP2;
                                objP3 = b33Var3.P();
                                if (objP3 == zh0Var) {
                                }
                                im1Var = (im1) objP3;
                                t63Var = (t63) b33Var3.k(jg1.h);
                                jm8Var = ((Boolean) b33Var3.k(jg1.z)).booleanValue() ? null : km8.a;
                                i13 = i252 & 112;
                                int i282 = i21 << 18;
                                int i292 = (i252 & 65520) | (i262 & 3670016) | (i282 & 29360128) | (i282 & 234881024) | ((i21 << 27) & 1879048192);
                                if (((i292 & 112) ^ 48) <= 32) {
                                    if (((i292 & 896) ^ 384) > 256) {
                                        if (((i292 & 7168) ^ 3072) > 2048) {
                                            if (((57344 & i292) ^ 24576) > 16384) {
                                                if (((i292 & 3670016) ^ 1572864) > 1048576) {
                                                    if (((i292 & 29360128) ^ 12582912) > 8388608) {
                                                        if (((i292 & 234881024) ^ 100663296) > 67108864) {
                                                            if (((i292 & 1879048192) ^ 805306368) > 536870912) {
                                                                zE = ((((i292 & 896) ^ 384) > 256 && b33Var3.g(x46Var)) || (i292 & 384) == 256) | ((((i292 & 112) ^ 48) <= 32 && b33Var3.g(wb4Var)) || (i292 & 48) == 32) | ((((i292 & 7168) ^ 3072) > 2048 && b33Var3.h(z9)) || (i292 & 3072) == 2048) | ((((57344 & i292) ^ 24576) > 16384 && b33Var3.h(z2)) || (i292 & 24576) == 16384) | b33Var3.e(0) | ((((i292 & 3670016) ^ 1572864) > 1048576 && b33Var3.g(lb0Var2)) || (i292 & 1572864) == 1048576) | ((((i292 & 29360128) ^ 12582912) > 8388608 && b33Var3.g(mb0Var3)) || (i292 & 12582912) == 8388608) | ((((i292 & 234881024) ^ 100663296) > 67108864 && b33Var3.g(xsVar3)) || (i292 & 100663296) == 67108864) | ((((i292 & 1879048192) ^ 805306368) > 536870912 && b33Var3.g(atVar3)) || (i292 & 805306368) == 536870912) | b33Var3.g(t63Var) | b33Var3.g(jm8Var);
                                                                objP4 = b33Var3.P();
                                                                if (zE) {
                                                                    xs xsVar52 = xsVar3;
                                                                    lb0Var4 = lb0Var2;
                                                                    zh0Var2 = zh0Var;
                                                                    b33Var2 = b33Var3;
                                                                    i14 = i13;
                                                                    i15 = 4;
                                                                    pb4 pb4Var2 = new pb4(wb4Var, z2, x46Var, z9, t44Var, atVar3, xsVar52, im1Var, t63Var, jm8Var, lb0Var4, mb0Var3);
                                                                    z6 = z2;
                                                                    atVar4 = atVar3;
                                                                    xsVar4 = xsVar52;
                                                                    wb4Var3 = wb4Var;
                                                                    t44Var2 = t44Var;
                                                                    z9 = z9;
                                                                    b33Var2.k0(pb4Var2);
                                                                    objP4 = pb4Var2;
                                                                    ma4 ma4Var2 = (ma4) objP4;
                                                                    q26 q26Var2 = !z6 ? q26.X : q26.Y;
                                                                    if (z3) {
                                                                    }
                                                                    if (i14 != 32) {
                                                                    }
                                                                    objP5 = b33Var2.P();
                                                                    if (!z8) {
                                                                        objP5 = new yv(wb4Var3, (byte) 8);
                                                                        b33Var2.k0(objP5);
                                                                        ll5Var2 = ll5Var;
                                                                        t44 t44Var32 = t44Var2;
                                                                        wb4 wb4Var42 = wb4Var3;
                                                                        ll5 ll5VarK02 = tt3.K0(eh9.o0(ah.F(ll5Var2.c(wb4Var3.m).c(wb4Var3.n), t44Var2, bb4Var2, q26Var2, z3, z9).c(ll5VarH0), wb4Var3.o), wb4Var42, q26Var2, i46Var, z3, z, tr2Var, wb4Var3.g, i52.T(z9, z6, (f13) objP5, b33Var2, i262 & 126));
                                                                        wb4Var2 = wb4Var42;
                                                                        b33Var = b33Var2;
                                                                        f72.c(t44Var32, ll5VarK02, wb4Var2.q, ma4Var2, b33Var, 0);
                                                                        atVar2 = atVar4;
                                                                        lb0Var3 = lb0Var4;
                                                                        mb0Var2 = mb0Var3;
                                                                        xsVar2 = xsVar4;
                                                                    }
                                                                }
                                                            } else {
                                                                zE = ((((i292 & 896) ^ 384) > 256 && b33Var3.g(x46Var)) || (i292 & 384) == 256) | ((((i292 & 112) ^ 48) <= 32 && b33Var3.g(wb4Var)) || (i292 & 48) == 32) | ((((i292 & 7168) ^ 3072) > 2048 && b33Var3.h(z9)) || (i292 & 3072) == 2048) | ((((57344 & i292) ^ 24576) > 16384 && b33Var3.h(z2)) || (i292 & 24576) == 16384) | b33Var3.e(0) | ((((i292 & 3670016) ^ 1572864) > 1048576 && b33Var3.g(lb0Var2)) || (i292 & 1572864) == 1048576) | ((((i292 & 29360128) ^ 12582912) > 8388608 && b33Var3.g(mb0Var3)) || (i292 & 12582912) == 8388608) | ((((i292 & 234881024) ^ 100663296) > 67108864 && b33Var3.g(xsVar3)) || (i292 & 100663296) == 67108864) | ((((i292 & 1879048192) ^ 805306368) > 536870912 && b33Var3.g(atVar3)) || (i292 & 805306368) == 536870912) | b33Var3.g(t63Var) | b33Var3.g(jm8Var);
                                                                objP4 = b33Var3.P();
                                                                if (zE) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            z5 = ((((i272 & 112) ^ 48) > 32 && b33Var3.h(z2)) || (i272 & 48) == 32) | ((((i272 & 14) ^ 6) <= 4 && b33Var3.g(wb4Var)) || (i272 & 6) == 4);
                            objP2 = b33Var3.P();
                            if (z5) {
                            }
                        }
                    }
                }
            } else {
                objP = b33Var3.P();
                zh0Var = kf1.a;
                if (z4) {
                }
            }
        } else {
            ll5Var2 = ll5Var;
            wb4Var2 = wb4Var;
            b33Var = b33Var3;
            b33Var.V();
            atVar2 = atVar;
            mb0Var2 = mb0Var;
            lb0Var3 = lb0Var2;
            xsVar2 = xsVar;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final wb4 wb4Var5 = wb4Var2;
            final ll5 ll5Var3 = ll5Var2;
            zb7VarU.d = new v13() { // from class: nb4
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    int iT02 = o42.t0(i3);
                    d6.c(ll5Var3, wb4Var5, x46Var, z, z2, tr2Var, z3, i46Var, lb0Var3, atVar2, mb0Var2, xsVar2, h13Var, (lf1) obj, iT0, iT02, i4);
                    return dj9.a;
                }
            };
        }
    }

    public static void c0(List list, tt6 tt6Var, int i2, int i3) {
        for (int size = list.size() - 1; size > i3; size--) {
            if (tt6Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            list.remove(i4);
        }
    }

    public static final void d(wp7 wp7Var, e56 e56Var, String str, ArrayList arrayList, f13 f13Var, lf1 lf1Var, int i2) {
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1607266819);
        int i3 = i2 | (b33Var.i(wp7Var) ? 4 : 2) | (b33Var.g(str) ? 256 : 128) | (b33Var.g(arrayList) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            js5.w0.i(wp7Var, e56Var, str, arrayList, f13Var, b33Var, (i3 & 7168) | (i3 & 14) | 196664 | (i3 & 896) | 24576);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(wp7Var, e56Var, str, arrayList, f13Var, i2, (byte) 10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Icon d0(IconCompat iconCompat, Context context) throws FileNotFoundException {
        Icon iconCreateWithBitmap;
        InputStream inputStreamOpenInputStream;
        int i2 = iconCompat.a;
        String strG = null;
        switch (i2) {
            case -1:
                return (Icon) iconCompat.b;
            case 0:
            default:
                qi0.n("Unknown type");
                return null;
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.b);
                break;
            case 2:
                if (i2 == -1) {
                    Object obj = iconCompat.b;
                    if (Build.VERSION.SDK_INT >= 28) {
                        strG = tj1.g(obj);
                    } else {
                        try {
                            strG = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException e2) {
                            Log.e("IconCompat", "Unable to get icon package", e2);
                        } catch (NoSuchMethodException e3) {
                            Log.e("IconCompat", "Unable to get icon package", e3);
                        } catch (InvocationTargetException e4) {
                            Log.e("IconCompat", "Unable to get icon package", e4);
                        }
                    }
                } else {
                    if (i2 != 2) {
                        df5.t("called getResPackage() on ", iconCompat);
                        return null;
                    }
                    String str = iconCompat.j;
                    strG = (str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.b).split(":", -1)[0] : iconCompat.j;
                }
                iconCreateWithBitmap = Icon.createWithResource(strG, iconCompat.e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.b, iconCompat.e, iconCompat.f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.b);
                break;
            case 5:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) iconCompat.b);
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    iconCreateWithBitmap = k4.b(iconCompat.d());
                    break;
                } else {
                    if (context == null) {
                        df5.u("Context is required to resolve the file uri of the icon: ", iconCompat.d());
                        return null;
                    }
                    Uri uriD = iconCompat.d();
                    String scheme = uriD.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriD);
                        } catch (Exception e5) {
                            Log.w("IconCompat", "Unable to load image from URI: " + uriD, e5);
                            inputStreamOpenInputStream = null;
                            if (inputStreamOpenInputStream != null) {
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            df5.r("Cannot load adaptive icon from uri: ", iconCompat.d());
                            return null;
                        }
                        iconCreateWithBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                        break;
                    } else {
                        try {
                            inputStreamOpenInputStream = new FileInputStream(new File((String) iconCompat.b));
                        } catch (FileNotFoundException e6) {
                            Log.w("IconCompat", "Unable to load image from path: " + uriD, e6);
                            inputStreamOpenInputStream = null;
                            if (inputStreamOpenInputStream != null) {
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                        }
                    }
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.h;
        if (mode != IconCompat.k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    public static final void e(wp7 wp7Var, fk6 fk6Var, ArrayList arrayList, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-589611246);
        int i3 = i2 | (b33Var.i(wp7Var) ? 4 : 2) | (b33Var.g(fk6Var) ? 32 : 16) | (b33Var.g(arrayList) ? 256 : 128) | (b33Var.i(f13Var2) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            js5.w0.j(wp7Var, fk6Var, arrayList, f13Var, f13Var2, b33Var, (i3 & 14) | 196616 | (i3 & 112) | (i3 & 896) | 3072 | (i3 & 57344));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(wp7Var, fk6Var, arrayList, f13Var, f13Var2, i2, (byte) 9);
        }
    }

    public static String e0(long j2) {
        return "InlineDensity(density=" + Float.intBitsToFloat((int) (j2 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j2 & 4294967295L)) + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0501  */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v40, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        zb7 zb7VarU;
        wv4 wv4Var;
        Context context;
        byte b2;
        Object obj;
        Object gbVar;
        String str;
        boolean z;
        ge2 ge2Var;
        zq5 zq5Var;
        boolean z2;
        Object obj2;
        ek1 ek1Var;
        pj8 pj8Var;
        fk6 fk6Var;
        pj8 pj8Var2;
        boolean z3;
        v13 v13Var;
        h13 h13Var;
        boolean zG;
        Object obj3;
        fk6 fk6Var2;
        int i3;
        Object obj4;
        ?? r10;
        b33 b33Var2;
        Object obj5;
        boolean z4;
        Object obj6;
        wp7 wp7Var2 = wp7Var;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1585246978);
        int i4 = i2 | (b33Var3.i(wp7Var2) ? 4 : 2);
        byte b3 = 1;
        byte b4 = 0;
        if (b33Var3.S(i4 & 1, (i4 & 3) != 2)) {
            bq bqVar = wp7Var2.a;
            Context context2 = (Context) b33Var3.k(ch.b);
            String str2 = (String) wp7Var2.d.get("id");
            if (str2 == null) {
                zb7VarU = b33Var3.u();
                if (zb7VarU == null) {
                    return;
                } else {
                    wv4Var = new wv4(wp7Var2, i2, b4);
                }
            } else {
                aj0 aj0Var = bqVar.e;
                boolean zG2 = b33Var3.g(str2);
                Object objP = b33Var3.P();
                Object obj7 = kf1.a;
                Object obj8 = objP;
                if (zG2 || objP == obj7) {
                    tj6 tj6VarW = bqVar.a().w();
                    tj6VarW.getClass();
                    Object objR = t32.r(tj6VarW.a, new String[]{"playlist"}, new y05(str2, (byte) 25));
                    b33Var3.k0(objR);
                    obj8 = objR;
                }
                js2 js2Var = (js2) obj8;
                Boolean bool = Boolean.FALSE;
                ek1 ek1Var2 = null;
                g76 g76Var = new g76(bool, null);
                boolean zI = b33Var3.i(js2Var);
                Object objP2 = b33Var3.P();
                Object obj9 = objP2;
                if (zI || objP2 == obj7) {
                    Object p04Var = new p04(js2Var, ek1Var2, b3);
                    b33Var3.k0(p04Var);
                    obj9 = p04Var;
                }
                zq5 zq5VarP = i52.P(g76Var, str2, (v13) obj9, b33Var3, 6);
                boolean zG3 = b33Var3.g(str2);
                Object objP3 = b33Var3.P();
                Object obj10 = objP3;
                if (zG3 || objP3 == obj7) {
                    tj6 tj6VarW2 = bqVar.a().w();
                    tj6VarW2.getClass();
                    Object objR2 = t32.r(tj6VarW2.a, new String[]{"playlist_song", "song"}, new y05(str2, (byte) 26));
                    b33Var3.k0(objR2);
                    obj10 = objR2;
                }
                zq5 zq5VarM = m52.m((js2) obj10, null, b33Var3, 48, 6);
                boolean zG4 = b33Var3.g(str2);
                Object objP4 = b33Var3.P();
                Object obj11 = objP4;
                if (zG4 || objP4 == obj7) {
                    Object objC = bqVar.a().w().c(str2);
                    b33Var3.k0(objC);
                    obj11 = objC;
                }
                ge2 ge2Var2 = ge2.X;
                zq5 zq5VarM2 = m52.m((js2) obj11, ge2Var2, b33Var3, 48, 6);
                pj8 pj8VarV1 = aj0Var.v1(ce4.u, b33Var3, 0);
                pj8 pj8VarV12 = aj0Var.v1(ce4.v, b33Var3, 0);
                pj8 pj8VarV13 = aj0Var.v1(ce4.w, b33Var3, 0);
                pj8 pj8VarV14 = aj0Var.v1(ce4.x, b33Var3, 0);
                pj8 pj8VarV15 = aj0Var.v1(ce4.D, b33Var3, 0);
                Object objP5 = b33Var3.P();
                Object obj12 = objP5;
                if (objP5 == obj7) {
                    Object objN = n62.N(bool);
                    b33Var3.k0(objN);
                    obj12 = objN;
                }
                zq5 zq5Var2 = (zq5) obj12;
                Object objP6 = b33Var3.P();
                Object obj13 = objP6;
                if (objP6 == obj7) {
                    Object objN2 = n62.N(bool);
                    b33Var3.k0(objN2);
                    obj13 = objN2;
                }
                zq5 zq5Var3 = (zq5) obj13;
                boolean zI2 = b33Var3.i(bqVar) | b33Var3.g(str2);
                Object objP7 = b33Var3.P();
                if (zI2 || objP7 == obj7) {
                    context = context2;
                    b2 = 1;
                    Object y62Var = new y62(bqVar, str2, null, b2);
                    b33Var3.k0(y62Var);
                    obj = y62Var;
                } else {
                    context = context2;
                    b2 = 1;
                    obj = objP7;
                }
                mj7.W(b33Var3, (v13) obj, str2);
                if (((Boolean) ((g76) zq5VarP.getValue()).X).booleanValue()) {
                    fk6 fk6Var3 = (fk6) ((g76) zq5VarP.getValue()).Y;
                    if (fk6Var3 == null) {
                        b33Var3.b0(1368783545);
                        byte b5 = ((i4 & 14) == 4 || b33Var3.i(wp7Var2)) ? b2 : (byte) 0;
                        Object objP8 = b33Var3.P();
                        if (b5 != 0 || objP8 == obj7) {
                            z4 = false;
                            Object cw4Var = new cw4(wp7Var2, null, false ? 1 : 0);
                            b33Var3.k0(cw4Var);
                            obj6 = cw4Var;
                        } else {
                            z4 = false;
                            obj6 = objP8;
                        }
                        mj7.W(b33Var3, (v13) obj6, dj9.a);
                        b33Var3.q(z4);
                        zb7VarU = b33Var3.u();
                        if (zb7VarU == null) {
                            return;
                        } else {
                            wv4Var = new wv4(wp7Var2, i2, (byte) 3);
                        }
                    } else {
                        boolean z5 = fk6Var3.f;
                        String str3 = fk6Var3.d;
                        b33Var3.b0(1368886372);
                        b33Var3.q(false);
                        boolean zI3 = b33Var3.i(fk6Var3) | b33Var3.i(bqVar) | b33Var3.g(str2);
                        Object objP9 = b33Var3.P();
                        if (zI3 || objP9 == obj7) {
                            str = str3;
                            z = z5;
                            ge2Var = ge2Var2;
                            zq5Var = zq5Var2;
                            z2 = true;
                            obj2 = obj7;
                            ek1Var = null;
                            pj8Var = pj8VarV1;
                            gbVar = new gb(fk6Var3, bqVar, str2, ek1Var, (byte) 11);
                            fk6Var = fk6Var3;
                            str2 = str2;
                            b33Var3.k0(gbVar);
                        } else {
                            gbVar = objP9;
                            z = z5;
                            ge2Var = ge2Var2;
                            str = str3;
                            zq5Var = zq5Var2;
                            z2 = true;
                            fk6Var = fk6Var3;
                            obj2 = obj7;
                            pj8Var = pj8VarV1;
                            ek1Var = null;
                        }
                        mj7.W(b33Var3, (v13) gbVar, str);
                        Object objZ0 = z ? w02.z0(str2, b33Var3, 0) : ek1Var;
                        String str4 = fk6Var.e;
                        boolean zG5 = b33Var3.g(str4) | b33Var3.i(bqVar);
                        Object objP10 = b33Var3.P();
                        Object obj14 = objP10;
                        if (zG5 || objP10 == obj2) {
                            Object ybVar = new yb(bqVar, ek1Var, str4);
                            b33Var3.k0(ybVar);
                            obj14 = ybVar;
                        }
                        String str5 = str;
                        zq5 zq5VarP2 = i52.P(ek1Var, str4, (v13) obj14, b33Var3, 6);
                        List list = (List) zq5VarM.getValue();
                        ag2 ag2Var = (ag2) pj8Var.getValue();
                        Boolean bool2 = (Boolean) pj8VarV12.getValue();
                        bool2.getClass();
                        Boolean bool3 = (Boolean) pj8VarV15.getValue();
                        bool3.getClass();
                        Object[] objArr = {list, ag2Var, bool2, bool3};
                        boolean zG6 = b33Var3.g(zq5VarM) | b33Var3.g(pj8VarV15) | b33Var3.g(pj8Var) | b33Var3.g(pj8VarV12);
                        pj8 pj8Var3 = pj8Var;
                        Object objP11 = b33Var3.P();
                        if (zG6 || objP11 == obj2) {
                            pj8Var2 = pj8VarV12;
                            objP11 = new f81(zq5VarM, pj8VarV15, pj8Var3, pj8Var2, null);
                            b33Var3.k0(objP11);
                        } else {
                            pj8Var2 = pj8VarV12;
                        }
                        zq5 zq5VarQ = i52.Q(objArr, (v13) objP11, b33Var3);
                        List list2 = (List) zq5VarQ.getValue();
                        if (list2 == null) {
                            list2 = ge2Var;
                        }
                        ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((rk4) it.next()).b);
                        }
                        boolean z6 = (!z || ((Boolean) pj8VarV13.getValue()).booleanValue()) ? false : z2;
                        il6 il6Var = il6.a;
                        boolean z7 = il6.e(str5) != null ? z2 : false;
                        String str6 = fk6Var.b;
                        List list3 = (List) zq5VarQ.getValue();
                        String str7 = fk6Var.b;
                        String strI = un9.i(R.string.playlists_empty_local, b33Var3);
                        if (z6) {
                            z3 = z6;
                            if (((ag2) pj8Var3.getValue()) == ag2.X) {
                                b33Var3.b0(1374555993);
                                boolean zG7 = b33Var3.g(zq5VarQ) | b33Var3.i(bqVar) | b33Var3.g(str2);
                                Object objP12 = b33Var3.P();
                                if (zG7 || objP12 == obj2) {
                                    Object t4Var = new t4((Object) bqVar, (Object) zq5VarQ, (Object) str2, (byte) 29);
                                    b33Var3.k0(t4Var);
                                    obj5 = t4Var;
                                } else {
                                    obj5 = objP12;
                                }
                                b33Var3.q(false);
                                v13Var = (v13) obj5;
                            }
                            if (z3 || !((Boolean) pj8VarV14.getValue()).booleanValue()) {
                                b33Var3.b0(1375060703);
                                b33Var3.q(false);
                                h13Var = null;
                            } else {
                                b33Var3.b0(1374968107);
                                boolean zI4 = b33Var3.i(bqVar) | b33Var3.g(str2);
                                Object objP13 = b33Var3.P();
                                Object obj15 = objP13;
                                if (zI4 || objP13 == obj2) {
                                    Object hcVar = new hc(bqVar, str2, (byte) 5);
                                    b33Var3.k0(hcVar);
                                    obj15 = hcVar;
                                }
                                b33Var3.q(false);
                                h13Var = (h13) obj15;
                            }
                            zG = b33Var3.g(str2);
                            Object objP14 = b33Var3.P();
                            obj3 = objP14;
                            if (!zG || objP14 == obj2) {
                                Object k52Var = new k52(str2, (byte) 28);
                                b33Var3.k0(k52Var);
                                obj3 = k52Var;
                            }
                            h13 h13Var2 = (h13) obj3;
                            fk6 fk6Var4 = fk6Var;
                            String str8 = str2;
                            ce1 ce1VarY = rw.Y(1444980295, new dn((Object) arrayList, (Object) wp7Var, (Object) fk6Var4, objZ0, context, (pj8) zq5VarP2, (Object) str8, zq5VarM2, (Object) zq5Var, zq5Var3, (byte) 2), b33Var3);
                            ce1 ce1VarY2 = rw.Y(184246654, new mu(aj0Var, pj8Var2, fk6Var4, pj8VarV13, pj8Var3), b33Var3);
                            int i5 = i4 & 14;
                            Object obj16 = obj2;
                            dt1.C(wp7Var, str6, list3, str7, strI, jv7.X, str8, h13Var2, ce1VarY, ce1VarY2, false, null, v13Var, h13Var, null, null, null, null, null, true, false, false, false, null, b33Var3, 906166280 | i5, 805306368, 6, 15191040);
                            b33 b33Var4 = b33Var3;
                            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                                fk6Var2 = fk6Var4;
                                i3 = i5;
                                obj4 = obj16;
                                r10 = 0;
                                b33Var4.b0(1375183588);
                                b33Var2 = b33Var4;
                            } else {
                                b33Var4.b0(1291283712);
                                Object objP15 = b33Var4.P();
                                obj4 = obj16;
                                Object obj17 = objP15;
                                if (objP15 == obj4) {
                                    Object aq4Var = new aq4(zq5Var, (byte) 29);
                                    b33Var4.k0(aq4Var);
                                    obj17 = aq4Var;
                                }
                                f13 f13Var = (f13) obj17;
                                i3 = i5;
                                boolean z8 = i3 == 4 || b33Var4.i(wp7Var);
                                Object objP16 = b33Var4.P();
                                Object obj18 = objP16;
                                if (z8 || objP16 == obj4) {
                                    Object i8Var = new i8(wp7Var, (byte) 9);
                                    b33Var4.k0(i8Var);
                                    obj18 = i8Var;
                                }
                                fk6Var2 = fk6Var4;
                                e(wp7Var, fk6Var2, arrayList, f13Var, (f13) obj18, b33Var4, 3080 | i3);
                                b33Var2 = b33Var4;
                                r10 = 0;
                            }
                            b33Var2.q(r10);
                            if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                                wp7Var2 = wp7Var;
                                b33Var2.b0(1375252036);
                            } else {
                                b33Var2.b0(1291287439);
                                Object objP17 = b33Var2.P();
                                Object obj19 = objP17;
                                if (objP17 == obj4) {
                                    Object yv4Var = new yv4(zq5Var3, r10);
                                    b33Var2.k0(yv4Var);
                                    obj19 = yv4Var;
                                }
                                wp7Var2 = wp7Var;
                                a(wp7Var2, fk6Var2, z7, (f13) obj19, b33Var2, 3080 | i3);
                            }
                            b33Var2.q(r10);
                            b33Var = b33Var2;
                        } else {
                            z3 = z6;
                        }
                        b33Var3.b0(1374881152);
                        b33Var3.q(false);
                        v13Var = null;
                        if (z3) {
                            b33Var3.b0(1375060703);
                            b33Var3.q(false);
                            h13Var = null;
                            zG = b33Var3.g(str2);
                            Object objP142 = b33Var3.P();
                            obj3 = objP142;
                            if (!zG) {
                                Object k52Var2 = new k52(str2, (byte) 28);
                                b33Var3.k0(k52Var2);
                                obj3 = k52Var2;
                                h13 h13Var22 = (h13) obj3;
                                fk6 fk6Var42 = fk6Var;
                                String str82 = str2;
                                ce1 ce1VarY3 = rw.Y(1444980295, new dn((Object) arrayList, (Object) wp7Var, (Object) fk6Var42, objZ0, context, (pj8) zq5VarP2, (Object) str82, zq5VarM2, (Object) zq5Var, zq5Var3, (byte) 2), b33Var3);
                                ce1 ce1VarY22 = rw.Y(184246654, new mu(aj0Var, pj8Var2, fk6Var42, pj8VarV13, pj8Var3), b33Var3);
                                int i52 = i4 & 14;
                                Object obj162 = obj2;
                                dt1.C(wp7Var, str6, list3, str7, strI, jv7.X, str82, h13Var22, ce1VarY3, ce1VarY22, false, null, v13Var, h13Var, null, null, null, null, null, true, false, false, false, null, b33Var3, 906166280 | i52, 805306368, 6, 15191040);
                                b33 b33Var42 = b33Var3;
                                if (((Boolean) zq5Var.getValue()).booleanValue()) {
                                }
                                b33Var2.q(r10);
                                if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                                }
                                b33Var2.q(r10);
                                b33Var = b33Var2;
                            }
                        }
                    }
                } else {
                    zb7VarU = b33Var3.u();
                    if (zb7VarU == null) {
                        return;
                    } else {
                        wv4Var = new wv4(wp7Var2, i2, (byte) 2);
                    }
                }
            }
            zb7VarU.d = wv4Var;
        }
        b33 b33Var5 = b33Var3;
        b33Var5.V();
        b33Var = b33Var5;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            wv4Var = new wv4(wp7Var2, i2, (byte) 1);
            zb7VarU.d = wv4Var;
        }
    }

    public static final String f0(tx7 tx7Var) {
        return i81.Q0(v62.n0(0, tx7Var.f()), ", ", tx7Var.a() + '(', ")", new g94(tx7Var, (byte) 29), 24);
    }

    public static final void g(fc5 fc5Var, List list, f13 f13Var, lf1 lf1Var, int i2) {
        f13 f13Var2;
        zb7 zb7VarU;
        v35 v35Var;
        zq5 zq5Var;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-387401971);
        int i3 = i2 | (b33Var.i(fc5Var) ? 4 : 2) | (b33Var.g(list) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                b33Var.b0(-514800205);
                h(fc5Var, list, f13Var, b33Var, i3 & 1022);
                b33Var.q(false);
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    v35Var = new v35(fc5Var, list, f13Var, i2, (byte) 0);
                    zb7VarU.d = v35Var;
                }
                return;
            }
            f13Var2 = f13Var;
            b33Var.b0(-514736779);
            b33Var.q(false);
            ArrayList arrayListJ0 = rt.J0(new b18[]{b18.TEXT, b18.IMAGE, !n72.G(fc5Var) ? b18.VIDEO : null});
            String strI = un9.i(R.string.lyrics_share_title, b33Var);
            rf4 rf4Var = new rf4((byte) 14);
            boolean zI = b33Var.i(context) | b33Var.i(fc5Var) | ((i3 & 112) == 32);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                zq5Var = zq5Var2;
                kb kbVar = new kb((Object) context, (Object) fc5Var, (Object) list, zq5Var, (byte) 19);
                b33Var.k0(kbVar);
                objP2 = kbVar;
            } else {
                zq5Var = zq5Var2;
            }
            h13 h13Var = (h13) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new w40(f13Var2, zq5Var, (byte) 6);
                b33Var.k0(objP3);
            }
            s22.c(strI, arrayListJ0, null, rf4Var, h13Var, (f13) objP3, null, b33Var, 384, 64);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            v35Var = new v35(fc5Var, list, f13Var2, i2, (byte) 1);
            zb7VarU.d = v35Var;
        }
    }

    public static final hq2 g0(int i2, lf1 lf1Var) {
        return C(((h75) ((b33) lf1Var).k(j75.b)).d, i2);
    }

    public static final void h(fc5 fc5Var, final List list, final f13 f13Var, lf1 lf1Var, int i2) {
        f13 f13Var2;
        Object f81Var;
        String str;
        Context context;
        String str2;
        final Context context2;
        String str3;
        String str4;
        zq5 zq5Var;
        b86 b86Var;
        a86 a86Var;
        zq5 zq5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1354284971);
        int i3 = i2 | (b33Var.i(fc5Var) ? 4 : 2) | (b33Var.g(list) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Context context3 = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            final im1 im1Var = (im1) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = a18.a(context3);
                b33Var.k0(objP2);
            }
            String str5 = (String) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = new y08(str5, 123);
                b33Var.k0(objP3);
            }
            final y08 y08Var = (y08) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = n62.N(y08Var);
                b33Var.k0(objP4);
            }
            zq5 zq5Var3 = (zq5) objP4;
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = n62.N(null);
                b33Var.k0(objP5);
            }
            final zq5 zq5Var4 = (zq5) objP5;
            Object objP6 = b33Var.P();
            if (objP6 == obj) {
                objP6 = fo0.i(0, b33Var);
            }
            b86 b86Var2 = (b86) objP6;
            Object objP7 = b33Var.P();
            if (objP7 == obj) {
                objP7 = wl1.i(1.0f, b33Var);
            }
            a86 a86Var2 = (a86) objP7;
            Object objP8 = b33Var.P();
            if (objP8 == obj) {
                objP8 = n62.N(null);
                b33Var.k0(objP8);
            }
            zq5 zq5Var5 = (zq5) objP8;
            Object objP9 = b33Var.P();
            if (objP9 == obj) {
                objP9 = n62.N(null);
                b33Var.k0(objP9);
            }
            zq5 zq5Var6 = (zq5) objP9;
            Object objP10 = b33Var.P();
            if (objP10 == obj) {
                objP10 = n62.N(ge2.X);
                b33Var.k0(objP10);
            }
            final zq5 zq5Var7 = (zq5) objP10;
            Object objP11 = b33Var.P();
            if (objP11 == obj) {
                objP11 = n62.N(null);
                b33Var.k0(objP11);
            }
            zq5 zq5Var8 = (zq5) objP11;
            Object objP12 = b33Var.P();
            if (objP12 == obj) {
                objP12 = n62.N(Boolean.FALSE);
                b33Var.k0(objP12);
            }
            final zq5 zq5Var9 = (zq5) objP12;
            wc5 wc5Var = fc5Var.d;
            String str6 = fc5Var.a;
            wc5Var.getClass();
            CharSequence charSequence = wc5Var.a;
            String string = charSequence != null ? charSequence.toString() : null;
            if (string == null) {
                string = "";
            }
            CharSequence charSequence2 = wc5Var.b;
            String string2 = charSequence2 != null ? charSequence2.toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            boolean zI = b33Var.i(context3) | b33Var.i(wc5Var);
            Object objP13 = b33Var.P();
            if (zI || objP13 == obj) {
                objP13 = new bn((Object) context3, (Object) wc5Var, zq5Var6, zq5Var7, (ek1) null, (byte) 6);
                zq5Var6 = zq5Var6;
                zq5Var7 = zq5Var7;
                b33Var.k0(objP13);
            }
            mj7.W(b33Var, (v13) objP13, str6);
            int i4 = i3 & 112;
            boolean zI2 = (i4 == 32) | b33Var.i(fc5Var) | b33Var.i(context3);
            Object objP14 = b33Var.P();
            if (zI2 || objP14 == obj) {
                str = str6;
                context = context3;
                str2 = string;
                f81Var = new f81(fc5Var, context, list, zq5Var5, zq5Var4, (ek1) null);
                b33Var.k0(f81Var);
            } else {
                f81Var = objP14;
                str2 = string;
                context = context3;
                str = str6;
            }
            mj7.W(b33Var, (v13) f81Var, str);
            final pt9 pt9Var = (pt9) zq5Var4.getValue();
            final d18 d18Var = (d18) zq5Var5.getValue();
            Object[] objArr = {(y08) zq5Var3.getValue(), (Bitmap) zq5Var6.getValue(), (List) zq5Var7.getValue(), pt9Var, Integer.valueOf(b86Var2.h()), Float.valueOf(a86Var2.h()), d18Var};
            boolean zE = b33Var.e(pt9Var == null ? -1 : pt9Var.ordinal()) | b33Var.i(d18Var) | b33Var.i(context) | (i4 == 32) | b33Var.g(str2) | b33Var.g(string2);
            Object objP15 = b33Var.P();
            if (zE || objP15 == obj) {
                context2 = context;
                str3 = string2;
                str4 = str5;
                zq5Var = zq5Var3;
                String str7 = str2;
                b86Var = b86Var2;
                a86Var = a86Var2;
                zq5Var2 = zq5Var8;
                Object wl8Var = new wl8(pt9Var, d18Var, zq5Var, b86Var, a86Var, context2, list, str7, str3, zq5Var6, zq5Var7, zq5Var2, null);
                str2 = str7;
                b33Var.k0(wl8Var);
                objP15 = wl8Var;
            } else {
                context2 = context;
                str3 = string2;
                str4 = str5;
                zq5Var = zq5Var3;
                b86Var = b86Var2;
                a86Var = a86Var2;
                zq5Var2 = zq5Var8;
            }
            mj7.Z(objArr, (v13) objP15, b33Var);
            final zq5 zq5Var10 = zq5Var;
            final zq5 zq5Var11 = zq5Var6;
            final zq5 zq5Var12 = zq5Var2;
            final a86 a86Var3 = a86Var;
            final String str8 = str2;
            final String str9 = str3;
            final b86 b86Var3 = b86Var;
            final String str10 = str4;
            f13Var2 = f13Var;
            bi1.a(f13Var2, new h22(false, false, false, false, 4071), rw.Y(-1574130636, new v13() { // from class: w35
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        d6.l(0, b33Var2);
                        ll5 ll5VarG0 = rr5.g0(bi1.O(bi1.h(l68.c, ((k76) b33Var2.k(i89.a)).a, oz.z), bi1.k), 16.0f, 12.0f);
                        final zq5 zq5Var13 = zq5Var12;
                        final pt9 pt9Var2 = pt9Var;
                        final d18 d18Var2 = d18Var;
                        final String str11 = str10;
                        final y08 y08Var2 = y08Var;
                        final Context context4 = context2;
                        final zq5 zq5Var14 = zq5Var4;
                        final zq5 zq5Var15 = zq5Var10;
                        final b86 b86Var4 = b86Var3;
                        final a86 a86Var4 = a86Var3;
                        final zq5 zq5Var16 = zq5Var7;
                        final f13 f13Var3 = f13Var;
                        final im1 im1Var2 = im1Var;
                        final List list2 = list;
                        final String str12 = str8;
                        final String str13 = str9;
                        final zq5 zq5Var17 = zq5Var9;
                        final zq5 zq5Var18 = zq5Var11;
                        st3.c(ll5VarG0, null, rw.Y(-979677410, new x13() { // from class: x35
                            @Override // defpackage.x13
                            public final Object d(Object obj4, Object obj5, Object obj6) {
                                ne1 ne1Var;
                                ne1 ne1Var2;
                                ne1 ne1Var3;
                                ne1 ne1Var4;
                                d18 d18Var3;
                                Context context5;
                                final zq5 zq5Var19;
                                final zq5 zq5Var20;
                                final b86 b86Var5;
                                final a86 a86Var5;
                                im1 im1Var3;
                                final zq5 zq5Var21;
                                final zq5 zq5Var22;
                                final pt9 pt9Var3;
                                d18 d18Var4;
                                f13 f13Var4;
                                List list3;
                                String str14;
                                String str15;
                                final zq5 zq5Var23;
                                o18 o18Var;
                                ne1 ne1Var5;
                                zq5 zq5Var24;
                                a86 a86Var6;
                                boolean z;
                                List list4;
                                String str16;
                                ne1 ne1Var6 = t.M0;
                                ne1 ne1Var7 = t.P0;
                                ne1 ne1Var8 = t.N0;
                                ne1 ne1Var9 = t.O0;
                                qe0 qe0Var = (qe0) obj4;
                                lf1 lf1Var3 = (lf1) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                qe0Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((b33) lf1Var3).g(qe0Var) ? 4 : 2;
                                }
                                b33 b33Var3 = (b33) lf1Var3;
                                if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    float fC = (qe0Var.c() * 0.44f) + 0.0f;
                                    mp2 mp2Var = l68.c;
                                    vs vsVar = rw.e;
                                    lb0 lb0Var = t.v0;
                                    ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var3, 0);
                                    int iHashCode = Long.hashCode(b33Var3.U);
                                    sb6 sb6VarM = b33Var3.m();
                                    ll5 ll5VarB = bi1.B(b33Var3, mp2Var);
                                    ff1.l.getClass();
                                    b33Var3.e0();
                                    boolean z2 = b33Var3.T;
                                    f13 f13Var5 = p74.W0;
                                    if (z2) {
                                        b33Var3.l(f13Var5);
                                    } else {
                                        b33Var3.n0();
                                    }
                                    nl8.B(b33Var3, ne1Var9, ka1VarA);
                                    nl8.B(b33Var3, ne1Var8, sb6VarM);
                                    fo0.t(iHashCode, b33Var3, ne1Var7, b33Var3);
                                    nl8.B(b33Var3, ne1Var6, ll5VarB);
                                    st3.c(l68.f(new e84(1.0f, true), 1.0f), t.n0, rw.Y(1342945234, new o71(zq5Var13, (byte) 6), b33Var3), b33Var3, 3120, 4);
                                    il5 il5Var = il5.b;
                                    ll5 ll5VarJ0 = rr5.j0(st3.N(l68.j(il5Var, 0.0f, fC, 1), st3.E(b33Var3), false, 14), 0.0f, 10.0f, 0.0f, 0.0f, 13);
                                    ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var3, 0);
                                    int iHashCode2 = Long.hashCode(b33Var3.U);
                                    sb6 sb6VarM2 = b33Var3.m();
                                    ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarJ0);
                                    b33Var3.e0();
                                    if (b33Var3.T) {
                                        b33Var3.l(f13Var5);
                                    } else {
                                        b33Var3.n0();
                                    }
                                    nl8.B(b33Var3, ne1Var9, ka1VarA2);
                                    nl8.B(b33Var3, ne1Var8, sb6VarM2);
                                    fo0.t(iHashCode2, b33Var3, ne1Var7, b33Var3);
                                    nl8.B(b33Var3, ne1Var6, ll5VarB2);
                                    final pt9 pt9Var4 = pt9Var2;
                                    d18 d18Var5 = d18Var2;
                                    Context context6 = context4;
                                    zq5 zq5Var25 = zq5Var15;
                                    b86 b86Var6 = b86Var4;
                                    a86 a86Var7 = a86Var4;
                                    zq5 zq5Var26 = zq5Var16;
                                    Object obj7 = kf1.a;
                                    if (pt9Var4 == null || d18Var5 == null) {
                                        ne1Var = ne1Var6;
                                        ne1Var2 = ne1Var7;
                                        ne1Var3 = ne1Var8;
                                        ne1Var4 = ne1Var9;
                                        d18Var3 = d18Var5;
                                        context5 = context6;
                                        zq5Var19 = zq5Var26;
                                        zq5Var20 = zq5Var25;
                                        b86Var5 = b86Var6;
                                        a86Var5 = a86Var7;
                                        b33Var3.b0(363824400);
                                        b33Var3.q(false);
                                    } else {
                                        zq5Var19 = zq5Var26;
                                        ArrayList arrayList = d18Var5.a;
                                        b33Var3.b0(362676966);
                                        pt9 pt9Var5 = pt9.LYRICS;
                                        ne1Var = ne1Var6;
                                        pt9 pt9Var6 = pt9.FOCUS;
                                        List listZ = r55.Z(pt9Var6, pt9Var5);
                                        ne1Var2 = ne1Var7;
                                        Object objP16 = b33Var3.P();
                                        ne1Var3 = ne1Var8;
                                        zq5 zq5Var27 = zq5Var14;
                                        if (objP16 == obj7) {
                                            ne1Var5 = ne1Var9;
                                            objP16 = new mq4(zq5Var27, (byte) 10);
                                            b33Var3.k0(objP16);
                                        } else {
                                            ne1Var5 = ne1Var9;
                                        }
                                        j18.m(listZ, pt9Var4, (h13) objP16, b33Var3, 390);
                                        n18 n18Var = ((y08) zq5Var25.getValue()).b;
                                        Object objP17 = b33Var3.P();
                                        if (objP17 == obj7) {
                                            objP17 = new mq4(zq5Var25, (byte) 11);
                                            b33Var3.k0(objP17);
                                        }
                                        j18.h(n18Var, (h13) objP17, b33Var3, 48);
                                        if (pt9Var4 == pt9Var6) {
                                            b33Var3.b0(362898182);
                                            if (arrayList.size() > 1) {
                                                b33Var3.b0(362947410);
                                                String strI = un9.i(R.string.lyrics_share_focus_line, b33Var3);
                                                ps3 ps3VarQ = r55.Q(arrayList);
                                                ArrayList arrayList2 = new ArrayList(j81.r0(ps3VarQ, 10));
                                                Iterator it = ps3VarQ.iterator();
                                                while (true) {
                                                    os3 os3Var = (os3) it;
                                                    str16 = strI;
                                                    if (!os3Var.Z) {
                                                        break;
                                                    }
                                                    arrayList2.add(String.valueOf(os3Var.nextInt() + 1));
                                                    strI = str16;
                                                }
                                                int iH = b86Var6.h();
                                                Object objP18 = b33Var3.P();
                                                if (objP18 == obj7) {
                                                    objP18 = new yn1(b86Var6, (byte) 2);
                                                    b33Var3.k0(objP18);
                                                }
                                                h13 h13Var = (h13) objP18;
                                                zq5Var24 = zq5Var25;
                                                b86Var5 = b86Var6;
                                                a86Var6 = a86Var7;
                                                j18.i(str16, arrayList2, iH, h13Var, b33Var3, 3072);
                                                b33Var3.q(false);
                                            } else {
                                                zq5Var24 = zq5Var25;
                                                b86Var5 = b86Var6;
                                                a86Var6 = a86Var7;
                                                b33Var3.b0(363130000);
                                                b33Var3.q(false);
                                            }
                                            ur9 ur9Var = (ur9) i81.M0(b86Var5.h(), arrayList);
                                            if (ur9Var == null || (list4 = ur9Var.d) == null || !(!list4.isEmpty())) {
                                                z = false;
                                                b33Var3.b0(363251024);
                                            } else {
                                                b33Var3.b0(-958114480);
                                                float fH = a86Var6.h();
                                                Object objP19 = b33Var3.P();
                                                if (objP19 == obj7) {
                                                    objP19 = new m22(a86Var6, (byte) 8);
                                                    b33Var3.k0(objP19);
                                                }
                                                j18.c(fH, (h13) objP19, b33Var3, 48);
                                                z = false;
                                            }
                                            b33Var3.q(z);
                                            b33Var3.q(z);
                                        } else {
                                            zq5Var24 = zq5Var25;
                                            b86Var5 = b86Var6;
                                            a86Var6 = a86Var7;
                                            b33Var3.b0(363276816);
                                            b33Var3.q(false);
                                        }
                                        y08 y08Var3 = (y08) zq5Var24.getValue();
                                        List list5 = (List) zq5Var19.getValue();
                                        Object objP20 = b33Var3.P();
                                        if (objP20 == obj7) {
                                            objP20 = new mq4(zq5Var24, (byte) 12);
                                            b33Var3.k0(objP20);
                                        }
                                        j18.e(y08Var3, list5, str11, (h13) objP20, b33Var3, 3456);
                                        y08 y08Var4 = y08Var2;
                                        boolean zI3 = b33Var3.i(y08Var4) | b33Var3.i(d18Var5) | b33Var3.i(context6);
                                        Object objP21 = b33Var3.P();
                                        if (zI3 || objP21 == obj7) {
                                            zq5 zq5Var28 = zq5Var24;
                                            a86 a86Var8 = a86Var6;
                                            Object u01Var = new u01(y08Var4, d18Var5, context6, zq5Var28, zq5Var27, b86Var5, a86Var8);
                                            d18Var3 = d18Var5;
                                            context5 = context6;
                                            a86Var5 = a86Var8;
                                            ne1Var4 = ne1Var5;
                                            zq5Var20 = zq5Var28;
                                            b33Var3.k0(u01Var);
                                            objP21 = u01Var;
                                        } else {
                                            a86Var5 = a86Var6;
                                            context5 = context6;
                                            ne1Var4 = ne1Var5;
                                            zq5Var20 = zq5Var24;
                                            d18Var3 = d18Var5;
                                        }
                                        eh9.K((f13) objP21, null, false, null, null, null, l6a.d, b33Var3, 805306368, 510);
                                        b33Var3.q(false);
                                    }
                                    b33Var3.q(true);
                                    ll5 ll5VarJ02 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
                                    int iHashCode3 = Long.hashCode(b33Var3.U);
                                    sb6 sb6VarM3 = b33Var3.m();
                                    ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarJ02);
                                    ff1.l.getClass();
                                    b33Var3.e0();
                                    if (b33Var3.T) {
                                        b33Var3.l(f13Var5);
                                    } else {
                                        b33Var3.n0();
                                    }
                                    nl8.B(b33Var3, ne1Var4, el7VarA);
                                    nl8.B(b33Var3, ne1Var3, sb6VarM3);
                                    fo0.t(iHashCode3, b33Var3, ne1Var2, b33Var3);
                                    nl8.B(b33Var3, ne1Var, ll5VarB3);
                                    ce1 ce1Var = l6a.e;
                                    final f13 f13Var6 = f13Var3;
                                    eh9.K(f13Var6, null, false, null, null, null, ce1Var, b33Var3, 805306368, 510);
                                    d6.j(b33Var3, new e84(1.0f, true));
                                    Object objP22 = b33Var3.P();
                                    if (objP22 == obj7) {
                                        ListIterator listIterator = q42.P(context5, false).listIterator(0);
                                        do {
                                            pb3 pb3Var = (pb3) listIterator;
                                            if (!pb3Var.hasNext()) {
                                                w57.n("Collection contains no element matching the predicate.");
                                                return null;
                                            }
                                            o18Var = (o18) pb3Var.next();
                                        } while (o18Var.a != p18.WHATSAPP_STATUS);
                                        b33Var3.k0(o18Var);
                                        objP22 = o18Var;
                                    }
                                    final o18 o18Var2 = (o18) objP22;
                                    final zq5 zq5Var29 = zq5Var17;
                                    boolean z3 = (((Boolean) zq5Var29.getValue()).booleanValue() || pt9Var4 == null || d18Var3 == null) ? false : true;
                                    boolean zE2 = b33Var3.e(pt9Var4 == null ? -1 : pt9Var4.ordinal()) | b33Var3.i(d18Var3);
                                    final im1 im1Var4 = im1Var2;
                                    boolean zI4 = zE2 | b33Var3.i(im1Var4) | b33Var3.i(context5);
                                    final List list6 = list2;
                                    boolean zI5 = zI4 | b33Var3.i(list6);
                                    final String str17 = str12;
                                    boolean zG = zI5 | b33Var3.g(str17);
                                    final String str18 = str13;
                                    boolean zG2 = zG | b33Var3.g(str18) | b33Var3.g(f13Var6) | b33Var3.i(o18Var2);
                                    final d18 d18Var6 = d18Var3;
                                    Object objP23 = b33Var3.P();
                                    final zq5 zq5Var30 = zq5Var18;
                                    if (zG2 || objP23 == obj7) {
                                        final Context context7 = context5;
                                        final a86 a86Var9 = a86Var5;
                                        final b86 b86Var7 = b86Var5;
                                        objP23 = new f13() { // from class: t35
                                            @Override // defpackage.f13
                                            public final Object a() {
                                                Boolean bool = Boolean.TRUE;
                                                zq5 zq5Var31 = zq5Var29;
                                                zq5Var31.setValue(bool);
                                                rr5.Y(im1Var4, null, null, new z35(context7, o18Var2, f13Var6, list6, str17, str18, (y08) zq5Var20.getValue(), d6.i(pt9Var4, d18Var6, b86Var7, a86Var9), zq5Var30, zq5Var19, zq5Var31, null), 3);
                                                return dj9.a;
                                            }
                                        };
                                        im1Var3 = im1Var4;
                                        zq5Var21 = zq5Var29;
                                        zq5Var22 = zq5Var20;
                                        pt9Var3 = pt9Var4;
                                        d18Var4 = d18Var6;
                                        b86Var5 = b86Var7;
                                        a86Var5 = a86Var9;
                                        f13Var4 = f13Var6;
                                        list3 = list6;
                                        str14 = str17;
                                        str15 = str18;
                                        zq5Var23 = zq5Var30;
                                        b33Var3.k0(objP23);
                                    } else {
                                        zq5Var23 = zq5Var30;
                                        zq5Var21 = zq5Var29;
                                        f13Var4 = f13Var6;
                                        str14 = str17;
                                        zq5Var22 = zq5Var20;
                                        d18Var4 = d18Var6;
                                        pt9Var3 = pt9Var4;
                                        im1Var3 = im1Var4;
                                        str15 = str18;
                                        list3 = list6;
                                    }
                                    eh9.K((f13) objP23, null, z3, null, null, null, rw.Y(-172307376, new yf0((Object) o18Var2, (byte) 14), b33Var3), b33Var3, 805306368, 506);
                                    String strN = fo0.n(6.0f, R.string.lyrics_share, b33Var3, b33Var3, il5Var);
                                    boolean zE3 = b33Var3.e(pt9Var3 == null ? -1 : pt9Var3.ordinal()) | b33Var3.i(d18Var4) | b33Var3.i(im1Var3) | b33Var3.i(context5) | b33Var3.i(list3) | b33Var3.g(str14) | b33Var3.g(str15) | b33Var3.g(f13Var4);
                                    Object objP24 = b33Var3.P();
                                    if (zE3 || objP24 == obj7) {
                                        final d18 d18Var7 = d18Var4;
                                        final Context context8 = context5;
                                        final f13 f13Var7 = f13Var4;
                                        final im1 im1Var5 = im1Var3;
                                        final List list7 = list3;
                                        final String str19 = str14;
                                        final String str20 = str15;
                                        final zq5 zq5Var31 = zq5Var19;
                                        objP24 = new f13() { // from class: u35
                                            @Override // defpackage.f13
                                            public final Object a() {
                                                Boolean bool = Boolean.TRUE;
                                                zq5 zq5Var32 = zq5Var21;
                                                zq5Var32.setValue(bool);
                                                rr5.Y(im1Var5, null, null, new z35(context8, null, f13Var7, list7, str19, str20, (y08) zq5Var22.getValue(), d6.i(pt9Var3, d18Var7, b86Var5, a86Var5), zq5Var23, zq5Var31, zq5Var32, null), 3);
                                                return dj9.a;
                                            }
                                        };
                                        b33Var3.k0(objP24);
                                    }
                                    d6.k(strN, z3, (f13) objP24, b33Var3, 0);
                                    b33Var3.q(true);
                                    b33Var3.q(true);
                                } else {
                                    b33Var3.V();
                                }
                                return dj9.a;
                            }
                        }, b33Var2), b33Var2, 3072, 6);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 438);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v35(fc5Var, list, f13Var2, i2, (byte) 2);
        }
    }

    public static final dv2 i(pt9 pt9Var, d18 d18Var, b86 b86Var, a86 a86Var) {
        if (pt9Var != pt9.FOCUS || d18Var == null) {
            return null;
        }
        ArrayList arrayList = d18Var.a;
        List list = d18Var.b;
        return new dv2(i81.b1(i81.b1(list, arrayList), d18Var.c), v62.n0(list.size(), arrayList.size() + list.size()), b86Var.h(), a86Var.h());
    }

    public static final void j(lf1 lf1Var, ll5 ll5Var) {
        th thVar = th.m;
        b33 b33Var = (b33) lf1Var;
        int iHashCode = Long.hashCode(b33Var.U);
        ll5 ll5VarB = bi1.B(b33Var, ll5Var);
        sb6 sb6VarM = b33Var.m();
        ff1.l.getClass();
        b33Var.e0();
        if (b33Var.T) {
            b33Var.l(p74.W0);
        } else {
            b33Var.n0();
        }
        nl8.B(b33Var, t.O0, thVar);
        nl8.B(b33Var, t.N0, sb6VarM);
        nl8.y(b33Var);
        nl8.B(b33Var, t.M0, ll5VarB);
        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
        b33Var.q(true);
    }

    public static final void k(String str, boolean z, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2031002130);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2) | (b33Var2.h(z) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).c;
            rb2 rb2Var = i89.a;
            b33Var = b33Var2;
            z69.b(str, rr5.g0(eh9.Z(bi1.h(rr5.B(il5.b, hk7.a(50)), p81.c(((k76) b33Var2.k(rb2Var)).h, z ? 1.0f : 0.45f), oz.z), z, null, new zi7(0), f13Var, 10), 18.0f, 10.0f), ((k76) b33Var2.k(rb2Var)).j, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89Var, b33Var, i3 & 14, 27648, 106488);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y10(str, z, f13Var, i2, (byte) 6);
        }
    }

    public static final void l(int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(183840063);
        byte b2 = 0;
        if (b33Var.S(i2 & 1, i2 != 0)) {
            View view = (View) b33Var.k(ch.f);
            boolean z = ((k76) b33Var.k(i89.a)).n;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = b33Var.i(view) | b33Var.h(z);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new a45(view, z, null, b2);
                b33Var.k0(objP);
            }
            mj7.X(view, boolValueOf, (v13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new o84(i2, (byte) 16);
        }
    }

    public static boolean m(Iterable iterable, tt6 tt6Var) {
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (tt6Var.apply(it.next())) {
                break;
            }
            i2++;
        }
        return i2 != -1;
    }

    public static final String o(Context context, Integer num) {
        Object tg7Var;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        gd7 gd7Var = vz7.b;
        try {
            tg7Var = context.getString(iIntValue);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        return (String) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable p(js2 js2Var, ks2 ks2Var, fk1 fk1Var) throws Throwable {
        ws2 ws2Var;
        ad7 ad7Var;
        CancellationException cancellationExceptionB;
        if (fk1Var instanceof ws2) {
            ws2Var = (ws2) fk1Var;
            int i2 = ws2Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ws2Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                ws2Var = new ws2(fk1Var);
            }
        }
        Object obj = ws2Var.i0;
        int i3 = ws2Var.j0;
        if (i3 == 0) {
            ad7 ad7VarE = yf9.e(obj);
            try {
                ks2 s42Var = new s42(ks2Var, ad7VarE);
                ws2Var.h0 = ad7VarE;
                ws2Var.j0 = 1;
                Object objA = js2Var.a(s42Var, ws2Var);
                jm1 jm1Var = jm1.X;
                if (objA == jm1Var) {
                    return jm1Var;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                ad7Var = ad7VarE;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var = ws2Var.h0;
            try {
                x32.R(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) ad7Var.X;
        if (th3 == null || !th3.equals(th)) {
            zl1 zl1Var = ws2Var.Y;
            zl1Var.getClass();
            t14 t14Var = (t14) zl1Var.k0(u02.t0);
            if (t14Var == null || !t14Var.isCancelled() || (cancellationExceptionB = t14Var.B()) == null || !cancellationExceptionB.equals(th)) {
                if (th3 == null) {
                    return th;
                }
                if (th instanceof CancellationException) {
                    x32.e(th3, th);
                    throw th3;
                }
                x32.e(th, th3);
                throw th;
            }
        }
        throw th;
    }

    public static void q(String str, boolean z) {
        if (z) {
            return;
        }
        qi0.n(str);
    }

    public static void r(boolean z) {
        if (z) {
            return;
        }
        w57.a();
    }

    public static void s(int i2, int i3, int i4, String str) {
        if (i2 < i3) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too low)");
        }
        if (i2 <= i4) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too high)");
    }

    public static void t(String str, boolean z) throws m86 {
        if (!z) {
            throw m86.a(null, str);
        }
    }

    public static void u(String str) {
        if (str.length() <= 0) {
            qi0.n("name is empty");
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('!' > cCharAt || cCharAt >= 127) {
                qi0.m(zn9.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str));
                return;
            }
        }
    }

    public static void v(String str, Object obj) {
        if (obj != null) {
            return;
        }
        w57.e(str);
    }

    public static void w(String str, boolean z) {
        if (z) {
            return;
        }
        qi0.p(str);
    }

    public static void x(String str, String str2) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                qi0.m(zn9.i("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i2), str2).concat(zn9.q(str2) ? "" : ": ".concat(str)));
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c2 A[LOOP:2: B:65:0x01c0->B:66:0x01c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0205  */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [long[]] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r46v1, types: [java.util.Map$Entry] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l87 y(ArrayList arrayList, nb6 nb6Var, int i2, long j2, long j3, long j4, ZoneId zoneId, y41 y41Var) {
        Object next;
        l87 l87Var;
        ArrayList arrayList2;
        m90 m90Var;
        int size;
        int i3;
        long[] jArr;
        int size2;
        int i4;
        int i5;
        os3 os3Var;
        Object next2;
        int iIntValue;
        os3 os3Var2;
        Object next3;
        Map.Entry entry;
        ?? r46;
        LocalDate localDate;
        long[] jArr2;
        int i6;
        Set set;
        int i7;
        HashMap map;
        Set setEntrySet;
        nb6Var.getClass();
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj = arrayList.get(i8);
            i8++;
            r97 r97Var = (r97) obj;
            long j5 = r97Var.b;
            if (j5 >= j2 && j5 < j3 && r97Var.c > 0) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            return l87.n;
        }
        LocalDate localDate2 = Instant.ofEpochMilli(j4).atZone(zoneId).toLocalDate();
        Iterator it = arrayList3.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j6 = ((r97) next).b;
                while (true) {
                    Object next4 = it.next();
                    long j7 = j6;
                    l87Var = null;
                    long j8 = ((r97) next4).b;
                    if (j7 > j8) {
                        j6 = j8;
                        next = next4;
                    } else {
                        j6 = j7;
                    }
                    if (!it.hasNext()) {
                        break;
                    }
                    localDate2 = localDate2;
                }
            } else {
                l87Var = null;
            }
        } else {
            l87Var = null;
            next = null;
        }
        next.getClass();
        LocalDate localDate3 = Instant.ofEpochMilli(((r97) next).b).atZone(zoneId).toLocalDate();
        int iOrdinal = nb6Var.ordinal();
        m90 m90Var2 = m90.X;
        if (iOrdinal == 0) {
            ps3 ps3Var = new ps3(1, 12, 1);
            arrayList2 = new ArrayList(j81.r0(ps3Var, 10));
            Iterator it2 = ps3Var.iterator();
            while (true) {
                os3 os3Var3 = (os3) it2;
                if (!os3Var3.Z) {
                    break;
                }
                arrayList2.add(LocalDate.of(i2, os3Var3.nextInt(), 1));
            }
        } else {
            m90 m90Var3 = m90.Y;
            if (iOrdinal == 1) {
                ns3 ns3Var = new ns3(29, 0, -1);
                arrayList2 = new ArrayList(j81.r0(ns3Var, 10));
                Iterator it3 = ns3Var.iterator();
                while (true) {
                    if (!((os3) it3).Z) {
                        break;
                    }
                    arrayList2.add(localDate2.minusDays(r8.nextInt()));
                }
                m90Var = m90Var3;
                size = arrayList2.size();
                long[] jArr3 = new long[size];
                for (i3 = 0; i3 < size; i3++) {
                    jArr3[i3] = ((LocalDate) arrayList2.get(i3)).atStartOfDay(zoneId).toInstant().toEpochMilli();
                }
                long[] jArr4 = new long[size];
                long[] jArr5 = new long[24];
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                jArr = new long[3];
                HashSet hashSet = new HashSet();
                size2 = arrayList3.size();
                long j9 = 0;
                long j10 = 0;
                i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    int i9 = size2;
                    r97 r97Var2 = (r97) obj2;
                    long j11 = r97Var2.b;
                    String str = r97Var2.a;
                    ArrayList arrayList4 = arrayList3;
                    LocalDate localDate4 = localDate2;
                    long j12 = r97Var2.c;
                    ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j11).atZone(zoneId);
                    j9 += j12;
                    long j13 = r97Var2.b;
                    int i10 = size - 1;
                    while (i10 > 0 && j13 < jArr3[i10]) {
                        i10--;
                    }
                    if (i10 < 0) {
                        i10 = 0;
                    }
                    jArr4[i10] = jArr4[i10] + j12;
                    int hour = zonedDateTimeAtZone.getHour();
                    jArr5[hour] = jArr5[hour] + j12;
                    long epochDay = zonedDateTimeAtZone.toLocalDate().toEpochDay();
                    Long lValueOf = Long.valueOf(epochDay);
                    Long l = (Long) map2.get(Long.valueOf(epochDay));
                    map2.put(lValueOf, Long.valueOf((l != null ? l.longValue() : 0L) + j12));
                    Long lValueOf2 = Long.valueOf(epochDay);
                    Object map4 = map3.get(lValueOf2);
                    if (map4 == null) {
                        map4 = new HashMap();
                        map3.put(lValueOf2, map4);
                    }
                    HashMap map5 = (HashMap) map4;
                    Integer num = (Integer) map5.get(str);
                    map5.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    Float f2 = (Float) y41Var.b(str);
                    if (f2 != null) {
                        float fFloatValue = f2.floatValue();
                        char c2 = fFloatValue < 0.38f ? (char) 0 : fFloatValue < 0.58f ? (char) 1 : (char) 2;
                        jArr[c2] = jArr[c2] + j12;
                        j10 += j12;
                        hashSet.add(str);
                    }
                    size2 = i9;
                    localDate2 = localDate4;
                    arrayList3 = arrayList4;
                }
                ArrayList arrayList5 = arrayList3;
                LocalDate localDate5 = localDate2;
                for (i5 = 0; i5 < size && jArr3[i5] <= j4; i5++) {
                }
                os3Var = (os3) rt.N0(jArr4).iterator();
                if (os3Var.Z) {
                    next2 = l87Var;
                } else {
                    next2 = os3Var.next();
                    if (os3Var.Z) {
                        Long lValueOf3 = Long.valueOf(jArr4[((Number) next2).intValue()]);
                        do {
                            Object next5 = os3Var.next();
                            Long lValueOf4 = Long.valueOf(jArr4[((Number) next5).intValue()]);
                            if (lValueOf3.compareTo(lValueOf4) < 0) {
                                next2 = next5;
                                lValueOf3 = lValueOf4;
                            }
                        } while (os3Var.Z);
                    }
                }
                Integer num2 = (Integer) next2;
                iIntValue = num2 == null ? num2.intValue() : -1;
                os3Var2 = (os3) rt.N0(jArr5).iterator();
                if (os3Var2.Z) {
                    next3 = l87Var;
                } else {
                    next3 = os3Var2.next();
                    if (os3Var2.Z) {
                        Long lValueOf5 = Long.valueOf(jArr5[((Number) next3).intValue()]);
                        do {
                            Object next6 = os3Var2.next();
                            Long lValueOf6 = Long.valueOf(jArr5[((Number) next6).intValue()]);
                            if (lValueOf5.compareTo(lValueOf6) < 0) {
                                next3 = next6;
                                lValueOf5 = lValueOf6;
                            }
                        } while (os3Var2.Z);
                    }
                }
                Integer num3 = (Integer) next3;
                int iIntValue2 = num3 == null ? num3.intValue() : -1;
                Set setEntrySet2 = map2.entrySet();
                setEntrySet2.getClass();
                Map.Entry entry2 = (Map.Entry) i81.V0(setEntrySet2, new iu(new sg5((byte) 21), (byte) 12));
                Object obj3 = (entry2 != null || (map = (HashMap) map3.get(entry2.getKey())) == null || (setEntrySet = map.entrySet()) == null) ? l87Var : (Map.Entry) i81.V0(setEntrySet, new iu(new sg5((byte) 23), (byte) 13));
                boolean z = ((j9 > 0L ? 1 : (j9 == 0L ? 0 : -1)) <= 0 ? ((float) j10) / ((float) j9) : 0.0f) < 0.3f && hashSet.size() >= 5;
                long j14 = 0;
                long j15 = 0;
                long jMax = Long.MIN_VALUE;
                Object obj4 = obj3;
                for (r97 r97Var3 : i81.k1(arrayList5, new sg5((byte) 22))) {
                    Map.Entry entry3 = entry2;
                    Object obj5 = obj4;
                    if (jMax == Long.MIN_VALUE || r97Var3.b - jMax > 1800000) {
                        j14 = 0;
                    }
                    long j16 = r97Var3.c;
                    j14 += j16;
                    if (j14 > j15) {
                        j15 = j14;
                    }
                    jMax = Math.max(jMax, r97Var3.b + j16);
                    entry2 = entry3;
                    obj4 = obj5;
                }
                entry = entry2;
                r46 = obj4;
                LocalDate localDate6 = nb6Var != nb6.Z ? localDate3 : Instant.ofEpochMilli(Math.max(j2, 0L)).atZone(zoneId).toLocalDate();
                if (nb6Var != nb6.Y) {
                    localDate = localDate5;
                    localDate6 = localDate.minusDays(29L);
                } else {
                    localDate = localDate5;
                }
                int iBetween = ((int) ChronoUnit.DAYS.between(localDate6, (j3 != Long.MAX_VALUE || j3 > j4) ? localDate : Instant.ofEpochMilli(j3 - 1).atZone(zoneId).toLocalDate())) + 1;
                int i11 = iBetween >= 1 ? 1 : iBetween;
                if (size != 0 && jArr4[iIntValue] > 0) {
                    jArr2 = jArr;
                    i6 = iIntValue;
                } else {
                    jArr2 = jArr;
                    i6 = -1;
                }
                int size4 = map2.size();
                Set setKeySet = map2.keySet();
                setKeySet.getClass();
                set = setKeySet;
                if (set.isEmpty()) {
                    TreeSet treeSet = new TreeSet();
                    i81.o1(set, treeSet);
                    Iterator it4 = treeSet.iterator();
                    long jLongValue = Long.MIN_VALUE;
                    int i12 = 1;
                    int i13 = 1;
                    while (it4.hasNext()) {
                        Long l2 = (Long) it4.next();
                        if (jLongValue != Long.MIN_VALUE) {
                            i12 = (l2 != null && l2.longValue() == jLongValue + 1) ? i12 + 1 : 1;
                        }
                        if (i12 > i13) {
                            i13 = i12;
                        }
                        l2.getClass();
                        jLongValue = l2.longValue();
                    }
                    i7 = i13;
                } else {
                    i7 = 0;
                }
                if (entry != null) {
                }
                if (entry != null) {
                }
                ?? r30 = r46 == null ? (String) r46.getKey() : l87Var;
                if (r46 != null) {
                }
                return new l87(m90Var, jArr4, jArr3, i6, jArr5, iIntValue2, size4, i7, r30, !z ? jArr2 : l87Var, arrayList5.size(), j15, i11);
            }
            if (iOrdinal != 2) {
                k91.d();
                return l87Var;
            }
            int iBetween2 = ((int) ChronoUnit.MONTHS.between(localDate3.withDayOfMonth(1), localDate2.withDayOfMonth(1))) + 1;
            if (iBetween2 <= 1) {
                ns3 ns3Var2 = new ns3(v62.B(((int) ChronoUnit.DAYS.between(localDate3, localDate2)) + 1, 1, 31) - 1, 0, -1);
                arrayList2 = new ArrayList(j81.r0(ns3Var2, 10));
                Iterator it5 = ns3Var2.iterator();
                while (true) {
                    if (!((os3) it5).Z) {
                        break;
                    }
                    arrayList2.add(localDate2.minusDays(r10.nextInt()));
                }
                m90Var2 = m90Var3;
            } else if (iBetween2 <= 24) {
                ps3 ps3VarN0 = v62.n0(0, iBetween2);
                ArrayList arrayList6 = new ArrayList(j81.r0(ps3VarN0, 10));
                Iterator it6 = ps3VarN0.iterator();
                while (true) {
                    if (!((os3) it6).Z) {
                        break;
                    }
                    arrayList6.add(localDate3.withDayOfMonth(1).plusMonths(r8.nextInt()));
                    it6 = it6;
                }
                arrayList2 = arrayList6;
            } else {
                ps3 ps3Var2 = new ps3(localDate3.getYear(), localDate2.getYear(), 1);
                arrayList2 = new ArrayList(j81.r0(ps3Var2, 10));
                Iterator it7 = ps3Var2.iterator();
                while (true) {
                    os3 os3Var4 = (os3) it7;
                    if (!os3Var4.Z) {
                        break;
                    }
                    arrayList2.add(LocalDate.of(os3Var4.nextInt(), 1, 1));
                }
                m90Var2 = m90.Z;
            }
        }
        m90Var = m90Var2;
        size = arrayList2.size();
        long[] jArr32 = new long[size];
        while (i3 < size) {
        }
        long[] jArr42 = new long[size];
        long[] jArr52 = new long[24];
        HashMap map22 = new HashMap();
        HashMap map32 = new HashMap();
        jArr = new long[3];
        HashSet hashSet2 = new HashSet();
        size2 = arrayList3.size();
        long j92 = 0;
        long j102 = 0;
        i4 = 0;
        while (i4 < size2) {
        }
        ArrayList arrayList52 = arrayList3;
        LocalDate localDate52 = localDate2;
        while (i5 < size) {
        }
        os3Var = (os3) rt.N0(jArr42).iterator();
        if (os3Var.Z) {
        }
        Integer num22 = (Integer) next2;
        if (num22 == null) {
        }
        os3Var2 = (os3) rt.N0(jArr52).iterator();
        if (os3Var2.Z) {
        }
        Integer num32 = (Integer) next3;
        if (num32 == null) {
        }
        Set setEntrySet22 = map22.entrySet();
        setEntrySet22.getClass();
        Map.Entry entry22 = (Map.Entry) i81.V0(setEntrySet22, new iu(new sg5((byte) 21), (byte) 12));
        if (entry22 != null) {
        }
        if (((j92 > 0L ? 1 : (j92 == 0L ? 0 : -1)) <= 0 ? ((float) j102) / ((float) j92) : 0.0f) < 0.3f) {
        }
        long j142 = 0;
        long j152 = 0;
        long jMax2 = Long.MIN_VALUE;
        Object obj42 = obj3;
        while (r7.hasNext()) {
        }
        entry = entry22;
        r46 = obj42;
        if (nb6Var != nb6.Z) {
        }
        if (nb6Var != nb6.Y) {
        }
        int iBetween3 = ((int) ChronoUnit.DAYS.between(localDate6, (j3 != Long.MAX_VALUE || j3 > j4) ? localDate : Instant.ofEpochMilli(j3 - 1).atZone(zoneId).toLocalDate())) + 1;
        if (iBetween3 >= 1) {
        }
        if (size != 0) {
            jArr2 = jArr;
            i6 = iIntValue;
        }
        int size42 = map22.size();
        Set setKeySet2 = map22.keySet();
        setKeySet2.getClass();
        set = setKeySet2;
        if (set.isEmpty()) {
        }
        if (entry != null) {
        }
        if (entry != null) {
        }
        if (r46 == null) {
        }
        if (r46 != null) {
        }
        return new l87(m90Var, jArr42, jArr32, i6, jArr52, iIntValue2, size42, i7, r30, !z ? jArr2 : l87Var, arrayList52.size(), j152, i11);
    }

    public static long z(float f2, float f3) {
        return (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public void M(pm7 pm7Var, Object obj) {
        pm7Var.getClass();
        if (obj == null) {
            return;
        }
        String str = "UPDATE `lyrics` SET `songId` = ?,`source` = ?,`synced` = ?,`plain` = ?,`offsetMs` = ?,`pinned` = ?,`fetchedAt` = ?,`translation` = ?,`translationLang` = ?,`translationMode` = ?,`romanize` = ? WHERE `songId` = ?";
        switch (this.a) {
            case 0:
            case 22:
                str = "UPDATE `artist_extra` SET `artistId` = ?,`channelId` = ?,`podcastChannel` = ?,`pageJson` = ?,`pageAt` = ? WHERE `artistId` = ?";
                break;
            case 1:
            case 18:
            case 26:
            case 27:
                str = "UPDATE `podcast` SET `id` = ?,`title` = ?,`author` = ?,`thumbnailUrl` = ?,`channelId` = ?,`savedAt` = ?,`updatedAt` = ?,`episodeCount` = ? WHERE `id` = ?";
                break;
            case 2:
            case 25:
                str = "UPDATE `playlist` SET `id` = ?,`title` = ?,`author` = ?,`thumbnailUrl` = ?,`remoteId` = ?,`editable` = ?,`pinned` = ?,`createdAt` = ?,`updatedAt` = ?,`importedFrom` = ?,`remoteSongCount` = ? WHERE `id` = ?";
                break;
            case 3:
            case 23:
                str = "UPDATE `playlist_remote` SET `playlistId` = ?,`remoteCount` = ?,`syncedAt` = ?,`editingUntil` = ? WHERE `playlistId` = ?";
                break;
            case 4:
            case 21:
                str = "UPDATE `song_remote` SET `songId` = ?,`uploadEntityId` = ?,`uploadedAt` = ?,`libraryAddToken` = ?,`libraryRemoveToken` = ?,`episode` = ?,`laterAt` = ?,`laterSetVideoId` = ?,`positionMs` = ? WHERE `songId` = ?";
                break;
            case 5:
            case 7:
            case 17:
                str = "UPDATE `album` SET `id` = ?,`title` = ?,`artistNames` = ?,`artistIds` = ?,`year` = ?,`thumbnailUrl` = ?,`playlistId` = ?,`songCount` = ?,`savedAt` = ?,`updatedAt` = ?,`uploaded` = ? WHERE `id` = ?";
                break;
            case 6:
            case 8:
            case 16:
                str = "UPDATE `artist` SET `id` = ?,`name` = ?,`thumbnailUrl` = ?,`isChannel` = ?,`followedAt` = ?,`updatedAt` = ?,`podcastChannel` = ? WHERE `id` = ?";
                break;
            case 9:
                str = "UPDATE `download` SET `songId` = ?,`state` = ?,`bytes` = ?,`totalBytes` = ?,`itag` = ?,`createdAt` = ?,`error` = ?,`doneAt` = ?,`filePath` = ?,`mimeType` = ? WHERE `songId` = ?";
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                str = "UPDATE `cached_song` SET `songId` = ?,`cachedAt` = ?,`bytes` = ? WHERE `songId` = ?";
                break;
            case DictionaryEntry.READING /* 11 */:
                str = "UPDATE `format` SET `songId` = ?,`itag` = ?,`mimeType` = ?,`bitrate` = ?,`sampleRate` = ?,`contentLength` = ?,`loudnessDb` = ? WHERE `songId` = ?";
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                str = "UPDATE `local_file` SET `songId` = ?,`mediaId` = ?,`uri` = ?,`folder` = ?,`fileName` = ?,`volume` = ?,`dateModified` = ?,`durationSec` = ?,`sizeBytes` = ?,`missingSince` = ? WHERE `songId` = ?";
                break;
            case 13:
            case 19:
                break;
            case 14:
                str = "UPDATE `lyrics_previous` SET `songId` = ?,`text` = ?,`source` = ?,`savedAt` = ?,`handMade` = ? WHERE `songId` = ?";
                break;
            case 15:
                str = "UPDATE `lyrics_pick` SET `songId` = ?,`source` = ?,`pickedAt` = ? WHERE `songId` = ?";
                break;
            case 20:
            default:
                str = "UPDATE `song` SET `id` = ?,`title` = ?,`artistNames` = ?,`artistIds` = ?,`albumId` = ?,`albumTitle` = ?,`durationSec` = ?,`thumbnailUrl` = ?,`explicit` = ?,`isVideo` = ?,`likedAt` = ?,`addedAt` = ?,`playCount` = ?,`totalPlayMs` = ?,`lastPlayedAt` = ?,`localUri` = ?,`blocked` = ?,`uploaded` = ?,`episode` = ? WHERE `id` = ?";
                break;
            case 24:
                str = "UPDATE `speed_dial_pin` SET `id` = ?,`type` = ?,`targetId` = ?,`title` = ?,`subtitle` = ?,`thumbnailUrl` = ?,`explicit` = ?,`createdAt` = ? WHERE `id` = ?";
                break;
            case 28:
                str = "UPDATE `search_query` SET `query` = ?,`usedAt` = ? WHERE `query` = ?";
                break;
        }
        rm7 rm7VarZ0 = pm7Var.z0(str);
        try {
            n(rm7VarZ0, obj);
            rm7VarZ0.u0();
            r55.D(rm7VarZ0, null);
            kz7.h0(pm7Var);
        } finally {
        }
    }

    public final void n(rm7 rm7Var, Object obj) {
        switch (this.a) {
            case 0:
                du duVar = (du) obj;
                rm7Var.getClass();
                duVar.getClass();
                String str = duVar.a;
                rm7Var.C(1, str);
                String str2 = duVar.b;
                if (str2 == null) {
                    rm7Var.h(2);
                } else {
                    rm7Var.C(2, str2);
                }
                rm7Var.g(3, duVar.c ? 1L : 0L);
                String str3 = duVar.d;
                if (str3 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str3);
                }
                rm7Var.g(5, duVar.e);
                rm7Var.C(6, str);
                break;
            case 1:
                wm6 wm6Var = (wm6) obj;
                rm7Var.getClass();
                wm6Var.getClass();
                String str4 = wm6Var.a;
                rm7Var.C(1, str4);
                rm7Var.C(2, wm6Var.b);
                String str5 = wm6Var.c;
                if (str5 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str5);
                }
                String str6 = wm6Var.d;
                if (str6 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str6);
                }
                String str7 = wm6Var.e;
                if (str7 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str7);
                }
                Long l = wm6Var.f;
                if (l == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.g(6, l.longValue());
                }
                rm7Var.g(7, wm6Var.g);
                if (wm6Var.h == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.g(8, r1.intValue());
                }
                rm7Var.C(9, str4);
                break;
            case 2:
                fk6 fk6Var = (fk6) obj;
                rm7Var.getClass();
                fk6Var.getClass();
                String str8 = fk6Var.a;
                rm7Var.C(1, str8);
                rm7Var.C(2, fk6Var.b);
                String str9 = fk6Var.c;
                if (str9 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str9);
                }
                String str10 = fk6Var.d;
                if (str10 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str10);
                }
                String str11 = fk6Var.e;
                if (str11 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str11);
                }
                rm7Var.g(6, fk6Var.f ? 1L : 0L);
                rm7Var.g(7, fk6Var.g ? 1L : 0L);
                rm7Var.g(8, fk6Var.h);
                rm7Var.g(9, fk6Var.i);
                String str12 = fk6Var.j;
                if (str12 == null) {
                    rm7Var.h(10);
                } else {
                    rm7Var.C(10, str12);
                }
                if (fk6Var.k == null) {
                    rm7Var.h(11);
                } else {
                    rm7Var.g(11, r1.intValue());
                }
                rm7Var.C(12, str8);
                break;
            case 3:
                rk6 rk6Var = (rk6) obj;
                rm7Var.getClass();
                rk6Var.getClass();
                String str13 = rk6Var.a;
                rm7Var.C(1, str13);
                if (rk6Var.b == null) {
                    rm7Var.h(2);
                } else {
                    rm7Var.g(2, r6.intValue());
                }
                rm7Var.g(3, rk6Var.c);
                rm7Var.g(4, rk6Var.d);
                rm7Var.C(5, str13);
                break;
            case 4:
                zc8 zc8Var = (zc8) obj;
                rm7Var.getClass();
                zc8Var.getClass();
                String str14 = zc8Var.a;
                rm7Var.C(1, str14);
                String str15 = zc8Var.b;
                if (str15 == null) {
                    rm7Var.h(2);
                } else {
                    rm7Var.C(2, str15);
                }
                Long l2 = zc8Var.c;
                if (l2 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.g(3, l2.longValue());
                }
                String str16 = zc8Var.d;
                if (str16 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str16);
                }
                String str17 = zc8Var.e;
                if (str17 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str17);
                }
                rm7Var.g(6, zc8Var.f ? 1L : 0L);
                Long l3 = zc8Var.g;
                if (l3 == null) {
                    rm7Var.h(7);
                } else {
                    rm7Var.g(7, l3.longValue());
                }
                String str18 = zc8Var.h;
                if (str18 == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.C(8, str18);
                }
                rm7Var.g(9, zc8Var.i);
                rm7Var.C(10, str14);
                break;
            case 5:
                dc dcVar = (dc) obj;
                rm7Var.getClass();
                dcVar.getClass();
                String str19 = dcVar.a;
                rm7Var.C(1, str19);
                rm7Var.C(2, dcVar.b);
                rm7Var.C(3, dcVar.c);
                rm7Var.C(4, dcVar.d);
                if (dcVar.e == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.g(5, r4.intValue());
                }
                String str20 = dcVar.f;
                if (str20 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.C(6, str20);
                }
                String str21 = dcVar.g;
                if (str21 == null) {
                    rm7Var.h(7);
                } else {
                    rm7Var.C(7, str21);
                }
                if (dcVar.h == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.g(8, r2.intValue());
                }
                Long l4 = dcVar.i;
                if (l4 == null) {
                    rm7Var.h(9);
                } else {
                    rm7Var.g(9, l4.longValue());
                }
                rm7Var.g(10, dcVar.j);
                rm7Var.g(11, dcVar.k ? 1L : 0L);
                rm7Var.C(12, str19);
                break;
            case 6:
                bu buVar = (bu) obj;
                rm7Var.getClass();
                buVar.getClass();
                String str22 = buVar.a;
                rm7Var.C(1, str22);
                rm7Var.C(2, buVar.b);
                String str23 = buVar.c;
                if (str23 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str23);
                }
                rm7Var.g(4, buVar.d ? 1L : 0L);
                Long l5 = buVar.e;
                if (l5 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.g(5, l5.longValue());
                }
                rm7Var.g(6, buVar.f);
                rm7Var.g(7, buVar.g ? 1L : 0L);
                rm7Var.C(8, str22);
                break;
            case 7:
                dc dcVar2 = (dc) obj;
                rm7Var.getClass();
                dcVar2.getClass();
                String str24 = dcVar2.a;
                rm7Var.C(1, str24);
                rm7Var.C(2, dcVar2.b);
                rm7Var.C(3, dcVar2.c);
                rm7Var.C(4, dcVar2.d);
                if (dcVar2.e == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.g(5, r4.intValue());
                }
                String str25 = dcVar2.f;
                if (str25 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.C(6, str25);
                }
                String str26 = dcVar2.g;
                if (str26 == null) {
                    rm7Var.h(7);
                } else {
                    rm7Var.C(7, str26);
                }
                if (dcVar2.h == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.g(8, r2.intValue());
                }
                Long l6 = dcVar2.i;
                if (l6 == null) {
                    rm7Var.h(9);
                } else {
                    rm7Var.g(9, l6.longValue());
                }
                rm7Var.g(10, dcVar2.j);
                rm7Var.g(11, dcVar2.k ? 1L : 0L);
                rm7Var.C(12, str24);
                break;
            case 8:
                bu buVar2 = (bu) obj;
                rm7Var.getClass();
                buVar2.getClass();
                String str27 = buVar2.a;
                rm7Var.C(1, str27);
                rm7Var.C(2, buVar2.b);
                String str28 = buVar2.c;
                if (str28 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str28);
                }
                rm7Var.g(4, buVar2.d ? 1L : 0L);
                Long l7 = buVar2.e;
                if (l7 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.g(5, l7.longValue());
                }
                rm7Var.g(6, buVar2.f);
                rm7Var.g(7, buVar2.g ? 1L : 0L);
                rm7Var.C(8, str27);
                break;
            case 9:
                m62 m62Var = (m62) obj;
                rm7Var.getClass();
                m62Var.getClass();
                String str29 = m62Var.a;
                rm7Var.C(1, str29);
                rm7Var.C(2, m62Var.b);
                rm7Var.g(3, m62Var.c);
                rm7Var.g(4, m62Var.d);
                if (m62Var.e == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.g(5, r4.intValue());
                }
                rm7Var.g(6, m62Var.f);
                String str30 = m62Var.g;
                if (str30 == null) {
                    rm7Var.h(7);
                } else {
                    rm7Var.C(7, str30);
                }
                Long l8 = m62Var.h;
                if (l8 == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.g(8, l8.longValue());
                }
                String str31 = m62Var.i;
                if (str31 == null) {
                    rm7Var.h(9);
                } else {
                    rm7Var.C(9, str31);
                }
                String str32 = m62Var.j;
                if (str32 == null) {
                    rm7Var.h(10);
                } else {
                    rm7Var.C(10, str32);
                }
                rm7Var.C(11, str29);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ej0 ej0Var = (ej0) obj;
                rm7Var.getClass();
                ej0Var.getClass();
                String str33 = ej0Var.a;
                rm7Var.C(1, str33);
                rm7Var.g(2, ej0Var.b);
                rm7Var.g(3, ej0Var.c);
                rm7Var.C(4, str33);
                break;
            case DictionaryEntry.READING /* 11 */:
                lx2 lx2Var = (lx2) obj;
                rm7Var.getClass();
                lx2Var.getClass();
                String str34 = lx2Var.a;
                rm7Var.C(1, str34);
                rm7Var.g(2, lx2Var.b);
                rm7Var.C(3, lx2Var.c);
                rm7Var.g(4, lx2Var.d);
                if (lx2Var.e == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.g(5, r4.intValue());
                }
                Long l9 = lx2Var.f;
                if (l9 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.g(6, l9.longValue());
                }
                Double d2 = lx2Var.g;
                if (d2 == null) {
                    rm7Var.h(7);
                } else {
                    rm7Var.I(d2.doubleValue());
                }
                rm7Var.C(8, str34);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                kv4 kv4Var = (kv4) obj;
                rm7Var.getClass();
                kv4Var.getClass();
                String str35 = kv4Var.a;
                rm7Var.C(1, str35);
                rm7Var.g(2, kv4Var.b);
                rm7Var.C(3, kv4Var.c);
                rm7Var.C(4, kv4Var.d);
                rm7Var.C(5, kv4Var.e);
                rm7Var.C(6, kv4Var.f);
                rm7Var.g(7, kv4Var.g);
                rm7Var.g(8, kv4Var.h);
                rm7Var.g(9, kv4Var.i);
                Long l10 = kv4Var.j;
                if (l10 == null) {
                    rm7Var.h(10);
                } else {
                    rm7Var.g(10, l10.longValue());
                }
                rm7Var.C(11, str35);
                break;
            case 13:
                c15 c15Var = (c15) obj;
                rm7Var.getClass();
                c15Var.getClass();
                String str36 = c15Var.a;
                rm7Var.C(1, str36);
                rm7Var.C(2, c15Var.b);
                String str37 = c15Var.c;
                if (str37 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str37);
                }
                String str38 = c15Var.d;
                if (str38 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str38);
                }
                rm7Var.g(5, c15Var.e);
                rm7Var.g(6, c15Var.f ? 1L : 0L);
                rm7Var.g(7, c15Var.g);
                String str39 = c15Var.h;
                if (str39 == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.C(8, str39);
                }
                String str40 = c15Var.i;
                if (str40 == null) {
                    rm7Var.h(9);
                } else {
                    rm7Var.C(9, str40);
                }
                String str41 = c15Var.j;
                if (str41 == null) {
                    rm7Var.h(10);
                } else {
                    rm7Var.C(10, str41);
                }
                rm7Var.g(11, c15Var.k ? 1L : 0L);
                rm7Var.C(12, str36);
                break;
            case 14:
                q25 q25Var = (q25) obj;
                rm7Var.getClass();
                q25Var.getClass();
                String str42 = q25Var.a;
                rm7Var.C(1, str42);
                rm7Var.C(2, q25Var.b);
                rm7Var.C(3, q25Var.c);
                rm7Var.g(4, q25Var.d);
                rm7Var.g(5, q25Var.e ? 1L : 0L);
                rm7Var.C(6, str42);
                break;
            case 15:
                l25 l25Var = (l25) obj;
                rm7Var.getClass();
                l25Var.getClass();
                String str43 = l25Var.a;
                rm7Var.C(1, str43);
                rm7Var.C(2, l25Var.b);
                rm7Var.g(3, l25Var.c);
                rm7Var.C(4, str43);
                break;
            case 16:
                bu buVar3 = (bu) obj;
                rm7Var.getClass();
                buVar3.getClass();
                String str44 = buVar3.a;
                rm7Var.C(1, str44);
                rm7Var.C(2, buVar3.b);
                String str45 = buVar3.c;
                if (str45 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str45);
                }
                rm7Var.g(4, buVar3.d ? 1L : 0L);
                Long l11 = buVar3.e;
                if (l11 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.g(5, l11.longValue());
                }
                rm7Var.g(6, buVar3.f);
                rm7Var.g(7, buVar3.g ? 1L : 0L);
                rm7Var.C(8, str44);
                break;
            case 17:
                dc dcVar3 = (dc) obj;
                rm7Var.getClass();
                dcVar3.getClass();
                String str46 = dcVar3.a;
                rm7Var.C(1, str46);
                rm7Var.C(2, dcVar3.b);
                rm7Var.C(3, dcVar3.c);
                rm7Var.C(4, dcVar3.d);
                if (dcVar3.e == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.g(5, r4.intValue());
                }
                String str47 = dcVar3.f;
                if (str47 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.C(6, str47);
                }
                String str48 = dcVar3.g;
                if (str48 == null) {
                    rm7Var.h(7);
                } else {
                    rm7Var.C(7, str48);
                }
                if (dcVar3.h == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.g(8, r2.intValue());
                }
                Long l12 = dcVar3.i;
                if (l12 == null) {
                    rm7Var.h(9);
                } else {
                    rm7Var.g(9, l12.longValue());
                }
                rm7Var.g(10, dcVar3.j);
                rm7Var.g(11, dcVar3.k ? 1L : 0L);
                rm7Var.C(12, str46);
                break;
            case 18:
                wm6 wm6Var2 = (wm6) obj;
                rm7Var.getClass();
                wm6Var2.getClass();
                String str49 = wm6Var2.a;
                rm7Var.C(1, str49);
                rm7Var.C(2, wm6Var2.b);
                String str50 = wm6Var2.c;
                if (str50 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str50);
                }
                String str51 = wm6Var2.d;
                if (str51 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str51);
                }
                String str52 = wm6Var2.e;
                if (str52 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str52);
                }
                Long l13 = wm6Var2.f;
                if (l13 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.g(6, l13.longValue());
                }
                rm7Var.g(7, wm6Var2.g);
                if (wm6Var2.h == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.g(8, r1.intValue());
                }
                rm7Var.C(9, str49);
                break;
            case 19:
                c15 c15Var2 = (c15) obj;
                rm7Var.getClass();
                c15Var2.getClass();
                String str53 = c15Var2.a;
                rm7Var.C(1, str53);
                rm7Var.C(2, c15Var2.b);
                String str54 = c15Var2.c;
                if (str54 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str54);
                }
                String str55 = c15Var2.d;
                if (str55 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str55);
                }
                rm7Var.g(5, c15Var2.e);
                rm7Var.g(6, c15Var2.f ? 1L : 0L);
                rm7Var.g(7, c15Var2.g);
                String str56 = c15Var2.h;
                if (str56 == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.C(8, str56);
                }
                String str57 = c15Var2.i;
                if (str57 == null) {
                    rm7Var.h(9);
                } else {
                    rm7Var.C(9, str57);
                }
                String str58 = c15Var2.j;
                if (str58 == null) {
                    rm7Var.h(10);
                } else {
                    rm7Var.C(10, str58);
                }
                rm7Var.g(11, c15Var2.k ? 1L : 0L);
                rm7Var.C(12, str53);
                break;
            case 20:
                xb8 xb8Var = (xb8) obj;
                rm7Var.getClass();
                xb8Var.getClass();
                String str59 = xb8Var.a;
                rm7Var.C(1, str59);
                rm7Var.C(2, xb8Var.b);
                rm7Var.C(3, xb8Var.c);
                rm7Var.C(4, xb8Var.d);
                String str60 = xb8Var.e;
                if (str60 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str60);
                }
                String str61 = xb8Var.f;
                if (str61 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.C(6, str61);
                }
                if (xb8Var.g == null) {
                    rm7Var.h(7);
                } else {
                    rm7Var.g(7, r2.intValue());
                }
                String str62 = xb8Var.h;
                if (str62 == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.C(8, str62);
                }
                rm7Var.g(9, xb8Var.i ? 1L : 0L);
                rm7Var.g(10, xb8Var.j ? 1L : 0L);
                Long l14 = xb8Var.k;
                if (l14 == null) {
                    rm7Var.h(11);
                } else {
                    rm7Var.g(11, l14.longValue());
                }
                Long l15 = xb8Var.l;
                if (l15 == null) {
                    rm7Var.h(12);
                } else {
                    rm7Var.g(12, l15.longValue());
                }
                rm7Var.g(13, xb8Var.m);
                rm7Var.g(14, xb8Var.n);
                Long l16 = xb8Var.o;
                if (l16 == null) {
                    rm7Var.h(15);
                } else {
                    rm7Var.g(15, l16.longValue());
                }
                String str63 = xb8Var.p;
                if (str63 == null) {
                    rm7Var.h(16);
                } else {
                    rm7Var.C(16, str63);
                }
                rm7Var.g(17, xb8Var.q ? 1L : 0L);
                rm7Var.g(18, xb8Var.r ? 1L : 0L);
                rm7Var.g(19, xb8Var.s ? 1L : 0L);
                rm7Var.C(20, str59);
                break;
            case 21:
                zc8 zc8Var2 = (zc8) obj;
                rm7Var.getClass();
                zc8Var2.getClass();
                String str64 = zc8Var2.a;
                rm7Var.C(1, str64);
                String str65 = zc8Var2.b;
                if (str65 == null) {
                    rm7Var.h(2);
                } else {
                    rm7Var.C(2, str65);
                }
                Long l17 = zc8Var2.c;
                if (l17 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.g(3, l17.longValue());
                }
                String str66 = zc8Var2.d;
                if (str66 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str66);
                }
                String str67 = zc8Var2.e;
                if (str67 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str67);
                }
                rm7Var.g(6, zc8Var2.f ? 1L : 0L);
                Long l18 = zc8Var2.g;
                if (l18 == null) {
                    rm7Var.h(7);
                } else {
                    rm7Var.g(7, l18.longValue());
                }
                String str68 = zc8Var2.h;
                if (str68 == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.C(8, str68);
                }
                rm7Var.g(9, zc8Var2.i);
                rm7Var.C(10, str64);
                break;
            case 22:
                du duVar2 = (du) obj;
                rm7Var.getClass();
                duVar2.getClass();
                String str69 = duVar2.a;
                rm7Var.C(1, str69);
                String str70 = duVar2.b;
                if (str70 == null) {
                    rm7Var.h(2);
                } else {
                    rm7Var.C(2, str70);
                }
                rm7Var.g(3, duVar2.c ? 1L : 0L);
                String str71 = duVar2.d;
                if (str71 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str71);
                }
                rm7Var.g(5, duVar2.e);
                rm7Var.C(6, str69);
                break;
            case 23:
                rk6 rk6Var2 = (rk6) obj;
                rm7Var.getClass();
                rk6Var2.getClass();
                String str72 = rk6Var2.a;
                rm7Var.C(1, str72);
                if (rk6Var2.b == null) {
                    rm7Var.h(2);
                } else {
                    rm7Var.g(2, r6.intValue());
                }
                rm7Var.g(3, rk6Var2.c);
                rm7Var.g(4, rk6Var2.d);
                rm7Var.C(5, str72);
                break;
            case 24:
                nd6 nd6Var = (nd6) obj;
                rm7Var.getClass();
                nd6Var.getClass();
                String str73 = nd6Var.a;
                rm7Var.C(1, str73);
                rm7Var.C(2, nd6Var.b);
                rm7Var.C(3, nd6Var.c);
                rm7Var.C(4, nd6Var.d);
                String str74 = nd6Var.e;
                if (str74 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str74);
                }
                String str75 = nd6Var.f;
                if (str75 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.C(6, str75);
                }
                rm7Var.g(7, nd6Var.g ? 1L : 0L);
                rm7Var.g(8, nd6Var.h);
                rm7Var.C(9, str73);
                break;
            case 25:
                fk6 fk6Var2 = (fk6) obj;
                rm7Var.getClass();
                fk6Var2.getClass();
                String str76 = fk6Var2.a;
                rm7Var.C(1, str76);
                rm7Var.C(2, fk6Var2.b);
                String str77 = fk6Var2.c;
                if (str77 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str77);
                }
                String str78 = fk6Var2.d;
                if (str78 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str78);
                }
                String str79 = fk6Var2.e;
                if (str79 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str79);
                }
                rm7Var.g(6, fk6Var2.f ? 1L : 0L);
                rm7Var.g(7, fk6Var2.g ? 1L : 0L);
                rm7Var.g(8, fk6Var2.h);
                rm7Var.g(9, fk6Var2.i);
                String str80 = fk6Var2.j;
                if (str80 == null) {
                    rm7Var.h(10);
                } else {
                    rm7Var.C(10, str80);
                }
                if (fk6Var2.k == null) {
                    rm7Var.h(11);
                } else {
                    rm7Var.g(11, r1.intValue());
                }
                rm7Var.C(12, str76);
                break;
            case 26:
                wm6 wm6Var3 = (wm6) obj;
                rm7Var.getClass();
                wm6Var3.getClass();
                String str81 = wm6Var3.a;
                rm7Var.C(1, str81);
                rm7Var.C(2, wm6Var3.b);
                String str82 = wm6Var3.c;
                if (str82 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str82);
                }
                String str83 = wm6Var3.d;
                if (str83 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str83);
                }
                String str84 = wm6Var3.e;
                if (str84 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str84);
                }
                Long l19 = wm6Var3.f;
                if (l19 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.g(6, l19.longValue());
                }
                rm7Var.g(7, wm6Var3.g);
                if (wm6Var3.h == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.g(8, r1.intValue());
                }
                rm7Var.C(9, str81);
                break;
            case 27:
                wm6 wm6Var4 = (wm6) obj;
                rm7Var.getClass();
                wm6Var4.getClass();
                String str85 = wm6Var4.a;
                rm7Var.C(1, str85);
                rm7Var.C(2, wm6Var4.b);
                String str86 = wm6Var4.c;
                if (str86 == null) {
                    rm7Var.h(3);
                } else {
                    rm7Var.C(3, str86);
                }
                String str87 = wm6Var4.d;
                if (str87 == null) {
                    rm7Var.h(4);
                } else {
                    rm7Var.C(4, str87);
                }
                String str88 = wm6Var4.e;
                if (str88 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str88);
                }
                Long l20 = wm6Var4.f;
                if (l20 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.g(6, l20.longValue());
                }
                rm7Var.g(7, wm6Var4.g);
                if (wm6Var4.h == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.g(8, r1.intValue());
                }
                rm7Var.C(9, str85);
                break;
            case 28:
                wr7 wr7Var = (wr7) obj;
                rm7Var.getClass();
                wr7Var.getClass();
                String str89 = wr7Var.a;
                rm7Var.C(1, str89);
                rm7Var.g(2, wr7Var.b);
                rm7Var.C(3, str89);
                break;
            default:
                xb8 xb8Var2 = (xb8) obj;
                rm7Var.getClass();
                xb8Var2.getClass();
                String str90 = xb8Var2.a;
                rm7Var.C(1, str90);
                rm7Var.C(2, xb8Var2.b);
                rm7Var.C(3, xb8Var2.c);
                rm7Var.C(4, xb8Var2.d);
                String str91 = xb8Var2.e;
                if (str91 == null) {
                    rm7Var.h(5);
                } else {
                    rm7Var.C(5, str91);
                }
                String str92 = xb8Var2.f;
                if (str92 == null) {
                    rm7Var.h(6);
                } else {
                    rm7Var.C(6, str92);
                }
                if (xb8Var2.g == null) {
                    rm7Var.h(7);
                } else {
                    rm7Var.g(7, r2.intValue());
                }
                String str93 = xb8Var2.h;
                if (str93 == null) {
                    rm7Var.h(8);
                } else {
                    rm7Var.C(8, str93);
                }
                rm7Var.g(9, xb8Var2.i ? 1L : 0L);
                rm7Var.g(10, xb8Var2.j ? 1L : 0L);
                Long l21 = xb8Var2.k;
                if (l21 == null) {
                    rm7Var.h(11);
                } else {
                    rm7Var.g(11, l21.longValue());
                }
                Long l22 = xb8Var2.l;
                if (l22 == null) {
                    rm7Var.h(12);
                } else {
                    rm7Var.g(12, l22.longValue());
                }
                rm7Var.g(13, xb8Var2.m);
                rm7Var.g(14, xb8Var2.n);
                Long l23 = xb8Var2.o;
                if (l23 == null) {
                    rm7Var.h(15);
                } else {
                    rm7Var.g(15, l23.longValue());
                }
                String str94 = xb8Var2.p;
                if (str94 == null) {
                    rm7Var.h(16);
                } else {
                    rm7Var.C(16, str94);
                }
                rm7Var.g(17, xb8Var2.q ? 1L : 0L);
                rm7Var.g(18, xb8Var2.r ? 1L : 0L);
                rm7Var.g(19, xb8Var2.s ? 1L : 0L);
                rm7Var.C(20, str90);
                break;
        }
    }
}
