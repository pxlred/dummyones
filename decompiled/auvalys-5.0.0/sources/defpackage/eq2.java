package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.MediaCodec;
import android.media.Spatializer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Surface;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eq2 implements y61, fn2 {
    public static final dq2 i0 = new dq2();
    public boolean X;
    public final Object Y;
    public Object Z;
    public Object h0;

    public eq2(Context context, Runnable runnable, Boolean bool) {
        AudioManager audioManagerL0 = context == null ? null : oz.l0(context);
        if (audioManagerL0 == null || (bool != null && bool.booleanValue())) {
            this.Y = null;
            this.X = false;
            this.Z = null;
            this.h0 = null;
            return;
        }
        Spatializer spatializer = audioManagerL0.getSpatializer();
        this.Y = spatializer;
        this.X = spatializer.getImmersiveAudioLevel() != 0;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        Handler handler = new Handler(looperMyLooper);
        this.Z = handler;
        ne8 ne8Var = new ne8(runnable);
        this.h0 = ne8Var;
        spatializer.addOnSpatializerStateChangedListener(new u00(handler, (byte) 0), ne8Var);
    }

    public static double G(cq2 cq2Var, cq2 cq2Var2) {
        double d = cq2Var.a - cq2Var2.a;
        double d2 = cq2Var.b - cq2Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void m(mk5[][][] mk5VarArr, int i, mk5 mk5Var) {
        mk5[] mk5VarArr2 = mk5VarArr[i + mk5Var.d][mk5Var.c];
        gl5 gl5Var = mk5Var.a;
        int iOrdinal = gl5Var.ordinal();
        char c = 2;
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                c = 1;
            } else if (iOrdinal == 4) {
                c = 3;
            } else {
                if (iOrdinal != 6) {
                    df5.t("Illegal mode ", gl5Var);
                    return;
                }
                c = 0;
            }
        }
        mk5 mk5Var2 = mk5VarArr2[c];
        if (mk5Var2 == null || mk5Var2.f > mk5Var.f) {
            mk5VarArr2[c] = mk5Var;
        }
    }

    public static boolean o(gl5 gl5Var, char c) {
        int iOrdinal = gl5Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                if ((c < '`' ? oe2.a[c] : -1) == -1) {
                    return false;
                }
            } else if (iOrdinal != 4) {
                if (iOrdinal != 6) {
                    return false;
                }
                return oe2.b(String.valueOf(c));
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static float p(int i, int[] iArr) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean x(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i < 5) {
                int i3 = iArr[i];
                if (i3 == 0) {
                    break;
                }
                i2 += i3;
                i++;
            } else if (i2 >= 7) {
                float f = i2 / 7.0f;
                float f2 = f / 2.0f;
                if (Math.abs(f - iArr[0]) >= f2 || Math.abs(f - iArr[1]) >= f2 || Math.abs((f * 3.0f) - iArr[2]) >= 3.0f * f2 || Math.abs(f - iArr[3]) >= f2 || Math.abs(f - iArr[4]) >= f2) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    public static np9 y(int i) {
        int iD = wl1.D(i);
        return iD != 0 ? iD != 1 ? np9.c(40) : np9.c(26) : np9.c(9);
    }

    public boolean A() {
        ArrayList arrayList = (ArrayList) this.Z;
        int size = arrayList.size();
        int size2 = arrayList.size();
        float fAbs = 0.0f;
        int i = 0;
        int i2 = 0;
        float f = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            cq2 cq2Var = (cq2) obj;
            if (cq2Var.d >= 2) {
                i++;
                f += cq2Var.c;
            }
        }
        if (i >= 3) {
            float f2 = f / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                fAbs += Math.abs(((cq2) obj2).c - f2);
            }
            if (fAbs <= f * 0.05f) {
                return true;
            }
        }
        return false;
    }

    public nx2 B() throws mx2 {
        nx2 nx2Var = (nx2) this.h0;
        if (nx2Var != null) {
            return nx2Var;
        }
        int iS = 0;
        int iS2 = 0;
        for (int i = 0; i < 6; i++) {
            iS2 = s(i, 8, iS2);
        }
        int iS3 = s(8, 7, s(8, 8, s(7, 8, iS2)));
        for (int i2 = 5; i2 >= 0; i2--) {
            iS3 = s(8, i2, iS3);
        }
        int i3 = ((ac0) this.Y).Y;
        int i4 = i3 - 7;
        for (int i5 = i3 - 1; i5 >= i4; i5--) {
            iS = s(8, i5, iS);
        }
        for (int i6 = i3 - 8; i6 < i3; i6++) {
            iS = s(i6, 8, iS);
        }
        nx2 nx2VarA = nx2.a(iS3, iS);
        if (nx2VarA == null) {
            nx2VarA = nx2.a(iS3 ^ 21522, iS ^ 21522);
        }
        this.h0 = nx2VarA;
        if (nx2VarA != null) {
            return nx2VarA;
        }
        throw mx2.a();
    }

    public np9 C() throws mx2 {
        np9 np9Var = (np9) this.Z;
        if (np9Var != null) {
            return np9Var;
        }
        int i = ((ac0) this.Y).Y;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return np9.c(i2);
        }
        int i3 = i - 11;
        int iS = 0;
        int iS2 = 0;
        for (int i4 = 5; i4 >= 0; i4--) {
            for (int i5 = i - 9; i5 >= i3; i5--) {
                iS2 = s(i5, i4, iS2);
            }
        }
        np9 np9VarB = np9.b(iS2);
        if (np9VarB != null && (np9VarB.a * 4) + 17 == i) {
            this.Z = np9VarB;
            return np9VarB;
        }
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                iS = s(i6, i7, iS);
            }
        }
        np9 np9VarB2 = np9.b(iS);
        if (np9VarB2 == null || (np9VarB2.a * 4) + 17 != i) {
            throw mx2.a();
        }
        this.Z = np9VarB2;
        return np9VarB2;
    }

    public void D() {
        if (((nx2) this.h0) == null) {
            return;
        }
        int i = wl1.E(8)[((nx2) this.h0).b];
        ac0 ac0Var = (ac0) this.Y;
        int i2 = ac0Var.Y;
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                if (fo0.a(i, i3, i4)) {
                    ac0Var.a(i4, i3);
                }
            }
        }
    }

    @Override // defpackage.fn2
    public vc9 E(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.h0;
        fn2 fn2Var = (fn2) this.Y;
        if (i2 != 3 && i2 != 5) {
            this.X = true;
        }
        if (i2 != 3) {
            return fn2Var.E(i, i2);
        }
        kr8 kr8Var = (kr8) sparseArray.get(i);
        if (kr8Var != null) {
            return kr8Var;
        }
        kr8 kr8Var2 = new kr8(fn2Var.E(i, i2), (hr8) this.Z);
        sparseArray.put(i, kr8Var2);
        return kr8Var2;
    }

    public void F(boolean z) {
        if (z == this.X) {
            return;
        }
        dx8 dx8Var = (dx8) this.h0;
        if (z) {
            final byte b = 0;
            dx8Var.f(new Runnable(this) { // from class: uy
                public final /* synthetic */ eq2 Y;

                {
                    this.Y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    eq2 eq2Var = this.Y;
                    switch (b2) {
                        case 0:
                            ((Context) eq2Var.Y).registerReceiver((vy) eq2Var.Z, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                            break;
                        default:
                            ((Context) eq2Var.Y).unregisterReceiver((vy) eq2Var.Z);
                            break;
                    }
                }
            });
            this.X = true;
        } else {
            final byte b2 = 1;
            dx8Var.f(new Runnable(this) { // from class: uy
                public final /* synthetic */ eq2 Y;

                {
                    this.Y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    eq2 eq2Var = this.Y;
                    switch (b22) {
                        case 0:
                            ((Context) eq2Var.Y).registerReceiver((vy) eq2Var.Z, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                            break;
                        default:
                            ((Context) eq2Var.Y).unregisterReceiver((vy) eq2Var.Z);
                            break;
                    }
                }
            });
            this.X = false;
        }
    }

    @Override // defpackage.fn2
    public void H(ht7 ht7Var) {
        ((fn2) this.Y).H(ht7Var);
    }

    @Override // defpackage.y61
    public void a() {
        ((zd6) this.h0).release();
    }

    @Override // defpackage.y61
    public jx2 b() {
        return (jx2) this.Y;
    }

    @Override // defpackage.y61
    public boolean c() {
        return this.X;
    }

    @Override // defpackage.y61
    public jx2 d() {
        return (jx2) this.Y;
    }

    @Override // defpackage.y61
    public ByteBuffer e() {
        return null;
    }

    @Override // defpackage.y61
    public boolean g(ut1 ut1Var) {
        if (this.X) {
            return false;
        }
        ut1Var.i0 = (ByteBuffer) this.Z;
        return true;
    }

    @Override // defpackage.y61
    public Surface getInputSurface() {
        return (zd6) this.h0;
    }

    @Override // defpackage.y61
    public String getName() {
        return "DroppingEncoder";
    }

    @Override // defpackage.y61
    public MediaCodec.BufferInfo h() {
        return null;
    }

    @Override // defpackage.y61
    public void i() {
        this.X = true;
    }

    @Override // defpackage.y61
    public void j(ut1 ut1Var) {
        w02.K("Input buffer can not be queued after the input stream has ended.", !this.X);
        if (ut1Var.c(4)) {
            this.X = true;
        }
        ut1Var.d();
        ut1Var.i0 = null;
    }

    @Override // defpackage.y61
    public jx2 l() {
        return (jx2) this.Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n(np9 np9Var, mk5[][][] mk5VarArr, int i, mk5 mk5Var) {
        int i2;
        String str = (String) this.Y;
        bc2 bc2Var = (bc2) this.Z;
        CharsetEncoder[] charsetEncoderArr = bc2Var.a;
        int length = charsetEncoderArr.length;
        int i3 = bc2Var.b;
        if (i3 >= 0) {
            char cCharAt = str.charAt(i);
            if (charsetEncoderArr[i3].canEncode("" + cCharAt)) {
                length = i3 + 1;
            } else {
                i3 = 0;
            }
        }
        int i4 = length;
        for (int i5 = i3; i5 < i4; i5++) {
            char cCharAt2 = str.charAt(i);
            if (charsetEncoderArr[i5].canEncode("" + cCharAt2)) {
                m(mk5VarArr, i, new mk5(this, gl5.BYTE, i, i5, 1, mk5Var, np9Var));
            }
        }
        char cCharAt3 = str.charAt(i);
        gl5 gl5Var = gl5.KANJI;
        if (o(gl5Var, cCharAt3)) {
            m(mk5VarArr, i, new mk5(this, gl5Var, i, 0, 1, mk5Var, np9Var));
        }
        int length2 = str.length();
        char cCharAt4 = str.charAt(i);
        gl5 gl5Var2 = gl5.ALPHANUMERIC;
        int i6 = 2;
        if (o(gl5Var2, cCharAt4)) {
            int i7 = i + 1;
            m(mk5VarArr, i, new mk5(this, gl5Var2, i, 0, (i7 >= length2 || !o(gl5Var2, str.charAt(i7))) ? 1 : 2, mk5Var, np9Var));
        }
        char cCharAt5 = str.charAt(i);
        gl5 gl5Var3 = gl5.NUMERIC;
        if (o(gl5Var3, cCharAt5)) {
            int i8 = i + 1;
            if (i8 >= length2 || !o(gl5Var3, str.charAt(i8))) {
                i2 = 1;
            } else {
                int i9 = i + 2;
                if (i9 < length2 && o(gl5Var3, str.charAt(i9))) {
                    i6 = 3;
                }
                i2 = i6;
            }
            m(mk5VarArr, i, new mk5(this, gl5Var3, i, 0, i2, mk5Var, np9Var));
        }
    }

    public void q(boolean z) {
        n32 n32Var = (n32) this.h0;
        synchronized (n32Var.l0) {
            try {
                if (this.X) {
                    throw new IllegalStateException("editor is closed");
                }
                if (tt3.o0(((k32) this.Y).g, this)) {
                    n32Var.d(this, z);
                }
                this.X = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fn2
    public void r() {
        SparseArray sparseArray = (SparseArray) this.h0;
        ((fn2) this.Y).r();
        if (this.X) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((kr8) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public int s(int i, int i2, int i3) {
        boolean z = this.X;
        ac0 ac0Var = (ac0) this.Y;
        return z ? ac0Var.b(i2, i) : ac0Var.b(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    public z44 t(np9 np9Var) throws m00 {
        int i;
        String str = (String) this.Y;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((bc2) this.Z).a;
        mk5[][][] mk5VarArr = (mk5[][][]) Array.newInstance((Class<?>) mk5.class, length + 1, charsetEncoderArr.length, 4);
        n(np9Var, mk5VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    mk5 mk5Var = mk5VarArr[i2][i3][i4];
                    if (mk5Var != null && i2 < length) {
                        n(np9Var, mk5VarArr, i2, mk5Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                mk5 mk5Var2 = mk5VarArr[length][i8][i9];
                if (mk5Var2 != null && (i = mk5Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new z44(this, np9Var, mk5VarArr[length][i5][i7]);
        }
        throw new m00(u06.n("Internal error: failed to encode \"", str, "\""));
    }

    public qb5 u(UUID uuid, ek2 ek2Var) throws rb5 {
        String str = ek2Var.b;
        if (this.X || TextUtils.isEmpty(str)) {
            str = (String) this.Z;
        }
        if (TextUtils.isEmpty(str)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            w02.F("The uri must be set.", uri);
            throw new rb5(new hs1(uri, 0L, 1, null, map, 0L, -1L, null, 0), uri, od7.k0, 0L, new IllegalStateException("No license URL"));
        }
        HashMap map2 = new HashMap();
        UUID uuid2 = di0.f;
        map2.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : di0.d.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map2.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.h0)) {
            map2.putAll((HashMap) this.h0);
        }
        return e32.l(((gw1) this.Y).a(), str, ek2Var.a, map2);
    }

    public qb5 v(fk2 fk2Var) {
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), fk2Var.a, "\"}".getBytes(charset)};
        long length = 0;
        for (int i = 0; i < 3; i++) {
            length += bArr[i].length;
        }
        int i2 = (int) length;
        w02.B(length == ((long) i2), "the total number of elements (%s) in the arrays must fit in an int", length);
        byte[] bArr2 = new byte[i2];
        int length2 = 0;
        for (int i3 = 0; i3 < 3; i3++) {
            byte[] bArr3 = bArr[i3];
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr3.length;
        }
        as1 as1VarA = ((gw1) this.Y).a();
        String str = fk2Var.b;
        String string = jg5.i.toString();
        String strValueOf = String.valueOf(i2);
        dt1.I("Content-Length", strValueOf);
        return e32.l(as1VarA, str, bArr2, od7.i(2, new Object[]{"Content-Type", string, "Content-Length", strValueOf}, null));
    }

    public v86 w(int i) {
        v86 v86Var;
        n32 n32Var = (n32) this.h0;
        synchronized (n32Var.l0) {
            if (this.X) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.Z)[i] = true;
            Object obj = ((k32) this.Y).d.get(i);
            x32.j(n32Var.u0, (v86) obj);
            v86Var = (v86) obj;
        }
        return v86Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean z(int i, int i2, int[] iArr) {
        char c;
        float fP;
        char c2;
        boolean z;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = (ArrayList) this.Z;
        boolean z2 = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iP = (int) p(i2, iArr);
        int i7 = iArr[2];
        ac0 ac0Var = (ac0) this.Y;
        int i8 = ac0Var.Y;
        int i9 = ac0Var.X;
        int[] iArr2 = (int[]) this.h0;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (i10 >= 0 && ac0Var.b(iP, i10)) {
            iArr2[2] = iArr2[2] + 1;
            i10--;
        }
        float fP2 = Float.NaN;
        if (i10 >= 0) {
            while (i10 >= 0 && !ac0Var.b(iP, i10)) {
                c = c3;
                int i11 = iArr2[1];
                if (i11 > i7) {
                    break;
                }
                iArr2[1] = i11 + 1;
                i10--;
                c3 = c;
            }
            c = c3;
            if (i10 >= 0 && iArr2[1] <= i7) {
                while (i10 >= 0 && ac0Var.b(iP, i10)) {
                    int i12 = iArr2[0];
                    if (i12 > i7) {
                        break;
                    }
                    iArr2[0] = i12 + 1;
                    i10--;
                }
                if (iArr2[0] <= i7) {
                    int i13 = i + 1;
                    while (i13 < i8 && ac0Var.b(iP, i13)) {
                        iArr2[c] = iArr2[c] + 1;
                        i13++;
                    }
                    if (i13 != i8) {
                        while (i13 < i8 && !ac0Var.b(iP, i13)) {
                            int i14 = iArr2[3];
                            if (i14 >= i7) {
                                break;
                            }
                            iArr2[3] = i14 + 1;
                            i13++;
                        }
                        if (i13 != i8 && iArr2[3] < i7) {
                            while (i13 < i8 && ac0Var.b(iP, i13)) {
                                int i15 = iArr2[4];
                                if (i15 >= i7) {
                                    break;
                                }
                                iArr2[4] = i15 + 1;
                                i13++;
                            }
                            int i16 = iArr2[4];
                            fP = (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < i6 * 2 && x(iArr2)) ? p(i13, iArr2) : Float.NaN;
                        }
                    }
                }
            }
            if (!Float.isNaN(fP)) {
                int i17 = (int) fP;
                int i18 = iArr[c];
                Arrays.fill(iArr2, 0);
                int i19 = iP;
                while (i19 >= 0 && ac0Var.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                }
                if (i19 < 0) {
                    c2 = 3;
                } else {
                    while (i19 >= 0 && !ac0Var.b(i19, i17)) {
                        c2 = c4;
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                        c4 = c2;
                    }
                    c2 = c4;
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && ac0Var.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = iP + 1;
                            while (i22 < i9 && ac0Var.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !ac0Var.b(i22, i17)) {
                                    int i23 = iArr2[c2];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[c2] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[c2] < i18) {
                                    while (i22 < i9 && ac0Var.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[c2]) + i25) - i6) * 5 < i6 && x(iArr2)) {
                                        fP2 = p(i22, iArr2);
                                    }
                                }
                            }
                        }
                    }
                }
                if (!Float.isNaN(fP2)) {
                    int i26 = (int) fP2;
                    Arrays.fill(iArr2, 0);
                    int i27 = 0;
                    while (i17 >= i27 && i26 >= i27 && ac0Var.b(i26 - i27, i17 - i27)) {
                        iArr2[c] = iArr2[c] + 1;
                        i27++;
                    }
                    if (iArr2[c] != 0) {
                        while (i17 >= i27 && i26 >= i27 && !ac0Var.b(i26 - i27, i17 - i27)) {
                            iArr2[1] = iArr2[1] + 1;
                            i27++;
                        }
                        if (iArr2[1] != 0) {
                            while (i17 >= i27 && i26 >= i27 && ac0Var.b(i26 - i27, i17 - i27)) {
                                iArr2[0] = iArr2[0] + 1;
                                i27++;
                            }
                            if (iArr2[0] != 0) {
                                int i28 = ac0Var.Y;
                                int i29 = 1;
                                while (true) {
                                    int i30 = i17 + i29;
                                    z = z2;
                                    if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !ac0Var.b(i5, i30)) {
                                        break;
                                    }
                                    iArr2[c] = iArr2[c] + 1;
                                    i29++;
                                    z2 = z ? 1 : 0;
                                }
                                while (true) {
                                    int i31 = i17 + i29;
                                    if (i31 >= i28 || (i4 = i26 + i29) >= i9 || ac0Var.b(i4, i31)) {
                                        break;
                                    }
                                    iArr2[c2] = iArr2[c2] + 1;
                                    i29++;
                                }
                                if (iArr2[c2] == 0) {
                                    return z;
                                }
                                while (true) {
                                    int i32 = i17 + i29;
                                    if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !ac0Var.b(i3, i32)) {
                                        break;
                                    }
                                    iArr2[4] = iArr2[4] + 1;
                                    i29++;
                                }
                                if (iArr2[4] == 0) {
                                    return z;
                                }
                                int i33 = z ? 1 : 0;
                                int i34 = i33;
                                while (i33 < 5) {
                                    int i35 = iArr2[i33];
                                    if (i35 == 0) {
                                        return z;
                                    }
                                    i34 += i35;
                                    i33++;
                                }
                                if (i34 < 7) {
                                    return z;
                                }
                                float f = i34 / 7.0f;
                                float f2 = f / 1.333f;
                                if (Math.abs(f - iArr2[z ? 1 : 0]) >= f2 || Math.abs(f - iArr2[1]) >= f2 || Math.abs((f * 3.0f) - iArr2[c]) >= 3.0f * f2 || Math.abs(f - iArr2[c2]) >= f2 || Math.abs(f - iArr2[4]) >= f2) {
                                    return z;
                                }
                                float f3 = i6 / 7.0f;
                                for (int i36 = z ? 1 : 0; i36 < arrayList.size(); i36++) {
                                    cq2 cq2Var = (cq2) arrayList.get(i36);
                                    float f4 = cq2Var.c;
                                    float f5 = cq2Var.a;
                                    float f6 = cq2Var.b;
                                    if (Math.abs(fP - f6) <= f3 && Math.abs(fP2 - f5) <= f3) {
                                        float fAbs = Math.abs(f3 - f4);
                                        if (fAbs <= 1.0f || fAbs <= f4) {
                                            int i37 = cq2Var.d;
                                            int i38 = i37 + 1;
                                            float f7 = i37;
                                            float f8 = i38;
                                            arrayList.set(i36, new cq2(((f5 * f7) + fP2) / f8, ((f6 * f7) + fP) / f8, ((f7 * cq2Var.c) + f3) / f8, i38));
                                            return true;
                                        }
                                    }
                                }
                                arrayList.add(new cq2(fP2, fP, f3, 1));
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        c = 2;
        if (!Float.isNaN(fP)) {
        }
        return false;
    }

    @Override // defpackage.y61
    public void k() {
    }

    @Override // defpackage.y61
    public void f(long j) {
    }

    public eq2(fn2 fn2Var, hr8 hr8Var) {
        this.Y = fn2Var;
        this.Z = hr8Var;
        this.h0 = new SparseArray();
    }

    public eq2(ac0 ac0Var, byte b) throws mx2 {
        switch (b) {
            case 2:
                int i = ac0Var.Y;
                if (i >= 21 && (i & 3) == 1) {
                    this.Y = ac0Var;
                    return;
                }
                throw mx2.a();
            default:
                this.Y = ac0Var;
                this.Z = new ArrayList();
                this.h0 = new int[5];
                return;
        }
    }

    public eq2(Context context, Looper looper, Looper looper2, yk2 yk2Var, zw8 zw8Var) {
        this.Y = context.getApplicationContext();
        this.h0 = zw8Var.a(looper, null);
        this.Z = new vy(this, zw8Var.a(looper2, null), yk2Var);
    }

    public eq2() {
        this.Y = new Object();
        this.Z = new ArrayList();
        this.h0 = new ArrayList();
        this.X = true;
    }

    public eq2(String str, boolean z, gw1 gw1Var) {
        w02.A((z && TextUtils.isEmpty(str)) ? false : true);
        this.Y = gw1Var;
        this.Z = str;
        this.X = z;
        this.h0 = new HashMap();
    }

    public eq2(String str, Charset charset, boolean z, ni2 ni2Var) {
        this.Y = str;
        this.X = z;
        this.Z = new bc2(str, charset);
        this.h0 = ni2Var;
    }

    public eq2(jx2 jx2Var) {
        this.Y = jx2Var;
        this.Z = ByteBuffer.allocateDirect(8196).order(ByteOrder.nativeOrder());
        this.h0 = zd6.b(false);
    }

    public eq2(ia4 ia4Var, uq8 uq8Var, tu6 tu6Var) {
        this.Y = ia4Var;
        this.Z = uq8Var;
        this.h0 = tu6Var;
        this.X = true;
    }

    public eq2(n32 n32Var, k32 k32Var) {
        this.h0 = n32Var;
        this.Y = k32Var;
        this.Z = new boolean[2];
    }
}
