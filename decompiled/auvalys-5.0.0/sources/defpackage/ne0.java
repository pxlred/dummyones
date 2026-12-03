package defpackage;

import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ne0 {
    public static final byte[] a;

    static {
        String str = ao9.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(i86 i86Var) {
        int i = i86Var.b;
        i86Var.O(4);
        if (i86Var.m() != 1751411826) {
            i += 4;
        }
        i86Var.N(i);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static void b(defpackage.i86 r49, int r50, int r51, int r52, int r53, java.lang.String r54, boolean r55, defpackage.z92 r56, defpackage.ke0 r57, int r58) throws defpackage.m86 {
        /*
            Method dump skipped, instructions count: 3200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne0.b(i86, int, int, int, int, java.lang.String, boolean, z92, ke0, int):void");
    }

    public static ie0 c(int i, i86 i86Var) {
        i86Var.N(i + 12);
        i86Var.O(1);
        d(i86Var);
        i86Var.O(2);
        int iA = i86Var.A();
        if ((iA & 128) != 0) {
            i86Var.O(2);
        }
        if ((iA & 64) != 0) {
            i86Var.O(i86Var.A());
        }
        if ((iA & 32) != 0) {
            i86Var.O(2);
        }
        i86Var.O(1);
        d(i86Var);
        String strC = tj5.c(i86Var.A());
        if ("audio/mpeg".equals(strC) || "audio/vnd.dts".equals(strC) || "audio/vnd.dts.hd".equals(strC)) {
            return new ie0(strC, null, -1L, -1L);
        }
        i86Var.O(4);
        long jC = i86Var.C();
        long jC2 = i86Var.C();
        i86Var.O(1);
        int iD = d(i86Var);
        long j = jC2;
        byte[] bArr = new byte[iD];
        i86Var.k(bArr, 0, iD);
        if (j <= 0) {
            j = -1;
        }
        return new ie0(strC, bArr, j, jC > 0 ? jC : -1L);
    }

    public static int d(i86 i86Var) {
        int iA = i86Var.A();
        int i = iA & 127;
        while ((iA & 128) == 128) {
            iA = i86Var.A();
            i = (i << 7) | (iA & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        r9 = r14.m();
        r10 = r14.m();
        r11 = r11 - 16;
        r12 = new byte[r11];
        r14.k(r12, 0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0099, code lost:
    
        r11 = new defpackage.w75(r8, r12, r10, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
    
        defpackage.fo0.z("Failed to parse metadata entry with key: ", r8, "MetadataUtil");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ac, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static li5 f(un5 un5Var) {
        w75 w75Var;
        vn5 vn5VarE = un5Var.e(1751411826);
        vn5 vn5VarE2 = un5Var.e(1801812339);
        vn5 vn5VarE3 = un5Var.e(1768715124);
        if (vn5VarE == null || vn5VarE2 == null || vn5VarE3 == null) {
            return null;
        }
        i86 i86Var = vn5VarE.Z;
        i86Var.N(16);
        if (i86Var.m() != 1835299937) {
            return null;
        }
        i86 i86Var2 = vn5VarE2.Z;
        i86Var2.N(12);
        int iM = i86Var2.m();
        String[] strArr = new String[iM];
        for (int i = 0; i < iM; i++) {
            int iM2 = i86Var2.m();
            i86Var2.O(4);
            strArr[i] = i86Var2.y(iM2 - 8, StandardCharsets.UTF_8);
        }
        i86 i86Var3 = vn5VarE3.Z;
        i86Var3.N(8);
        ArrayList arrayList = new ArrayList();
        while (i86Var3.a() > 8) {
            int i2 = i86Var3.b;
            int iM3 = i86Var3.m();
            int iM4 = i86Var3.m() - 1;
            if (iM4 < 0 || iM4 >= iM) {
                wl1.z("Skipped metadata with unknown key index: ", iM4, "BoxParsers");
            } else {
                String str = strArr[iM4];
                int i3 = i2 + iM3;
                while (true) {
                    int i4 = i86Var3.b;
                    if (i4 >= i3) {
                        break;
                    }
                    int iM5 = i86Var3.m();
                    if (i86Var3.m() == 1684108385) {
                        break;
                    }
                    i86Var3.N(i4 + iM5);
                }
                if (w75Var == null) {
                    arrayList.add(w75Var);
                }
            }
            i86Var3.N(i2 + iM3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new li5(arrayList);
    }

    public static co5 g(i86 i86Var) {
        long jU;
        long jU2;
        i86Var.N(8);
        if (e(i86Var.m()) == 0) {
            jU = i86Var.C();
            jU2 = i86Var.C();
        } else {
            jU = i86Var.u();
            jU2 = i86Var.u();
        }
        return new co5(jU, jU2, i86Var.C());
    }

    public static Pair h(i86 i86Var, int i, int i2) throws m86 {
        Integer num;
        qc9 qc9Var;
        Pair pairCreate;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        int i5 = i86Var.b;
        while (i5 - i < i2) {
            i86Var.N(i5);
            int iM = i86Var.m();
            d6.t("childAtomSize must be positive", iM > 0);
            if (i86Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer numValueOf = null;
                String strY = null;
                while (i6 - i5 < iM) {
                    i86Var.N(i6);
                    int iM2 = i86Var.m();
                    int iM3 = i86Var.m();
                    if (iM3 == 1718775137) {
                        numValueOf = Integer.valueOf(i86Var.m());
                    } else if (iM3 == 1935894637) {
                        i86Var.O(4);
                        strY = i86Var.y(4, StandardCharsets.UTF_8);
                    } else if (iM3 == 1935894633) {
                        i8 = i6;
                        i7 = iM2;
                    }
                    i6 += iM2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strY) || "cbc1".equals(strY) || "cens".equals(strY) || "cbcs".equals(strY)) {
                    d6.t("frma atom is mandatory", numValueOf != null);
                    d6.t("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            num = numValueOf;
                            qc9Var = null;
                            break;
                        }
                        i86Var.N(i9);
                        int iM4 = i86Var.m();
                        if (i86Var.m() == 1952804451) {
                            int iE = e(i86Var.m());
                            i86Var.O(1);
                            if (iE == 0) {
                                i86Var.O(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int iA = i86Var.A();
                                i3 = iA & 15;
                                i4 = (iA & 240) >> 4;
                            }
                            if (i86Var.A() == 1) {
                                num2 = numValueOf;
                                z = true;
                            } else {
                                num2 = numValueOf;
                                z = false;
                            }
                            int iA2 = i86Var.A();
                            byte[] bArr2 = new byte[16];
                            i86Var.k(bArr2, 0, 16);
                            if (z && iA2 == 0) {
                                int iA3 = i86Var.A();
                                byte[] bArr3 = new byte[iA3];
                                i86Var.k(bArr3, 0, iA3);
                                bArr = bArr3;
                            }
                            num = num2;
                            qc9Var = new qc9(z, strY, iA2, bArr2, i4, i3, bArr);
                        } else {
                            i9 += iM4;
                        }
                    }
                    d6.t("tenc atom is mandatory", qc9Var != null);
                    String str = ao9.a;
                    pairCreate = Pair.create(num, qc9Var);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += iM;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0964  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ke0 i(i86 i86Var, me0 me0Var, String str, z92 z92Var, boolean z) throws m86 {
        int i;
        int i2;
        z92 z92Var2;
        int i3;
        int i4;
        int i5;
        String str2;
        String str3;
        int iJ;
        int i6;
        String str4;
        String str5;
        int i7;
        aj0 aj0Var;
        int i8;
        int i9;
        int i10;
        byte[] bArrCopyOfRange;
        int i11;
        int i12;
        int i13;
        int iG;
        int i14;
        int i15;
        int iG2;
        int i16;
        int i17;
        int iJ2;
        v81 v81Var;
        v81 v81Var2;
        int i18;
        int i19;
        int i20;
        n85 n85Var;
        String str6;
        int i21;
        int iA;
        int iA2;
        String str7;
        z92 z92VarA;
        int i22;
        String str8;
        jd7 jd7VarN;
        i86 i86Var2 = i86Var;
        me0 me0Var2 = me0Var;
        String str9 = str;
        int i23 = me0Var2.a;
        i86Var2.N(12);
        int iM = i86Var2.m();
        ke0 ke0Var = new ke0(iM);
        int i24 = 0;
        while (i24 < iM) {
            int i25 = i86Var2.b;
            int iM2 = i86Var2.m();
            String str10 = "childAtomSize must be positive";
            d6.t("childAtomSize must be positive", iM2 > 0);
            int iM3 = i86Var2.m();
            int i26 = 8;
            String str11 = null;
            if (iM3 == 1635148593 || iM3 == 1635148595 || iM3 == 1701733238 || iM3 == 1831958048 || iM3 == 1836070006 || iM3 == 1752589105 || iM3 == 1751479857 || iM3 == 1987470129 || iM3 == 1987471665 || iM3 == 1932670515 || iM3 == 1211250227 || iM3 == 1748121139 || iM3 == 1987063864 || iM3 == 1987063865 || iM3 == 1635135537 || iM3 == 1685479798 || iM3 == 1685479729 || iM3 == 1685481573 || iM3 == 1685481521 || iM3 == 1634760241 || iM3 == 1684108849) {
                int i27 = me0Var2.c;
                i86Var2.N(i25 + 16);
                i86Var2.O(16);
                int iH = i86Var2.H();
                int iH2 = i86Var2.H();
                i86Var2.O(50);
                int i28 = i86Var2.b;
                i = i24;
                if (iM3 == 1701733238) {
                    Pair pairH = h(i86Var2, i25, iM2);
                    if (pairH != null) {
                        iM3 = ((Integer) pairH.first).intValue();
                        if (z92Var == null) {
                            i2 = i25;
                            z92VarA = null;
                        } else {
                            i2 = i25;
                            z92VarA = z92Var.a(((qc9) pairH.second).b);
                        }
                        ((qc9[]) ke0Var.c)[i] = (qc9) pairH.second;
                    } else {
                        i2 = i25;
                        z92VarA = z92Var;
                    }
                    i86Var2.N(i28);
                    z92Var2 = z92VarA;
                } else {
                    i2 = i25;
                    z92Var2 = z92Var;
                }
                z92 z92Var3 = z92Var2;
                i3 = i23;
                i4 = iM;
                int i29 = i28;
                int i30 = 8;
                List listN = null;
                aj0 aj0Var2 = null;
                ByteBuffer byteBuffer = null;
                String string = null;
                byte[] bArr = null;
                ln0 ln0VarB = null;
                ge0 ge0Var = null;
                ie0 ie0Var = null;
                String str12 = iM3 == 1831958048 ? "video/mpeg" : iM3 == 1211250227 ? "video/3gpp" : null;
                float fE = 1.0f;
                int i31 = -1;
                int i32 = -1;
                int i33 = -1;
                int i34 = -1;
                boolean z2 = false;
                int i35 = -1;
                int i36 = -1;
                int i37 = -1;
                int i38 = -1;
                int i39 = 8;
                while (i29 - i2 < iM2) {
                    i86Var2.N(i29);
                    int i40 = i86Var2.b;
                    int i41 = i29;
                    int iM4 = i86Var2.m();
                    if (iM4 == 0 && i86Var2.b - i2 == iM2) {
                        break;
                    }
                    d6.t(str10, iM4 > 0);
                    int iM5 = i86Var2.m();
                    int i42 = iM2;
                    if (iM5 == 1635148611) {
                        d6.t(str11, str12 == null);
                        i86Var2.N(i40 + 8);
                        e70 e70VarA = e70.a(i86Var2);
                        listN = e70VarA.a;
                        ke0Var.a = e70VarA.b;
                        float f = !z2 ? e70VarA.k : fE;
                        str7 = e70VarA.l;
                        int i43 = e70VarA.j;
                        int i44 = e70VarA.g;
                        int i45 = e70VarA.h;
                        int i46 = e70VarA.i;
                        int i47 = e70VarA.e;
                        i30 = e70VarA.f;
                        i8 = iM3;
                        str4 = str10;
                        iJ = i46;
                        fE = f;
                        i36 = i43;
                        i7 = i47;
                        aj0Var = aj0Var2;
                        i34 = i44;
                        i33 = i45;
                        i9 = i26;
                        str12 = "video/avc";
                    } else {
                        int i48 = iM3;
                        if (iM5 == 1752589123) {
                            d6.t(null, str12 == null);
                            i86Var2.N(i40 + 8);
                            v93 v93VarA = v93.a(i86Var2, false, null);
                            listN = v93VarA.a;
                            ke0Var.a = v93VarA.b;
                            float f2 = !z2 ? v93VarA.l : fE;
                            int i49 = v93VarA.m;
                            int i50 = v93VarA.c;
                            str7 = v93VarA.n;
                            int i51 = v93VarA.k;
                            if (i51 != -1) {
                                i31 = i51;
                            }
                            int i52 = v93VarA.d;
                            int i53 = v93VarA.e;
                            int i54 = v93VarA.h;
                            int i55 = v93VarA.i;
                            int i56 = v93VarA.j;
                            int i57 = v93VarA.f;
                            i30 = v93VarA.g;
                            aj0Var = v93VarA.o;
                            str4 = str10;
                            i37 = i53;
                            i38 = i52;
                            fE = f2;
                            i33 = i55;
                            i9 = i26;
                            iJ = i56;
                            i7 = i57;
                            i8 = i48;
                            str12 = "video/hevc";
                            i36 = i49;
                            i34 = i54;
                            i35 = i50;
                        } else {
                            int i58 = i31;
                            if (iM5 == 1818785347) {
                                d6.t("lhvC must follow hvcC atom", "video/hevc".equals(str12));
                                d6.t("must have at least two layers", aj0Var2 != null && ((fm3) aj0Var2.X).size() >= 2);
                                i86Var2.N(i40 + 8);
                                aj0Var2.getClass();
                                v93 v93VarA2 = v93.a(i86Var2, true, aj0Var2);
                                d6.t("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", ke0Var.a == v93VarA2.b);
                                int i59 = v93VarA2.h;
                                if (i59 != -1) {
                                    d6.t("colorSpace must be the same for both views", i34 == i59);
                                }
                                int i60 = v93VarA2.i;
                                if (i60 != -1) {
                                    d6.t("colorRange must be the same for both views", i33 == i60);
                                }
                                int i61 = v93VarA2.j;
                                if (i61 != -1) {
                                    d6.t("colorTransfer must be the same for both views", i32 == i61);
                                }
                                d6.t("bitdepthLuma must be the same for both views", i39 == v93VarA2.f);
                                d6.t("bitdepthChroma must be the same for both views", i30 == v93VarA2.g);
                                if (listN != null) {
                                    cm3 cm3VarJ = fm3.j();
                                    cm3VarJ.d(listN);
                                    cm3VarJ.d(v93VarA2.a);
                                    listN = cm3VarJ.f();
                                } else {
                                    d6.t("initializationData must be already set from hvcC atom", false);
                                }
                                string = v93VarA2.n;
                                str12 = "video/mv-hevc";
                                iJ = i32;
                                str4 = str10;
                                i7 = i39;
                                aj0Var = aj0Var2;
                                i9 = i26;
                                i8 = i48;
                                i31 = i58;
                            } else {
                                int i62 = 7;
                                if (iM5 == 1987470147) {
                                    d6.t(null, str12 == null);
                                    i86Var2.N(i40 + 8);
                                    try {
                                        if (i86Var2.m() != 0) {
                                            throw m86.a(null, "Unsupported VVC version");
                                        }
                                        int iA3 = i86Var2.A();
                                        int i63 = (iA3 >> 1) & 3;
                                        boolean z3 = (iA3 & 1) != 0;
                                        int i64 = i63 + 1;
                                        str6 = "L";
                                        if (z3) {
                                            i86Var2.O(1);
                                            int iA4 = (i86Var2.A() >> 4) & 7;
                                            iA = (i86Var2.A() >> 5) & 7;
                                            int iA5 = i86Var2.A() & 63;
                                            int iA6 = i86Var2.A();
                                            int i65 = (iA6 >> 1) & 127;
                                            str6 = (iA6 & 1) != 0 ? "H" : "L";
                                            iA2 = i86Var2.A();
                                            i86Var2.O(iA5);
                                            int i66 = 1;
                                            if (iA4 > 1) {
                                                int iA7 = i86Var2.A();
                                                int i67 = 0;
                                                while (i67 < iA4 - 1) {
                                                    if (((iA7 >> (7 - i67)) & i66) != 0) {
                                                        i86Var2.O(i66);
                                                    }
                                                    i67++;
                                                    i66 = 1;
                                                }
                                            }
                                            i86Var2.O(i86Var2.A() * 4);
                                            i86Var2.O(6);
                                            i21 = i65;
                                        } else {
                                            i21 = 0;
                                            iA = 0;
                                            iA2 = 0;
                                        }
                                        int iA8 = i86Var2.A();
                                        int i68 = i86Var2.b;
                                        int i69 = iA;
                                        int i70 = 0;
                                        int i71 = 0;
                                        while (i71 < iA8) {
                                            int i72 = i33;
                                            int iA9 = i86Var2.A() & 31;
                                            int i73 = i71;
                                            int iH3 = (iA9 == 13 || iA9 == 12) ? 1 : i86Var2.H();
                                            int i74 = 0;
                                            while (i74 < iH3) {
                                                int i75 = i70;
                                                int iH4 = i86Var2.H();
                                                i86Var2.O(iH4);
                                                i74++;
                                                i70 = iH4 + 4 + i75;
                                            }
                                            i71 = i73 + 1;
                                            i33 = i72;
                                        }
                                        int i76 = i33;
                                        i86Var2.N(i68);
                                        byte[] bArr2 = new byte[i70];
                                        int i77 = 0;
                                        int i78 = 0;
                                        while (i77 < iA8) {
                                            int iA10 = i86Var2.A() & 31;
                                            int i79 = iA8;
                                            int iH5 = (iA10 == 13 || iA10 == 12) ? 1 : i86Var2.H();
                                            int i80 = 0;
                                            while (i80 < iH5) {
                                                int i81 = iH5;
                                                int iH6 = i86Var2.H();
                                                System.arraycopy(oz.u, 0, bArr2, i78, 4);
                                                int i82 = i78 + 4;
                                                i86Var2.k(bArr2, i82, iH6);
                                                i78 = i82 + iH6;
                                                i80++;
                                                iH5 = i81;
                                                i77 = i77;
                                                i32 = i32;
                                            }
                                            i77++;
                                            iA8 = i79;
                                        }
                                        iJ = i32;
                                        Locale locale = Locale.US;
                                        String str13 = "vvc1." + i21 + "." + str6 + iA2;
                                        listN = fm3.n(bArr2);
                                        int i83 = i69 + 8;
                                        ke0Var.a = i64;
                                        string = str13;
                                        str12 = "video/vvc";
                                        str4 = str10;
                                        i30 = i83;
                                        i7 = i30;
                                        aj0Var = aj0Var2;
                                        i9 = i26;
                                        i8 = i48;
                                        i31 = i58;
                                        i33 = i76;
                                        i36 = 16;
                                    } catch (ArrayIndexOutOfBoundsException e) {
                                        throw m86.a(e, "Error parsing VVC configuration");
                                    }
                                } else {
                                    iJ = i32;
                                    int i84 = i33;
                                    if (iM5 == 1986361461) {
                                        i86Var2.N(i40 + 8);
                                        int i85 = i86Var2.b;
                                        n85 n85Var2 = null;
                                        while (i85 - i40 < iM4) {
                                            i86Var2.N(i85);
                                            int iM6 = i86Var2.m();
                                            d6.t(str10, iM6 > 0);
                                            if (i86Var2.m() == 1702454643) {
                                                i86Var2.N(i85 + 8);
                                                int i86 = i86Var2.b;
                                                while (true) {
                                                    if (i86 - i85 >= iM6) {
                                                        i19 = i30;
                                                        i20 = i85;
                                                        n85Var = null;
                                                        break;
                                                    }
                                                    i86Var2.N(i86);
                                                    int iM7 = i86Var2.m();
                                                    d6.t(str10, iM7 > 0);
                                                    if (i86Var2.m() == 1937011305) {
                                                        i86Var2.O(4);
                                                        int iA11 = i86Var2.A();
                                                        i19 = i30;
                                                        boolean z4 = (iA11 & 1) == 1;
                                                        i20 = i85;
                                                        boolean z5 = (iA11 & 2) == 2;
                                                        boolean z6 = (iA11 & 8) == i26;
                                                        pz pzVar = new pz();
                                                        pzVar.a = z4;
                                                        pzVar.b = z5;
                                                        pzVar.c = z6;
                                                        n85Var = new n85(pzVar, (byte) 14);
                                                    } else {
                                                        i86 += iM7;
                                                        i26 = 8;
                                                    }
                                                }
                                                n85Var2 = n85Var;
                                            } else {
                                                i19 = i30;
                                                i20 = i85;
                                            }
                                            i85 = i20 + iM6;
                                            i30 = i19;
                                            i26 = 8;
                                        }
                                        i6 = i30;
                                        n85 n85Var3 = n85Var2 == null ? null : new n85(n85Var2, (byte) 15);
                                        if (n85Var3 != null) {
                                            pz pzVar2 = (pz) ((n85) n85Var3.Y).Y;
                                            boolean z7 = pzVar2.c;
                                            if (aj0Var2 == null || ((fm3) aj0Var2.X).size() < 2) {
                                                i18 = i58;
                                                if (i18 == -1) {
                                                    i31 = z7 ? 5 : 4;
                                                } else {
                                                    i31 = i18;
                                                }
                                                str4 = str10;
                                                i7 = i39;
                                                aj0Var = aj0Var2;
                                                i8 = i48;
                                            } else {
                                                d6.t("both eye views must be marked as available", pzVar2.a && pzVar2.b);
                                                d6.t("for MV-HEVC, eye_views_reversed must be set to false", !z7);
                                                i18 = i58;
                                                i31 = i18;
                                                str4 = str10;
                                                i7 = i39;
                                                aj0Var = aj0Var2;
                                                i8 = i48;
                                            }
                                        } else {
                                            i18 = i58;
                                            i31 = i18;
                                            str4 = str10;
                                            i7 = i39;
                                            aj0Var = aj0Var2;
                                            i8 = i48;
                                        }
                                    } else {
                                        i6 = i30;
                                        int i87 = i58;
                                        if (iM5 == 1685480259 || iM5 == 1685485123 || iM5 == 1685485379) {
                                            str4 = str10;
                                            str5 = str12;
                                            i7 = i39;
                                            aj0Var = aj0Var2;
                                            i8 = i48;
                                            i9 = 8;
                                            i31 = i87;
                                            iJ = iJ;
                                            ln0VarB = ln0.b(i86Var2);
                                        } else if (iM5 == 1987076931) {
                                            d6.t(null, str12 == null);
                                            str12 = i48 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                            i86Var2.N(i40 + 12);
                                            byte bA = (byte) i86Var2.A();
                                            byte bA2 = (byte) i86Var2.A();
                                            int iA12 = i86Var2.A();
                                            int i88 = iA12 >> 4;
                                            byte b = (byte) ((iA12 >> 1) & 7);
                                            if (str12.equals("video/x-vnd.on2.vp9")) {
                                                byte[] bArr3 = a71.a;
                                                listN = fm3.n(new byte[]{1, 1, bA, 2, 1, bA2, 3, 1, (byte) i88, 4, 1, b});
                                            }
                                            boolean z8 = (iA12 & 1) != 0;
                                            int iA13 = i86Var2.A();
                                            int iA14 = i86Var2.A();
                                            i34 = v81.i(iA13);
                                            int i89 = z8 ? 1 : 2;
                                            iJ = v81.j(iA14);
                                            i7 = i88;
                                            i8 = i48;
                                            str4 = str10;
                                            aj0Var = aj0Var2;
                                            i33 = i89;
                                            i9 = 8;
                                            i31 = i87;
                                            i30 = i7;
                                        } else {
                                            int i90 = 11;
                                            if (iM5 == 1635135811) {
                                                int i91 = iM4 - 8;
                                                byte[] bArr4 = new byte[i91];
                                                i86Var2.k(bArr4, 0, i91);
                                                listN = fm3.n(bArr4);
                                                i86Var2.N(i40 + 8);
                                                byte[] bArr5 = i86Var2.a;
                                                bv0 bv0Var = new bv0(bArr5.length, bArr5);
                                                bv0Var.m(i86Var2.b * 8);
                                                bv0Var.p(1);
                                                int iG3 = bv0Var.g(3);
                                                bv0Var.o(6);
                                                boolean zF = bv0Var.f();
                                                boolean zF2 = bv0Var.f();
                                                int i92 = -1;
                                                if (iG3 == 2 && zF) {
                                                    int i93 = zF2 ? 12 : 10;
                                                    i13 = zF2 ? 12 : 10;
                                                    i11 = i93;
                                                } else if (iG3 <= 2) {
                                                    int i94 = zF ? 10 : 8;
                                                    i13 = zF ? 10 : 8;
                                                    i11 = i94;
                                                } else {
                                                    i11 = -1;
                                                    i12 = -1;
                                                    bv0Var.o(13);
                                                    bv0Var.n();
                                                    iG = bv0Var.g(4);
                                                    if (iG == 1) {
                                                        r55.V("BoxParsers", "Unsupported obu_type: " + iG);
                                                        v81Var2 = new v81(-1, -1, -1, null, i11, i12);
                                                    } else if (bv0Var.f()) {
                                                        r55.V("BoxParsers", "Unsupported obu_extension_flag");
                                                        v81Var2 = new v81(-1, -1, -1, null, i11, i12);
                                                    } else {
                                                        boolean zF3 = bv0Var.f();
                                                        bv0Var.n();
                                                        if (!zF3 || bv0Var.g(8) <= 127) {
                                                            int iG4 = bv0Var.g(3);
                                                            bv0Var.n();
                                                            if (bv0Var.f()) {
                                                                r55.V("BoxParsers", "Unsupported reduced_still_picture_header");
                                                                v81Var2 = new v81(-1, -1, -1, null, i11, i12);
                                                            } else if (bv0Var.f()) {
                                                                r55.V("BoxParsers", "Unsupported timing_info_present_flag");
                                                                v81Var2 = new v81(-1, -1, -1, null, i11, i12);
                                                            } else if (bv0Var.f()) {
                                                                r55.V("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                                v81Var2 = new v81(-1, -1, -1, null, i11, i12);
                                                            } else {
                                                                int i95 = 5;
                                                                int iG5 = bv0Var.g(5);
                                                                int i96 = 0;
                                                                while (i96 <= iG5) {
                                                                    bv0Var.o(12);
                                                                    if (bv0Var.g(i95) > i62) {
                                                                        bv0Var.n();
                                                                    }
                                                                    i96++;
                                                                    i95 = 5;
                                                                    i62 = 7;
                                                                }
                                                                int iG6 = bv0Var.g(4);
                                                                int iG7 = bv0Var.g(4);
                                                                bv0Var.o(iG6 + 1);
                                                                bv0Var.o(iG7 + 1);
                                                                if (bv0Var.f()) {
                                                                    i14 = 7;
                                                                    bv0Var.o(7);
                                                                } else {
                                                                    i14 = 7;
                                                                }
                                                                bv0Var.o(i14);
                                                                boolean zF4 = bv0Var.f();
                                                                if (zF4) {
                                                                    bv0Var.o(2);
                                                                }
                                                                if (bv0Var.f()) {
                                                                    iG2 = 2;
                                                                    i15 = 1;
                                                                } else {
                                                                    i15 = 1;
                                                                    iG2 = bv0Var.g(1);
                                                                }
                                                                if (iG2 > 0 && !bv0Var.f()) {
                                                                    bv0Var.o(i15);
                                                                }
                                                                if (zF4) {
                                                                    bv0Var.o(3);
                                                                }
                                                                bv0Var.o(3);
                                                                boolean zF5 = bv0Var.f();
                                                                if (iG4 == 2 && zF5) {
                                                                    bv0Var.n();
                                                                }
                                                                boolean z9 = iG4 != 1 && bv0Var.f();
                                                                if (bv0Var.f()) {
                                                                    int iG8 = bv0Var.g(8);
                                                                    int iG9 = bv0Var.g(8);
                                                                    int iG10 = (!z9 && iG8 == 1 && iG9 == 13 && bv0Var.g(8) == 0) ? 1 : bv0Var.g(1);
                                                                    int i97 = v81.i(iG8);
                                                                    int i98 = iG10 == 1 ? 1 : 2;
                                                                    i16 = i97;
                                                                    i17 = i11;
                                                                    iJ2 = v81.j(iG9);
                                                                    i92 = i98;
                                                                } else {
                                                                    i16 = -1;
                                                                    i17 = i11;
                                                                    iJ2 = -1;
                                                                }
                                                                v81Var = new v81(i16, i92, iJ2, null, i17, i12);
                                                                int i99 = v81Var.e;
                                                                int i100 = v81Var.f;
                                                                i34 = v81Var.a;
                                                                int i101 = v81Var.b;
                                                                iJ = v81Var.c;
                                                                i8 = i48;
                                                                str4 = str10;
                                                                i33 = i101;
                                                                i7 = i99;
                                                                aj0Var = aj0Var2;
                                                                i9 = 8;
                                                                i31 = i87;
                                                                str12 = "video/av01";
                                                                i30 = i100;
                                                            }
                                                        } else {
                                                            r55.V("BoxParsers", "Excessive obu_size");
                                                            v81Var2 = new v81(-1, -1, -1, null, i11, i12);
                                                        }
                                                    }
                                                    v81Var = v81Var2;
                                                    int i992 = v81Var.e;
                                                    int i1002 = v81Var.f;
                                                    i34 = v81Var.a;
                                                    int i1012 = v81Var.b;
                                                    iJ = v81Var.c;
                                                    i8 = i48;
                                                    str4 = str10;
                                                    i33 = i1012;
                                                    i7 = i992;
                                                    aj0Var = aj0Var2;
                                                    i9 = 8;
                                                    i31 = i87;
                                                    str12 = "video/av01";
                                                    i30 = i1002;
                                                }
                                                i12 = i13;
                                                bv0Var.o(13);
                                                bv0Var.n();
                                                iG = bv0Var.g(4);
                                                if (iG == 1) {
                                                }
                                                v81Var = v81Var2;
                                                int i9922 = v81Var.e;
                                                int i10022 = v81Var.f;
                                                i34 = v81Var.a;
                                                int i10122 = v81Var.b;
                                                iJ = v81Var.c;
                                                i8 = i48;
                                                str4 = str10;
                                                i33 = i10122;
                                                i7 = i9922;
                                                aj0Var = aj0Var2;
                                                i9 = 8;
                                                i31 = i87;
                                                str12 = "video/av01";
                                                i30 = i10022;
                                            } else {
                                                if (iM5 == 1668050025) {
                                                    ByteBuffer byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                    byteBufferOrder.position(21);
                                                    byteBufferOrder.putShort(i86Var2.x());
                                                    byteBufferOrder.putShort(i86Var2.x());
                                                    byteBuffer = byteBufferOrder;
                                                    i8 = i48;
                                                    str4 = str10;
                                                    i7 = i39;
                                                    aj0Var = aj0Var2;
                                                } else if (iM5 == 1835295606) {
                                                    ByteBuffer byteBufferOrder2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                    short sX = i86Var2.x();
                                                    short sX2 = i86Var2.x();
                                                    short sX3 = i86Var2.x();
                                                    short sX4 = i86Var2.x();
                                                    i8 = i48;
                                                    short sX5 = i86Var2.x();
                                                    str4 = str10;
                                                    short sX6 = i86Var2.x();
                                                    String str14 = str12;
                                                    short sX7 = i86Var2.x();
                                                    i7 = i39;
                                                    short sX8 = i86Var2.x();
                                                    long jC = i86Var2.C();
                                                    long jC2 = i86Var2.C();
                                                    aj0Var = aj0Var2;
                                                    byteBufferOrder2.position(1);
                                                    byteBufferOrder2.putShort(sX5);
                                                    byteBufferOrder2.putShort(sX6);
                                                    byteBufferOrder2.putShort(sX);
                                                    byteBufferOrder2.putShort(sX2);
                                                    byteBufferOrder2.putShort(sX3);
                                                    byteBufferOrder2.putShort(sX4);
                                                    byteBufferOrder2.putShort(sX7);
                                                    byteBufferOrder2.putShort(sX8);
                                                    byteBufferOrder2.putShort((short) (jC / 10000));
                                                    byteBufferOrder2.putShort((short) (jC2 / 10000));
                                                    byteBuffer = byteBufferOrder2;
                                                    str12 = str14;
                                                } else {
                                                    i8 = i48;
                                                    str4 = str10;
                                                    str5 = str12;
                                                    i7 = i39;
                                                    aj0Var = aj0Var2;
                                                    if (iM5 == 1681012275) {
                                                        d6.t(null, str5 == null);
                                                        i31 = i87;
                                                        str12 = "video/3gpp";
                                                    } else if (iM5 == 1702061171) {
                                                        d6.t(null, str5 == null);
                                                        ie0 ie0VarC = c(i40, i86Var2);
                                                        String str15 = (String) ie0VarC.Z;
                                                        byte[] bArr6 = (byte[]) ie0VarC.h0;
                                                        if (bArr6 != null) {
                                                            listN = fm3.n(bArr6);
                                                        }
                                                        ie0Var = ie0VarC;
                                                        str12 = str15;
                                                    } else {
                                                        if (iM5 == 1651798644) {
                                                            i86Var2.N(i40 + 8);
                                                            i86Var2.O(4);
                                                            i31 = i87;
                                                            ge0Var = new ge0(i86Var2.C(), i86Var2.C());
                                                        } else {
                                                            if (iM5 == 1885434736) {
                                                                i86Var2.N(i40 + 8);
                                                                fE = i86Var2.E() / i86Var2.E();
                                                                str12 = str5;
                                                                i33 = i84;
                                                                i9 = 8;
                                                                z2 = true;
                                                            } else if (iM5 == 1937126244) {
                                                                int i102 = i40 + 8;
                                                                while (true) {
                                                                    if (i102 - i40 >= iM4) {
                                                                        bArrCopyOfRange = null;
                                                                        break;
                                                                    }
                                                                    i86Var2.N(i102);
                                                                    int iM8 = i86Var2.m();
                                                                    if (i86Var2.m() == 1886547818) {
                                                                        bArrCopyOfRange = Arrays.copyOfRange(i86Var2.a, i102, iM8 + i102);
                                                                        break;
                                                                    }
                                                                    i102 += iM8;
                                                                }
                                                                i31 = i87;
                                                                bArr = bArrCopyOfRange;
                                                            } else if (iM5 == 1936995172) {
                                                                int iA15 = i86Var2.A();
                                                                i86Var2.O(3);
                                                                if (iA15 == 0) {
                                                                    int iA16 = i86Var2.A();
                                                                    if (iA16 == 0) {
                                                                        i87 = 0;
                                                                    } else if (iA16 == 1) {
                                                                        i87 = 1;
                                                                    } else if (iA16 == 2) {
                                                                        i87 = 2;
                                                                    } else if (iA16 == 3) {
                                                                        i87 = 3;
                                                                    }
                                                                }
                                                                i31 = i87;
                                                            } else if (iM5 == 1634760259) {
                                                                int i103 = iM4 - 12;
                                                                byte[] bArr7 = new byte[i103];
                                                                i86Var2.N(i40 + 12);
                                                                i86Var2.k(bArr7, 0, i103);
                                                                byte[] bArr8 = a71.a;
                                                                w02.y(i103, "Invalid APV CSD length: %s", i103 >= 17);
                                                                byte b2 = bArr7[0];
                                                                w02.y(b2, "Invalid APV CSD version: %s", b2 == 1);
                                                                int i104 = bArr7[5] & 255;
                                                                int i105 = bArr7[6] & 255;
                                                                int i106 = bArr7[7] & 255;
                                                                String str16 = ao9.a;
                                                                Locale locale2 = Locale.US;
                                                                StringBuilder sbU = u06.u("apv1.apvf", i104, ".apvl", i105, ".apvb");
                                                                sbU.append(i106);
                                                                string = sbU.toString();
                                                                listN = fm3.n(bArr7);
                                                                i86 i86Var3 = new i86(bArr7);
                                                                bv0 bv0Var2 = new bv0(i103, bArr7);
                                                                i9 = 8;
                                                                bv0Var2.m(i86Var3.b * 8);
                                                                bv0Var2.p(1);
                                                                int iG11 = bv0Var2.g(8);
                                                                int i107 = 0;
                                                                int i108 = -1;
                                                                int i109 = -1;
                                                                int i110 = -1;
                                                                int i111 = -1;
                                                                int i112 = -1;
                                                                while (i107 < iG11) {
                                                                    bv0Var2.p(1);
                                                                    int iG12 = bv0Var2.g(8);
                                                                    int i113 = i112;
                                                                    int i114 = i111;
                                                                    int iG13 = i110;
                                                                    int iJ3 = i109;
                                                                    int i115 = i108;
                                                                    int i116 = 0;
                                                                    while (i116 < iG12) {
                                                                        bv0Var2.o(6);
                                                                        boolean zF6 = bv0Var2.f();
                                                                        bv0Var2.n();
                                                                        bv0Var2.p(i90);
                                                                        bv0Var2.o(4);
                                                                        iG13 = bv0Var2.g(4) + 8;
                                                                        bv0Var2.p(1);
                                                                        if (zF6) {
                                                                            int iG14 = bv0Var2.g(8);
                                                                            int iG15 = bv0Var2.g(8);
                                                                            bv0Var2.p(1);
                                                                            boolean zF7 = bv0Var2.f();
                                                                            int i117 = v81.i(iG14);
                                                                            i114 = zF7 ? 1 : 2;
                                                                            iJ3 = v81.j(iG15);
                                                                            i113 = i117;
                                                                        }
                                                                        i116++;
                                                                        i115 = iG13;
                                                                        i90 = 11;
                                                                    }
                                                                    i107++;
                                                                    i108 = i115;
                                                                    i109 = iJ3;
                                                                    i110 = iG13;
                                                                    i111 = i114;
                                                                    i112 = i113;
                                                                    i90 = 11;
                                                                }
                                                                str12 = "video/apv";
                                                                iJ = i109;
                                                                i7 = i110;
                                                                i33 = i111;
                                                                i34 = i112;
                                                                i31 = i87;
                                                                i30 = i108;
                                                            } else {
                                                                i9 = 8;
                                                                if (iM5 == 1668246642) {
                                                                    i10 = iJ;
                                                                    if (i34 == -1 && i10 == -1) {
                                                                        int iM9 = i86Var2.m();
                                                                        if (iM9 == 1852009592 || iM9 == 1852009571) {
                                                                            int iH7 = i86Var2.H();
                                                                            int iH8 = i86Var2.H();
                                                                            i86Var2.O(2);
                                                                            boolean z10 = iM4 == 19 && (i86Var2.A() & 128) != 0;
                                                                            i34 = v81.i(iH7);
                                                                            i33 = z10 ? 1 : 2;
                                                                            iJ = v81.j(iH8);
                                                                            str12 = str5;
                                                                        } else {
                                                                            r55.p0("BoxParsers", "Unsupported color type: ".concat(uf0.b(iM9)));
                                                                        }
                                                                    }
                                                                } else {
                                                                    i10 = iJ;
                                                                }
                                                                i31 = i87;
                                                                iJ = i10;
                                                            }
                                                            i31 = i87;
                                                            i30 = i6;
                                                        }
                                                        str12 = str5;
                                                    }
                                                }
                                                i33 = i84;
                                                i9 = 8;
                                                i31 = i87;
                                                i30 = i6;
                                            }
                                        }
                                        str12 = str5;
                                        i33 = i84;
                                        i30 = i6;
                                    }
                                    i33 = i84;
                                    i30 = i6;
                                    i9 = 8;
                                }
                                i29 = i41 + iM4;
                                i26 = i9;
                                iM3 = i8;
                                iM2 = i42;
                                str10 = str4;
                                i32 = iJ;
                                i39 = i7;
                                aj0Var2 = aj0Var;
                                str11 = null;
                            }
                            i29 = i41 + iM4;
                            i26 = i9;
                            iM3 = i8;
                            iM2 = i42;
                            str10 = str4;
                            i32 = iJ;
                            i39 = i7;
                            aj0Var2 = aj0Var;
                            str11 = null;
                        }
                    }
                    string = str7;
                    i29 = i41 + iM4;
                    i26 = i9;
                    iM3 = i8;
                    iM2 = i42;
                    str10 = str4;
                    i32 = iJ;
                    i39 = i7;
                    aj0Var2 = aj0Var;
                    str11 = null;
                }
                int i118 = i30;
                int i119 = i31;
                i5 = iM2;
                String str17 = str12;
                int i120 = i39;
                int i121 = i33;
                int i122 = i32;
                if (ln0VarB != null) {
                    str2 = ln0VarB.Y;
                    str3 = "video/dolby-vision";
                } else {
                    str2 = string;
                    str3 = str17;
                }
                if (str3 == null) {
                    str9 = str;
                } else {
                    ix2 ix2Var = new ix2();
                    ix2Var.a = Integer.toString(i3);
                    ix2Var.n = tj5.k(str3);
                    ix2Var.j = str2;
                    ix2Var.u = iH;
                    ix2Var.v = iH2;
                    ix2Var.w = i38;
                    ix2Var.x = i37;
                    ix2Var.A = fE;
                    ix2Var.z = i27;
                    ix2Var.B = bArr;
                    ix2Var.C = i119;
                    ix2Var.q = listN;
                    ix2Var.p = i36;
                    ix2Var.E = i35;
                    ix2Var.r = z92Var3;
                    str9 = str;
                    ix2Var.d = str9;
                    ix2Var.D = new v81(i34, i121, i122, byteBuffer != null ? byteBuffer.array() : null, i120, i118);
                    ge0 ge0Var2 = ge0Var;
                    if (ge0Var2 != null) {
                        ix2Var.h = i52.W(ge0Var2.a);
                        ix2Var.i = i52.W(ge0Var2.b);
                    } else {
                        ie0 ie0Var2 = ie0Var;
                        if (ie0Var2 != null) {
                            ix2Var.h = i52.W(ie0Var2.X);
                            ix2Var.i = i52.W(ie0Var2.Y);
                        }
                    }
                    ke0Var.d = new jx2(ix2Var);
                }
            } else {
                if (iM3 == 1836069985 || iM3 == 1701733217 || iM3 == 1633889587 || iM3 == 1700998451 || iM3 == 1633889588 || iM3 == 1835823201 || iM3 == 1685353315 || iM3 == 1685353317 || iM3 == 1685353320 || iM3 == 1685353324 || iM3 == 1685353336 || iM3 == 1935764850 || iM3 == 1935767394 || iM3 == 1819304813 || iM3 == 1936684916 || iM3 == 1953984371 || iM3 == 778924082 || iM3 == 778924083 || iM3 == 1835557169 || iM3 == 1835560241 || iM3 == 1634492771 || iM3 == 1634492791 || iM3 == 1970037111 || iM3 == 1332770163 || iM3 == 1716281667 || iM3 == 1767992678 || iM3 == 1768973165 || iM3 == 1718641517) {
                    i86Var2 = i86Var;
                    i25 = i25;
                    b(i86Var2, iM3, i25, iM2, me0Var2.a, str9, z, z92Var, ke0Var, i24);
                    str9 = str;
                } else if (iM3 == 1414810956 || iM3 == 1954034535 || iM3 == 2004251764 || iM3 == 1937010800 || iM3 == 1664495672 || iM3 == 1836070003) {
                    i86Var2.N(i25 + 16);
                    String str18 = "application/ttml+xml";
                    long j = Long.MAX_VALUE;
                    if (iM3 != 1414810956) {
                        if (iM3 == 1954034535) {
                            int i123 = iM2 - 16;
                            byte[] bArr9 = new byte[i123];
                            i86Var2.k(bArr9, 0, i123);
                            jd7VarN = fm3.n(bArr9);
                            str18 = "application/x-quicktime-tx3g";
                            i22 = i25;
                        } else {
                            if (iM3 == 2004251764) {
                                str18 = "application/x-mp4-vtt";
                            } else if (iM3 == 1937010800) {
                                j = 0;
                            } else if (iM3 == 1664495672) {
                                ke0Var.b = true;
                                str18 = "application/x-mp4-cea-608";
                            } else {
                                if (iM3 != 1836070003) {
                                    w57.m();
                                    return null;
                                }
                                int i124 = i86Var2.b;
                                i86Var2.O(4);
                                if (i86Var2.m() == 1702061171) {
                                    byte[] bArr10 = (byte[]) c(i124, i86Var2).h0;
                                    if (bArr10 == null || bArr10.length != 64) {
                                        i22 = i25;
                                        i86Var2 = i86Var;
                                        i5 = iM2;
                                        i = i24;
                                        i3 = i23;
                                        i4 = iM;
                                        i2 = i22;
                                    } else {
                                        int i125 = me0Var2.d;
                                        int i126 = me0Var2.e;
                                        w02.L(bArr10.length == 64);
                                        ArrayList arrayList = new ArrayList(16);
                                        int i127 = 0;
                                        while (i127 < bArr10.length - 3) {
                                            byte[] bArr11 = bArr10;
                                            int iV = i52.v(bArr10[i127], bArr10[i127 + 1], bArr10[i127 + 2], bArr11[i127 + 3]);
                                            int i128 = (iV >> 16) & 255;
                                            int i129 = ((iV >> 8) & 255) - 128;
                                            int i130 = (iV & 255) - 128;
                                            arrayList.add(String.format("%06x", Integer.valueOf(ao9.h(((i130 * 17790) / 10000) + i128, 0, 255) | (ao9.h((i128 - ((i130 * 3455) / 10000)) - ((i129 * 7169) / 10000), 0, 255) << 8) | (ao9.h(((i129 * 14075) / 10000) + i128, 0, 255) << 16))));
                                            i127 += 4;
                                            bArr10 = bArr11;
                                            i25 = i25;
                                        }
                                        i22 = i25;
                                        StringBuilder sbU2 = u06.u("size: ", i125, "x", i126, "\npalette: ");
                                        ln0 ln0Var = new ln0(", ", (byte) 3);
                                        Iterator it = arrayList.iterator();
                                        StringBuilder sb = new StringBuilder();
                                        ln0Var.a(sb, it);
                                        sbU2.append(sb.toString());
                                        sbU2.append("\n");
                                        String string2 = sbU2.toString();
                                        String str19 = ao9.a;
                                        jd7VarN = fm3.n(string2.getBytes(StandardCharsets.UTF_8));
                                        str8 = "application/vobsub";
                                    }
                                } else {
                                    i22 = i25;
                                    str8 = null;
                                    jd7VarN = null;
                                }
                                str18 = str8;
                            }
                            i22 = i25;
                            jd7VarN = null;
                        }
                        long j2 = j;
                        if (str18 != null) {
                            ix2 ix2Var2 = new ix2();
                            ix2Var2.a = Integer.toString(i23);
                            ix2Var2.n = tj5.k(str18);
                            ix2Var2.d = str9;
                            ix2Var2.s = j2;
                            ix2Var2.q = jd7VarN;
                            ke0Var.d = new jx2(ix2Var2);
                        }
                        i86Var2 = i86Var;
                        i5 = iM2;
                        i = i24;
                        i3 = i23;
                        i4 = iM;
                        i2 = i22;
                    } else {
                        i22 = i25;
                        jd7VarN = null;
                        long j22 = j;
                        if (str18 != null) {
                        }
                        i86Var2 = i86Var;
                        i5 = iM2;
                        i = i24;
                        i3 = i23;
                        i4 = iM;
                        i2 = i22;
                    }
                } else if (iM3 == 1835365492) {
                    i86Var2.N(i25 + 16);
                    if (iM3 == 1835365492) {
                        i86Var2.v();
                        String strV = i86Var2.v();
                        if (strV != null) {
                            ix2 ix2Var3 = new ix2();
                            ix2Var3.a = Integer.toString(i23);
                            ix2Var3.n = tj5.k(strV);
                            ke0Var.d = new jx2(ix2Var3);
                        }
                    }
                } else if (iM3 == 1667329389) {
                    ix2 ix2Var4 = new ix2();
                    ix2Var4.a = Integer.toString(i23);
                    ix2Var4.n = tj5.k("application/x-camera-motion");
                    ke0Var.d = new jx2(ix2Var4);
                }
                i2 = i25;
                i5 = iM2;
                i = i24;
                i3 = i23;
                i4 = iM;
            }
            i86Var2.N(i2 + i5);
            i24 = i + 1;
            me0Var2 = me0Var;
            i23 = i3;
            iM = i4;
        }
        return ke0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e8, code lost:
    
        r26 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList j(un5 un5Var, g33 g33Var, long j, z92 z92Var, boolean z, boolean z2, r13 r13Var, boolean z3) {
        int i;
        long j2;
        long jS;
        long j3;
        int i2;
        int i3;
        long j4;
        long j5;
        long jS2;
        int i4;
        int i5;
        int i6;
        String str;
        vn5 vn5VarE;
        long[] jArr;
        long[] jArr2;
        jx2 jx2Var;
        jx2 jx2Var2;
        r13 r13Var2;
        pc9 pc9Var;
        un5 un5VarD;
        Pair pairCreate;
        je0 le0Var;
        boolean z4;
        ArrayList arrayList;
        int iE;
        int iE2;
        int iE3;
        boolean z5;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long[] jArr3;
        long[] jArr4;
        int[] iArrCopyOf;
        int i7;
        boolean z6;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        int[] iArr2;
        long j6;
        long j7;
        int i11;
        int[] iArr3;
        ArrayList arrayList4;
        long j8;
        long[] jArr5;
        long j9;
        long j10;
        wc9 wc9Var;
        ArrayList arrayList5;
        boolean z7;
        int[] iArr4;
        int i12;
        int i13;
        wc9 wc9Var2;
        long jS3;
        un5 un5Var2 = un5Var;
        ArrayList arrayList6 = un5Var2.i0;
        ArrayList arrayList7 = new ArrayList();
        int i14 = 0;
        while (i14 < arrayList6.size()) {
            un5 un5Var3 = (un5) arrayList6.get(i14);
            if (un5Var3.Y != 1953653099) {
                arrayList = arrayList6;
                arrayList5 = arrayList7;
                i = i14;
            } else {
                vn5 vn5VarE2 = un5Var2.e(1836476516);
                vn5VarE2.getClass();
                un5 un5VarD2 = un5Var3.d(1835297121);
                un5VarD2.getClass();
                vn5 vn5VarE3 = un5VarD2.e(1751411826);
                vn5VarE3.getClass();
                i86 i86Var = vn5VarE3.Z;
                i86Var.N(16);
                int iM = i86Var.m();
                int i15 = iM == 1936684398 ? 1 : iM == 1986618469 ? 2 : (iM == 1952807028 || iM == 1935832172 || iM == 1937072756 || iM == 1668047728 || iM == 1937072752) ? 3 : iM == 1835365473 ? 5 : -1;
                int i16 = 1;
                i = i14;
                if (i15 == -1) {
                    r13Var2 = r13Var;
                    pc9Var = null;
                    j2 = 0;
                } else {
                    j2 = 0;
                    vn5 vn5VarE4 = un5Var3.e(1953196132);
                    vn5VarE4.getClass();
                    i86 i86Var2 = vn5VarE4.Z;
                    i86Var2.N(8);
                    int iE4 = e(i86Var2.m());
                    i86Var2.O(iE4 != 0 ? 16 : 8);
                    int iM2 = i86Var2.m();
                    i86Var2.O(4);
                    int i17 = i86Var2.b;
                    int i18 = iE4 == 0 ? 4 : 8;
                    int i19 = 0;
                    while (true) {
                        jS = -9223372036854775807L;
                        if (i19 >= i18) {
                            i86Var2.O(i18);
                            break;
                        }
                        if (i86Var2.a[i17 + i19] != -1) {
                            long jC = iE4 == 0 ? i86Var2.C() : i86Var2.G();
                            if (jC == 0) {
                                break;
                            }
                            j3 = jC;
                        } else {
                            i19++;
                        }
                    }
                    i86Var2.O(10);
                    int iH = i86Var2.H();
                    i86Var2.O(4);
                    int iM3 = i86Var2.m();
                    int iM4 = i86Var2.m();
                    i86Var2.O(4);
                    int iM5 = i86Var2.m();
                    int iM6 = i86Var2.m();
                    if (iM3 == 0 && iM4 == 65536 && ((iM5 == -65536 || iM5 == 65536) && iM6 == 0)) {
                        i2 = 90;
                    } else if (iM3 == 0 && iM4 == -65536 && ((iM5 == 65536 || iM5 == -65536) && iM6 == 0)) {
                        i2 = 270;
                    } else if ((iM3 == -65536 || iM3 == 65536) && iM4 == 0 && iM5 == 0 && iM6 == -65536) {
                        i2 = 180;
                    } else {
                        i3 = 0;
                        i86Var2.O(16);
                        short sX = i86Var2.x();
                        i86Var2.O(2);
                        me0 me0Var = new me0(iM2, iH, i3, sX, i86Var2.x(), j3);
                        j4 = j != -9223372036854775807L ? j3 : j;
                        long j11 = g(vn5VarE2.Z).c;
                        if (j4 != -9223372036854775807L) {
                            j5 = j11;
                            jS2 = -9223372036854775807L;
                        } else {
                            String str2 = ao9.a;
                            j5 = j11;
                            jS2 = ao9.S(j4, 1000000L, j5, RoundingMode.DOWN);
                        }
                        un5 un5VarD3 = un5VarD2.d(1835626086);
                        un5VarD3.getClass();
                        un5 un5VarD4 = un5VarD3.d(1937007212);
                        un5VarD4.getClass();
                        vn5 vn5VarE5 = un5VarD2.e(1835296868);
                        vn5VarE5.getClass();
                        i86 i86Var3 = vn5VarE5.Z;
                        i86Var3.N(8);
                        int iE5 = e(i86Var3.m());
                        i86Var3.O(iE5 != 0 ? 8 : 16);
                        long jC2 = i86Var3.C();
                        int i20 = i86Var3.b;
                        i4 = iE5 != 0 ? 4 : 8;
                        i5 = 0;
                        while (true) {
                            if (i5 < i4) {
                                i86Var3.O(i4);
                                break;
                            }
                            if (i86Var3.a[i20 + i5] != -1) {
                                long jC3 = iE5 == 0 ? i86Var3.C() : i86Var3.G();
                                if (jC3 != 0) {
                                    String str3 = ao9.a;
                                    jS = ao9.S(jC3, 1000000L, jC2, RoundingMode.DOWN);
                                }
                            } else {
                                i5++;
                            }
                        }
                        long j12 = jS;
                        int iH2 = i86Var3.H();
                        char[] cArr = {(char) (((iH2 >> 10) & 31) + 96), (char) (((iH2 >> 5) & 31) + 96), (char) ((iH2 & 31) + 96)};
                        for (i6 = 0; i6 < 3; i6++) {
                            char c = cArr[i6];
                            if (c < 'a' || c > 'z') {
                                str = null;
                                break;
                            }
                        }
                        str = new String(cArr);
                        vn5VarE = un5VarD4.e(1937011556);
                        if (vn5VarE != null) {
                            r55.p0("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                        } else {
                            ke0 ke0VarI = i(vn5VarE.Z, me0Var, str, z92Var, z2);
                            if (z || (un5VarD = un5Var3.d(1701082227)) == null) {
                                jArr = null;
                                jArr2 = null;
                                jx2Var = (jx2) ke0VarI.d;
                                if (jx2Var == null) {
                                    int i21 = me0Var.b;
                                    if (i21 != 0) {
                                        tn5 tn5Var = new tn5(i21);
                                        ix2 ix2VarA = jx2Var.a();
                                        li5 li5Var = ((jx2) ke0VarI.d).l;
                                        ix2VarA.k = li5Var != null ? li5Var.a(tn5Var) : new li5(tn5Var);
                                        jx2Var2 = new jx2(ix2VarA);
                                    } else {
                                        jx2Var2 = jx2Var;
                                    }
                                    r13Var2 = r13Var;
                                    pc9Var = new pc9(me0Var.a, i15, jC2, j5, jS2, j12, jx2Var2, ke0VarI.b ? 1 : 0, (qc9[]) ke0VarI.c, ke0VarI.a, jArr, jArr2);
                                }
                            } else {
                                vn5 vn5VarE6 = un5VarD.e(1701606260);
                                if (vn5VarE6 == null) {
                                    pairCreate = null;
                                } else {
                                    i86 i86Var4 = vn5VarE6.Z;
                                    i86Var4.N(8);
                                    int iE6 = e(i86Var4.m());
                                    int iE7 = i86Var4.E();
                                    long[] jArr6 = new long[iE7];
                                    long[] jArr7 = new long[iE7];
                                    int i22 = 0;
                                    while (i22 < iE7) {
                                        int i23 = i22;
                                        int i24 = i16;
                                        jArr6[i23] = iE6 == i24 ? i86Var4.G() : i86Var4.C();
                                        jArr7[i23] = iE6 == i24 ? i86Var4.u() : i86Var4.m();
                                        if (i86Var4.x() != 1) {
                                            qi0.n("Unsupported media rate.");
                                            return null;
                                        }
                                        i86Var4.O(2);
                                        i22 = i23 + 1;
                                        i16 = 1;
                                    }
                                    pairCreate = Pair.create(jArr6, jArr7);
                                }
                                if (pairCreate != null) {
                                    long[] jArr8 = (long[]) pairCreate.first;
                                    jArr2 = (long[]) pairCreate.second;
                                    jArr = jArr8;
                                }
                                jx2Var = (jx2) ke0VarI.d;
                                if (jx2Var == null) {
                                }
                            }
                        }
                        r13Var2 = r13Var;
                        pc9Var = null;
                    }
                    i3 = i2;
                    i86Var2.O(16);
                    short sX2 = i86Var2.x();
                    i86Var2.O(2);
                    me0 me0Var2 = new me0(iM2, iH, i3, sX2, i86Var2.x(), j3);
                    if (j != -9223372036854775807L) {
                    }
                    long j112 = g(vn5VarE2.Z).c;
                    if (j4 != -9223372036854775807L) {
                    }
                    un5 un5VarD32 = un5VarD2.d(1835626086);
                    un5VarD32.getClass();
                    un5 un5VarD42 = un5VarD32.d(1937007212);
                    un5VarD42.getClass();
                    vn5 vn5VarE52 = un5VarD2.e(1835296868);
                    vn5VarE52.getClass();
                    i86 i86Var32 = vn5VarE52.Z;
                    i86Var32.N(8);
                    int iE52 = e(i86Var32.m());
                    i86Var32.O(iE52 != 0 ? 8 : 16);
                    long jC22 = i86Var32.C();
                    int i202 = i86Var32.b;
                    if (iE52 != 0) {
                    }
                    i5 = 0;
                    while (true) {
                        if (i5 < i4) {
                        }
                        i5++;
                    }
                    long j122 = jS;
                    int iH22 = i86Var32.H();
                    char[] cArr2 = {(char) (((iH22 >> 10) & 31) + 96), (char) (((iH22 >> 5) & 31) + 96), (char) ((iH22 & 31) + 96)};
                    while (i6 < 3) {
                    }
                    str = new String(cArr2);
                    vn5VarE = un5VarD42.e(1937011556);
                    if (vn5VarE != null) {
                    }
                    r13Var2 = r13Var;
                    pc9Var = null;
                }
                pc9 pc9VarA = (pc9) r13Var2.apply(pc9Var);
                if (pc9VarA == null) {
                    arrayList = arrayList6;
                    arrayList5 = arrayList7;
                } else {
                    jx2 jx2Var3 = pc9VarA.g;
                    un5 un5VarD5 = un5Var3.d(1835297121);
                    un5VarD5.getClass();
                    un5 un5VarD6 = un5VarD5.d(1835626086);
                    un5VarD6.getClass();
                    un5 un5VarD7 = un5VarD6.d(1937007212);
                    un5VarD7.getClass();
                    vn5 vn5VarE7 = un5VarD7.e(1937011578);
                    if (vn5VarE7 != null) {
                        le0Var = new my5(vn5VarE7, jx2Var3);
                    } else {
                        vn5 vn5VarE8 = un5VarD7.e(1937013298);
                        if (vn5VarE8 == null) {
                            throw m86.a(null, "Track has no sample table size information");
                        }
                        le0Var = new le0(vn5VarE8);
                    }
                    int iO = le0Var.o();
                    if (iO == 0) {
                        arrayList5 = arrayList7;
                        wc9Var = new wc9(pc9VarA, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
                        arrayList = arrayList6;
                    } else {
                        if (pc9VarA.b == 2) {
                            long j13 = pc9VarA.f;
                            if (j13 > j2) {
                                ix2 ix2VarA2 = jx2Var3.a();
                                ix2VarA2.y = iO / (j13 / 1000000.0f);
                                pc9VarA = pc9VarA.a(new jx2(ix2VarA2));
                            }
                        }
                        jx2 jx2Var4 = pc9VarA.g;
                        vn5 vn5VarE9 = un5VarD7.e(1937007471);
                        if (vn5VarE9 == null) {
                            vn5VarE9 = un5VarD7.e(1668232756);
                            vn5VarE9.getClass();
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i86 i86Var5 = vn5VarE9.Z;
                        vn5 vn5VarE10 = un5VarD7.e(1937011555);
                        vn5VarE10.getClass();
                        i86 i86Var6 = vn5VarE10.Z;
                        vn5 vn5VarE11 = un5VarD7.e(1937011827);
                        vn5VarE11.getClass();
                        i86 i86Var7 = vn5VarE11.Z;
                        vn5 vn5VarE12 = un5VarD7.e(1937011571);
                        i86 i86Var8 = vn5VarE12 != null ? vn5VarE12.Z : null;
                        vn5 vn5VarE13 = un5VarD7.e(1668576371);
                        i86 i86Var9 = vn5VarE13 != null ? vn5VarE13.Z : null;
                        he0 he0Var = new he0(i86Var6, i86Var5, z4);
                        i86Var7.N(12);
                        int iE8 = i86Var7.E() - 1;
                        int iE9 = i86Var7.E();
                        arrayList = arrayList6;
                        int iE10 = i86Var7.E();
                        if (i86Var9 != null) {
                            i86Var9.N(12);
                            iE = i86Var9.E();
                        } else {
                            iE = 0;
                        }
                        if (i86Var8 != null) {
                            i86Var8.N(12);
                            iE2 = i86Var8.E();
                            if (iE2 > 0) {
                                iE3 = i86Var8.E() - 1;
                                int iH3 = le0Var.h();
                                i86 i86Var10 = i86Var9;
                                String str4 = jx2Var4.o;
                                z5 = iH3 == -1 && ("audio/raw".equals(str4) || "audio/g711-mlaw".equals(str4) || "audio/g711-alaw".equals(str4)) && iE8 == 0 && iE == 0 && iE2 == 0;
                                ArrayList arrayList8 = new ArrayList();
                                boolean z8 = i86Var8 != null;
                                if (z5) {
                                    long[] jArr9 = z3 ? new long[0] : new long[iO];
                                    int[] iArrCopyOf2 = z3 ? new int[0] : new int[iO];
                                    je0 je0Var = le0Var;
                                    long[] jArr10 = z3 ? new long[0] : new long[iO];
                                    int i25 = iE2;
                                    int[] iArr5 = z3 ? new int[0] : new int[iO];
                                    arrayList2 = arrayList7;
                                    int i26 = iE8;
                                    int i27 = iE;
                                    int i28 = iE10;
                                    int i29 = i25;
                                    long j14 = j2;
                                    long j15 = j14;
                                    long j16 = j15;
                                    int i30 = 0;
                                    int iM7 = 0;
                                    int i31 = 0;
                                    int iE11 = 0;
                                    int i32 = iE9;
                                    int iE12 = iE3;
                                    i86 i86Var11 = i86Var8;
                                    int i33 = 0;
                                    while (true) {
                                        if (i33 >= iO) {
                                            arrayList3 = arrayList8;
                                            jArr3 = jArr9;
                                            jArr4 = jArr10;
                                            iArrCopyOf = iArr5;
                                            i7 = i31;
                                            break;
                                        }
                                        boolean zA = true;
                                        while (i31 == 0) {
                                            zA = he0Var.a();
                                            if (!zA) {
                                                break;
                                            }
                                            j16 = he0Var.d;
                                            i31 = he0Var.c;
                                            arrayList8 = arrayList8;
                                            i28 = i28;
                                        }
                                        int i34 = i28;
                                        ArrayList arrayList9 = arrayList8;
                                        if (zA) {
                                            if (i86Var10 != null) {
                                                while (iE11 == 0 && i27 > 0) {
                                                    iE11 = i86Var10.E();
                                                    iM7 = i86Var10.m();
                                                    i27--;
                                                }
                                                iE11--;
                                            }
                                            int iP = je0Var.p();
                                            int i35 = iO;
                                            long j17 = iP;
                                            j15 += j17;
                                            if (iP > i30) {
                                                i30 = iP;
                                            }
                                            if (z3) {
                                                i11 = i30;
                                                iArr3 = iArrCopyOf2;
                                            } else {
                                                jArr9[i33] = j16;
                                                iArrCopyOf2[i33] = iP;
                                                i11 = i30;
                                                iArr3 = iArrCopyOf2;
                                                jArr10[i33] = j14 + iM7;
                                                iArr5[i33] = i86Var11 == null ? 1 : 0;
                                                if (i33 == iE12) {
                                                    iArr5[i33] = 1;
                                                    arrayList4 = arrayList9;
                                                    arrayList4.add(Integer.valueOf(i33));
                                                }
                                                if (i86Var11 != null && i33 == iE12 && i29 - 1 > 0) {
                                                    iE12 = i86Var11.E() - 1;
                                                }
                                                int i36 = iM7;
                                                int i37 = i34;
                                                ArrayList arrayList10 = arrayList4;
                                                j14 += i37;
                                                i32--;
                                                if (i32 != 0 && i26 > 0) {
                                                    int iE13 = i86Var7.E();
                                                    int iM8 = i86Var7.m();
                                                    i26--;
                                                    i32 = iE13;
                                                    i37 = iM8;
                                                }
                                                j16 += j17;
                                                i31--;
                                                i33++;
                                                iArrCopyOf2 = iArr3;
                                                iO = i35;
                                                iM7 = i36;
                                                arrayList8 = arrayList10;
                                                i28 = i37;
                                                i30 = i11;
                                            }
                                            arrayList4 = arrayList9;
                                            if (i86Var11 != null) {
                                                iE12 = i86Var11.E() - 1;
                                            }
                                            int i362 = iM7;
                                            int i372 = i34;
                                            ArrayList arrayList102 = arrayList4;
                                            j14 += i372;
                                            i32--;
                                            if (i32 != 0) {
                                            }
                                            j16 += j17;
                                            i31--;
                                            i33++;
                                            iArrCopyOf2 = iArr3;
                                            iO = i35;
                                            iM7 = i362;
                                            arrayList8 = arrayList102;
                                            i28 = i372;
                                            i30 = i11;
                                        } else {
                                            r55.p0("BoxParsers", "Unexpected end of chunk data");
                                            if (z3) {
                                                jArr3 = jArr9;
                                                iArrCopyOf = iArr5;
                                                iO = i33;
                                                i7 = i31;
                                                arrayList3 = arrayList9;
                                                jArr4 = jArr10;
                                            } else {
                                                long[] jArrCopyOf = Arrays.copyOf(jArr9, i33);
                                                iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i33);
                                                long[] jArrCopyOf2 = Arrays.copyOf(jArr10, i33);
                                                jArr3 = jArrCopyOf;
                                                iArrCopyOf = Arrays.copyOf(iArr5, i33);
                                                iO = i33;
                                                i7 = i31;
                                                arrayList3 = arrayList9;
                                                jArr4 = jArrCopyOf2;
                                            }
                                        }
                                    }
                                    long j18 = j14 + iM7;
                                    if (i86Var10 != null) {
                                        while (i27 > 0) {
                                            if (i86Var10.E() != 0) {
                                                z6 = false;
                                                break;
                                            }
                                            i86Var10.m();
                                            i27--;
                                        }
                                        z6 = true;
                                        if (i29 != 0 && i32 == 0 && i7 == 0 && i26 == 0 && iE11 == 0 && z6) {
                                            i8 = i30;
                                            iArr = iArrCopyOf2;
                                        } else {
                                            StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                            i8 = i30;
                                            iArr = iArrCopyOf2;
                                            u06.v(pc9VarA.a, i29, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb);
                                            u06.v(i32, i7, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb);
                                            sb.append(i26);
                                            sb.append(", remainingSamplesAtTimestampOffset ");
                                            sb.append(iE11);
                                            sb.append(z6 ? ", ctts invalid" : "");
                                            r55.p0("BoxParsers", sb.toString());
                                        }
                                        i9 = iO;
                                        i10 = i8;
                                        iArr2 = iArr;
                                        j6 = j18;
                                        j7 = j15;
                                    } else {
                                        z6 = true;
                                        if (i29 != 0) {
                                            StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                            i8 = i30;
                                            iArr = iArrCopyOf2;
                                            u06.v(pc9VarA.a, i29, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb2);
                                            u06.v(i32, i7, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb2);
                                            sb2.append(i26);
                                            sb2.append(", remainingSamplesAtTimestampOffset ");
                                            sb2.append(iE11);
                                            sb2.append(z6 ? ", ctts invalid" : "");
                                            r55.p0("BoxParsers", sb2.toString());
                                            i9 = iO;
                                            i10 = i8;
                                            iArr2 = iArr;
                                            j6 = j18;
                                            j7 = j15;
                                        }
                                    }
                                } else {
                                    int i38 = he0Var.a;
                                    long[] jArr11 = new long[i38];
                                    int[] iArr6 = new int[i38];
                                    while (he0Var.a()) {
                                        int i39 = he0Var.b;
                                        jArr11[i39] = he0Var.d;
                                        iArr6[i39] = he0Var.c;
                                    }
                                    long j19 = iE10;
                                    int i40 = 8192 / iH3;
                                    int iE14 = 0;
                                    for (int i41 = 0; i41 < i38; i41++) {
                                        iE14 += ao9.e(iArr6[i41], i40);
                                    }
                                    jArr3 = new long[iE14];
                                    int[] iArr7 = new int[iE14];
                                    jArr4 = new long[iE14];
                                    iArrCopyOf = new int[iE14];
                                    int i42 = 0;
                                    int i43 = 0;
                                    int i44 = 0;
                                    int i45 = 0;
                                    int i46 = 0;
                                    while (i42 < i38) {
                                        int i47 = iArr6[i42];
                                        long j20 = jArr11[i42];
                                        int i48 = i46;
                                        int i49 = i42;
                                        int i50 = i45;
                                        int i51 = i48;
                                        int i52 = i38;
                                        int i53 = i47;
                                        while (i53 > 0) {
                                            int iMin = Math.min(i40, i53);
                                            jArr3[i51] = j20;
                                            int i54 = i40;
                                            int i55 = iH3 * iMin;
                                            iArr7[i51] = i55;
                                            i44 += i55;
                                            int iMax = Math.max(i50, i55);
                                            jArr4[i51] = i43 * j19;
                                            iArrCopyOf[i51] = 1;
                                            j20 += iArr7[i51];
                                            i43 += iMin;
                                            i53 -= iMin;
                                            i51++;
                                            i40 = i54;
                                            i50 = iMax;
                                        }
                                        int i56 = i40;
                                        int i57 = i49 + 1;
                                        i46 = i51;
                                        i38 = i52;
                                        i45 = i50;
                                        i42 = i57;
                                        i40 = i56;
                                    }
                                    long j21 = j19 * i43;
                                    j7 = i44;
                                    if (z3) {
                                        jArr3 = new long[0];
                                    }
                                    if (z3) {
                                        iArr7 = new int[0];
                                    }
                                    if (z3) {
                                        jArr4 = new long[0];
                                    }
                                    if (z3) {
                                        iArrCopyOf = new int[0];
                                    }
                                    arrayList2 = arrayList7;
                                    arrayList3 = arrayList8;
                                    j6 = j21;
                                    i9 = iE14;
                                    iArr2 = iArr7;
                                    i10 = i45;
                                }
                                long[] jArr12 = jArr3;
                                int[] iArr8 = iArrCopyOf;
                                j8 = pc9VarA.f;
                                if (j8 > j2) {
                                    long jS4 = ao9.S(j7 * 8, 1000000L, j8, RoundingMode.HALF_DOWN);
                                    if (jS4 > j2 && jS4 < 2147483647L) {
                                        ix2 ix2VarA3 = jx2Var4.a();
                                        ix2VarA3.h = (int) jS4;
                                        pc9VarA = pc9VarA.a(new jx2(ix2VarA3));
                                    }
                                }
                                int i58 = pc9VarA.b;
                                long j22 = pc9VarA.c;
                                jx2 jx2Var5 = pc9VarA.g;
                                long[] jArr13 = pc9VarA.j;
                                jArr5 = pc9VarA.i;
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long jS5 = ao9.S(j6, 1000000L, j22, roundingMode);
                                int[] iArrZ = i52.Z(arrayList3);
                                if (jArr5 != null) {
                                    if (!z3) {
                                        ao9.R(jArr4, j22);
                                    }
                                    wc9Var2 = new wc9(pc9VarA, jArr12, iArr2, i10, jArr4, iArr8, iArrZ, z8, jS5, i9);
                                } else {
                                    long[] jArr14 = jArr4;
                                    if (z3) {
                                        jArr13.getClass();
                                        if (jArr5.length == 1 && jArr5[0] == j2) {
                                            jS3 = ao9.S(j6 - jArr13[0], 1000000L, pc9VarA.c, roundingMode);
                                        } else {
                                            for (int i59 = 0; i59 < jArr5.length; i59++) {
                                                if (jArr13[i59] != -1) {
                                                    j2 += jArr5[i59];
                                                }
                                            }
                                            jS3 = ao9.S(j2, 1000000L, pc9VarA.d, RoundingMode.DOWN);
                                        }
                                        wc9Var2 = new wc9(pc9VarA, jArr12, iArr2, i10, jArr14, iArr8, iArrZ, z8, jS3, i9);
                                    } else {
                                        if (jArr5.length == 1 && i58 == 1 && jArr14.length >= 2) {
                                            jArr13.getClass();
                                            long j23 = jArr13[0];
                                            j10 = -1;
                                            long jS6 = j23 + ao9.S(jArr5[0], pc9VarA.c, pc9VarA.d, roundingMode);
                                            int length = jArr14.length - 1;
                                            int iH4 = ao9.h(4, 0, length);
                                            int iH5 = ao9.h(jArr14.length - 4, 0, length);
                                            if (jArr14[0] > j23 || j23 >= jArr14[iH4] || jArr14[iH5] >= jS6 || jS6 > 2 + j6) {
                                                j9 = j6;
                                            } else {
                                                long jMax = Math.max(j2, j6 - jS6);
                                                j9 = j6;
                                                long jS7 = ao9.S(j23 - jArr14[0], jx2Var5.H, pc9VarA.c, roundingMode);
                                                long jS8 = ao9.S(jMax, jx2Var5.H, pc9VarA.c, roundingMode);
                                                if ((jS7 != j2 || jS8 != j2) && jS7 <= 2147483647L && jS8 <= 2147483647L) {
                                                    g33Var.a = (int) jS7;
                                                    g33Var.b = (int) jS8;
                                                    ao9.R(jArr14, j22);
                                                    wc9Var2 = new wc9(pc9VarA, jArr12, iArr2, i10, jArr14, iArr8, iArrZ, z8, ao9.S(jArr5[0], 1000000L, pc9VarA.d, roundingMode), i9);
                                                }
                                            }
                                        } else {
                                            j9 = j6;
                                            j10 = -1;
                                        }
                                        int i60 = 1;
                                        if (jArr5.length == 1) {
                                            if (jArr5[0] == 0) {
                                                jArr13.getClass();
                                                long j24 = jArr13[0];
                                                for (int i61 = 0; i61 < jArr14.length; i61++) {
                                                    jArr14[i61] = ao9.S(jArr14[i61] - j24, 1000000L, pc9VarA.c, RoundingMode.DOWN);
                                                }
                                                wc9Var2 = new wc9(pc9VarA, jArr12, iArr2, i10, jArr14, iArr8, iArrZ, z8, ao9.S(j9 - j24, 1000000L, pc9VarA.c, RoundingMode.DOWN), i9);
                                            } else {
                                                i60 = 1;
                                            }
                                        }
                                        int[] iArr9 = iArr2;
                                        int i62 = i9;
                                        boolean z9 = i58 == i60;
                                        int[] iArr10 = new int[jArr5.length];
                                        int[] iArr11 = new int[jArr5.length];
                                        jArr13.getClass();
                                        int i63 = 0;
                                        int i64 = 0;
                                        boolean z10 = false;
                                        int i65 = 0;
                                        while (i64 < jArr5.length) {
                                            int[] iArr12 = iArr10;
                                            long j25 = jArr13[i64];
                                            if (j25 != j10) {
                                                iArr4 = iArr11;
                                                i12 = i64;
                                                long jS9 = ao9.S(jArr5[i64], pc9VarA.c, pc9VarA.d, RoundingMode.DOWN) + j25;
                                                boolean z11 = z10;
                                                iArr12[i12] = ao9.d(jArr14, j25, true);
                                                int iA = ao9.a(jArr14, jS9, z9);
                                                z7 = z9;
                                                int i66 = iA - 1;
                                                int i67 = 0;
                                                while (iA < jArr14.length) {
                                                    if (jArr14[iA] >= jS9) {
                                                        i67++;
                                                        if (i67 > jx2Var5.q) {
                                                            break;
                                                        }
                                                    } else {
                                                        i66 = iA;
                                                    }
                                                    iA++;
                                                }
                                                iArr4[i12] = i66 + 1;
                                                int i68 = iArr12[i12];
                                                while (true) {
                                                    i13 = iArr12[i12];
                                                    if (i13 <= 0 || (iArr8[i13] & 1) != 0) {
                                                        break;
                                                    }
                                                    iArr12[i12] = i13 - 1;
                                                }
                                                if (i13 == 0 && (iArr8[0] & 1) == 0) {
                                                    iArr12[i12] = i68;
                                                    while (true) {
                                                        int i69 = iArr12[i12];
                                                        if (i69 >= iArr4[i12] || (iArr8[i69] & 1) != 0) {
                                                            break;
                                                        }
                                                        iArr12[i12] = i69 + 1;
                                                    }
                                                }
                                                int i70 = iArr4[i12];
                                                int i71 = iArr12[i12];
                                                int i72 = (i70 - i71) + i65;
                                                z10 = z11 | (i63 != i71);
                                                i65 = i72;
                                                i63 = i70;
                                            } else {
                                                z7 = z9;
                                                iArr4 = iArr11;
                                                i12 = i64;
                                            }
                                            i64 = i12 + 1;
                                            iArr10 = iArr12;
                                            iArr11 = iArr4;
                                            z9 = z7;
                                        }
                                        int[] iArr13 = iArr10;
                                        int[] iArr14 = iArr11;
                                        boolean z12 = z10 | (i65 != i62);
                                        long[] jArr15 = z12 ? new long[i65] : jArr12;
                                        int[] iArr15 = z12 ? new int[i65] : iArr9;
                                        if (z12) {
                                            i10 = 0;
                                        }
                                        int[] iArr16 = z12 ? new int[i65] : iArr8;
                                        ArrayList arrayList11 = z12 ? new ArrayList() : arrayList3;
                                        long[] jArr16 = new long[i65];
                                        int i73 = 0;
                                        boolean z13 = false;
                                        int i74 = 0;
                                        int i75 = i10;
                                        long j26 = 0;
                                        while (i73 < jArr5.length) {
                                            long j27 = jArr13[i73];
                                            int i76 = iArr13[i73];
                                            jx2 jx2Var6 = jx2Var5;
                                            int i77 = iArr14[i73];
                                            long[] jArr17 = jArr5;
                                            if (z12) {
                                                int i78 = i77 - i76;
                                                System.arraycopy(jArr12, i76, jArr15, i74, i78);
                                                System.arraycopy(iArr9, i76, iArr15, i74, i78);
                                                System.arraycopy(iArr8, i76, iArr16, i74, i78);
                                            }
                                            int i79 = i75;
                                            while (i76 < i77) {
                                                int i80 = i76;
                                                int i81 = i77;
                                                long j28 = pc9VarA.d;
                                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                long jS10 = ao9.S(j26, 1000000L, j28, roundingMode2);
                                                long jS11 = ao9.S(jArr14[i80] - j27, 1000000L, pc9VarA.c, roundingMode2);
                                                if (jS11 < 0) {
                                                    z13 = true;
                                                }
                                                jArr16[i74] = jS10 + jS11;
                                                if (z12 && iArr15[i74] > i79) {
                                                    i79 = iArr9[i80];
                                                }
                                                if (z12 && !z8 && (iArr16[i74] & 1) != 0) {
                                                    arrayList11.add(Integer.valueOf(i74));
                                                }
                                                i74++;
                                                i76 = i80 + 1;
                                                i77 = i81;
                                            }
                                            j26 += jArr17[i73];
                                            i73++;
                                            i75 = i79;
                                            jx2Var5 = jx2Var6;
                                            jArr5 = jArr17;
                                        }
                                        jx2 jx2Var7 = jx2Var5;
                                        long jS12 = ao9.S(j26, 1000000L, pc9VarA.d, RoundingMode.DOWN);
                                        if (z13) {
                                            ix2 ix2VarA4 = jx2Var7.a();
                                            ix2VarA4.t = true;
                                            pc9VarA = pc9VarA.a(new jx2(ix2VarA4));
                                        }
                                        wc9Var = new wc9(pc9VarA, jArr15, iArr15, i75, jArr16, iArr16, i52.Z(arrayList11), z8, jS12, jArr15.length);
                                        arrayList5 = arrayList2;
                                    }
                                }
                                wc9Var = wc9Var2;
                                arrayList5 = arrayList2;
                            } else {
                                i86Var8 = null;
                            }
                        } else {
                            iE2 = 0;
                        }
                        iE3 = -1;
                        int iH32 = le0Var.h();
                        i86 i86Var102 = i86Var9;
                        String str42 = jx2Var4.o;
                        if (iH32 == -1) {
                            ArrayList arrayList82 = new ArrayList();
                            if (i86Var8 != null) {
                            }
                            if (z5) {
                            }
                            long[] jArr122 = jArr3;
                            int[] iArr82 = iArrCopyOf;
                            j8 = pc9VarA.f;
                            if (j8 > j2) {
                            }
                            int i582 = pc9VarA.b;
                            long j222 = pc9VarA.c;
                            jx2 jx2Var52 = pc9VarA.g;
                            long[] jArr132 = pc9VarA.j;
                            jArr5 = pc9VarA.i;
                            RoundingMode roundingMode3 = RoundingMode.DOWN;
                            long jS52 = ao9.S(j6, 1000000L, j222, roundingMode3);
                            int[] iArrZ2 = i52.Z(arrayList3);
                            if (jArr5 != null) {
                            }
                            wc9Var = wc9Var2;
                            arrayList5 = arrayList2;
                        }
                    }
                    arrayList5.add(wc9Var);
                }
            }
            i14 = i + 1;
            un5Var2 = un5Var;
            arrayList7 = arrayList5;
            arrayList6 = arrayList;
        }
        return arrayList7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b1, code lost:
    
        r1.N(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b9, code lost:
    
        r0 = 16777215 & r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c0, code lost:
    
        if (r0 != 6516084) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01c2, code lost:
    
        r0 = r1.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01cd, code lost:
    
        if (r1.m() != 1684108385) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01cf, code lost:
    
        r1.O(8);
        r0 = r1.w(r0 - 16);
        r8 = new defpackage.jb1("und", r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01e4, code lost:
    
        defpackage.r55.p0("MetadataUtil", "Failed to parse comment attribute: ".concat(defpackage.uf0.b(r13)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f5, code lost:
    
        if (r0 == 7233901) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01fa, code lost:
    
        if (r0 != 7631467) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0201, code lost:
    
        if (r0 == 6516589) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0206, code lost:
    
        if (r0 != 7828084) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x020d, code lost:
    
        if (r0 != 6578553) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x020f, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0219, code lost:
    
        if (r0 != 4280916) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x021b, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0225, code lost:
    
        if (r0 != 7630703) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0227, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0231, code lost:
    
        if (r0 != 6384738) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0233, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        r1.N(r7);
        r7 = r7 + r13;
        r1.O(r0);
        r6 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x023e, code lost:
    
        if (r0 != 7108978) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0240, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x024b, code lost:
    
        if (r0 != 6776174) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x024d, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0256, code lost:
    
        if (r0 != 6779504) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0258, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        r13 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0263, code lost:
    
        if (r0 != 7173742) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0265, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "MVNM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0270, code lost:
    
        if (r0 != 7173737) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0272, code lost:
    
        r0 = defpackage.s22.W(r13, "MVIN", r1, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0279, code lost:
    
        r1.N(r15);
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x027e, code lost:
    
        defpackage.r55.J("MetadataUtil", "Skipped unknown metadata entry: ".concat(defpackage.uf0.b(r13)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0289, code lost:
    
        r1.N(r15);
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x028e, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0296, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (r13 >= r7) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x029e, code lost:
    
        if (r8 == null) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02a0, code lost:
    
        r6.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02a3, code lost:
    
        r3 = false;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02a9, code lost:
    
        r1.N(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02ac, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02b1, code lost:
    
        if (r6.isEmpty() == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02b3, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02b5, code lost:
    
        r12 = new defpackage.li5(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        r15 = r1.m() + r13;
        r13 = r1.m();
        r0 = (r13 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        if (r0 == 169) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        if (r0 != 253) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        if (r13 != 1735291493) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
    
        r0 = defpackage.qi3.a(defpackage.s22.V(r1) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r0 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0082, code lost:
    
        r8 = new defpackage.p69("TCON", r12, defpackage.fm3.n(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
    
        defpackage.r55.p0("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        r1.N(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        if (r13 != 1684632427) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        r8 = defpackage.s22.U(r13, r1, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
    
        if (r13 != 1953655662) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:
    
        r8 = defpackage.s22.U(r13, r1, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b6, code lost:
    
        if (r13 != 1953329263) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
    
        r8 = defpackage.s22.W(r13, "TBPM", r1, true, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c2, code lost:
    
        if (r13 != 1668311404) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c4, code lost:
    
        r8 = defpackage.s22.W(r13, "TCMP", r1, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ce, code lost:
    
        if (r13 != 1668249202) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d0, code lost:
    
        r8 = defpackage.s22.T(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d8, code lost:
    
        if (r13 != 1631670868) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e4, code lost:
    
        if (r13 != 1936682605) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e6, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f0, code lost:
    
        if (r13 != 1936679276) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fc, code lost:
    
        if (r13 != 1936679282) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fe, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0108, code lost:
    
        if (r13 != 1936679265) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010a, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0114, code lost:
    
        if (r13 != 1936679791) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0116, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0121, code lost:
    
        if (r13 != 1920233063) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0123, code lost:
    
        r8 = defpackage.s22.W(r13, "ITUNESADVISORY", r1, r3, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012e, code lost:
    
        if (r13 != 1885823344) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0130, code lost:
    
        r8 = defpackage.s22.W(r13, "ITUNESGAPLESS", r1, r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013b, code lost:
    
        if (r13 != 1936683886) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x013d, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0148, code lost:
    
        if (r13 != 1953919848) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x014a, code lost:
    
        r8 = defpackage.s22.X(r13, r1, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0155, code lost:
    
        if (r13 != 757935405) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0157, code lost:
    
        r0 = r12;
        r8 = r0;
        r9 = -1;
        r10 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x015b, code lost:
    
        r13 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015d, code lost:
    
        if (r13 >= r15) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015f, code lost:
    
        r14 = r1.m();
        r12 = r1.m();
        r1.O(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016e, code lost:
    
        if (r12 != 1835360622) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0170, code lost:
    
        r0 = r1.w(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017a, code lost:
    
        if (r12 != 1851878757) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x017c, code lost:
    
        r8 = r1.w(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0186, code lost:
    
        if (r12 != 1684108385) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0188, code lost:
    
        r9 = r13;
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x018a, code lost:
    
        r1.O(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0192, code lost:
    
        if (r0 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0194, code lost:
    
        if (r8 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0197, code lost:
    
        if (r9 != (-1)) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x019a, code lost:
    
        r1.N(r9);
        r1.O(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ad, code lost:
    
        r8 = new defpackage.ft3(r0, r8, r1.w(r10 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b0, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0356  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static li5 k(vn5 vn5Var) {
        int i;
        boolean z;
        li5 li5Var;
        zn5 zn5Var;
        ji5[] ji5VarArr;
        li5 li5Var2;
        int iB;
        li5 li5Var3;
        i86 i86Var = vn5Var.Z;
        int i2 = 8;
        i86Var.N(8);
        boolean z2 = false;
        li5 li5Var4 = new li5(new ji5[0]);
        while (i86Var.a() >= i2) {
            int i3 = i86Var.b;
            int iM = i86Var.m();
            int iM2 = i86Var.m();
            String str = null;
            if (iM2 == 1835365473) {
                i86Var.N(i3);
                int i4 = i3 + iM;
                i86Var.O(i2);
                a(i86Var);
                while (true) {
                    int i5 = i86Var.b;
                    if (i5 >= i4) {
                        break;
                    }
                    int iM3 = i86Var.m();
                    if (i86Var.m() == 1768715124) {
                        break;
                    }
                    i86Var.N(i5 + iM3);
                    i2 = 8;
                    z2 = false;
                    str = null;
                }
                li5Var4 = li5Var4.b(li5Var3);
                i = 8;
            } else if (iM2 == 1936553057) {
                i86Var.N(i3);
                int i6 = i3 + iM;
                i86Var.O(12);
                while (true) {
                    int i7 = i86Var.b;
                    if (i7 >= i6) {
                        i = 8;
                        break;
                    }
                    int iM4 = i86Var.m();
                    if (i86Var.m() == 1935766900) {
                        if (iM4 >= 16) {
                            i86Var.O(4);
                            int i8 = -1;
                            int i9 = 0;
                            for (int i10 = 0; i10 < 2; i10++) {
                                int iA = i86Var.A();
                                int iA2 = i86Var.A();
                                if (iA == 0) {
                                    i8 = iA2;
                                } else if (iA == 1) {
                                    i9 = iA2;
                                }
                            }
                            if (i8 == 12) {
                                iB = 240;
                            } else if (i8 == 13) {
                                iB = 120;
                            } else if (i8 != 21) {
                                iB = -2147483647;
                            } else {
                                i = 8;
                                if (i86Var.a() < 8 || i86Var.b + 8 > i6) {
                                    iB = -2147483647;
                                    if (iB == -2147483647) {
                                        break;
                                    }
                                    li5Var2 = new li5(new c88(iB, i9));
                                } else {
                                    int iM5 = i86Var.m();
                                    int iM6 = i86Var.m();
                                    if (iM5 >= 12 && iM6 == 1936877170) {
                                        iB = i86Var.B();
                                    }
                                    if (iB == -2147483647) {
                                    }
                                }
                                i86Var.N(i3 + iM);
                                i2 = i;
                                z2 = z;
                            }
                            i = 8;
                            if (iB == -2147483647) {
                                break;
                            }
                        } else {
                            li5Var2 = null;
                            i = 8;
                        }
                    } else {
                        i86Var.N(i7 + iM4);
                    }
                }
                li5Var2 = null;
                li5Var4 = li5Var4.b(li5Var2);
            } else {
                i = 8;
                if (iM2 == -1451722374) {
                    short sX = i86Var.x();
                    i86Var.O(2);
                    String strY = i86Var.y(sX, StandardCharsets.UTF_8);
                    int iMax = Math.max(strY.lastIndexOf(43), strY.lastIndexOf(45));
                    try {
                        try {
                            zn5Var = new zn5(Float.parseFloat(strY.substring(0, iMax)), Float.parseFloat(strY.substring(iMax, strY.length() - 1)));
                            ji5VarArr = new ji5[1];
                            z = false;
                        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                            z = false;
                        }
                        try {
                            ji5VarArr[0] = zn5Var;
                            li5Var = new li5(ji5VarArr);
                        } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                            li5Var = null;
                            li5Var4 = li5Var4.b(li5Var);
                            i86Var.N(i3 + iM);
                            i2 = i;
                            z2 = z;
                        }
                    } catch (IndexOutOfBoundsException | NumberFormatException unused3) {
                        z = false;
                    }
                    li5Var4 = li5Var4.b(li5Var);
                }
                i86Var.N(i3 + iM);
                i2 = i;
                z2 = z;
            }
            z = false;
            i86Var.N(i3 + iM);
            i2 = i;
            z2 = z;
        }
        return li5Var4;
    }
}
