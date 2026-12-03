package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qc4 {
    public final List a;
    public final Range b;
    public final Set c;
    public final List d;
    public final boolean e;
    public final wg1 f;
    public final List g;
    public final xt0 h;
    public final ScheduledExecutorService i;

    public qc4(ArrayList arrayList, List list) {
        Object next;
        String strConcat;
        String str;
        String str2;
        boolean zG;
        list.getClass();
        Range range = z30.h;
        range.getClass();
        k26 k26Var = k26.Z;
        k26Var.getClass();
        this.a = list;
        this.b = range;
        this.c = le2.X;
        this.d = ge2.X;
        this.e = true;
        this.f = k26Var;
        List listS1 = i81.s1(i81.w1(arrayList));
        this.g = listS1;
        this.h = new xt0((byte) 5);
        ScheduledExecutorService scheduledExecutorServiceB = s55.B();
        scheduledExecutorServiceB.getClass();
        this.i = scheduledExecutorServiceB;
        if (!range.equals(range)) {
            Iterator it = listS1.iterator();
            while (it.hasNext()) {
                if (((jl9) it.next()).f.g(im9.T)) {
                    qi0.n("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
                    throw null;
                }
            }
        }
        List list2 = this.d;
        Set set = this.c;
        if (set.isEmpty() && list2.isEmpty()) {
            return;
        }
        Set set2 = set;
        ArrayList arrayList2 = new ArrayList(j81.r0(set2, 10));
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((o73) it2.next()).a());
        }
        for (do2 do2Var : i81.s1(i81.w1(arrayList2))) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : set2) {
                if (((o73) obj).a() == do2Var) {
                    arrayList3.add(obj);
                }
            }
            if (arrayList3.size() > 1) {
                w57.o("requiredFeatures has conflicting feature values: ", arrayList3);
                throw null;
            }
        }
        if (i81.E0(list2).size() != list2.size()) {
            ju1.o("Duplicate values in preferredFeatures(", list2, ")");
            throw null;
        }
        LinkedHashSet linkedHashSetN0 = i81.N0(set2, list2);
        if (!linkedHashSetN0.isEmpty()) {
            w57.o("requiredFeatures and preferredFeatures have duplicate values: ", linkedHashSetN0);
            throw null;
        }
        for (jl9 jl9Var : this.g) {
            jm8 jm8Var = sm9.Y;
            jm8Var.getClass();
            if (jm8.h(jl9Var) == sm9.UNDEFINED) {
                throw new IllegalArgumentException((jl9Var + " is not supported with feature group").toString());
            }
            String str3 = jl9Var instanceof lv6 ? "Preview" : jl9Var instanceof tj3 ? "ImageCapture" : jl9Var instanceof aj3 ? "ImageAnalysis" : jp8.m(jl9Var) ? "VideoCapture" : "UseCase";
            Iterator it3 = do2.Y.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                jm8Var.getClass();
                int iOrdinal = ((do2) next).ordinal();
                if (iOrdinal == 0) {
                    zG = jl9Var.f.g(bk3.s);
                } else if (iOrdinal == 1) {
                    zG = jl9Var.f.g(im9.T);
                } else if (iOrdinal == 2) {
                    zG = jl9Var.f.g(im9.c0) || jl9Var.f.g(im9.d0);
                } else if (iOrdinal == 3) {
                    zG = jl9Var.f.g(uj3.i0);
                } else {
                    if (iOrdinal != 4) {
                        k91.d();
                        throw null;
                    }
                    zG = tt3.o0(jl9Var.f.a(im9.e0, Boolean.TRUE), Boolean.FALSE);
                }
                if (zG) {
                    break;
                }
            }
            do2 do2Var2 = (do2) next;
            if (do2Var2 != null) {
                String strName = do2Var2.name();
                int iOrdinal2 = do2Var2.ordinal();
                if (iOrdinal2 == 0) {
                    strConcat = str3.concat(".Builder.setDynamicRange");
                } else if (iOrdinal2 == 1) {
                    strConcat = str3.concat(".Builder.setTargetFrameRateRange");
                } else if (iOrdinal2 == 2) {
                    strConcat = jp8.m(jl9Var) ? str3.concat(".Builder.setVideoStabilizationEnabled") : str3.concat(".Builder.setPreviewStabilizationEnabled");
                } else if (iOrdinal2 == 3) {
                    strConcat = str3.concat(".Builder.setOutputFormat");
                } else {
                    if (iOrdinal2 != 4) {
                        k91.d();
                        throw null;
                    }
                    strConcat = "Recorder.Builder.setQualitySelector";
                }
                int iOrdinal3 = do2Var2.ordinal();
                if (iOrdinal3 == 0) {
                    str = "HDR";
                } else if (iOrdinal3 == 1) {
                    str = "60 FPS";
                } else if (iOrdinal3 == 2) {
                    str = "stabilization";
                } else if (iOrdinal3 == 3) {
                    str = "JPEG_R output format";
                } else {
                    if (iOrdinal3 != 4) {
                        k91.d();
                        throw null;
                    }
                    str = "UHD recording quality";
                }
                int iOrdinal4 = do2Var2.ordinal();
                if (iOrdinal4 == 0) {
                    str2 = "GroupableFeature.HDR_HLG10";
                } else if (iOrdinal4 == 1) {
                    str2 = "GroupableFeature.FPS_60";
                } else if (iOrdinal4 == 2) {
                    str2 = "GroupableFeature.PREVIEW_STABILIZATION";
                } else if (iOrdinal4 == 3) {
                    str2 = "GroupableFeature.IMAGE_ULTRA_HDR";
                } else {
                    if (iOrdinal4 != 4) {
                        k91.d();
                        throw null;
                    }
                    str2 = "GroupableFeatures.UHD_RECORDING";
                }
                StringBuilder sbO = um2.o("A ", strName, " value is set to ", str3, " despite using feature groups. Do not use APIs like ");
                um2.v(sbO, strConcat, " while using feature groups. If, for example, ", str, " is required, instead set ");
                qi0.m(u06.s(sbO, str2, " as either a required or preferred feature."));
                throw null;
            }
        }
    }

    public final String toString() {
        return "SessionConfig@" + Integer.toHexString(System.identityHashCode(this)) + " {useCases=" + this.g + ", frameRateRange=" + this.b + ", requiredFeatureGroup=" + this.c + ", preferredFeatureGroup=" + this.d + ", effects=" + this.a + ", viewPort=null}";
    }

    public /* synthetic */ qc4(ArrayList arrayList) {
        this(arrayList, ge2.X);
    }
}
