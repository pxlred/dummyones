package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.database.SQLException;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Range;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.WeakHashMap;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class w02 {
    public static hl3 Y;
    public static hl3 Z;
    public static hl3 h0;
    public static hl3 i0;
    public static hl3 j0;
    public final /* synthetic */ byte X;

    public /* synthetic */ w02(byte b) {
        this.X = b;
    }

    public static void A(boolean z) {
        if (z) {
            return;
        }
        w57.a();
    }

    public static boolean A0(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof om3) {
            collection = ((pd7) ((om3) collection)).i();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= set.remove(it.next());
            }
            return zRemove;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }

    public static void B(boolean z, String str, long j) {
        if (z) {
            return;
        }
        qi0.n(qp8.g(str, Long.valueOf(j)));
    }

    public static final void B0(int i, String str) {
        throw new SQLException(u06.k(i, "Error code: ").concat(", message: ".concat(str)));
    }

    public static void C(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        qi0.n(qp8.g(str, obj));
    }

    public static final long C0(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    public static void D(int i, int i2) {
        String strG;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strG = qp8.g("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    qi0.n(u06.k(i2, "negative size: "));
                    return;
                }
                strG = qp8.g("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strG);
        }
    }

    public static int D0(float f) {
        return Color.argb((int) (v62.A(f, 0.0f, 1.0f) * 255.0f), 255, 255, 255);
    }

    public static void E(Object obj) {
        obj.getClass();
    }

    public static int E0(float f, int i) {
        return Color.argb((int) (v62.A(f, 0.0f, 1.0f) * Color.alpha(i)), Color.red(i), Color.green(i), Color.blue(i));
    }

    public static void F(String str, Object obj) {
        if (obj != null) {
            return;
        }
        w57.e(str);
    }

    public static void F0(byte[] bArr, File file, File file2) throws IOException {
        file.getClass();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2), 8192);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                G0(bArr, fileInputStream, file.length(), bufferedOutputStream);
                fileInputStream.close();
                bufferedOutputStream.close();
            } finally {
            }
        } finally {
        }
    }

    public static final void G(int i) {
        if (i >= 1) {
            return;
        }
        qi0.m(u06.k(i, "Expected positive parallelism level, but got "));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r16 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0078, code lost:
    
        r21.write(r17, 0, r9);
        r6 = defpackage.u06.q(new java.lang.StringBuilder("<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>\n<x:xmpmeta xmlns:x=\"adobe:ns:meta/\" x:xmptk=\"Auvalys\">\n <rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">\n  <rdf:Description rdf:about=\"\"\n    xmlns:Camera=\"http://ns.google.com/photos/1.0/camera/\"\n    xmlns:Container=\"http://ns.google.com/photos/1.0/container/\"\n    xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\"\n   Camera:MotionPhoto=\"1\"\n   Camera:MotionPhotoVersion=\"1\"\n   Camera:MotionPhotoPresentationTimestampUs=\"0\">\n   <Container:Directory>\n    <rdf:Seq>\n     <rdf:li rdf:parseType=\"Resource\">\n      <Container:Item\n       Item:Mime=\"image/jpeg\"\n       Item:Semantic=\"Primary\"\n       Item:Length=\"0\"/>\n     </rdf:li>\n     <rdf:li rdf:parseType=\"Resource\">\n      <Container:Item\n       Item:Mime=\"video/mp4\"\n       Item:Semantic=\"MotionPhoto\"\n       Item:Length=\""), r19, "\"/>\n     </rdf:li>\n    </rdf:Seq>\n   </Container:Directory>\n  </rdf:Description>\n </rdf:RDF>\n</x:xmpmeta>\n<?xpacket end=\"w\"?>");
        r10 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(defpackage.cx0.c);
        r10.getClass();
        r6 = r6.getBytes(defpackage.cx0.a);
        r6.getClass();
        r6 = defpackage.rt.V0(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a2, code lost:
    
        if (r6.length > 65533) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a4, code lost:
    
        r10 = r6.length + 2;
        r5 = new byte[4];
        r5[0] = -1;
        r5[r16 ? 1 : 0] = -31;
        r5[2] = (byte) (r10 >>> 8);
        r5[3] = (byte) (255 & r10);
        r21.write(defpackage.rt.V0(r5, r6));
        r21.write(r17, r9, r17.length - r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cf, code lost:
    
        if (defpackage.l6a.r(r18, r21, 8192) != r19) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d1, code lost:
    
        r21.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d4, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d5, code lost:
    
        defpackage.qi0.p("video length changed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00db, code lost:
    
        defpackage.qi0.n("XMP too large");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e0, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void G0(byte[] bArr, FileInputStream fileInputStream, long j, BufferedOutputStream bufferedOutputStream) throws IOException {
        boolean z;
        boolean z2;
        if (bArr.length >= 4 && (bArr[0] & 255) == 255) {
            boolean z3 = true;
            if ((bArr[1] & 255) == 216) {
                int i = 2;
                while (true) {
                    int i2 = i + 4;
                    if (i2 > bArr.length || (bArr[i] & 255) != 255 || ((z = bArr[i + 1] & 255) != 224 && z != 225)) {
                        break;
                    }
                    int i3 = ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
                    if (z == 225) {
                        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(cx0.c);
                        bytes.getClass();
                        if (bytes.length + i2 <= bArr.length) {
                            int length = bytes.length;
                            int i4 = 0;
                            while (i4 < length) {
                                z2 = z3;
                                if (bArr[i2 + i4] != bytes[i4]) {
                                    break;
                                }
                                i4++;
                                z3 = z2;
                            }
                            qi0.p("already has XMP");
                            return;
                        }
                        z2 = z3;
                    }
                    i += i3 + 2;
                    z3 = z2;
                }
            }
        }
        qi0.n("not a JPEG");
    }

    public static void H(int i, int i2) {
        if (i < 0 || i > i2) {
            ju1.m(t(i, i2, "index"));
        }
    }

    public static void H0(Parcel parcel, List list) {
        if (list == null) {
            parcel.writeInt(-1);
            return;
        }
        int size = list.size();
        parcel.writeInt(size);
        for (int i = 0; i < size; i++) {
            I0(parcel, (Parcelable) list.get(i));
        }
    }

    public static void I(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? t(i, i3, "start index") : (i2 < 0 || i2 > i3) ? t(i2, i3, "end index") : qp8.g("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void I0(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static void J(int i, String str, boolean z) {
        if (z) {
            return;
        }
        qi0.p(qp8.g(str, Integer.valueOf(i)));
    }

    public static void K(Object obj, boolean z) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void L(boolean z) {
        if (z) {
            return;
        }
        w57.m();
    }

    public static void M(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        qi0.p(qp8.g(str, obj));
    }

    public static int N(int i) {
        if (i < 0) {
            return 0;
        }
        if (i > 255) {
            return 255;
        }
        return i;
    }

    public static boolean P(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                return set.containsAll(set2);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static final void Q(pm7 pm7Var, String str) {
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0(str);
        try {
            rm7VarZ0.u0();
            r55.D(rm7VarZ0, null);
        } finally {
        }
    }

    public static final void R(int i, lf1 lf1Var, h13 h13Var, String str, String str2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-452773210);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.g(str2) ? 256 : 128);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            k54 k54Var = new k54(0, 0, 6, 119);
            rb2 rb2Var = i89.a;
            b33Var = b33Var2;
            f72.i(str, h13Var, l68.f(il5.b, 1.0f), false, null, rw.Y(-1201061684, new s01(str2, (byte) 17), b33Var2), null, null, k54Var, null, true, 0, 0, null, js5.v(((k76) b33Var2.k(rb2Var)).e, ((k76) b33Var2.k(rb2Var)).e, 0L, 0L, ((k76) b33Var2.k(rb2Var)).h, ((k76) b33Var2.k(rb2Var)).h, 0L, ((k76) b33Var2.k(rb2Var)).h, 0L, b33Var2, 2139092732), b33Var, (i2 & 14) | 1573296, 12779520, 4030392);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fi2(str, h13Var, str2, i, (byte) 2);
        }
    }

    public static hz7 S(Set set, tt6 tt6Var) {
        if (set instanceof SortedSet) {
            Collection collection = (SortedSet) set;
            if (!(collection instanceof hz7)) {
                return new iz7(collection, tt6Var);
            }
            hz7 hz7Var = (hz7) collection;
            return new iz7((SortedSet) hz7Var.X, new ut6(Arrays.asList(hz7Var.Y, tt6Var)));
        }
        if (set instanceof hz7) {
            hz7 hz7Var2 = (hz7) set;
            return new hz7((Set) hz7Var2.X, new ut6(Arrays.asList(hz7Var2.Y, tt6Var)));
        }
        set.getClass();
        return new hz7(set, tt6Var);
    }

    public static final x64 T(x64 x64Var) {
        x64 x64Var2;
        x64 x64VarA0 = x64Var.a0();
        while (true) {
            x64 x64Var3 = x64VarA0;
            x64Var2 = x64Var;
            x64Var = x64Var3;
            if (x64Var == null) {
                break;
            }
            x64VarA0 = x64Var.a0();
        }
        yv5 yv5Var = x64Var2 instanceof yv5 ? (yv5) x64Var2 : null;
        if (yv5Var == null) {
            return x64Var2;
        }
        yv5 yv5Var2 = yv5Var.A0;
        while (true) {
            yv5 yv5Var3 = yv5Var2;
            yv5 yv5Var4 = yv5Var;
            yv5Var = yv5Var3;
            if (yv5Var == null) {
                return yv5Var4;
            }
            yv5Var2 = yv5Var.A0;
        }
    }

    public static final js2 U(js2 js2Var, zl1 zl1Var) {
        if (zl1Var.k0(u02.t0) == null) {
            return zl1Var.equals(de2.X) ? js2Var : js2Var instanceof i23 ? i23.c((i23) js2Var, zl1Var, 0, null, 6) : new xv0(js2Var, zl1Var, 0, null, 12);
        }
        w57.o("Flow context cannot contain job in it. Had ", zl1Var);
        return null;
    }

    public static final long V(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f;
        return (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final hl3 W() {
        hl3 hl3Var = Y;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 2.0f);
        w86VarD.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        w86VarD.l(4.48f, 10.0f, 10.0f, 10.0f);
        w86VarD.l(10.0f, -4.48f, 10.0f, -10.0f);
        w86VarD.k(17.52f, 2.0f, 12.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 17.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.n(-4.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.l(1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(4.0f);
        w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        um2.x(w86VarD, 13.0f, 9.0f, -2.0f);
        w86VarD.h(11.0f, 7.0f);
        w86VarD.g(2.0f);
        w86VarD.n(2.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        Y = hl3VarD;
        return hl3VarD;
    }

    public static final int X(oo5 oo5Var, long j, cu9 cu9Var) {
        float fH = cu9Var != null ? cu9Var.h() : 0.0f;
        int i = (int) (4294967295L & j);
        int iE = oo5Var.e(Float.intBitsToFloat(i));
        if (Float.intBitsToFloat(i) < oo5Var.f(iE) - fH || Float.intBitsToFloat(i) > oo5Var.b(iE) + fH) {
            return -1;
        }
        int i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) < (-fH) || Float.intBitsToFloat(i2) > oo5Var.d + fH) {
            return -1;
        }
        return iE;
    }

    public static final hl3 Y() {
        hl3 hl3Var = Z;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.LocalFireDepartment", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new d96(12.0f, 12.9f));
        arrayList.add(new k96(-2.03f, 2.0f));
        arrayList.add(new i96(-0.46f, 0.46f, -0.82f, 1.03f, -0.93f, 1.67f));
        arrayList.add(new a96(8.74f, 18.41f, 10.18f, 20.0f, 12.0f, 20.0f));
        arrayList.add(new n96(3.26f, -1.59f, 2.96f, -3.42f));
        arrayList.add(new i96(-0.11f, -0.64f, -0.46f, -1.22f, -0.93f, -1.67f));
        arrayList.add(new c96(12.0f, 12.9f));
        arrayList.add(z86.c);
        gl3.c(gl3Var, arrayList, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(15.56f, 6.55f, 15.56f, 6.55f);
        w86VarG.d(14.38f, 8.02f, 12.0f, 7.19f, 12.0f, 5.3f);
        w86VarG.m(3.77f);
        w86VarG.e(0.0f, -0.8f, -0.89f, -1.28f, -1.55f, -0.84f);
        w86VarG.d(8.12f, 4.49f, 4.0f, 7.97f, 4.0f, 13.0f);
        w86VarG.e(0.0f, 2.92f, 1.56f, 5.47f, 3.89f, 6.86f);
        w86VarG.e(-0.71f, -1.02f, -1.06f, -2.31f, -0.81f, -3.68f);
        w86VarG.e(0.19f, -1.04f, 0.75f, -1.98f, 1.51f, -2.72f);
        w86VarG.i(2.71f, -2.67f);
        w86VarG.e(0.39f, -0.38f, 1.01f, -0.38f, 1.4f, 0.0f);
        w86VarG.i(2.73f, 2.69f);
        w86VarG.e(0.74f, 0.73f, 1.3f, 1.65f, 1.48f, 2.68f);
        w86VarG.e(0.25f, 1.36f, -0.07f, 2.64f, -0.77f, 3.66f);
        w86VarG.e(1.89f, -1.15f, 3.29f, -3.06f, 3.71f, -5.3f);
        w86VarG.e(0.61f, -3.27f, -0.81f, -6.37f, -3.22f, -8.1f);
        w86VarG.d(16.3f, 6.17f, 15.83f, 6.22f, 15.56f, 6.55f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        Z = hl3VarD;
        return hl3VarD;
    }

    public static final int Z(rc4 rc4Var, long j, cu9 cu9Var) {
        long jH0;
        int iX;
        d79 d79VarD = rc4Var.d();
        if (d79VarD != null) {
            oo5 oo5Var = d79VarD.a.b;
            x64 x64VarC = rc4Var.c();
            if (x64VarC != null && (iX = X(oo5Var, (jH0 = x64VarC.h0(j)), cu9Var)) != -1) {
                return oo5Var.g(dy5.a(jH0, (oo5Var.b(iX) + oo5Var.f(iX)) / 2.0f, 1));
            }
        }
        return -1;
    }

    public static final hl3 a0() {
        hl3 hl3Var = h0;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 12.0f);
        w86VarD.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        w86VarD.l(-1.79f, -4.0f, -4.0f, -4.0f);
        w86VarD.l(-4.0f, 1.79f, -4.0f, 4.0f);
        w86VarD.l(1.79f, 4.0f, 4.0f, 4.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 14.0f);
        w86VarD.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        w86VarD.n(1.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(14.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.n(-1.0f);
        w86VarD.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        h0 = hl3VarD;
        return hl3VarD;
    }

    public static final void b(wp7 wp7Var, ArrayList arrayList, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        wp7Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(760687422);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(wp7Var) : b33Var.i(wp7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(arrayList) : b33Var.i(arrayList) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(f13Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            String strI = un9.i(R.string.menus_view_artist, b33Var);
            b33Var.b0(876179595);
            ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                fv fvVar = (fv) obj;
                String str = fvVar.a;
                boolean z = fvVar.b != null;
                boolean zI = ((i2 & 14) == 4 || ((i2 & 8) != 0 && b33Var.i(wp7Var))) | b33Var.i(fvVar);
                Object objP = b33Var.P();
                if (zI || objP == kf1.a) {
                    objP = new ra4(fvVar, wp7Var, (byte) 20);
                    b33Var.k0(objP);
                }
                arrayList2.add(new h38(str, null, z, null, (f13) objP, 46));
            }
            b33Var.q(false);
            n62.c(strI, arrayList2, f13Var, null, b33Var, (i2 << 3) & 7168, 18);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) wp7Var, (Object) arrayList, f13Var, i, (byte) 16);
        }
    }

    public static final hl3 b0() {
        hl3 hl3Var = i0;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.PushPin", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(19.0f, 12.87f);
        w86VarD.e(0.0f, -0.47f, -0.34f, -0.85f, -0.8f, -0.98f);
        w86VarD.d(16.93f, 11.54f, 16.0f, 10.38f, 16.0f, 9.0f);
        w86VarD.m(4.0f);
        w86VarD.i(1.0f, 0.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.f(7.0f);
        w86VarD.d(6.45f, 2.0f, 6.0f, 2.45f, 6.0f, 3.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.i(1.0f, 0.0f);
        w86VarD.n(5.0f);
        w86VarD.e(0.0f, 1.38f, -0.93f, 2.54f, -2.2f, 2.89f);
        w86VarD.d(5.34f, 12.02f, 5.0f, 12.4f, 5.0f, 12.87f);
        w86VarD.m(13.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(4.98f);
        w86VarD.h(11.0f, 21.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.i(-0.02f, -7.0f);
        w86VarD.f(18.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.m(12.87f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 1, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        i0 = hl3VarD;
        return hl3VarD;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(String str, String str2, List list, f13 f13Var, hl3 hl3Var, boolean z, x13 x13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        String str3;
        int i4;
        hl3 hl3Var2;
        int i5;
        boolean z2;
        int i6;
        b33 b33Var;
        x13 x13Var2;
        String str4;
        hl3 hl3Var3;
        boolean z3;
        zb7 zb7VarU;
        list.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1230197583);
        if ((i & 6) == 0) {
            i3 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                str3 = str2;
                i3 |= b33Var2.g(str3) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i3 |= (i & 512) == 0 ? b33Var2.g(list) : b33Var2.i(list) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= b33Var2.i(f13Var) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    hl3Var2 = hl3Var;
                    i3 |= b33Var2.g(hl3Var2) ? 16384 : 8192;
                }
                i5 = i2 & 64;
                if (i5 != 0) {
                    i3 |= 1572864;
                } else {
                    if ((i & 1572864) == 0) {
                        z2 = z;
                        i3 |= b33Var2.h(z2) ? 1048576 : 524288;
                    }
                    i6 = i2 & 128;
                    if (i6 != 0) {
                        if ((12582912 & i) == 0) {
                            i3 |= b33Var2.i(x13Var) ? 8388608 : 4194304;
                        }
                        if (b33Var2.S(i3 & 1, (i3 & 4727955) != 4727954)) {
                            String str5 = i7 != 0 ? null : str3;
                            hl3 hl3Var4 = i4 != 0 ? null : hl3Var2;
                            boolean z4 = i5 != 0 ? true : z2;
                            x13 x13Var3 = i6 != 0 ? null : x13Var;
                            String strI = un9.i(R.string.look_cancel, b33Var2);
                            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                f22 f22Var = (f22) it.next();
                                String str6 = f22Var.a;
                                boolean z5 = f22Var.b;
                                b33 b33Var3 = b33Var2;
                                arrayList.add(new oo6(str6, z5, f22Var.c, f22Var.f || (!z5 && tt3.o0(str6, strI)), f22Var.d, !f22Var.e, f22Var.g));
                                b33Var2 = b33Var3;
                            }
                            b33Var = b33Var2;
                            n62.j(str, str5, arrayList, f13Var, hl3Var4, z4, false, x13Var3, b33Var, (i3 & 14) | 1572864 | (i3 & 112) | (i3 & 7168) | (57344 & i3) | ((i3 >> 3) & 458752) | (i3 & 29360128), 0);
                            str4 = str5;
                            hl3Var3 = hl3Var4;
                            z3 = z4;
                            x13Var2 = x13Var3;
                        } else {
                            b33Var = b33Var2;
                            b33Var.V();
                            x13Var2 = x13Var;
                            str4 = str3;
                            hl3Var3 = hl3Var2;
                            z3 = z2;
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU != null) {
                            zb7VarU.d = new eh0(str, str4, list, f13Var, hl3Var3, z3, x13Var2, i, i2);
                            return;
                        }
                        return;
                    }
                    i3 |= 12582912;
                    if (b33Var2.S(i3 & 1, (i3 & 4727955) != 4727954)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU != null) {
                    }
                }
                z2 = z;
                i6 = i2 & 128;
                if (i6 != 0) {
                }
                if (b33Var2.S(i3 & 1, (i3 & 4727955) != 4727954)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                }
            }
            hl3Var2 = hl3Var;
            i5 = i2 & 64;
            if (i5 != 0) {
            }
            z2 = z;
            i6 = i2 & 128;
            if (i6 != 0) {
            }
            if (b33Var2.S(i3 & 1, (i3 & 4727955) != 4727954)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        str3 = str2;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        hl3Var2 = hl3Var;
        i5 = i2 & 64;
        if (i5 != 0) {
        }
        z2 = z;
        i6 = i2 & 128;
        if (i6 != 0) {
        }
        if (b33Var2.S(i3 & 1, (i3 & 4727955) != 4727954)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final long c0(rc4 rc4Var, qc7 qc7Var, int i) {
        w57 w57Var = n69.Z;
        d79 d79VarD = rc4Var.d();
        oo5 oo5Var = d79VarD != null ? d79VarD.a.b : null;
        x64 x64VarC = rc4Var.c();
        return (oo5Var == null || x64VarC == null) ? q79.b : oo5Var.h(qc7Var.j(x64VarC.h0(0L)), i, w57Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final f13 f13Var, boolean z, boolean z2, boolean z3, float f, float f2, boolean z4, final ce1 ce1Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        boolean z5;
        int i4;
        boolean z6;
        int i5;
        float f3;
        int i6;
        float f4;
        int i7;
        boolean z7;
        ce1 ce1Var2;
        final boolean z8;
        final boolean z9;
        final float f5;
        final float f6;
        final boolean z10;
        final boolean z11;
        zb7 zb7VarU;
        zq5 zq5Var;
        final zq5 zq5Var2;
        um umVar;
        final im1 im1Var;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-801935195);
        if ((i & 6) == 0) {
            i3 = (b33Var.i(f13Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                z5 = z;
                i3 |= b33Var.h(z5) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    z6 = z2;
                    i3 |= b33Var.h(z6) ? 256 : 128;
                }
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        f3 = f;
                        i3 |= b33Var.d(f3) ? 16384 : 8192;
                    }
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                    } else {
                        if ((196608 & i) == 0) {
                            f4 = f2;
                            i3 |= b33Var.d(f4) ? 131072 : 65536;
                        }
                        i7 = i2 & 64;
                        if (i7 == 0) {
                            if ((1572864 & i) == 0) {
                                z7 = z4;
                                i3 |= b33Var.h(z7) ? 1048576 : 524288;
                            }
                            if ((12582912 & i) != 0) {
                                ce1Var2 = ce1Var;
                                i3 |= b33Var.i(ce1Var2) ? 8388608 : 4194304;
                            } else {
                                ce1Var2 = ce1Var;
                            }
                            if (b33Var.S(i3 & 1, (4792467 & i3) == 4792466)) {
                                b33Var.V();
                                z8 = z5;
                                z9 = z6;
                                f5 = f3;
                                f6 = f4;
                                z10 = z7;
                                z11 = z3;
                            } else {
                                final boolean z12 = i8 != 0 ? true : z5;
                                final boolean z13 = i4 != 0 ? false : z6;
                                boolean z14 = (i2 & 8) != 0 ? false : z3;
                                final float f7 = i5 != 0 ? 0.0f : f3;
                                final float f8 = i6 != 0 ? 0.0f : f4;
                                final boolean z15 = i7 != 0 ? false : z7;
                                final boolean z16 = ((k76) b33Var.k(i89.a)).n;
                                boolean z17 = ((ez4) b33Var.k(i89.c)).b;
                                Object objP = b33Var.P();
                                Object obj = kf1.a;
                                if (objP == obj) {
                                    objP = mj7.s0(b33Var);
                                    b33Var.k0(objP);
                                }
                                im1 im1Var2 = (im1) objP;
                                Object objP2 = b33Var.P();
                                if (objP2 == obj) {
                                    objP2 = rr5.a(0.0f);
                                    b33Var.k0(objP2);
                                }
                                um umVar2 = (um) objP2;
                                Object objP3 = b33Var.P();
                                if (objP3 == obj) {
                                    objP3 = rr5.a(0.0f);
                                    b33Var.k0(objP3);
                                }
                                final um umVar3 = (um) objP3;
                                Object objP4 = b33Var.P();
                                if (objP4 == obj) {
                                    objP4 = rr5.a(0.0f);
                                    b33Var.k0(objP4);
                                }
                                final um umVar4 = (um) objP4;
                                Object objP5 = b33Var.P();
                                if (objP5 == obj) {
                                    objP5 = n62.N(Boolean.FALSE);
                                    b33Var.k0(objP5);
                                }
                                zq5 zq5Var3 = (zq5) objP5;
                                zq5 zq5VarT = n62.T(f13Var, b33Var);
                                Object objP6 = b33Var.P();
                                if (objP6 == obj) {
                                    objP6 = fo0.i(0, b33Var);
                                }
                                final b86 b86Var = (b86) objP6;
                                i38.a.a(6, b33Var);
                                Object objP7 = b33Var.P();
                                if (objP7 == obj) {
                                    objP7 = new wz3(umVar2, umVar3, b86Var, (byte) 29);
                                    b33Var.k0(objP7);
                                }
                                f13 f13Var2 = (f13) objP7;
                                Object objP8 = b33Var.P();
                                if (objP8 == obj) {
                                    objP8 = new m60(f13Var2, (byte) 14);
                                    b33Var.k0(objP8);
                                }
                                dj9 dj9Var = dj9.a;
                                mj7.R(dj9Var, (h13) objP8, b33Var);
                                boolean zI = b33Var.i(umVar4) | b33Var.i(umVar2) | b33Var.h(z17);
                                Object objP9 = b33Var.P();
                                if (zI || objP9 == obj) {
                                    objP9 = new tu3(umVar2, z17, umVar4, null, (byte) 4);
                                    b33Var.k0(objP9);
                                }
                                mj7.W(b33Var, (v13) objP9, dj9Var);
                                boolean zI2 = b33Var.i(im1Var2) | b33Var.i(umVar4) | b33Var.i(umVar2) | b33Var.g(zq5VarT);
                                Object objP10 = b33Var.P();
                                if (zI2 || objP10 == obj) {
                                    zq5Var = zq5Var3;
                                    zq5Var2 = zq5VarT;
                                    umVar = umVar2;
                                    objP10 = new su3(im1Var2, zq5Var, umVar, umVar4, zq5Var2, (byte) 2);
                                    im1Var = im1Var2;
                                    b33Var.k0(objP10);
                                } else {
                                    zq5Var2 = zq5VarT;
                                    im1Var = im1Var2;
                                    umVar = umVar2;
                                    zq5Var = zq5Var3;
                                }
                                final zq5 zq5Var4 = zq5Var;
                                final um umVar5 = umVar;
                                final ce1 ce1Var3 = ce1Var2;
                                bi1.a((f13) objP10, new h22(false, false, false, false, 4071), rw.Y(160343470, new v13() { // from class: a46
                                    @Override // defpackage.v13
                                    public final Object l(Object obj2, Object obj3) {
                                        zq5 zq5Var5;
                                        final im1 im1Var3;
                                        lf1 lf1Var2 = (lf1) obj2;
                                        int iIntValue = ((Integer) obj3).intValue();
                                        b33 b33Var2 = (b33) lf1Var2;
                                        if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            cw3.b(0, b33Var2);
                                            im1 im1Var4 = im1Var;
                                            boolean zI3 = b33Var2.i(im1Var4);
                                            final um umVar6 = umVar4;
                                            boolean zI4 = zI3 | b33Var2.i(umVar6);
                                            final um umVar7 = umVar5;
                                            boolean zI5 = zI4 | b33Var2.i(umVar7);
                                            zq5 zq5Var6 = zq5Var2;
                                            boolean zG = zI5 | b33Var2.g(zq5Var6);
                                            Object objP11 = b33Var2.P();
                                            final zq5 zq5Var7 = zq5Var4;
                                            if (zG || objP11 == kf1.a) {
                                                zq5Var5 = zq5Var6;
                                                su3 su3Var = new su3(im1Var4, zq5Var7, umVar7, umVar6, zq5Var5, (byte) 3);
                                                umVar7 = umVar7;
                                                umVar6 = umVar6;
                                                im1Var3 = im1Var4;
                                                b33Var2.k0(su3Var);
                                                objP11 = su3Var;
                                            } else {
                                                zq5Var5 = zq5Var6;
                                                im1Var3 = im1Var4;
                                            }
                                            sd0.a(false, (f13) objP11, b33Var2, 0, 1);
                                            ll5 ll5VarP = e32.P(b33Var2, l68.c);
                                            final float f9 = f7;
                                            final float f10 = f8;
                                            final um umVar8 = umVar3;
                                            final ce1 ce1Var4 = ce1Var3;
                                            final b86 b86Var2 = b86Var;
                                            final boolean z18 = z13;
                                            final boolean z19 = z16;
                                            final boolean z20 = z15;
                                            final boolean z21 = z12;
                                            final zq5 zq5Var8 = zq5Var5;
                                            st3.c(ll5VarP, null, rw.Y(765273496, new x13() { // from class: c46
                                                /* JADX WARN: Multi-variable type inference failed */
                                                /* JADX WARN: Type inference failed for: r13v10, types: [boolean, int] */
                                                /* JADX WARN: Type inference failed for: r13v18 */
                                                /* JADX WARN: Type inference failed for: r13v9 */
                                                @Override // defpackage.x13
                                                public final Object d(Object obj4, Object obj5, Object obj6) {
                                                    um umVar9;
                                                    zq5 zq5Var9;
                                                    um umVar10;
                                                    zq5 zq5Var10;
                                                    im1 im1Var5;
                                                    um umVar11;
                                                    b86 b86Var3;
                                                    im1 im1Var6;
                                                    zq5 zq5Var11;
                                                    um umVar12;
                                                    um umVar13;
                                                    zq5 zq5Var12;
                                                    boolean z22;
                                                    ll5 ll5VarM;
                                                    ?? r13;
                                                    ll5 ll5VarN;
                                                    xu9 xu9Var;
                                                    ll5 ll5VarO;
                                                    boolean z23;
                                                    xu9 xu9Var2 = bi1.o;
                                                    qe0 qe0Var = (qe0) obj4;
                                                    lf1 lf1Var3 = (lf1) obj5;
                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                    qe0Var.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((b33) lf1Var3).g(qe0Var) ? 4 : 2;
                                                    }
                                                    b33 b33Var3 = (b33) lf1Var3;
                                                    if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        WeakHashMap weakHashMap = f0a.v;
                                                        float fD = sd0.y(lp8.c(b33Var3).f, b33Var3).d();
                                                        float fC = z18 ? (((qe0Var.c() - fD) + 0.0f) - 8.0f) + 0.0f : (((((qe0Var.c() - fD) + 0.0f) - sd0.y(lp8.c(b33Var3).e, b33Var3).a()) + 0.0f) * 0.92f) + 0.0f;
                                                        um umVar14 = umVar6;
                                                        boolean zI6 = b33Var3.i(umVar14);
                                                        Object objP12 = b33Var3.P();
                                                        Object obj7 = kf1.a;
                                                        if (zI6 || objP12 == obj7) {
                                                            objP12 = new l60(umVar14, (byte) 8);
                                                            b33Var3.k0(objP12);
                                                        }
                                                        f13 f13Var3 = (f13) objP12;
                                                        boolean z24 = z19;
                                                        float f11 = (z24 ? 0.48f : 0.3f) * 0.85f;
                                                        im1 im1Var7 = im1Var3;
                                                        boolean zI7 = b33Var3.i(im1Var7) | b33Var3.i(umVar14);
                                                        um umVar15 = umVar7;
                                                        boolean zI8 = zI7 | b33Var3.i(umVar15);
                                                        zq5 zq5Var13 = zq5Var8;
                                                        boolean zG2 = zI8 | b33Var3.g(zq5Var13);
                                                        Object objP13 = b33Var3.P();
                                                        zq5 zq5Var14 = zq5Var7;
                                                        if (zG2 || objP13 == obj7) {
                                                            su3 su3Var2 = new su3(im1Var7, zq5Var14, umVar15, umVar14, zq5Var13, (byte) 4);
                                                            umVar9 = umVar14;
                                                            zq5Var9 = zq5Var13;
                                                            umVar10 = umVar15;
                                                            zq5Var10 = zq5Var14;
                                                            im1Var5 = im1Var7;
                                                            b33Var3.k0(su3Var2);
                                                            objP13 = su3Var2;
                                                        } else {
                                                            umVar9 = umVar14;
                                                            zq5Var9 = zq5Var13;
                                                            zq5Var10 = zq5Var14;
                                                            umVar10 = umVar15;
                                                            im1Var5 = im1Var7;
                                                        }
                                                        cw3.a(f13Var3, f11, false, (f13) objP13, b33Var3, 0, 4);
                                                        fk7 fk7VarC = hk7.c(38.0f, 38.0f, 0.0f, 0.0f);
                                                        Object objP14 = b33Var3.P();
                                                        um umVar16 = umVar8;
                                                        b86 b86Var4 = b86Var2;
                                                        if (objP14 == obj7) {
                                                            f46 f46Var = new f46(umVar16, im1Var5, zq5Var10, b86Var4, umVar10, umVar9, zq5Var9);
                                                            umVar11 = umVar16;
                                                            im1Var6 = im1Var5;
                                                            zq5Var11 = zq5Var10;
                                                            umVar12 = umVar10;
                                                            umVar13 = umVar9;
                                                            zq5Var12 = zq5Var9;
                                                            b33Var3.k0(f46Var);
                                                            objP14 = f46Var;
                                                            b86Var3 = b86Var4;
                                                        } else {
                                                            umVar11 = umVar16;
                                                            b86Var3 = b86Var4;
                                                            im1Var6 = im1Var5;
                                                            zq5Var11 = zq5Var10;
                                                            umVar12 = umVar10;
                                                            umVar13 = umVar9;
                                                            zq5Var12 = zq5Var9;
                                                        }
                                                        f46 f46Var2 = (f46) objP14;
                                                        boolean zI9 = b33Var3.i(im1Var6) | b33Var3.i(umVar11);
                                                        Object objP15 = b33Var3.P();
                                                        if (zI9 || objP15 == obj7) {
                                                            z22 = z24;
                                                            objP15 = new do1(im1Var6, zq5Var11, umVar11, (byte) 1);
                                                            b33Var3.k0(objP15);
                                                        } else {
                                                            z22 = z24;
                                                        }
                                                        gv1 gv1VarB = b92.b((h13) objP15, b33Var3);
                                                        nb0 nb0Var = t.q0;
                                                        il5 il5Var = il5.b;
                                                        zq5 zq5Var15 = zq5Var11;
                                                        ll5 ll5VarJ = l68.j(l68.f(l68.q(qe0Var.a(il5Var, nb0Var), 0.0f, 640.0f, 1), 1.0f), 0.0f, fC, 1);
                                                        Object objP16 = b33Var3.P();
                                                        if (objP16 == obj7) {
                                                            objP16 = new yn1(b86Var3, (byte) 3);
                                                            b33Var3.k0(objP16);
                                                        }
                                                        ll5 ll5VarF0 = tt3.F0(ll5VarJ, (h13) objP16);
                                                        boolean zI10 = b33Var3.i(umVar12) | b33Var3.i(umVar11);
                                                        Object objP17 = b33Var3.P();
                                                        if (zI10 || objP17 == obj7) {
                                                            objP17 = new ho1(umVar12, umVar11, (byte) 4);
                                                            b33Var3.k0(objP17);
                                                        }
                                                        ll5 ll5VarM2 = t32.M(yd5.C(ll5VarF0, (h13) objP17), 24.0f, fk7VarC, false, p81.c(-72057594037927936L, 0.25f), p81.c(-72057594037927936L, 0.3f));
                                                        rb2 rb2Var = w43.a;
                                                        ll5VarM2.getClass();
                                                        k76 k76Var = (k76) b33Var3.k(i89.a);
                                                        k76Var.getClass();
                                                        um umVar17 = umVar12;
                                                        zq5 zq5Var16 = zq5Var12;
                                                        long j = k76Var.r;
                                                        um umVar18 = umVar13;
                                                        im1 im1Var8 = im1Var6;
                                                        long jZ = k76Var.s;
                                                        if (j != 16) {
                                                            jZ = k75.Z(jZ, j, 0.06f);
                                                        }
                                                        long jC = p81.c(-4294967296L, k76Var.n ? 0.1f : 0.7f);
                                                        boolean zG3 = b33Var3.g(fk7VarC) | b33Var3.f(jZ) | b33Var3.f(jC);
                                                        Object objP18 = b33Var3.P();
                                                        if (zG3 || objP18 == obj7) {
                                                            objP18 = new s43(fk7VarC, jZ, false, jC, (byte) 0);
                                                            b33Var3.k0(objP18);
                                                        }
                                                        ll5 ll5VarB = rr5.B(cw3.h(y06.L(ll5VarM2, (h13) objP18), fk7VarC, b33Var3, 0), fk7VarC);
                                                        byte b = 14;
                                                        boolean z25 = z20;
                                                        if (z25) {
                                                            ll5VarM = y06.M(il5Var, new y5(z22 ? 6695704708515889152L : 5565389497983565824L, b));
                                                        } else {
                                                            ll5VarM = il5Var;
                                                        }
                                                        ll5 ll5VarC = ll5VarB.c(ll5VarM);
                                                        boolean zI11 = b33Var3.i(umVar11) | b33Var3.i(im1Var8) | b33Var3.i(umVar18) | b33Var3.i(umVar17) | b33Var3.g(zq5Var16);
                                                        Object objP19 = b33Var3.P();
                                                        if (zI11 || objP19 == obj7) {
                                                            d46 d46Var = new d46(b86Var3, umVar11, im1Var8, zq5Var15, umVar17, umVar18, zq5Var16, null);
                                                            b33Var3.k0(d46Var);
                                                            objP19 = d46Var;
                                                        }
                                                        ll5 ll5VarI0 = l80.i0(b92.a(ll5VarC, gv1VarB, false, null, (x13) objP19, 188), f46Var2, null);
                                                        vs vsVar = rw.e;
                                                        lb0 lb0Var = t.v0;
                                                        ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var3, 0);
                                                        int iHashCode = Long.hashCode(b33Var3.U);
                                                        sb6 sb6VarM = b33Var3.m();
                                                        ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarI0);
                                                        ff1.l.getClass();
                                                        b33Var3.e0();
                                                        boolean z26 = b33Var3.T;
                                                        do3 do3Var = p74.W0;
                                                        if (z26) {
                                                            b33Var3.l(do3Var);
                                                        } else {
                                                            b33Var3.n0();
                                                        }
                                                        ne1 ne1Var = t.O0;
                                                        nl8.B(b33Var3, ne1Var, ka1VarA);
                                                        ne1 ne1Var2 = t.N0;
                                                        nl8.B(b33Var3, ne1Var2, sb6VarM);
                                                        Integer numValueOf = Integer.valueOf(iHashCode);
                                                        ne1 ne1Var3 = t.P0;
                                                        nl8.B(b33Var3, ne1Var3, numValueOf);
                                                        nl8.y(b33Var3);
                                                        ne1 ne1Var4 = t.M0;
                                                        nl8.B(b33Var3, ne1Var4, ll5VarB2);
                                                        ma1 ma1Var = ma1.b;
                                                        if (z25) {
                                                            r13 = 0;
                                                            b33Var3.b0(130714688);
                                                            b33Var3.q(false);
                                                        } else {
                                                            b33Var3.b0(130446569);
                                                            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 6.0f, 0.0f, 9.0f, 5);
                                                            b85 b85VarC = de0.c(t.n0, false);
                                                            int iHashCode2 = Long.hashCode(b33Var3.U);
                                                            sb6 sb6VarM2 = b33Var3.m();
                                                            ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarJ0);
                                                            b33Var3.e0();
                                                            if (b33Var3.T) {
                                                                b33Var3.l(do3Var);
                                                            } else {
                                                                b33Var3.n0();
                                                            }
                                                            nl8.B(b33Var3, ne1Var, b85VarC);
                                                            nl8.B(b33Var3, ne1Var2, sb6VarM2);
                                                            fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                                                            nl8.B(b33Var3, ne1Var4, ll5VarB3);
                                                            r13 = 0;
                                                            de0.a(n62.R(z22 ? 6695704708515889152L : 5565389497983565824L, rr5.B(l68.n(il5Var, 36.0f, 5.0f), hk7.a(50))), b33Var3, 0);
                                                            b33Var3.q(true);
                                                            b33Var3.q(false);
                                                        }
                                                        float f12 = f9;
                                                        if (d72.a(f12, 0.0f) > 0) {
                                                            fo0.C(f12, -827066207, b33Var3, b33Var3, il5Var);
                                                        } else {
                                                            b33Var3.b0(130781152);
                                                        }
                                                        b33Var3.q(r13);
                                                        ll5 ll5VarA = ma1Var.a(l68.f(il5Var, 1.0f), 1.0f, r13);
                                                        if (z21) {
                                                            b33Var3.b0(-827058841);
                                                            ll5VarN = st3.N(il5Var, st3.E(b33Var3), r13, 14);
                                                            b33Var3.q(r13);
                                                        } else {
                                                            b33Var3.b0(-827057494);
                                                            b33Var3.q(r13);
                                                            ll5VarN = il5Var;
                                                        }
                                                        ll5 ll5VarC2 = ll5VarA.c(ll5VarN);
                                                        float f13 = f10;
                                                        if (d72.a(f13, 0.0f) > 0) {
                                                            ll5VarO = il5Var;
                                                            xu9Var = xu9Var2;
                                                        } else {
                                                            xu9Var = xu9Var2;
                                                            ll5VarO = bi1.O(il5Var, xu9Var);
                                                        }
                                                        ll5 ll5VarC3 = ll5VarC2.c(ll5VarO);
                                                        ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var3, r13);
                                                        xu9 xu9Var3 = xu9Var;
                                                        int iHashCode3 = Long.hashCode(b33Var3.U);
                                                        sb6 sb6VarM3 = b33Var3.m();
                                                        ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarC3);
                                                        b33Var3.e0();
                                                        if (b33Var3.T) {
                                                            b33Var3.l(do3Var);
                                                        } else {
                                                            b33Var3.n0();
                                                        }
                                                        nl8.B(b33Var3, ne1Var, ka1VarA2);
                                                        nl8.B(b33Var3, ne1Var2, sb6VarM3);
                                                        fo0.t(iHashCode3, b33Var3, ne1Var3, b33Var3);
                                                        nl8.B(b33Var3, ne1Var4, ll5VarB4);
                                                        ce1Var4.d(ma1Var, b33Var3, 6);
                                                        b33Var3.q(true);
                                                        if (d72.a(f13, 0.0f) > 0) {
                                                            b33Var3.b0(-827051652);
                                                            d6.j(b33Var3, l68.h(bi1.O(il5Var, xu9Var3), f13));
                                                            z23 = false;
                                                        } else {
                                                            z23 = false;
                                                            b33Var3.b0(131258304);
                                                        }
                                                        b33Var3.q(z23);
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
                                }, b33Var), b33Var, 432);
                                z11 = z14;
                                f5 = f7;
                                f6 = f8;
                                z9 = z13;
                                z10 = z15;
                                z8 = z12;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                zb7VarU.d = new v13() { // from class: b46
                                    @Override // defpackage.v13
                                    public final Object l(Object obj2, Object obj3) {
                                        ((Integer) obj3).getClass();
                                        w02.d(f13Var, z8, z9, z11, f5, f6, z10, ce1Var, (lf1) obj2, o42.t0(i | 1), i2);
                                        return dj9.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i3 |= 1572864;
                        z7 = z4;
                        if ((12582912 & i) != 0) {
                        }
                        if (b33Var.S(i3 & 1, (4792467 & i3) == 4792466)) {
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU == null) {
                        }
                    }
                    f4 = f2;
                    i7 = i2 & 64;
                    if (i7 == 0) {
                    }
                    z7 = z4;
                    if ((12582912 & i) != 0) {
                    }
                    if (b33Var.S(i3 & 1, (4792467 & i3) == 4792466)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                f3 = f;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                f4 = f2;
                i7 = i2 & 64;
                if (i7 == 0) {
                }
                z7 = z4;
                if ((12582912 & i) != 0) {
                }
                if (b33Var.S(i3 & 1, (4792467 & i3) == 4792466)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            z6 = z2;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            f3 = f;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            f4 = f2;
            i7 = i2 & 64;
            if (i7 == 0) {
            }
            z7 = z4;
            if ((12582912 & i) != 0) {
            }
            if (b33Var.S(i3 & 1, (4792467 & i3) == 4792466)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        z5 = z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z6 = z2;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        f3 = f;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        f4 = f2;
        i7 = i2 & 64;
        if (i7 == 0) {
        }
        z7 = z4;
        if ((12582912 & i) != 0) {
        }
        if (b33Var.S(i3 & 1, (4792467 & i3) == 4792466)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final long d0(rc4 rc4Var, qc7 qc7Var, qc7 qc7Var2, int i) {
        long jC0 = c0(rc4Var, qc7Var, i);
        if (q79.c(jC0)) {
            return q79.b;
        }
        long jC02 = c0(rc4Var, qc7Var2, i);
        if (q79.c(jC02)) {
            return q79.b;
        }
        int i2 = (int) (jC0 >> 32);
        int i3 = (int) (jC02 & 4294967295L);
        return or8.a(Math.min(i2, i2), Math.max(i3, i3));
    }

    public static final void e(im1 im1Var, zq5 zq5Var, um umVar, um umVar2, zq5 zq5Var2) {
        if (((Boolean) zq5Var.getValue()).booleanValue()) {
            return;
        }
        zq5Var.setValue(Boolean.TRUE);
        rr5.Y(im1Var, null, null, new vu3(umVar, umVar2, zq5Var2, null, (byte) 2), 3);
    }

    public static final hl3 e0() {
        hl3 hl3Var = j0;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.RepeatOne", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(7.0f, 7.0f);
        w86Var.g(10.0f);
        w86Var.n(1.79f);
        w86Var.e(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        w86Var.i(2.79f, -2.79f);
        w86Var.e(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        w86Var.i(-2.79f, -2.79f);
        w86Var.e(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
        w86Var.h(17.0f, 5.0f);
        w86Var.h(6.0f, 5.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(4.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.h(7.0f, 7.0f);
        w86Var.c();
        w86Var.j(17.0f, 17.0f);
        w86Var.h(7.0f, 17.0f);
        w86Var.n(-1.79f);
        w86Var.e(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        w86Var.i(-2.79f, 2.79f);
        w86Var.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        w86Var.i(2.79f, 2.79f);
        w86Var.e(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
        w86Var.h(7.0f, 19.0f);
        w86Var.g(11.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(-4.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(3.0f);
        w86Var.c();
        w86Var.j(13.0f, 14.25f);
        w86Var.h(13.0f, 9.81f);
        w86Var.e(0.0f, -0.45f, -0.36f, -0.81f, -0.81f, -0.81f);
        w86Var.e(-0.13f, 0.0f, -0.25f, 0.03f, -0.36f, 0.09f);
        w86Var.i(-1.49f, 0.74f);
        w86Var.e(-0.21f, 0.1f, -0.34f, 0.32f, -0.34f, 0.55f);
        w86Var.e(0.0f, 0.34f, 0.28f, 0.62f, 0.62f, 0.62f);
        w86Var.g(0.88f);
        w86Var.n(3.25f);
        w86Var.e(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        w86Var.l(0.75f, -0.34f, 0.75f, -0.75f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        j0 = hl3VarD;
        return hl3VarD;
    }

    public static final void f(b86 b86Var, um umVar, im1 im1Var, zq5 zq5Var, um umVar2, um umVar3, zq5 zq5Var2, float f) {
        int iH = b86Var.h();
        if (iH < 1) {
            iH = 1;
        }
        if (((Number) umVar.e()).floatValue() > iH * 0.25f || (f > 1400.0f && ((Number) umVar.e()).floatValue() > 0.0f)) {
            e(im1Var, zq5Var, umVar2, umVar3, zq5Var2);
        } else {
            rr5.Y(im1Var, null, null, new o60(umVar, null, (byte) 28), 3);
        }
    }

    public static int[] f0(int i, int[] iArr) {
        return iArr.length >= i ? iArr : new int[(i / 4) + i];
    }

    public static v02 g() {
        return new v02(1.0f, 1.0f);
    }

    public static float[] g0(int i, float[] fArr) {
        return fArr.length >= i ? fArr : new float[(i / 4) + i];
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0344  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(wp7 wp7Var, final xb8 xb8Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        int i3;
        zq5 zq5Var;
        Object obj;
        boolean z;
        zq5 zq5Var2;
        boolean z2;
        Context context;
        zq5 zq5Var3;
        final Locale locale;
        Object obj2;
        int i4;
        boolean z3;
        zq5 zq5Var4;
        boolean zI;
        Object cjVar;
        zq5 zq5Var5;
        zq5 zq5Var6;
        final un8 un8Var;
        boolean zG;
        Object objP;
        lx2 lx2Var;
        String str;
        String string;
        final zq5 zq5Var7;
        final String str2;
        lx2 lx2Var2;
        Integer numValueOf;
        int i5;
        lx2 lx2Var3;
        Integer num;
        lx2 lx2Var4;
        xb8 xb8Var2 = xb8Var;
        wp7Var.getClass();
        String str3 = xb8Var2.a;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1158735093);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(wp7Var) : b33Var2.i(wp7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var2.g(xb8Var2) : b33Var2.i(xb8Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.i(f13Var) ? 256 : 128;
        }
        boolean z4 = true;
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            bq bqVar = wp7Var.a;
            Context context2 = (Context) b33Var2.k(ch.b);
            boolean zG2 = b33Var2.g(context2);
            Object objP2 = b33Var2.P();
            Object obj3 = kf1.a;
            if (zG2 || objP2 == obj3) {
                objP2 = context2.getResources().getConfiguration().getLocales().get(0);
                b33Var2.k0(objP2);
            }
            Locale locale2 = (Locale) objP2;
            Object objP3 = b33Var2.P();
            Double d = null;
            if (objP3 == obj3) {
                objP3 = n62.N(null);
                b33Var2.k0(objP3);
            }
            final zq5 zq5Var8 = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == obj3) {
                objP4 = n62.N(null);
                b33Var2.k0(objP4);
            }
            zq5 zq5Var9 = (zq5) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == obj3) {
                objP5 = n62.N(null);
                b33Var2.k0(objP5);
            }
            final zq5 zq5Var10 = (zq5) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == obj3) {
                objP6 = n62.N(null);
                b33Var2.k0(objP6);
            }
            zq5 zq5Var11 = (zq5) objP6;
            Object objP7 = b33Var2.P();
            if (objP7 == obj3) {
                objP7 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP7);
            }
            zq5 zq5Var12 = (zq5) objP7;
            boolean z5 = str3 != null && zp8.N(str3, "local:", false);
            Object objP8 = b33Var2.P();
            if (objP8 == obj3) {
                objP8 = n62.N(null);
                b33Var2.k0(objP8);
            }
            zq5 zq5Var13 = (zq5) objP8;
            Object objP9 = b33Var2.P();
            if (objP9 == obj3) {
                objP9 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP9);
            }
            zq5 zq5Var14 = (zq5) objP9;
            Object objP10 = b33Var2.P();
            if (objP10 == obj3) {
                objP10 = n62.N(null);
                b33Var2.k0(objP10);
            }
            zq5 zq5Var15 = (zq5) objP10;
            if (z5) {
                b33Var2.b0(1225933038);
                int i6 = i2;
                boolean zI2 = ((i2 & 112) == 32 || ((i6 & 64) != 0 && b33Var2.i(xb8Var2))) | b33Var2.i(bqVar) | b33Var2.i(context2);
                Object objP11 = b33Var2.P();
                if (zI2 || objP11 == obj3) {
                    obj = obj3;
                    i3 = i6;
                    zq5Var3 = zq5Var9;
                    locale = locale2;
                    z = z5;
                    z2 = false;
                    objP11 = new un(xb8Var2, bqVar, zq5Var3, zq5Var15, context2, zq5Var13, zq5Var14, null, (byte) 8);
                    zq5Var2 = zq5Var15;
                    context = context2;
                    zq5Var13 = zq5Var13;
                    zq5Var = zq5Var14;
                    b33Var2.k0(objP11);
                } else {
                    obj = obj3;
                    z = z5;
                    zq5Var2 = zq5Var15;
                    i3 = i6;
                    z2 = false;
                    context = context2;
                    zq5Var3 = zq5Var9;
                    zq5Var = zq5Var14;
                    locale = locale2;
                }
                mj7.W(b33Var2, (v13) objP11, str3);
                b33Var2.q(z2);
            } else {
                i3 = i2;
                zq5Var = zq5Var14;
                obj = obj3;
                z = z5;
                zq5Var2 = zq5Var15;
                z2 = false;
                context = context2;
                zq5Var3 = zq5Var9;
                locale = locale2;
                b33Var2.b0(1226485613);
                b33Var2.q(false);
            }
            int i7 = i3 & 112;
            boolean zH = b33Var2.h(z) | b33Var2.i(bqVar) | ((i7 == 32 || ((i3 & 64) != 0 && b33Var2.i(xb8Var2))) ? true : z2);
            Object objP12 = b33Var2.P();
            if (zH) {
                zq5 zq5Var16 = zq5Var3;
                obj2 = obj;
                boolean z6 = z;
                i4 = i7;
                Object oc3Var = new oc3(z6, bqVar, xb8Var2, zq5Var8, zq5Var16, zq5Var10, null);
                z3 = z6;
                xb8Var2 = xb8Var2;
                zq5Var4 = zq5Var16;
                b33Var2.k0(oc3Var);
                objP12 = oc3Var;
                mj7.W(b33Var2, (v13) objP12, str3);
                if (i4 != 32 && ((i3 & 64) == 0 || !b33Var2.i(xb8Var2))) {
                    z4 = false;
                }
                zI = z4 | b33Var2.i(bqVar);
                Object objP13 = b33Var2.P();
                if (zI || objP13 == obj2) {
                    zq5Var5 = zq5Var11;
                    zq5Var6 = zq5Var12;
                    cjVar = new cj((Object) xb8Var2, (Object) bqVar, (Object) zq5Var5, (Object) zq5Var6, (ek1) null, (byte) 15);
                    b33Var2.k0(cjVar);
                } else {
                    cjVar = objP13;
                    zq5Var5 = zq5Var11;
                    zq5Var6 = zq5Var12;
                }
                mj7.W(b33Var2, (v13) cjVar, str3);
                un8Var = (un8) yf6.m.get(str3);
                final String strI = un9.i(R.string.menus_d_unknown, b33Var2);
                final String strI2 = un9.i(R.string.menus_d_loading, b33Var2);
                zG = b33Var2.g(locale);
                final zq5 zq5Var17 = zq5Var5;
                objP = b33Var2.P();
                if (!zG || objP == obj2) {
                    objP = NumberFormat.getIntegerInstance(locale);
                    b33Var2.k0(objP);
                }
                final NumberFormat numberFormat = (NumberFormat) objP;
                lx2Var = (lx2) zq5Var8.getValue();
                if (lx2Var != null || (str = lx2Var.c) == null) {
                    str = un8Var == null ? un8Var.b : null;
                }
                if (str != null || (string = rp8.D0(rp8.w0(str, ';')).toString()) == null || string.length() <= 0) {
                    string = null;
                }
                if (str == null) {
                    zq5Var7 = zq5Var6;
                    String strE0 = rp8.E0(rp8.u0(str, "codecs=", ""), '\"', ' ');
                    if (strE0 != null && strE0.length() > 0) {
                        str2 = strE0;
                    }
                    lx2Var2 = (lx2) zq5Var8.getValue();
                    if (lx2Var2 != null) {
                        i5 = lx2Var2.d;
                    } else if (un8Var != null) {
                        i5 = un8Var.c;
                    } else {
                        numValueOf = null;
                        final Integer num2 = (numValueOf != null || numValueOf.intValue() <= 0) ? null : numValueOf;
                        lx2Var3 = (lx2) zq5Var8.getValue();
                        if (lx2Var3 != null || (num = lx2Var3.e) == null) {
                            num = un8Var == null ? un8Var.d : null;
                        }
                        lx2Var4 = (lx2) zq5Var8.getValue();
                        if (lx2Var4 != null || (d = lx2Var4.g) == null) {
                            if (un8Var != null) {
                                Double d2 = un8Var.g;
                                d = d2;
                            }
                            final pj8 pj8VarV1 = bqVar.e.v1(xd8.f, b33Var2, 0);
                            wp7Var.b.getClass();
                            final zq5 zq5VarN = m52.n(yf6.j, b33Var2);
                            vr9 vr9Var = (vr9) pq9.e.get(str3);
                            final String strI3 = un9.i((xb8Var2.j || vr9Var == vr9.Y) ? R.string.menus_d_video_found : vr9Var == vr9.X ? R.string.menus_d_video_checking : vr9Var == vr9.Z ? R.string.menus_d_video_none : R.string.menus_d_video_unchecked, b33Var2);
                            final boolean z7 = z3;
                            final Double d3 = d;
                            final String str4 = string;
                            final zq5 zq5Var18 = zq5Var2;
                            final Context context3 = context;
                            final zq5 zq5Var19 = zq5Var;
                            final Integer num3 = num;
                            b33Var = b33Var2;
                            final zq5 zq5Var20 = zq5Var4;
                            final zq5 zq5Var21 = zq5Var13;
                            d(f13Var, false, false, true, 49.5f, 40.0f, false, rw.Y(499854975, new x13() { // from class: kh5
                                @Override // defpackage.x13
                                public final Object d(Object obj4, Object obj5, Object obj6) {
                                    lf1 lf1Var2 = (lf1) obj5;
                                    int iIntValue = ((Integer) obj6).intValue();
                                    ((la1) obj4).getClass();
                                    b33 b33Var3 = (b33) lf1Var2;
                                    if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        il5 il5Var = il5.b;
                                        ll5 ll5VarH = bi1.h(rr5.h0(l68.f(il5Var, 1.0f), 16.0f, 0.0f, 2), ((k76) b33Var3.k(i89.a)).a, oz.z);
                                        ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                                        int iHashCode = Long.hashCode(b33Var3.U);
                                        sb6 sb6VarM = b33Var3.m();
                                        ll5 ll5VarB = bi1.B(b33Var3, ll5VarH);
                                        ff1.l.getClass();
                                        b33Var3.e0();
                                        if (b33Var3.T) {
                                            b33Var3.l(p74.W0);
                                        } else {
                                            b33Var3.n0();
                                        }
                                        nl8.B(b33Var3, t.O0, ka1VarA);
                                        nl8.B(b33Var3, t.N0, sb6VarM);
                                        nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                                        nl8.y(b33Var3);
                                        nl8.B(b33Var3, t.M0, ll5VarB);
                                        am7.d(un9.i(R.string.menus_d_general, b33Var3), b33Var3, 0);
                                        xb8 xb8Var3 = xb8Var;
                                        String str5 = strI3;
                                        final String str6 = strI;
                                        final Context context4 = context3;
                                        am7.g(null, rw.Y(676511944, new gh4(xb8Var3, str5, str6, context4, (byte) 24), b33Var3), b33Var3, 48);
                                        am7.d(wl1.k(8.0f, R.string.menus_d_info, b33Var3, b33Var3, il5Var), b33Var3, 0);
                                        boolean z8 = z7;
                                        final String str7 = strI2;
                                        final pj8 pj8Var = pj8VarV1;
                                        final pj8 pj8Var2 = zq5VarN;
                                        final zq5 zq5Var22 = zq5Var20;
                                        final Locale locale3 = locale;
                                        if (z8) {
                                            b33Var3.b0(-137518885);
                                            am7.g(null, rw.Y(683623757, new dn(zq5Var21.getValue(), (Object) str7, (Object) zq5Var19, (Object) str6, context4, pj8Var, (Object) pj8Var2, zq5Var22, (Object) locale3, zq5Var18, (byte) 3), b33Var3), b33Var3, 48);
                                            b33Var3.q(false);
                                        } else {
                                            b33Var3.b0(-135638983);
                                            final un8 un8Var2 = un8Var;
                                            final String str8 = str4;
                                            final String str9 = str2;
                                            final Integer num4 = num2;
                                            final Integer num5 = num3;
                                            final Double d4 = d3;
                                            final zq5 zq5Var23 = zq5Var10;
                                            final zq5 zq5Var24 = zq5Var17;
                                            final NumberFormat numberFormat2 = numberFormat;
                                            final zq5 zq5Var25 = zq5Var8;
                                            am7.g(null, rw.Y(291687588, new v13() { // from class: mh5
                                                /* JADX WARN: Removed duplicated region for block: B:69:0x011c  */
                                                /* JADX WARN: Removed duplicated region for block: B:70:0x0126  */
                                                /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
                                                /* JADX WARN: Removed duplicated region for block: B:74:0x013c  */
                                                /* JADX WARN: Removed duplicated region for block: B:77:0x0178  */
                                                /* JADX WARN: Removed duplicated region for block: B:78:0x0184  */
                                                /* JADX WARN: Removed duplicated region for block: B:81:0x01b9  */
                                                /* JADX WARN: Removed duplicated region for block: B:82:0x01c5  */
                                                /* JADX WARN: Removed duplicated region for block: B:85:0x01f8  */
                                                /* JADX WARN: Removed duplicated region for block: B:86:0x0211  */
                                                /* JADX WARN: Removed duplicated region for block: B:89:0x0272  */
                                                @Override // defpackage.v13
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final Object l(Object obj7, Object obj8) {
                                                    Long l;
                                                    Integer numValueOf2;
                                                    int i8;
                                                    Integer num6;
                                                    String str10;
                                                    Integer num7;
                                                    String str11;
                                                    String str12;
                                                    String str13;
                                                    String str14;
                                                    lf1 lf1Var3 = (lf1) obj7;
                                                    int iIntValue2 = ((Integer) obj8).intValue();
                                                    b33 b33Var4 = (b33) lf1Var3;
                                                    if (b33Var4.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                        hl3 hl3VarS = l80.S("views");
                                                        String strI4 = un9.i(R.string.menus_d_views, b33Var4);
                                                        zq5 zq5Var26 = zq5Var23;
                                                        hg9 hg9Var = (hg9) zq5Var26.getValue();
                                                        if (hg9Var == null || (l = (Long) hg9Var.X) == null) {
                                                            wb8 wb8Var = (wb8) zq5Var24.getValue();
                                                            l = wb8Var != null ? wb8Var.f : null;
                                                        }
                                                        boolean z9 = ((hg9) zq5Var26.getValue()) != null;
                                                        String str15 = str6;
                                                        String str16 = str7;
                                                        NumberFormat numberFormat3 = numberFormat2;
                                                        String str17 = (l == null || (str14 = numberFormat3.format(l.longValue())) == null) ? z9 ? str15 : str16 : str14;
                                                        Context context5 = context4;
                                                        w02.i(str15, context5, hl3VarS, strI4, str17, b33Var4, 0);
                                                        hl3 hl3VarS2 = l80.S("thumb_up");
                                                        String strI5 = un9.i(R.string.menus_d_likes, b33Var4);
                                                        hg9 hg9Var2 = (hg9) zq5Var26.getValue();
                                                        Long l2 = hg9Var2 != null ? (Long) hg9Var2.Y : null;
                                                        w02.i(str15, context5, hl3VarS2, strI5, (l2 == null || (str13 = numberFormat3.format(l2.longValue())) == null) ? ((hg9) zq5Var26.getValue()) != null ? str15 : str16 : str13, b33Var4, 0);
                                                        hl3 hl3VarS3 = l80.S("thumb_down");
                                                        String strI6 = un9.i(R.string.menus_d_dislikes, b33Var4);
                                                        hg9 hg9Var3 = (hg9) zq5Var26.getValue();
                                                        Long l3 = hg9Var3 != null ? (Long) hg9Var3.Z : null;
                                                        w02.i(str15, context5, hl3VarS3, strI6, (l3 == null || (str12 = numberFormat3.format(l3.longValue())) == null) ? ((hg9) zq5Var26.getValue()) != null ? str15 : str16 : str12, b33Var4, 0);
                                                        hl3 hl3VarK = l80.K(null, "key");
                                                        String strI7 = un9.i(R.string.menus_d_itag, b33Var4);
                                                        lx2 lx2Var5 = (lx2) zq5Var25.getValue();
                                                        un8 un8Var3 = un8Var2;
                                                        if (lx2Var5 != null) {
                                                            i8 = lx2Var5.b;
                                                        } else if (un8Var3 != null) {
                                                            i8 = un8Var3.a;
                                                        } else {
                                                            numValueOf2 = null;
                                                            w02.i(str15, context5, hl3VarK, strI7, numValueOf2 == null ? String.valueOf(numValueOf2.intValue()) : null, b33Var4, 0);
                                                            w02.i(str15, context5, l80.U(), un9.i(R.string.menus_d_client, b33Var4), un8Var3 == null ? un8Var3.f : null, b33Var4, 0);
                                                            w02.i(str15, context5, l80.K(null, "info"), un9.i(R.string.menus_d_mime, b33Var4), str8, b33Var4, 0);
                                                            w02.i(str15, context5, l80.K(tq1.o, "radio"), un9.i(R.string.menus_d_codec, b33Var4), str9, b33Var4, 0);
                                                            hl3 hl3VarS4 = l80.S("bitrate");
                                                            String strI8 = un9.i(R.string.menus_d_bitrate, b33Var4);
                                                            num6 = num4;
                                                            if (num6 != null) {
                                                                b33Var4.b0(946952133);
                                                                b33Var4.q(false);
                                                                str10 = null;
                                                            } else {
                                                                b33Var4.b0(946952134);
                                                                String strJ = un9.j(R.string.menus_d_kbps, new Object[]{Integer.valueOf(num6.intValue() / 1000)}, b33Var4);
                                                                b33Var4.q(false);
                                                                str10 = strJ;
                                                            }
                                                            w02.i(str15, context5, hl3VarS4, strI8, str10, b33Var4, 0);
                                                            hl3 hl3VarK2 = l80.K(null, "contrast");
                                                            String strI9 = un9.i(R.string.menus_d_sample_rate, b33Var4);
                                                            num7 = num5;
                                                            if (num7 != null) {
                                                                b33Var4.b0(947109582);
                                                                b33Var4.q(false);
                                                                str11 = null;
                                                            } else {
                                                                b33Var4.b0(947109583);
                                                                String strJ2 = un9.j(R.string.menus_d_hz, new Object[]{Integer.valueOf(num7.intValue())}, b33Var4);
                                                                b33Var4.q(false);
                                                                str11 = strJ2;
                                                            }
                                                            w02.i(str15, context5, hl3VarK2, strI9, str11, b33Var4, 0);
                                                            hl3 hl3VarZ = l80.Z();
                                                            String strI10 = un9.i(R.string.menus_d_loudness, b33Var4);
                                                            Double d5 = d4;
                                                            Locale locale4 = locale3;
                                                            w02.i(str15, context5, hl3VarZ, strI10, d5 == null ? String.format(locale4, "%.2f dB", Arrays.copyOf(new Object[]{Double.valueOf(d5.doubleValue())}, 1)) : null, b33Var4, 0);
                                                            w02.i(str15, context5, l80.Z(), un9.i(R.string.menus_d_level, b33Var4), un9.i(((rz4) pj8Var.getValue()).Y, b33Var4), b33Var4, 0);
                                                            w02.i(str15, context5, l80.S("volume_down"), un9.i(R.string.menus_d_volume, b33Var4), fo0.o(k75.m0(((Number) pj8Var2.getValue()).floatValue() * 100.0f), "%"), b33Var4, 0);
                                                            w02.i(str15, context5, l80.K(null, "copy"), un9.i(R.string.menus_d_size, b33Var4), ((Long) zq5Var22.getValue()) != null ? String.format(locale4, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(r0.longValue() / 1048576.0d)}, 1)) : null, b33Var4, 0);
                                                        }
                                                        numValueOf2 = Integer.valueOf(i8);
                                                        w02.i(str15, context5, hl3VarK, strI7, numValueOf2 == null ? String.valueOf(numValueOf2.intValue()) : null, b33Var4, 0);
                                                        w02.i(str15, context5, l80.U(), un9.i(R.string.menus_d_client, b33Var4), un8Var3 == null ? un8Var3.f : null, b33Var4, 0);
                                                        w02.i(str15, context5, l80.K(null, "info"), un9.i(R.string.menus_d_mime, b33Var4), str8, b33Var4, 0);
                                                        w02.i(str15, context5, l80.K(tq1.o, "radio"), un9.i(R.string.menus_d_codec, b33Var4), str9, b33Var4, 0);
                                                        hl3 hl3VarS42 = l80.S("bitrate");
                                                        String strI82 = un9.i(R.string.menus_d_bitrate, b33Var4);
                                                        num6 = num4;
                                                        if (num6 != null) {
                                                        }
                                                        w02.i(str15, context5, hl3VarS42, strI82, str10, b33Var4, 0);
                                                        hl3 hl3VarK22 = l80.K(null, "contrast");
                                                        String strI92 = un9.i(R.string.menus_d_sample_rate, b33Var4);
                                                        num7 = num5;
                                                        if (num7 != null) {
                                                        }
                                                        w02.i(str15, context5, hl3VarK22, strI92, str11, b33Var4, 0);
                                                        hl3 hl3VarZ2 = l80.Z();
                                                        String strI102 = un9.i(R.string.menus_d_loudness, b33Var4);
                                                        Double d52 = d4;
                                                        Locale locale42 = locale3;
                                                        w02.i(str15, context5, hl3VarZ2, strI102, d52 == null ? String.format(locale42, "%.2f dB", Arrays.copyOf(new Object[]{Double.valueOf(d52.doubleValue())}, 1)) : null, b33Var4, 0);
                                                        w02.i(str15, context5, l80.Z(), un9.i(R.string.menus_d_level, b33Var4), un9.i(((rz4) pj8Var.getValue()).Y, b33Var4), b33Var4, 0);
                                                        w02.i(str15, context5, l80.S("volume_down"), un9.i(R.string.menus_d_volume, b33Var4), fo0.o(k75.m0(((Number) pj8Var2.getValue()).floatValue() * 100.0f), "%"), b33Var4, 0);
                                                        w02.i(str15, context5, l80.K(null, "copy"), un9.i(R.string.menus_d_size, b33Var4), ((Long) zq5Var22.getValue()) != null ? String.format(locale42, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(r0.longValue() / 1048576.0d)}, 1)) : null, b33Var4, 0);
                                                    } else {
                                                        b33Var4.V();
                                                    }
                                                    return dj9.a;
                                                }
                                            }, b33Var3), b33Var3, 48);
                                            am7.d(wl1.k(8.0f, R.string.menus_d_description, b33Var3, b33Var3, il5Var), b33Var3, 0);
                                            am7.g(null, rw.Y(-393084979, new nq((Object) str7, (Object) zq5Var24, (Object) zq5Var7, (Object) str6, (Object) context4, (byte) 8), b33Var3), b33Var3, 48);
                                            b33Var3.q(false);
                                        }
                                        u06.x(il5Var, 3.3f, b33Var3, true);
                                    } else {
                                        b33Var3.V();
                                    }
                                    return dj9.a;
                                }
                            }, b33Var), b33Var, ((i3 >> 6) & 14) | 12807168, 70);
                        } else {
                            d = d2;
                            final pj8 pj8VarV12 = bqVar.e.v1(xd8.f, b33Var2, 0);
                            wp7Var.b.getClass();
                            final zq5 zq5VarN2 = m52.n(yf6.j, b33Var2);
                            vr9 vr9Var2 = (vr9) pq9.e.get(str3);
                            if (xb8Var2.j) {
                                final String strI32 = un9.i((xb8Var2.j || vr9Var2 == vr9.Y) ? R.string.menus_d_video_found : vr9Var2 == vr9.X ? R.string.menus_d_video_checking : vr9Var2 == vr9.Z ? R.string.menus_d_video_none : R.string.menus_d_video_unchecked, b33Var2);
                                final boolean z72 = z3;
                                final Double d32 = d;
                                final String str42 = string;
                                final zq5 zq5Var182 = zq5Var2;
                                final Context context32 = context;
                                final zq5 zq5Var192 = zq5Var;
                                final Integer num32 = num;
                                b33Var = b33Var2;
                                final zq5 zq5Var202 = zq5Var4;
                                final zq5 zq5Var212 = zq5Var13;
                                d(f13Var, false, false, true, 49.5f, 40.0f, false, rw.Y(499854975, new x13() { // from class: kh5
                                    @Override // defpackage.x13
                                    public final Object d(Object obj4, Object obj5, Object obj6) {
                                        lf1 lf1Var2 = (lf1) obj5;
                                        int iIntValue = ((Integer) obj6).intValue();
                                        ((la1) obj4).getClass();
                                        b33 b33Var3 = (b33) lf1Var2;
                                        if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            il5 il5Var = il5.b;
                                            ll5 ll5VarH = bi1.h(rr5.h0(l68.f(il5Var, 1.0f), 16.0f, 0.0f, 2), ((k76) b33Var3.k(i89.a)).a, oz.z);
                                            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                                            int iHashCode = Long.hashCode(b33Var3.U);
                                            sb6 sb6VarM = b33Var3.m();
                                            ll5 ll5VarB = bi1.B(b33Var3, ll5VarH);
                                            ff1.l.getClass();
                                            b33Var3.e0();
                                            if (b33Var3.T) {
                                                b33Var3.l(p74.W0);
                                            } else {
                                                b33Var3.n0();
                                            }
                                            nl8.B(b33Var3, t.O0, ka1VarA);
                                            nl8.B(b33Var3, t.N0, sb6VarM);
                                            nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                                            nl8.y(b33Var3);
                                            nl8.B(b33Var3, t.M0, ll5VarB);
                                            am7.d(un9.i(R.string.menus_d_general, b33Var3), b33Var3, 0);
                                            xb8 xb8Var3 = xb8Var;
                                            String str5 = strI32;
                                            final String str6 = strI;
                                            final Context context4 = context32;
                                            am7.g(null, rw.Y(676511944, new gh4(xb8Var3, str5, str6, context4, (byte) 24), b33Var3), b33Var3, 48);
                                            am7.d(wl1.k(8.0f, R.string.menus_d_info, b33Var3, b33Var3, il5Var), b33Var3, 0);
                                            boolean z8 = z72;
                                            final String str7 = strI2;
                                            final pj8 pj8Var = pj8VarV12;
                                            final pj8 pj8Var2 = zq5VarN2;
                                            final zq5 zq5Var22 = zq5Var202;
                                            final Locale locale3 = locale;
                                            if (z8) {
                                                b33Var3.b0(-137518885);
                                                am7.g(null, rw.Y(683623757, new dn(zq5Var212.getValue(), (Object) str7, (Object) zq5Var192, (Object) str6, context4, pj8Var, (Object) pj8Var2, zq5Var22, (Object) locale3, zq5Var182, (byte) 3), b33Var3), b33Var3, 48);
                                                b33Var3.q(false);
                                            } else {
                                                b33Var3.b0(-135638983);
                                                final un8 un8Var2 = un8Var;
                                                final String str8 = str42;
                                                final String str9 = str2;
                                                final Integer num4 = num2;
                                                final Integer num5 = num32;
                                                final Double d4 = d32;
                                                final zq5 zq5Var23 = zq5Var10;
                                                final zq5 zq5Var24 = zq5Var17;
                                                final NumberFormat numberFormat2 = numberFormat;
                                                final zq5 zq5Var25 = zq5Var8;
                                                am7.g(null, rw.Y(291687588, new v13() { // from class: mh5
                                                    /* JADX WARN: Removed duplicated region for block: B:69:0x011c  */
                                                    /* JADX WARN: Removed duplicated region for block: B:70:0x0126  */
                                                    /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
                                                    /* JADX WARN: Removed duplicated region for block: B:74:0x013c  */
                                                    /* JADX WARN: Removed duplicated region for block: B:77:0x0178  */
                                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0184  */
                                                    /* JADX WARN: Removed duplicated region for block: B:81:0x01b9  */
                                                    /* JADX WARN: Removed duplicated region for block: B:82:0x01c5  */
                                                    /* JADX WARN: Removed duplicated region for block: B:85:0x01f8  */
                                                    /* JADX WARN: Removed duplicated region for block: B:86:0x0211  */
                                                    /* JADX WARN: Removed duplicated region for block: B:89:0x0272  */
                                                    @Override // defpackage.v13
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                    */
                                                    public final Object l(Object obj7, Object obj8) {
                                                        Long l;
                                                        Integer numValueOf2;
                                                        int i8;
                                                        Integer num6;
                                                        String str10;
                                                        Integer num7;
                                                        String str11;
                                                        String str12;
                                                        String str13;
                                                        String str14;
                                                        lf1 lf1Var3 = (lf1) obj7;
                                                        int iIntValue2 = ((Integer) obj8).intValue();
                                                        b33 b33Var4 = (b33) lf1Var3;
                                                        if (b33Var4.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                            hl3 hl3VarS = l80.S("views");
                                                            String strI4 = un9.i(R.string.menus_d_views, b33Var4);
                                                            zq5 zq5Var26 = zq5Var23;
                                                            hg9 hg9Var = (hg9) zq5Var26.getValue();
                                                            if (hg9Var == null || (l = (Long) hg9Var.X) == null) {
                                                                wb8 wb8Var = (wb8) zq5Var24.getValue();
                                                                l = wb8Var != null ? wb8Var.f : null;
                                                            }
                                                            boolean z9 = ((hg9) zq5Var26.getValue()) != null;
                                                            String str15 = str6;
                                                            String str16 = str7;
                                                            NumberFormat numberFormat3 = numberFormat2;
                                                            String str17 = (l == null || (str14 = numberFormat3.format(l.longValue())) == null) ? z9 ? str15 : str16 : str14;
                                                            Context context5 = context4;
                                                            w02.i(str15, context5, hl3VarS, strI4, str17, b33Var4, 0);
                                                            hl3 hl3VarS2 = l80.S("thumb_up");
                                                            String strI5 = un9.i(R.string.menus_d_likes, b33Var4);
                                                            hg9 hg9Var2 = (hg9) zq5Var26.getValue();
                                                            Long l2 = hg9Var2 != null ? (Long) hg9Var2.Y : null;
                                                            w02.i(str15, context5, hl3VarS2, strI5, (l2 == null || (str13 = numberFormat3.format(l2.longValue())) == null) ? ((hg9) zq5Var26.getValue()) != null ? str15 : str16 : str13, b33Var4, 0);
                                                            hl3 hl3VarS3 = l80.S("thumb_down");
                                                            String strI6 = un9.i(R.string.menus_d_dislikes, b33Var4);
                                                            hg9 hg9Var3 = (hg9) zq5Var26.getValue();
                                                            Long l3 = hg9Var3 != null ? (Long) hg9Var3.Z : null;
                                                            w02.i(str15, context5, hl3VarS3, strI6, (l3 == null || (str12 = numberFormat3.format(l3.longValue())) == null) ? ((hg9) zq5Var26.getValue()) != null ? str15 : str16 : str12, b33Var4, 0);
                                                            hl3 hl3VarK = l80.K(null, "key");
                                                            String strI7 = un9.i(R.string.menus_d_itag, b33Var4);
                                                            lx2 lx2Var5 = (lx2) zq5Var25.getValue();
                                                            un8 un8Var3 = un8Var2;
                                                            if (lx2Var5 != null) {
                                                                i8 = lx2Var5.b;
                                                            } else if (un8Var3 != null) {
                                                                i8 = un8Var3.a;
                                                            } else {
                                                                numValueOf2 = null;
                                                                w02.i(str15, context5, hl3VarK, strI7, numValueOf2 == null ? String.valueOf(numValueOf2.intValue()) : null, b33Var4, 0);
                                                                w02.i(str15, context5, l80.U(), un9.i(R.string.menus_d_client, b33Var4), un8Var3 == null ? un8Var3.f : null, b33Var4, 0);
                                                                w02.i(str15, context5, l80.K(null, "info"), un9.i(R.string.menus_d_mime, b33Var4), str8, b33Var4, 0);
                                                                w02.i(str15, context5, l80.K(tq1.o, "radio"), un9.i(R.string.menus_d_codec, b33Var4), str9, b33Var4, 0);
                                                                hl3 hl3VarS42 = l80.S("bitrate");
                                                                String strI82 = un9.i(R.string.menus_d_bitrate, b33Var4);
                                                                num6 = num4;
                                                                if (num6 != null) {
                                                                    b33Var4.b0(946952133);
                                                                    b33Var4.q(false);
                                                                    str10 = null;
                                                                } else {
                                                                    b33Var4.b0(946952134);
                                                                    String strJ = un9.j(R.string.menus_d_kbps, new Object[]{Integer.valueOf(num6.intValue() / 1000)}, b33Var4);
                                                                    b33Var4.q(false);
                                                                    str10 = strJ;
                                                                }
                                                                w02.i(str15, context5, hl3VarS42, strI82, str10, b33Var4, 0);
                                                                hl3 hl3VarK22 = l80.K(null, "contrast");
                                                                String strI92 = un9.i(R.string.menus_d_sample_rate, b33Var4);
                                                                num7 = num5;
                                                                if (num7 != null) {
                                                                    b33Var4.b0(947109582);
                                                                    b33Var4.q(false);
                                                                    str11 = null;
                                                                } else {
                                                                    b33Var4.b0(947109583);
                                                                    String strJ2 = un9.j(R.string.menus_d_hz, new Object[]{Integer.valueOf(num7.intValue())}, b33Var4);
                                                                    b33Var4.q(false);
                                                                    str11 = strJ2;
                                                                }
                                                                w02.i(str15, context5, hl3VarK22, strI92, str11, b33Var4, 0);
                                                                hl3 hl3VarZ2 = l80.Z();
                                                                String strI102 = un9.i(R.string.menus_d_loudness, b33Var4);
                                                                Double d52 = d4;
                                                                Locale locale42 = locale3;
                                                                w02.i(str15, context5, hl3VarZ2, strI102, d52 == null ? String.format(locale42, "%.2f dB", Arrays.copyOf(new Object[]{Double.valueOf(d52.doubleValue())}, 1)) : null, b33Var4, 0);
                                                                w02.i(str15, context5, l80.Z(), un9.i(R.string.menus_d_level, b33Var4), un9.i(((rz4) pj8Var.getValue()).Y, b33Var4), b33Var4, 0);
                                                                w02.i(str15, context5, l80.S("volume_down"), un9.i(R.string.menus_d_volume, b33Var4), fo0.o(k75.m0(((Number) pj8Var2.getValue()).floatValue() * 100.0f), "%"), b33Var4, 0);
                                                                w02.i(str15, context5, l80.K(null, "copy"), un9.i(R.string.menus_d_size, b33Var4), ((Long) zq5Var22.getValue()) != null ? String.format(locale42, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(r0.longValue() / 1048576.0d)}, 1)) : null, b33Var4, 0);
                                                            }
                                                            numValueOf2 = Integer.valueOf(i8);
                                                            w02.i(str15, context5, hl3VarK, strI7, numValueOf2 == null ? String.valueOf(numValueOf2.intValue()) : null, b33Var4, 0);
                                                            w02.i(str15, context5, l80.U(), un9.i(R.string.menus_d_client, b33Var4), un8Var3 == null ? un8Var3.f : null, b33Var4, 0);
                                                            w02.i(str15, context5, l80.K(null, "info"), un9.i(R.string.menus_d_mime, b33Var4), str8, b33Var4, 0);
                                                            w02.i(str15, context5, l80.K(tq1.o, "radio"), un9.i(R.string.menus_d_codec, b33Var4), str9, b33Var4, 0);
                                                            hl3 hl3VarS422 = l80.S("bitrate");
                                                            String strI822 = un9.i(R.string.menus_d_bitrate, b33Var4);
                                                            num6 = num4;
                                                            if (num6 != null) {
                                                            }
                                                            w02.i(str15, context5, hl3VarS422, strI822, str10, b33Var4, 0);
                                                            hl3 hl3VarK222 = l80.K(null, "contrast");
                                                            String strI922 = un9.i(R.string.menus_d_sample_rate, b33Var4);
                                                            num7 = num5;
                                                            if (num7 != null) {
                                                            }
                                                            w02.i(str15, context5, hl3VarK222, strI922, str11, b33Var4, 0);
                                                            hl3 hl3VarZ22 = l80.Z();
                                                            String strI1022 = un9.i(R.string.menus_d_loudness, b33Var4);
                                                            Double d522 = d4;
                                                            Locale locale422 = locale3;
                                                            w02.i(str15, context5, hl3VarZ22, strI1022, d522 == null ? String.format(locale422, "%.2f dB", Arrays.copyOf(new Object[]{Double.valueOf(d522.doubleValue())}, 1)) : null, b33Var4, 0);
                                                            w02.i(str15, context5, l80.Z(), un9.i(R.string.menus_d_level, b33Var4), un9.i(((rz4) pj8Var.getValue()).Y, b33Var4), b33Var4, 0);
                                                            w02.i(str15, context5, l80.S("volume_down"), un9.i(R.string.menus_d_volume, b33Var4), fo0.o(k75.m0(((Number) pj8Var2.getValue()).floatValue() * 100.0f), "%"), b33Var4, 0);
                                                            w02.i(str15, context5, l80.K(null, "copy"), un9.i(R.string.menus_d_size, b33Var4), ((Long) zq5Var22.getValue()) != null ? String.format(locale422, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(r0.longValue() / 1048576.0d)}, 1)) : null, b33Var4, 0);
                                                        } else {
                                                            b33Var4.V();
                                                        }
                                                        return dj9.a;
                                                    }
                                                }, b33Var3), b33Var3, 48);
                                                am7.d(wl1.k(8.0f, R.string.menus_d_description, b33Var3, b33Var3, il5Var), b33Var3, 0);
                                                am7.g(null, rw.Y(-393084979, new nq((Object) str7, (Object) zq5Var24, (Object) zq5Var7, (Object) str6, (Object) context4, (byte) 8), b33Var3), b33Var3, 48);
                                                b33Var3.q(false);
                                            }
                                            u06.x(il5Var, 3.3f, b33Var3, true);
                                        } else {
                                            b33Var3.V();
                                        }
                                        return dj9.a;
                                    }
                                }, b33Var), b33Var, ((i3 >> 6) & 14) | 12807168, 70);
                            }
                        }
                    }
                    numValueOf = Integer.valueOf(i5);
                    if (numValueOf != null) {
                        lx2Var3 = (lx2) zq5Var8.getValue();
                        if (lx2Var3 != null) {
                            if (un8Var == null) {
                            }
                            lx2Var4 = (lx2) zq5Var8.getValue();
                            if (lx2Var4 != null) {
                                if (un8Var != null) {
                                }
                                final pj8 pj8VarV122 = bqVar.e.v1(xd8.f, b33Var2, 0);
                                wp7Var.b.getClass();
                                final zq5 zq5VarN22 = m52.n(yf6.j, b33Var2);
                                vr9 vr9Var22 = (vr9) pq9.e.get(str3);
                            }
                        }
                    }
                } else {
                    zq5Var7 = zq5Var6;
                }
                str2 = null;
                lx2Var2 = (lx2) zq5Var8.getValue();
                if (lx2Var2 != null) {
                }
                numValueOf = Integer.valueOf(i5);
                if (numValueOf != null) {
                }
            } else {
                Object obj4 = obj;
                if (objP12 == obj4) {
                    obj = obj4;
                    zq5 zq5Var162 = zq5Var3;
                    obj2 = obj;
                    boolean z62 = z;
                    i4 = i7;
                    Object oc3Var2 = new oc3(z62, bqVar, xb8Var2, zq5Var8, zq5Var162, zq5Var10, null);
                    z3 = z62;
                    xb8Var2 = xb8Var2;
                    zq5Var4 = zq5Var162;
                    b33Var2.k0(oc3Var2);
                    objP12 = oc3Var2;
                    mj7.W(b33Var2, (v13) objP12, str3);
                    if (i4 != 32) {
                        z4 = false;
                    }
                    zI = z4 | b33Var2.i(bqVar);
                    Object objP132 = b33Var2.P();
                    if (zI) {
                        zq5Var5 = zq5Var11;
                        zq5Var6 = zq5Var12;
                        cjVar = new cj((Object) xb8Var2, (Object) bqVar, (Object) zq5Var5, (Object) zq5Var6, (ek1) null, (byte) 15);
                        b33Var2.k0(cjVar);
                        mj7.W(b33Var2, (v13) cjVar, str3);
                        un8Var = (un8) yf6.m.get(str3);
                        final String strI4 = un9.i(R.string.menus_d_unknown, b33Var2);
                        final String strI22 = un9.i(R.string.menus_d_loading, b33Var2);
                        zG = b33Var2.g(locale);
                        final zq5 zq5Var172 = zq5Var5;
                        objP = b33Var2.P();
                        if (!zG) {
                            objP = NumberFormat.getIntegerInstance(locale);
                            b33Var2.k0(objP);
                            final NumberFormat numberFormat2 = (NumberFormat) objP;
                            lx2Var = (lx2) zq5Var8.getValue();
                            if (lx2Var != null) {
                                if (un8Var == null) {
                                }
                                if (str != null) {
                                    string = null;
                                    if (str == null) {
                                    }
                                    str2 = null;
                                    lx2Var2 = (lx2) zq5Var8.getValue();
                                    if (lx2Var2 != null) {
                                    }
                                    numValueOf = Integer.valueOf(i5);
                                    if (numValueOf != null) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    obj2 = obj4;
                    zq5Var4 = zq5Var3;
                    z3 = z;
                    i4 = i7;
                    mj7.W(b33Var2, (v13) objP12, str3);
                    if (i4 != 32) {
                    }
                    zI = z4 | b33Var2.i(bqVar);
                    Object objP1322 = b33Var2.P();
                    if (zI) {
                    }
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh5(wp7Var, xb8Var, f13Var, i, (byte) 0);
        }
    }

    public static int h0(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static final void i(String str, Context context, hl3 hl3Var, String str2, String str3, b33 b33Var, int i) {
        String str4 = str3 == null ? str : str3;
        boolean zI = b33Var.i(context) | b33Var.g(str2) | b33Var.g(str4);
        Object objP = b33Var.P();
        if (zI || objP == kf1.a) {
            objP = new wz3(context, str2, str4, (byte) 23);
            b33Var.k0(objP);
        }
        am7.i(str2, str4, hl3Var, false, (f13) objP, null, null, null, 0, 0, 0L, false, null, b33Var, (i << 6) & 896, 0, 65512);
    }

    public static String i0(int i, Context context) {
        context.getClass();
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(context.getString(R.string.recap_pattern_hour), s0(context));
        dateTimeFormatterOfPattern.getClass();
        String str = dateTimeFormatterOfPattern.format(LocalTime.of(v62.B(i, 0, 23), 0));
        str.getClass();
        return str;
    }

    public static final String j(String str, zq5 zq5Var, String str2) {
        if (str2 != null) {
            return str2;
        }
        if (((Boolean) zq5Var.getValue()).booleanValue()) {
            return null;
        }
        return str;
    }

    public static gz7 j0(Set set, qm3 qm3Var) {
        F("set1", set);
        F("set2", qm3Var);
        return new gz7(set, qm3Var, (byte) 0);
    }

    public static final void k(wp7 wp7Var, xb8 xb8Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        f13 f13Var2;
        b33 b33Var;
        boolean z;
        zq5 zq5Var;
        zq5 zq5Var2;
        wp7Var.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(45388686);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(wp7Var) : b33Var2.i(wp7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var2.g(xb8Var) : b33Var2.i(xb8Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            f13Var2 = f13Var;
            i2 |= b33Var2.i(f13Var2) ? 256 : 128;
        } else {
            f13Var2 = f13Var;
        }
        int i3 = i2;
        boolean z2 = true;
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            bq bqVar = wp7Var.a;
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(xb8Var.b);
                b33Var2.k0(objP);
            }
            zq5 zq5Var3 = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(xb8Var.c);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var4 = (zq5) objP2;
            if (rp8.e0((String) zq5Var3.getValue()) || rp8.e0((String) zq5Var4.getValue())) {
                z = true;
                z2 = false;
            } else {
                z = true;
            }
            String strI = un9.i(R.string.menus_edit_song, b33Var2);
            String strI2 = un9.i(R.string.library_ok, b33Var2);
            boolean zI = (((i3 & 14) == 4 || ((i3 & 8) != 0 && b33Var2.i(wp7Var))) ? z : false) | b33Var2.i(bqVar) | (((i3 & 112) == 32 || ((i3 & 64) != 0 && b33Var2.i(xb8Var))) ? z : false);
            if ((i3 & 896) != 256) {
                z = false;
            }
            boolean z3 = zI | z;
            Object objP3 = b33Var2.P();
            if (z3 || objP3 == zh0Var) {
                zq5Var = zq5Var3;
                f13 f13Var3 = f13Var2;
                zq5Var2 = zq5Var4;
                dk dkVar = new dk((Object) bqVar, (Object) f13Var3, (Object) zq5Var, (Object) zq5Var2, (Object) xb8Var, (Object) wp7Var, (byte) 12);
                b33Var2.k0(dkVar);
                objP3 = dkVar;
            } else {
                zq5Var = zq5Var3;
                zq5Var2 = zq5Var4;
            }
            b33Var = b33Var2;
            v62.f(strI, f13Var, strI2, z2, (f13) objP3, un9.i(R.string.library_cancel, b33Var2), false, false, false, null, rw.Y(1142056996, new t50(zq5Var, zq5Var2, (byte) 2), b33Var2), b33Var, (i3 >> 3) & 112, 1984);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh5(wp7Var, xb8Var, f13Var, i, (byte) 1);
        }
    }

    public static final boolean k0(int i, c79 c79Var) {
        oo5 oo5Var = c79Var.b;
        int iD = oo5Var.d(i);
        return i == c79Var.i(iD) || i == oo5Var.c(iD, false) ? c79Var.j(i) != c79Var.a(i) : c79Var.a(i) != c79Var.a(i - 1);
    }

    public static final void l(final f13 f13Var, final j78 j78Var, final boolean z, final long j, final long j2, final long j3, final boolean z2, final h13 h13Var, final h13 h13Var2, final ll5 ll5Var, lf1 lf1Var, final int i) {
        int i2;
        b33 b33Var;
        int i3;
        float f;
        zh0 zh0Var;
        Boolean bool;
        ll5 ll5Var2;
        int i4;
        boolean z3;
        final float f2;
        final boolean z4;
        final j78 j78Var2;
        final um umVar;
        final um umVar2;
        ll5 ll5Var3;
        f13Var.getClass();
        j78Var.getClass();
        h13Var.getClass();
        h13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(451979245);
        if ((i & 6) == 0) {
            i2 = (b33Var2.i(f13Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.e(j78Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.f(j) ? 2048 : 1024;
        }
        int i5 = i2;
        if ((i & 24576) == 0) {
            i5 |= b33Var2.f(j2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i5 |= b33Var2.f(j3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i5 |= b33Var2.h(z2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i5 |= b33Var2.i(h13Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i5 |= b33Var2.i(h13Var2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i5 |= b33Var2.g(ll5Var) ? 536870912 : 268435456;
        }
        int i6 = i5;
        if (b33Var2.S(i6 & 1, (i6 & 306783379) != 306783378)) {
            Object objP = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (objP == zh0Var2) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            im1 im1Var = (im1) objP;
            boolean z5 = b33Var2.k(jg1.o) == y64.Y;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var2) {
                objP2 = rr5.a(0.0f);
                b33Var2.k0(objP2);
            }
            um umVar3 = (um) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var2) {
                objP3 = rr5.a(0.0f);
                b33Var2.k0(objP3);
            }
            um umVar4 = (um) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var2) {
                objP4 = wl1.i(-1.0f, b33Var2);
            }
            final a86 a86Var = (a86) objP4;
            zq5 zq5VarT = n62.T(h13Var, b33Var2);
            zq5 zq5VarT2 = n62.T(h13Var2, b33Var2);
            int i7 = i6 & 14;
            zq5 zq5VarT3 = n62.T(f13Var, b33Var2);
            j78 j78Var3 = j78.Y;
            boolean z6 = j78Var == j78Var3;
            float f3 = j78Var == j78Var3 ? 12.0f : 48.0f;
            float f4 = ft7.a[j78Var.ordinal()] == 1 ? z ? 9.0f : 6.0f : 0.0f;
            ll5 ll5VarC = il5.b;
            if (z2) {
                b33Var2.b0(192812143);
                Boolean boolValueOf = Boolean.valueOf(z);
                boolean z7 = z6;
                boolean zD = b33Var2.d(f4) | b33Var2.h(z5) | b33Var2.h(z6) | b33Var2.g(zq5VarT3) | b33Var2.g(zq5VarT) | ((i6 & 112) == 32) | b33Var2.i(im1Var) | b33Var2.i(umVar3) | ((i6 & 896) == 256) | b33Var2.i(umVar4) | b33Var2.g(zq5VarT2);
                Object objP5 = b33Var2.P();
                if (zD || objP5 == zh0Var2) {
                    i3 = i7;
                    f = f3;
                    zh0Var = zh0Var2;
                    bool = boolValueOf;
                    ll5Var2 = ll5VarC;
                    i4 = i6;
                    z3 = true;
                    b33Var = b33Var2;
                    boolean z8 = z5;
                    f2 = f4;
                    objP5 = new et7(f2, z7, a86Var, zq5VarT3, z8, zq5VarT, j78Var, im1Var, z, umVar3, umVar4, zq5VarT2);
                    z4 = z8;
                    j78Var2 = j78Var;
                    umVar = umVar3;
                    umVar2 = umVar4;
                    b33Var.k0(objP5);
                } else {
                    i3 = i7;
                    f = f3;
                    zh0Var = zh0Var2;
                    z4 = z5;
                    bool = boolValueOf;
                    ll5Var2 = ll5VarC;
                    i4 = i6;
                    f2 = f4;
                    z3 = true;
                    umVar2 = umVar4;
                    b33Var = b33Var2;
                    umVar = umVar3;
                    j78Var2 = j78Var;
                }
                ll5VarC = xt8.c(ll5Var2, j78Var2, bool, (PointerInputEventHandler) objP5);
                b33Var.q(false);
            } else {
                b33Var2.b0(192685973);
                b33Var2.q(false);
                i3 = i7;
                f = f3;
                f2 = f4;
                zh0Var = zh0Var2;
                z4 = z5;
                z3 = true;
                i4 = i6;
                umVar2 = umVar4;
                b33Var = b33Var2;
                umVar = umVar3;
                j78Var2 = j78Var;
            }
            ll5 ll5VarD = yd5.D(l68.h(l68.f(ll5Var, 1.0f), f).c(ll5VarC), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
            int i8 = i4;
            boolean zD2 = (i3 == 4 ? z3 : false) | b33Var.d(f2) | b33Var.h(z4) | ((i4 & 112) == 32 ? z3 : false) | ((i8 & 896) == 256 ? z3 : false) | b33Var.i(umVar) | ((57344 & i8) == 16384 ? z3 : false) | ((i8 & 7168) == 2048 ? z3 : false) | b33Var.i(umVar2);
            if ((i8 & 458752) != 131072) {
                z3 = false;
            }
            boolean z9 = zD2 | z3;
            Object objP6 = b33Var.P();
            if (z9 || objP6 == zh0Var) {
                ll5Var3 = ll5VarD;
                h13 h13Var3 = new h13() { // from class: zs7
                    /* JADX WARN: Removed duplicated region for block: B:39:0x013d  */
                    @Override // defpackage.h13
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object b(Object obj) {
                        float f5;
                        float f6;
                        float f7;
                        float f8;
                        long j4;
                        long j5;
                        long j6;
                        n92 n92Var = (n92) obj;
                        n92Var.getClass();
                        float fH = a86Var.h();
                        if (fH < 0.0f) {
                            fH = ((Number) f13Var.a()).floatValue();
                        }
                        float fA = v62.A(fH, 0.0f, 1.0f);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f;
                        float fD0 = n92Var.D0(f2);
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() >> 32)) - fD0;
                        boolean z10 = z4;
                        float fB = z10 ? fIntBitsToFloat2 - ((fIntBitsToFloat2 - fD0) * fA) : wl1.b(fIntBitsToFloat2, fD0, fA, fD0);
                        float f9 = z10 ? fIntBitsToFloat2 : fD0;
                        j78 j78Var4 = j78Var2;
                        int iOrdinal = j78Var4.ordinal();
                        um umVar5 = umVar;
                        long j7 = j2;
                        long j8 = j;
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                float fD02 = n92Var.D0(3.0f);
                                float f10 = fIntBitsToFloat2;
                                n92.b1(n92Var, j7, (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fD0) << 32), (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32), fD02, 1, null, 480);
                                if (fA > 0.0f) {
                                    j5 = j8;
                                    n92.b1(n92Var, j5, (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32), fD02, 1, null, 480);
                                } else {
                                    j5 = j8;
                                }
                                if (j78Var4 == j78.h0) {
                                    n92.X0(n92Var, j5, n92Var.D0(1.5f), (Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), 0.0f, null, 0, 120);
                                    j6 = j5;
                                    float fD03 = n92Var.D0(0.75f);
                                    if (z10) {
                                        f10 = fD0;
                                    }
                                    n92.X0(n92Var, j7, fD03, (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), 0.0f, null, 0, 120);
                                } else {
                                    j6 = j5;
                                }
                                n92.X0(n92Var, j6, n92Var.D0(6.0f), (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32), 0.0f, null, 0, 120);
                            } else if (iOrdinal == 2) {
                                f5 = 0.0f;
                                f6 = fIntBitsToFloat2;
                                f8 = fA;
                                j4 = j8;
                                f7 = fD0;
                            } else if (iOrdinal != 3) {
                                if (iOrdinal != 4) {
                                    k91.d();
                                    return null;
                                }
                                float fFloatValue = ((Number) umVar5.e()).floatValue();
                                float fD04 = n92Var.D0((5.0f * fFloatValue) + 0.0f + 6.0f + 0.0f);
                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (n92Var.b() >> 32)) * 0.015f * fFloatValue;
                                float f11 = fD0 - fIntBitsToFloat3;
                                float f12 = fIntBitsToFloat2 + fIntBitsToFloat3;
                                float fB2 = z10 ? f12 - ((f12 - f11) * fA) : wl1.b(f12, f11, fA, f11);
                                float f13 = z10 ? f12 : f11;
                                n92.b1(n92Var, j7, (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(f12) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), fD04, 1, null, 480);
                                if (fA > 0.0f) {
                                    n92.b1(n92Var, p81.c(j8, yf9.a(fFloatValue, 0.28f, 0.72f, p81.d(j8))), (Float.floatToRawIntBits(f13) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(fB2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), fD04, 1, null, 480);
                                }
                            }
                            return dj9.a;
                        }
                        f5 = 0.0f;
                        f6 = fIntBitsToFloat2;
                        f7 = fD0;
                        f8 = fA;
                        j4 = j8;
                        boolean z11 = z;
                        float fD05 = z11 ? n92Var.D0((((Number) umVar5.e()).floatValue() * 4.0f) + f5 + 4.0f + f5) : n92Var.D0(2.0f);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(f6);
                        long j9 = j4;
                        float f14 = fD05;
                        n92.b1(n92Var, j7, (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (jFloatToRawIntBits << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), f14, 1, null, 480);
                        if (f8 > f5) {
                            n92.b1(n92Var, j9, (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32), f14, 1, null, 480);
                        }
                        if (j78Var4 == j78.X) {
                            long j10 = j3;
                            if (z11) {
                                float fFloatValue2 = ((Number) umVar2.e()).floatValue() * n92Var.D0(9.0f);
                                if (fFloatValue2 > 0.3f) {
                                    n92.X0(n92Var, j10, fFloatValue2, (Float.floatToRawIntBits(fB) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), 0.0f, null, 0, 120);
                                }
                            } else {
                                n92.X0(n92Var, j10, n92Var.D0(6.0f), (Float.floatToRawIntBits(fB) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), 0.0f, null, 0, 120);
                            }
                        }
                        return dj9.a;
                    }
                };
                b33Var.k0(h13Var3);
                objP6 = h13Var3;
            } else {
                ll5Var3 = ll5VarD;
            }
            de0.a(y06.K(ll5Var3, (h13) objP6), b33Var, 0);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: at7
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    w02.l(f13Var, j78Var, z, j, j2, j3, z2, h13Var, h13Var2, ll5Var, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final boolean l0(c94 c94Var, int i) {
        return i <= c94Var.e() && c94Var.c() <= i;
    }

    public static final void m(j78 j78Var, im1 im1Var, boolean z, um umVar, um umVar2, boolean z2) {
        ek1 ek1Var = null;
        if (j78Var == j78.i0) {
            rr5.Y(im1Var, null, null, new ir((byte) 8, umVar, ek1Var, z2), 3);
        } else if ((j78Var == j78.X || j78Var == j78.Z) && z) {
            rr5.Y(im1Var, null, null, new ir((byte) 9, umVar, ek1Var, z2), 3);
            rr5.Y(im1Var, null, null, new ir((byte) 10, umVar2, ek1Var, z2), 3);
        }
    }

    public static final boolean m0(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final void n(bq bqVar, lf1 lf1Var, int i) {
        bqVar.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-654758791);
        int i2 = (b33Var.i(bqVar) ? 4 : 2) | i;
        boolean z = true;
        byte b = 6;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            nl6 nl6Var = nl6.a;
            String strC = nl6.c();
            if (strC == null) {
                b33Var.b0(1822384262);
            } else {
                b33Var.b0(1822384263);
                p(bqVar, strC, b33Var, (i2 & 14) | 8);
            }
            b33Var.q(false);
            String str = (String) nl6.c.getValue();
            if (str == null) {
                b33Var.b0(1822461793);
                b33Var.q(false);
            } else {
                b33Var.b0(1822461794);
                String strI = un9.i(R.string.share_pl_stop_title, b33Var);
                String strI2 = un9.i(R.string.share_pl_stop_line, b33Var);
                String strI3 = un9.i(R.string.look_cancel, b33Var);
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                if (objP == zh0Var) {
                    objP = new yi6((byte) 5);
                    b33Var.k0(objP);
                }
                f22 f22Var = new f22(strI3, false, false, false, true, (f13) objP, 30);
                String strI4 = un9.i(R.string.share_pl_stop_confirm, b33Var);
                if ((i2 & 14) != 4 && !b33Var.i(bqVar)) {
                    z = false;
                }
                boolean zG = b33Var.g(str) | z;
                Object objP2 = b33Var.P();
                if (zG || objP2 == zh0Var) {
                    objP2 = new sf6(bqVar, str, (byte) 7);
                    b33Var.k0(objP2);
                }
                List listZ = r55.Z(f22Var, new f22(strI4, false, true, false, false, (f13) objP2, 58));
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new yi6(b);
                    b33Var.k0(objP3);
                }
                c(strI, strI2, listZ, (f13) objP3, null, false, null, b33Var, 3072, 240);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y6(bqVar, i, b);
        }
    }

    public static boolean n0() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Samsung")) {
                return false;
            }
        }
        LinkedHashMap linkedHashMap = ExtraCroppingQuirk.a;
        String str3 = Build.MODEL;
        str3.getClass();
        Locale locale = Locale.ROOT;
        String upperCase = str3.toUpperCase(locale);
        upperCase.getClass();
        if (!linkedHashMap.containsKey(upperCase)) {
            return false;
        }
        String upperCase2 = str3.toUpperCase(locale);
        upperCase2.getClass();
        Range range = (Range) linkedHashMap.get(upperCase2);
        if (range != null) {
            return range.contains((Range) Integer.valueOf(Build.VERSION.SDK_INT));
        }
        return true;
    }

    public static final void o(final f13 f13Var, final j78 j78Var, final boolean z, final long j, final long j2, ll5 ll5Var, final float f, final boolean z2, h13 h13Var, h13 h13Var2, lf1 lf1Var, final int i) {
        final ll5 ll5Var2;
        final h13 h13Var3;
        final h13 h13Var4;
        f13Var.getClass();
        j78Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1832401159);
        int i2 = i | (b33Var.i(f13Var) ? 4 : 2) | (b33Var.e(j78Var.ordinal()) ? 256 : 128) | (b33Var.h(z) ? 2048 : 1024) | (b33Var.f(j) ? 16384 : 8192) | (b33Var.f(j2) ? 131072 : 65536) | 806879232;
        if (b33Var.S(i2 & 1, (302589059 & i2) != 302589058)) {
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = new fs7((byte) 5);
                b33Var.k0(objP);
            }
            h13 h13Var5 = (h13) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = new fs7((byte) 6);
                b33Var.k0(objP2);
            }
            h13 h13Var6 = (h13) objP2;
            int i3 = i2 >> 3;
            il5 il5Var = il5.b;
            l(f13Var, j78Var, z, j, j2, j, z2, h13Var5, h13Var6, il5Var, b33Var, ((i2 << 3) & 458752) | (i2 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (i3 & 57344) | 920125440);
            h13Var3 = h13Var5;
            h13Var4 = h13Var6;
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
            h13Var3 = h13Var;
            h13Var4 = h13Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(j78Var, z, j, j2, ll5Var2, f, z2, h13Var3, h13Var4, i) { // from class: bt7
                public final /* synthetic */ j78 Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ long h0;
                public final /* synthetic */ long i0;
                public final /* synthetic */ ll5 j0;
                public final /* synthetic */ float k0;
                public final /* synthetic */ boolean l0;
                public final /* synthetic */ h13 m0;
                public final /* synthetic */ h13 n0;

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT0 = o42.t0(113246257);
                    w02.o(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, (lf1) obj2, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final boolean o0(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v3, types: [m18] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object] */
    public static final void p(final bq bqVar, final String str, lf1 lf1Var, final int i) {
        b33 b33Var;
        zb7 zb7VarU;
        v13 v13Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-919857969);
        byte b = 4;
        int i2 = (b33Var2.i(bqVar) ? 4 : 2) | i | (b33Var2.g(str) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            m18 m18Var = 0;
            m18Var = 0;
            g76 g76Var = new g76(Boolean.FALSE, null);
            int i3 = i2 & 14;
            int i4 = i2 & 112;
            boolean z = (i3 == 4 || b33Var2.i(bqVar)) | (i4 == 32);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (z || objP == zh0Var) {
                cj cjVar = new cj(bqVar, (ek1) null, str);
                b33Var2.k0(cjVar);
                obj = cjVar;
            }
            zq5 zq5VarP = i52.P(g76Var, str, (v13) obj, b33Var2, i4 | 6);
            boolean z2 = i4 == 32;
            ?? P = b33Var2.P();
            lt2 lt2Var = P;
            if (z2 || P == zh0Var) {
                lt2 lt2VarI = bqVar.a().w().i(str);
                b33Var2.k0(lt2VarI);
                lt2Var = lt2VarI;
            }
            zq5 zq5VarM = m52.m(lt2Var, null, b33Var2, 48, 6);
            boolean z3 = i4 == 32;
            ?? P2 = b33Var2.P();
            lt2 lt2Var2 = P2;
            if (z3 || P2 == zh0Var) {
                lt2 lt2VarC = bqVar.a().w().c(str);
                b33Var2.k0(lt2VarC);
                lt2Var2 = lt2VarC;
            }
            zq5 zq5VarM2 = m52.m(lt2Var2, ge2.X, b33Var2, 48, 6);
            zq5 zq5VarN = m52.n(nl6.e, b33Var2);
            dm6 dm6VarZ0 = z0(str, b33Var2, (i2 >> 3) & 14);
            boolean z4 = i3 == 4 || b33Var2.i(bqVar);
            Object objP2 = b33Var2.P();
            Object obj2 = objP2;
            if (z4 || objP2 == zh0Var) {
                wd3 wd3Var = new wd3(bqVar, m18Var, b);
                b33Var2.k0(wd3Var);
                obj2 = wd3Var;
            }
            mj7.W(b33Var2, (v13) obj2, str);
            if (((Boolean) ((g76) zq5VarP.getValue()).X).booleanValue()) {
                fk6 fk6Var = (fk6) ((g76) zq5VarP.getValue()).Y;
                byte b2 = 7;
                if (fk6Var == null) {
                    b33Var2.b0(-1596696190);
                    Object objP3 = b33Var2.P();
                    Object obj3 = objP3;
                    if (objP3 == zh0Var) {
                        vl vlVar = new vl(2, m18Var, b2);
                        b33Var2.k0(vlVar);
                        obj3 = vlVar;
                    }
                    mj7.W(b33Var2, (v13) obj3, dj9.a);
                    b33Var2.q(false);
                    zb7VarU = b33Var2.u();
                    if (zb7VarU == null) {
                        return;
                    }
                    final byte b3 = 1;
                    v13Var = new v13(bqVar, str, i, b3) { // from class: tl6
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ bq Y;
                        public final /* synthetic */ String Z;

                        {
                            this.X = b3;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj4, Object obj5) {
                            byte b4 = this.X;
                            dj9 dj9Var = dj9.a;
                            String str2 = this.Z;
                            bq bqVar2 = this.Y;
                            lf1 lf1Var2 = (lf1) obj4;
                            ((Integer) obj5).getClass();
                            switch (b4) {
                                case 0:
                                    w02.p(bqVar2, str2, lf1Var2, o42.t0(9));
                                    break;
                                case 1:
                                    w02.p(bqVar2, str2, lf1Var2, o42.t0(9));
                                    break;
                                default:
                                    w02.p(bqVar2, str2, lf1Var2, o42.t0(9));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                } else {
                    b33Var2.b0(-1596618349);
                    b33Var2.q(false);
                    List list = (List) zq5VarM.getValue();
                    boolean zG = b33Var2.g(list);
                    Object objP4 = b33Var2.P();
                    if (zG || objP4 == zh0Var) {
                        if (list != null) {
                            xl6 xl6Var = xl6.a;
                            objP4 = xl6.j(list);
                        } else {
                            objP4 = null;
                        }
                        b33Var2.k0(objP4);
                    }
                    vl6 vl6Var = (vl6) objP4;
                    boolean zContains = ((Set) zq5VarN.getValue()).contains(str);
                    g76 g76Var2 = (g76) nl6.f.getValue();
                    if (g76Var2 != null) {
                        if (!tt3.o0(g76Var2.X, str)) {
                            g76Var2 = null;
                        }
                        if (g76Var2 != null) {
                            m18Var = (m18) g76Var2.Y;
                        }
                    }
                    Object objP5 = b33Var2.P();
                    Object obj4 = objP5;
                    if (objP5 == zh0Var) {
                        yi6 yi6Var = new yi6(b2);
                        b33Var2.k0(yi6Var);
                        obj4 = yi6Var;
                    }
                    b33Var = b33Var2;
                    kz7.q((f13) obj4, rw.Y(-1070428069, new hx4(fk6Var, dm6VarZ0, zq5VarM2, b2), b33Var2), rw.Y(19067244, new ul6(dm6VarZ0, zContains, m18Var, vl6Var, list, bqVar, fk6Var, context), b33Var2), b33Var, 438, 0);
                }
            } else {
                zb7VarU = b33Var2.u();
                if (zb7VarU == null) {
                    return;
                }
                final byte b4 = 0;
                v13Var = new v13(bqVar, str, i, b4) { // from class: tl6
                    public final /* synthetic */ byte X;
                    public final /* synthetic */ bq Y;
                    public final /* synthetic */ String Z;

                    {
                        this.X = b4;
                    }

                    @Override // defpackage.v13
                    public final Object l(Object obj42, Object obj5) {
                        byte b42 = this.X;
                        dj9 dj9Var = dj9.a;
                        String str2 = this.Z;
                        bq bqVar2 = this.Y;
                        lf1 lf1Var2 = (lf1) obj42;
                        ((Integer) obj5).getClass();
                        switch (b42) {
                            case 0:
                                w02.p(bqVar2, str2, lf1Var2, o42.t0(9));
                                break;
                            case 1:
                                w02.p(bqVar2, str2, lf1Var2, o42.t0(9));
                                break;
                            default:
                                w02.p(bqVar2, str2, lf1Var2, o42.t0(9));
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
            final byte b5 = 2;
            v13Var = new v13(bqVar, str, i, b5) { // from class: tl6
                public final /* synthetic */ byte X;
                public final /* synthetic */ bq Y;
                public final /* synthetic */ String Z;

                {
                    this.X = b5;
                }

                @Override // defpackage.v13
                public final Object l(Object obj42, Object obj5) {
                    byte b42 = this.X;
                    dj9 dj9Var = dj9.a;
                    String str2 = this.Z;
                    bq bqVar2 = this.Y;
                    lf1 lf1Var2 = (lf1) obj42;
                    ((Integer) obj5).getClass();
                    switch (b42) {
                        case 0:
                            w02.p(bqVar2, str2, lf1Var2, o42.t0(9));
                            break;
                        case 1:
                            w02.p(bqVar2, str2, lf1Var2, o42.t0(9));
                            break;
                        default:
                            w02.p(bqVar2, str2, lf1Var2, o42.t0(9));
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final boolean p0(int i) {
        int type;
        return (!o0(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }

    public static final long q(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static float q0(float f, float f2, float f3) {
        return wl1.b(f2, f, f3, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4 A[Catch: oy3 -> 0x01ab, TRY_ENTER, TRY_LEAVE, TryCatch #1 {oy3 -> 0x01ab, blocks: (B:34:0x00bb, B:42:0x00e4, B:55:0x010a, B:57:0x011e, B:61:0x0133, B:65:0x013b), top: B:104:0x00bb }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0213  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0184 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object r(c94 c94Var, int i, int i2, r02 r02Var, fk1 fk1Var) {
        ab4 ab4Var;
        c94 c94Var2;
        int i3;
        float fD0;
        float fD02;
        float fD03;
        vc7 vc7Var;
        ad7 ad7Var;
        final int i4;
        final float f;
        final yc7 yc7Var;
        float f2;
        ab4 ab4Var2;
        float f3;
        int i5;
        int i6;
        c94 c94Var3;
        ro roVarF0;
        Float f4;
        boolean z;
        mh mhVar;
        int i7;
        c94 c94Var4;
        ab4 ab4Var3;
        int iN;
        float fMax;
        final c94 c94Var5;
        final int i8;
        final vc7 vc7Var2;
        final ad7 ad7Var2;
        final float f5;
        float f6;
        yc7 yc7Var2;
        int i9;
        float f7;
        if (fk1Var instanceof ab4) {
            ab4Var = (ab4) fk1Var;
            int i10 = ab4Var.s0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ab4Var.s0 = i10 - Integer.MIN_VALUE;
            } else {
                ab4Var = new ab4(fk1Var);
            }
        }
        Object obj = ab4Var.r0;
        int i11 = ab4Var.s0;
        int i12 = 30;
        float f8 = 0.0f;
        byte b = 1;
        jm1 jm1Var = jm1.X;
        if (i11 == 0) {
            x32.R(obj);
            if (i < 0.0f) {
                jq3.a("Index should be non-negative");
            }
            try {
                fD0 = r02Var.D0(2500.0f);
                fD02 = r02Var.D0(1500.0f);
                fD03 = r02Var.D0(50.0f);
                vc7Var = new vc7();
                vc7Var.X = true;
                ad7Var = new ad7();
                ad7Var.X = oz.e(0.0f, 0.0f, 30);
            } catch (oy3 e) {
                e = e;
                c94Var2 = c94Var;
                i3 = i;
            }
            if (l0(c94Var, i)) {
                throw new oy3(c94Var.b(i), (ro) ad7Var.X);
            }
            int i13 = i > c94Var.c() ? 1 : 0;
            yc7 yc7Var3 = new yc7();
            yc7Var3.X = 1;
            i4 = i2;
            f = fD02;
            yc7Var = yc7Var3;
            f2 = fD0;
            ab4Var2 = ab4Var;
            f3 = fD03;
            i5 = i;
            i6 = i13;
            c94Var3 = c94Var;
            if (vc7Var.X) {
            }
            return dj9.a;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i7 = ab4Var.l0;
            c94Var4 = ab4Var.h0;
            x32.R(obj);
            c94Var4.f(i7);
            return dj9.a;
        }
        i6 = ab4Var.n0;
        float f9 = ab4Var.q0;
        float f10 = ab4Var.p0;
        f2 = ab4Var.o0;
        int i14 = ab4Var.m0;
        int i15 = ab4Var.l0;
        yc7 yc7Var4 = ab4Var.k0;
        ad7 ad7Var3 = ab4Var.j0;
        vc7Var = ab4Var.i0;
        c94Var2 = ab4Var.h0;
        try {
            x32.R(obj);
            f7 = f10;
            i4 = i14;
            i5 = i15;
            ab4Var2 = ab4Var;
            f3 = f9;
            c94Var3 = c94Var2;
            ad7Var = ad7Var3;
            try {
                try {
                    yc7Var4.X++;
                } catch (oy3 e2) {
                    e = e2;
                    c94Var2 = c94Var3;
                    i3 = i5;
                }
                f = f7;
                yc7Var = yc7Var4;
                i12 = 30;
                f8 = 0.0f;
            } catch (oy3 e3) {
                e = e3;
                c94Var2 = c94Var3;
                i3 = i5;
                ab4Var = ab4Var2;
            }
        } catch (oy3 e4) {
            e = e4;
            i3 = i15;
        }
        if (vc7Var.X) {
            try {
            } catch (oy3 e5) {
                e = e5;
                c94Var2 = c94Var3;
                i3 = i5;
            }
            switch (c94Var3.a) {
                case 0:
                    iN = ((k94) c94Var3.c).i().s;
                    if (iN > 0) {
                        try {
                            try {
                                try {
                                    int iB = c94Var3.b(i5);
                                    if (Math.abs(iB) >= f2) {
                                        fMax = i6 != 0 ? f2 : -f2;
                                    } else {
                                        fMax = Math.max(Math.abs(iB), f3);
                                        if (i6 == 0) {
                                            fMax = -fMax;
                                        }
                                    }
                                    ro roVarF02 = oz.f0((ro) ad7Var.X, f8, f8, i12);
                                    ad7Var.X = roVarF02;
                                    final xc7 xc7Var = new xc7();
                                    Float f11 = new Float(fMax);
                                    boolean z2 = !(((Number) ((ro) ad7Var.X).a()).floatValue() == f8);
                                    final boolean z3 = i6 != 0;
                                    h13 h13Var = new h13() { // from class: za4
                                        /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
                                        /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
                                        /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r2
                                          0x002b: PHI (r2v20 float) = (r2v7 float), (r2v24 float) binds: [B:11:0x003b, B:7:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
                                        @Override // defpackage.h13
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object b(Object obj2) {
                                            float fFloatValue;
                                            float f12;
                                            float fA;
                                            po poVar = (po) obj2;
                                            c94 c94Var6 = c94Var5;
                                            int i16 = i8;
                                            boolean zL0 = w02.l0(c94Var6, i16);
                                            vc7 vc7Var3 = vc7Var2;
                                            boolean z4 = z3;
                                            dj9 dj9Var = dj9.a;
                                            if (!zL0) {
                                                float f13 = f5;
                                                if (f13 > 0.0f) {
                                                    fFloatValue = ((Number) poVar.e.getValue()).floatValue();
                                                    if (fFloatValue <= f13) {
                                                        f13 = fFloatValue;
                                                    }
                                                    xc7 xc7Var2 = xc7Var;
                                                    f12 = f13 - xc7Var2.X;
                                                    fA = c94Var6.a(f12);
                                                    if (!w02.l0(c94Var6, i16) && !w02.s(z4, c94Var6, i16)) {
                                                        if (f12 == fA) {
                                                            poVar.a();
                                                            vc7Var3.X = false;
                                                            return dj9Var;
                                                        }
                                                        xc7Var2.X += f12;
                                                        float f14 = f;
                                                        if (z4) {
                                                            if (((Number) poVar.e.getValue()).floatValue() > f14) {
                                                                poVar.a();
                                                            }
                                                        } else if (((Number) poVar.e.getValue()).floatValue() < (-f14)) {
                                                            poVar.a();
                                                        }
                                                        int i17 = yc7Var.X;
                                                        int i18 = i4;
                                                        if (z4) {
                                                            if (i17 >= 2 && i16 - c94Var6.e() > i18) {
                                                                c94Var6.f(i16 - i18);
                                                            }
                                                        } else if (i17 >= 2 && c94Var6.c() - i16 > i18) {
                                                            c94Var6.f(i18 + i16);
                                                        }
                                                    }
                                                } else {
                                                    fFloatValue = ((Number) poVar.e.getValue()).floatValue();
                                                    if (fFloatValue >= f13) {
                                                    }
                                                    xc7 xc7Var22 = xc7Var;
                                                    f12 = f13 - xc7Var22.X;
                                                    fA = c94Var6.a(f12);
                                                    if (!w02.l0(c94Var6, i16)) {
                                                        if (f12 == fA) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (!w02.s(z4, c94Var6, i16)) {
                                                if (w02.l0(c94Var6, i16)) {
                                                    throw new oy3(c94Var6.b(i16), (ro) ad7Var2.X);
                                                }
                                                return dj9Var;
                                            }
                                            c94Var6.f(i16);
                                            vc7Var3.X = false;
                                            poVar.a();
                                            return dj9Var;
                                        }
                                    };
                                    ab4Var2.h0 = c94Var2;
                                    ab4Var2.i0 = vc7Var;
                                    ab4Var2.j0 = ad7Var3;
                                    ab4Var2.k0 = yc7Var2;
                                    ab4Var2.l0 = i3;
                                    ab4Var2.m0 = i9;
                                    ab4Var2.o0 = f2;
                                    ab4Var2.p0 = f6;
                                    ab4Var2.q0 = f3;
                                    ab4Var2.n0 = i6;
                                    ab4Var2.s0 = 1;
                                    if (ut8.g(roVarF02, f11, null, z2, h13Var, ab4Var3, 2) != jm1Var) {
                                        yc7Var4 = yc7Var2;
                                        i5 = i3;
                                        i4 = i9;
                                        ab4Var2 = ab4Var3;
                                        f7 = f6;
                                        c94Var3 = c94Var2;
                                        ad7Var = ad7Var3;
                                        yc7Var4.X++;
                                        f = f7;
                                        yc7Var = yc7Var4;
                                        i12 = 30;
                                        f8 = 0.0f;
                                        if (vc7Var.X) {
                                        }
                                    }
                                } catch (oy3 e6) {
                                    e = e6;
                                    ab4Var = ab4Var3;
                                    roVarF0 = oz.f0(e.Y, 0.0f, 0.0f, 30);
                                    float f12 = e.X;
                                    xc7 xc7Var2 = new xc7();
                                    f4 = new Float(f12);
                                    if (((Number) roVarF0.a()).floatValue() == 0.0f) {
                                    }
                                    mhVar = new mh(f12, xc7Var2, c94Var2, b);
                                    ab4Var.h0 = c94Var2;
                                    ab4Var.i0 = null;
                                    ab4Var.j0 = null;
                                    ab4Var.k0 = null;
                                    ab4Var.l0 = i3;
                                    ab4Var.s0 = 2;
                                    if (ut8.g(roVarF0, f4, null, !z, mhVar, ab4Var, 2) != jm1Var) {
                                    }
                                    return jm1Var;
                                }
                                ab4Var3 = ab4Var2;
                            } catch (oy3 e7) {
                                e = e7;
                                ab4Var3 = ab4Var2;
                                c94Var2 = c94Var5;
                                i3 = i8;
                            }
                            c94Var5 = c94Var3;
                            i8 = i5;
                            vc7Var2 = vc7Var;
                            ad7Var2 = ad7Var;
                            f5 = fMax;
                        } catch (oy3 e8) {
                            e = e8;
                            ab4Var3 = ab4Var2;
                            ab4Var = ab4Var3;
                            roVarF0 = oz.f0(e.Y, 0.0f, 0.0f, 30);
                            float f122 = e.X;
                            xc7 xc7Var22 = new xc7();
                            f4 = new Float(f122);
                            if (((Number) roVarF0.a()).floatValue() == 0.0f) {
                            }
                            mhVar = new mh(f122, xc7Var22, c94Var2, b);
                            ab4Var.h0 = c94Var2;
                            ab4Var.i0 = null;
                            ab4Var.j0 = null;
                            ab4Var.k0 = null;
                            ab4Var.l0 = i3;
                            ab4Var.s0 = 2;
                            if (ut8.g(roVarF0, f4, null, !z, mhVar, ab4Var, 2) != jm1Var) {
                            }
                            return jm1Var;
                        }
                        c94Var2 = c94Var5;
                        i3 = i8;
                        vc7Var = vc7Var2;
                        f6 = f;
                        yc7Var2 = yc7Var;
                        i9 = i4;
                        ad7Var3 = ad7Var2;
                        return jm1Var;
                    }
                    break;
                case 1:
                    iN = ((wb4) c94Var3.c).j().o;
                    if (iN > 0) {
                    }
                    break;
                default:
                    iN = ((v66) c94Var3.c).n();
                    if (iN > 0) {
                    }
                    break;
            }
        }
        return dj9.a;
        roVarF0 = oz.f0(e.Y, 0.0f, 0.0f, 30);
        float f1222 = e.X;
        xc7 xc7Var222 = new xc7();
        f4 = new Float(f1222);
        z = ((Number) roVarF0.a()).floatValue() == 0.0f;
        mhVar = new mh(f1222, xc7Var222, c94Var2, b);
        ab4Var.h0 = c94Var2;
        ab4Var.i0 = null;
        ab4Var.j0 = null;
        ab4Var.k0 = null;
        ab4Var.l0 = i3;
        ab4Var.s0 = 2;
        if (ut8.g(roVarF0, f4, null, !z, mhVar, ab4Var, 2) != jm1Var) {
            i7 = i3;
            c94Var4 = c94Var2;
            c94Var4.f(i7);
            return dj9.a;
        }
        return jm1Var;
    }

    public static final long r0(long j, long j2, float f) {
        float fB = x32.B(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fB2 = x32.B(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return (Float.floatToRawIntBits(fB) << 32) | (Float.floatToRawIntBits(fB2) & 4294967295L);
    }

    public static final boolean s(boolean z, c94 c94Var, int i) {
        if (z) {
            if (c94Var.c() > i) {
                return true;
            }
            return c94Var.c() == i && c94Var.d() > 0;
        }
        if (c94Var.c() < i) {
            return true;
        }
        return c94Var.c() == i && c94Var.d() < 0;
    }

    public static Locale s0(Context context) {
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale != null) {
            return locale;
        }
        Locale locale2 = Locale.getDefault();
        locale2.getClass();
        return locale2;
    }

    public static String t(int i, int i2, String str) {
        if (i < 0) {
            return qp8.g("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return qp8.g("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        qi0.n(u06.k(i2, "negative size: "));
        return null;
    }

    public static int t0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iE = fo0.e((i4 >> 16) & 255, i8, (((i3 >> 16) & 255) * i7) + ((((i2 >> 16) & 255) * i6) + (((i >> 16) & 255) * i5)), 2048) >> 12;
        int iE2 = fo0.e((i4 >> 8) & 255, i8, (((i3 >> 8) & 255) * i7) + ((((i2 >> 8) & 255) * i6) + (((i >> 8) & 255) * i5)), 2048) >> 12;
        int iE3 = fo0.e(i4 & 255, i8, ((i3 & 255) * i7) + (((i2 & 255) * i6) + ((i & 255) * i5)), 2048) >> 12;
        return N(iE3) | (N(iE) << 16) | (-16777216) | (N(iE2) << 8);
    }

    public static final qc7 u(x64 x64Var) {
        x64 x64VarA0 = x64Var.a0();
        return x64VarA0 != null ? x64VarA0.k0(x64Var, true) : new qc7(0.0f, 0.0f, (int) (x64Var.D() >> 32), (int) (x64Var.D() & 4294967295L));
    }

    public static String u0(Context context, l87 l87Var) {
        int i;
        String string;
        context.getClass();
        l87Var.getClass();
        if (l87Var.a()) {
            String strW0 = w0(context, l87Var);
            int iOrdinal = l87Var.a.ordinal();
            if (iOrdinal == 0) {
                i = R.string.recap_peak_month;
            } else if (iOrdinal == 1) {
                i = R.string.recap_peak_day;
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    return null;
                }
                i = R.string.recap_peak_year;
            }
            string = context.getString(i, strW0);
            string.getClass();
        } else {
            string = "";
        }
        if (string.length() > 0) {
            return string;
        }
        int i2 = l87Var.f;
        if (i2 < 0 || l87Var.g <= 0) {
            return "";
        }
        String string2 = context.getString(R.string.recap_most_at, i0(i2, context));
        string2.getClass();
        return string2;
    }

    public static final qc7 v(x64 x64Var, boolean z) {
        x64 x64VarT = T(x64Var);
        float fD = (int) (x64VarT.D() >> 32);
        float fD2 = (int) (x64VarT.D() & 4294967295L);
        qc7 qc7VarK0 = x64VarT.k0(x64Var, z);
        float f = qc7VarK0.a;
        if (z) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (f > fD) {
                f = fD;
            }
        }
        float f2 = qc7VarK0.b;
        if (z) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > fD2) {
                f2 = fD2;
            }
        }
        float f3 = qc7VarK0.c;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 <= fD) {
                fD = f3;
            }
            f3 = fD;
        }
        float f4 = qc7VarK0.d;
        if (z) {
            float f5 = f4 >= 0.0f ? f4 : 0.0f;
            if (f5 <= fD2) {
                fD2 = f5;
            }
            f4 = fD2;
        }
        if (f == f3 || f2 == f4) {
            return qc7.e;
        }
        long jL = x64VarT.l((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
        long jL2 = x64VarT.l((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
        long jL3 = x64VarT.l((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L));
        long jL4 = x64VarT.l((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jL >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jL2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jL4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jL3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jL & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jL2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jL4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jL3 & 4294967295L));
        return new qc7(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x004d
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Multi-variable type inference failed */
    public static final defpackage.fl v0(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w02.v0(java.lang.String):fl");
    }

    public static js2 w(js2 js2Var, int i) {
        xf0 xf0Var;
        if (i < 0 && i != -2 && i != -1) {
            qi0.m(u06.k(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i == -1) {
            i = 0;
            xf0Var = xf0.Y;
        } else {
            xf0Var = xf0.X;
        }
        int i2 = i;
        xf0 xf0Var2 = xf0Var;
        return js2Var instanceof i23 ? i23.c((i23) js2Var, null, i2, xf0Var2, 1) : new xv0(js2Var, null, i2, xf0Var2, 2);
    }

    public static String w0(Context context, l87 l87Var) {
        context.getClass();
        l87Var.getClass();
        long[] jArr = l87Var.c;
        int i = l87Var.d;
        if (i < 0) {
            return "";
        }
        Instant instantOfEpochMilli = Instant.ofEpochMilli(jArr[i]);
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        LocalDate localDate = instantOfEpochMilli.atZone(zoneIdSystemDefault).toLocalDate();
        localDate.getClass();
        int iOrdinal = l87Var.a.ordinal();
        if (iOrdinal == 0) {
            String displayName = localDate.getMonth().getDisplayName(TextStyle.FULL, s0(context));
            displayName.getClass();
            if (displayName.length() > 0) {
                displayName = ((Object) y76.V(displayName.charAt(0), s0(context))) + displayName.substring(1);
            }
            return displayName.concat(jArr.length > 12 ? u06.k(localDate.getYear(), " ") : "");
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return String.valueOf(localDate.getYear());
            }
            k91.d();
            return null;
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(context.getString(R.string.recap_pattern_date), s0(context));
        dateTimeFormatterOfPattern.getClass();
        String str = dateTimeFormatterOfPattern.format(localDate);
        str.getClass();
        Pattern patternCompile = Pattern.compile("(?<=\\d) |(?<!,) (?=\\d)");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll(" ");
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public static void x(int i, int i2, String str, boolean z) {
        if (z) {
            return;
        }
        qi0.n(qp8.g(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static Object x0(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static void y(int i, String str, boolean z) {
        if (z) {
            return;
        }
        qi0.n(qp8.g(str, Integer.valueOf(i)));
    }

    public static final u45 y0(th6 th6Var, long j, f13 f13Var, f13 f13Var2, f13 f13Var3, lf1 lf1Var, int i, int i2) {
        f13 f13Var4;
        f13 f13Var5;
        f13 f13Var6;
        int i3 = i2 & 4;
        byte b = 12;
        Object obj = kf1.a;
        if (i3 != 0) {
            b33 b33Var = (b33) lf1Var;
            Object objP = b33Var.P();
            if (objP == obj) {
                objP = new bv4(b);
                b33Var.k0(objP);
            }
            f13Var4 = (f13) objP;
        } else {
            f13Var4 = f13Var;
        }
        if ((i2 & 8) != 0) {
            b33 b33Var2 = (b33) lf1Var;
            Object objP2 = b33Var2.P();
            if (objP2 == obj) {
                objP2 = new bv4(b);
                b33Var2.k0(objP2);
            }
            f13Var5 = (f13) objP2;
        } else {
            f13Var5 = f13Var2;
        }
        if ((i2 & 16) != 0) {
            b33 b33Var3 = (b33) lf1Var;
            Object objP3 = b33Var3.P();
            if (objP3 == obj) {
                objP3 = new bv4(b);
                b33Var3.k0(objP3);
            }
            f13Var6 = (f13) objP3;
        } else {
            f13Var6 = f13Var3;
        }
        b33 b33Var4 = (b33) lf1Var;
        Object objP4 = b33Var4.P();
        if (objP4 == obj) {
            objP4 = new u45();
            b33Var4.k0(objP4);
        }
        u45 u45Var = (u45) objP4;
        zq5 zq5VarT = n62.T(Long.valueOf(j), b33Var4);
        zq5 zq5VarT2 = n62.T(f13Var5, b33Var4);
        zq5 zq5VarT3 = n62.T(f13Var4, b33Var4);
        zq5 zq5VarT4 = n62.T(f13Var6, b33Var4);
        boolean zG = b33Var4.g(zq5VarT4) | b33Var4.g(zq5VarT3) | ((((i & 14) ^ 6) > 4 && b33Var4.i(th6Var)) || (i & 6) == 4) | b33Var4.g(zq5VarT) | b33Var4.g(zq5VarT2);
        Object objP5 = b33Var4.P();
        if (zG || objP5 == obj) {
            objP5 = new is0(th6Var, zq5VarT4, u45Var, zq5VarT3, zq5VarT, zq5VarT2, (ek1) null);
            b33Var4.k0(objP5);
        }
        mj7.W(b33Var4, (v13) objP5, th6Var);
        return u45Var;
    }

    public static void z(Object obj, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static final dm6 z0(String str, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        Context context = (Context) b33Var.k(ch.b);
        Boolean boolL0 = sg0.l0(b33Var);
        boolean zG = b33Var.g(boolL0) | b33Var.i(context);
        Object objP = b33Var.P();
        ek1 ek1Var = null;
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = new vs4(boolL0, context, ek1Var, (byte) 20);
            b33Var.k0(objP);
        }
        mj7.W(b33Var, (v13) objP, boolL0);
        zq5 zq5VarN = m52.n(im6.c, b33Var);
        boolean z = (((i & 14) ^ 6) > 4 && b33Var.g(str)) || (i & 6) == 4;
        Object objP2 = b33Var.P();
        if (z || objP2 == zh0Var) {
            xl6 xl6Var = xl6.a;
            objP2 = xl6.f(str);
            b33Var.k0(objP2);
        }
        String str2 = (String) objP2;
        if (tt3.o0(boolL0, Boolean.TRUE)) {
            return (dm6) ((Map) zq5VarN.getValue()).get(str2);
        }
        return null;
    }

    public abstract Object O();

    public String toString() {
        switch (this.X) {
            case 5:
                return O().toString();
            default:
                return super.toString();
        }
    }
}
