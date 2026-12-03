package defpackage;

import ai.onnxruntime.R;
import android.os.Build;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.time.ZonedDateTime;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r46 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ r46(x02 x02Var) {
        this.X = (byte) 19;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        byte b2 = 2;
        byte b3 = 3;
        byte b4 = 1;
        byte b5 = 0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                p74 p74Var = (p74) obj;
                if (p74Var.H()) {
                    p74Var.V(false);
                }
                return dj9Var;
            case 1:
                p74 p74Var2 = (p74) obj;
                if (p74Var2.H()) {
                    p74Var2.V(false);
                }
                return dj9Var;
            case 2:
                p74 p74Var3 = (p74) obj;
                if (p74Var3.H()) {
                    p74Var3.T(false);
                }
                return dj9Var;
            case 3:
                p74 p74Var4 = (p74) obj;
                if (p74Var4.H()) {
                    p74Var4.T(false);
                }
                return dj9Var;
            case 4:
                obj.getClass();
                return Boolean.valueOf(!((q46) obj).K());
            case 5:
                th6 th6Var = (th6) obj;
                th6Var.getClass();
                th6Var.u();
                return dj9Var;
            case 6:
                return dj9Var;
            case 7:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT songId FROM download WHERE state = 'DONE'");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(rm7VarZ0.X(0));
                    }
                    return arrayList;
                } finally {
                }
            case 8:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT id FROM song WHERE likedAt IS NOT NULL");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(rm7VarZ0.X(0));
                    }
                    return arrayList2;
                } finally {
                }
            case 9:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT id FROM song WHERE addedAt IS NOT NULL");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(rm7VarZ0.X(0));
                    }
                    return arrayList3;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((jn) obj).getClass();
                return new pj1(qf2.c(rw.h0(220, 0, null, 6), 0.0f, 2), qf2.d(rw.h0(120, 0, null, 6), 0.0f, 2));
            case DictionaryEntry.READING /* 11 */:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                if (Build.VERSION.SDK_INT >= 31) {
                    z63Var.g(new gd0(null, z63Var.a() * 38.0f, z63Var.a() * 38.0f, 3));
                }
                z63Var.m(0.55f);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                nz7 nz7Var = (nz7) obj;
                nz7Var.getClass();
                nz7Var.b(R.string.perf_mode, null);
                nz7Var.b(R.string.perf_test, Integer.valueOf(R.string.perf_test_sub));
                return dj9Var;
            case 13:
                nz7 nz7Var2 = (nz7) obj;
                wl1.w(nz7Var2, R.string.perf_glass_blur, null, R.string.perf_glass_lens, null);
                nz7Var2.b(R.string.perf_lyric_blur, null);
                nz7Var2.b(R.string.perf_animated_covers, null);
                nz7Var2.b(R.string.perf_smooth_motion, null);
                nz7Var2.b(R.string.perf_high_refresh, null);
                nz7Var2.b(R.string.perf_images, null);
                nz7Var2.b(R.string.perf_prepare, Integer.valueOf(R.string.perf_prepare_sub));
                nz7Var2.b(R.string.perf_video, null);
                return dj9Var;
            case 14:
                bb6 bb6Var = (bb6) obj;
                bb6Var.getClass();
                e86 e86Var = hb6.a;
                bq bqVar = hb6.d;
                if (bqVar != null) {
                    rr5.Y(bqVar.b, null, null, new ys5(bqVar, bb6Var, hb6.a(), null, (byte) 3), 3);
                }
                return dj9Var;
            case 15:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                zonedDateTime.getClass();
                return Long.valueOf(zonedDateTime.toInstant().toEpochMilli());
            case 16:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case 17:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT * FROM speed_dial_pin ORDER BY createdAt DESC");
                try {
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "type");
                    int iD3 = d6.D(rm7VarZ0, "targetId");
                    int iD4 = d6.D(rm7VarZ0, "title");
                    int iD5 = d6.D(rm7VarZ0, "subtitle");
                    int iD6 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD7 = d6.D(rm7VarZ0, "explicit");
                    int iD8 = d6.D(rm7VarZ0, "createdAt");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(new nd6(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.X(iD3), rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5), rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6), ((int) rm7VarZ0.getLong(iD7)) != 0, rm7VarZ0.getLong(iD8)));
                    }
                    return arrayList4;
                } finally {
                }
            case 18:
                return dj9Var;
            case 19:
                yw2 yw2Var = (yw2) obj;
                return "'" + yw2Var.a() + "' " + yw2Var.b();
            case 20:
                g9 g9Var = (g9) obj;
                g9Var.getClass();
                if (tt3.o0(yf6.b.X.getValue(), d78.a)) {
                    rf6 rf6Var = rf6.a;
                    rf6.b(pf6.X);
                } else {
                    th6 th6Var2 = g9Var.c;
                    th6Var2.getClass();
                    th6.r(th6Var2, "auvalys.SLEEP_CANCEL", null, null, 6);
                }
                return dj9Var;
            case 21:
                ((g9) obj).getClass();
                rf6 rf6Var2 = rf6.a;
                rf6.b(pf6.Y);
                return dj9Var;
            case 22:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getCause();
            case 23:
                w86 w86Var = (w86) obj;
                um2.q(w86Var, 6.0f, 4.5f, 19.5f);
                w86Var.j(12.0f, 4.5f);
                w86Var.m(19.5f);
                w86Var.j(18.0f, 4.5f);
                w86Var.m(19.5f);
                w86Var.j(4.0f, 14.5f);
                fo0.x(w86Var, 8.0f, 10.0f, 8.5f, 14.0f);
                w86Var.j(16.0f, 12.5f);
                w86Var.f(20.0f);
                return dj9Var;
            case 24:
                gl3 gl3Var = (gl3) obj;
                gl3Var.getClass();
                zf6.a(gl3Var, new r46((byte) 27));
                nb8 nb8Var = new nb8(-72057594037927936L);
                ArrayList arrayList5 = new ArrayList(32);
                arrayList5.add(new d96(10.6f, 14.2f));
                arrayList5.add(new h96(1.4f, 1.4f, 0.0f, true, true, 2.8f, 0.0f));
                arrayList5.add(new h96(1.4f, 1.4f, 0.0f, true, true, -2.8f, 0.0f));
                arrayList5.add(z86.c);
                gl3.c(gl3Var, arrayList5, 0, nb8Var, null, 0.0f, 0, 0, 4.0f, 14336);
                return dj9Var;
            case 25:
                w86 w86Var2 = (w86) obj;
                um2.w(w86Var2, 6.0f, 4.0f, 18.0f);
                w86Var2.b(2.0f, 2.0f, false, true, 2.0f, 2.0f);
                w86Var2.m(18.0f);
                w86Var2.b(2.0f, 2.0f, false, true, -2.0f, 2.0f);
                w86Var2.f(6.0f);
                w86Var2.b(2.0f, 2.0f, false, true, -2.0f, -2.0f);
                w86Var2.m(6.0f);
                w86Var2.b(2.0f, 2.0f, false, true, 2.0f, -2.0f);
                w86Var2.c();
                w86Var2.j(9.0f, 8.0f);
                w86Var2.m(16.0f);
                w86Var2.j(15.0f, 8.0f);
                w86Var2.m(16.0f);
                w86Var2.j(7.6f, 13.0f);
                w86Var2.f(10.4f);
                w86Var2.j(13.6f, 10.5f);
                w86Var2.f(16.4f);
                return dj9Var;
            case 26:
                w86 w86Var3 = (w86) obj;
                w86Var3.getClass();
                w86Var3.j(19.5f, 14.6f);
                w86Var3.a(7.8f, 7.8f, false, true, 9.4f, 4.5f);
                w86Var3.a(7.8f, 7.8f, true, false, 19.5f, 14.6f);
                w86Var3.c();
                return dj9Var;
            case 27:
                w86 w86Var4 = (w86) obj;
                w86Var4.getClass();
                w86Var4.j(4.6f, 16.8f);
                w86Var4.a(8.0f, 8.0f, true, true, 19.4f, 16.8f);
                w86Var4.j(12.0f, 14.0f);
                w86Var4.h(15.8f, 9.2f);
                return dj9Var;
            case 28:
                w86 w86Var5 = (w86) obj;
                w86Var5.getClass();
                w86Var5.j(3.5f, 14.0f);
                w86Var5.d(5.5f, 14.0f, 5.5f, 9.0f, 7.5f, 9.0f);
                w86Var5.d(9.5f, 9.0f, 9.5f, 17.0f, 11.5f, 17.0f);
                w86Var5.d(13.5f, 17.0f, 13.5f, 12.0f, 15.5f, 12.0f);
                w86Var5.j(18.5f, 3.8f);
                w86Var5.m(8.2f);
                w86Var5.j(16.3f, 6.0f);
                w86Var5.f(20.7f);
                return dj9Var;
            default:
                nz7 nz7Var3 = (nz7) obj;
                nz7Var3.getClass();
                nz7Var3.a(Integer.valueOf(R.string.settings_sec_audio), new vg6(b5));
                nz7Var3.a(Integer.valueOf(R.string.output_section), new vg6(b4));
                nz7Var3.a(Integer.valueOf(R.string.playback_group_queue), new vg6(b2));
                nz7Var3.a(Integer.valueOf(R.string.playback_group_sleep), new vg6(b3));
                nz7Var3.a(Integer.valueOf(R.string.playback_alarm_group), new vg6((byte) 4));
                nz7Var3.a(Integer.valueOf(R.string.playback_group_misc), new vg6((byte) 5));
                return dj9Var;
        }
    }

    public /* synthetic */ r46(byte b) {
        this.X = b;
    }
}
