package defpackage;

import android.graphics.ColorSpace;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.media.MediaCodec;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.SurfaceHolder;
import androidx.camera.camera2.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.compat.quirk.CloseCameraDeviceOnCameraGraphCloseQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopWithSessionProcessorQuirk;
import androidx.camera.camera2.compat.quirk.QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class no0 {
    public final xm0 a;
    public final gb1 b;
    public final ln0 c;
    public final lq0 d;
    public final i6a e;
    public final zz8 f;
    public final lp0 g;
    public final es0 h;
    public final yq3 i;
    public final n85 j;
    public final DynamicRangeProfiles k;

    public no0(xm0 xm0Var, gb1 gb1Var, ln0 ln0Var, lq0 lq0Var, i6a i6aVar, zz8 zz8Var, lp0 lp0Var, es0 es0Var, yq3 yq3Var) {
        or1 or1VarA;
        xm0Var.getClass();
        gb1Var.getClass();
        ln0Var.getClass();
        lq0Var.getClass();
        i6aVar.getClass();
        this.a = xm0Var;
        this.b = gb1Var;
        this.c = ln0Var;
        this.d = lq0Var;
        this.e = i6aVar;
        this.f = zz8Var;
        this.g = lp0Var;
        this.h = es0Var;
        this.i = yq3Var;
        this.j = new n85((byte) 23);
        int i = Build.VERSION.SDK_INT;
        DynamicRangeProfiles dynamicRangeProfilesA = null;
        if (i >= 33 && lp0Var != null && (or1VarA = y32.A(lp0Var)) != null) {
            if (i < 33) {
                w57.d(u06.l("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher. is not supported on API ", i, " (requires API 33)"));
                throw null;
            }
            dynamicRangeProfilesA = ((vb2) or1VarA.Y).a();
        }
        this.k = dynamicRangeProfilesA;
    }

    public static hm0 b(ly7 ly7Var) {
        return new hm0(ly7Var.g.b, (byte) 22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0610  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y53 a(int i, ly7 ly7Var, boolean z, q63 q63Var, Map map) {
        boolean z2;
        LinkedHashMap linkedHashMap;
        js5 js5Var;
        String str;
        ArrayList arrayList;
        int i2;
        Integer num;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        LinkedHashMap linkedHashMap4;
        ArrayList arrayList2;
        hr0 hr0Var;
        hr0 hr0Var2;
        y53 y53Var;
        es0 es0Var;
        int i3;
        String str2;
        String str3;
        Integer num2;
        ArrayList arrayList3;
        LinkedHashMap linkedHashMap5;
        String str4;
        r36 r36Var;
        r36 r36Var2;
        String str5;
        s36 s36Var;
        s36 s36Var2;
        js5 js5Var2;
        Size size;
        ArrayList arrayList4;
        u36 u36Var;
        ge2 ge2Var;
        q36 q36Var;
        Set set;
        Long l;
        u36 u36Var2;
        Long l2;
        js5 js5Var3;
        Integer num3;
        Object objD;
        ge2 ge2Var2 = ge2.X;
        js5 js5Var4 = js5.q0;
        Integer num4 = 0;
        map.getClass();
        boolean z3 = i == 2;
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        ArrayList arrayList5 = new ArrayList();
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        String str6 = "CXCP";
        if (ly7Var != null) {
            ut0 ut0Var = ly7Var.g;
            yq3 yq3Var = this.i;
            if (yq3Var != null) {
                py pyVar = ((jp0) yq3Var.Y).a;
                List list = ly7Var.c;
                list.getClass();
                pyVar.a = i81.s1(list);
                py pyVar2 = (py) ((xd5) yq3Var.Z).Z;
                List list2 = ly7Var.d;
                list2.getClass();
                pyVar2.a = i81.s1(list2);
            }
            int iL = b(ly7Var).L(ut0Var.c);
            if (iL == -1) {
                iL = 1;
            }
            linkedHashMap7.putAll(this.f.a(new tf7(iL)));
            linkedHashMap7.putAll(st3.M(ut0Var.b));
            k26 k26Var = ut0Var.b;
            LinkedHashMap linkedHashMap9 = new LinkedHashMap();
            for (i30 i30Var : k26Var.c()) {
                int i4 = iL;
                boolean z4 = z3;
                js5 js5Var5 = js5Var4;
                if (zp8.N(i30Var.a, "camera2.sessionParameter.option.", false)) {
                    Object obj = i30Var.c;
                    CaptureRequest.Key key = obj instanceof CaptureRequest.Key ? (CaptureRequest.Key) obj : null;
                    if (key != null && (objD = k26Var.d(i30Var)) != null) {
                        linkedHashMap9.put(key, objD);
                    }
                }
                iL = i4;
                z3 = z4;
                js5Var4 = js5Var5;
            }
            int i5 = iL;
            z2 = z3;
            js5Var = js5Var4;
            linkedHashMap7.putAll(linkedHashMap9);
            if (i == 2) {
                ki5 ki5Var = up0.a;
                throw null;
            }
            String str7 = (String) ((wg1) b(ly7Var).Y).a(hm0.s0, null);
            ArrayList arrayList6 = ly7Var.a;
            int size2 = arrayList6.size();
            hr0 hr0Var3 = null;
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList6.get(i6);
                int i7 = i6 + 1;
                x30 x30Var = (x30) obj2;
                oz1 oz1Var = x30Var.a;
                oz1Var.getClass();
                String str8 = str7;
                String str9 = str7 == null ? x30Var.c : str8;
                sb2 sb2Var = x30Var.f;
                sb2Var.getClass();
                ArrayList arrayList7 = arrayList6;
                int i8 = x30Var.d;
                int i9 = size2;
                ss8 ss8Var = (ss8) map.get(oz1Var);
                Long l3 = ss8Var != null ? ss8Var.e : null;
                Integer num5 = ss8Var != null ? ss8Var.f : null;
                Integer num6 = ss8Var != null ? ss8Var.d : null;
                int iIntValue = (ss8Var == null || (num3 = ss8Var.c) == null) ? x30Var.e : num3.intValue();
                if (l3 != null) {
                    String str10 = str6;
                    r36Var2 = new r36(l3.longValue());
                    arrayList3 = arrayList5;
                    linkedHashMap5 = linkedHashMap7;
                    str4 = str10;
                } else {
                    String str11 = str6;
                    if (Build.VERSION.SDK_INT >= 33) {
                        arrayList3 = arrayList5;
                        linkedHashMap5 = linkedHashMap7;
                        r36 r36Var3 = new r36(1L);
                        DynamicRangeProfiles dynamicRangeProfiles = this.k;
                        if (dynamicRangeProfiles != null) {
                            Long lA = tb2.a(sb2Var, dynamicRangeProfiles);
                            if (lA != null) {
                                str4 = str11;
                                r36Var = new r36(lA.longValue());
                            } else {
                                str4 = str11;
                                if (o32.P(6, str4)) {
                                    r36Var = r36Var3;
                                    Log.e(str4, "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n " + sb2Var);
                                }
                            }
                        } else {
                            str4 = str11;
                        }
                        r36Var = r36Var3;
                    } else {
                        arrayList3 = arrayList5;
                        linkedHashMap5 = linkedHashMap7;
                        str4 = str11;
                        r36Var = null;
                    }
                    r36Var2 = r36Var;
                }
                Size size3 = oz1Var.h;
                size3.getClass();
                int i10 = oz1Var.i;
                if (str9 == null) {
                    str5 = null;
                } else {
                    vo0.a(str9);
                    str5 = str9;
                }
                if (num5 != null) {
                    s36Var2 = new s36(num5.intValue());
                } else {
                    if (i8 == 0) {
                        s36Var = new s36(1);
                    } else if (i8 != 1) {
                        s36Var2 = null;
                    } else {
                        s36Var = new s36(2);
                    }
                    s36Var2 = s36Var;
                }
                w36 w36Var = num6 != null ? new w36(num6.intValue()) : null;
                if (z) {
                    Class cls = x30Var.a.j;
                    if (tt3.o0(cls, MediaCodec.class)) {
                        js5Var3 = js5.u0;
                    } else if (tt3.o0(cls, SurfaceHolder.class)) {
                        js5Var3 = js5.r0;
                    } else {
                        if (tt3.o0(cls, SurfaceTexture.class)) {
                            js5Var3 = js5.s0;
                        }
                        js5Var2 = js5Var;
                    }
                    js5Var2 = js5Var3;
                } else {
                    js5Var2 = js5Var;
                }
                if (z2) {
                    size = size3;
                    arrayList4 = arrayList3;
                    u36Var = null;
                } else {
                    lp0 lp0Var = this.g;
                    if (ss8Var == null || (l2 = ss8Var.a) == null) {
                        size = size3;
                        arrayList4 = arrayList3;
                        u36Var2 = null;
                    } else {
                        arrayList4 = arrayList3;
                        size = size3;
                        u36Var2 = new u36(l2.longValue());
                    }
                    if (Build.VERSION.SDK_INT < 33 || u36Var2 == null || lp0Var == null) {
                        if (o32.P(5, str4)) {
                            Log.w(str4, "Expected stream use case for " + oz1Var + ", " + u36Var2 + " cannot be set!");
                        }
                        u36Var2 = null;
                        u36Var = u36Var2;
                    } else {
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                        key2.getClass();
                        long[] jArr = (long[]) ((uk0) lp0Var).h(key2);
                        if (jArr == null || !rt.u0(jArr, u36Var2.a)) {
                        }
                        u36Var = u36Var2;
                    }
                }
                v36 v36Var = z2 ? null : (ss8Var == null || (l = ss8Var.b) == null) ? null : new v36(l.longValue());
                if (ss8Var == null || (set = ss8Var.g) == null) {
                    ge2Var = ge2Var2;
                } else {
                    Set set2 = set;
                    ArrayList arrayList8 = new ArrayList(j81.r0(set2, 10));
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        arrayList8.add(new t36(((Number) it.next()).intValue()));
                    }
                    ge2Var = arrayList8;
                }
                q36 q36VarT = n72.t(size, i10, str5, js5Var2, s36Var2, w36Var, r36Var2, u36Var, v36Var, ge2Var);
                List list3 = x30Var.b;
                list3.getClass();
                ArrayList arrayListA1 = i81.a1(oz1Var, list3);
                int size4 = arrayListA1.size();
                int i11 = 0;
                while (i11 < size4) {
                    Object obj3 = arrayListA1.get(i11);
                    i11++;
                    oz1 oz1Var2 = (oz1) obj3;
                    hr0 hr0Var4 = new hr0(r55.Y(q36VarT));
                    linkedHashMap8.put(hr0Var4, oz1Var2);
                    if (iIntValue != -1) {
                        List list4 = (List) linkedHashMap6.get(Integer.valueOf(iIntValue));
                        if (list4 == null) {
                            q36Var = q36VarT;
                            linkedHashMap6.put(Integer.valueOf(iIntValue), r55.b0(hr0Var4));
                        } else {
                            q36Var = q36VarT;
                            list4.add(hr0Var4);
                        }
                    } else {
                        q36Var = q36VarT;
                    }
                    if (tt3.o0(oz1Var2, oz1Var)) {
                        i6a i6aVar = this.e;
                        oz1Var2.getClass();
                        if (i6aVar.e(oz1Var2, ly7Var)) {
                            hr0Var3 = hr0Var4;
                        }
                    }
                    q36VarT = q36Var;
                }
                str6 = str4;
                str7 = str8;
                arrayList5 = arrayList4;
                arrayList6 = arrayList7;
                size2 = i9;
                linkedHashMap7 = linkedHashMap5;
                i6 = i7;
            }
            ArrayList arrayList9 = arrayList5;
            linkedHashMap = linkedHashMap7;
            str = str6;
            if (ly7Var.i == null || hr0Var3 == null) {
                arrayList = arrayList9;
            } else {
                arrayList = arrayList9;
                arrayList.add(new er3(hr0Var3, ((q36) i81.i1(hr0Var3.a)).b));
            }
            i2 = i5;
        } else {
            z2 = z3;
            linkedHashMap = linkedHashMap7;
            js5Var = js5Var4;
            str = "CXCP";
            arrayList = arrayList5;
            i2 = 1;
        }
        lq0 lq0Var = this.d;
        if (lq0Var.a().a(CaptureSessionStuckQuirk.class) && o32.P(3, str)) {
            Log.d(str, "CameraPipe should be enabling CaptureSessionStuckQuirk by default");
        }
        String str12 = Build.MODEL;
        str12.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str12.toLowerCase(locale);
        lowerCase.getClass();
        lo0 lo0Var = new lo0((!z2 || w12.a().b(DisableAbortCapturesOnStopWithSessionProcessorQuirk.class) == null) && w12.a().b(DisableAbortCapturesOnStopQuirk.class) == null && Build.VERSION.SDK_INT >= 30, new bz(lq0Var.a().a(QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk.class) ? 1 : 0, mo0.X), zp8.N(lowerCase, "cph", false) ? 1 : 0, ((CloseCameraDeviceOnCameraGraphCloseQuirk) this.j.Y) != null ? (y76.M() || (y76.I() && !y76.J())) ? z2 : true : false, 9);
        if (ly7Var != null) {
            ut0 ut0Var2 = ly7Var.g;
            Integer num7 = (Integer) ut0Var2.b.a(im9.c0, num4);
            Objects.requireNonNull(num7);
            int iIntValue2 = num7.intValue();
            Integer num8 = (Integer) ut0Var2.b.a(im9.d0, num4);
            Objects.requireNonNull(num8);
            int iIntValue3 = num8.intValue();
            if (iIntValue2 != 1 && iIntValue3 != 1) {
                num4 = iIntValue2 == 2 ? 2 : iIntValue3 == 2 ? 1 : null;
            }
            num = num4;
        } else {
            num = null;
        }
        Range rangeA = ly7Var != null ? ly7Var.g.a() : null;
        if (tt3.o0(rangeA, z30.h)) {
            rangeA = null;
        }
        a65 a65Var = new a65();
        if (z2) {
            a65Var.put(up0.c, Boolean.TRUE);
        }
        if (num != null) {
            a65Var.put(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(num.intValue()));
        }
        a65Var.put(up0.b, "android.hardware.camera2.CaptureRequest.setTag.CX");
        if (rangeA != null) {
            a65Var.put(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeA);
        }
        a65 a65VarB = a65Var.b();
        if (rangeA != null) {
            linkedHashMap2 = linkedHashMap;
            linkedHashMap2.put(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeA);
        } else {
            linkedHashMap2 = linkedHashMap;
        }
        if (num != null) {
            linkedHashMap2.put(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, num);
        }
        if (ly7Var != null) {
            hr0Var = null;
            y53Var = 0;
            String str13 = (String) ((wg1) b(ly7Var).Y).a(hm0.s0, null);
            x30 x30Var2 = ly7Var.b;
            if (x30Var2 != null) {
                oz1 oz1Var3 = x30Var2.a;
                oz1Var3.getClass();
                if (str13 == null) {
                    str13 = x30Var2.c;
                }
                int i12 = x30Var2.d;
                Size size5 = oz1Var3.h;
                size5.getClass();
                int i13 = oz1Var3.i;
                if (str13 == null) {
                    str13 = null;
                } else {
                    vo0.a(str13);
                }
                String str14 = str13;
                linkedHashMap4 = linkedHashMap8;
                linkedHashMap3 = linkedHashMap2;
                arrayList2 = arrayList;
                hr0Var2 = new hr0(r55.Y(n72.t(size5, i13, str14, js5Var, i12 != 0 ? i12 != 1 ? null : new s36(2) : new s36(1), null, null, null, null, ge2Var2)));
                linkedHashMap4.put(hr0Var2, oz1Var3);
                es0Var = this.h;
                if (es0Var != null) {
                    i30 i30Var2 = yk0.a;
                    if (es0Var.X.a(yk0.a, y53Var) != null) {
                        df5.b();
                        return y53Var;
                    }
                }
                i3 = Build.VERSION.SDK_INT;
                if (i3 < 34) {
                    str2 = y53Var;
                } else {
                    Integer num9 = (ly7Var == null || (num2 = (Integer) ((wg1) b(ly7Var).Y).a(hm0.x0, y53Var)) == null) ? ly7Var != null ? (Integer) ly7Var.g.b.a(hm0.x0, y53Var) : y53Var : num2;
                    if (num9 != null && num9.intValue() >= 0 && num9.intValue() < ColorSpace.Named.values().length) {
                        ColorSpace.Named named = ColorSpace.Named.values()[num9.intValue()];
                        named.getClass();
                        int[] iArr = in0.a;
                        switch (iArr[named.ordinal()]) {
                            case 1:
                                str3 = "SRGB";
                                break;
                            case 2:
                                str3 = "LINEAR_SRGB";
                                break;
                            case 3:
                                str3 = "EXTENDED_SRGB";
                                break;
                            case 4:
                                str3 = "LINEAR_EXTENDED_SRGB";
                                break;
                            case 5:
                                str3 = "BT709";
                                break;
                            case 6:
                                str3 = "BT2020";
                                break;
                            case 7:
                                str3 = "DCI_P3";
                                break;
                            case 8:
                                str3 = "DISPLAY_P3";
                                break;
                            case 9:
                                str3 = "NTSC_1953";
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                str3 = "SMPTE_C";
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                str3 = "ADOBE_RGB";
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                str3 = "PRO_PHOTO_RGB";
                                break;
                            case 13:
                                str3 = "ACES";
                                break;
                            case 14:
                                str3 = "ACESCG";
                                break;
                            case 15:
                                str3 = "CIE_XYZ";
                                break;
                            case 16:
                                str3 = "CIE_LAB";
                                break;
                            default:
                                if (i3 >= 34) {
                                    int i14 = iArr[named.ordinal()];
                                    if (i14 != 17) {
                                        if (i14 != 18) {
                                            str3 = y53Var;
                                            break;
                                        } else {
                                            str3 = "BT2020_PQ";
                                            break;
                                        }
                                    } else {
                                        str3 = "BT2020_HLG";
                                        break;
                                    }
                                }
                        }
                        str2 = str3;
                    }
                }
                return new y53(new jo0(this.c.Y, i81.s1(linkedHashMap4.keySet()), i81.s1(linkedHashMap6.values()), !arrayList2.isEmpty() ? y53Var : arrayList2, hr0Var2, i2, linkedHashMap3, i, a65VarB, r55.Z(this.a, this.b), r55.a0(q63Var), lo0Var, str2), q65.n0(linkedHashMap4));
            }
            linkedHashMap3 = linkedHashMap2;
            linkedHashMap4 = linkedHashMap8;
            arrayList2 = arrayList;
        } else {
            linkedHashMap3 = linkedHashMap2;
            linkedHashMap4 = linkedHashMap8;
            arrayList2 = arrayList;
            hr0Var = null;
        }
        hr0Var2 = hr0Var;
        y53Var = hr0Var;
        es0Var = this.h;
        if (es0Var != null) {
        }
        i3 = Build.VERSION.SDK_INT;
        if (i3 < 34) {
        }
        return new y53(new jo0(this.c.Y, i81.s1(linkedHashMap4.keySet()), i81.s1(linkedHashMap6.values()), !arrayList2.isEmpty() ? y53Var : arrayList2, hr0Var2, i2, linkedHashMap3, i, a65VarB, r55.Z(this.a, this.b), r55.a0(q63Var), lo0Var, str2), q65.n0(linkedHashMap4));
    }

    public final String toString() {
        return u06.n("CameraGraphConfigProvider<", vo0.b(this.c.Y), ">");
    }
}
