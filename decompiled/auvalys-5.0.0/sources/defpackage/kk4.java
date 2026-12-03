package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kk4 implements g70 {
    public final fm3 a;
    public final int b;

    public kk4(int i, jd7 jd7Var) {
        this.b = i;
        this.a = jd7Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static kk4 b(int i, i86 i86Var) {
        g70 on8Var;
        String str;
        int i2 = 4;
        dt1.J(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i3 = i86Var.c;
        int iA = -2;
        int i4 = 0;
        while (i86Var.a() > 8) {
            int iO = i86Var.o();
            int iO2 = i86Var.b + i86Var.o();
            i86Var.M(iO2);
            if (iO != 1414744396) {
                k70 k70Var = null;
                switch (iO) {
                    case 1718776947:
                        if (iA == 2) {
                            i86Var.O(i2);
                            int iO3 = i86Var.o();
                            int iO4 = i86Var.o();
                            i86Var.O(i2);
                            int iO5 = i86Var.o();
                            switch (iO5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                ix2 ix2Var = new ix2();
                                ix2Var.u = iO3;
                                ix2Var.v = iO4;
                                ix2Var.n = tj5.k(str);
                                on8Var = new on8(new jx2(ix2Var));
                                break;
                            } else {
                                wl1.z("Ignoring track with unsupported compression ", iO5, "StreamFormatChunk");
                                on8Var = k70Var;
                                break;
                            }
                        } else {
                            if (iA == 1) {
                                int iT = i86Var.t();
                                String str2 = iT != 1 ? iT != 85 ? iT != 255 ? iT != 8192 ? iT != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int iT2 = i86Var.t();
                                    int iO6 = i86Var.o();
                                    i86Var.O(6);
                                    int iT3 = i86Var.t();
                                    String str3 = ao9.a;
                                    int iX = ao9.x(iT3, ByteOrder.LITTLE_ENDIAN);
                                    int iT4 = i86Var.a() > 0 ? i86Var.t() : 0;
                                    ix2 ix2Var2 = new ix2();
                                    ix2Var2.n = tj5.k(str2);
                                    ix2Var2.F = iT2;
                                    ix2Var2.G = iO6;
                                    if (str2.equals("audio/raw") && iX != 0) {
                                        ix2Var2.H = iX;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && iT4 > 0) {
                                        byte[] bArr = new byte[iT4];
                                        i86Var.k(bArr, 0, iT4);
                                        ix2Var2.q = fm3.n(bArr);
                                    }
                                    on8Var = new on8(new jx2(ix2Var2));
                                    break;
                                } else {
                                    wl1.z("Ignoring track with unsupported format tag ", iT, "StreamFormatChunk");
                                }
                            } else {
                                r55.p0("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(ao9.A(iA)));
                            }
                            on8Var = k70Var;
                        }
                    case 1751742049:
                        int iO7 = i86Var.o();
                        i86Var.O(8);
                        int iO8 = i86Var.o();
                        int iO9 = i86Var.o();
                        i86Var.O(i2);
                        i86Var.o();
                        i86Var.O(12);
                        on8Var = new j70(iO7, iO8, iO9);
                        break;
                    case 1752331379:
                        int iO10 = i86Var.o();
                        i86Var.O(12);
                        i86Var.o();
                        int iO11 = i86Var.o();
                        int iO12 = i86Var.o();
                        i86Var.O(i2);
                        int iO13 = i86Var.o();
                        int iO14 = i86Var.o();
                        i86Var.O(i2);
                        k70Var = new k70(iO10, iO11, iO12, iO13, iO14, i86Var.o());
                        on8Var = k70Var;
                        break;
                    case 1852994675:
                        on8Var = new wn8(i86Var.y(i86Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        on8Var = k70Var;
                        break;
                }
            } else {
                on8Var = b(i86Var.o(), i86Var);
            }
            if (on8Var != null) {
                if (on8Var.getType() == 1752331379) {
                    iA = ((k70) on8Var).a();
                }
                int i5 = i4 + 1;
                int iB = yl3.b(objArrCopyOf.length, i5);
                if (iB > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
                }
                objArrCopyOf[i4] = on8Var;
                i4 = i5;
            }
            i86Var.N(iO2);
            i86Var.M(i3);
            i2 = 4;
        }
        return new kk4(i, fm3.i(i4, objArrCopyOf));
    }

    public final g70 a(Class cls) {
        xt2 xt2VarListIterator = this.a.listIterator(0);
        while (xt2VarListIterator.hasNext()) {
            g70 g70Var = (g70) xt2VarListIterator.next();
            if (g70Var.getClass() == cls) {
                return g70Var;
            }
        }
        return null;
    }

    @Override // defpackage.g70
    public final int getType() {
        return this.b;
    }
}
