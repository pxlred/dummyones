package defpackage;

import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class re0 {
    static {
        fm3.q((byte) -66, (byte) 122, (byte) -49, (byte) -53, (byte) -105, (byte) -87, (byte) 66, (byte) -24, (byte) -100, (byte) 113, (byte) -103, (byte) -108, (byte) -111, (byte) -29, (byte) -81, (byte) -84);
    }

    public static ByteBuffer a(jx2 jx2Var) {
        List list = jx2Var.r;
        w02.z("csd-0 and/or csd-1 not found in the format for avcC box.", list.size() >= 2);
        byte[] bArr = (byte[]) list.get(0);
        w02.z("csd-0 is empty for avcC box.", bArr.length > 0);
        byte[] bArr2 = (byte[]) list.get(1);
        w02.z("csd-1 is empty for avcC box.", bArr2.length > 0);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferWrap2.limit() + byteBufferWrap.limit() + 200);
        byteBufferAllocate.put((byte) 1);
        jd7 jd7VarL = sd0.L(byteBufferWrap);
        w02.z("SPS data not found in csd0 for avcC box.", !jd7VarL.isEmpty());
        ByteBuffer byteBuffer = (ByteBuffer) jd7VarL.get(0);
        int iRemaining = byteBuffer.remaining();
        byte[] bArr3 = new byte[iRemaining];
        byteBuffer.get(bArr3);
        byteBuffer.rewind();
        is5 is5VarF0 = oz.F0(bArr3, 0, iRemaining);
        byteBufferAllocate.put((byte) is5VarF0.a);
        byteBufferAllocate.put((byte) is5VarF0.b);
        byteBufferAllocate.put((byte) is5VarF0.c);
        byteBufferAllocate.put((byte) -1);
        byteBufferAllocate.put((byte) -31);
        byteBufferAllocate.putShort((short) byteBuffer.remaining());
        byteBufferAllocate.put(byteBuffer);
        byteBuffer.rewind();
        jd7 jd7VarL2 = sd0.L(byteBufferWrap2);
        w02.K("PPS data not found in csd1 for avcC box.", !jd7VarL2.isEmpty());
        byteBufferAllocate.put((byte) 1);
        ByteBuffer byteBuffer2 = (ByteBuffer) jd7VarL2.get(0);
        byteBufferAllocate.putShort((short) byteBuffer2.remaining());
        byteBufferAllocate.put(byteBuffer2);
        byteBuffer2.rewind();
        byteBufferAllocate.flip();
        return dt1.v0("avcC", byteBufferAllocate);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ByteBuffer b(jx2 jx2Var) throws NumberFormatException {
        String str;
        List list;
        byte b;
        int i;
        int i2;
        ByteBuffer byteBufferV0;
        int i3;
        boolean z;
        int i4;
        int iD;
        int i5;
        char c;
        str = jx2Var.o;
        list = jx2Var.r;
        str.getClass();
        b = 8;
        c = 1;
        z = true;
        z = true;
        switch (str) {
            case "video/dolby-vision":
                Pair pairH = h(jx2Var);
                w02.F("Can't identify Dolby vision profile", pairH);
                ByteBuffer byteBufferK = ((Integer) pairH.first).intValue() <= 8 ? k(jx2Var) : a(jx2Var);
                int iIntValue = ((Integer) pairH.first).intValue();
                int iIntValue2 = ((Integer) pairH.second).intValue();
                byte[] bArr = a71.a;
                byte[] bArr2 = new byte[24];
                if (iIntValue == 8) {
                    i = 4;
                    i2 = 0;
                } else if (iIntValue == 9) {
                    i = 2;
                    i2 = 1;
                } else {
                    i = 0;
                    i2 = 0;
                }
                bArr2[0] = 1;
                bArr2[1] = 0;
                byte b2 = (byte) ((iIntValue & 127) << 1);
                bArr2[2] = b2;
                bArr2[2] = (byte) ((b2 | ((iIntValue2 >> 5) & 1)) & 255);
                byte b3 = (byte) ((iIntValue2 & 31) << 3);
                bArr2[3] = b3;
                byte b4 = (byte) (b3 | 4);
                bArr2[3] = b4;
                byte b5 = b4;
                bArr2[3] = b5;
                bArr2[3] = (byte) (b5 | 1);
                byte b6 = (byte) (i << 4);
                bArr2[4] = b6;
                bArr2[4] = (byte) (b6 | (i2 << 2));
                int iIntValue3 = ((Integer) pairH.first).intValue();
                if (iIntValue3 == 5) {
                    byteBufferV0 = dt1.v0("dvcC", ByteBuffer.wrap(bArr2));
                } else {
                    if (iIntValue3 != 8 && iIntValue3 != 9) {
                        qi0.n(u06.k(iIntValue3, "Unsupported Dolby Vision profile "));
                        return null;
                    }
                    byteBufferV0 = dt1.v0("dvvC", ByteBuffer.wrap(bArr2));
                }
                return dt1.L(byteBufferK, byteBufferV0);
            case "video/3gpp":
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(7);
                byteBufferAllocate.put("    ".getBytes(StandardCharsets.UTF_8));
                byteBufferAllocate.put((byte) 0);
                Pair pairB = a71.b(jx2Var);
                if (pairB == null) {
                    pairB = new Pair(1, 1);
                }
                byteBufferAllocate.put(((Integer) pairB.second).byteValue());
                byteBufferAllocate.put(((Integer) pairB.first).byteValue());
                byteBufferAllocate.flip();
                return dt1.v0("d263", byteBufferAllocate);
            case "video/av01":
                return dt1.v0("av1C", ByteBuffer.wrap((byte[]) list.get(0)));
            case "video/hevc":
                return k(jx2Var);
            case "audio/amr-wb":
                return d((short) -31745);
            case "audio/vorbis":
            case "audio/mp4a-latm":
                return f(jx2Var);
            case "audio/raw":
                return ByteBuffer.allocate(0);
            case "video/mp4v-es":
                return f(jx2Var);
            case "video/apv":
                w02.z("csd-0 is not found in the format for apvC box", !list.isEmpty());
                byte[] bArr3 = (byte[]) list.get(0);
                w02.z("csd-0 is empty for apvC box.", bArr3.length > 0);
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArr3.length + 4);
                byteBufferAllocate2.putInt(0);
                byteBufferAllocate2.put(bArr3);
                byteBufferAllocate2.flip();
                return dt1.v0("apvC", byteBufferAllocate2);
            case "video/avc":
                return a(jx2Var);
            case "audio/3gpp":
                return d((short) -32257);
            case "audio/opus":
                w02.z("csd-0 not found in the format for dOps box.", !list.isEmpty());
                byte[] bArr4 = a71.a;
                w02.z("csd-0 must be present for Opus.", !list.isEmpty());
                byte[] bArr5 = (byte[]) list.get(0);
                w02.A(bArr5.length >= 8);
                i86 i86Var = new i86(bArr5);
                int length = bArr5.length;
                String strY = i86Var.y(8, StandardCharsets.UTF_8);
                if (strY.equals("AOPUSHDR")) {
                    w02.A(bArr5.length >= 24);
                    long jP = i86Var.p();
                    w02.A(16 + jP <= ((long) bArr5.length));
                    length = (int) jP;
                    i3 = 16;
                } else {
                    w02.A(strY.equals("OpusHead"));
                    i3 = 0;
                }
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr5, i3, length + i3);
                w02.A(bArrCopyOfRange.length >= 8);
                ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(bArrCopyOfRange.length);
                byteBufferAllocate3.put(bArrCopyOfRange, 8, bArrCopyOfRange.length - 8);
                if (byteBufferAllocate3.get(0) != 0 && byteBufferAllocate3.get(0) != 1) {
                    z = false;
                }
                w02.L(z);
                byteBufferAllocate3.put(0, (byte) 0);
                byteBufferAllocate3.flip();
                return dt1.v0("dOps", byteBufferAllocate3);
            case "video/x-vnd.on2.vp9":
                v81 v81Var = jx2Var.E;
                w02.z("csd-0 is not found in the format for vpcC box", !list.isEmpty());
                byte[] bArr6 = (byte[]) list.get(0);
                w02.z("csd-0 for vp9 is invalid.", bArr6.length > 3);
                if (i52.u(bArr6) == 16777216) {
                    return dt1.v0("vpcC", ByteBuffer.wrap(bArr6));
                }
                ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(200);
                byteBufferAllocate4.putInt(16777216);
                if (v81Var == null || (i4 = v81Var.b) == -1) {
                    i4 = 0;
                }
                byte b7 = 0;
                byte b8 = 0;
                byte b9 = 10;
                for (int i6 = 0; i6 < bArr6.length; i6 += 3) {
                    byte b10 = bArr6[i6];
                    int i7 = i6 + 2;
                    if (b10 == 1) {
                        b7 = bArr6[i7];
                    } else if (b10 == 2) {
                        b9 = bArr6[i7];
                    } else if (b10 == 3) {
                        b = bArr6[i7];
                    } else if (b10 == 4) {
                        b8 = bArr6[i7];
                    }
                }
                ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate(3);
                byteBufferAllocate5.put(b7);
                byteBufferAllocate5.put(b9);
                byteBufferAllocate5.put((byte) (i4 | (b << 4) | (b8 << 1)));
                byteBufferAllocate5.flip();
                byteBufferAllocate4.put(byteBufferAllocate5);
                if (v81Var != null) {
                    int i8 = v81Var.a;
                    char c2 = i8 != 2 ? i8 != 6 ? (char) 1 : '\t' : (char) 5;
                    iD = v81.d(v81Var.c);
                    i5 = i8 != 2 ? i8 != 6 ? 1 : 9 : 6;
                    c = c2;
                } else {
                    iD = 1;
                    i5 = 1;
                }
                byteBufferAllocate4.put((byte) c);
                byteBufferAllocate4.put((byte) iD);
                byteBufferAllocate4.put((byte) i5);
                byteBufferAllocate4.putShort((short) 0);
                byteBufferAllocate4.flip();
                return dt1.v0("vpcC", byteBufferAllocate4);
            default:
                qi0.n("Unsupported format: ".concat(str));
                return null;
        }
    }

    public static String c(jx2 jx2Var) throws NumberFormatException {
        String str;
        int i;
        str = jx2Var.o;
        i = jx2Var.I;
        str.getClass();
        switch (str) {
            case "video/dolby-vision":
                Pair pairH = h(jx2Var);
                w02.F("Dolby Vision profile and level is not found.", pairH);
                int iIntValue = ((Integer) pairH.first).intValue();
                if (iIntValue == 5) {
                    return "dvh1";
                }
                if (iIntValue == 8) {
                    return "hvc1";
                }
                if (iIntValue == 9) {
                    return "avc1";
                }
                throw new IllegalArgumentException("Unsupported profile " + pairH.first + " for format: " + str);
            case "video/3gpp":
                return "s263";
            case "video/av01":
                return "av01";
            case "video/hevc":
                return "hvc1";
            case "audio/amr-wb":
                return "sawb";
            case "audio/vorbis":
            case "audio/mp4a-latm":
                return "mp4a";
            case "audio/raw":
                if (i == 2) {
                    return "sowt";
                }
                if (i == 268435456) {
                    return "twos";
                }
                qi0.n(u06.k(i, "Unsupported PCM encoding: "));
                return null;
            case "video/mp4v-es":
                return "mp4v-es";
            case "video/apv":
                return "apv1";
            case "video/avc":
                return "avc1";
            case "audio/3gpp":
                return "samr";
            case "audio/opus":
                return "Opus";
            case "video/x-vnd.on2.vp9":
                return "vp09";
            default:
                qi0.n("Unsupported format: ".concat(str));
                return null;
        }
    }

    public static ByteBuffer d(short s) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(200);
        byteBufferAllocate.put("    ".getBytes(StandardCharsets.UTF_8));
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.putShort(s);
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.flip();
        return dt1.v0("damr", byteBufferAllocate);
    }

    public static ByteBuffer e(long j, long j2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(20);
        byteBufferAllocate.putLong(j);
        byteBufferAllocate.putLong(j2);
        byteBufferAllocate.putShort((short) 1);
        byteBufferAllocate.putShort((short) 0);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ByteBuffer f(jx2 jx2Var) {
        ByteBuffer byteBufferWrap;
        Byte b;
        List list = jx2Var.r;
        w02.z("csd-0 not found in the format for esds box.", !list.isEmpty());
        byte[] bArr = (byte[]) list.get(0);
        w02.z("csd-0 is empty for esds box.", bArr.length > 0);
        String str = jx2Var.o;
        str.getClass();
        if (str.equals("audio/vorbis")) {
            byte[] bArr2 = a71.a;
            w02.z("csd-0 and csd-1 must be present for Vorbis.", list.size() > 1);
            byte[] bArr3 = (byte[]) list.get(0);
            byte[] bArr4 = (byte[]) list.get(1);
            int length = bArr3.length;
            int length2 = bArr4.length;
            int i = length / 255;
            byte[] bArr5 = new byte[i + 1];
            Arrays.fill(bArr5, (byte) -1);
            bArr5[i] = (byte) (length % 255);
            byte[] bArr6 = {23};
            Arrays.fill(bArr6, (byte) -1);
            byteBufferWrap = ByteBuffer.allocate(i + 3 + length + 23 + length2);
            byteBufferWrap.put((byte) 2);
            byteBufferWrap.put(bArr5);
            byteBufferWrap.put(bArr6);
            byteBufferWrap.put(bArr3);
            byteBufferWrap.put(new byte[]{3, 118, 111, 114, 98, 105, 115, 7, 0, 0, 0, 97, 110, 100, 114, 111, 105, 100, 0, 0, 0, 0, 1});
            byteBufferWrap.put(bArr4);
            byteBufferWrap.flip();
        } else {
            byteBufferWrap = ByteBuffer.wrap(bArr);
        }
        int i2 = jx2Var.i;
        int i3 = jx2Var.h;
        boolean zJ = tj5.j(str);
        int iRemaining = byteBufferWrap.remaining();
        ByteBuffer byteBufferI = i(iRemaining);
        ByteBuffer byteBufferI2 = i(byteBufferI.remaining() + iRemaining + 14);
        ByteBuffer byteBufferI3 = i(byteBufferI2.remaining() + byteBufferI.remaining() + iRemaining + 21);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iRemaining + 200);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.put((byte) 3);
        byteBufferAllocate.put(byteBufferI3);
        byteBufferAllocate.putShort((short) 0);
        byteBufferAllocate.put(zJ ? (byte) 31 : (byte) 0);
        byteBufferAllocate.put((byte) 4);
        byteBufferAllocate.put(byteBufferI2);
        switch (str) {
            case "audio/vorbis":
                b = (byte) -35;
                break;
            case "audio/mp4a-latm":
                b = (byte) 64;
                break;
            case "video/mp4v-es":
                b = (byte) 32;
                break;
            default:
                b = null;
                break;
        }
        b.getClass();
        byteBufferAllocate.put(b.byteValue());
        byteBufferAllocate.put((byte) ((zJ ? 16 : 20) | 1));
        byteBufferAllocate.putShort((short) (((zJ ? 96000 : 768) >> 8) & 65535));
        byteBufferAllocate.put((byte) 0);
        if (i2 == -1) {
            i2 = 0;
        }
        byteBufferAllocate.putInt(i2);
        byteBufferAllocate.putInt(i3 != -1 ? i3 : 0);
        byteBufferAllocate.put((byte) 5);
        byteBufferAllocate.put(byteBufferI);
        byteBufferAllocate.put(byteBufferWrap);
        byteBufferWrap.rewind();
        byteBufferAllocate.put((byte) 6);
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.put((byte) 2);
        byteBufferAllocate.flip();
        return dt1.v0("esds", byteBufferAllocate);
    }

    public static ByteBuffer g() {
        ArrayList arrayList = new ArrayList();
        String str = ao9.a;
        arrayList.add(ByteBuffer.wrap("isom".getBytes(StandardCharsets.UTF_8)));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(131072);
        byteBufferAllocate.flip();
        arrayList.add(byteBufferAllocate);
        String[] strArr = {"isom", "iso2", "mp41"};
        for (int i = 0; i < 3; i++) {
            arrayList.add(ByteBuffer.wrap(strArr[i].getBytes(StandardCharsets.UTF_8)));
        }
        return dt1.u0("ftyp", arrayList);
    }

    public static Pair h(jx2 jx2Var) throws NumberFormatException {
        String str = jx2Var.k;
        w02.F("Codec string is null for Dolby Vision format.", str);
        List listQ = new ya4(new tc7(new uw0('.', (byte) 0), (byte) 10)).Q(str);
        if (listQ.size() < 3) {
            r55.p0("Boxes", "Invalid Dolby Vision codec string: ".concat(str));
            return null;
        }
        return Pair.create(Integer.valueOf(Integer.parseInt((String) listQ.get(1))), Integer.valueOf(Integer.parseInt((String) listQ.get(2))));
    }

    public static ByteBuffer i(int i) {
        ArrayDeque arrayDeque = new ArrayDeque();
        int i2 = 0;
        while (true) {
            arrayDeque.push(Byte.valueOf((byte) (i2 | (i & 127))));
            i >>= 7;
            if (i <= 0) {
                break;
            }
            i2 = 128;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(arrayDeque.size());
        while (!arrayDeque.isEmpty()) {
            byteBufferAllocate.put(((Byte) arrayDeque.removeFirst()).byteValue());
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public static ByteBuffer j(String str, String str2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(200);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putInt(0);
        String str3 = ao9.a;
        Charset charset = StandardCharsets.UTF_8;
        byteBufferAllocate.put(str.getBytes(charset));
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.put(str2.getBytes(charset));
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.flip();
        return dt1.v0("hdlr", byteBufferAllocate);
    }

    public static ByteBuffer k(jx2 jx2Var) {
        List list = jx2Var.r;
        w02.z("csd-0 not found in the format for hvcC box.", !list.isEmpty());
        byte[] bArr = (byte[]) list.get(0);
        w02.z("csd-0 is empty for hvcC box.", bArr.length > 0);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferWrap.limit() + 200);
        jd7 jd7VarL = sd0.L(byteBufferWrap);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jd7VarL.h0; i++) {
            ByteBuffer byteBuffer = (ByteBuffer) jd7VarL.get(i);
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(byteBuffer.limit());
            int i2 = 0;
            for (int i3 = 0; i3 < byteBuffer.limit(); i3++) {
                if (byteBuffer.get(i3) != 3 || i2 < 2) {
                    byteBufferAllocate2.put(byteBuffer.get(i3));
                }
                i2 = byteBuffer.get(i3) == 0 ? i2 + 1 : 0;
            }
            byteBufferAllocate2.flip();
            arrayList.add(byteBufferAllocate2);
        }
        byteBufferAllocate.put((byte) 1);
        ByteBuffer byteBuffer2 = (ByteBuffer) arrayList.get(0);
        if (byteBuffer2.get(byteBuffer2.position()) != 64) {
            qi0.n("First NALU in csd-0 is not the VPS.");
            return null;
        }
        byteBufferAllocate.put(byteBuffer2.get(6));
        byteBufferAllocate.putInt(byteBuffer2.getInt(7));
        byteBufferAllocate.putInt(byteBuffer2.getInt(11));
        byteBufferAllocate.putShort(byteBuffer2.getShort(15));
        byteBufferAllocate.put(byteBuffer2.get(17));
        byteBufferAllocate.putShort((short) -4096);
        byteBufferAllocate.put((byte) -4);
        int i4 = jd7VarL.h0;
        ByteBuffer byteBuffer3 = (ByteBuffer) jd7VarL.get(1);
        int iRemaining = byteBuffer3.remaining();
        byte[] bArr2 = new byte[iRemaining];
        byteBuffer3.get(bArr2);
        byteBuffer3.rewind();
        fs5 fs5VarD0 = oz.D0(bArr2, 0, iRemaining, null);
        byte b = (byte) (fs5VarD0.c | 252);
        byte b2 = (byte) (fs5VarD0.d | 248);
        byte b3 = (byte) (fs5VarD0.e | 248);
        byteBufferAllocate.put(b);
        byteBufferAllocate.put(b2);
        byteBufferAllocate.put(b3);
        byteBufferAllocate.putShort((short) 0);
        byteBufferAllocate.put((byte) 15);
        byteBufferAllocate.put((byte) i4);
        for (int i5 = 0; i5 < i4; i5++) {
            ByteBuffer byteBuffer4 = (ByteBuffer) jd7VarL.get(i5);
            byteBufferAllocate.put((byte) ((byteBuffer4.get(0) >> 1) & 63));
            byteBufferAllocate.putShort((short) 1);
            byteBufferAllocate.putShort((short) byteBuffer4.limit());
            byteBufferAllocate.put(byteBuffer4);
        }
        byteBufferAllocate.flip();
        return dt1.v0("hvcC", byteBufferAllocate);
    }

    /* JADX WARN: Removed duplicated region for block: B:246:0x086c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ByteBuffer l(ArrayList arrayList, aj0 aj0Var) throws MissingResourceException, NumberFormatException {
        ByteBuffer byteBufferV0;
        ByteBuffer byteBufferU0;
        HashSet hashSet;
        long j;
        int i;
        int i2;
        int i3;
        jx2 jx2Var;
        int i4;
        long jN;
        int i5;
        ByteBuffer byteBufferAllocate;
        nc9 nc9Var;
        int i6;
        ByteBuffer byteBufferV02;
        ByteBuffer byteBufferU02;
        String str;
        aj0 aj0Var2;
        ByteBuffer byteBuffer;
        String str2;
        int i7;
        int i8;
        byte[] bArrW;
        int i9;
        ByteBuffer byteBufferAllocate2;
        short s;
        short s2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i10;
        ByteBuffer byteBufferAllocate3;
        ArrayList arrayList4 = arrayList;
        co5 co5Var = (co5) aj0Var.h0;
        HashSet hashSet2 = (HashSet) aj0Var.Z;
        int i11 = (int) co5Var.a;
        int i12 = (int) co5Var.b;
        long jMin = Long.MAX_VALUE;
        for (int i13 = 0; i13 < arrayList4.size(); i13++) {
            nc9 nc9Var2 = (nc9) arrayList4.get(i13);
            if (!nc9Var2.b.isEmpty()) {
                jMin = Math.min(((vf0) nc9Var2.b.get(0)).a, jMin);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = -9223372036854775807L;
        }
        if (jMin == -9223372036854775807L) {
            return ByteBuffer.allocate(0);
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int i14 = 0;
        int i15 = 1;
        long jMax = 0;
        while (i14 < arrayList4.size()) {
            nc9 nc9Var3 = (nc9) arrayList4.get(i14);
            if (nc9Var3.b.isEmpty()) {
                hashSet = hashSet2;
                arrayList2 = arrayList5;
                j = jMin;
                i10 = i15;
                i = i14;
                i8 = i12;
                i7 = i11;
                arrayList3 = arrayList6;
            } else {
                jx2 jx2Var2 = nc9Var3.a;
                ArrayList arrayList7 = nc9Var3.b;
                if (Objects.equals(jx2Var2.o, "video/av01") && jx2Var2.r.isEmpty()) {
                    ix2 ix2VarA = jx2Var2.a();
                    byte[] bArr = nc9Var3.h;
                    bArr.getClass();
                    ix2VarA.q = fm3.n(bArr);
                    jx2Var2 = new jx2(ix2VarA);
                }
                String iSO3Language = jx2Var2.d;
                int i16 = jx2Var2.w;
                int i17 = jx2Var2.v;
                hashSet = hashSet2;
                String str3 = jx2Var2.o;
                if (iSO3Language == null) {
                    j = jMin;
                    iSO3Language = null;
                } else {
                    Locale localeForLanguageTag = Locale.forLanguageTag(iSO3Language);
                    if (!localeForLanguageTag.getISO3Language().isEmpty()) {
                        iSO3Language = localeForLanguageTag.getISO3Language();
                    }
                    j = jMin;
                }
                int iA = nc9Var3.a();
                ArrayList arrayList8 = arrayList5;
                ArrayList arrayList9 = arrayList6;
                long j2 = nc9Var3.i;
                i = i14;
                ArrayList arrayList10 = new ArrayList(arrayList7.size());
                String str4 = iSO3Language;
                ArrayList arrayList11 = new ArrayList(arrayList7.size());
                int i18 = i12;
                if (arrayList7.isEmpty()) {
                    i3 = i11;
                    i2 = i15;
                    jx2Var = jx2Var2;
                    i4 = i16;
                } else {
                    long j3 = 0;
                    int i19 = 0;
                    boolean z = false;
                    while (i19 < arrayList7.size()) {
                        int i20 = i19;
                        long j4 = ((vf0) arrayList7.get(i19)).a;
                        arrayList10.add(Long.valueOf(j4));
                        if (j4 < j3) {
                            z = true;
                        }
                        i19 = i20 + 1;
                        j3 = j4;
                    }
                    if (z) {
                        Collections.sort(arrayList10);
                    }
                    long jLongValue = ((Long) arrayList10.get(0)).longValue();
                    i2 = i15;
                    int i21 = 1;
                    while (true) {
                        i3 = i11;
                        if (i21 >= arrayList10.size()) {
                            break;
                        }
                        ArrayList arrayList12 = arrayList10;
                        long jLongValue2 = ((Long) arrayList10.get(i21)).longValue();
                        jx2 jx2Var3 = jx2Var2;
                        int i22 = i16;
                        long j5 = iA;
                        long jN2 = n(jLongValue2, j5) - n(jLongValue, j5);
                        w02.K("Only 32-bit sample duration is allowed", jN2 <= 2147483647L);
                        arrayList11.add(Integer.valueOf((int) jN2));
                        i21++;
                        jLongValue = jLongValue2;
                        i11 = i3;
                        arrayList10 = arrayList12;
                        jx2Var2 = jx2Var3;
                        i16 = i22;
                    }
                    jx2Var = jx2Var2;
                    i4 = i16;
                    if (j2 != -9223372036854775807L) {
                        long j6 = iA;
                        jN = n(j2, j6) - n(jLongValue, j6);
                        w02.K("Only 32-bit sample duration is allowed", jN <= 2147483647L);
                    } else {
                        jN = -1;
                    }
                    int iIntValue = (int) jN;
                    if (iIntValue == -1) {
                        iIntValue = arrayList11.size() < 2 ? 0 : ((Integer) d6.H(arrayList11)).intValue();
                    }
                    arrayList11.add(Integer.valueOf(iIntValue));
                }
                long jIntValue = 0;
                for (int i23 = 0; i23 < arrayList11.size(); i23++) {
                    jIntValue += ((Integer) arrayList11.get(i23)).intValue();
                }
                long j7 = arrayList7.isEmpty() ? 0L : ((vf0) arrayList7.get(0)).a;
                long jS = ao9.S(jIntValue, 1000000L, nc9Var3.a(), RoundingMode.HALF_UP);
                long j8 = jIntValue;
                if (j7 < 0) {
                    jS -= Math.abs(j7);
                }
                int iF = tj5.f(str3);
                ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate((arrayList11.size() * 8) + 200);
                byteBufferAllocate4.putInt(0);
                int iPosition = byteBufferAllocate4.position();
                byteBufferAllocate4.putInt(0);
                long j9 = j7;
                int iPosition2 = -1;
                int i24 = 0;
                int i25 = 0;
                long j10 = -1;
                while (i24 < arrayList11.size()) {
                    int iIntValue2 = ((Integer) arrayList11.get(i24)).intValue();
                    long j11 = j8;
                    long j12 = iIntValue2;
                    if (j10 != j12) {
                        iPosition2 = byteBufferAllocate4.position();
                        byteBufferAllocate4.putInt(1);
                        byteBufferAllocate4.putInt(iIntValue2);
                        i25++;
                        j10 = j12;
                    } else {
                        byteBufferAllocate4.putInt(iPosition2, byteBufferAllocate4.getInt(iPosition2) + 1);
                    }
                    i24++;
                    j8 = j11;
                }
                long j13 = j8;
                byteBufferAllocate4.putInt(iPosition, i25);
                byteBufferAllocate4.flip();
                ByteBuffer byteBufferV03 = dt1.v0("stts", byteBufferAllocate4);
                if (tj5.j(str3)) {
                    int iA2 = nc9Var3.a();
                    ArrayList arrayList13 = new ArrayList(arrayList7.size());
                    if (!arrayList7.isEmpty()) {
                        long j14 = ((vf0) arrayList7.get(0)).a;
                        long j15 = 0;
                        long j16 = 0;
                        int i26 = 0;
                        boolean z2 = false;
                        while (i26 < arrayList7.size()) {
                            long j17 = j14;
                            long j18 = ((vf0) arrayList7.get(i26)).a - j17;
                            long j19 = j15;
                            long jN3 = n(j18, iA2) - j19;
                            int i27 = iA2;
                            w02.K("Only 32-bit composition offset is allowed", jN3 <= 2147483647L);
                            int i28 = i26;
                            long jIntValue2 = j19 + ((Integer) arrayList11.get(i26)).intValue();
                            arrayList13.add(Integer.valueOf((int) jN3));
                            if (j18 < j16) {
                                z2 = true;
                            }
                            j15 = jIntValue2;
                            i26 = i28 + 1;
                            j16 = j18;
                            j14 = j17;
                            iA2 = i27;
                        }
                        if (!z2) {
                            arrayList13.clear();
                        }
                    }
                    if (arrayList13.isEmpty()) {
                        byteBufferAllocate = ByteBuffer.allocate(0);
                    } else {
                        ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate((arrayList13.size() * 8) + 8);
                        byteBufferAllocate5.putInt(16777216);
                        int iPosition3 = byteBufferAllocate5.position();
                        byteBufferAllocate5.putInt(0);
                        int i29 = 0;
                        int i30 = -1;
                        int i31 = -1;
                        for (int i32 = 0; i32 < arrayList13.size(); i32++) {
                            int iIntValue3 = ((Integer) arrayList13.get(i32)).intValue();
                            if (i30 != iIntValue3) {
                                int iPosition4 = byteBufferAllocate5.position();
                                byteBufferAllocate5.putInt(1);
                                byteBufferAllocate5.putInt(iIntValue3);
                                i29++;
                                i31 = iPosition4;
                                i30 = iIntValue3;
                            } else {
                                byteBufferAllocate5.putInt(i31, byteBufferAllocate5.getInt(i31) + 1);
                            }
                        }
                        byteBufferAllocate5.putInt(iPosition3, i29);
                        byteBufferAllocate5.flip();
                        byteBufferAllocate = dt1.v0("ctts", byteBufferAllocate5);
                    }
                    i5 = 0;
                } else {
                    i5 = 0;
                    byteBufferAllocate = ByteBuffer.allocate(0);
                }
                ByteBuffer byteBuffer2 = byteBufferAllocate;
                ByteBuffer byteBufferAllocate6 = ByteBuffer.allocate((arrayList7.size() * 4) + 200);
                byteBufferAllocate6.putInt(i5);
                byteBufferAllocate6.putInt(i5);
                byteBufferAllocate6.putInt(arrayList7.size());
                for (int i33 = 0; i33 < arrayList7.size(); i33++) {
                    byteBufferAllocate6.putInt(((vf0) arrayList7.get(i33)).b);
                }
                byteBufferAllocate6.flip();
                ByteBuffer byteBufferV04 = dt1.v0("stsz", byteBufferAllocate6);
                ArrayList arrayList14 = nc9Var3.d;
                ByteBuffer byteBufferAllocate7 = ByteBuffer.allocate((arrayList14.size() * 12) + 200);
                byteBufferAllocate7.putInt(0);
                int iPosition5 = byteBufferAllocate7.position();
                byteBufferAllocate7.putInt(0);
                int i34 = 1;
                int i35 = 0;
                int i36 = -1;
                for (int i37 = 0; i37 < arrayList14.size(); i37++) {
                    int iIntValue4 = ((Integer) arrayList14.get(i37)).intValue();
                    if (iIntValue4 != i36) {
                        byteBufferAllocate7.putInt(i34);
                        byteBufferAllocate7.putInt(iIntValue4);
                        byteBufferAllocate7.putInt(1);
                        i35++;
                        i36 = iIntValue4;
                    }
                    i34++;
                }
                byteBufferAllocate7.putInt(iPosition5, i35);
                byteBufferAllocate7.flip();
                ByteBuffer byteBufferV05 = dt1.v0("stsc", byteBufferAllocate7);
                ArrayList arrayList15 = nc9Var3.c;
                ByteBuffer byteBufferAllocate8 = ByteBuffer.allocate((arrayList15.size() * 8) + 8);
                byteBufferAllocate8.putInt(0);
                byteBufferAllocate8.putInt(arrayList15.size());
                for (int i38 = 0; i38 < arrayList15.size(); i38++) {
                    byteBufferAllocate8.putLong(((Long) arrayList15.get(i38)).longValue());
                }
                byteBufferAllocate8.flip();
                ByteBuffer byteBufferV06 = dt1.v0("co64", byteBufferAllocate8);
                if (iF == -1 || iF == 5) {
                    nc9Var = nc9Var3;
                    i6 = i4;
                    ByteBuffer byteBufferAllocate9 = ByteBuffer.allocate(200);
                    byteBufferAllocate9.putInt(0);
                    byteBufferAllocate9.flip();
                    ByteBuffer byteBufferV07 = dt1.v0("nmhd", byteBufferAllocate9);
                    List list = jx2Var.r;
                    if ("application/x-itut-t35".equals(str3)) {
                        w02.A(list.size() == 1);
                        ByteBuffer byteBufferAllocate10 = ByteBuffer.allocate(200);
                        byteBufferAllocate10.putInt(0);
                        byteBufferAllocate10.putShort((short) 0);
                        byteBufferAllocate10.putShort((short) 1);
                        byteBufferAllocate10.put((byte) 0);
                        byteBufferAllocate10.put((byte[]) list.get(0));
                        byteBufferAllocate10.flip();
                        byteBufferV02 = dt1.v0("it35", byteBufferAllocate10);
                    } else {
                        ByteBuffer byteBufferAllocate11 = ByteBuffer.allocate(200);
                        str3.getClass();
                        String str5 = ao9.a;
                        byte[] bytes = str3.getBytes(StandardCharsets.UTF_8);
                        byteBufferAllocate11.putInt(0);
                        byteBufferAllocate11.putShort((short) 0);
                        byteBufferAllocate11.putShort((short) 1);
                        byteBufferAllocate11.put(bytes);
                        byteBufferAllocate11.put((byte) 0);
                        byteBufferAllocate11.put(bytes);
                        byteBufferAllocate11.put((byte) 0);
                        byteBufferAllocate11.flip();
                        byteBufferV02 = dt1.v0("mett", byteBufferAllocate11);
                    }
                    byteBufferU02 = dt1.u0("stbl", Arrays.asList(m(byteBufferV02), byteBufferV03, byteBufferV04, byteBufferV05, byteBufferV06));
                    str = "MetaHandle";
                    aj0Var2 = aj0Var;
                    byteBuffer = byteBufferV07;
                    str2 = "meta";
                } else if (iF == 1) {
                    jx2 jx2Var4 = jx2Var;
                    i6 = i4;
                    ByteBuffer byteBufferAllocate12 = ByteBuffer.allocate(200);
                    byteBufferAllocate12.putInt(0);
                    byteBufferAllocate12.putShort((short) 0);
                    byteBufferAllocate12.putShort((short) 0);
                    byteBufferAllocate12.flip();
                    ByteBuffer byteBufferV08 = dt1.v0("smhd", byteBufferAllocate12);
                    String strC = c(jx2Var4);
                    ByteBuffer byteBufferB = b(jx2Var4);
                    ByteBuffer byteBufferAllocate13 = ByteBuffer.allocate(byteBufferB.remaining() + 200);
                    byteBufferAllocate13.putInt(0);
                    byteBufferAllocate13.putShort((short) 0);
                    nc9Var = nc9Var3;
                    byteBufferAllocate13.putShort((short) 1);
                    byteBufferAllocate13.putInt(0);
                    byteBufferAllocate13.putInt(0);
                    byteBufferAllocate13.putShort((short) jx2Var4.G);
                    byteBufferAllocate13.putShort((short) 16);
                    byteBufferAllocate13.putShort((short) 0);
                    byteBufferAllocate13.putShort((short) 0);
                    byteBufferAllocate13.putInt(jx2Var4.H << 16);
                    byteBufferAllocate13.put(byteBufferB);
                    byteBufferAllocate13.flip();
                    byteBufferU02 = dt1.u0("stbl", Arrays.asList(m(dt1.v0(strC, byteBufferAllocate13)), byteBufferV03, byteBufferV04, byteBufferV05, byteBufferV06));
                    str2 = "soun";
                    str = "SoundHandle";
                    aj0Var2 = aj0Var;
                    byteBuffer = byteBufferV08;
                } else {
                    if (iF != 2) {
                        qi0.n("Unsupported track type");
                        return null;
                    }
                    ByteBuffer byteBufferAllocate14 = ByteBuffer.allocate(200);
                    byteBufferAllocate14.putInt(0);
                    byteBufferAllocate14.putShort((short) 0);
                    byteBufferAllocate14.putShort((short) 0);
                    byteBufferAllocate14.putShort((short) 0);
                    byteBufferAllocate14.putShort((short) 0);
                    byteBufferAllocate14.flip();
                    ByteBuffer byteBufferV09 = dt1.v0("vmhd", byteBufferAllocate14);
                    ByteBuffer byteBufferB2 = b(jx2Var);
                    jx2 jx2Var5 = jx2Var;
                    v81 v81Var = jx2Var5.E;
                    String strC2 = c(jx2Var5);
                    ByteBuffer byteBufferAllocate15 = ByteBuffer.allocate(byteBufferB2.limit() + 200);
                    byteBufferAllocate15.putInt(0);
                    byteBufferAllocate15.putShort((short) 0);
                    byteBufferAllocate15.putShort((short) 1);
                    byteBufferAllocate15.putShort((short) 0);
                    byteBufferAllocate15.putShort((short) 0);
                    byteBufferAllocate15.putInt(0);
                    byteBufferAllocate15.putInt(0);
                    byteBufferAllocate15.putInt(0);
                    byteBufferAllocate15.putShort(i17 != -1 ? (short) i17 : (short) 0);
                    i6 = i4;
                    byteBufferAllocate15.putShort(i6 != -1 ? (short) i6 : (short) 0);
                    byteBufferAllocate15.putInt(4718592);
                    byteBufferAllocate15.putInt(4718592);
                    byteBufferAllocate15.putInt(0);
                    byteBufferAllocate15.putShort((short) 1);
                    byteBufferAllocate15.putLong(0L);
                    byteBufferAllocate15.putLong(0L);
                    byteBufferAllocate15.putLong(0L);
                    byteBufferAllocate15.putLong(0L);
                    byteBufferAllocate15.putShort((short) 24);
                    byteBufferAllocate15.putShort((short) -1);
                    byteBufferAllocate15.put(byteBufferB2);
                    if (v81Var != null && strC2.equals("vp09")) {
                        byte[] bArr2 = v81Var.d;
                        if (bArr2 != null) {
                            ByteBuffer byteBufferAllocate16 = ByteBuffer.allocate(200);
                            byteBufferAllocate16.putInt(0);
                            byteBufferAllocate16.put(bArr2);
                            byteBufferAllocate16.flip();
                            byteBufferAllocate3 = dt1.v0("SmDm", byteBufferAllocate16);
                        } else {
                            byteBufferAllocate3 = ByteBuffer.allocate(0);
                        }
                        byteBufferAllocate15.put(byteBufferAllocate3);
                    }
                    ByteBuffer byteBufferAllocate17 = ByteBuffer.allocate(8);
                    byteBufferAllocate17.putInt(65536);
                    byteBufferAllocate17.putInt(65536);
                    byteBufferAllocate17.rewind();
                    byteBufferAllocate15.put(dt1.v0("pasp", byteBufferAllocate17));
                    if (v81Var != null) {
                        int i39 = v81Var.a;
                        ByteBuffer byteBufferAllocate18 = ByteBuffer.allocate(20);
                        byteBufferAllocate18.put((byte) 110);
                        byteBufferAllocate18.put((byte) 99);
                        byteBufferAllocate18.put((byte) 108);
                        byteBufferAllocate18.put((byte) 120);
                        short s3 = (short) (i39 != 2 ? i39 != 6 ? 1 : 9 : 5);
                        short sD = (short) v81.d(v81Var.c);
                        short s4 = (short) (i39 != 2 ? i39 != 6 ? 1 : 9 : 6);
                        byte b = v81Var.b == 1 ? (byte) -128 : (byte) 0;
                        byteBufferAllocate18.putShort(s3);
                        byteBufferAllocate18.putShort(sD);
                        byteBufferAllocate18.putShort(s4);
                        byteBufferAllocate18.put(b);
                        byteBufferAllocate18.flip();
                        byteBufferAllocate15.put(dt1.v0("colr", byteBufferAllocate18));
                    }
                    byteBufferAllocate15.flip();
                    ByteBuffer byteBufferM = m(dt1.v0(strC2, byteBufferAllocate15));
                    ByteBuffer byteBufferAllocate19 = ByteBuffer.allocate((arrayList7.size() * 4) + 200);
                    byteBufferAllocate19.putInt(0);
                    int iPosition6 = byteBufferAllocate19.position();
                    byteBufferAllocate19.putInt(arrayList7.size());
                    int i40 = 1;
                    int i41 = 0;
                    for (int i42 = 0; i42 < arrayList7.size(); i42++) {
                        if ((((vf0) arrayList7.get(i42)).c & 1) > 0) {
                            byteBufferAllocate19.putInt(i40);
                            i41++;
                        }
                        i40++;
                    }
                    byteBufferAllocate19.putInt(iPosition6, i41);
                    byteBufferAllocate19.flip();
                    byteBufferU02 = dt1.u0("stbl", Arrays.asList(byteBufferM, byteBufferV03, byteBuffer2, byteBufferV04, byteBufferV05, byteBufferV06, dt1.v0("stss", byteBufferAllocate19)));
                    str2 = "vide";
                    str = "VideoHandle";
                    aj0Var2 = aj0Var;
                    nc9Var = nc9Var3;
                    byteBuffer = byteBufferV09;
                }
                int i43 = ((bo5) aj0Var2.X).a;
                ByteBuffer byteBufferAllocate20 = ByteBuffer.allocate(200);
                byteBufferAllocate20.putInt(7);
                i7 = i3;
                byteBufferAllocate20.putInt(i7);
                i8 = i18;
                byteBufferAllocate20.putInt(i8);
                int i44 = i2;
                byteBufferAllocate20.putInt(i44);
                byteBufferAllocate20.putInt(0);
                ByteBuffer byteBuffer3 = byteBuffer;
                String str6 = str2;
                byteBufferAllocate20.putInt((int) n(jS, 10000L));
                byteBufferAllocate20.putInt(0);
                byteBufferAllocate20.putInt(0);
                byteBufferAllocate20.putInt(0);
                byteBufferAllocate20.putShort(tj5.g(str3) ? (short) 256 : (short) 0);
                byteBufferAllocate20.putShort((short) 0);
                if (i43 == 0) {
                    bArrW = ao9.W(65536, 0, 0, 0, 65536, 0, 0, 0, 1073741824);
                } else if (i43 == 90) {
                    bArrW = ao9.W(0, 65536, 0, -65536, 0, 0, 0, 0, 1073741824);
                } else if (i43 == 180) {
                    bArrW = ao9.W(-65536, 0, 0, 0, -65536, 0, 0, 0, 1073741824);
                } else {
                    if (i43 != 270) {
                        qi0.n(u06.k(i43, "invalid orientation "));
                        return null;
                    }
                    bArrW = ao9.W(0, -65536, 0, 65536, 0, 0, 0, 0, 1073741824);
                }
                byteBufferAllocate20.put(bArrW);
                if (i17 == -1) {
                    i17 = 0;
                }
                if (i6 == -1) {
                    i6 = 0;
                }
                byteBufferAllocate20.putInt(i17 << 16);
                byteBufferAllocate20.putInt(i6 << 16);
                byteBufferAllocate20.flip();
                ByteBuffer byteBufferV010 = dt1.v0("tkhd", byteBufferAllocate20);
                long jA = nc9Var.a();
                long j20 = j > 0 ? j9 - j : j9;
                if (j20 != 0) {
                    ByteBuffer byteBufferAllocate21 = ByteBuffer.allocate(50);
                    byteBufferAllocate21.putInt(16777216);
                    if (j20 > 0) {
                        byteBufferAllocate21.putInt(2);
                        byteBufferAllocate21.put(e(n(j20, 10000L), -1L));
                        byteBufferAllocate21.put(e(n(jS, 10000L), 0L));
                    } else {
                        byteBufferAllocate21.putInt(1);
                        byteBufferAllocate21.put(e(n(jS, 10000L), n(Math.abs(j20), jA)));
                    }
                    byteBufferAllocate21.flip();
                    byteBufferAllocate2 = dt1.v0("edts", dt1.v0("elst", byteBufferAllocate21));
                    i9 = 0;
                } else {
                    i9 = 0;
                    byteBufferAllocate2 = ByteBuffer.allocate(0);
                }
                int iA3 = nc9Var.a();
                ByteBuffer byteBufferAllocate22 = ByteBuffer.allocate(200);
                byteBufferAllocate22.putInt(i9);
                byteBufferAllocate22.putInt(i7);
                byteBufferAllocate22.putInt(i8);
                byteBufferAllocate22.putInt(iA3);
                byteBufferAllocate22.putInt((int) j13);
                if (str4 == null) {
                    s = 0;
                    s2 = 0;
                    byteBufferAllocate22.putShort(s);
                    byteBufferAllocate22.putShort(s2);
                    byteBufferAllocate22.flip();
                    ByteBuffer byteBufferV011 = dt1.v0("mdhd", byteBufferAllocate22);
                    ByteBuffer byteBufferJ = j(str6, str);
                    ByteBuffer byteBufferAllocate23 = ByteBuffer.allocate(4);
                    byteBufferAllocate23.putInt(1);
                    byteBufferAllocate23.flip();
                    ByteBuffer[] byteBufferArr = {dt1.v0("url ", byteBufferAllocate23)};
                    ByteBuffer byteBufferAllocate24 = ByteBuffer.allocate(8);
                    byteBufferAllocate24.putInt(0);
                    byteBufferAllocate24.putInt(1);
                    byteBufferAllocate24.flip();
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(byteBufferAllocate24);
                    Collections.addAll(arrayList16, byteBufferArr);
                    ByteBuffer byteBufferU03 = dt1.u0("trak", Arrays.asList(byteBufferV010, byteBufferAllocate2, dt1.u0("mdia", Arrays.asList(byteBufferV011, byteBufferJ, dt1.u0("minf", Arrays.asList(byteBuffer3, dt1.v0("dinf", dt1.u0("dref", arrayList16)), byteBufferU02))))));
                    arrayList2 = arrayList8;
                    arrayList2.add(byteBufferU03);
                    jMax = Math.max(jMax, jS);
                    ByteBuffer byteBufferAllocate25 = ByteBuffer.allocate(24);
                    byteBufferAllocate25.putInt(0);
                    byteBufferAllocate25.putInt(i44);
                    byteBufferAllocate25.putInt(1);
                    byteBufferAllocate25.putInt(0);
                    byteBufferAllocate25.putInt(0);
                    byteBufferAllocate25.putInt(0);
                    byteBufferAllocate25.flip();
                    arrayList3 = arrayList9;
                    arrayList3.add(dt1.v0("trex", byteBufferAllocate25));
                    i10 = i44 + 1;
                } else {
                    byte[] bytes2 = str4.getBytes(StandardCharsets.UTF_8);
                    if (bytes2.length == 3) {
                        s2 = 0;
                        s = (short) (((bytes2[2] & 31) + ((bytes2[1] & 31) << 5) + ((bytes2[0] & 31) << 10)) & 32767);
                    }
                    byteBufferAllocate22.putShort(s);
                    byteBufferAllocate22.putShort(s2);
                    byteBufferAllocate22.flip();
                    ByteBuffer byteBufferV0112 = dt1.v0("mdhd", byteBufferAllocate22);
                    ByteBuffer byteBufferJ2 = j(str6, str);
                    ByteBuffer byteBufferAllocate232 = ByteBuffer.allocate(4);
                    byteBufferAllocate232.putInt(1);
                    byteBufferAllocate232.flip();
                    ByteBuffer[] byteBufferArr2 = {dt1.v0("url ", byteBufferAllocate232)};
                    ByteBuffer byteBufferAllocate242 = ByteBuffer.allocate(8);
                    byteBufferAllocate242.putInt(0);
                    byteBufferAllocate242.putInt(1);
                    byteBufferAllocate242.flip();
                    ArrayList arrayList162 = new ArrayList();
                    arrayList162.add(byteBufferAllocate242);
                    Collections.addAll(arrayList162, byteBufferArr2);
                    ByteBuffer byteBufferU032 = dt1.u0("trak", Arrays.asList(byteBufferV010, byteBufferAllocate2, dt1.u0("mdia", Arrays.asList(byteBufferV0112, byteBufferJ2, dt1.u0("minf", Arrays.asList(byteBuffer3, dt1.v0("dinf", dt1.u0("dref", arrayList162)), byteBufferU02))))));
                    arrayList2 = arrayList8;
                    arrayList2.add(byteBufferU032);
                    jMax = Math.max(jMax, jS);
                    ByteBuffer byteBufferAllocate252 = ByteBuffer.allocate(24);
                    byteBufferAllocate252.putInt(0);
                    byteBufferAllocate252.putInt(i44);
                    byteBufferAllocate252.putInt(1);
                    byteBufferAllocate252.putInt(0);
                    byteBufferAllocate252.putInt(0);
                    byteBufferAllocate252.putInt(0);
                    byteBufferAllocate252.flip();
                    arrayList3 = arrayList9;
                    arrayList3.add(dt1.v0("trex", byteBufferAllocate252));
                    i10 = i44 + 1;
                }
            }
            arrayList5 = arrayList2;
            arrayList6 = arrayList3;
            i14 = i + 1;
            i11 = i7;
            i12 = i8;
            hashSet2 = hashSet;
            jMin = j;
            i15 = i10;
            arrayList4 = arrayList;
        }
        HashSet hashSet3 = hashSet2;
        ArrayList arrayList17 = arrayList5;
        int i45 = i15;
        ByteBuffer byteBufferAllocate26 = ByteBuffer.allocate(200);
        byteBufferAllocate26.putInt(0);
        byteBufferAllocate26.putInt(i11);
        byteBufferAllocate26.putInt(i12);
        byteBufferAllocate26.putInt(10000);
        byteBufferAllocate26.putInt((int) n(jMax, 10000L));
        byteBufferAllocate26.putInt(65536);
        byteBufferAllocate26.putShort((short) 256);
        byteBufferAllocate26.putShort((short) 0);
        byteBufferAllocate26.putInt(0);
        byteBufferAllocate26.putInt(0);
        int[] iArr = {65536, 0, 0, 0, 65536, 0, 0, 0, 1073741824};
        for (int i46 = 0; i46 < 9; i46++) {
            byteBufferAllocate26.putInt(iArr[i46]);
        }
        for (int i47 = 0; i47 < 6; i47++) {
            byteBufferAllocate26.putInt(0);
        }
        byteBufferAllocate26.putInt(i45);
        byteBufferAllocate26.flip();
        ByteBuffer byteBufferV012 = dt1.v0("mvhd", byteBufferAllocate26);
        zn5 zn5Var = (zn5) aj0Var.Y;
        if (zn5Var == null) {
            byteBufferV0 = ByteBuffer.allocate(0);
        } else {
            Object[] objArr = {Float.valueOf(zn5Var.a), Float.valueOf(zn5Var.b)};
            String str7 = ao9.a;
            String str8 = String.format(Locale.US, "%+.4f%+.4f/", objArr);
            ByteBuffer byteBufferAllocate27 = ByteBuffer.allocate(str8.length() + 4);
            byteBufferAllocate27.putShort((short) (byteBufferAllocate27.capacity() - 4));
            byteBufferAllocate27.putShort((short) 5575);
            byteBufferAllocate27.put(str8.getBytes(StandardCharsets.UTF_8));
            w02.L(byteBufferAllocate27.limit() == byteBufferAllocate27.capacity());
            byteBufferAllocate27.flip();
            byteBufferV0 = dt1.v0("udta", dt1.w0(new byte[]{-87, 120, 121, 122}, byteBufferAllocate27));
        }
        if (hashSet3.isEmpty()) {
            byteBufferU0 = ByteBuffer.allocate(0);
        } else {
            ByteBuffer byteBufferJ3 = j("mdta", "");
            ArrayList arrayListF = x32.F(hashSet3);
            int length = 0;
            for (int i48 = 0; i48 < arrayListF.size(); i48++) {
                length += ((w75) arrayListF.get(i48)).a.length() + 8;
            }
            ByteBuffer byteBufferAllocate28 = ByteBuffer.allocate(length + 8);
            byteBufferAllocate28.putInt(0);
            byteBufferAllocate28.putInt(arrayListF.size());
            for (int i49 = 0; i49 < arrayListF.size(); i49++) {
                String str9 = ((w75) arrayListF.get(i49)).a;
                String str10 = ao9.a;
                byteBufferAllocate28.put(dt1.v0("mdta", ByteBuffer.wrap(str9.getBytes(StandardCharsets.UTF_8))));
            }
            byteBufferAllocate28.flip();
            ByteBuffer byteBufferV013 = dt1.v0("keys", byteBufferAllocate28);
            ArrayList arrayListF2 = x32.F(hashSet3);
            int length2 = 0;
            for (int i50 = 0; i50 < arrayListF2.size(); i50++) {
                length2 += ((w75) arrayListF2.get(i50)).b.length + 24;
            }
            ByteBuffer byteBufferAllocate29 = ByteBuffer.allocate(length2);
            int i51 = 0;
            while (i51 < arrayListF2.size()) {
                int i52 = i51 + 1;
                w75 w75Var = (w75) arrayListF2.get(i51);
                ByteBuffer byteBufferAllocate30 = ByteBuffer.allocate(w75Var.b.length + 8);
                byteBufferAllocate30.putInt(w75Var.d);
                byteBufferAllocate30.putInt(w75Var.c);
                byteBufferAllocate30.put(w75Var.b);
                byteBufferAllocate30.flip();
                ByteBuffer byteBufferV014 = dt1.v0("data", byteBufferAllocate30);
                byteBufferAllocate29.putInt(byteBufferV014.remaining() + 8);
                byteBufferAllocate29.putInt(i52);
                byteBufferAllocate29.put(byteBufferV014);
                i51 = i52;
            }
            byteBufferAllocate29.flip();
            byteBufferU0 = dt1.u0("meta", Arrays.asList(byteBufferJ3, byteBufferV013, dt1.v0("ilst", byteBufferAllocate29)));
        }
        ArrayList arrayList18 = new ArrayList();
        arrayList18.add(byteBufferV012);
        arrayList18.add(byteBufferV0);
        arrayList18.add(byteBufferU0);
        arrayList18.addAll(arrayList17);
        return dt1.u0("moov", arrayList18);
    }

    public static ByteBuffer m(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.limit() + 200);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putInt(1);
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        return dt1.v0("stsd", byteBufferAllocate);
    }

    public static long n(long j, long j2) {
        return ao9.S(j, j2, 1000000L, RoundingMode.HALF_UP);
    }
}
