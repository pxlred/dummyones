package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uk0 implements lp0 {
    public final String X;
    public final CameraCharacteristics Y;
    public final im0 Z;
    public final Set h0;
    public final ArrayMap i0;
    public final ArrayMap j0;
    public final g84 k0;
    public final g84 l0;
    public final g84 m0;
    public final g84 n0;

    public uk0(String str, CameraCharacteristics cameraCharacteristics, im0 im0Var, Set set) {
        str.getClass();
        this.X = str;
        this.Y = cameraCharacteristics;
        this.Z = im0Var;
        this.h0 = set;
        this.i0 = new ArrayMap();
        this.j0 = new ArrayMap();
        final byte b = 0;
        f13 f13Var = new f13(this) { // from class: tk0
            public final /* synthetic */ uk0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                Set setX1;
                byte b2 = b;
                Collection collection = ge2.X;
                le2 le2Var = le2.X;
                uk0 uk0Var = this.Y;
                switch (b2) {
                    case 0:
                        String str2 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection("Camera-" + vo0.b(str2) + "#supportedExtensions");
                                im0 im0Var2 = uk0Var.Z;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    List supportedExtensions = im0Var2.d(str2).getSupportedExtensions();
                                    supportedExtensions.getClass();
                                    setX1 = i81.x1(supportedExtensions);
                                } else {
                                    setX1 = le2Var;
                                }
                                Trace.endSection();
                                return setX1;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-".concat(vo0.b(str2)), e);
                            return le2Var;
                        }
                    case 1:
                        String str3 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str3).concat("#keys"));
                                Collection keys = uk0Var.Y.getKeys();
                                if (keys != null) {
                                    collection = keys;
                                }
                                Set setX12 = i81.x1(collection);
                                Trace.endSection();
                                return setX12;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + vo0.b(str3) + "}", e2);
                            return le2Var;
                        }
                    case 2:
                        String str4 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str4).concat("#availableCaptureRequestKeys"));
                                Collection availableCaptureRequestKeys = uk0Var.Y.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    collection = availableCaptureRequestKeys;
                                }
                                Set setX13 = i81.x1(collection);
                                Trace.endSection();
                                return setX13;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from ".concat(vo0.b(str4)), e3);
                            return le2Var;
                        }
                    case 3:
                        String str5 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str5).concat("#availableCaptureResultKeys"));
                                Collection availableCaptureResultKeys = uk0Var.Y.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    collection = availableCaptureResultKeys;
                                }
                                Set setX14 = i81.x1(collection);
                                Trace.endSection();
                                return setX14;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from ".concat(vo0.b(str5)), e4);
                            return le2Var;
                        }
                    case 4:
                        String str6 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection(vo0.b(str6).concat("#physicalCameraIds"));
                                Set physicalCameraIds = uk0Var.Y.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + vo0.b(str6) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
                                for (String str7 : set2) {
                                    vo0.a(str7);
                                    arrayList.add(new vo0(str7));
                                }
                                Set setX15 = i81.x1(arrayList);
                                Trace.endSection();
                                return setX15;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e5);
                            return le2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e6);
                            return le2Var;
                        }
                    case 5:
                        String str8 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                Collection availablePhysicalCameraRequestKeys = uk0Var.Y.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    collection = availablePhysicalCameraRequestKeys;
                                }
                                Set setX16 = i81.x1(collection);
                                Trace.endSection();
                                return setX16;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return le2Var;
                        }
                    case 6:
                        String str9 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 35) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                Collection availableSessionCharacteristicsKeys = uk0Var.Y.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    collection = availableSessionCharacteristicsKeys;
                                }
                                Set setX17 = i81.x1(collection);
                                Trace.endSection();
                                return setX17;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return le2Var;
                        }
                    default:
                        String str10 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                Collection availableSessionKeys = uk0Var.Y.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    collection = availableSessionKeys;
                                }
                                Set setX18 = i81.x1(collection);
                                Trace.endSection();
                                return setX18;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return le2Var;
                        }
                }
            }
        };
        fc4 fc4Var = fc4.X;
        this.k0 = q42.I(fc4Var, f13Var);
        final byte b2 = 1;
        q42.I(fc4Var, new f13(this) { // from class: tk0
            public final /* synthetic */ uk0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                Set setX1;
                byte b22 = b2;
                Collection collection = ge2.X;
                le2 le2Var = le2.X;
                uk0 uk0Var = this.Y;
                switch (b22) {
                    case 0:
                        String str2 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection("Camera-" + vo0.b(str2) + "#supportedExtensions");
                                im0 im0Var2 = uk0Var.Z;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    List supportedExtensions = im0Var2.d(str2).getSupportedExtensions();
                                    supportedExtensions.getClass();
                                    setX1 = i81.x1(supportedExtensions);
                                } else {
                                    setX1 = le2Var;
                                }
                                Trace.endSection();
                                return setX1;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-".concat(vo0.b(str2)), e);
                            return le2Var;
                        }
                    case 1:
                        String str3 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str3).concat("#keys"));
                                Collection keys = uk0Var.Y.getKeys();
                                if (keys != null) {
                                    collection = keys;
                                }
                                Set setX12 = i81.x1(collection);
                                Trace.endSection();
                                return setX12;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + vo0.b(str3) + "}", e2);
                            return le2Var;
                        }
                    case 2:
                        String str4 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str4).concat("#availableCaptureRequestKeys"));
                                Collection availableCaptureRequestKeys = uk0Var.Y.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    collection = availableCaptureRequestKeys;
                                }
                                Set setX13 = i81.x1(collection);
                                Trace.endSection();
                                return setX13;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from ".concat(vo0.b(str4)), e3);
                            return le2Var;
                        }
                    case 3:
                        String str5 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str5).concat("#availableCaptureResultKeys"));
                                Collection availableCaptureResultKeys = uk0Var.Y.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    collection = availableCaptureResultKeys;
                                }
                                Set setX14 = i81.x1(collection);
                                Trace.endSection();
                                return setX14;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from ".concat(vo0.b(str5)), e4);
                            return le2Var;
                        }
                    case 4:
                        String str6 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection(vo0.b(str6).concat("#physicalCameraIds"));
                                Set physicalCameraIds = uk0Var.Y.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + vo0.b(str6) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
                                for (String str7 : set2) {
                                    vo0.a(str7);
                                    arrayList.add(new vo0(str7));
                                }
                                Set setX15 = i81.x1(arrayList);
                                Trace.endSection();
                                return setX15;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e5);
                            return le2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e6);
                            return le2Var;
                        }
                    case 5:
                        String str8 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                Collection availablePhysicalCameraRequestKeys = uk0Var.Y.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    collection = availablePhysicalCameraRequestKeys;
                                }
                                Set setX16 = i81.x1(collection);
                                Trace.endSection();
                                return setX16;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return le2Var;
                        }
                    case 6:
                        String str9 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 35) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                Collection availableSessionCharacteristicsKeys = uk0Var.Y.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    collection = availableSessionCharacteristicsKeys;
                                }
                                Set setX17 = i81.x1(collection);
                                Trace.endSection();
                                return setX17;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return le2Var;
                        }
                    default:
                        String str10 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                Collection availableSessionKeys = uk0Var.Y.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    collection = availableSessionKeys;
                                }
                                Set setX18 = i81.x1(collection);
                                Trace.endSection();
                                return setX18;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return le2Var;
                        }
                }
            }
        });
        final byte b3 = 2;
        q42.I(fc4Var, new f13(this) { // from class: tk0
            public final /* synthetic */ uk0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                Set setX1;
                byte b22 = b3;
                Collection collection = ge2.X;
                le2 le2Var = le2.X;
                uk0 uk0Var = this.Y;
                switch (b22) {
                    case 0:
                        String str2 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection("Camera-" + vo0.b(str2) + "#supportedExtensions");
                                im0 im0Var2 = uk0Var.Z;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    List supportedExtensions = im0Var2.d(str2).getSupportedExtensions();
                                    supportedExtensions.getClass();
                                    setX1 = i81.x1(supportedExtensions);
                                } else {
                                    setX1 = le2Var;
                                }
                                Trace.endSection();
                                return setX1;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-".concat(vo0.b(str2)), e);
                            return le2Var;
                        }
                    case 1:
                        String str3 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str3).concat("#keys"));
                                Collection keys = uk0Var.Y.getKeys();
                                if (keys != null) {
                                    collection = keys;
                                }
                                Set setX12 = i81.x1(collection);
                                Trace.endSection();
                                return setX12;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + vo0.b(str3) + "}", e2);
                            return le2Var;
                        }
                    case 2:
                        String str4 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str4).concat("#availableCaptureRequestKeys"));
                                Collection availableCaptureRequestKeys = uk0Var.Y.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    collection = availableCaptureRequestKeys;
                                }
                                Set setX13 = i81.x1(collection);
                                Trace.endSection();
                                return setX13;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from ".concat(vo0.b(str4)), e3);
                            return le2Var;
                        }
                    case 3:
                        String str5 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str5).concat("#availableCaptureResultKeys"));
                                Collection availableCaptureResultKeys = uk0Var.Y.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    collection = availableCaptureResultKeys;
                                }
                                Set setX14 = i81.x1(collection);
                                Trace.endSection();
                                return setX14;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from ".concat(vo0.b(str5)), e4);
                            return le2Var;
                        }
                    case 4:
                        String str6 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection(vo0.b(str6).concat("#physicalCameraIds"));
                                Set physicalCameraIds = uk0Var.Y.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + vo0.b(str6) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
                                for (String str7 : set2) {
                                    vo0.a(str7);
                                    arrayList.add(new vo0(str7));
                                }
                                Set setX15 = i81.x1(arrayList);
                                Trace.endSection();
                                return setX15;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e5);
                            return le2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e6);
                            return le2Var;
                        }
                    case 5:
                        String str8 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                Collection availablePhysicalCameraRequestKeys = uk0Var.Y.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    collection = availablePhysicalCameraRequestKeys;
                                }
                                Set setX16 = i81.x1(collection);
                                Trace.endSection();
                                return setX16;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return le2Var;
                        }
                    case 6:
                        String str9 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 35) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                Collection availableSessionCharacteristicsKeys = uk0Var.Y.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    collection = availableSessionCharacteristicsKeys;
                                }
                                Set setX17 = i81.x1(collection);
                                Trace.endSection();
                                return setX17;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return le2Var;
                        }
                    default:
                        String str10 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                Collection availableSessionKeys = uk0Var.Y.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    collection = availableSessionKeys;
                                }
                                Set setX18 = i81.x1(collection);
                                Trace.endSection();
                                return setX18;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return le2Var;
                        }
                }
            }
        });
        final byte b4 = 3;
        this.l0 = q42.I(fc4Var, new f13(this) { // from class: tk0
            public final /* synthetic */ uk0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                Set setX1;
                byte b22 = b4;
                Collection collection = ge2.X;
                le2 le2Var = le2.X;
                uk0 uk0Var = this.Y;
                switch (b22) {
                    case 0:
                        String str2 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection("Camera-" + vo0.b(str2) + "#supportedExtensions");
                                im0 im0Var2 = uk0Var.Z;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    List supportedExtensions = im0Var2.d(str2).getSupportedExtensions();
                                    supportedExtensions.getClass();
                                    setX1 = i81.x1(supportedExtensions);
                                } else {
                                    setX1 = le2Var;
                                }
                                Trace.endSection();
                                return setX1;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-".concat(vo0.b(str2)), e);
                            return le2Var;
                        }
                    case 1:
                        String str3 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str3).concat("#keys"));
                                Collection keys = uk0Var.Y.getKeys();
                                if (keys != null) {
                                    collection = keys;
                                }
                                Set setX12 = i81.x1(collection);
                                Trace.endSection();
                                return setX12;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + vo0.b(str3) + "}", e2);
                            return le2Var;
                        }
                    case 2:
                        String str4 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str4).concat("#availableCaptureRequestKeys"));
                                Collection availableCaptureRequestKeys = uk0Var.Y.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    collection = availableCaptureRequestKeys;
                                }
                                Set setX13 = i81.x1(collection);
                                Trace.endSection();
                                return setX13;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from ".concat(vo0.b(str4)), e3);
                            return le2Var;
                        }
                    case 3:
                        String str5 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str5).concat("#availableCaptureResultKeys"));
                                Collection availableCaptureResultKeys = uk0Var.Y.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    collection = availableCaptureResultKeys;
                                }
                                Set setX14 = i81.x1(collection);
                                Trace.endSection();
                                return setX14;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from ".concat(vo0.b(str5)), e4);
                            return le2Var;
                        }
                    case 4:
                        String str6 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection(vo0.b(str6).concat("#physicalCameraIds"));
                                Set physicalCameraIds = uk0Var.Y.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + vo0.b(str6) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
                                for (String str7 : set2) {
                                    vo0.a(str7);
                                    arrayList.add(new vo0(str7));
                                }
                                Set setX15 = i81.x1(arrayList);
                                Trace.endSection();
                                return setX15;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e5);
                            return le2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e6);
                            return le2Var;
                        }
                    case 5:
                        String str8 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                Collection availablePhysicalCameraRequestKeys = uk0Var.Y.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    collection = availablePhysicalCameraRequestKeys;
                                }
                                Set setX16 = i81.x1(collection);
                                Trace.endSection();
                                return setX16;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return le2Var;
                        }
                    case 6:
                        String str9 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 35) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                Collection availableSessionCharacteristicsKeys = uk0Var.Y.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    collection = availableSessionCharacteristicsKeys;
                                }
                                Set setX17 = i81.x1(collection);
                                Trace.endSection();
                                return setX17;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return le2Var;
                        }
                    default:
                        String str10 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                Collection availableSessionKeys = uk0Var.Y.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    collection = availableSessionKeys;
                                }
                                Set setX18 = i81.x1(collection);
                                Trace.endSection();
                                return setX18;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return le2Var;
                        }
                }
            }
        });
        final byte b5 = 4;
        this.m0 = q42.I(fc4Var, new f13(this) { // from class: tk0
            public final /* synthetic */ uk0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                Set setX1;
                byte b22 = b5;
                Collection collection = ge2.X;
                le2 le2Var = le2.X;
                uk0 uk0Var = this.Y;
                switch (b22) {
                    case 0:
                        String str2 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection("Camera-" + vo0.b(str2) + "#supportedExtensions");
                                im0 im0Var2 = uk0Var.Z;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    List supportedExtensions = im0Var2.d(str2).getSupportedExtensions();
                                    supportedExtensions.getClass();
                                    setX1 = i81.x1(supportedExtensions);
                                } else {
                                    setX1 = le2Var;
                                }
                                Trace.endSection();
                                return setX1;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-".concat(vo0.b(str2)), e);
                            return le2Var;
                        }
                    case 1:
                        String str3 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str3).concat("#keys"));
                                Collection keys = uk0Var.Y.getKeys();
                                if (keys != null) {
                                    collection = keys;
                                }
                                Set setX12 = i81.x1(collection);
                                Trace.endSection();
                                return setX12;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + vo0.b(str3) + "}", e2);
                            return le2Var;
                        }
                    case 2:
                        String str4 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str4).concat("#availableCaptureRequestKeys"));
                                Collection availableCaptureRequestKeys = uk0Var.Y.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    collection = availableCaptureRequestKeys;
                                }
                                Set setX13 = i81.x1(collection);
                                Trace.endSection();
                                return setX13;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from ".concat(vo0.b(str4)), e3);
                            return le2Var;
                        }
                    case 3:
                        String str5 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str5).concat("#availableCaptureResultKeys"));
                                Collection availableCaptureResultKeys = uk0Var.Y.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    collection = availableCaptureResultKeys;
                                }
                                Set setX14 = i81.x1(collection);
                                Trace.endSection();
                                return setX14;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from ".concat(vo0.b(str5)), e4);
                            return le2Var;
                        }
                    case 4:
                        String str6 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection(vo0.b(str6).concat("#physicalCameraIds"));
                                Set physicalCameraIds = uk0Var.Y.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + vo0.b(str6) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
                                for (String str7 : set2) {
                                    vo0.a(str7);
                                    arrayList.add(new vo0(str7));
                                }
                                Set setX15 = i81.x1(arrayList);
                                Trace.endSection();
                                return setX15;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e5);
                            return le2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e6);
                            return le2Var;
                        }
                    case 5:
                        String str8 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                Collection availablePhysicalCameraRequestKeys = uk0Var.Y.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    collection = availablePhysicalCameraRequestKeys;
                                }
                                Set setX16 = i81.x1(collection);
                                Trace.endSection();
                                return setX16;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return le2Var;
                        }
                    case 6:
                        String str9 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 35) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                Collection availableSessionCharacteristicsKeys = uk0Var.Y.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    collection = availableSessionCharacteristicsKeys;
                                }
                                Set setX17 = i81.x1(collection);
                                Trace.endSection();
                                return setX17;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return le2Var;
                        }
                    default:
                        String str10 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                Collection availableSessionKeys = uk0Var.Y.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    collection = availableSessionKeys;
                                }
                                Set setX18 = i81.x1(collection);
                                Trace.endSection();
                                return setX18;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return le2Var;
                        }
                }
            }
        });
        final byte b6 = 5;
        q42.I(fc4Var, new f13(this) { // from class: tk0
            public final /* synthetic */ uk0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                Set setX1;
                byte b22 = b6;
                Collection collection = ge2.X;
                le2 le2Var = le2.X;
                uk0 uk0Var = this.Y;
                switch (b22) {
                    case 0:
                        String str2 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection("Camera-" + vo0.b(str2) + "#supportedExtensions");
                                im0 im0Var2 = uk0Var.Z;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    List supportedExtensions = im0Var2.d(str2).getSupportedExtensions();
                                    supportedExtensions.getClass();
                                    setX1 = i81.x1(supportedExtensions);
                                } else {
                                    setX1 = le2Var;
                                }
                                Trace.endSection();
                                return setX1;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-".concat(vo0.b(str2)), e);
                            return le2Var;
                        }
                    case 1:
                        String str3 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str3).concat("#keys"));
                                Collection keys = uk0Var.Y.getKeys();
                                if (keys != null) {
                                    collection = keys;
                                }
                                Set setX12 = i81.x1(collection);
                                Trace.endSection();
                                return setX12;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + vo0.b(str3) + "}", e2);
                            return le2Var;
                        }
                    case 2:
                        String str4 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str4).concat("#availableCaptureRequestKeys"));
                                Collection availableCaptureRequestKeys = uk0Var.Y.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    collection = availableCaptureRequestKeys;
                                }
                                Set setX13 = i81.x1(collection);
                                Trace.endSection();
                                return setX13;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from ".concat(vo0.b(str4)), e3);
                            return le2Var;
                        }
                    case 3:
                        String str5 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str5).concat("#availableCaptureResultKeys"));
                                Collection availableCaptureResultKeys = uk0Var.Y.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    collection = availableCaptureResultKeys;
                                }
                                Set setX14 = i81.x1(collection);
                                Trace.endSection();
                                return setX14;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from ".concat(vo0.b(str5)), e4);
                            return le2Var;
                        }
                    case 4:
                        String str6 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection(vo0.b(str6).concat("#physicalCameraIds"));
                                Set physicalCameraIds = uk0Var.Y.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + vo0.b(str6) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
                                for (String str7 : set2) {
                                    vo0.a(str7);
                                    arrayList.add(new vo0(str7));
                                }
                                Set setX15 = i81.x1(arrayList);
                                Trace.endSection();
                                return setX15;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e5);
                            return le2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e6);
                            return le2Var;
                        }
                    case 5:
                        String str8 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                Collection availablePhysicalCameraRequestKeys = uk0Var.Y.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    collection = availablePhysicalCameraRequestKeys;
                                }
                                Set setX16 = i81.x1(collection);
                                Trace.endSection();
                                return setX16;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return le2Var;
                        }
                    case 6:
                        String str9 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 35) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                Collection availableSessionCharacteristicsKeys = uk0Var.Y.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    collection = availableSessionCharacteristicsKeys;
                                }
                                Set setX17 = i81.x1(collection);
                                Trace.endSection();
                                return setX17;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return le2Var;
                        }
                    default:
                        String str10 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                Collection availableSessionKeys = uk0Var.Y.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    collection = availableSessionKeys;
                                }
                                Set setX18 = i81.x1(collection);
                                Trace.endSection();
                                return setX18;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return le2Var;
                        }
                }
            }
        });
        final byte b7 = 6;
        q42.I(fc4Var, new f13(this) { // from class: tk0
            public final /* synthetic */ uk0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                Set setX1;
                byte b22 = b7;
                Collection collection = ge2.X;
                le2 le2Var = le2.X;
                uk0 uk0Var = this.Y;
                switch (b22) {
                    case 0:
                        String str2 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection("Camera-" + vo0.b(str2) + "#supportedExtensions");
                                im0 im0Var2 = uk0Var.Z;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    List supportedExtensions = im0Var2.d(str2).getSupportedExtensions();
                                    supportedExtensions.getClass();
                                    setX1 = i81.x1(supportedExtensions);
                                } else {
                                    setX1 = le2Var;
                                }
                                Trace.endSection();
                                return setX1;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-".concat(vo0.b(str2)), e);
                            return le2Var;
                        }
                    case 1:
                        String str3 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str3).concat("#keys"));
                                Collection keys = uk0Var.Y.getKeys();
                                if (keys != null) {
                                    collection = keys;
                                }
                                Set setX12 = i81.x1(collection);
                                Trace.endSection();
                                return setX12;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + vo0.b(str3) + "}", e2);
                            return le2Var;
                        }
                    case 2:
                        String str4 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str4).concat("#availableCaptureRequestKeys"));
                                Collection availableCaptureRequestKeys = uk0Var.Y.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    collection = availableCaptureRequestKeys;
                                }
                                Set setX13 = i81.x1(collection);
                                Trace.endSection();
                                return setX13;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from ".concat(vo0.b(str4)), e3);
                            return le2Var;
                        }
                    case 3:
                        String str5 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str5).concat("#availableCaptureResultKeys"));
                                Collection availableCaptureResultKeys = uk0Var.Y.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    collection = availableCaptureResultKeys;
                                }
                                Set setX14 = i81.x1(collection);
                                Trace.endSection();
                                return setX14;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from ".concat(vo0.b(str5)), e4);
                            return le2Var;
                        }
                    case 4:
                        String str6 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection(vo0.b(str6).concat("#physicalCameraIds"));
                                Set physicalCameraIds = uk0Var.Y.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + vo0.b(str6) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
                                for (String str7 : set2) {
                                    vo0.a(str7);
                                    arrayList.add(new vo0(str7));
                                }
                                Set setX15 = i81.x1(arrayList);
                                Trace.endSection();
                                return setX15;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e5);
                            return le2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e6);
                            return le2Var;
                        }
                    case 5:
                        String str8 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                Collection availablePhysicalCameraRequestKeys = uk0Var.Y.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    collection = availablePhysicalCameraRequestKeys;
                                }
                                Set setX16 = i81.x1(collection);
                                Trace.endSection();
                                return setX16;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return le2Var;
                        }
                    case 6:
                        String str9 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 35) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                Collection availableSessionCharacteristicsKeys = uk0Var.Y.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    collection = availableSessionCharacteristicsKeys;
                                }
                                Set setX17 = i81.x1(collection);
                                Trace.endSection();
                                return setX17;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return le2Var;
                        }
                    default:
                        String str10 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                Collection availableSessionKeys = uk0Var.Y.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    collection = availableSessionKeys;
                                }
                                Set setX18 = i81.x1(collection);
                                Trace.endSection();
                                return setX18;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return le2Var;
                        }
                }
            }
        });
        final byte b8 = 7;
        this.n0 = q42.I(fc4Var, new f13(this) { // from class: tk0
            public final /* synthetic */ uk0 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                Set setX1;
                byte b22 = b8;
                Collection collection = ge2.X;
                le2 le2Var = le2.X;
                uk0 uk0Var = this.Y;
                switch (b22) {
                    case 0:
                        String str2 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection("Camera-" + vo0.b(str2) + "#supportedExtensions");
                                im0 im0Var2 = uk0Var.Z;
                                str2.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    List supportedExtensions = im0Var2.d(str2).getSupportedExtensions();
                                    supportedExtensions.getClass();
                                    setX1 = i81.x1(supportedExtensions);
                                } else {
                                    setX1 = le2Var;
                                }
                                Trace.endSection();
                                return setX1;
                            } finally {
                            }
                        } catch (AssertionError e) {
                            Log.w("CXCP", "Failed to getSupportedExtensions from Camera-".concat(vo0.b(str2)), e);
                            return le2Var;
                        }
                    case 1:
                        String str3 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str3).concat("#keys"));
                                Collection keys = uk0Var.Y.getKeys();
                                if (keys != null) {
                                    collection = keys;
                                }
                                Set setX12 = i81.x1(collection);
                                Trace.endSection();
                                return setX12;
                            } finally {
                            }
                        } catch (AssertionError e2) {
                            Log.w("CXCP", "Failed to getKeys from " + vo0.b(str3) + "}", e2);
                            return le2Var;
                        }
                    case 2:
                        String str4 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str4).concat("#availableCaptureRequestKeys"));
                                Collection availableCaptureRequestKeys = uk0Var.Y.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys != null) {
                                    collection = availableCaptureRequestKeys;
                                }
                                Set setX13 = i81.x1(collection);
                                Trace.endSection();
                                return setX13;
                            } finally {
                            }
                        } catch (AssertionError e3) {
                            Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from ".concat(vo0.b(str4)), e3);
                            return le2Var;
                        }
                    case 3:
                        String str5 = uk0Var.X;
                        try {
                            try {
                                Trace.beginSection(vo0.b(str5).concat("#availableCaptureResultKeys"));
                                Collection availableCaptureResultKeys = uk0Var.Y.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys != null) {
                                    collection = availableCaptureResultKeys;
                                }
                                Set setX14 = i81.x1(collection);
                                Trace.endSection();
                                return setX14;
                            } finally {
                            }
                        } catch (AssertionError e4) {
                            Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from ".concat(vo0.b(str5)), e4);
                            return le2Var;
                        }
                    case 4:
                        String str6 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection(vo0.b(str6).concat("#physicalCameraIds"));
                                Set physicalCameraIds = uk0Var.Y.getPhysicalCameraIds();
                                physicalCameraIds.getClass();
                                Log.i("CXCP", "Loaded physicalCameraIds from " + vo0.b(str6) + ": " + physicalCameraIds);
                                Set<String> set2 = physicalCameraIds;
                                ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
                                for (String str7 : set2) {
                                    vo0.a(str7);
                                    arrayList.add(new vo0(str7));
                                }
                                Set setX15 = i81.x1(arrayList);
                                Trace.endSection();
                                return setX15;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (AssertionError e5) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e5);
                            return le2Var;
                        } catch (NullPointerException e6) {
                            Log.w("CXCP", "Failed to getPhysicalCameraIds from ".concat(vo0.b(str6)), e6);
                            return le2Var;
                        }
                    case 5:
                        String str8 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str8 + "#availablePhysicalCameraRequestKeys");
                                Collection availablePhysicalCameraRequestKeys = uk0Var.Y.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys != null) {
                                    collection = availablePhysicalCameraRequestKeys;
                                }
                                Set setX16 = i81.x1(collection);
                                Trace.endSection();
                                return setX16;
                            } finally {
                            }
                        } catch (AssertionError e7) {
                            Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + str8, e7);
                            return le2Var;
                        }
                    case 6:
                        String str9 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 35) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str9 + "#getAvailableSessionCharacteristicsKeys");
                                Collection availableSessionCharacteristicsKeys = uk0Var.Y.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys != null) {
                                    collection = availableSessionCharacteristicsKeys;
                                }
                                Set setX17 = i81.x1(collection);
                                Trace.endSection();
                                return setX17;
                            } finally {
                            }
                        } catch (AssertionError e8) {
                            Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + str9, e8);
                            return le2Var;
                        }
                    default:
                        String str10 = uk0Var.X;
                        if (Build.VERSION.SDK_INT < 28) {
                            return le2Var;
                        }
                        try {
                            try {
                                Trace.beginSection("Camera-" + str10 + "#availableSessionKeys");
                                Collection availableSessionKeys = uk0Var.Y.getAvailableSessionKeys();
                                if (availableSessionKeys != null) {
                                    collection = availableSessionKeys;
                                }
                                Set setX18 = i81.x1(collection);
                                Trace.endSection();
                                return setX18;
                            } finally {
                            }
                        } catch (AssertionError e9) {
                            Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + str10, e9);
                            return le2Var;
                        }
                }
            }
        });
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(CameraCharacteristics.class)) {
            return this.Y;
        }
        return null;
    }

    public final lp0 g(String str) {
        str.getClass();
        if (((Set) this.m0.getValue()).contains(new vo0(str))) {
            return this.Z.a(str);
        }
        k91.e(vo0.b(str), " is not a valid physical camera on ", this);
        return null;
    }

    public final Object h(CameraCharacteristics.Key key) {
        Object obj;
        if (this.h0.contains(key)) {
            try {
                return this.Y.get(key);
            } catch (AssertionError unused) {
                df5.m("Failed to get characteristic for ", key, ": Framework throw an AssertionError");
                return null;
            }
        }
        synchronized (this.i0) {
            obj = this.i0.get(key);
        }
        if (obj != null) {
            return obj;
        }
        try {
            Object obj2 = this.Y.get(key);
            if (obj2 == null) {
                return obj2;
            }
            synchronized (this.i0) {
                this.i0.put(key, obj2);
            }
            return obj2;
        } catch (AssertionError unused2) {
            df5.m("Failed to get characteristic for ", key, ": Framework throw an AssertionError");
            return null;
        }
    }
}
