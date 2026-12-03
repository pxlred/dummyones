package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.AudioDescriptor;
import android.os.Build;
import android.text.format.DateUtils;
import androidx.core.content.FileProvider;
import com.auvalys.music.feature.about.LookFileProvider;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class sd0 {
    public static final ce1 e;
    public static final ln0 k;
    public static final ln0 l;
    public static final ln0 m;
    public static volatile v2a s;
    public static hl3 t;
    public static final ek1[] a = new ek1[0];
    public static final float[] b = {154.0f, 233.0f, 312.0f};
    public static final float[] c = {158.0f, 240.0f, 184.0f};
    public static final ce1 d = new ce1(-465644769, false, new wa1(5));
    public static final ce1 f = new ce1(-1172460509, false, new ke1(10));
    public static final ce1 g = new ce1(-717035043, false, new me1(13));
    public static final ce1 h = new ce1(107813374, false, new me1(14));
    public static final short[] i = {23175, 11561, -3011, 1699, -664};
    public static final long[] j = {1000, 2000, 4000, 8000, 15000, 30000};
    public static final df5 n = new df5(24);
    public static final df5 o = new df5(25);
    public static final yi7 p = new yi7();
    public static final Object q = new Object();
    public static final nq2 r = new nq2();

    static {
        boolean z = false;
        byte b2 = 6;
        e = new ce1(1429270631, false, new ie1(b2));
        k = new ln0(b2, "NULL", z);
        l = new ln0(b2, "UNINITIALIZED", z);
        m = new ln0(b2, "DONE", z);
    }

    public static int A(int i2) {
        int i3 = i2 >> 10;
        if (i3 > 14) {
            return 2130706432;
        }
        if (i3 < -15) {
            return 0;
        }
        return w((short) B((short) (i2 - ((short) ((((short) i3) & 65535) << 10)))), (-i3) - 2);
    }

    public static int B(int i2) {
        int i3 = (int) (i2 << 4);
        return n(i3, n(i3, n(10204, i3) + 14819) + 22804) + 16383;
    }

    public static int C(int i2) {
        r("celt_ilog2() only defined for strictly positive numbers", i2 > 0);
        return j(i2) - 1;
    }

    public static int D(int i2, int[] iArr) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = iArr[i5];
            if (i3 <= i6) {
                i3 = i6;
            }
            if (i4 >= i6) {
                i4 = i6;
            }
        }
        int i7 = 0 - i4;
        return i3 > i7 ? i3 : i7;
    }

    public static int E(int i2) {
        r("celt_rcp() only defined for positive values", i2 > 0);
        int iC = C(i2);
        int iW = w(i2, iC - 15) - 32768;
        int iN = n(-15420, iW);
        int i3 = 30840 + iN;
        int iN2 = i3 - n(i3, (iN - 1928) + n(i3, iW));
        return w(iN2 - (n(iN2, (iN2 - 32768) + n(iN2, iW)) + 1), iC - 16);
    }

    public static int F(int i2) {
        int iN = n(i2 - 32768, n(r4, 6713) - 13490) + 23557;
        int iN2 = n(iN, iN);
        return n(iN, n((int) (((n(iN2, r4) + iN2) - 16384) << 1), n(r4, 12288) - 16384)) + iN;
    }

    public static int G(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 >= 1073741824) {
            return 32767;
        }
        int iC = (C(i2) >> 1) - 7;
        short sW = (short) (w(i2, iC * 2) - 32768);
        short[] sArr = i;
        return w((short) (((short) ((sW * ((short) (((short) ((((short) (((short) ((((short) (((short) ((sArr[4] * sW) >> 15)) + sArr[3])) * sW) >> 15)) + sArr[2])) * sW) >> 15)) + sArr[1]))) >> 15)) + sArr[0]), 7 - iC);
    }

    public static int H(int i2, int i3) {
        s(i3 > 0);
        return i2 / i3;
    }

    public static final void I(bq bqVar, String str, h13 h13Var) throws IOException {
        Cursor cursorW = bqVar.a().f().O().w(str);
        while (cursorW.moveToNext()) {
            try {
                h13Var.b(cursorW);
            } finally {
            }
        }
        cursorW.close();
    }

    public static final boolean J(long j2, long j3) {
        return j2 == j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object K(Context context, ArrayList arrayList, boolean z, boolean z2, fk1 fk1Var) {
        zn1 zn1Var;
        Context context2;
        boolean z3;
        ArrayList arrayList2;
        long j2;
        boolean z4;
        Object tg7Var;
        if (fk1Var instanceof zn1) {
            zn1Var = (zn1) fk1Var;
            int i2 = zn1Var.n0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zn1Var.n0 = i2 - Integer.MIN_VALUE;
            } else {
                zn1Var = new zn1(fk1Var);
            }
        }
        Object objX0 = zn1Var.m0;
        int i3 = zn1Var.n0;
        if (i3 == 0) {
            x32.R(objX0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            context2 = context;
            z3 = z;
            ao1 ao1Var = new ao1(z3, arrayList, jCurrentTimeMillis, z2, context2, null);
            zn1Var.h0 = context2;
            zn1Var.i0 = arrayList;
            zn1Var.j0 = z3;
            zn1Var.k0 = z2;
            zn1Var.l0 = jCurrentTimeMillis;
            zn1Var.n0 = 1;
            objX0 = rr5.x0(mw1Var, ao1Var, zn1Var);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
            arrayList2 = arrayList;
            j2 = jCurrentTimeMillis;
            z4 = z2;
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = zn1Var.l0;
            boolean z5 = zn1Var.k0;
            boolean z6 = zn1Var.j0;
            ArrayList arrayList3 = zn1Var.i0;
            Context context3 = zn1Var.h0;
            x32.R(objX0);
            context2 = context3;
            z4 = z5;
            j2 = j3;
            z3 = z6;
            arrayList2 = arrayList3;
        }
        File file = (File) objX0;
        String string = context2.getString(R.string.look_crash_subject);
        string.getClass();
        Object tg7Var2 = dj9.a;
        if (file != null) {
            try {
                int i4 = LookFileProvider.l0;
                Intent intentAddFlags = new Intent("android.intent.action.SEND").setType(z3 ? "application/json" : "text/plain").putExtra("android.intent.extra.STREAM", FileProvider.c(context2, i52.j(context2), file)).putExtra("android.intent.extra.SUBJECT", string).addFlags(1);
                intentAddFlags.getClass();
                Intent intentCreateChooser = Intent.createChooser(intentAddFlags, context2.getString(R.string.look_crash_chooser));
                if (!(context2 instanceof Activity)) {
                    intentCreateChooser.addFlags(268435456);
                }
                intentCreateChooser.getClass();
                context2.startActivity(intentCreateChooser);
                tg7Var = tg7Var2;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (!(tg7Var instanceof tg7)) {
                return Boolean.TRUE;
            }
        }
        if (z3) {
            return Boolean.FALSE;
        }
        try {
            p34 p34Var = tn1.a;
            TimeZone timeZone = TimeZone.getDefault();
            timeZone.getClass();
            arrayList2.getClass();
            sn1 sn1Var = new sn1(arrayList2, j2, timeZone, z4, null);
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "");
            kx7 kx7VarH = m52.H(sn1Var);
            int i5 = 0;
            while (kx7VarH.hasNext()) {
                Object next = kx7VarH.next();
                i5++;
                if (i5 > 1) {
                    sb.append((CharSequence) "");
                }
                sp8.h(sb, next, null);
            }
            sb.append((CharSequence) "");
            Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", rp8.A0(200000, sb.toString())).putExtra("android.intent.extra.SUBJECT", string);
            intentPutExtra.getClass();
            Intent intentCreateChooser2 = Intent.createChooser(intentPutExtra, context2.getString(R.string.look_crash_chooser));
            if (!(context2 instanceof Activity)) {
                intentCreateChooser2.addFlags(268435456);
            }
            intentCreateChooser2.getClass();
            context2.startActivity(intentCreateChooser2);
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        return Boolean.valueOf(!(tg7Var2 instanceof tg7));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jd7 L(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() == 0) {
            xt2 xt2Var = fm3.Y;
            return jd7.i0;
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        int iN0 = n0(byteBufferAsReadOnlyBuffer.position(), byteBufferAsReadOnlyBuffer) + 3;
        dt1.J(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        boolean z = true;
        int i3 = iN0;
        while (iN0 < byteBufferAsReadOnlyBuffer.limit()) {
            if (!z) {
                int iN02 = n0(iN0, byteBufferAsReadOnlyBuffer);
                if (iN02 == byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                i3 = iN02 + 3;
                iN0 = i3;
                z = true;
            } else {
                while (true) {
                    if (iN0 <= byteBufferAsReadOnlyBuffer.limit() - 4) {
                        int i4 = byteBufferAsReadOnlyBuffer.getInt(iN0);
                        int i5 = i4 & (-256);
                        if (i5 == 0 || i5 == 256) {
                            break;
                        }
                        int i6 = 16777215 & i4;
                        if (i6 == 0 || i6 == 1) {
                            break;
                        }
                        iN0 = (65535 & i4) == 0 ? iN0 + 2 : (i4 & 255) == 0 ? iN0 + 3 : iN0 + 4;
                    } else if (iN0 == byteBufferAsReadOnlyBuffer.limit() - 3) {
                        short s2 = byteBufferAsReadOnlyBuffer.getShort(iN0);
                        byte b2 = byteBufferAsReadOnlyBuffer.get(iN0 + 2);
                        if (s2 != 0 || (b2 != 0 && b2 != 1)) {
                            iN0 = byteBufferAsReadOnlyBuffer.limit();
                        }
                    }
                }
                iN0++;
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.position(i3);
                byteBufferDuplicate.limit((iN0 - i3) + i3);
                ByteBuffer byteBufferSlice = byteBufferDuplicate.slice();
                byteBufferSlice.getClass();
                int i7 = i2 + 1;
                int iB = yl3.b(objArrCopyOf.length, i7);
                if (iB > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
                }
                objArrCopyOf[i2] = byteBufferSlice;
                z = false;
                i2 = i7;
            }
        }
        return fm3.i(i2, objArrCopyOf);
    }

    public static final boolean M(Cursor cursor, String str) {
        Long lS = S(cursor, str);
        return (lS != null ? lS.longValue() : 0L) != 0;
    }

    public static int N(int i2, int i3) {
        int iC = C(i3) - 29;
        int iW = w(i2, iC);
        int iO = o(t(E(t(w(i3, iC), 16)), 3), iW) + ((int) (o(r0, t(iW, 2) - q(r1, r4)) << 2));
        if (iO >= 536870912) {
            return Integer.MAX_VALUE;
        }
        if (iO <= -536870912) {
            return -2147483647;
        }
        return (int) (iO << 2);
    }

    public static fm3 O(List list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            xt2 xt2Var = fm3.Y;
            return jd7.i0;
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(new az((byte) 0)).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorI = hb.i(it.next());
            if (audioDescriptorI.getStandard() == 1) {
                byte[] descriptor = audioDescriptorI.getDescriptor();
                if (descriptor.length != 3) {
                    r55.p0("AudioDescriptorUtil", "Invalid SAD length: " + descriptor.length);
                } else {
                    byte b2 = descriptor[0];
                    int i2 = (b2 & 7) + 1;
                    if (((b2 >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(ao9.q(i2)));
                    }
                }
            }
        }
        return fm3.k(treeSet);
    }

    public static final hl3 P() {
        hl3 hl3Var = t;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Bolt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(10.67f, 21.0f, 10.67f, 21.0f);
        w86VarG.e(-0.35f, 0.0f, -0.62f, -0.31f, -0.57f, -0.66f);
        w86VarG.h(11.0f, 14.0f);
        w86VarG.f(7.5f);
        w86VarG.e(-0.88f, 0.0f, -0.33f, -0.75f, -0.31f, -0.78f);
        w86VarG.e(1.26f, -2.23f, 3.15f, -5.53f, 5.65f, -9.93f);
        w86VarG.e(0.1f, -0.18f, 0.3f, -0.29f, 0.5f, -0.29f);
        w86VarG.g(0.0f);
        w86VarG.e(0.35f, 0.0f, 0.62f, 0.31f, 0.57f, 0.66f);
        w86VarG.h(13.01f, 10.0f);
        w86VarG.g(3.51f);
        w86VarG.e(0.4f, 0.0f, 0.62f, 0.19f, 0.4f, 0.66f);
        w86VarG.e(-3.29f, 5.74f, -5.2f, 9.09f, -5.75f, 10.05f);
        w86VarG.d(11.07f, 20.89f, 10.88f, 21.0f, 10.67f, 21.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        t = hl3VarD;
        return hl3VarD;
    }

    public static final zl1 Q(lj7 lj7Var, boolean z, fk1 fk1Var) {
        jd9 jd9Var = (jd9) fk1Var.z().k0(jd9.Y);
        zl1 zl1Var = jd9Var != null ? jd9Var.X : null;
        if (!lj7Var.i()) {
            ck1 ck1Var = lj7Var.a;
            if (ck1Var == null) {
                tt3.N0("coroutineScope");
                throw null;
            }
            zl1 zl1Var2 = ck1Var.X;
            if (zl1Var == null) {
                zl1Var = de2.X;
            }
            return zl1Var2.f0(zl1Var);
        }
        if (zl1Var != null) {
            ck1 ck1Var2 = lj7Var.a;
            if (ck1Var2 != null) {
                return ck1Var2.X.f0(zl1Var);
            }
            tt3.N0("coroutineScope");
            throw null;
        }
        if (z) {
            zl1 zl1Var3 = lj7Var.b;
            if (zl1Var3 != null) {
                return zl1Var3;
            }
            tt3.N0("transactionContext");
            throw null;
        }
        ck1 ck1Var3 = lj7Var.a;
        if (ck1Var3 != null) {
            return ck1Var3.X;
        }
        tt3.N0("coroutineScope");
        throw null;
    }

    public static int R(long j2) {
        int iJ = (j(j2) - 1) >> 1;
        int i2 = 1 << iJ;
        int i3 = 0;
        do {
            long j3 = ((i3 << 1) + i2) << iJ;
            if (j3 <= j2) {
                i3 += i2;
                j2 -= j3;
            }
            i2 >>= 1;
            iJ--;
        } while (iJ >= 0);
        return i3;
    }

    public static final Long S(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        Integer numValueOf = Integer.valueOf(columnIndex);
        if (columnIndex < 0 || cursor.isNull(columnIndex)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return Long.valueOf(cursor.getLong(numValueOf.intValue()));
        }
        return null;
    }

    public static py0 T(String str) {
        Integer numP;
        Object next;
        Integer numP2;
        str.getClass();
        List listR0 = rp8.r0(str, new char[]{':'});
        if (listR0.size() == 3 && (numP = zp8.P((String) listR0.get(0))) != null) {
            int iIntValue = numP.intValue();
            String str2 = (String) listR0.get(1);
            f17.Z.getClass();
            str2.getClass();
            Iterator it = f17.r0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (tt3.o0(((f17) next).name(), str2)) {
                    break;
                }
            }
            f17 f17Var = (f17) next;
            if (f17Var != null && (numP2 = zp8.P((String) listR0.get(2))) != null) {
                int iIntValue2 = numP2.intValue();
                if (iIntValue >= 0 && iIntValue < 12 && -1 <= iIntValue2 && iIntValue2 < 12) {
                    return new py0(iIntValue, f17Var, iIntValue2);
                }
            }
        }
        return null;
    }

    public static final ll5 U(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new bu2(h13Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object V(ek1 ek1Var, h13 h13Var, lj7 lj7Var, boolean z, boolean z2) {
        gr1 gr1Var;
        boolean z3;
        h13 h13Var2;
        lj7 lj7Var2;
        boolean z4;
        if (ek1Var instanceof gr1) {
            gr1Var = (gr1) ek1Var;
            int i2 = gr1Var.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gr1Var.m0 = i2 - Integer.MIN_VALUE;
            } else {
                gr1Var = new gr1(ek1Var);
            }
        }
        gr1 gr1Var2 = gr1Var;
        Object obj = gr1Var2.l0;
        int i3 = gr1Var2.m0;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(obj);
            if (lj7Var.i() && lj7Var.k() && lj7Var.j()) {
                hr1 hr1Var = new hr1(null, h13Var, lj7Var, z2, z);
                gr1Var2.m0 = 1;
                Object objL = lj7Var.l(z, hr1Var, gr1Var2);
                if (objL != jm1Var) {
                    return objL;
                }
            } else {
                z3 = z2;
                gr1Var2.h0 = lj7Var;
                gr1Var2.i0 = h13Var;
                gr1Var2.j0 = z;
                gr1Var2.k0 = z3;
                gr1Var2.m0 = 2;
                zl1 zl1VarQ = Q(lj7Var, z3, gr1Var2);
                if (zl1VarQ != jm1Var) {
                    h13Var2 = h13Var;
                    lj7Var2 = lj7Var;
                    obj = zl1VarQ;
                    z4 = z;
                }
            }
        }
        if (i3 == 1) {
            x32.R(obj);
            return obj;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z3 = gr1Var2.k0;
        boolean z5 = gr1Var2.j0;
        h13 h13Var3 = gr1Var2.i0;
        lj7 lj7Var3 = gr1Var2.h0;
        x32.R(obj);
        z4 = z5;
        h13Var2 = h13Var3;
        lj7Var2 = lj7Var3;
        fr1 fr1Var = new fr1((ek1) null, h13Var2, lj7Var2, z4, z3);
        gr1Var2.h0 = null;
        gr1Var2.i0 = null;
        gr1Var2.m0 = 3;
        Object objX0 = rr5.x0((zl1) obj, fr1Var, gr1Var2);
        return objX0 == jm1Var ? jm1Var : objX0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List W(kj6 kj6Var, List list) {
        String strH;
        kj6Var.getClass();
        list.getClass();
        String str = kj6Var.c;
        if (str != null) {
            strH = j79.h(str);
            if (strH.length() <= 0) {
                strH = null;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            di8 di8Var = (di8) obj;
            di8Var.getClass();
            Map map = j79.a;
            String str2 = kj6Var.a;
            List list2 = kj6Var.b;
            i79 i79VarJ = j79.j(str2, list2);
            String str3 = di8Var.a;
            List list3 = di8Var.b;
            i79 i79VarJ2 = j79.j(str3, list3);
            String str4 = i79VarJ.a;
            if (str4.length() != 0 && str4.equals(i79VarJ2.a) && i79VarJ.b.equals(i79VarJ2.b) && i79VarJ.c.containsAll(i79VarJ2.c) && j79.l(list2, list3)) {
                Integer num = kj6Var.d;
                Long l2 = di8Var.d;
                Integer numValueOf = l2 != null ? Integer.valueOf((int) (l2.longValue() / 1000)) : null;
                if (num != null && num.intValue() > 0 && numValueOf != null && numValueOf.intValue() > 0) {
                    if (Math.abs(num.intValue() - numValueOf.intValue()) > (kj6Var.e ? 90 : 30)) {
                    }
                }
                arrayList.add(obj);
            }
        }
        return i81.k1(arrayList, eh9.c0(new w5(strH, (byte) 25), new t0(kj6Var, (byte) 19)));
    }

    public static String X(kj6 kj6Var) {
        int i2;
        kj6Var.getClass();
        Map map = j79.a;
        i79 i79VarJ = j79.j(kj6Var.a, kj6Var.b);
        List listY = r55.Y(i79VarJ.a);
        HashSet hashSet = i79VarJ.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!zp8.N((String) next, "part", false)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayListB1 = i81.b1(listY, arrayList);
        Map map2 = j79.a;
        ArrayList arrayListB12 = i81.b1(arrayListB1, r55.Y(j79.e(kj6Var.a())));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListB12.size();
        while (i2 < size) {
            Object obj = arrayListB12.get(i2);
            i2++;
            if (!rp8.e0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        String strQ0 = i81.Q0(arrayList2, " ", null, null, null, 62);
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strQ0).replaceAll(" ");
        strReplaceAll.getClass();
        return rp8.A0(200, rp8.D0(strReplaceAll).toString());
    }

    public static final ll5 Y(v13 v13Var) {
        return new y39(v13Var);
    }

    public static int Z(int i2) {
        if (i2 == 0) {
            return 32;
        }
        return 32 - j(i2);
    }

    public static final void a(boolean z, final f13 f13Var, lf1 lf1Var, final int i2, final int i3) {
        final boolean z2;
        int i4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-361453782);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            z2 = z;
        } else if ((i2 & 6) == 0) {
            z2 = z;
            i4 = (b33Var.h(z2) ? 4 : 2) | i2;
        } else {
            z2 = z;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            boolean z3 = i5 != 0 ? true : z2;
            Object objA = nv4.a(b33Var);
            if (objA == null) {
                b33Var.b0(535274673);
                objA = ov4.a(b33Var);
            } else {
                b33Var.b0(535271790);
            }
            b33Var.q(false);
            if (objA == null) {
                qi0.p("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zG = b33Var.g(objA);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zG || objP == obj) {
                st5 st5Var = objA instanceof st5 ? (st5) objA : null;
                aj0 aj0VarA = st5Var != null ? st5Var.a() : null;
                tz5 tz5Var = objA instanceof tz5 ? (tz5) objA : null;
                objP = new b80(aj0VarA, tz5Var != null ? tz5Var.b() : null);
                b33Var.k0(objP);
            }
            Object obj2 = (b80) objP;
            long j2 = b33Var.U;
            boolean zG2 = b33Var.g(obj2) | b33Var.f(j2);
            Object objP2 = b33Var.P();
            Object obj3 = objP2;
            if (zG2 || objP2 == obj) {
                pe1 pe1Var = new pe1(new c80(j2, objA));
                pe1Var.c = new gs0((byte) 24);
                b33Var.k0(pe1Var);
                obj3 = pe1Var;
            }
            Object obj4 = (pe1) obj3;
            b33Var.b0(-585307852);
            boolean zI = b33Var.i(obj4) | ((i4 & 112) == 32);
            Object objP3 = b33Var.P();
            if (zI || objP3 == obj) {
                objP3 = new r4(obj4, f13Var, (byte) 10);
                b33Var.k0(objP3);
            }
            mj7.e0((f13) objP3, b33Var);
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i6 = i4 & 14;
            boolean zI2 = (i6 == 4) | b33Var.i(obj4);
            Object objP4 = b33Var.P();
            if (zI2 || objP4 == obj) {
                objP4 = new e60(obj4, z3, (byte) 1);
                b33Var.k0(objP4);
            }
            f72.g(boolValueOf, obj4, null, (h13) objP4, b33Var, i6);
            boolean zI3 = b33Var.i(obj2) | b33Var.i(obj4);
            Object objP5 = b33Var.P();
            if (zI3 || objP5 == obj) {
                objP5 = new p70(obj2, obj4, (byte) 1);
                b33Var.k0(objP5);
            }
            mj7.S(obj2, obj4, (h13) objP5, b33Var);
            b33Var.q(false);
            z2 = z3;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: d80
                @Override // defpackage.v13
                public final Object l(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    sd0.a(z2, f13Var, (lf1) obj5, iT0, i3 ? 1 : 0);
                    return dj9.a;
                }
            };
        }
    }

    public static int a0(int i2, int i3) {
        s(i2 != 0);
        s(i3 > 0);
        int iZ = Z(i2 > 0 ? i2 : -i2) - 1;
        int i4 = i2 << iZ;
        int i5 = 536870911 / ((short) (i4 >> 16));
        int iJ0 = (536870912 - j0(i4, i5)) << 3;
        int iC0 = c0(j0(iJ0, i5) + (i5 << 16), iJ0, d0(i5, 16));
        int i6 = (61 - iZ) - i3;
        if (i6 <= 0) {
            int i7 = -i6;
            return b0(iC0, Integer.MIN_VALUE >> i7, Integer.MAX_VALUE >> i7) << i7;
        }
        if (i6 < 32) {
            return iC0 >> i6;
        }
        return 0;
    }

    public static long b(long j2) {
        return ((int) j2) & 4294967295L;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b0(int i2, int i3, int i4) {
        if (i3 > i4) {
            if (i2 <= i3) {
                return i2 < i4 ? i4 : i2;
            }
            return i3;
        }
        if (i2 <= i4) {
            if (i2 < i3) {
                return i3;
            }
        }
    }

    public static final void c(String str, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1880204764);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.j0(l68.f(il5.b, 1.0f), 32.0f, 160.0f, 32.0f, 0.0f, 8), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).d, b33Var, i3 & 14, 0, 130040);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 1, i2, str);
        }
    }

    public static int c0(int i2, int i3, int i4) {
        int i5 = (i3 * i4) + i2;
        s(((long) i5) == (((long) i3) * ((long) i4)) + ((long) i2));
        return i5;
    }

    public static final void d(wp7 wp7Var, lf1 lf1Var, int i2) {
        byte b2;
        vo1 vo1Var;
        im1 im1Var;
        Object obj;
        String str;
        String str2;
        ne1 ne1Var;
        Context context;
        int i3;
        zq5 zq5Var;
        zq5 zq5Var2;
        boolean z;
        boolean z2;
        zq5 zq5Var3;
        int i4;
        vo1 vo1Var2;
        Object next;
        wp7 wp7Var2 = wp7Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(463079929);
        int i5 = i2 | (b33Var.i(wp7Var2) ? 4 : 2);
        if (b33Var.S(i5 & 1, (i5 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Context context2 = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var2 = (im1) objP;
            String str3 = (String) wp7Var2.d.get("id");
            Long lQ = str3 != null ? zp8.Q(str3) : null;
            if (lQ != null) {
                long jLongValue = lQ.longValue();
                List list = (List) bo1.a.getValue();
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (((vo1) next).a == jLongValue) {
                                break;
                            }
                        }
                    }
                    vo1Var2 = (vo1) next;
                } else {
                    vo1Var2 = null;
                }
                vo1Var = vo1Var2;
            } else {
                vo1Var = null;
            }
            Object objP2 = b33Var.P();
            if (objP2 == obj2) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var.k0(objP2);
            }
            zq5 zq5Var4 = (zq5) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj2) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var5 = (zq5) objP3;
            mp2 mp2Var = l68.c;
            long j2 = k76Var.a;
            bf3 bf3Var = oz.z;
            ll5 ll5VarH = bi1.h(mp2Var, j2, bf3Var);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var2 = t.O0;
            nl8.B(b33Var, ne1Var2, b85VarC);
            ne1 ne1Var3 = t.N0;
            nl8.B(b33Var, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            nl8.B(b33Var, ne1Var4, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var5 = t.M0;
            nl8.B(b33Var, ne1Var5, ll5VarB);
            if (vo1Var == null) {
                b33Var.b0(-1634519071);
                c(un9.i(R.string.crash_admin_gone, b33Var), b33Var, 0);
                b33Var.q(false);
                zq5Var = zq5Var4;
                z = false;
                zq5Var2 = zq5Var5;
                im1Var = im1Var2;
                obj = obj2;
                context = context2;
                i3 = R.string.crash_admin_delete;
            } else {
                String str4 = vo1Var.g;
                int i6 = vo1Var.b;
                b33Var.b0(-1634368008);
                ll5 ll5VarI0 = rr5.i0(st3.N(mp2Var, st3.E(b33Var), false, 14), 20.0f, sp8.y(b33Var) + 8.0f + 0.0f, 20.0f, wp7Var.h.a() + 16.0f + 0.0f);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarI0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var2, ka1VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var4, b33Var);
                nl8.B(b33Var, ne1Var5, ll5VarB2);
                String strValueOf = vo1Var.c;
                if (strValueOf.length() == 0) {
                    strValueOf = String.valueOf(i6);
                }
                rb2 rb2Var = i89.b;
                im1Var = im1Var2;
                obj = obj2;
                z69.b(((Object) strValueOf) + " (" + i6 + ")", null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).b, b33Var, 0, 0, 131066);
                int i7 = vo1Var.i;
                String strH = un9.h(R.plurals.crash_admin_times, i7, new Object[]{Integer.valueOf(i7)}, b33Var);
                b89 b89Var = ((dh9) b33Var.k(rb2Var)).e;
                long j3 = k76Var.h;
                il5 il5Var = il5.b;
                z69.b(strH, rr5.j0(il5Var, 0.0f, 2.0f, 0.0f, 0.0f, 13), j3, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 48, 0, 131064);
                String strK = wl1.k(12.0f, R.string.crash_admin_devices, b33Var, b33Var, il5Var);
                ArrayList arrayList = vo1Var.l;
                boolean zIsEmpty = arrayList.isEmpty();
                Collection collectionY = arrayList;
                if (zIsEmpty) {
                    collectionY = r55.Y(vo1Var.f + "|" + vo1Var.e);
                }
                Collection collection = collectionY;
                Object objP4 = b33Var.P();
                if (objP4 == obj) {
                    objP4 = new nj1((byte) 13);
                    b33Var.k0(objP4);
                }
                l(strK, i81.Q0(collection, "\n", null, null, (h13) objP4, 30), b33Var, 0);
                if (str4.length() > 0) {
                    b33Var.b0(-2046183689);
                    l(un9.i(R.string.crash_admin_thread, b33Var), str4, b33Var, 0);
                } else {
                    b33Var.b0(992874665);
                }
                b33Var.q(false);
                String strI = un9.i(R.string.crash_admin_first, b33Var);
                long j4 = vo1Var.j;
                if (j4 <= 0) {
                    str = "";
                } else {
                    str = DateFormat.getDateTimeInstance(2, 3).format(new Date(j4));
                    str.getClass();
                }
                l(strI, str, b33Var, 0);
                String strI2 = un9.i(R.string.crash_admin_last, b33Var);
                long j5 = vo1Var.k;
                if (j5 <= 0) {
                    str2 = "";
                } else {
                    str2 = DateFormat.getDateTimeInstance(2, 3).format(new Date(j5));
                    str2.getClass();
                }
                l(strI2, str2, b33Var, 0);
                ll5 ll5VarF0 = rr5.f0(st3.G(bi1.h(rr5.B(wl1.h(il5Var, 12.0f, b33Var, il5Var, 1.0f), hk7.b(16.0f)), k76Var.b, bf3Var), st3.E(b33Var), true, false), 12.0f);
                b85 b85VarC2 = de0.c(nb0Var, false);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var2, b85VarC2);
                nl8.B(b33Var, ne1Var3, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var4, b33Var);
                ne1 ne1Var6 = ne1Var5;
                nl8.B(b33Var, ne1Var6, ll5VarB3);
                p34 p34Var = tn1.a;
                String string = vo1Var.h;
                if (string.length() <= 300) {
                    ne1Var = ne1Var6;
                } else {
                    nj1 nj1Var = new nj1((byte) 9);
                    if ((30 & 32) != 0) {
                        nj1Var = null;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) "");
                    gj4 gj4Var = new gj4(string);
                    int i8 = 0;
                    while (gj4Var.hasNext()) {
                        Object next2 = gj4Var.next();
                        ne1 ne1Var7 = ne1Var6;
                        int i9 = i8 + 1;
                        if (i9 > 1) {
                            sb.append((CharSequence) "\n");
                        }
                        sp8.h(sb, next2, nj1Var);
                        i8 = i9;
                        ne1Var6 = ne1Var7;
                    }
                    ne1Var = ne1Var6;
                    sb.append((CharSequence) "");
                    string = sb.toString();
                }
                String str5 = string;
                ne1 ne1Var8 = ne1Var;
                z69.b(str5, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).j, 0L, hk8.h(11), null, null, aw2.Z, null, 0L, null, 0, hk8.h(15), null, 0, 16646109), b33Var, 0, 3072, 122874);
                b33Var = b33Var;
                wl1.v(b33Var, true, il5Var, 16.0f, b33Var);
                el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, 0);
                int iHashCode4 = Long.hashCode(b33Var.U);
                sb6 sb6VarM4 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, il5Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var2, el7VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM4);
                fo0.t(iHashCode4, b33Var, ne1Var4, b33Var);
                nl8.B(b33Var, ne1Var8, ll5VarB4);
                String strI3 = un9.i(R.string.crash_admin_copy, b33Var);
                context = context2;
                boolean zI = b33Var.i(context) | b33Var.i(vo1Var);
                Object objP5 = b33Var.P();
                if (zI || objP5 == obj) {
                    objP5 = new r4(context, vo1Var, (byte) 28);
                    b33Var.k0(objP5);
                }
                n62.e(strI3, null, null, 0.0f, (f13) objP5, b33Var, 0, 30);
                i3 = R.string.crash_admin_delete;
                String strN = fo0.n(8.0f, R.string.crash_admin_delete, b33Var, b33Var, il5Var);
                Object objP6 = b33Var.P();
                if (objP6 == obj) {
                    zq5Var = zq5Var4;
                    zq5Var2 = zq5Var5;
                    objP6 = new q71(zq5Var2, zq5Var, (byte) 3);
                    b33Var.k0(objP6);
                } else {
                    zq5Var = zq5Var4;
                    zq5Var2 = zq5Var5;
                }
                n62.e(strN, null, null, 0.0f, (f13) objP6, b33Var, 196608, 30);
                z = false;
                u06.w(b33Var, true, true, false);
            }
            String strI4 = un9.i(R.string.crash_admin_title, b33Var);
            yq yqVar = wp7Var.f;
            Object objP7 = b33Var.P();
            if (objP7 == obj) {
                objP7 = new un1((byte) 2);
                b33Var.k0(objP7);
            }
            b33 b33Var2 = b33Var;
            sp8.e(strI4, yqVar, (f13) objP7, null, null, null, false, false, null, null, b33Var2, 3078, 0, 1016);
            b33Var = b33Var2;
            boolean z4 = true;
            b33Var.q(true);
            if (!((Boolean) zq5Var.getValue()).booleanValue() || vo1Var == null) {
                wp7Var2 = wp7Var;
                b2 = 14;
                b33Var.b0(182976713);
                b33Var.q(z);
            } else {
                b33Var.b0(182133916);
                String strI5 = un9.i(R.string.crash_admin_delete_question, b33Var);
                im1 im1Var3 = im1Var;
                boolean zI2 = b33Var.i(im1Var3);
                if ((i5 & 14) != 4 && !b33Var.i(wp7Var)) {
                    z4 = z;
                }
                boolean zI3 = zI2 | z4 | b33Var.i(vo1Var) | b33Var.i(context);
                Object objP8 = b33Var.P();
                if (zI3 || objP8 == obj) {
                    z2 = z;
                    zq5Var3 = zq5Var;
                    wp7Var2 = wp7Var;
                    i4 = i3;
                    qh qhVar = new qh((Object) im1Var3, (Object) zq5Var2, (Object) wp7Var2, (Object) vo1Var, (Object) context, (byte) 5);
                    b33Var.k0(qhVar);
                    objP8 = qhVar;
                } else {
                    i4 = i3;
                    z2 = z;
                    zq5Var3 = zq5Var;
                    wp7Var2 = wp7Var;
                }
                f13 f13Var = (f13) objP8;
                Object objP9 = b33Var.P();
                if (objP9 == obj) {
                    objP9 = new za0(zq5Var3, (byte) 21);
                    b33Var.k0(objP9);
                }
                b2 = 14;
                s22.d(null, strI5, f13Var, (f13) objP9, un9.i(i4, b33Var), null, true, b33Var, 1575942, 160);
                b33Var = b33Var;
                b33Var.q(z2);
            }
        } else {
            b2 = 14;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, b2);
        }
    }

    public static int d0(int i2, int i3) {
        return i3 == 1 ? (i2 >> 1) + (i2 & 1) : ((i2 >> (i3 - 1)) + 1) >> 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        Boolean bool;
        Object xn1Var;
        zq5 zq5Var;
        wp7 wp7Var2;
        Object obj;
        Context context;
        k76 k76Var;
        byte b2;
        b33 b33Var2;
        Object obj2;
        b86 b86Var;
        zq5 zq5Var2;
        boolean z;
        Object obj3;
        Context context2;
        zq5 zq5Var3;
        byte b3;
        Object aaVar;
        wp7 wp7Var3 = wp7Var;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1901563508);
        int i3 = (b33Var3.i(wp7Var3) ? 4 : 2) | i2;
        if (b33Var3.S(i3 & 1, (i3 & 3) != 2)) {
            final bq bqVar = wp7Var3.a;
            k76 k76Var2 = (k76) b33Var3.k(i89.a);
            Object objP = b33Var3.P();
            Object obj4 = kf1.a;
            if (objP == obj4) {
                objP = mj7.s0(b33Var3);
                b33Var3.k0(objP);
            }
            final im1 im1Var = (im1) objP;
            zq5 zq5VarN = m52.n(fb8.d, b33Var3);
            Object objP2 = b33Var3.P();
            ek1 ek1Var = null;
            if (objP2 == obj4) {
                objP2 = n62.N(null);
                b33Var3.k0(objP2);
            }
            zq5 zq5Var4 = (zq5) objP2;
            Object objP3 = b33Var3.P();
            if (objP3 == obj4) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var3.k0(objP3);
            }
            zq5 zq5Var5 = (zq5) objP3;
            Object objP4 = b33Var3.P();
            if (objP4 == obj4) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var3.k0(objP4);
            }
            zq5 zq5Var6 = (zq5) objP4;
            Object objP5 = b33Var3.P();
            if (objP5 == obj4) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var3.k0(objP5);
            }
            final zq5 zq5Var7 = (zq5) objP5;
            Object objP6 = b33Var3.P();
            if (objP6 == obj4) {
                objP6 = fo0.i(0, b33Var3);
            }
            final b86 b86Var2 = (b86) objP6;
            Object objP7 = b33Var3.P();
            if (objP7 == obj4) {
                objP7 = n62.N(null);
                b33Var3.k0(objP7);
            }
            final zq5 zq5Var8 = (zq5) objP7;
            Context context3 = (Context) b33Var3.k(ch.b);
            List list = (List) bo1.a.getValue();
            hb8 hb8Var = (hb8) zq5VarN.getValue();
            Boolean boolValueOf = hb8Var != null ? Boolean.valueOf(hb8Var.a()) : null;
            boolean zG = b33Var3.g(zq5VarN) | b33Var3.i(bqVar);
            Object objP8 = b33Var3.P();
            if (zG || objP8 == obj4) {
                bool = boolValueOf;
                xn1Var = new xn1(bqVar, zq5VarN, zq5Var4, ek1Var, (byte) 0);
                zq5Var = zq5VarN;
                b33Var3.k0(xn1Var);
            } else {
                Boolean bool2 = boolValueOf;
                xn1Var = objP8;
                bool = bool2;
                zq5Var = zq5VarN;
            }
            mj7.W(b33Var3, (v13) xn1Var, bool);
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, k76Var2.a, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarH);
            ff1.l.getClass();
            b33Var3.e0();
            boolean z2 = b33Var3.T;
            f13 f13Var = p74.W0;
            if (z2) {
                b33Var3.l(f13Var);
            } else {
                b33Var3.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var3, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var3, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var3, ne1Var3, numValueOf);
            nl8.y(b33Var3);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var3, ne1Var4, ll5VarB);
            hb8 hb8Var2 = (hb8) zq5Var.getValue();
            if (hb8Var2 == null || !hb8Var2.a()) {
                wp7Var2 = wp7Var3;
                obj = obj4;
                context = context3;
                k76Var = k76Var2;
                b2 = 0;
                b33Var3.b0(421365825);
                c(un9.i(R.string.crash_admin_forbidden, b33Var3), b33Var3, 0);
                b33Var3.q(false);
                b33Var2 = b33Var3;
            } else {
                if (list != null || ((Integer) zq5Var4.getValue()) == null) {
                    if (list == null) {
                        b33Var3.b0(421371420);
                        b85 b85VarC2 = de0.c(t.n0, false);
                        int iHashCode2 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM2 = b33Var3.m();
                        ll5 ll5VarB2 = bi1.B(b33Var3, mp2Var);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(f13Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var, b85VarC2);
                        nl8.B(b33Var3, ne1Var2, sb6VarM2);
                        fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                        nl8.B(b33Var3, ne1Var4, ll5VarB2);
                        b3 = 0;
                        r55.g(null, b33Var3, 0);
                        b33Var3.q(true);
                        b33Var3.q(false);
                    } else {
                        b3 = 0;
                        if (list.isEmpty()) {
                            b33Var3.b0(421375165);
                            c(un9.i(R.string.crash_admin_empty, b33Var3), b33Var3, 0);
                            b33Var3.q(false);
                        } else {
                            b33Var3.b0(421379931);
                            z46 z46VarJ = rr5.j(0.0f, sp8.y(b33Var3) + 8.0f + 0.0f, 0.0f, wp7Var3.h.a() + 16.0f + 0.0f, 5);
                            boolean zI = b33Var3.i(list) | ((i3 & 14) == 4 || b33Var3.i(wp7Var3)) | b33Var3.i(im1Var) | b33Var3.i(bqVar);
                            Object objP9 = b33Var3.P();
                            if (zI || objP9 == obj4) {
                                aaVar = new aa((Object) list, (Object) wp7Var3, (Object) im1Var, (Object) bqVar, (Object) zq5Var5, (byte) 2);
                                wp7Var2 = wp7Var3;
                                b33Var3.k0(aaVar);
                            } else {
                                aaVar = objP9;
                                wp7Var2 = wp7Var3;
                            }
                            h13 h13Var = (h13) aaVar;
                            obj = obj4;
                            context = context3;
                            b2 = 0;
                            k76Var = k76Var2;
                            e32.b(mp2Var, null, z46VarJ, false, null, null, null, false, null, h13Var, b33Var3, 6, 506);
                            b33 b33Var4 = b33Var3;
                            b33Var4.q(false);
                            b33Var2 = b33Var4;
                        }
                    }
                    wp7Var2 = wp7Var3;
                    b2 = b3;
                } else {
                    b33Var3.b0(421369227);
                    Integer num = (Integer) zq5Var4.getValue();
                    num.getClass();
                    c(un9.i(num.intValue(), b33Var3), b33Var3, 0);
                    b33Var3.q(false);
                    b2 = 0;
                    wp7Var2 = wp7Var3;
                }
                obj = obj4;
                context = context3;
                k76Var = k76Var2;
                b33Var2 = b33Var3;
            }
            String strI = un9.i(R.string.crash_admin_title, b33Var2);
            yq yqVar = wp7Var2.f;
            Object objP10 = b33Var2.P();
            if (objP10 == obj) {
                objP10 = new un1(b2);
                b33Var2.k0(objP10);
            }
            b33 b33Var5 = b33Var2;
            sp8.e(strI, yqVar, (f13) objP10, null, null, null, false, false, null, rw.Y(803354577, new la4((Object) k76Var, zq5Var, zq5Var7, (pj8) zq5Var6, (byte) 5), b33Var2), b33Var5, 3078, 6, 504);
            b33 b33Var6 = b33Var5;
            byte b4 = 1;
            b33Var6.q(true);
            if (((Boolean) zq5Var6.getValue()).booleanValue()) {
                b33Var6.b0(1145036088);
                String strI2 = un9.i(R.string.crash_admin_export, b33Var6);
                String strI3 = un9.i(R.string.crash_admin_export_txt, b33Var6);
                boolean zI2 = b33Var6.i(im1Var) | b33Var6.i(bqVar) | b33Var6.i(context);
                Object objP11 = b33Var6.P();
                if (zI2 || objP11 == obj) {
                    final byte b5 = 0;
                    final Context context4 = context;
                    obj3 = new f13() { // from class: vn1
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b6 = b5;
                            dj9 dj9Var = dj9.a;
                            switch (b6) {
                                case 0:
                                    sd0.f(im1Var, zq5Var7, b86Var2, context4, bqVar, zq5Var8, false);
                                    break;
                                default:
                                    sd0.f(im1Var, zq5Var7, b86Var2, context4, bqVar, zq5Var8, true);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zq5Var7 = zq5Var7;
                    b86Var = b86Var2;
                    context2 = context4;
                    zq5Var3 = zq5Var8;
                    b33Var6.k0(obj3);
                } else {
                    context2 = context;
                    obj3 = objP11;
                    b86Var = b86Var2;
                    zq5Var3 = zq5Var8;
                }
                h38 h38Var = new h38(strI3, null, false, null, (f13) obj3, 62);
                String strI4 = un9.i(R.string.crash_admin_export_json, b33Var6);
                boolean zI3 = b33Var6.i(im1Var) | b33Var6.i(bqVar) | b33Var6.i(context2);
                Object objP12 = b33Var6.P();
                if (zI3 || objP12 == obj) {
                    final zq5 zq5Var9 = zq5Var7;
                    final byte b6 = 1;
                    final zq5 zq5Var10 = zq5Var3;
                    final Context context5 = context2;
                    final b86 b86Var3 = b86Var;
                    Object obj5 = new f13() { // from class: vn1
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b62 = b6;
                            dj9 dj9Var = dj9.a;
                            switch (b62) {
                                case 0:
                                    sd0.f(im1Var, zq5Var9, b86Var3, context5, bqVar, zq5Var10, false);
                                    break;
                                default:
                                    sd0.f(im1Var, zq5Var9, b86Var3, context5, bqVar, zq5Var10, true);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zq5Var7 = zq5Var9;
                    zq5Var2 = zq5Var10;
                    b33Var6.k0(obj5);
                    objP12 = obj5;
                } else {
                    zq5Var2 = zq5Var3;
                }
                List listZ = r55.Z(h38Var, new h38(strI4, null, false, null, (f13) objP12, 62));
                Object objP13 = b33Var6.P();
                if (objP13 == obj) {
                    objP13 = new za0(zq5Var6, (byte) 19);
                    b33Var6.k0(objP13);
                }
                obj2 = obj;
                z = false;
                n62.c(strI2, listZ, (f13) objP13, null, b33Var6, 3120, 16);
                b33Var6.q(false);
            } else {
                obj2 = obj;
                boolean z3 = b2;
                b86Var = b86Var2;
                zq5Var2 = zq5Var8;
                b33Var6.b0(1145433942);
                b33Var6.q(z3);
                z = z3;
            }
            if (((Boolean) zq5Var7.getValue()).booleanValue()) {
                b33Var6.b0(1145466089);
                String strI5 = un9.i(R.string.crash_admin_export_preparing, b33Var6);
                String strI6 = un9.i(R.string.look_cancel, b33Var6);
                Object objP14 = b33Var6.P();
                if (objP14 == obj2) {
                    objP14 = new za0(zq5Var2, (byte) 20);
                    b33Var6.k0(objP14);
                }
                List listY = r55.Y(new d22(strI6, false, false, (f13) objP14, 62));
                Object objP15 = b33Var6.P();
                if (objP15 == obj2) {
                    objP15 = new un1(b4);
                    b33Var6.k0(objP15);
                }
                wp7Var3 = wp7Var;
                a52.a(strI5, null, listY, (f13) objP15, un9.h(R.plurals.crash_admin_export_progress, b86Var.h(), new Object[]{Integer.valueOf(b86Var.h())}, b33Var6), false, b33Var6, 3120, 80);
                b33Var6.q(z);
                b33Var = b33Var6;
            } else {
                wp7Var3 = wp7Var;
                b33Var6.b0(1145847606);
                b33Var6.q(z);
                b33Var = b33Var6;
            }
        } else {
            b33Var3.V();
            b33Var = b33Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var3, i2, (byte) 13);
        }
    }

    public static long e0(int i2, long j2) {
        return i2 == 1 ? (j2 >> 1) + (j2 & 1) : ((j2 >> (i2 - 1)) + 1) >> 1;
    }

    public static final void f(im1 im1Var, zq5 zq5Var, b86 b86Var, Context context, bq bqVar, zq5 zq5Var2, boolean z) {
        if (((Boolean) zq5Var.getValue()).booleanValue()) {
            return;
        }
        zq5Var.setValue(Boolean.TRUE);
        b86Var.i(0);
        zq5Var2.setValue(rr5.Y(im1Var, null, null, new ld(context, z, bqVar, b86Var, zq5Var, null), 3));
    }

    public static int f0(int i2) {
        if (i2 > 32767) {
            return 32767;
        }
        if (i2 < -32768) {
            return -32768;
        }
        return i2;
    }

    public static final void g(vo1 vo1Var, f13 f13Var, lf1 lf1Var, int i2) {
        Object next;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1680279504);
        int i3 = i2 | (b33Var.i(vo1Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(rw.D(bi1.h(rr5.B(k02.N(l68.f(rr5.g0(il5Var, 20.0f, 6.0f), 1.0f), aq5Var, 0.0f, 0.0f, b33Var, 54, 6), hk7.b(16.0f)), k76Var.b, oz.z), aq5Var, f13Var, null), 16.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            String strValueOf = vo1Var.c;
            if (strValueOf.length() == 0) {
                strValueOf = String.valueOf(vo1Var.b);
            }
            rb2 rb2Var = i89.b;
            z69.b(strValueOf, new e84(1.0f, true), k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).i, b33Var, 0, 24960, 110584);
            int i4 = vo1Var.i;
            z69.b(un9.h(R.plurals.crash_admin_times, i4, new Object[]{Integer.valueOf(i4)}, b33Var), null, k76Var.h, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 0, 131066);
            b33Var.q(true);
            int size = vo1Var.l.size() - 1;
            if (size < 0) {
                size = 0;
            }
            z69.b(vo1Var.f.concat(size > 0 ? u06.k(size, " +") : ""), rr5.j0(il5Var, 0.0f, 2.0f, 0.0f, 0.0f, 13), k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 48, 24960, 110584);
            long j2 = vo1Var.k;
            z69.b(j2 <= 0 ? "" : DateUtils.getRelativeTimeSpanString(j2, System.currentTimeMillis(), 60000L).toString(), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 0, 131066);
            gj4 gj4Var = new gj4(vo1Var.h);
            while (true) {
                if (!gj4Var.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = gj4Var.next();
                    if (!rp8.e0((String) next)) {
                        break;
                    }
                }
            }
            String str = (String) next;
            String string = str != null ? rp8.D0(str).toString() : null;
            z69.b(string == null ? "" : string, rr5.j0(il5Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), k76Var.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, hk8.h(11), null, null, aw2.Z, null, 0L, null, 0, hk8.h(15), null, 0, 16646109), b33Var, 48, 24960, 110584);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i(vo1Var, f13Var, i2, (byte) 24);
        }
    }

    public static int g0(int i2, int i3, int i4) {
        return (((short) i3) * ((short) i4)) + i2;
    }

    public static final void h(iy5 iy5Var, ll5 ll5Var, long j2, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1776202187);
        int i4 = (b33Var.g(iy5Var) ? 4 : 2) | i2 | (b33Var.g(ll5Var) ? 32 : 16) | 128;
        if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                i3 = i4 & (-897);
                j2 = 9205357640488583168L;
            } else {
                b33Var.V();
                i3 = i4 & (-897);
            }
            b33Var.r();
            int i5 = i3 & 14;
            boolean z = i5 == 4;
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new t0(iy5Var, (byte) 8);
                b33Var.k0(objP);
            }
            rr5.d(iy5Var, t.k0, rw.Y(-1653527038, new jh(j2, nw7.b(ll5Var, false, (h13) objP)), b33Var), b33Var, i5 | 432);
        } else {
            b33Var.V();
        }
        long j3 = j2;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kh(iy5Var, ll5Var, j3, i2, (byte) 0);
        }
    }

    public static int h0(int i2, int i3, int i4) {
        return (int) (i2 + (((short) i3) * ((short) i4)));
    }

    public static final void i(int i2, int i3, lf1 lf1Var, ll5 ll5Var) {
        int i4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(694251107);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        }
        byte b2 = 1;
        if (b33Var.S(i4 & 1, (i4 & 3) != 2)) {
            if (i5 != 0) {
                ll5Var = il5.b;
            }
            d6.j(b33Var, y06.L(l68.n(ll5Var, 20.710678f, 25.0f), new y5(((t79) b33Var.k(u79.a)).a, b2)));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh(i2, i3, ll5Var);
        }
    }

    public static int i0(int i2, int i3) {
        return (int) ((i2 * i3) >> 32);
    }

    public static int j(long j2) {
        if (j2 == 0) {
            return 1;
        }
        long j3 = j2 | (j2 >> 1);
        long j4 = j3 | (j3 >> 2);
        long j5 = j4 | (j4 >> 4);
        long j6 = j5 | (j5 >> 8);
        long j7 = j6 | (j6 >> 16);
        long j8 = j7 - ((j7 >> 1) & 1431655765);
        long j9 = ((j8 >> 2) & 858993459) + (j8 & 858993459);
        long j10 = ((j9 >> 4) + j9) & 252645135;
        long j11 = j10 + (j10 >> 8);
        return (int) ((j11 + (j11 >> 16)) & 63);
    }

    public static int j0(int i2, int i3) {
        return (int) ((i2 * ((short) i3)) >> 16);
    }

    public static int k(int i2, int i3) {
        return ((((short) i2) * ((short) i3)) + 16384) >> 15;
    }

    public static int k0(int i2, int i3) {
        return c0(j0(i2, i3), i2, d0(i3, 16));
    }

    public static final void l(String str, String str2, lf1 lf1Var, int i2) {
        String str3;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2028738801);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2) | (b33Var2.g(str2) ? 32 : 16);
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(il5Var, 0.0f, 2.0f, 1);
            el7 el7VarA = cl7.a(rw.c, t.s0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, el7VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            rb2 rb2Var = i89.b;
            z69.b(str, l68.o(il5Var, 72.0f), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).j, b33Var2, (i3 & 14) | 48, 0, 131064);
            str3 = str2;
            z69.b(str3, new e84(1.0f, true), k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).j, b33Var2, (i3 >> 3) & 14, 0, 131064);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            str3 = str2;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wn1(str, i2, str3);
        }
    }

    public static int l0(int i2) {
        if (i2 <= 0) {
            return 0;
        }
        int iZ = Z(i2);
        int i3 = 24 - iZ;
        int i4 = 0 - i3;
        if (i3 != 0) {
            i2 = i3 < 0 ? (i2 >> (32 - i4)) | (i2 << i4) : (i2 >> i3) | (i2 << (32 - i3));
        }
        int i5 = i2 & 127;
        int i6 = ((iZ & 1) != 0 ? 32768 : 46214) >> (iZ >> 1);
        return j0(i6, 213 * ((short) i5)) + i6;
    }

    public static int m(int i2, int i3) {
        return ((i2 * i3) + 16384) >> 15;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m0(int i2, int i3) {
        int i4;
        int i5 = i2 - i3;
        long j2 = i2 - i3;
        if ((j2 & (-2147483648L)) == 0) {
            i4 = ((i2 & (i3 ^ Integer.MIN_VALUE)) & Integer.MIN_VALUE) != 0 ? Integer.MIN_VALUE : i5;
        } else if (((i2 ^ Integer.MIN_VALUE) & i3 & Integer.MIN_VALUE) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        s(i4 == (j2 <= 2147483647L ? (j2 > (-2147483648L) ? 1 : (j2 == (-2147483648L) ? 0 : -1)) < 0 ? Integer.MIN_VALUE : (int) j2 : Integer.MAX_VALUE));
        s(i5 == i4);
        return i5;
    }

    public static int n(int i2, int i3) {
        return (i2 * i3) >> 15;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int n0(int i2, ByteBuffer byteBuffer) {
        while (true) {
            if (i2 > byteBuffer.limit() - 4) {
                if (i2 <= byteBuffer.limit() - 3) {
                    w02.K("Invalid NAL units", byteBuffer.getShort(i2) == 0);
                    byte b2 = byteBuffer.get(i2 + 2);
                    if (b2 != 1) {
                        w02.K("Invalid NAL units", b2 == 0);
                    }
                } else {
                    while (i2 < byteBuffer.limit()) {
                        w02.K("Invalid NAL units", byteBuffer.get(i2) == 0);
                        i2++;
                    }
                }
                return byteBuffer.limit();
            }
            int i3 = byteBuffer.getInt(i2);
            int i4 = i3 & (-256);
            if (i4 == 256) {
                break;
            }
            w02.K("Invalid Nal units", i4 == 0);
            int i5 = i3 & 255;
            if (i5 == 1) {
                return i2 + 1;
            }
            if (i5 == 0) {
                z = true;
            }
            w02.K("Invalid Nal units", z);
            i2++;
        }
    }

    public static int o(int i2, int i3) {
        return (((i3 >> 16) * i2) << 1) + ((i2 * (i3 & 65535)) >> 15);
    }

    public static final g76 o0(float f2, float f3, float f4, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            float f5 = f2 - (f4 - f2);
            i3++;
            f4 = (f3 - f2) + f2;
            f3 = f5;
        }
        return new g76(Float.valueOf(f3), Float.valueOf(f4));
    }

    public static int p(short s2, int i2) {
        return (((i2 >> 16) * s2) << 1) + ((s2 * (i2 & 65535)) >> 15);
    }

    public static final String p0(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        Integer numValueOf = Integer.valueOf(columnIndex);
        if (columnIndex < 0 || cursor.isNull(columnIndex)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return cursor.getString(numValueOf.intValue());
        }
        return null;
    }

    public static int q(int i2, int i3) {
        return ((int) ((r0 * r1) << 1)) + ((((short) (i2 >> 16)) * (i3 & 65535)) >> 15) + ((((short) (i3 >> 16)) * (i2 & 65535)) >> 15);
    }

    public static final bv5 q0(kg7 kg7Var) {
        lg0 lg0VarS0;
        int i2 = kg7Var.h0;
        long j2 = kg7Var.o0;
        long j3 = kg7Var.p0;
        i93 i93Var = kg7Var.j0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = i93Var.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                break;
            }
            g76 g76Var = (g76) u1Var.next();
            String str = (String) g76Var.X;
            String str2 = (String) g76Var.Y;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(str2);
        }
        zu5 zu5Var = new zu5(q65.n0(linkedHashMap));
        t77 t77Var = kg7Var.k0;
        return new bv5(i2, j2, j3, zu5Var, (t77Var == null || (lg0VarS0 = t77Var.s0()) == null) ? null : new je8(lg0VarS0), kg7Var);
    }

    public static void r(String str, boolean z) {
        if (!z) {
            throw new AssertionError(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final df7 r0(av5 av5Var, fk1 fk1Var) {
        jj0 jj0Var;
        r81 r81Var;
        String str;
        r81 r81Var2;
        String str2;
        r81 r81Var3;
        r81 r81Var4;
        av5 av5Var2;
        gf7 gf7Var;
        if (fk1Var instanceof jj0) {
            jj0Var = (jj0) fk1Var;
            int i2 = jj0Var.i0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jj0Var.i0 = i2 - Integer.MIN_VALUE;
            } else {
                jj0Var = new jj0(fk1Var);
            }
        }
        Object obj = jj0Var.h0;
        int i3 = jj0Var.i0;
        if (i3 == 0) {
            x32.R(obj);
            r81Var = new r81((byte) 14);
            r81Var.P(av5Var.a);
            str = av5Var.b;
            r81Var2 = r81Var;
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            ci0 ci0Var = (ci0) obj;
            if (ci0Var != null) {
                gf7Var = new gf7(ci0Var);
                av5Var2 = null;
                r81Var4 = null;
                r81Var3 = null;
                str2 = null;
                r81Var4.B(str2, gf7Var);
                zu5 zu5Var = av5Var2.c;
                ArrayList arrayList = new ArrayList(20);
                for (Map.Entry entry : zu5Var.a.entrySet()) {
                    String str3 = (String) entry.getKey();
                    for (String str4 : (List) entry.getValue()) {
                        str3.getClass();
                        str4.getClass();
                        if (str3.length() <= 0) {
                            qi0.n("name is empty");
                            return null;
                        }
                        int length = str3.length();
                        for (int i4 = 0; i4 < length; i4++) {
                            char cCharAt = str3.charAt(i4);
                            if ('!' > cCharAt || cCharAt >= 127) {
                                qi0.m(zn9.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i4), str3));
                                return null;
                            }
                        }
                        arrayList.add(str3);
                        arrayList.add(rp8.D0(str4).toString());
                    }
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                r81Var3.getClass();
                tl2 tl2Var = new tl2((byte) 1);
                n81.w0(strArr, tl2Var.X);
                r81Var3.Z = tl2Var;
                return r81Var3.m();
            }
            av5Var = null;
            r81Var = null;
            r81Var2 = null;
            str = null;
        }
        str2 = str;
        r81Var3 = r81Var2;
        r81Var4 = r81Var;
        av5Var2 = av5Var;
        gf7Var = null;
        r81Var4.B(str2, gf7Var);
        zu5 zu5Var2 = av5Var2.c;
        ArrayList arrayList2 = new ArrayList(20);
        while (r11.hasNext()) {
        }
        String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
        r81Var3.getClass();
        tl2 tl2Var2 = new tl2((byte) 1);
        n81.w0(strArr2, tl2Var2.X);
        r81Var3.Z = tl2Var2;
        return r81Var3.m();
    }

    public static void s(boolean z) {
        if (!z) {
            throw new AssertionError();
        }
    }

    public static String s0(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return Float.intBitsToFloat(i2) == Float.intBitsToFloat(i3) ? u06.n("CornerRadius.circular(", t32.R(Float.intBitsToFloat(i2)), ")") : u06.o("CornerRadius.elliptical(", t32.R(Float.intBitsToFloat(i2)), ", ", t32.R(Float.intBitsToFloat(i3)), ")");
    }

    public static int t(int i2, int i3) {
        return (i2 + ((1 << i3) >> 1)) >> i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean t0(Throwable th, f13 f13Var) {
        List listAsList;
        cf1 cf1Var;
        Object objInvoke;
        th.getClass();
        Integer num = m14.a;
        a22 a22Var = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th.getSuppressed();
            suppressed.getClass();
            listAsList = Arrays.asList(suppressed);
            listAsList.getClass();
        } else {
            Method method = ee6.b;
            if (method == null || (objInvoke = method.invoke(th, null)) == null) {
                listAsList = ge2.X;
            } else {
                listAsList = Arrays.asList((Throwable[]) objInvoke);
                listAsList.getClass();
            }
        }
        int size = listAsList.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            if (((Throwable) listAsList.get(i2)) instanceof a22) {
                return false;
            }
        }
        try {
            cf1Var = (cf1) f13Var.a();
        } catch (Throwable th2) {
            a22Var = th2;
        }
        if (cf1Var != null) {
            boolean z2 = cf1Var.b;
            List list = cf1Var.a;
            if (!z2) {
                if (!list.isEmpty()) {
                    z = true;
                    break;
                }
                z = true;
                break;
            }
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (((ef1) list.get(i3)).b != null) {
                    z = true;
                    break;
                }
            }
            if (a22Var != null) {
                x32.e(th, a22Var);
            }
            return z;
        }
        if (z) {
            cf1Var.getClass();
            a22Var = new a22(cf1Var);
        }
        if (a22Var != null) {
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0004 A[PHI: r0
      0x0004: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0002, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static short u(int i2) {
        int i3 = 32767;
        if (i2 > 32767) {
            i2 = i3;
        } else {
            i3 = -32768;
            if (i2 < -32768) {
            }
        }
        return (short) i2;
    }

    public static final void u0() {
        throw new UnsupportedOperationException();
    }

    public static short v(int i2) {
        int iT = t(i2, 12);
        if (iT <= -32768) {
            iT = -32768;
        }
        if (iT >= 32767) {
            iT = 32767;
        }
        return (short) iT;
    }

    public static int w(int i2, int i3) {
        if (i3 > 0) {
            return i2 >> i3;
        }
        return (int) (i2 << (-i3));
    }

    public static int x(int i2) {
        int iM = m(i2, i2);
        int iM2 = m(iM, m(iM, m(-626, iM) + 8277) - 7651) + (32767 - iM);
        if (32766 < iM2) {
            iM2 = 32766;
        }
        return 1 + iM2;
    }

    public static final tr3 y(qm qmVar, lf1 lf1Var) {
        return new tr3(qmVar, (r02) ((b33) lf1Var).k(jg1.i));
    }

    public static int z(int i2) {
        int i3 = i2 & 131071;
        if (i3 > 65536) {
            i3 = 131072 - i3;
        }
        if ((i3 & 32767) != 0) {
            return i3 < 32768 ? x((short) i3) : 0 - x((short) (65536 - i3));
        }
        if ((65535 & i3) != 0) {
            return 0;
        }
        return (i3 & 131071) != 0 ? -32767 : 32767;
    }
}
