package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z80 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ z80(aj0 aj0Var, Context context, yz7 yz7Var, pj8 pj8Var, pj8 pj8Var2, pj8 pj8Var3, pj8 pj8Var4) {
        this.X = (byte) 2;
        this.Z = aj0Var;
        this.Y = context;
        this.h0 = yz7Var;
        this.i0 = pj8Var;
        this.j0 = pj8Var2;
        this.k0 = pj8Var3;
        this.l0 = pj8Var4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        final byte b;
        boolean z;
        int i;
        String strJ;
        byte b2 = this.X;
        zh0 zh0Var = kf1.a;
        final byte b3 = 1;
        final byte b4 = 2;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        Object obj7 = this.h0;
        Object obj8 = this.Z;
        Object obj9 = this.Y;
        switch (b2) {
            case 0:
                final Context context = (Context) obj9;
                final u55 u55Var = (u55) obj8;
                final u55 u55Var2 = (u55) obj7;
                final u55 u55Var3 = (u55) obj6;
                final u55 u55Var4 = (u55) obj5;
                final u55 u55Var5 = (u55) obj4;
                wp7 wp7Var = (wp7) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    hl3 hl3VarK = l80.K(null, "cloud_upload");
                    b90 b90VarA = c90.a();
                    b90 b90Var = b90.X;
                    boolean z2 = b90VarA == b90Var;
                    boolean zI = b33Var.i(context) | b33Var.i(u55Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        b = 0;
                        objP = new f13() { // from class: x80
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b;
                                Context context2 = context;
                                u55 u55Var6 = u55Var;
                                dj9 dj9Var2 = dj9.a;
                                switch (b5) {
                                    case 0:
                                        try {
                                            u55Var6.T("Auvalys_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(new Date()) + ".backup");
                                            break;
                                        } catch (Exception unused) {
                                            Handler handler = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 1:
                                        try {
                                            u55Var6.T(new String[]{"application/octet-stream", "application/zip", "application/x-zip-compressed", "*/*"});
                                            break;
                                        } catch (Exception unused2) {
                                            Handler handler2 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 2:
                                        try {
                                            u55Var6.T(new String[]{"*/*"});
                                            break;
                                        } catch (Exception unused3) {
                                            Handler handler3 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 3:
                                        try {
                                            u55Var6.T(new String[]{"audio/x-mpegurl", "audio/mpegurl", "application/vnd.apple.mpegurl", "audio/*"});
                                            break;
                                        } catch (Exception unused4) {
                                            Handler handler4 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    default:
                                        try {
                                            u55Var6.T(new String[]{"text/csv", "text/comma-separated-values", "application/csv", "text/plain"});
                                            break;
                                        } catch (Exception unused5) {
                                            Handler handler5 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                }
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP);
                    } else {
                        b = 0;
                    }
                    am7.a(R.string.backup_backup, null, hl3VarK, z2, null, null, (f13) objP, b33Var, 0, 234);
                    hl3 hl3VarK2 = l80.K(null, "restore");
                    b90 b90VarA2 = c90.a();
                    p10 p10Var = p10.a;
                    boolean z3 = (b90VarA2 == b90Var && tt3.o0(v10.c(), p10Var)) ? 1 : b;
                    boolean zI2 = b33Var.i(context) | b33Var.i(u55Var2);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new f13() { // from class: x80
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b3;
                                Context context2 = context;
                                u55 u55Var6 = u55Var2;
                                dj9 dj9Var2 = dj9.a;
                                switch (b5) {
                                    case 0:
                                        try {
                                            u55Var6.T("Auvalys_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(new Date()) + ".backup");
                                            break;
                                        } catch (Exception unused) {
                                            Handler handler = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 1:
                                        try {
                                            u55Var6.T(new String[]{"application/octet-stream", "application/zip", "application/x-zip-compressed", "*/*"});
                                            break;
                                        } catch (Exception unused2) {
                                            Handler handler2 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 2:
                                        try {
                                            u55Var6.T(new String[]{"*/*"});
                                            break;
                                        } catch (Exception unused3) {
                                            Handler handler3 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 3:
                                        try {
                                            u55Var6.T(new String[]{"audio/x-mpegurl", "audio/mpegurl", "application/vnd.apple.mpegurl", "audio/*"});
                                            break;
                                        } catch (Exception unused4) {
                                            Handler handler4 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    default:
                                        try {
                                            u55Var6.T(new String[]{"text/csv", "text/comma-separated-values", "application/csv", "text/plain"});
                                            break;
                                        } catch (Exception unused5) {
                                            Handler handler5 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                }
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP2);
                    }
                    am7.a(R.string.backup_restore, null, hl3VarK2, z3, null, null, (f13) objP2, b33Var, 0, 234);
                    hl3 hl3VarK3 = l80.K(null, "database");
                    boolean z4 = c90.a() == b90Var && tt3.o0(v10.c(), p10Var);
                    boolean zI3 = b33Var.i(context) | b33Var.i(u55Var3);
                    Object objP3 = b33Var.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new f13() { // from class: x80
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b4;
                                Context context2 = context;
                                u55 u55Var6 = u55Var3;
                                dj9 dj9Var2 = dj9.a;
                                switch (b5) {
                                    case 0:
                                        try {
                                            u55Var6.T("Auvalys_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(new Date()) + ".backup");
                                            break;
                                        } catch (Exception unused) {
                                            Handler handler = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 1:
                                        try {
                                            u55Var6.T(new String[]{"application/octet-stream", "application/zip", "application/x-zip-compressed", "*/*"});
                                            break;
                                        } catch (Exception unused2) {
                                            Handler handler2 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 2:
                                        try {
                                            u55Var6.T(new String[]{"*/*"});
                                            break;
                                        } catch (Exception unused3) {
                                            Handler handler3 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 3:
                                        try {
                                            u55Var6.T(new String[]{"audio/x-mpegurl", "audio/mpegurl", "application/vnd.apple.mpegurl", "audio/*"});
                                            break;
                                        } catch (Exception unused4) {
                                            Handler handler4 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    default:
                                        try {
                                            u55Var6.T(new String[]{"text/csv", "text/comma-separated-values", "application/csv", "text/plain"});
                                            break;
                                        } catch (Exception unused5) {
                                            Handler handler5 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                }
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP3);
                    }
                    am7.a(R.string.migrate_row, null, hl3VarK3, z4, null, null, (f13) objP3, b33Var, 0, 234);
                    hl3 hl3VarK4 = l80.K(null, "playlist_add");
                    e86 e86Var = bo3.a;
                    yn3 yn3Var = (yn3) e86Var.getValue();
                    un3 un3Var = un3.a;
                    boolean zO0 = tt3.o0(yn3Var, un3Var);
                    boolean zI4 = b33Var.i(context) | b33Var.i(u55Var4);
                    Object objP4 = b33Var.P();
                    if (zI4 || objP4 == zh0Var) {
                        final byte b5 = 3;
                        objP4 = new f13() { // from class: x80
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b52 = b5;
                                Context context2 = context;
                                u55 u55Var6 = u55Var4;
                                dj9 dj9Var2 = dj9.a;
                                switch (b52) {
                                    case 0:
                                        try {
                                            u55Var6.T("Auvalys_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(new Date()) + ".backup");
                                            break;
                                        } catch (Exception unused) {
                                            Handler handler = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 1:
                                        try {
                                            u55Var6.T(new String[]{"application/octet-stream", "application/zip", "application/x-zip-compressed", "*/*"});
                                            break;
                                        } catch (Exception unused2) {
                                            Handler handler2 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 2:
                                        try {
                                            u55Var6.T(new String[]{"*/*"});
                                            break;
                                        } catch (Exception unused3) {
                                            Handler handler3 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 3:
                                        try {
                                            u55Var6.T(new String[]{"audio/x-mpegurl", "audio/mpegurl", "application/vnd.apple.mpegurl", "audio/*"});
                                            break;
                                        } catch (Exception unused4) {
                                            Handler handler4 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    default:
                                        try {
                                            u55Var6.T(new String[]{"text/csv", "text/comma-separated-values", "application/csv", "text/plain"});
                                            break;
                                        } catch (Exception unused5) {
                                            Handler handler5 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                }
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP4);
                    }
                    am7.a(R.string.backup_import_m3u, null, hl3VarK4, zO0, null, null, (f13) objP4, b33Var, 0, 234);
                    hl3 hl3VarK5 = l80.K(null, "playlist_add");
                    boolean zO02 = tt3.o0((yn3) e86Var.getValue(), un3Var);
                    boolean zI5 = b33Var.i(context) | b33Var.i(u55Var5);
                    Object objP5 = b33Var.P();
                    if (zI5 || objP5 == zh0Var) {
                        final byte b6 = 4;
                        objP5 = new f13() { // from class: x80
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b52 = b6;
                                Context context2 = context;
                                u55 u55Var6 = u55Var5;
                                dj9 dj9Var2 = dj9.a;
                                switch (b52) {
                                    case 0:
                                        try {
                                            u55Var6.T("Auvalys_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(new Date()) + ".backup");
                                            break;
                                        } catch (Exception unused) {
                                            Handler handler = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 1:
                                        try {
                                            u55Var6.T(new String[]{"application/octet-stream", "application/zip", "application/x-zip-compressed", "*/*"});
                                            break;
                                        } catch (Exception unused2) {
                                            Handler handler2 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 2:
                                        try {
                                            u55Var6.T(new String[]{"*/*"});
                                            break;
                                        } catch (Exception unused3) {
                                            Handler handler3 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    case 3:
                                        try {
                                            u55Var6.T(new String[]{"audio/x-mpegurl", "audio/mpegurl", "application/vnd.apple.mpegurl", "audio/*"});
                                            break;
                                        } catch (Exception unused4) {
                                            Handler handler4 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                    default:
                                        try {
                                            u55Var6.T(new String[]{"text/csv", "text/comma-separated-values", "application/csv", "text/plain"});
                                            break;
                                        } catch (Exception unused5) {
                                            Handler handler5 = io5.a;
                                            io5.a(context2, R.string.backup_no_picker, new Object[0], false);
                                            break;
                                        }
                                }
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP5);
                    }
                    am7.a(R.string.backup_import_csv, null, hl3VarK5, zO02, null, null, (f13) objP5, b33Var, 0, 234);
                    m52.b(wp7Var.e, b33Var, 6);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                q42.g((List) obj9, (String) obj8, (String) obj7, (String) obj6, (h13) obj5, (h13) obj4, (f13) obj3, (lf1) obj, o42.t0(1597441));
                break;
            case 2:
                aj0 aj0Var = (aj0) obj8;
                Context context2 = (Context) obj9;
                yz7 yz7Var = (yz7) obj7;
                pj8 pj8Var = (pj8) obj6;
                pj8 pj8Var2 = (pj8) obj5;
                pj8 pj8Var3 = (pj8) obj4;
                pj8 pj8Var4 = (pj8) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    am7.m(aj0Var, dg6.K, R.string.hifi_title, Integer.valueOf(R.string.hifi_subtitle), l80.Z(), false, false, null, false, null, b33Var2, 0, 8160);
                    if (((Boolean) pj8Var.getValue()).booleanValue()) {
                        b33Var2.b0(-457244477);
                        xg6.a(aj0Var, dg6.L, R.string.playback_quality_wifi, l80.K(null, "wifi"), b33Var2, 0);
                        xg6.a(aj0Var, dg6.M, R.string.playback_quality_mobile, l80.S("bitrate"), b33Var2, 0);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(-456989037);
                        xg6.c(aj0Var, dg6.b, R.string.playback_quality_wifi, l80.K(null, "wifi"), b33Var2, 0);
                        xg6.c(aj0Var, dg6.c, R.string.playback_quality_mobile, l80.S("bitrate"), b33Var2, 0);
                        b33Var2.q(false);
                    }
                    xg6.c(aj0Var, dg6.d, R.string.playback_quality_download, l80.K(null, "download"), b33Var2, 0);
                    am7.m(aj0Var, dg6.e, R.string.playback_data_saver, Integer.valueOf(R.string.playback_data_saver_desc), l80.K(null, "drive"), false, false, null, false, null, b33Var2, 0, 8160);
                    b33 b33Var3 = b33Var2;
                    if (((Boolean) pj8Var2.getValue()).booleanValue()) {
                        b33Var3.b0(955106256);
                        am7.m(aj0Var, dg6.f, R.string.playback_data_saver_mobile, null, l80.K(null, "wifi"), false, false, null, false, null, b33Var3, 0, 8168);
                        b33Var3 = b33Var3;
                        z = false;
                    } else {
                        z = false;
                        b33Var3.b0(-456372385);
                    }
                    b33Var3.q(z);
                    b33 b33Var4 = b33Var3;
                    am7.m(aj0Var, xd8.d, R.string.sound_normalization, null, l80.Z(), false, false, null, false, null, b33Var4, 0, 8168);
                    b33 b33Var5 = b33Var4;
                    if (((Boolean) pj8Var3.getValue()).booleanValue()) {
                        b33Var5.b0(-456222872);
                        am7.c(aj0Var, xd8.f, R.string.sound_loudness_level, rz4.i0, new rf4((byte) 23), l80.Z(), false, true, null, null, b33Var5, 100663296, 3776);
                        i = 0;
                        am7.m(aj0Var, xd8.e, R.string.sound_normalization_off_speaker, null, l80.K(null, "phone"), false, false, null, false, null, b33Var5, 0, 8168);
                        b33Var5 = b33Var5;
                        b33Var5.q(false);
                    } else {
                        i = 0;
                        b33Var5.b0(-455893249);
                        b33Var5.q(false);
                    }
                    b33 b33Var6 = b33Var5;
                    am7.m(aj0Var, xd8.g, R.string.sound_skip_silence, null, l80.K(null, "fast_forward"), false, false, null, false, null, b33Var6, i, 8168);
                    am7.m(aj0Var, dg6.g, R.string.playback_crossfade, null, l80.K(null, "linear_scale"), false, false, null, false, null, b33Var6, i, 8168);
                    b33 b33Var7 = b33Var6;
                    if (((Boolean) pj8Var4.getValue()).booleanValue()) {
                        b33Var7.b0(-455628323);
                        du6 du6Var = dg6.h;
                        x31 x31Var = new x31(1.0f, 15.0f);
                        boolean zI6 = b33Var7.i(context2);
                        Object objP6 = b33Var7.P();
                        if (zI6 || objP6 == zh0Var) {
                            objP6 = new o40(context2, b4);
                            b33Var7.k0(objP6);
                        }
                        am7.l(aj0Var, du6Var, x31Var, 13, (h13) objP6, l80.K(null, "timer"), false, b33Var7, 24576);
                        am7.m(aj0Var, dg6.i, R.string.playback_crossfade_skip_gapless, Integer.valueOf(R.string.playback_crossfade_skip_gapless_desc), l80.K(null, "album"), false, false, null, false, null, b33Var7, i, 8160);
                        b33Var7 = b33Var7;
                        b33Var7.q(false);
                    } else {
                        b33Var7.b0(-455072865);
                        b33Var7.q(false);
                    }
                    hl3 hl3VarK6 = l80.K(null, "equalizer");
                    boolean zI7 = b33Var7.i(yz7Var);
                    Object objP7 = b33Var7.P();
                    if (zI7 || objP7 == zh0Var) {
                        objP7 = new s(yz7Var, (byte) 5);
                        b33Var7.k0(objP7);
                    }
                    am7.a(R.string.settings_equalizer_row, null, hl3VarK6, false, null, null, (f13) objP7, b33Var7, 0, 250);
                    break;
                }
            case 3:
                Set set = (Set) obj8;
                List list = (List) obj7;
                f13 f13Var = (f13) obj6;
                bq bqVar = (bq) obj5;
                Context context3 = (Context) obj9;
                String str = (String) obj4;
                zq5 zq5Var = (zq5) obj3;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var8 = (b33) lf1Var3;
                if (!b33Var8.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var8.V();
                    break;
                } else {
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var8, 0);
                    int iHashCode = Long.hashCode(b33Var8.U);
                    sb6 sb6VarM = b33Var8.m();
                    il5 il5Var = il5.b;
                    ll5 ll5VarB = bi1.B(b33Var8, il5Var);
                    ff1.l.getClass();
                    b33Var8.e0();
                    if (b33Var8.T) {
                        b33Var8.l(p74.W0);
                    } else {
                        b33Var8.n0();
                    }
                    nl8.B(b33Var8, t.O0, ka1VarA);
                    nl8.B(b33Var8, t.N0, sb6VarM);
                    nl8.B(b33Var8, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var8);
                    nl8.B(b33Var8, t.M0, ll5VarB);
                    if (set.size() == 1 && list.size() == 1) {
                        strJ = um2.h(b33Var8, -478318049, R.string.playlists_duplicate_one, b33Var8, false);
                    } else {
                        b33Var8.b0(-478316313);
                        strJ = un9.j(R.string.playlists_duplicate_n, new Object[]{Integer.valueOf(set.size())}, b33Var8);
                        b33Var8.q(false);
                    }
                    z69.b(strJ, null, ((k76) b33Var8.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var8.k(i89.b)).d, b33Var8, 0, 0, 131066);
                    d6.j(b33Var8, l68.h(il5Var, 12.0f));
                    if (list.size() > set.size()) {
                        b33Var8.b0(-1942646389);
                        boolean zI8 = b33Var8.i(bqVar) | b33Var8.i(context3) | b33Var8.g(f13Var) | b33Var8.g(str) | b33Var8.i(list);
                        Object objP8 = b33Var8.P();
                        if (zI8 || objP8 == zh0Var) {
                            yj6 yj6Var = new yj6(str, list, zq5Var, bqVar, f13Var, context3, (byte) 1);
                            b33Var8.k0(yj6Var);
                            objP8 = yj6Var;
                        }
                        eh9.K((f13) objP8, null, false, null, null, null, st3.e, b33Var8, 805306368, 510);
                        b33Var8.q(false);
                    } else {
                        b33Var8.b0(-1942361933);
                        b33Var8.q(false);
                    }
                    b33Var8.q(true);
                    break;
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                ps7.l((String) obj9, (h13) obj8, (f13) obj7, (f13) obj6, (f13) obj5, (kv2) obj4, (h13) obj3, (lf1) obj, o42.t0(1769473));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ps7.u((tr7) obj9, (ny3) obj8, (x46) obj7, (wp7) obj3, (f13) obj6, (h13) obj5, (h13) obj4, (lf1) obj, o42.t0(4105));
                break;
            default:
                zq5 zq5Var2 = (zq5) obj9;
                im1 im1Var = (im1) obj8;
                zq5 zq5Var3 = (zq5) obj7;
                zq5 zq5Var4 = (zq5) obj6;
                zq5 zq5Var5 = (zq5) obj5;
                b86 b86Var = (b86) obj4;
                zq5 zq5Var6 = (zq5) obj3;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var9 = (b33) lf1Var4;
                if (!b33Var9.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var9.V();
                    break;
                } else {
                    String strI = un9.i(R.string.poster_se_restore_original, b33Var9);
                    boolean zG = b33Var9.g(zq5Var2) | b33Var9.i(im1Var) | b33Var9.g(zq5Var3);
                    Object objP9 = b33Var9.P();
                    if (zG || objP9 == zh0Var) {
                        u01 u01Var = new u01(zq5Var2, zq5Var4, im1Var, zq5Var5, b86Var, zq5Var6, zq5Var3);
                        b33Var9.k0(u01Var);
                        objP9 = u01Var;
                    }
                    f72.n(strI, null, false, false, null, (f13) objP9, b33Var9, 0, 30);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ z80(tr7 tr7Var, ny3 ny3Var, x46 x46Var, wp7 wp7Var, f13 f13Var, h13 h13Var, h13 h13Var2, int i) {
        this.X = (byte) 5;
        this.Y = tr7Var;
        this.Z = ny3Var;
        this.h0 = x46Var;
        this.l0 = wp7Var;
        this.i0 = f13Var;
        this.j0 = h13Var;
        this.k0 = h13Var2;
    }

    public /* synthetic */ z80(Object obj, Object obj2, Object obj3, Object obj4, w13 w13Var, Object obj5, w13 w13Var2, int i, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = w13Var;
        this.k0 = obj5;
        this.l0 = w13Var2;
    }

    public /* synthetic */ z80(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
        this.k0 = obj6;
        this.l0 = obj7;
    }

    public /* synthetic */ z80(Set set, List list, f13 f13Var, bq bqVar, Context context, String str, zq5 zq5Var) {
        this.X = (byte) 3;
        this.Z = set;
        this.h0 = list;
        this.i0 = f13Var;
        this.j0 = bqVar;
        this.Y = context;
        this.k0 = str;
        this.l0 = zq5Var;
    }
}
