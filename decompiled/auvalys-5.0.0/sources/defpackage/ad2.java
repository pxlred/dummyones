package defpackage;

import android.hardware.DataSpace;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.media.metrics.MediaItemInfo;
import android.os.SystemClock;
import android.util.Size;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ad2 {
    public static final SparseIntArray f;
    public static final SparseIntArray g;
    public static final SparseIntArray h;
    public static final SparseIntArray i;
    public final long a = SystemClock.elapsedRealtime();
    public final boolean b;
    public final boolean c;
    public final String d;
    public final zc2 e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        g = sparseIntArray2;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        h = sparseIntArray3;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        i = sparseIntArray4;
        sparseIntArray.put(1000, 1);
        sparseIntArray.put(1001, 2);
        sparseIntArray.put(2000, 3);
        sparseIntArray.put(2001, 4);
        sparseIntArray.put(2002, 5);
        sparseIntArray.put(2003, 3);
        sparseIntArray.put(2004, 6);
        sparseIntArray.put(2005, 7);
        sparseIntArray.put(2006, 8);
        sparseIntArray.put(2007, 9);
        sparseIntArray.put(2008, 10);
        sparseIntArray.put(3001, 11);
        sparseIntArray.put(3002, 12);
        sparseIntArray.put(3003, 13);
        sparseIntArray.put(4001, 14);
        sparseIntArray.put(4002, 15);
        sparseIntArray.put(4003, 16);
        sparseIntArray.put(5001, 17);
        sparseIntArray.put(6001, 18);
        sparseIntArray.put(7001, 19);
        sparseIntArray.put(7002, 2);
        sparseIntArray2.put(-1, 0);
        sparseIntArray2.put(2, 131072);
        sparseIntArray2.put(1, 65536);
        sparseIntArray2.put(6, 393216);
        sparseIntArray3.put(-1, 0);
        sparseIntArray3.put(2, 268435456);
        sparseIntArray3.put(1, 134217728);
        sparseIntArray4.put(-1, 0);
        sparseIntArray4.put(1, 4194304);
        sparseIntArray4.put(3, 12582912);
        sparseIntArray4.put(2, 8388608);
        sparseIntArray4.put(10, 16777216);
        sparseIntArray4.put(6, 29360128);
        sparseIntArray4.put(7, 33554432);
    }

    public ad2(zc2 zc2Var, String str, boolean z, boolean z2) {
        this.e = zc2Var;
        this.d = str;
        this.b = z;
        this.c = z2;
    }

    public static long b(String str) {
        long j = tj5.g(str) ? 4L : 0L;
        if (tj5.j(str)) {
            j |= 2;
        }
        return tj5.h(str) ? j | 1 : j;
    }

    public static ArrayList c(fm3 fm3Var) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < fm3Var.size(); i2++) {
            km2 km2Var = (km2) fm3Var.get(i2);
            MediaItemInfo.Builder builderJ = up.j();
            builderJ.setClipDurationMillis(ao9.Z(km2Var.a));
            String str = km2Var.e;
            if (str != null) {
                builderJ.addCodecName(str);
            }
            String str2 = km2Var.d;
            if (str2 != null) {
                builderJ.addCodecName(str2);
            }
            jx2 jx2Var = km2Var.c;
            if (jx2Var != null) {
                String str3 = jx2Var.o;
                String str4 = jx2Var.n;
                if (str4 != null) {
                    builderJ.setContainerMimeType(str4);
                }
                if (str3 != null) {
                    builderJ.addSampleMimeType(str3);
                    builderJ.addDataType(b(str3));
                }
                float f2 = jx2Var.z;
                if (f2 != -1.0f) {
                    builderJ.setVideoFrameRate(f2);
                }
                int i3 = jx2Var.v;
                if (i3 == -1) {
                    i3 = -1;
                }
                int i4 = jx2Var.w;
                if (i4 == -1) {
                    i4 = -1;
                }
                builderJ.setVideoSize(new Size(i3, i4));
                v81 v81Var = jx2Var.E;
                if (v81Var != null) {
                    builderJ.setVideoDataSpace(DataSpace.pack(g.get(v81Var.a, 0), i.get(v81Var.c, 0), h.get(v81Var.b, 0)));
                }
            }
            jx2 jx2Var2 = km2Var.b;
            if (jx2Var2 != null) {
                String str5 = jx2Var2.o;
                if (str5 != null) {
                    builderJ.addSampleMimeType(str5);
                    builderJ.addDataType(b(str5));
                }
                int i5 = jx2Var2.G;
                if (i5 != -1) {
                    builderJ.setAudioChannelCount(i5);
                }
                int i6 = jx2Var2.H;
                if (i6 != -1) {
                    builderJ.setAudioSampleRateHz(i6);
                }
            }
            arrayList.add(builderJ.build());
        }
        return arrayList;
    }

    public static MediaItemInfo d(lm2 lm2Var) {
        MediaItemInfo.Builder builderJ = up.j();
        long j = lm2Var.a;
        String str = lm2Var.n;
        String str2 = lm2Var.g;
        if (j != -9223372036854775807L) {
            builderJ.setDurationMillis(j);
        }
        if (str2 != null) {
            builderJ.addSampleMimeType(str2);
            builderJ.addDataType(b(str2));
        }
        if (str != null) {
            builderJ.addSampleMimeType(str);
            builderJ.addDataType(b(str));
        }
        int i2 = lm2Var.d;
        if (i2 != -1) {
            builderJ.setAudioChannelCount(i2);
        }
        int i3 = lm2Var.e;
        if (i3 != -2147483647) {
            builderJ.setAudioSampleRateHz(i3);
        }
        String str3 = lm2Var.f;
        if (str3 != null) {
            builderJ.addCodecName(str3);
        }
        String str4 = lm2Var.m;
        if (str4 != null) {
            builderJ.addCodecName(str4);
        }
        builderJ.setVideoSampleCount(lm2Var.l);
        int i4 = lm2Var.k;
        if (i4 == -1) {
            i4 = -1;
        }
        int i5 = lm2Var.j;
        builderJ.setVideoSize(new Size(i4, i5 != -1 ? i5 : -1));
        v81 v81Var = lm2Var.i;
        if (v81Var != null) {
            builderJ.setVideoDataSpace(DataSpace.pack(g.get(v81Var.a, 0), i.get(v81Var.c, 0), h.get(v81Var.b, 0)));
        }
        return builderJ.build();
    }

    public final EditingEndedEvent.Builder a(int i2) {
        EditingEndedEvent.Builder exporterName = new EditingEndedEvent.Builder(i2).setTimeSinceCreatedMillis(SystemClock.elapsedRealtime() - this.a).setExporterName("androidx.media3:media3-transformer:1.10.1");
        String str = this.d;
        if (str != null) {
            exporterName.setMuxerName(str);
        }
        return exporterName;
    }

    public final void e(int i2) {
        EditingSession editingSession;
        EditingEndedEvent.Builder builderA = a(2);
        if (i2 != -1) {
            builderA.setFinalProgressPercent(i2);
        }
        if (this.b) {
            builderA.addOperationType(8L);
        }
        if (this.c) {
            builderA.addOperationType(4L);
        }
        EditingEndedEvent editingEndedEventBuild = builderA.build();
        zc2 zc2Var = this.e;
        if (!zc2Var.Y && (editingSession = zc2Var.X) != null) {
            editingSession.reportEditingEndedEvent(editingEndedEventBuild);
            zc2Var.Y = true;
        }
        try {
            fo0.y(zc2Var);
        } catch (Exception e) {
            r55.N("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void f(EditingEndedEvent.Builder builder, lm2 lm2Var) {
        fm3 fm3Var = lm2Var.q;
        Iterator<E> it = fm3Var.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else {
                if (((km2) it.next()).b != null) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        boolean z = i2 != -1;
        Iterator<E> it2 = fm3Var.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i3 = -1;
                break;
            } else {
                if (((km2) it2.next()).c != null) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        boolean z2 = i3 != -1;
        if (z) {
            if (lm2Var.f != null) {
                builder.addOperationType(2L);
            } else {
                builder.addOperationType(32L);
            }
        }
        if (z2) {
            if (lm2Var.m != null) {
                builder.addOperationType(1L);
            } else {
                builder.addOperationType(16L);
            }
        }
        if (this.b) {
            builder.addOperationType(8L);
        }
        if (this.c) {
            builder.addOperationType(4L);
        }
    }
}
