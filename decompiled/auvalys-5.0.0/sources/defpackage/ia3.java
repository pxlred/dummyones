package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ia3 {
    public static final Range f = new Range(120, 120);
    public final lp0 a;
    public final sw8 b;
    public final sw8 c;
    public final sw8 d;
    public final sw8 e;

    public ia3(lp0 lp0Var) {
        lp0Var.getClass();
        this.a = lp0Var;
        final byte b = 0;
        this.b = new sw8(new f13(this) { // from class: ha3
            public final /* synthetic */ ia3 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                ia3 ia3Var = this.Y;
                switch (b2) {
                    case 0:
                        lp0 lp0Var2 = ia3Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((uk0) lp0Var2).h(key);
                        boolean z = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i = 0;
                            while (true) {
                                if (i < length) {
                                    if (iArr[i] == 9) {
                                        z = true;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) ia3Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            ju1.p();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = p68.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = p68.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        lp0 lp0Var3 = ia3Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((uk0) lp0Var3).h(key2);
                        if (streamConfigurationMap != null) {
                            return new ln8(streamConfigurationMap, lp0Var3);
                        }
                        qi0.n("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((ln8) ia3Var.d.getValue()).f.Y;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? rt.g1(highSpeedVideoSizes) : ge2.X;
                }
            }
        });
        final byte b2 = 1;
        this.c = new sw8(new f13(this) { // from class: ha3
            public final /* synthetic */ ia3 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                ia3 ia3Var = this.Y;
                switch (b22) {
                    case 0:
                        lp0 lp0Var2 = ia3Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((uk0) lp0Var2).h(key);
                        boolean z = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i = 0;
                            while (true) {
                                if (i < length) {
                                    if (iArr[i] == 9) {
                                        z = true;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) ia3Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            ju1.p();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = p68.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = p68.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        lp0 lp0Var3 = ia3Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((uk0) lp0Var3).h(key2);
                        if (streamConfigurationMap != null) {
                            return new ln8(streamConfigurationMap, lp0Var3);
                        }
                        qi0.n("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((ln8) ia3Var.d.getValue()).f.Y;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? rt.g1(highSpeedVideoSizes) : ge2.X;
                }
            }
        });
        final byte b3 = 2;
        this.d = new sw8(new f13(this) { // from class: ha3
            public final /* synthetic */ ia3 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b3;
                ia3 ia3Var = this.Y;
                switch (b22) {
                    case 0:
                        lp0 lp0Var2 = ia3Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((uk0) lp0Var2).h(key);
                        boolean z = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i = 0;
                            while (true) {
                                if (i < length) {
                                    if (iArr[i] == 9) {
                                        z = true;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) ia3Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            ju1.p();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = p68.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = p68.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        lp0 lp0Var3 = ia3Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((uk0) lp0Var3).h(key2);
                        if (streamConfigurationMap != null) {
                            return new ln8(streamConfigurationMap, lp0Var3);
                        }
                        qi0.n("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((ln8) ia3Var.d.getValue()).f.Y;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? rt.g1(highSpeedVideoSizes) : ge2.X;
                }
            }
        });
        final byte b4 = 3;
        this.e = new sw8(new f13(this) { // from class: ha3
            public final /* synthetic */ ia3 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b4;
                ia3 ia3Var = this.Y;
                switch (b22) {
                    case 0:
                        lp0 lp0Var2 = ia3Var.a;
                        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                        key.getClass();
                        int[] iArr = (int[]) ((uk0) lp0Var2).h(key);
                        boolean z = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i = 0;
                            while (true) {
                                if (i < length) {
                                    if (iArr[i] == 9) {
                                        z = true;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) ia3Var.e.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            ju1.p();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = p68.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = p68.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    case 2:
                        lp0 lp0Var3 = ia3Var.a;
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                        key2.getClass();
                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((uk0) lp0Var3).h(key2);
                        if (streamConfigurationMap != null) {
                            return new ln8(streamConfigurationMap, lp0Var3);
                        }
                        qi0.n("Cannot retrieve SCALER_STREAM_CONFIGURATION_MAP");
                        return null;
                    default:
                        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((ln8) ia3Var.d.getValue()).f.Y;
                        Size[] highSpeedVideoSizes = streamConfigurationMap2 != null ? streamConfigurationMap2.getHighSpeedVideoSizes() : null;
                        return highSpeedVideoSizes != null ? rt.g1(highSpeedVideoSizes) : ge2.X;
                }
            }
        });
    }

    public static List a(List list) {
        if (list.isEmpty()) {
            return ge2.X;
        }
        ArrayList arrayListU1 = i81.u1((Collection) i81.J0(list));
        Iterator it = i81.F0(list, 1).iterator();
        while (it.hasNext()) {
            arrayListU1.retainAll((List) it.next());
        }
        return arrayListU1;
    }

    public final Range[] b(List list) {
        int size = list.size();
        if (1 <= size && size < 3 && i81.s1(i81.w1(list)).size() == 1) {
            List listC = c((Size) list.get(0));
            if (listC.isEmpty()) {
                listC = null;
            }
            if (listC != null) {
                if (list.size() == 2) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listC) {
                        Range range = (Range) obj;
                        if (tt3.o0(range.getLower(), range.getUpper())) {
                            arrayList.add(obj);
                        }
                    }
                    listC = arrayList;
                }
                return (Range[]) listC.toArray(new Range[0]);
            }
        }
        return null;
    }

    public final List c(Size size) {
        Object tg7Var;
        try {
            ln8 ln8Var = (ln8) this.d.getValue();
            ln8Var.getClass();
            size.getClass();
            tc7 tc7Var = ln8Var.f;
            tc7Var.getClass();
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) tc7Var.Y;
            tg7Var = streamConfigurationMap != null ? streamConfigurationMap.getHighSpeedVideoFpsRangesFor(size) : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Range<Integer>[] rangeArr = (Range[]) (tg7Var instanceof tg7 ? null : tg7Var);
        return rangeArr != null ? i81.s1(rt.J0(rangeArr)) : ge2.X;
    }
}
