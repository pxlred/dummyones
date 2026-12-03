package defpackage;

import android.os.Build;
import android.util.Pair;
import androidx.camera.camera2.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.compat.quirk.CloseCameraDeviceOnCameraGraphCloseQuirk;
import androidx.camera.camera2.compat.quirk.ControlZoomRatioRangeAssertionErrorQuirk;
import androidx.camera.camera2.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopWithSessionProcessorQuirk;
import androidx.camera.camera2.compat.quirk.DngCreatorSizeMismatchQuirk;
import androidx.camera.camera2.compat.quirk.ExcludePhysicalCameraIdQuirk;
import androidx.camera.camera2.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.compat.quirk.PixelJpegRSupportedQuirk;
import androidx.camera.camera2.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.compat.quirk.UnsupportedFormatsQuirk;
import androidx.camera.camera2.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.internal.compat.quirk.BackportedFixQuirk;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.camera.core.internal.compat.quirk.SimultaneousRawJpegNotSupportedQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt0 implements vi1 {
    public final /* synthetic */ byte a;

    public /* synthetic */ xt0(byte b) {
        this.a = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b1  */
    @Override // defpackage.vi1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        switch (this.a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                kl8.h();
                throw null;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                kl8.h();
                throw null;
            case 2:
                kl8.h();
                return;
            case 3:
                e57 e57Var = (e57) obj;
                ArrayList arrayList = new ArrayList();
                String str = Build.BRAND;
                if (e57Var.a(ImageCaptureRotationOptionQuirk.class, ("HUAWEI".equalsIgnoreCase(str) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(str) && "STK-LX1".equalsIgnoreCase(Build.MODEL)))) {
                    arrayList.add(new ImageCaptureRotationOptionQuirk());
                }
                if (e57Var.a(SurfaceOrderQuirk.class, true)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                HashSet hashSet = CaptureFailedRetryQuirk.a;
                Locale locale = Locale.US;
                String upperCase = str.toUpperCase(locale);
                String str2 = Build.MODEL;
                if (e57Var.a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.a.contains(Pair.create(upperCase, str2.toUpperCase(locale))))) {
                    arrayList.add(new CaptureFailedRetryQuirk());
                }
                if (e57Var.a(LowMemoryQuirk.class, LowMemoryQuirk.a.contains(str2.toUpperCase(locale)))) {
                    arrayList.add(new LowMemoryQuirk());
                }
                HashSet hashSet2 = LargeJpegImageQuirk.a;
                if (e57Var.a(LargeJpegImageQuirk.class, "Samsung".equalsIgnoreCase(str) || ("Vivo".equalsIgnoreCase(str) && LargeJpegImageQuirk.a.contains(str2.toUpperCase(locale))))) {
                    arrayList.add(new LargeJpegImageQuirk());
                }
                HashSet hashSet3 = IncorrectJpegMetadataQuirk.a;
                if (e57Var.a(IncorrectJpegMetadataQuirk.class, "Samsung".equalsIgnoreCase(str) && IncorrectJpegMetadataQuirk.a.contains(Build.DEVICE.toUpperCase(locale)))) {
                    arrayList.add(new IncorrectJpegMetadataQuirk());
                }
                HashSet hashSet4 = ImageCaptureFailedForSpecificCombinationQuirk.a;
                if (e57Var.a(ImageCaptureFailedForSpecificCombinationQuirk.class, ("oneplus".equalsIgnoreCase(str) && "cph2583".equalsIgnoreCase(str2)) || ("google".equalsIgnoreCase(str) && ImageCaptureFailedForSpecificCombinationQuirk.a.contains(str2.toLowerCase())))) {
                    arrayList.add(new ImageCaptureFailedForSpecificCombinationQuirk());
                }
                PreviewGreenTintQuirk previewGreenTintQuirk = PreviewGreenTintQuirk.a;
                if (e57Var.a(PreviewGreenTintQuirk.class, "motorola".equalsIgnoreCase(str) && "moto e20".equalsIgnoreCase(str2))) {
                    arrayList.add(previewGreenTintQuirk);
                }
                if (e57Var.a(SimultaneousRawJpegNotSupportedQuirk.class, "op56dbl1".equalsIgnoreCase(Build.DEVICE) || "cph2525".equalsIgnoreCase(str2))) {
                    arrayList.add(new SimultaneousRawJpegNotSupportedQuirk());
                }
                u12.a = new h57(arrayList);
                o32.z("DeviceQuirks", "core DeviceQuirks = " + h57.d(u12.a));
                return;
            case 4:
                il8 il8Var = il8.X;
                e57 e57Var2 = (e57) obj;
                e57Var2.getClass();
                ArrayList arrayList2 = new ArrayList();
                int i = PixelJpegRSupportedQuirk.b;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 34) {
                    p80 p80Var = (p80) BackportedFixQuirk.a.getValue();
                    q54 q54Var = r54.a;
                    p80Var.getClass();
                    q54Var.getClass();
                    if (!((Boolean) q54Var.d.a()).booleanValue()) {
                        il8Var = il8.Y;
                    } else if (!q54Var.c.contains(Build.FINGERPRINT) && !((Set) ((sw8) p80Var.a.Y).getValue()).contains(5)) {
                        il8Var = il8.Z;
                    }
                    int iOrdinal = il8Var.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1 && iOrdinal != 2) {
                            if (iOrdinal != 3) {
                                k91.d();
                                return;
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (e57Var2.a(PixelJpegRSupportedQuirk.class, z)) {
                    arrayList2.add(new PixelJpegRSupportedQuirk());
                }
                if (!y76.J() && (30 > i2 || i2 >= 34 || (!d6.P("Oppo") && !d6.P("OnePlus") && !d6.P("Realme")))) {
                    String str3 = Build.MANUFACTURER;
                    str3.getClass();
                    if (!str3.equalsIgnoreCase("Vivo")) {
                        String str4 = Build.BRAND;
                        str4.getClass();
                        if (str4.equalsIgnoreCase("Vivo") || y76.M() || y76.I()) {
                            z2 = true;
                        } else {
                            if (str3.equalsIgnoreCase("Sony") || str4.equalsIgnoreCase("Sony")) {
                                List<String> listZ = r55.Z("XQ-DQ", "SO", "A301SO");
                                if (!listZ.isEmpty()) {
                                    for (String str5 : listZ) {
                                        String str6 = Build.DEVICE;
                                        str6.getClass();
                                        if (zp8.N(str6, str5, true)) {
                                            z2 = true;
                                        }
                                    }
                                }
                            }
                            z2 = false;
                        }
                    }
                }
                if (e57Var2.a(CloseCameraDeviceOnCameraGraphCloseQuirk.class, z2)) {
                    arrayList2.add(new CloseCameraDeviceOnCameraGraphCloseQuirk());
                }
                List list = CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.a;
                String str7 = Build.MODEL;
                str7.getClass();
                Locale locale2 = Locale.ROOT;
                String upperCase2 = str7.toUpperCase(locale2);
                upperCase2.getClass();
                if (e57Var2.a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, list.contains(upperCase2))) {
                    arrayList2.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
                }
                String str8 = Build.MANUFACTURER;
                str8.getClass();
                if (!str8.equalsIgnoreCase("Jio")) {
                    String str9 = Build.BRAND;
                    str9.getClass();
                    if (str9.equalsIgnoreCase("Jio")) {
                        if (zp8.N(str7, "LS1542QW", true)) {
                            z3 = true;
                        } else if (!str8.equalsIgnoreCase("Samsung")) {
                            String str10 = Build.BRAND;
                            str10.getClass();
                            if (str10.equalsIgnoreCase("Samsung")) {
                                if (!zp8.N(str7, "SM-A025", true) && !str7.equalsIgnoreCase("SM-S124DL")) {
                                    if (!str8.equalsIgnoreCase("Vivo")) {
                                        String str11 = Build.BRAND;
                                        str11.getClass();
                                        if (str11.equalsIgnoreCase("Vivo")) {
                                            if (str7.equalsIgnoreCase("VIVO 2039")) {
                                            }
                                        }
                                        z3 = false;
                                    }
                                }
                            }
                        }
                    }
                }
                if (e57Var2.a(ControlZoomRatioRangeAssertionErrorQuirk.class, z3)) {
                    arrayList2.add(new ControlZoomRatioRangeAssertionErrorQuirk());
                }
                boolean z14 = DisableAbortCapturesOnStopQuirk.a;
                if (!str8.equalsIgnoreCase("Tecno")) {
                    String str12 = Build.BRAND;
                    str12.getClass();
                    z4 = str12.equalsIgnoreCase("Tecno") || str8.equalsIgnoreCase("Tecno-mobile") || str12.equalsIgnoreCase("Tecno-mobile") || DisableAbortCapturesOnStopQuirk.a || DisableAbortCapturesOnStopQuirk.b;
                }
                if (e57Var2.a(DisableAbortCapturesOnStopQuirk.class, z4)) {
                    arrayList2.add(new DisableAbortCapturesOnStopQuirk());
                }
                if (!str8.equalsIgnoreCase("Samsung")) {
                    String str13 = Build.BRAND;
                    str13.getClass();
                    z5 = str13.equalsIgnoreCase("Samsung") || str8.equalsIgnoreCase("Xiaomi") || str13.equalsIgnoreCase("Xiaomi");
                }
                if (e57Var2.a(DisableAbortCapturesOnStopWithSessionProcessorQuirk.class, z5)) {
                    arrayList2.add(new DisableAbortCapturesOnStopWithSessionProcessorQuirk());
                }
                String str14 = Build.DEVICE;
                if (e57Var2.a(DngCreatorSizeMismatchQuirk.class, "olivelite".equalsIgnoreCase(str14) || "olive".equalsIgnoreCase(str14))) {
                    arrayList2.add(new DngCreatorSizeMismatchQuirk());
                }
                Set set = FlashAvailabilityBufferUnderflowQuirk.a;
                Locale locale3 = Locale.US;
                String strR = fo0.r(locale3, str8, locale3);
                String lowerCase = str7.toLowerCase(locale3);
                lowerCase.getClass();
                if (e57Var2.a(FlashAvailabilityBufferUnderflowQuirk.class, set.contains(new mr2(strR, lowerCase)))) {
                    arrayList2.add(new FlashAvailabilityBufferUnderflowQuirk());
                }
                if (ImageCapturePixelHDRPlusQuirk.a.contains(str7)) {
                    if (!str8.equalsIgnoreCase("Google")) {
                        String str15 = Build.BRAND;
                        str15.getClass();
                        if (str15.equalsIgnoreCase("Google")) {
                        }
                    }
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (e57Var2.a(ImageCapturePixelHDRPlusQuirk.class, z6)) {
                    arrayList2.add(new ImageCapturePixelHDRPlusQuirk());
                }
                List list2 = InvalidVideoProfilesQuirk.a;
                if (!str8.equalsIgnoreCase("Samsung")) {
                    String str16 = Build.BRAND;
                    str16.getClass();
                    if (str16.equalsIgnoreCase("Samsung")) {
                        String str17 = Build.ID;
                        str17.getClass();
                        if (!zp8.N(str17, "TP1A", true)) {
                            List list3 = InvalidVideoProfilesQuirk.a;
                            String lowerCase2 = str7.toLowerCase(locale2);
                            lowerCase2.getClass();
                            if (list3.contains(lowerCase2)) {
                                String str18 = Build.ID;
                                str18.getClass();
                                if (!zp8.N(str18, "TP1A", true)) {
                                    str18.getClass();
                                    if (!zp8.N(str18, "TD1A", true)) {
                                        if (!str8.equalsIgnoreCase("Redmi")) {
                                            String str19 = Build.BRAND;
                                            str19.getClass();
                                            boolean z15 = str19.equalsIgnoreCase("Redmi");
                                            if (!str8.equalsIgnoreCase("Xiaomi")) {
                                                String str20 = Build.BRAND;
                                                str20.getClass();
                                                boolean z16 = str20.equalsIgnoreCase("Xiaomi");
                                                if (z15 | z16) {
                                                    String str21 = Build.ID;
                                                    str21.getClass();
                                                    if (!zp8.N(str21, "TKQ1", true)) {
                                                        str21.getClass();
                                                        if (!zp8.N(str21, "TP1A", true)) {
                                                            List list4 = InvalidVideoProfilesQuirk.c;
                                                            String lowerCase3 = str7.toLowerCase(locale2);
                                                            lowerCase3.getClass();
                                                            if (!list4.contains(lowerCase3) || Build.VERSION.SDK_INT != 33) {
                                                                List list5 = InvalidVideoProfilesQuirk.b;
                                                                String lowerCase4 = str7.toLowerCase(locale2);
                                                                lowerCase4.getClass();
                                                                z7 = list5.contains(lowerCase4) && Build.VERSION.SDK_INT == 33;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (e57Var2.a(InvalidVideoProfilesQuirk.class, z7)) {
                    arrayList2.add(new InvalidVideoProfilesQuirk());
                }
                Map map = ExcludePhysicalCameraIdQuirk.b;
                if (e57Var2.a(ExcludePhysicalCameraIdQuirk.class, !y32.Q().isEmpty())) {
                    arrayList2.add(new ExcludePhysicalCameraIdQuirk());
                }
                if (e57Var2.a(ExcludedSupportedSizesQuirk.class, o42.V() || o42.W() || o42.T() || o42.a0() || o42.Z() || o42.X() || o42.Y() || o42.U() || o42.b0())) {
                    arrayList2.add(new ExcludedSupportedSizesQuirk());
                }
                LinkedHashMap linkedHashMap = ExtraCroppingQuirk.a;
                if (e57Var2.a(ExtraCroppingQuirk.class, w02.n0())) {
                    arrayList2.add(new ExtraCroppingQuirk());
                }
                if (!str8.equalsIgnoreCase("Motorola")) {
                    String str22 = Build.BRAND;
                    str22.getClass();
                    if (str22.equalsIgnoreCase("Motorola")) {
                        z8 = "moto e5 play".equalsIgnoreCase(str7);
                    }
                }
                if (e57Var2.a(ExtraSupportedOutputSizeQuirk.class, z8)) {
                    arrayList2.add(new ExtraSupportedOutputSizeQuirk());
                }
                ns8 ns8Var = ExtraSupportedSurfaceCombinationsQuirk.a;
                if (e57Var2.a(ExtraSupportedSurfaceCombinationsQuirk.class, "heroqltevzw".equalsIgnoreCase(str14) || "heroqltetmo".equalsIgnoreCase(str14) || kz7.D0() || kz7.E0())) {
                    arrayList2.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                int i3 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                if (!str8.equalsIgnoreCase("Google")) {
                    String str23 = Build.BRAND;
                    str23.getClass();
                    str23.equalsIgnoreCase("Google");
                }
                if (e57Var2.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList2.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                List list6 = PreviewPixelHDRnetQuirk.a;
                if (!str8.equalsIgnoreCase("Google")) {
                    String str24 = Build.BRAND;
                    str24.getClass();
                    if (str24.equalsIgnoreCase("Google")) {
                        List list7 = PreviewPixelHDRnetQuirk.a;
                        str14.getClass();
                        Locale locale4 = Locale.getDefault();
                        locale4.getClass();
                        String lowerCase5 = str14.toLowerCase(locale4);
                        lowerCase5.getClass();
                        z9 = list7.contains(lowerCase5);
                    }
                }
                if (e57Var2.a(PreviewPixelHDRnetQuirk.class, z9)) {
                    arrayList2.add(new PreviewPixelHDRnetQuirk());
                }
                if (!str8.equalsIgnoreCase("Huawei")) {
                    String str25 = Build.BRAND;
                    str25.getClass();
                    if (str25.equalsIgnoreCase("Huawei")) {
                        z10 = "mha-l29".equalsIgnoreCase(str7);
                    }
                }
                if (e57Var2.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z10)) {
                    arrayList2.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                if (!str8.equalsIgnoreCase("Samsung")) {
                    String str26 = Build.BRAND;
                    str26.getClass();
                    if (str26.equalsIgnoreCase("Samsung")) {
                        String upperCase3 = str7.toUpperCase(locale2);
                        upperCase3.getClass();
                        z11 = zp8.N(upperCase3, "SM-A716", false);
                    }
                }
                if (e57Var2.a(StillCaptureFlashStopRepeatingQuirk.class, z11)) {
                    arrayList2.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                List list8 = TorchIsClosedAfterImageCapturingQuirk.a;
                String lowerCase6 = str7.toLowerCase(locale2);
                lowerCase6.getClass();
                if (e57Var2.a(TorchIsClosedAfterImageCapturingQuirk.class, list8.contains(lowerCase6))) {
                    arrayList2.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                List list9 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                if (!str8.equalsIgnoreCase("Samsung")) {
                    String str27 = Build.BRAND;
                    str27.getClass();
                    if (str27.equalsIgnoreCase("Samsung")) {
                        List list10 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        String str28 = Build.HARDWARE;
                        str28.getClass();
                        Locale locale5 = Locale.getDefault();
                        locale5.getClass();
                        String lowerCase7 = str28.toLowerCase(locale5);
                        lowerCase7.getClass();
                        z12 = list10.contains(lowerCase7);
                    }
                }
                if (e57Var2.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z12)) {
                    arrayList2.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                }
                if (e57Var2.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList2.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                if (e57Var2.a(UnsupportedFormatsQuirk.class, "OPPO".equalsIgnoreCase(str8) && ("CPH1931".equalsIgnoreCase(str7) || "OP4B79L1".equalsIgnoreCase(str14)))) {
                    arrayList2.add(new UnsupportedFormatsQuirk());
                }
                List list11 = ZslDisablerQuirk.a;
                if (!str8.equalsIgnoreCase("Samsung")) {
                    String str29 = Build.BRAND;
                    str29.getClass();
                    if (str29.equalsIgnoreCase("Samsung")) {
                        if (nl8.t(ZslDisablerQuirk.a)) {
                            z13 = true;
                        } else if ((!d6.P("Xiaomi") && !d6.P("Redmi") && !d6.P("Poco")) || !nl8.t(ZslDisablerQuirk.b)) {
                            if (!str8.equalsIgnoreCase("Motorola")) {
                                String str30 = Build.BRAND;
                                str30.getClass();
                                if (str30.equalsIgnoreCase("Motorola")) {
                                    if (!nl8.t(ZslDisablerQuirk.c)) {
                                        if (!nl8.t(ZslDisablerQuirk.d)) {
                                            z13 = false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (e57Var2.a(ZslDisablerQuirk.class, z13)) {
                    arrayList2.add(new ZslDisablerQuirk());
                }
                Map map2 = SmallDisplaySizeQuirk.a;
                String upperCase4 = str7.toUpperCase(locale2);
                upperCase4.getClass();
                if (e57Var2.a(SmallDisplaySizeQuirk.class, map2.containsKey(upperCase4))) {
                    arrayList2.add(new SmallDisplaySizeQuirk());
                }
                if (e57Var2.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList2.add(PreviewUnderExposureQuirk.a);
                }
                w12.a = new h57(arrayList2);
                o32.z("DeviceQuirks", "camera2 DeviceQuirks = " + h57.d(w12.a()));
                return;
            default:
                return;
        }
    }

    public /* synthetic */ xt0(eq eqVar, byte b) {
        this.a = b;
    }
}
