package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.media.MediaDrmException;
import android.media.metrics.LogSessionId;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ww1 implements hr8, gk2, in7, x61, fn2, sn2, e43, e23, g91 {
    public /* synthetic */ ww1(Object obj) {
    }

    public static String L(int i, int i2, int i3, String str, String str2, boolean z) throws EOFException {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z2 = (i3 & 8) != 0 ? false : z;
        boolean z3 = (i3 & 16) == 0;
        boolean z4 = (i3 & 32) == 0;
        boolean z5 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 128;
            int i6 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z5) || rp8.S(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z2 || (z3 && !Q(iCharCount, length, str)))) || (iCodePointAt == 43 && z4)))) {
                tf0 tf0Var = new tf0();
                tf0Var.D0(i4, iCharCount, str);
                tf0 tf0Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z2 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z4) {
                            tf0Var.E0(z2 ? "+" : "%2B");
                        } else if (iCodePointAt2 < i6 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z5) || rp8.S(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z2 || (z3 && !Q(iCharCount, length, str)))))) {
                            if (tf0Var2 == null) {
                                tf0Var2 = new tf0();
                            }
                            tf0Var2.F0(iCodePointAt2);
                            while (!tf0Var2.l()) {
                                byte b = tf0Var2.readByte();
                                tf0Var.n0(37);
                                char[] cArr = zg3.j;
                                tf0Var.n0(cArr[((b & 255) >> 4) & 15]);
                                tf0Var.n0(cArr[b & 15]);
                            }
                        } else {
                            tf0Var.F0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 128;
                    i6 = 32;
                }
                return tf0Var.N();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static fa3 M(int i) {
        Object next;
        dg2 dg2Var = fa3.j0;
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((fa3) next).b() == i) {
                break;
            }
        }
        return (fa3) next;
    }

    public static boolean Q(int i, int i2, String str) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && zn9.r(str.charAt(i + 1)) != -1 && zn9.r(str.charAt(i3)) != -1;
    }

    public static String R(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                tf0 tf0Var = new tf0();
                tf0Var.D0(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iR = zn9.r(str.charAt(iCharCount + 1));
                        int iR2 = zn9.r(str.charAt(i4));
                        if (iR == -1 || iR2 == -1) {
                            tf0Var.F0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            tf0Var.n0((iR << 4) + iR2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        tf0Var.n0(32);
                        iCharCount++;
                    } else {
                        tf0Var.F0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return tf0Var.N();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static ArrayList S(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iB0 = rp8.b0(str, '&', i, 4);
            if (iB0 == -1) {
                iB0 = str.length();
            }
            int iB02 = rp8.b0(str, '=', i, 4);
            if (iB02 == -1 || iB02 > iB0) {
                arrayList.add(str.substring(i, iB0));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iB02));
                arrayList.add(str.substring(iB02 + 1, iB0));
            }
            i = iB0 + 1;
        }
        return arrayList;
    }

    @Override // defpackage.gk2
    public void A(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.gk2
    public ek2 C(byte[] bArr, List list, int i, HashMap map) {
        throw new IllegalStateException();
    }

    @Override // defpackage.gk2
    public int D() {
        return 1;
    }

    @Override // defpackage.fn2
    public vc9 E(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.x61
    public y61 G(jx2 jx2Var, LogSessionId logSessionId) {
        return new eq2(jx2Var);
    }

    @Override // defpackage.fn2
    public void H(ht7 ht7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.in7
    public int I(yq3 yq3Var, ut1 ut1Var, int i) {
        ut1Var.Y = 4;
        return -4;
    }

    @Override // defpackage.hr8
    public int J(jx2 jx2Var) {
        String str = jx2Var.o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        qi0.n(u06.m("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // defpackage.gk2
    public boolean K(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    public b42 N(Context context) {
        b42 b42Var;
        context.getClass();
        b42 b42Var2 = b42.l;
        if (b42Var2 != null) {
            return b42Var2;
        }
        synchronized (this) {
            b42Var = b42.l;
            if (b42Var == null) {
                Context contextA = dk1.a(context);
                contextA.getClass();
                b42Var = new b42(contextA);
                b42.l = b42Var;
            }
        }
        return b42Var;
    }

    public int O(int i) {
        return i == 7 ? 6 : 3;
    }

    public long P(yy2 yy2Var) {
        for (Throwable cause = (IOException) yy2Var.h0; cause != null; cause = cause.getCause()) {
            if ((cause instanceof m86) || (cause instanceof FileNotFoundException) || (cause instanceof sg3) || (cause instanceof uu4)) {
                return -9223372036854775807L;
            }
            if ((cause instanceof es1) && ((es1) cause).X == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((yy2Var.Y - 1) * 1000, 5000);
    }

    @Override // defpackage.sn2
    public boolean b(ly7 ly7Var) {
        return false;
    }

    @Override // defpackage.gk2
    public Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.x61
    public y61 d(jx2 jx2Var, LogSessionId logSessionId) {
        return new eq2(jx2Var);
    }

    @Override // defpackage.gk2
    public fk2 g() {
        throw new IllegalStateException();
    }

    @Override // defpackage.in7
    public boolean h() {
        return true;
    }

    @Override // defpackage.hr8
    public boolean k(jx2 jx2Var) {
        String str = jx2Var.o;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // defpackage.in7
    public int m(long j) {
        return 0;
    }

    @Override // defpackage.gk2
    public wy2 n(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.gk2
    public byte[] p() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // defpackage.fn2
    public void r() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.gk2
    public void s(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // defpackage.hr8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jr8 w(jx2 jx2Var) {
        String str = jx2Var.o;
        List list = jx2Var.r;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    eb2 eb2Var = new eb2();
                    i86 i86Var = new i86((byte[]) list.get(0));
                    int iH = i86Var.H();
                    int iH2 = i86Var.H();
                    Paint paint = new Paint();
                    eb2Var.X = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    eb2Var.Y = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    eb2Var.Z = new Canvas();
                    eb2Var.h0 = new i90(719, 575, 0, 719, 0, 575);
                    eb2Var.i0 = new ya2(0, new int[]{0, -1, -16777216, -8421505}, eb2.c(), eb2.d());
                    eb2Var.j0 = new db2(iH, iH2);
                    return eb2Var;
                case "application/pgs":
                    return new aj0((byte) 16);
                case "application/x-mp4-vtt":
                    return new pi3((byte) 1);
                case "text/vtt":
                    return new ka4((byte) 27);
                case "application/x-quicktime-tx3g":
                    return new ch9(list);
                case "text/x-ssa":
                    return new mi8(list);
                case "application/vobsub":
                    return new yv9(list);
                case "application/x-subrip":
                    return new yq8();
                case "application/ttml+xml":
                    return new ug9();
            }
        }
        qi0.n(u06.m("Unsupported MIME type: ", str));
        return null;
    }

    @Override // defpackage.gk2
    public byte[] z(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.gk2
    public void a() {
    }

    @Override // defpackage.in7
    public void i() {
    }

    @Override // defpackage.e23
    public Object apply(Object obj) {
        return obj;
    }

    @Override // defpackage.gk2
    public void q(kv1 kv1Var) {
    }

    @Override // defpackage.gk2
    public void u(byte[] bArr) {
    }
}
