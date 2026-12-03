package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.camera.camera2.compat.quirk.SmallDisplaySizeQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class or1 implements qs, b07, rj0, hx, k23, j23, nh7 {
    public final /* synthetic */ byte X;
    public Object Y;

    public or1(byte b) {
        this.X = b;
        switch (b) {
            case 7:
                this.Y = new sd8(s55.j);
                break;
            case 9:
                h57 h57Var = w12.a;
                this.Y = (SmallDisplaySizeQuirk) w12.a().b(SmallDisplaySizeQuirk.class);
                break;
            case 25:
                this.Y = fm3.j();
                break;
            case 29:
                v55 v55Var = new v55();
                this.Y = v55Var;
                if (!v55Var.Y) {
                    if (v55Var.Z) {
                        rt6.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    v55Var.a();
                    v55Var.Z = true;
                    break;
                }
                break;
            default:
                this.Y = new tc7((Object) p33.h, (byte) 0);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zn2 k(o73 o73Var, List list) {
        boolean z;
        boolean z2;
        boolean z3;
        String string;
        boolean z4 = false;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((jl9) it.next()) instanceof tj3) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                jl9 jl9Var = (jl9) it2.next();
                if ((jl9Var instanceof lv6) || jp8.m(jl9Var)) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        if (list == null || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                jl9 jl9Var2 = (jl9) it3.next();
                if ((jl9Var2 instanceof lv6) || (jl9Var2 instanceof aj3) || jp8.m(jl9Var2)) {
                    z3 = true;
                    break;
                }
            }
            z3 = false;
        } else {
            z3 = false;
        }
        if (list == null || !list.isEmpty()) {
            Iterator it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (jp8.m((jl9) it4.next())) {
                    z4 = true;
                    break;
                }
            }
        }
        int iOrdinal = o73Var.a().ordinal();
        sm9 sm9Var = sm9.PREVIEW;
        sm9 sm9Var2 = sm9.VIDEO_CAPTURE;
        if (iOrdinal == 0) {
            string = sm9Var + " or " + sm9Var2;
            if (z2) {
            }
        } else if (iOrdinal == 1) {
            string = sm9Var + " or " + sm9Var2 + " or " + sm9.IMAGE_ANALYSIS;
            if (z3) {
            }
        } else {
            if (iOrdinal == 2) {
                throw null;
            }
            if (iOrdinal == 3) {
                string = sm9.IMAGE_CAPTURE.toString();
                if (z) {
                }
            } else {
                if (iOrdinal != 4) {
                    k91.d();
                    return null;
                }
                string = sm9Var2.toString();
                if (z4) {
                    string = null;
                }
            }
        }
        if (string != null) {
            return new zn2(string, o73Var);
        }
        return null;
    }

    public static wa4 p(or1 or1Var, int i) {
        wb4 wb4Var = (wb4) or1Var.Y;
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            qb4 qb4Var = (qb4) wb4Var.f.getValue();
            ww6.v(z88VarC, z88VarG, h13VarE);
            return wb4Var.q.a(i, qb4Var.j, wb4Var.d, new ov3(i, qb4Var));
        } catch (Throwable th) {
            ww6.v(z88VarC, z88VarG, h13VarE);
            throw th;
        }
    }

    public static void r(or1 or1Var, b07 b07Var) {
        if (((b07) or1Var.Y) == null) {
            or1Var.Y = b07Var;
        } else {
            w57.m();
        }
    }

    public void a(p74 p74Var) {
        if (!p74Var.H()) {
            gq3.b("DepthSortedSet.add called on an unattached node");
        }
        ((sd8) this.Y).add(p74Var);
    }

    @Override // defpackage.hx
    /* renamed from: apply */
    public tk4 mo73apply(Object obj) {
        return r55.W(((e23) this.Y).apply(obj));
    }

    public void b(StringBuilder sb, Iterator it) {
        ln0 ln0Var = (ln0) this.Y;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(ln0.c(entry.getKey()));
            sb.append("=");
            sb.append(ln0.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) ln0Var.Y);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(ln0.c(entry2.getKey()));
                sb.append("=");
                sb.append(ln0.c(entry2.getValue()));
            }
        }
    }

    public float c(cq2 cq2Var, cq2 cq2Var2) {
        int i = (int) cq2Var.a;
        int i2 = (int) cq2Var.b;
        int i3 = (int) cq2Var2.a;
        int i4 = (int) cq2Var2.b;
        float fT = t(i, i2, i3, i4);
        float fT2 = t((int) cq2Var2.a, i4, (int) cq2Var.a, i2);
        return Float.isNaN(fT) ? fT2 / 7.0f : Float.isNaN(fT2) ? fT / 7.0f : (fT + fT2) / 14.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[Catch: cy0 | mx2 -> 0x0054, TryCatch #0 {cy0 | mx2 -> 0x0054, blocks: (B:9:0x0012, B:10:0x0027, B:12:0x002b, B:13:0x002e, B:15:0x0032, B:17:0x003c, B:18:0x0042, B:20:0x0047), top: B:25:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wt1 d(ac0 ac0Var, Map map) {
        cy0 cy0Var;
        ac0 ac0Var2;
        int i;
        eq2 eq2Var = new eq2(ac0Var, (byte) 2);
        try {
            return f(eq2Var, map);
        } catch (cy0 e) {
            cy0Var = e;
            e = null;
            try {
                eq2Var.D();
                eq2Var.Z = null;
                eq2Var.h0 = null;
                eq2Var.X = true;
                eq2Var.C();
                eq2Var.B();
                ac0Var2 = (ac0) eq2Var.Y;
                i = 0;
                while (i < ac0Var2.X) {
                    int i2 = i + 1;
                    for (int i3 = i2; i3 < ac0Var2.Y; i3++) {
                        if (ac0Var2.b(i, i3) != ac0Var2.b(i3, i)) {
                            ac0Var2.a(i3, i);
                            ac0Var2.a(i, i3);
                        }
                    }
                    i = i2;
                }
                wt1 wt1VarF = this.f(eq2Var, map);
                wt1VarF.h = new ww6((byte) 5);
                return wt1VarF;
            } catch (cy0 | mx2 unused) {
                if (e != null) {
                    throw e;
                }
                throw cy0Var;
            }
        } catch (mx2 e2) {
            e = e2;
            cy0Var = null;
            eq2Var.D();
            eq2Var.Z = null;
            eq2Var.h0 = null;
            eq2Var.X = true;
            eq2Var.C();
            eq2Var.B();
            ac0Var2 = (ac0) eq2Var.Y;
            i = 0;
            while (i < ac0Var2.X) {
            }
            wt1 wt1VarF2 = this.f(eq2Var, map);
            wt1VarF2.h = new ww6((byte) 5);
            return wt1VarF2;
        }
    }

    @Override // defpackage.k23
    public void e(Object obj) {
        jx2 jx2Var;
        switch (this.X) {
            case 16:
                qj0 qj0Var = (qj0) this.Y;
                try {
                    qj0Var.a(obj);
                    break;
                } catch (Throwable th) {
                    qj0Var.c(th);
                    return;
                }
            case 17:
            default:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                Bitmap bitmap = (Bitmap) obj;
                ((kj3) this.Y).i = (byte) 50;
                ix2 ix2Var = new ix2();
                ix2Var.v = bitmap.getHeight();
                ix2Var.u = bitmap.getWidth();
                ix2Var.n = tj5.k("image/raw");
                ix2Var.D = v81.i;
                jx2 jx2Var2 = new jx2(ix2Var);
                if (((kj3) this.Y).e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                    ix2 ix2VarA = jx2Var2.a();
                    ix2VarA.n = tj5.k("image/jpeg_r");
                    jx2Var = new jx2(ix2VarA);
                } else {
                    jx2Var = jx2Var2;
                }
                try {
                    ((kj3) this.Y).d.h(2, jx2Var2);
                    ((kj3) this.Y).f.submit(new g0((Object) this, (Object) bitmap, (Object) jx2Var, (byte) 13));
                    break;
                } catch (RuntimeException e) {
                    ((kj3) this.Y).d.b(gm2.a(e, 1000));
                    return;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x0351, code lost:
    
        throw defpackage.mx2.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03a9 A[LOOP:21: B:236:0x023e->B:229:0x03a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0374 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wt1 f(eq2 eq2Var, Map map) throws mx2, cy0 {
        gl5 gl5Var;
        gl5 gl5Var2;
        ni2 ni2Var;
        boolean z;
        int iB;
        np9 np9VarC = eq2Var.C();
        ni2 ni2Var2 = eq2Var.B().a;
        nx2 nx2VarB = eq2Var.B();
        np9 np9VarC2 = eq2Var.C();
        int i = wl1.E(8)[nx2VarB.b];
        ac0 ac0Var = (ac0) eq2Var.Y;
        int i2 = ac0Var.Y;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                if (fo0.a(i, i4, i5)) {
                    ac0Var.a(i5, i4);
                }
            }
        }
        int i6 = np9VarC2.a * 4;
        int i7 = i6 + 17;
        int i8 = np9VarC2.d;
        ac0 ac0Var2 = new ac0(i7, i7);
        ac0Var2.d(0, 0, 9, 9);
        int i9 = i6 + 9;
        ac0Var2.d(i9, 0, 8, 9);
        ac0Var2.d(0, i9, 9, 8);
        int[] iArr = np9VarC2.b;
        int length = iArr.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = iArr[i10] - 2;
            for (int i12 = i3; i12 < length; i12++) {
                if ((i10 != 0 || (i12 != 0 && i12 != length - 1)) && (i10 != length - 1 || i12 != 0)) {
                    ac0Var2.d(iArr[i12] - 2, i11, 5, 5);
                }
            }
            i10++;
            i3 = 0;
        }
        int i13 = 2;
        int i14 = 6;
        int i15 = 1;
        ac0Var2.d(6, 9, 1, i6);
        ac0Var2.d(9, 6, i6, 1);
        if (np9VarC2.a > 6) {
            int i16 = i6 + 6;
            ac0Var2.d(i16, 0, 3, 6);
            ac0Var2.d(0, i16, 6, 3);
        }
        byte[] bArr = new byte[i8];
        int i17 = i2 - 1;
        int i18 = i17;
        boolean z2 = true;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i18 > 0) {
            if (i18 == i14) {
                i18--;
            }
            int i22 = 0;
            while (i22 < i2) {
                int i23 = z2 ? i17 - i22 : i22;
                int i24 = i15;
                int i25 = 0;
                for (int i26 = i13; i25 < i26; i26 = 2) {
                    int i27 = i18 - i25;
                    if (!ac0Var2.b(i27, i23)) {
                        i20++;
                        i21 <<= 1;
                        if (ac0Var.b(i27, i23)) {
                            i21 |= 1;
                        }
                        if (i20 == 8) {
                            bArr[i19] = (byte) i21;
                            i19++;
                            i20 = 0;
                            i21 = 0;
                        }
                    }
                    i25++;
                }
                i22++;
                i15 = i24;
                i13 = 2;
            }
            z2 = !z2;
            i18 -= 2;
            i14 = 6;
            i13 = 2;
        }
        int i28 = i15;
        if (i19 != i8) {
            throw mx2.a();
        }
        if (i8 != np9VarC.d) {
            w57.a();
            return null;
        }
        qr1 qr1Var = np9VarC.c[ni2Var2.ordinal()];
        mp9[] mp9VarArr = (mp9[]) qr1Var.Y;
        byte b = qr1Var.X;
        int i29 = 0;
        for (mp9 mp9Var : mp9VarArr) {
            i29 += mp9Var.a;
        }
        qr1[] qr1VarArr = new qr1[i29];
        int i30 = 0;
        for (mp9 mp9Var2 : mp9VarArr) {
            int i31 = 0;
            while (i31 < mp9Var2.a) {
                byte b2 = mp9Var2.b;
                qr1VarArr[i30] = new qr1(b2, new byte[b + b2]);
                i31++;
                i30++;
            }
        }
        int length2 = ((byte[]) qr1VarArr[0].Y).length;
        int i32 = i29 - 1;
        while (i32 >= 0 && ((byte[]) qr1VarArr[i32].Y).length != length2) {
            i32--;
        }
        int i33 = i32 + 1;
        int i34 = length2 - b;
        int i35 = 0;
        int i36 = 0;
        while (i35 < i34) {
            int i37 = i36;
            int i38 = 0;
            while (i38 < i30) {
                ((byte[]) qr1VarArr[i38].Y)[i35] = bArr[i37];
                i38++;
                i37++;
            }
            i35++;
            i36 = i37;
        }
        int i39 = i33;
        while (i39 < i30) {
            ((byte[]) qr1VarArr[i39].Y)[i34] = bArr[i36];
            i39++;
            i36++;
        }
        boolean z3 = false;
        int length3 = ((byte[]) qr1VarArr[0].Y).length;
        while (i34 < length3) {
            int i40 = i36;
            int i41 = 0;
            while (i41 < i30) {
                ((byte[]) qr1VarArr[i41].Y)[i41 < i33 ? i34 : i34 + 1] = bArr[i40];
                i41++;
                i40++;
            }
            i34++;
            i36 = i40;
        }
        int i42 = 0;
        for (int i43 = 0; i43 < i29; i43++) {
            i42 += qr1VarArr[i43].X;
        }
        byte[] bArr2 = new byte[i42];
        int i44 = 0;
        int i45 = 0;
        int i46 = 0;
        while (i45 < i29) {
            qr1 qr1Var2 = qr1VarArr[i45];
            byte[] bArr3 = (byte[]) qr1Var2.Y;
            byte b3 = qr1Var2.X;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i47 = 0; i47 < length4; i47++) {
                iArr2[i47] = bArr3[i47] & 255;
            }
            try {
                int iT = ((tc7) this.Y).t(bArr3.length - b3, iArr2);
                for (int i48 = 0; i48 < b3; i48++) {
                    bArr3[i48] = (byte) iArr2[i48];
                }
                i44 += iT;
                int i49 = i46;
                int i50 = 0;
                while (i50 < b3) {
                    bArr2[i49] = bArr3[i50];
                    i50++;
                    i49++;
                }
                i45++;
                i46 = i49;
            } catch (uc7 unused) {
                cy0 cy0Var = cy0.Z;
                if (t67.X) {
                    throw new cy0();
                }
                throw cy0.Z;
            }
        }
        bc0 bc0Var = new bc0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i28);
        int iB2 = -1;
        int iB3 = -1;
        boolean z4 = false;
        boolean z5 = false;
        ax0 ax0Var = null;
        while (true) {
            try {
                int iA = bc0Var.a();
                gl5 gl5Var3 = gl5.TERMINATOR;
                if (iA < 4) {
                    gl5Var2 = gl5Var3;
                } else {
                    int iB4 = bc0Var.b(4);
                    if (iB4 == 0) {
                        gl5Var = gl5Var3;
                    } else if (iB4 == 1) {
                        gl5Var = gl5.NUMERIC;
                    } else if (iB4 == 2) {
                        gl5Var = gl5.ALPHANUMERIC;
                    } else if (iB4 == 3) {
                        gl5Var = gl5.STRUCTURED_APPEND;
                    } else if (iB4 == 4) {
                        gl5Var = gl5.BYTE;
                    } else if (iB4 == 5) {
                        gl5Var = gl5.FNC1_FIRST_POSITION;
                    } else if (iB4 == 7) {
                        gl5Var = gl5.ECI;
                    } else if (iB4 == 8) {
                        gl5Var = gl5.KANJI;
                    } else if (iB4 == 9) {
                        gl5Var = gl5.FNC1_SECOND_POSITION;
                    } else {
                        if (iB4 != 13) {
                            throw new IllegalArgumentException();
                        }
                        gl5Var = gl5.HANZI;
                    }
                    gl5Var2 = gl5Var;
                }
                int iOrdinal = gl5Var2.ordinal();
                if (iOrdinal != 0) {
                    ni2Var = ni2Var2;
                    if (iOrdinal != 3) {
                        if (iOrdinal == 5) {
                            int iB5 = bc0Var.b(8);
                            if ((iB5 & 128) == 0) {
                                iB = iB5 & 127;
                            } else if ((iB5 & 192) == 128) {
                                iB = ((iB5 & 63) << 8) | bc0Var.b(8);
                            } else {
                                if ((iB5 & 224) != 192) {
                                    throw mx2.a();
                                }
                                iB = bc0Var.b(16) | ((iB5 & 31) << 16);
                            }
                            HashMap map2 = ax0.Z;
                            if (iB < 0 || iB >= 900) {
                                break;
                            }
                            ax0Var = (ax0) ax0.Z.get(Integer.valueOf(iB));
                            if (ax0Var == null) {
                                throw mx2.a();
                            }
                        } else if (iOrdinal == 7) {
                            z4 = true;
                            z3 = true;
                        } else if (iOrdinal == 8) {
                            z = true;
                            z4 = true;
                            int i51 = iB2;
                            if (gl5Var2 != gl5Var3) {
                                wt1 wt1Var = new wt1(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, ni2Var.toString(), i51, iB3, ax0Var != null ? z3 ? 4 : z ? 6 : 2 : z3 ? 3 : z ? 5 : 1);
                                wt1Var.g = Integer.valueOf(i44);
                                return wt1Var;
                            }
                            iB2 = i51;
                            ni2Var2 = ni2Var;
                            z5 = z;
                        } else if (iOrdinal != 9) {
                            int iB6 = bc0Var.b(gl5Var2.a(np9VarC));
                            int iOrdinal2 = gl5Var2.ordinal();
                            if (iOrdinal2 == 1) {
                                dt1.R(bc0Var, sb, iB6);
                            } else if (iOrdinal2 == 2) {
                                dt1.N(bc0Var, sb, iB6, z4);
                            } else if (iOrdinal2 == 4) {
                                dt1.O(bc0Var, sb, iB6, ax0Var, arrayList, map);
                            } else {
                                if (iOrdinal2 != 6) {
                                    throw mx2.a();
                                }
                                dt1.Q(bc0Var, sb, iB6);
                            }
                        } else {
                            int iB7 = bc0Var.b(4);
                            int iB8 = bc0Var.b(gl5Var2.a(np9VarC));
                            if (iB7 == 1) {
                                dt1.P(bc0Var, sb, iB8);
                            }
                        }
                        z = z5;
                        int i512 = iB2;
                        if (gl5Var2 != gl5Var3) {
                        }
                    } else {
                        if (bc0Var.a() < 16) {
                            throw mx2.a();
                        }
                        iB2 = bc0Var.b(8);
                        iB3 = bc0Var.b(8);
                        z = z5;
                        int i5122 = iB2;
                        if (gl5Var2 != gl5Var3) {
                        }
                    }
                } else {
                    ni2Var = ni2Var2;
                }
                z = z5;
                int i51222 = iB2;
                if (gl5Var2 != gl5Var3) {
                }
            } catch (IllegalArgumentException unused2) {
                throw mx2.a();
            }
        }
    }

    public wd g(float f, float f2, int i, int i2) {
        wd wdVarB;
        wd wdVarB2;
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        ac0 ac0Var = (ac0) this.Y;
        int iMin = Math.min(ac0Var.X - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw nw5.a();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(ac0Var.Y - 1, i2 + i3) - iMax2;
        if (iMin2 < f3) {
            throw nw5.a();
        }
        ac0 ac0Var2 = (ac0) this.Y;
        xd xdVar = new xd(ac0Var2, iMax, iMax2, iMin, iMin2, f);
        int i4 = xdVar.e;
        int i5 = xdVar.c;
        int i6 = i4 + i5;
        int i7 = xdVar.f;
        int i8 = (i7 / 2) + xdVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !ac0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!ac0Var2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (xdVar.a(iArr) && (wdVarB2 = xdVar.b(i10, i11, iArr)) != null) {
                        return wdVarB2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (xdVar.a(iArr) && (wdVarB = xdVar.b(i10, i6, iArr)) != null) {
                return wdVarB;
            }
        }
        ArrayList arrayList = xdVar.b;
        if (arrayList.isEmpty()) {
            throw nw5.a();
        }
        return (wd) arrayList.get(0);
    }

    @Override // defpackage.a07
    public Object get() {
        b07 b07Var = (b07) this.Y;
        if (b07Var != null) {
            return b07Var.get();
        }
        w57.m();
        return null;
    }

    public ao2 h(qc4 qc4Var, ArrayList arrayList, int i, List list) {
        if (i < arrayList.size()) {
            int i2 = i + 1;
            ao2 ao2VarH = h(qc4Var, arrayList, i2, i81.a1(arrayList.get(i), list));
            return ao2VarH instanceof wn2 ? ao2VarH : h(qc4Var, arrayList, i2, list);
        }
        LinkedHashSet linkedHashSetS0 = kz7.s0(qc4Var.c, list);
        o32.z("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + linkedHashSetS0 + ", useCases = " + qc4Var.g);
        ArrayList arrayList2 = new ArrayList(j81.r0(linkedHashSetS0, 10));
        Iterator it = linkedHashSetS0.iterator();
        while (it.hasNext()) {
            arrayList2.add(((o73) it.next()).a());
        }
        Iterator it2 = i81.s1(i81.w1(arrayList2)).iterator();
        while (true) {
            if (it2.hasNext()) {
                do2 do2Var = (do2) it2.next();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : linkedHashSetS0) {
                    if (((o73) obj).a() == do2Var) {
                        arrayList3.add(obj);
                    }
                }
                if (arrayList3.size() > 1) {
                    break;
                }
            } else {
                cp0 cp0Var = (cp0) this.Y;
                ag7 ag7Var = new ag7(linkedHashSetS0);
                Iterator it3 = linkedHashSetS0.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        o73 o73Var = (o73) it3.next();
                        if (!o73Var.b(cp0Var, qc4Var)) {
                            o32.z("CameraInfoInternal", o73Var + " is not supported.");
                            break;
                        }
                    } else {
                        try {
                            lo8.h(cp0Var, qc4Var, ag7Var);
                            return new wn2(new ag7(linkedHashSetS0));
                        } catch (IllegalArgumentException | qr0 e) {
                            if (o32.P(3, "CameraInfoInternal")) {
                                Log.d("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e);
                            }
                        }
                    }
                }
            }
        }
        return xn2.a;
    }

    @Override // defpackage.k23
    public void i(Throwable th) {
        Object obj;
        switch (this.X) {
            case 16:
                ((qj0) this.Y).c(th);
                return;
            case 17:
            default:
                lu1 lu1Var = (lu1) this.Y;
                zm2 zm2Var = new zm2((Object) lu1Var, (byte) 6);
                if (kl8.p()) {
                    zm2Var.run();
                } else {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    d6.w("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(new vl5((Object) zm2Var, (Object) countDownLatch, (byte) 16)));
                    try {
                        if (!countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
                            throw new IllegalStateException("Timeout to wait main thread execution");
                        }
                    } catch (InterruptedException e) {
                        throw new id1(e);
                    }
                }
                cs0 cs0Var = (cs0) lu1Var.i0;
                if (cs0Var != null) {
                    cs0Var.getClass();
                    hq0 hq0Var = cs0Var.n;
                    hq0Var.getClass();
                    n81.x0(hq0Var.n, new t0(lu1Var, (byte) 17));
                    cs0 cs0Var2 = (cs0) lu1Var.i0;
                    cs0Var2.getClass();
                    synchronized (cs0Var2.b) {
                        try {
                            cs0Var2.e.removeCallbacksAndMessages("retry_token");
                            int iD = wl1.D(cs0Var2.p);
                            if (iD == 0) {
                                cs0Var2.p = 5;
                                obj = sl3.Z;
                            } else {
                                if (iD == 1) {
                                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                                }
                                if (iD == 2 || iD == 3) {
                                    cs0Var2.p = 5;
                                    cs0.a(cs0Var2.r);
                                    cs0Var2.q = sg0.T(new vl1((Object) cs0Var2, (byte) 4));
                                }
                                obj = cs0Var2.q;
                            }
                        } finally {
                        }
                    }
                } else {
                    obj = sl3.Z;
                }
                obj.getClass();
                synchronized (lu1Var.Y) {
                    lu1Var.Z = null;
                    lu1Var.h0 = obj;
                    ((HashMap) lu1Var.k0).clear();
                    ((HashSet) lu1Var.l0).clear();
                }
                lu1Var.k(null, null);
                return;
            case 18:
                ((nk3) this.Y).close();
                return;
            case 19:
                ((hj3) this.Y).close();
                return;
            case 20:
                ((kj3) this.Y).d.b(gm2.a(th, 2000));
                return;
        }
    }

    public pj8 j() {
        qd2 qd2VarA = qd2.a();
        if (qd2VarA.c() == 1) {
            return new wl3(true);
        }
        e86 e86VarN = n62.N(Boolean.FALSE);
        kw1 kw1Var = new kw1(e86VarN, this);
        qd2VarA.a.writeLock().lock();
        try {
            if (qd2VarA.c == 1 || qd2VarA.c == 2) {
                qd2VarA.d.post(new od2(Arrays.asList(kw1Var), qd2VarA.c, null));
            } else {
                qd2VarA.b.add(kw1Var);
            }
            qd2VarA.a.writeLock().unlock();
            return e86VarN;
        } catch (Throwable th) {
            qd2VarA.a.writeLock().unlock();
            throw th;
        }
    }

    public void l(zk0 zk0Var) {
        if (zk0Var.b) {
            return;
        }
        cd9 cd9Var = (cd9) this.Y;
        synchronized (((ArrayList) cd9Var.i0)) {
            ((ArrayList) cd9Var.i0).remove(zk0Var);
        }
    }

    public void m(long j, long j2) {
        zv1 zv1Var = (zv1) this.Y;
        jm2 jm2Var = zv1Var.s;
        boolean z = true;
        w02.A(j >= 0 || j == -9223372036854775807L);
        jm2Var.b = j;
        if (j2 <= 0 && j2 != -1) {
            z = false;
        }
        w02.B(z, "Invalid file size = %s", j2);
        jm2Var.c = j2;
        ce9 ce9Var = zv1Var.u;
        ce9Var.getClass();
        ce9Var.d();
        ce9Var.j.d(null, 4, 0, 0).b();
    }

    public boolean n(p74 p74Var) {
        if (!p74Var.H()) {
            gq3.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((sd8) this.Y).remove(p74Var);
    }

    @Override // defpackage.rj0
    public Object o(qj0 qj0Var) {
        l23 l23Var = (l23) this.Y;
        d6.w("The result can only set once!", l23Var.Y == null);
        l23Var.Y = qj0Var;
        return "FutureChain[" + l23Var + "]";
    }

    @Override // defpackage.qs
    public Object q(kq7 kq7Var, Float f, Float f2, h13 h13Var, s88 s88Var) {
        Object objJ = y32.j(kq7Var, f.floatValue(), oz.e(0.0f, f2.floatValue(), 28), (jt1) this.Y, h13Var, s88Var);
        return objJ == jm1.X ? objJ : (no) objJ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0092, code lost:
    
        if (r2 != r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0094, code lost:
    
        r0 = r5 - r19;
        r2 = r8;
        r0 = java.lang.Math.sqrt((r2 * r2) + (r0 * r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
    
        return Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float s(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        double dSqrt;
        int i11;
        or1 or1Var;
        int i12;
        int i13 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int iAbs = Math.abs(i7 - i5);
        int i14 = i8 - i6;
        int iAbs2 = Math.abs(i14);
        int i15 = 2;
        int i16 = (-iAbs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i5;
                i10 = i15;
                break;
            }
            int i23 = z ? i21 : i20;
            boolean z2 = z;
            int i24 = z ? i20 : i21;
            i9 = i5;
            if (i22 == i13) {
                i11 = i13;
                i12 = i6;
                or1Var = this;
            } else {
                i11 = 0;
                or1Var = this;
                i12 = i6;
            }
            if (i11 == ((ac0) or1Var.Y).b(i23, i24)) {
                if (i22 == 2) {
                    double d = i20 - i9;
                    double d2 = i21 - i12;
                    dSqrt = Math.sqrt((d2 * d2) + (d * d));
                    break;
                }
                i22++;
            }
            i16 += iAbs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i10 = 2;
                    break;
                }
                i21 += i18;
                i16 -= iAbs;
            }
            i20 += i17;
            i5 = i9;
            i6 = i12;
            z = z2;
            i13 = 1;
            i15 = 2;
        }
        return (float) dSqrt;
    }

    public float t(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        ac0 ac0Var = (ac0) this.Y;
        float fS = s(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = ac0Var.X;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = ac0Var.Y;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (s(i, i2, (int) (((i5 - i) * f2) + i), i6) + fS) - 1.0f;
    }

    public String toString() {
        switch (this.X) {
            case 7:
                return ((sd8) this.Y).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ or1(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    public /* synthetic */ or1(byte b, boolean z) {
        this.X = b;
    }

    public or1(GZIPInputStream gZIPInputStream) {
        this.X = (byte) 22;
        this.Y = new bx0(gZIPInputStream, cx0.a);
    }
}
