package defpackage;

import android.util.Pair;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class a71 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final String[] b = {"", "A", "B", "C"};
    public static final Pattern c = Pattern.compile("^\\D?(\\d+)$");

    public static String a(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        Object[] objArr = {b[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i4)};
        String str = ao9.a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i5 = 0; i5 < length; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0606 A[Catch: NumberFormatException -> 0x0610, TRY_LEAVE, TryCatch #7 {NumberFormatException -> 0x0610, blocks: (B:438:0x05b9, B:440:0x05cd, B:451:0x05eb, B:462:0x0606), top: B:707:0x05b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair b(jx2 jx2Var) {
        char c2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Integer num;
        Integer num2 = 1024;
        String str = jx2Var.k;
        v81 v81Var = jx2Var.E;
        String str2 = jx2Var.k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(jx2Var.o)) {
            if (strArrSplit.length < 3) {
                fo0.z("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
                return null;
            }
            Matcher matcher = c.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                fo0.z("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                switch (strGroup) {
                    case "00":
                        num = 1;
                        break;
                    case "01":
                        num = 2;
                        break;
                    case "02":
                        num = 4;
                        break;
                    case "03":
                        num = 8;
                        break;
                    case "04":
                        num = 16;
                        break;
                    case "05":
                        num = 32;
                        break;
                    case "06":
                        num = 64;
                        break;
                    case "07":
                        num = 128;
                        break;
                    case "08":
                        num = 256;
                        break;
                    case "09":
                        num = 512;
                        break;
                    case "10":
                        num = num2;
                        break;
                }
            } else {
                num = null;
            }
            if (num == null) {
                fo0.z("Unknown Dolby Vision profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
            String str3 = strArrSplit[2];
            if (str3 != null) {
                switch (str3) {
                    case "01":
                        num2 = 1;
                        break;
                    case "02":
                        num2 = 2;
                        break;
                    case "03":
                        num2 = 4;
                        break;
                    case "04":
                        num2 = 8;
                        break;
                    case "05":
                        num2 = 16;
                        break;
                    case "06":
                        num2 = 32;
                        break;
                    case "07":
                        num2 = 64;
                        break;
                    case "08":
                        num2 = 128;
                        break;
                    case "09":
                        num2 = 256;
                        break;
                    case "10":
                        num2 = 512;
                        break;
                    case "12":
                        num2 = 2048;
                        break;
                    case "13":
                        num2 = 4096;
                        break;
                }
            } else {
                num2 = null;
            }
            if (num2 != null) {
                return new Pair(num, num2);
            }
            fo0.z("Unknown Dolby Vision level string: ", str3, "CodecSpecificDataUtil");
            return null;
        }
        String str4 = strArrSplit[0];
        str4.getClass();
        switch (str4.hashCode()) {
            case 2986313:
                if (!str4.equals("ac-4")) {
                    c2 = 65535;
                    break;
                } else {
                    c2 = 0;
                    break;
                }
            case 3001066:
                if (str4.equals("apv1")) {
                    c2 = 1;
                    break;
                }
                break;
            case 3004662:
                if (str4.equals("av01")) {
                    c2 = 2;
                    break;
                }
                break;
            case 3006243:
                if (str4.equals("avc1")) {
                    c2 = 3;
                    break;
                }
                break;
            case 3006244:
                if (str4.equals("avc2")) {
                    c2 = 4;
                    break;
                }
                break;
            case 3199032:
                if (str4.equals("hev1")) {
                    c2 = 5;
                    break;
                }
                break;
            case 3214780:
                if (str4.equals("hvc1")) {
                    c2 = 6;
                    break;
                }
                break;
            case 3224753:
                if (str4.equals("iamf")) {
                    c2 = 7;
                    break;
                }
                break;
            case 3356560:
                if (str4.equals("mp4a")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 3475740:
                if (str4.equals("s263")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 3624515:
                if (str4.equals("vp09")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 3631854:
                if (str4.equals("vvc1")) {
                    c2 = 11;
                    break;
                }
                break;
            case 3632040:
                if (str4.equals("vvi1")) {
                    c2 = '\f';
                    break;
                }
                break;
        }
        int i16 = 8192;
        switch (c2) {
            case 0:
                if (strArrSplit.length != 4) {
                    fo0.z("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i17 = Integer.parseInt(strArrSplit[1]);
                        int i18 = Integer.parseInt(strArrSplit[2]);
                        int i19 = Integer.parseInt(strArrSplit[3]);
                        if (i17 != 0) {
                            if (i17 != 1) {
                                if (i17 == 2) {
                                    i = i18 == 1 ? 1026 : i18 == 2 ? 1028 : -1;
                                }
                            } else if (i18 == 0) {
                                i = 513;
                            } else if (i18 == 1) {
                                i = 514;
                            }
                        } else if (i18 == 0) {
                            i = 257;
                        }
                        if (i == -1) {
                            r55.p0("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i17 + "." + i18);
                            break;
                        } else {
                            if (i19 == 0) {
                                i2 = 1;
                            } else if (i19 == 1) {
                                i2 = 2;
                            } else if (i19 == 2) {
                                i2 = 4;
                            } else if (i19 == 3) {
                                i2 = 8;
                            } else if (i19 != 4) {
                                i3 = -1;
                                i2 = -1;
                                if (i2 == i3) {
                                    break;
                                } else {
                                    wl1.z("Unknown AC-4 level: ", i19, "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                i2 = 16;
                            }
                            i3 = -1;
                            if (i2 == i3) {
                            }
                        }
                    } catch (NumberFormatException unused) {
                        fo0.z("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
            case 1:
                if (strArrSplit.length < 4) {
                    fo0.z("Ignoring malformed APV codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i20 = Integer.parseInt(strArrSplit[1].substring(4));
                        int i21 = Integer.parseInt(strArrSplit[2].substring(4));
                        int i22 = Integer.parseInt(strArrSplit[3].substring(4));
                        if (i20 != 33) {
                            if (i20 != 44) {
                                wl1.z("Ignoring invalid APV profile: ", i20, "CodecSpecificDataUtil");
                                break;
                            }
                        } else {
                            i16 = 1;
                        }
                        int i23 = (i21 / 30) * 2;
                        if (i21 % 30 == 0) {
                            i23--;
                        }
                        break;
                    } catch (NumberFormatException e) {
                        r55.q0("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str2, e);
                        return null;
                    }
                }
            case 2:
                if (strArrSplit.length < 4) {
                    fo0.z("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i24 = Integer.parseInt(strArrSplit[1]);
                        int i25 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i26 = Integer.parseInt(strArrSplit[3]);
                        if (i24 == 0) {
                            int i27 = 8;
                            if (i26 != 8 && i26 != 10) {
                                wl1.z("Unknown AV1 bit depth: ", i26, "CodecSpecificDataUtil");
                                break;
                            } else {
                                int i28 = i26 == 8 ? 1 : (v81Var == null || !(v81Var.d != null || (i4 = v81Var.c) == 7 || i4 == 6)) ? 2 : 4096;
                                switch (i25) {
                                    case 0:
                                        i27 = 1;
                                        break;
                                    case 1:
                                        i27 = 2;
                                        break;
                                    case 2:
                                        i27 = 4;
                                        break;
                                    case 3:
                                        break;
                                    case 4:
                                        i27 = 16;
                                        break;
                                    case 5:
                                        i27 = 32;
                                        break;
                                    case 6:
                                        i27 = 64;
                                        break;
                                    case 7:
                                        i27 = 128;
                                        break;
                                    case 8:
                                        i27 = 256;
                                        break;
                                    case 9:
                                        i27 = 512;
                                        break;
                                    case DictionaryEntry.BASE_FORM /* 10 */:
                                        i27 = 1024;
                                        break;
                                    case DictionaryEntry.READING /* 11 */:
                                        i27 = 2048;
                                        break;
                                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                                        i27 = 4096;
                                        break;
                                    case 13:
                                        i27 = 8192;
                                        break;
                                    case 14:
                                        i27 = 16384;
                                        break;
                                    case 15:
                                        i27 = 32768;
                                        break;
                                    case 16:
                                        i27 = 65536;
                                        break;
                                    case 17:
                                        i27 = 131072;
                                        break;
                                    case 18:
                                        i27 = 262144;
                                        break;
                                    case 19:
                                        i27 = 524288;
                                        break;
                                    case 20:
                                        i27 = 1048576;
                                        break;
                                    case 21:
                                        i27 = 2097152;
                                        break;
                                    case 22:
                                        i27 = 4194304;
                                        break;
                                    case 23:
                                        i27 = 8388608;
                                        break;
                                    default:
                                        i27 = -1;
                                        break;
                                }
                                if (i27 != -1) {
                                    break;
                                } else {
                                    wl1.z("Unknown AV1 level: ", i25, "CodecSpecificDataUtil");
                                    break;
                                }
                            }
                        } else {
                            wl1.z("Unknown AV1 profile: ", i24, "CodecSpecificDataUtil");
                            break;
                        }
                    } catch (NumberFormatException unused2) {
                        fo0.z("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
                break;
            case 3:
            case 4:
                if (strArrSplit.length < 2) {
                    fo0.z("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        if (strArrSplit[1].length() != 6) {
                            i5 = 16;
                            if (strArrSplit.length < 3) {
                                r55.p0("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str2);
                                break;
                            } else {
                                i6 = Integer.parseInt(strArrSplit[1]);
                                i7 = Integer.parseInt(strArrSplit[2]);
                            }
                        } else {
                            i5 = 16;
                            i6 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i7 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        }
                        if (i6 != 66) {
                            if (i6 == 77) {
                                i9 = -1;
                                i8 = 2;
                            } else if (i6 == 88) {
                                i9 = -1;
                                i8 = 4;
                            } else if (i6 == 100) {
                                i9 = -1;
                                i8 = 8;
                            } else if (i6 == 110) {
                                i8 = i5;
                            } else if (i6 == 122) {
                                i9 = -1;
                                i8 = 32;
                            } else if (i6 != 244) {
                                i9 = -1;
                                i8 = -1;
                            } else {
                                i9 = -1;
                                i8 = 64;
                            }
                            if (i8 == i9) {
                                switch (i7) {
                                    case DictionaryEntry.BASE_FORM /* 10 */:
                                        i5 = 1;
                                        i10 = -1;
                                        break;
                                    case DictionaryEntry.READING /* 11 */:
                                        i10 = -1;
                                        i5 = 4;
                                        break;
                                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                                        i10 = -1;
                                        i5 = 8;
                                        break;
                                    case 13:
                                        i10 = -1;
                                        break;
                                    default:
                                        switch (i7) {
                                            case 20:
                                                i10 = -1;
                                                i5 = 32;
                                                break;
                                            case 21:
                                                i10 = -1;
                                                i5 = 64;
                                                break;
                                            case 22:
                                                i10 = -1;
                                                i5 = 128;
                                                break;
                                            default:
                                                switch (i7) {
                                                    case 30:
                                                        i5 = 256;
                                                        i10 = -1;
                                                        break;
                                                    case 31:
                                                        i10 = -1;
                                                        i5 = 512;
                                                        break;
                                                    case 32:
                                                        i10 = -1;
                                                        i5 = 1024;
                                                        break;
                                                    default:
                                                        switch (i7) {
                                                            case 40:
                                                                i10 = -1;
                                                                i5 = 2048;
                                                                break;
                                                            case 41:
                                                                i10 = -1;
                                                                i5 = 4096;
                                                                break;
                                                            case 42:
                                                                i5 = 8192;
                                                                i10 = -1;
                                                                break;
                                                            default:
                                                                switch (i7) {
                                                                    case 50:
                                                                        i5 = 16384;
                                                                        i10 = -1;
                                                                        break;
                                                                    case 51:
                                                                        i5 = 32768;
                                                                        i10 = -1;
                                                                        break;
                                                                    case 52:
                                                                        i5 = 65536;
                                                                        i10 = -1;
                                                                        break;
                                                                    default:
                                                                        i10 = -1;
                                                                        i5 = -1;
                                                                        break;
                                                                }
                                                        }
                                                }
                                        }
                                }
                                if (i5 != i10) {
                                    break;
                                } else {
                                    wl1.z("Unknown AVC level: ", i7, "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                wl1.z("Unknown AVC profile: ", i6, "CodecSpecificDataUtil");
                                break;
                            }
                        } else {
                            i8 = 1;
                        }
                        i9 = -1;
                        if (i8 == i9) {
                        }
                    } catch (NumberFormatException unused3) {
                        fo0.z("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
            case 7:
                if (strArrSplit.length < 4) {
                    fo0.z("Ignoring malformed IAMF codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i29 = 1 << (Integer.parseInt(strArrSplit[1]) + 16);
                        String str5 = strArrSplit[3];
                        str5.getClass();
                        switch (str5) {
                            case "Opus":
                                i11 = 1;
                                break;
                            case "fLaC":
                                i11 = 4;
                                break;
                            case "ipcm":
                                i11 = 8;
                                break;
                            case "mp4a":
                                i11 = 2;
                                break;
                            default:
                                r55.p0("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArrSplit[3]);
                                break;
                        }
                        break;
                    } catch (NumberFormatException e2) {
                        r55.q0("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArrSplit[1], e2);
                        return null;
                    }
                }
            case '\b':
                if (strArrSplit.length == 3) {
                    try {
                        if ("audio/mp4a-latm".equals(tj5.c(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i30 = Integer.parseInt(strArrSplit[2]);
                            int i31 = 17;
                            if (i30 == 17) {
                                i12 = -1;
                                if (i31 != i12) {
                                    break;
                                }
                            } else {
                                if (i30 != 20) {
                                    i31 = 23;
                                    if (i30 != 23) {
                                        i31 = 29;
                                        if (i30 != 29) {
                                            i31 = 39;
                                            if (i30 != 39) {
                                                i31 = 42;
                                                if (i30 != 42) {
                                                    switch (i30) {
                                                        case 1:
                                                            i31 = 1;
                                                            break;
                                                        case 2:
                                                            i12 = -1;
                                                            i31 = 2;
                                                            break;
                                                        case 3:
                                                            i31 = 3;
                                                            break;
                                                        case 4:
                                                            i12 = -1;
                                                            i31 = 4;
                                                            break;
                                                        case 5:
                                                            i31 = 5;
                                                            break;
                                                        case 6:
                                                            i12 = -1;
                                                            i31 = 6;
                                                            break;
                                                        default:
                                                            i12 = -1;
                                                            i31 = -1;
                                                            break;
                                                    }
                                                    if (i31 != i12) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    i31 = 20;
                                }
                                i12 = -1;
                                if (i31 != i12) {
                                }
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        fo0.z("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    }
                } else {
                    fo0.z("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                }
                break;
            case '\t':
                Pair pair = new Pair(1, 1);
                if (strArrSplit.length < 3) {
                    fo0.z("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        break;
                    } catch (NumberFormatException unused5) {
                        fo0.z("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                        return pair;
                    }
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                if (strArrSplit.length < 3) {
                    fo0.z("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i32 = Integer.parseInt(strArrSplit[1]);
                        int i33 = Integer.parseInt(strArrSplit[2]);
                        int i34 = i32 != 0 ? i32 != 1 ? i32 != 2 ? i32 != 3 ? -1 : 8 : 4 : 2 : 1;
                        if (i34 == -1) {
                            wl1.z("Unknown VP9 profile: ", i32, "CodecSpecificDataUtil");
                            break;
                        } else {
                            if (i33 != 10) {
                                if (i33 == 11) {
                                    i14 = -1;
                                    i13 = 2;
                                } else if (i33 == 20) {
                                    i14 = -1;
                                    i13 = 4;
                                } else if (i33 == 21) {
                                    i14 = -1;
                                    i13 = 8;
                                } else if (i33 == 30) {
                                    i14 = -1;
                                    i13 = 16;
                                } else if (i33 == 31) {
                                    i14 = -1;
                                    i13 = 32;
                                } else if (i33 == 40) {
                                    i14 = -1;
                                    i13 = 64;
                                } else if (i33 == 41) {
                                    i14 = -1;
                                    i13 = 128;
                                } else if (i33 == 50) {
                                    i13 = 256;
                                } else if (i33 != 51) {
                                    switch (i33) {
                                        case 60:
                                            i14 = -1;
                                            i13 = 2048;
                                            break;
                                        case 61:
                                            i14 = -1;
                                            i13 = 4096;
                                            break;
                                        case 62:
                                            i13 = 8192;
                                            break;
                                        default:
                                            i14 = -1;
                                            i13 = -1;
                                            break;
                                    }
                                } else {
                                    i14 = -1;
                                    i13 = 512;
                                }
                                if (i13 == i14) {
                                    break;
                                } else {
                                    wl1.z("Unknown VP9 level: ", i33, "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                i13 = 1;
                            }
                            i14 = -1;
                            if (i13 == i14) {
                            }
                        }
                    } catch (NumberFormatException unused6) {
                        fo0.z("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
            case DictionaryEntry.READING /* 11 */:
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                if (strArrSplit.length < 3) {
                    fo0.z("Ignoring malformed VVC codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i35 = Integer.parseInt(strArrSplit[1]);
                        if (i35 != 1) {
                            if (i35 != 65) {
                                r55.p0("CodecSpecificDataUtil", "Unknown VVC profile IDC: " + strArrSplit[1]);
                                break;
                            } else {
                                i15 = 4;
                            }
                        } else {
                            i15 = (v81Var == null || v81Var.c != 6) ? (v81Var == null || v81Var.e != 8) ? 2 : 1 : 4096;
                        }
                        String str6 = strArrSplit[2];
                        if (str6 != null) {
                            switch (str6) {
                                case "H64":
                                    num2 = 64;
                                    break;
                                case "H67":
                                    num2 = 256;
                                    break;
                                case "H83":
                                    num2 = 4096;
                                    break;
                                case "H86":
                                    num2 = 16384;
                                    break;
                                case "H96":
                                    num2 = 65536;
                                    break;
                                case "L16":
                                    num2 = 1;
                                    break;
                                case "L32":
                                    num2 = 2;
                                    break;
                                case "L35":
                                    num2 = 4;
                                    break;
                                case "L48":
                                    num2 = 8;
                                    break;
                                case "L51":
                                    num2 = 16;
                                    break;
                                case "L64":
                                    num2 = 32;
                                    break;
                                case "L67":
                                    num2 = 128;
                                    break;
                                case "L80":
                                    num2 = 512;
                                    break;
                                case "L83":
                                    num2 = 2048;
                                    break;
                                case "L86":
                                    num2 = 8192;
                                    break;
                                case "L96":
                                    num2 = 32768;
                                    break;
                                case "H112":
                                    num2 = 262144;
                                    break;
                                case "H128":
                                    num2 = 1048576;
                                    break;
                                case "H144":
                                    num2 = 4194304;
                                    break;
                                case "L112":
                                    num2 = 131072;
                                    break;
                                case "L128":
                                    num2 = 524288;
                                    break;
                                case "L144":
                                    num2 = 2097152;
                                    break;
                            }
                        } else {
                            num2 = null;
                        }
                        if (num2 != null) {
                            break;
                        } else {
                            fo0.z("Unknown VVC level string: ", str6, "CodecSpecificDataUtil");
                            break;
                        }
                    } catch (NumberFormatException unused7) {
                        fo0.z("Ignoring malformed VVC codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
        }
        return null;
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair c(String str, String[] strArr, v81 v81Var) {
        int i;
        Integer num;
        if (strArr.length < 4) {
            fo0.z("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = c.matcher(strArr[1]);
        if (!matcher.matches()) {
            fo0.z("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        String strGroup = matcher.group(1);
        char c2 = 6;
        if ("1".equals(strGroup)) {
            i = 1;
        } else if ("2".equals(strGroup)) {
            i = (v81Var == null || v81Var.c != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(strGroup)) {
                fo0.z("Unknown HEVC profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
            i = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2.hashCode()) {
                case 70821:
                    if (!str2.equals("H30")) {
                        c2 = 65535;
                        break;
                    } else {
                        c2 = 0;
                        break;
                    }
                case 70914:
                    if (str2.equals("H60")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 70917:
                    if (str2.equals("H63")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 71007:
                    if (str2.equals("H90")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 71010:
                    if (str2.equals("H93")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 74665:
                    if (str2.equals("L30")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 74758:
                    if (!str2.equals("L60")) {
                    }
                    break;
                case 74761:
                    if (str2.equals("L63")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 74851:
                    if (str2.equals("L90")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 74854:
                    if (str2.equals("L93")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 2193639:
                    if (str2.equals("H120")) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case 2193642:
                    if (str2.equals("H123")) {
                        c2 = 11;
                        break;
                    }
                    break;
                case 2193732:
                    if (str2.equals("H150")) {
                        c2 = '\f';
                        break;
                    }
                    break;
                case 2193735:
                    if (str2.equals("H153")) {
                        c2 = '\r';
                        break;
                    }
                    break;
                case 2193738:
                    if (str2.equals("H156")) {
                        c2 = 14;
                        break;
                    }
                    break;
                case 2193825:
                    if (str2.equals("H180")) {
                        c2 = 15;
                        break;
                    }
                    break;
                case 2193828:
                    if (str2.equals("H183")) {
                        c2 = 16;
                        break;
                    }
                    break;
                case 2193831:
                    if (str2.equals("H186")) {
                        c2 = 17;
                        break;
                    }
                    break;
                case 2312803:
                    if (str2.equals("L120")) {
                        c2 = 18;
                        break;
                    }
                    break;
                case 2312806:
                    if (str2.equals("L123")) {
                        c2 = 19;
                        break;
                    }
                    break;
                case 2312896:
                    if (str2.equals("L150")) {
                        c2 = 20;
                        break;
                    }
                    break;
                case 2312899:
                    if (str2.equals("L153")) {
                        c2 = 21;
                        break;
                    }
                    break;
                case 2312902:
                    if (str2.equals("L156")) {
                        c2 = 22;
                        break;
                    }
                    break;
                case 2312989:
                    if (str2.equals("L180")) {
                        c2 = 23;
                        break;
                    }
                    break;
                case 2312992:
                    if (str2.equals("L183")) {
                        c2 = 24;
                        break;
                    }
                    break;
                case 2312995:
                    if (str2.equals("L186")) {
                        c2 = 25;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    num = 2;
                    break;
                case 1:
                    num = 8;
                    break;
                case 2:
                    num = 32;
                    break;
                case 3:
                    num = 128;
                    break;
                case 4:
                    num = 512;
                    break;
                case 5:
                    num = 1;
                    break;
                case 6:
                    num = 4;
                    break;
                case 7:
                    num = 16;
                    break;
                case '\b':
                    num = 64;
                    break;
                case '\t':
                    num = 256;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    num = 2048;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    num = 8192;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    num = 32768;
                    break;
                case '\r':
                    num = 131072;
                    break;
                case 14:
                    num = 524288;
                    break;
                case 15:
                    num = 2097152;
                    break;
                case 16:
                    num = 8388608;
                    break;
                case 17:
                    num = 33554432;
                    break;
                case 18:
                    num = 1024;
                    break;
                case 19:
                    num = 4096;
                    break;
                case 20:
                    num = 16384;
                    break;
                case 21:
                    num = 65536;
                    break;
                case 22:
                    num = 262144;
                    break;
                case 23:
                    num = 1048576;
                    break;
                case 24:
                    num = 4194304;
                    break;
                case 25:
                    num = 16777216;
                    break;
            }
        } else {
            num = null;
        }
        if (num != null) {
            return new Pair(Integer.valueOf(i), num);
        }
        fo0.z("Unknown HEVC level string: ", str2, "CodecSpecificDataUtil");
        return null;
    }
}
