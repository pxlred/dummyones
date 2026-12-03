package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SharedMemory;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wc5 {
    public static final wc5 L = new wc5(new vc5());
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public final CharSequence A;
    public final CharSequence B;
    public final CharSequence C;
    public final Integer D;
    public final Integer E;
    public final CharSequence F;
    public final CharSequence G;
    public final CharSequence H;
    public final Integer I;
    public final Bundle J;
    public final fm3 K;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;
    public final Long h;
    public final l67 i;
    public final l67 j;
    public final byte[] k;
    public wg0 l;
    public final Integer m;
    public final Uri n;
    public final Integer o;
    public final Integer p;
    public final Integer q;
    public final Boolean r;
    public final Boolean s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final Integer x;
    public final Integer y;
    public final Integer z;

    static {
        String str = ao9.a;
        M = Integer.toString(0, 36);
        N = Integer.toString(1, 36);
        O = Integer.toString(2, 36);
        P = Integer.toString(3, 36);
        Q = Integer.toString(4, 36);
        R = Integer.toString(5, 36);
        S = Integer.toString(6, 36);
        T = Integer.toString(8, 36);
        U = Integer.toString(9, 36);
        V = Integer.toString(10, 36);
        W = Integer.toString(11, 36);
        X = Integer.toString(12, 36);
        Y = Integer.toString(13, 36);
        Z = Integer.toString(14, 36);
        a0 = Integer.toString(15, 36);
        b0 = Integer.toString(16, 36);
        c0 = Integer.toString(17, 36);
        d0 = Integer.toString(18, 36);
        e0 = Integer.toString(19, 36);
        f0 = Integer.toString(20, 36);
        g0 = Integer.toString(21, 36);
        h0 = Integer.toString(22, 36);
        i0 = Integer.toString(23, 36);
        j0 = Integer.toString(24, 36);
        k0 = Integer.toString(25, 36);
        l0 = Integer.toString(26, 36);
        m0 = Integer.toString(27, 36);
        n0 = Integer.toString(28, 36);
        o0 = Integer.toString(29, 36);
        p0 = Integer.toString(30, 36);
        q0 = Integer.toString(31, 36);
        r0 = Integer.toString(32, 36);
        s0 = Integer.toString(33, 36);
        t0 = Integer.toString(34, 36);
        u0 = Integer.toString(1000, 36);
    }

    public wc5(vc5 vc5Var) {
        Boolean boolValueOf = vc5Var.r;
        Integer numValueOf = vc5Var.q;
        Integer numValueOf2 = vc5Var.H;
        int i = 1;
        int i2 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case DictionaryEntry.BASE_FORM /* 10 */:
                        case DictionaryEntry.READING /* 11 */:
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case 24:
                            i = 5;
                            break;
                        case 25:
                            i = 6;
                            break;
                    }
                    i2 = i;
                }
                numValueOf = Integer.valueOf(i2);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        }
        this.a = vc5Var.a;
        this.b = vc5Var.b;
        this.c = vc5Var.c;
        this.d = vc5Var.d;
        this.e = vc5Var.e;
        this.f = vc5Var.f;
        this.g = vc5Var.g;
        this.h = vc5Var.h;
        this.i = vc5Var.i;
        this.j = vc5Var.j;
        this.k = vc5Var.k;
        this.l = vc5Var.l;
        this.m = vc5Var.m;
        this.n = vc5Var.n;
        this.o = vc5Var.o;
        this.p = vc5Var.p;
        this.q = numValueOf;
        this.r = boolValueOf;
        this.s = vc5Var.s;
        Integer num = vc5Var.t;
        this.t = num;
        this.u = num;
        this.v = vc5Var.u;
        this.w = vc5Var.v;
        this.x = vc5Var.w;
        this.y = vc5Var.x;
        this.z = vc5Var.y;
        this.A = vc5Var.z;
        this.B = vc5Var.A;
        this.C = vc5Var.B;
        this.D = vc5Var.C;
        this.E = vc5Var.D;
        this.F = vc5Var.E;
        this.G = vc5Var.F;
        this.H = vc5Var.G;
        this.I = numValueOf2;
        this.K = vc5Var.J;
        this.J = vc5Var.I;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0234  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wc5 b(int i, Bundle bundle) throws Throwable {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        ArrayList<String> stringArrayList;
        Bundle bundle2;
        Bundle bundle3;
        ByteBuffer byteBufferMapReadOnly;
        vc5 vc5Var = new vc5();
        vc5Var.a = bundle.getCharSequence(M);
        vc5Var.b = bundle.getCharSequence(N);
        vc5Var.c = bundle.getCharSequence(O);
        vc5Var.d = bundle.getCharSequence(P);
        vc5Var.e = bundle.getCharSequence(Q);
        vc5Var.f = bundle.getCharSequence(R);
        vc5Var.g = bundle.getCharSequence(S);
        vc5Var.n = (Uri) bundle.getParcelable(W);
        vc5Var.z = bundle.getCharSequence(h0);
        vc5Var.A = bundle.getCharSequence(i0);
        vc5Var.B = bundle.getCharSequence(j0);
        vc5Var.E = bundle.getCharSequence(m0);
        vc5Var.F = bundle.getCharSequence(n0);
        vc5Var.G = bundle.getCharSequence(p0);
        vc5Var.I = ao9.k(bundle.getBundle(u0));
        String str18 = V;
        if (bundle.containsKey(str18)) {
            String str19 = o0;
            byte[] bArrA = null;
            bArrA = null;
            ByteBuffer byteBuffer = null;
            bArrA = null;
            Integer numValueOf = bundle.containsKey(str19) ? Integer.valueOf(bundle.getInt(str19)) : null;
            if (i >= 9) {
                Bundle bundle4 = bundle.getBundle(str18);
                if (bundle4 != null) {
                    IBinder binder = bundle4.getBinder(wg0.e);
                    if (binder != null) {
                        if (binder instanceof ug0) {
                            int i2 = ug0.h;
                            bArrA = ((ug0) binder).g.a;
                        } else {
                            ?? r3 = 27;
                            if (Build.VERSION.SDK_INT >= 27) {
                                SharedMemory sharedMemoryD = h40.d(bundle4.getParcelable(wg0.f));
                                try {
                                    if (sharedMemoryD != null) {
                                        try {
                                            byteBufferMapReadOnly = sharedMemoryD.mapReadOnly();
                                            try {
                                                byte[] bArr = new byte[sharedMemoryD.getSize()];
                                                byteBufferMapReadOnly.get(bArr);
                                                SharedMemory.unmap(byteBufferMapReadOnly);
                                                sharedMemoryD.close();
                                                bArrA = bArr;
                                                r3 = byteBufferMapReadOnly;
                                            } catch (Exception e) {
                                                e = e;
                                                r55.q0("BundleableByteArray", "Failed to read byte array from shared memory", e);
                                                if (byteBufferMapReadOnly != null) {
                                                    SharedMemory.unmap(byteBufferMapReadOnly);
                                                }
                                                sharedMemoryD.close();
                                                r3 = byteBufferMapReadOnly;
                                                if (bArrA == null) {
                                                }
                                                vc5Var.b(bArrA, numValueOf);
                                                str = T;
                                                if (bundle.containsKey(str)) {
                                                    vc5Var.i = l67.a(bundle3);
                                                }
                                                str2 = U;
                                                if (bundle.containsKey(str2)) {
                                                    vc5Var.j = l67.a(bundle2);
                                                }
                                                str3 = s0;
                                                if (bundle.containsKey(str3)) {
                                                }
                                                str4 = X;
                                                if (bundle.containsKey(str4)) {
                                                }
                                                str5 = Y;
                                                if (bundle.containsKey(str5)) {
                                                }
                                                str6 = Z;
                                                if (bundle.containsKey(str6)) {
                                                }
                                                str7 = r0;
                                                if (bundle.containsKey(str7)) {
                                                }
                                                str8 = a0;
                                                if (bundle.containsKey(str8)) {
                                                }
                                                str9 = b0;
                                                if (bundle.containsKey(str9)) {
                                                }
                                                str10 = c0;
                                                if (bundle.containsKey(str10)) {
                                                }
                                                str11 = d0;
                                                if (bundle.containsKey(str11)) {
                                                }
                                                str12 = e0;
                                                if (bundle.containsKey(str12)) {
                                                }
                                                str13 = f0;
                                                if (bundle.containsKey(str13)) {
                                                }
                                                str14 = g0;
                                                if (bundle.containsKey(str14)) {
                                                }
                                                str15 = k0;
                                                if (bundle.containsKey(str15)) {
                                                }
                                                str16 = l0;
                                                if (bundle.containsKey(str16)) {
                                                }
                                                str17 = q0;
                                                if (bundle.containsKey(str17)) {
                                                }
                                                stringArrayList = bundle.getStringArrayList(t0);
                                                if (stringArrayList != null) {
                                                }
                                                return new wc5(vc5Var);
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            byteBufferMapReadOnly = null;
                                        } catch (Throwable th) {
                                            th = th;
                                            if (byteBuffer != null) {
                                                SharedMemory.unmap(byteBuffer);
                                            }
                                            sharedMemoryD.close();
                                            throw th;
                                        }
                                    }
                                    if (bArrA == null) {
                                        bArrA = vg0.a(bundle4);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    byteBuffer = r3;
                                }
                            }
                        }
                    }
                    vc5Var.b(bArrA, numValueOf);
                }
            } else {
                vc5Var.b(bundle.getByteArray(str18), numValueOf);
            }
        }
        str = T;
        if (bundle.containsKey(str) && (bundle3 = bundle.getBundle(str)) != null) {
            vc5Var.i = l67.a(bundle3);
        }
        str2 = U;
        if (bundle.containsKey(str2) && (bundle2 = bundle.getBundle(str2)) != null) {
            vc5Var.j = l67.a(bundle2);
        }
        str3 = s0;
        if (bundle.containsKey(str3)) {
            vc5Var.c(Long.valueOf(bundle.getLong(str3)));
        }
        str4 = X;
        if (bundle.containsKey(str4)) {
            vc5Var.o = Integer.valueOf(bundle.getInt(str4));
        }
        str5 = Y;
        if (bundle.containsKey(str5)) {
            vc5Var.p = Integer.valueOf(bundle.getInt(str5));
        }
        str6 = Z;
        if (bundle.containsKey(str6)) {
            vc5Var.q = Integer.valueOf(bundle.getInt(str6));
        }
        str7 = r0;
        if (bundle.containsKey(str7)) {
            vc5Var.r = Boolean.valueOf(bundle.getBoolean(str7));
        }
        str8 = a0;
        if (bundle.containsKey(str8)) {
            vc5Var.s = Boolean.valueOf(bundle.getBoolean(str8));
        }
        str9 = b0;
        if (bundle.containsKey(str9)) {
            vc5Var.t = Integer.valueOf(bundle.getInt(str9));
        }
        str10 = c0;
        if (bundle.containsKey(str10)) {
            vc5Var.u = Integer.valueOf(bundle.getInt(str10));
        }
        str11 = d0;
        if (bundle.containsKey(str11)) {
            vc5Var.v = Integer.valueOf(bundle.getInt(str11));
        }
        str12 = e0;
        if (bundle.containsKey(str12)) {
            vc5Var.w = Integer.valueOf(bundle.getInt(str12));
        }
        str13 = f0;
        if (bundle.containsKey(str13)) {
            vc5Var.x = Integer.valueOf(bundle.getInt(str13));
        }
        str14 = g0;
        if (bundle.containsKey(str14)) {
            vc5Var.y = Integer.valueOf(bundle.getInt(str14));
        }
        str15 = k0;
        if (bundle.containsKey(str15)) {
            vc5Var.C = Integer.valueOf(bundle.getInt(str15));
        }
        str16 = l0;
        if (bundle.containsKey(str16)) {
            vc5Var.D = Integer.valueOf(bundle.getInt(str16));
        }
        str17 = q0;
        if (bundle.containsKey(str17)) {
            vc5Var.H = Integer.valueOf(bundle.getInt(str17));
        }
        stringArrayList = bundle.getStringArrayList(t0);
        if (stringArrayList != null) {
            vc5Var.J = fm3.k(stringArrayList);
        }
        return new wc5(vc5Var);
    }

    public final vc5 a() {
        vc5 vc5Var = new vc5();
        vc5Var.a = this.a;
        vc5Var.b = this.b;
        vc5Var.c = this.c;
        vc5Var.d = this.d;
        vc5Var.e = this.e;
        vc5Var.f = this.f;
        vc5Var.g = this.g;
        vc5Var.h = this.h;
        vc5Var.i = this.i;
        vc5Var.j = this.j;
        vc5Var.k = this.k;
        vc5Var.l = this.l;
        vc5Var.m = this.m;
        vc5Var.n = this.n;
        vc5Var.o = this.o;
        vc5Var.p = this.p;
        vc5Var.q = this.q;
        vc5Var.r = this.r;
        vc5Var.s = this.s;
        vc5Var.t = this.u;
        vc5Var.u = this.v;
        vc5Var.v = this.w;
        vc5Var.w = this.x;
        vc5Var.x = this.y;
        vc5Var.y = this.z;
        vc5Var.z = this.A;
        vc5Var.A = this.B;
        vc5Var.B = this.C;
        vc5Var.C = this.D;
        vc5Var.D = this.E;
        vc5Var.E = this.F;
        vc5Var.F = this.G;
        vc5Var.G = this.H;
        vc5Var.H = this.I;
        vc5Var.J = this.K;
        vc5Var.I = this.J;
        return vc5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle c(int i) throws ErrnoException {
        Uri uri;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        CharSequence charSequence5;
        CharSequence charSequence6;
        l67 l67Var;
        l67 l67Var2;
        Integer num;
        Integer num2;
        Integer num3;
        Boolean bool;
        Boolean bool2;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        Integer num11;
        Integer num12;
        Integer num13;
        fm3 fm3Var;
        Bundle bundle;
        SharedMemory sharedMemoryCreate;
        Bundle bundle2 = new Bundle();
        CharSequence charSequence7 = this.a;
        if (charSequence7 != null) {
            bundle2.putCharSequence(M, charSequence7);
        }
        CharSequence charSequence8 = this.b;
        if (charSequence8 != null) {
            bundle2.putCharSequence(N, charSequence8);
        }
        CharSequence charSequence9 = this.c;
        if (charSequence9 != null) {
            bundle2.putCharSequence(O, charSequence9);
        }
        CharSequence charSequence10 = this.d;
        if (charSequence10 != null) {
            bundle2.putCharSequence(P, charSequence10);
        }
        CharSequence charSequence11 = this.e;
        if (charSequence11 != null) {
            bundle2.putCharSequence(Q, charSequence11);
        }
        CharSequence charSequence12 = this.f;
        if (charSequence12 != null) {
            bundle2.putCharSequence(R, charSequence12);
        }
        CharSequence charSequence13 = this.g;
        if (charSequence13 != null) {
            bundle2.putCharSequence(S, charSequence13);
        }
        Long l = this.h;
        if (l != null) {
            bundle2.putLong(s0, l.longValue());
        }
        byte[] bArr = this.k;
        if (bArr != null) {
            String str = V;
            if (i >= 9) {
                wg0 wg0Var = this.l;
                if (wg0Var == null) {
                    wg0Var = new wg0(bArr);
                    this.l = wg0Var;
                }
                byte[] bArr2 = wg0Var.a;
                Bundle bundle3 = new Bundle();
                bundle3.putBinder(wg0.e, wg0Var.b);
                if (Build.VERSION.SDK_INT < 27 || bArr2.length <= 0) {
                    vg0 vg0Var = wg0Var.d;
                    if (vg0Var == null) {
                        vg0Var = new vg0(bArr2);
                        wg0Var.d = vg0Var;
                    }
                    int i2 = vg0.b;
                    bundle3.putBinder(wg0.g, vg0Var.a);
                    bundle2.putBundle(str, bundle3);
                } else {
                    n85 n85Var = wg0Var.c;
                    if (n85Var == null) {
                        n85Var = null;
                        try {
                            sharedMemoryCreate = SharedMemory.create("BundleableByteArray", bArr2.length);
                            try {
                                ByteBuffer byteBufferMapReadWrite = sharedMemoryCreate.mapReadWrite();
                                byteBufferMapReadWrite.put(bArr2);
                                SharedMemory.unmap(byteBufferMapReadWrite);
                                int i3 = OsConstants.PROT_READ;
                                sharedMemoryCreate.setProtect(OsConstants.PROT_READ);
                                n85Var = new n85(sharedMemoryCreate, (byte) 16);
                            } catch (Exception e) {
                                e = e;
                                r55.q0("BundleableByteArray", "Failed to allocate shared memory for byte array, size=" + bArr2.length, e);
                                if (sharedMemoryCreate != null) {
                                    sharedMemoryCreate.close();
                                }
                                wg0Var.c = n85Var;
                                if (n85Var == null) {
                                }
                                bundle2.putBundle(str, bundle3);
                                uri = this.n;
                                if (uri != null) {
                                }
                                charSequence = this.A;
                                if (charSequence != null) {
                                }
                                charSequence2 = this.B;
                                if (charSequence2 != null) {
                                }
                                charSequence3 = this.C;
                                if (charSequence3 != null) {
                                }
                                charSequence4 = this.F;
                                if (charSequence4 != null) {
                                }
                                charSequence5 = this.G;
                                if (charSequence5 != null) {
                                }
                                charSequence6 = this.H;
                                if (charSequence6 != null) {
                                }
                                l67Var = this.i;
                                if (l67Var != null) {
                                }
                                l67Var2 = this.j;
                                if (l67Var2 != null) {
                                }
                                num = this.o;
                                if (num != null) {
                                }
                                num2 = this.p;
                                if (num2 != null) {
                                }
                                num3 = this.q;
                                if (num3 != null) {
                                }
                                bool = this.r;
                                if (bool != null) {
                                }
                                bool2 = this.s;
                                if (bool2 != null) {
                                }
                                num4 = this.u;
                                if (num4 != null) {
                                }
                                num5 = this.v;
                                if (num5 != null) {
                                }
                                num6 = this.w;
                                if (num6 != null) {
                                }
                                num7 = this.x;
                                if (num7 != null) {
                                }
                                num8 = this.y;
                                if (num8 != null) {
                                }
                                num9 = this.z;
                                if (num9 != null) {
                                }
                                num10 = this.D;
                                if (num10 != null) {
                                }
                                num11 = this.E;
                                if (num11 != null) {
                                }
                                num12 = this.m;
                                if (num12 != null) {
                                }
                                num13 = this.I;
                                if (num13 != null) {
                                }
                                fm3Var = this.K;
                                if (!fm3Var.isEmpty()) {
                                }
                                bundle = this.J;
                                if (bundle != null) {
                                }
                                return bundle2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sharedMemoryCreate = null;
                        }
                        wg0Var.c = n85Var;
                    }
                    if (n85Var == null) {
                        bundle3.putParcelable(wg0.f, (SharedMemory) n85Var.Y);
                    }
                    bundle2.putBundle(str, bundle3);
                }
            } else if (bArr.length <= 500000) {
                bundle2.putByteArray(str, bArr);
            }
        }
        uri = this.n;
        if (uri != null) {
            bundle2.putParcelable(W, uri);
        }
        charSequence = this.A;
        if (charSequence != null) {
            bundle2.putCharSequence(h0, charSequence);
        }
        charSequence2 = this.B;
        if (charSequence2 != null) {
            bundle2.putCharSequence(i0, charSequence2);
        }
        charSequence3 = this.C;
        if (charSequence3 != null) {
            bundle2.putCharSequence(j0, charSequence3);
        }
        charSequence4 = this.F;
        if (charSequence4 != null) {
            bundle2.putCharSequence(m0, charSequence4);
        }
        charSequence5 = this.G;
        if (charSequence5 != null) {
            bundle2.putCharSequence(n0, charSequence5);
        }
        charSequence6 = this.H;
        if (charSequence6 != null) {
            bundle2.putCharSequence(p0, charSequence6);
        }
        l67Var = this.i;
        if (l67Var != null) {
            bundle2.putBundle(T, l67Var.c());
        }
        l67Var2 = this.j;
        if (l67Var2 != null) {
            bundle2.putBundle(U, l67Var2.c());
        }
        num = this.o;
        if (num != null) {
            bundle2.putInt(X, num.intValue());
        }
        num2 = this.p;
        if (num2 != null) {
            bundle2.putInt(Y, num2.intValue());
        }
        num3 = this.q;
        if (num3 != null) {
            bundle2.putInt(Z, num3.intValue());
        }
        bool = this.r;
        if (bool != null) {
            bundle2.putBoolean(r0, bool.booleanValue());
        }
        bool2 = this.s;
        if (bool2 != null) {
            bundle2.putBoolean(a0, bool2.booleanValue());
        }
        num4 = this.u;
        if (num4 != null) {
            bundle2.putInt(b0, num4.intValue());
        }
        num5 = this.v;
        if (num5 != null) {
            bundle2.putInt(c0, num5.intValue());
        }
        num6 = this.w;
        if (num6 != null) {
            bundle2.putInt(d0, num6.intValue());
        }
        num7 = this.x;
        if (num7 != null) {
            bundle2.putInt(e0, num7.intValue());
        }
        num8 = this.y;
        if (num8 != null) {
            bundle2.putInt(f0, num8.intValue());
        }
        num9 = this.z;
        if (num9 != null) {
            bundle2.putInt(g0, num9.intValue());
        }
        num10 = this.D;
        if (num10 != null) {
            bundle2.putInt(k0, num10.intValue());
        }
        num11 = this.E;
        if (num11 != null) {
            bundle2.putInt(l0, num11.intValue());
        }
        num12 = this.m;
        if (num12 != null) {
            bundle2.putInt(o0, num12.intValue());
        }
        num13 = this.I;
        if (num13 != null) {
            bundle2.putInt(q0, num13.intValue());
        }
        fm3Var = this.K;
        if (!fm3Var.isEmpty()) {
            bundle2.putStringArrayList(t0, new ArrayList<>(fm3Var));
        }
        bundle = this.J;
        if (bundle != null) {
            bundle2.putBundle(u0, bundle);
        }
        return bundle2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wc5.class == obj.getClass()) {
            wc5 wc5Var = (wc5) obj;
            if (TextUtils.equals(this.a, wc5Var.a) && TextUtils.equals(this.b, wc5Var.b) && TextUtils.equals(this.c, wc5Var.c) && TextUtils.equals(this.d, wc5Var.d) && TextUtils.equals(this.e, wc5Var.e) && TextUtils.equals(this.f, wc5Var.f) && TextUtils.equals(this.g, wc5Var.g) && Objects.equals(this.h, wc5Var.h) && Objects.equals(this.i, wc5Var.i) && Objects.equals(this.j, wc5Var.j) && Arrays.equals(this.k, wc5Var.k) && Objects.equals(this.m, wc5Var.m) && Objects.equals(this.n, wc5Var.n) && Objects.equals(this.o, wc5Var.o) && Objects.equals(this.p, wc5Var.p) && Objects.equals(this.q, wc5Var.q) && Objects.equals(this.r, wc5Var.r) && Objects.equals(this.s, wc5Var.s) && Objects.equals(this.u, wc5Var.u) && Objects.equals(this.v, wc5Var.v) && Objects.equals(this.w, wc5Var.w) && Objects.equals(this.x, wc5Var.x) && Objects.equals(this.y, wc5Var.y) && Objects.equals(this.z, wc5Var.z) && TextUtils.equals(this.A, wc5Var.A) && TextUtils.equals(this.B, wc5Var.B) && TextUtils.equals(this.C, wc5Var.C) && Objects.equals(this.D, wc5Var.D) && Objects.equals(this.E, wc5Var.E) && TextUtils.equals(this.F, wc5Var.F) && TextUtils.equals(this.G, wc5Var.G) && TextUtils.equals(this.H, wc5Var.H) && Objects.equals(this.I, wc5Var.I) && Objects.equals(this.K, wc5Var.K)) {
                if ((this.J == null) == (wc5Var.J == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, Integer.valueOf(Arrays.hashCode(this.k)), this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, Boolean.valueOf(this.J == null), this.K);
    }
}
