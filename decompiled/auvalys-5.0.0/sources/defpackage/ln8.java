package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.DngCreatorSizeMismatchQuirk;
import androidx.camera.camera2.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedOutputSizeQuirk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ln8 {
    public final lp0 a;
    public final aj0 b;
    public final String c;
    public final LinkedHashMap d;
    public final sw8 e;
    public final tc7 f;

    public ln8(StreamConfigurationMap streamConfigurationMap, lp0 lp0Var) {
        this.a = lp0Var;
        aj0 aj0Var = new aj0();
        aj0Var.X = lp0Var;
        aj0Var.Y = (ExcludedSupportedSizesQuirk) w12.a().b(ExcludedSupportedSizesQuirk.class);
        aj0Var.Z = (ExtraSupportedOutputSizeQuirk) w12.a().b(ExtraSupportedOutputSizeQuirk.class);
        aj0Var.h0 = new xd5(lp0Var);
        this.b = aj0Var;
        this.c = "StreamConfigurationMapCompat";
        this.d = new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        this.e = new sw8(new qg8((Object) this, (byte) 2));
        this.f = Build.VERSION.SDK_INT >= 34 ? new mn8(streamConfigurationMap, (byte) 11) : new tc7(streamConfigurationMap, (byte) 11);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Size[] a(int i) {
        boolean z;
        String str = this.c;
        Size[] sizeArrW = null;
        if (!((Set) this.e.getValue()).contains(Integer.valueOf(i))) {
            Integer numValueOf = Integer.valueOf(i);
            LinkedHashMap linkedHashMap = this.d;
            if (!linkedHashMap.containsKey(numValueOf)) {
                try {
                    sizeArrW = this.f.w(i);
                } catch (Throwable th) {
                    o32.f0(str, "Failed to get output sizes for " + i, th);
                }
                if (sizeArrW == null || sizeArrW.length == 0) {
                    o32.e0(str, "Retrieved output sizes array is null or empty for format " + i);
                    return sizeArrW;
                }
                aj0 aj0Var = this.b;
                aj0Var.getClass();
                sizeArrW.getClass();
                ArrayList arrayList = new ArrayList(new ct(sizeArrW, false));
                if (((ExtraSupportedOutputSizeQuirk) aj0Var.Z) != null) {
                    if (i == 34) {
                        String str2 = Build.MANUFACTURER;
                        str2.getClass();
                        if (!str2.equalsIgnoreCase("Motorola")) {
                            String str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Motorola")) {
                                Size[] sizeArr = "moto e5 play".equalsIgnoreCase(Build.MODEL) ? new Size[]{new Size(1440, 1080), new Size(960, 720)} : new Size[0];
                                if (sizeArr.length != 0) {
                                    n81.w0(sizeArr, arrayList);
                                }
                            }
                        }
                    }
                }
                lp0 lp0Var = (lp0) aj0Var.X;
                if (lp0Var != null && ((ExcludedSupportedSizesQuirk) aj0Var.Y) != null) {
                    String str4 = ((uk0) lp0Var).X;
                    str4.getClass();
                    boolean zV = o42.V();
                    Collection<?> collectionZ = ge2.X;
                    if (zV) {
                        if (str4.equals("0") && i == 256) {
                            collectionZ = r55.Z(new Size(4160, 3120), new Size(4000, 3000));
                        }
                    } else if (o42.W()) {
                        if (str4.equals("0") && i == 256) {
                            collectionZ = r55.Z(new Size(4160, 3120), new Size(4000, 3000));
                        }
                    } else if (o42.T()) {
                        if (str4.equals("0") && (i == 34 || i == 35)) {
                            collectionZ = r55.Z(new Size(720, 720), new Size(400, 400));
                        }
                    } else if (o42.a0()) {
                        if (str4.equals("0")) {
                            if (i == 34) {
                                collectionZ = r55.Z(new Size(4128, 3096), new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                            } else if (i == 35) {
                                collectionZ = r55.Z(new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                            }
                        } else if (str4.equals("1") && (i == 34 || i == 35)) {
                            collectionZ = r55.Z(new Size(3264, 2448), new Size(3264, 1836), new Size(2448, 2448), new Size(1920, 1920), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                        }
                    } else if (o42.Z()) {
                        if (str4.equals("0")) {
                            if (i == 34) {
                                collectionZ = r55.Z(new Size(4128, 3096), new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                            } else if (i == 35) {
                                collectionZ = r55.Z(new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                            }
                        } else if (str4.equals("1") && (i == 34 || i == 35)) {
                            collectionZ = r55.Z(new Size(2576, 1932), new Size(2560, 1440), new Size(1920, 1920), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                        }
                    } else if (o42.X()) {
                        if (str4.equals("0") && i == 256) {
                            collectionZ = r55.Y(new Size(9280, 6944));
                        }
                    } else if (o42.Y()) {
                        if (i == 35) {
                            collectionZ = r55.Z(new Size(3840, 2160), new Size(3264, 2448), new Size(3200, 2400), new Size(2688, 1512), new Size(2592, 1944), new Size(2592, 1940), new Size(1920, 1440));
                        }
                    } else if (o42.U()) {
                        if (i == 35) {
                            collectionZ = r55.Z(new Size(4032, 3024), new Size(4000, 3000), new Size(3264, 2448), new Size(3200, 2400), new Size(3024, 3024), new Size(2976, 2976), new Size(2448, 2448));
                        }
                    } else if (!o42.b0()) {
                        o32.e0("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
                    } else if (str4.equals("1") && i == 35) {
                        collectionZ = r55.Z(new Size(1280, 720), new Size(1920, 1080), new Size(2304, 1296), new Size(640, 360), new Size(177, 144), new Size(2336, 1080), new Size(2400, 1080), new Size(1920, 824), new Size(1088, 1088), new Size(1728, 1728), new Size(2736, 2736), new Size(1824, 712));
                    }
                    Collection<?> collection = collectionZ;
                    if (!collection.isEmpty()) {
                        arrayList.removeAll(collection);
                    }
                }
                xd5 xd5Var = (xd5) aj0Var.h0;
                lp0 lp0Var2 = (lp0) xd5Var.Y;
                if (((DngCreatorSizeMismatchQuirk) xd5Var.Z) != null && ((i == 32 || i == 37 || i == 38 || i == 36) && lp0Var2 != null)) {
                    CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE;
                    key.getClass();
                    uk0 uk0Var = (uk0) lp0Var2;
                    Size size = (Size) uk0Var.h(key);
                    CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_PRE_CORRECTION_ACTIVE_ARRAY_SIZE;
                    key2.getClass();
                    Rect rect = (Rect) uk0Var.h(key2);
                    if (size != null || rect != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Size size2 = (Size) it.next();
                            boolean z2 = true;
                            if (size != null) {
                                int width = size.getWidth();
                                int height = size.getHeight();
                                z = (size2.getWidth() == width && size2.getHeight() == height) || (size2.getWidth() == height && size2.getHeight() == width);
                            }
                            if (rect != null) {
                                int iWidth = rect.width();
                                int iHeight = rect.height();
                                if ((size2.getWidth() != iWidth || size2.getHeight() != iHeight) && (size2.getWidth() != iHeight || size2.getHeight() != iWidth)) {
                                    z2 = false;
                                }
                            }
                            if (!z && !z2) {
                                o32.z("DngCreatorSizeMismatch", "Excluding RAW size " + size2 + " because it does not match sensor pixel array size " + size + " or pre-correction active array size " + rect);
                                it.remove();
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    o32.e0("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
                }
                Size[] sizeArr2 = (Size[]) arrayList.toArray(new Size[0]);
                linkedHashMap.put(Integer.valueOf(i), sizeArr2);
                return (Size[]) sizeArr2.clone();
            }
            Size[] sizeArr3 = (Size[]) linkedHashMap.get(Integer.valueOf(i));
            if (sizeArr3 != null) {
                return (Size[]) sizeArr3.clone();
            }
        }
        return null;
    }
}
