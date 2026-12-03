package defpackage;

import android.app.Application;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.lyrics.share.ShareVideoActivity;
import com.auvalys.music.feature.recognition.RecognitionActivity;
import com.auvalys.music.feature.sync.SyncLinkActivity;
import com.auvalys.music.feature.widget.WidgetSettingsActivity;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ir6 extends h23 implements f13 {
    public final /* synthetic */ byte l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ir6(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.l0 = b;
    }

    @Override // defpackage.f13
    public final Object a() throws Exception {
        byte b = this.l0;
        hp6 hp6Var = hp6.a;
        iq8 iq8Var = iq8.Y;
        i09 i09Var = i09.a;
        iq8 iq8Var2 = iq8.X;
        byte b2 = 1;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        Object obj = this.Y;
        switch (b) {
            case 0:
                it6 it6Var = (it6) obj;
                yi8 yi8Var = it6Var.D;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                fs6 fs6Var = it6Var.C;
                if (fs6Var != null) {
                    fs6Var.a();
                }
                it6Var.C = null;
                it6Var.d0(hp6Var);
                it6Var.Y();
                return dj9Var;
            case 1:
                it6 it6Var2 = (it6) obj;
                it6Var2.x.setValue(Boolean.valueOf(!((Boolean) it6Var2.x.getValue()).booleanValue()));
                it6Var2.Y();
                return dj9Var;
            case 2:
                it6 it6Var3 = (it6) obj;
                yi8 yi8Var2 = it6Var3.D;
                if (yi8Var2 != null) {
                    yi8Var2.j(null);
                }
                fs6 fs6Var2 = it6Var3.C;
                if (fs6Var2 != null) {
                    fs6Var2.a();
                }
                it6Var3.C = null;
                it6Var3.d0(hp6Var);
                it6Var3.Y();
                return dj9Var;
            case 3:
                ((RecognitionActivity) obj).finish();
                return dj9Var;
            case 4:
                ((RecognitionActivity) obj).finish();
                return dj9Var;
            case 5:
                ((xa7) obj).a();
                return dj9Var;
            case 6:
                lj7 lj7Var = (lj7) obj;
                ck1 ck1Var = lj7Var.a;
                if (ck1Var == null) {
                    tt3.N0("coroutineScope");
                    throw null;
                }
                r55.B(ck1Var, null);
                lj7Var.e();
                ro2 ro2Var = lj7Var.e;
                if (ro2Var == null) {
                    tt3.N0("connectionManager");
                    throw null;
                }
                ((hh1) ro2Var.g).close();
                bs8 bs8Var = (bs8) ro2Var.h;
                if (bs8Var != null) {
                    bs8Var.close();
                }
                return dj9Var;
            case 7:
                ((tr7) obj).f();
                return dj9Var;
            case 8:
                ((ShareVideoActivity) obj).finish();
                return dj9Var;
            case 9:
                a28 a28Var = (a28) obj;
                if (((iq8) a28Var.s.getValue()) != iq8Var) {
                    el2 el2Var = a28Var.z;
                    if (el2Var != null) {
                        el2Var.V(false);
                    }
                    a28Var.y.setValue(Boolean.FALSE);
                    Application application = a28Var.b;
                    ct9 ct9VarJ = a28Var.j();
                    float f = a28Var.w;
                    a28Var.k(iq8Var);
                    a28Var.t.i(0.0f);
                    rr5.Y(eh9.l0(a28Var), null, null, new dq7(a28Var, ct9VarJ, application, f, null), 3);
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((a28) obj).m();
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                a28 a28Var2 = (a28) obj;
                Application application2 = a28Var2.b;
                b86 b86Var = a28Var2.x;
                if (((iq8) a28Var2.s.getValue()) != iq8Var) {
                    el2 el2Var2 = a28Var2.z;
                    if (el2Var2 != null) {
                        el2Var2.V(false);
                    }
                    a28Var2.y.setValue(Boolean.FALSE);
                    d31 d31VarE = a28Var2.e();
                    File file = new File(d6.a0(application2), fo0.p(System.currentTimeMillis(), "auvalys_video_", ".mp4"));
                    bq bqVar = a28Var2.c;
                    ct9 ct9VarJ2 = a28Var2.j();
                    String str = a28Var2.e.a;
                    e86 e86Var = hb6.a;
                    boolean z = ((Number) (!hb6.a().i ? new g76(720, 1280) : new g76(1080, 1920)).X).intValue() < 1080;
                    n18 n18Var = a28Var2.g().b;
                    n18Var.getClass();
                    go0 go0Var = new go0(application2, bqVar, ct9VarJ2, str, d31VarE, file, new x18(a28Var2, b2), new u18(a28Var2, (byte) 4), n18Var.a(z ? 720 : 1080));
                    a28Var2.C = go0Var;
                    a28Var2.t.i(0.0f);
                    a28Var2.k(iq8Var);
                    try {
                        go0Var.k();
                        rr5.Y(eh9.l0(a28Var2), null, null, new ub7((Object) a28Var2, (Object) go0Var, (ek1) null, (byte) 10), 3);
                    } catch (RuntimeException e) {
                        Log.w("AuvalysVideo", "export could not start", e);
                        a28Var2.k(iq8Var2);
                        b86Var.i(b86Var.h() + 1);
                    }
                }
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                a28 a28Var3 = (a28) obj;
                go0 go0Var2 = a28Var3.C;
                if (go0Var2 != null) {
                    as9 as9Var = (as9) go0Var2.k;
                    if (as9Var != null) {
                        try {
                            zd9 zd9Var = as9Var.g;
                            if (zd9Var != null) {
                                zd9Var.b();
                            }
                        } catch (Throwable unused) {
                        }
                        as9Var.g = null;
                        try {
                            as9Var.c.d.a();
                        } catch (Throwable unused2) {
                        }
                        as9Var.d.delete();
                    }
                    go0Var2.k = null;
                }
                a28Var3.C = null;
                a28Var3.k(iq8Var2);
                return dj9Var;
            case 13:
                a28 a28Var4 = (a28) obj;
                a28Var4.getClass();
                a28Var4.k(iq8Var2);
                return dj9Var;
            case 14:
                ((a28) obj).m();
                return dj9Var;
            case 15:
                vu4 vu4Var = (vu4) obj;
                vu4Var.c.setValue(lu4.a);
                rr5.Y(vu4Var.a, null, null, new i53(vu4Var, ek1Var, (byte) 19), 3);
                return dj9Var;
            case 16:
                ((SyncLinkActivity) obj).finish();
                return dj9Var;
            case 17:
                ((SyncLinkActivity) obj).finish();
                return dj9Var;
            case 18:
                ((iv8) obj).d();
                return dj9Var;
            case 19:
                iv8 iv8Var = (iv8) obj;
                sj8 sj8Var = iv8Var.c;
                qv8 qv8Var = (qv8) sj8Var.getValue();
                if (!(qv8Var instanceof pv8) || ((pv8) qv8Var).a.ordinal() < 5) {
                    yi8 yi8Var3 = iv8Var.f;
                    if (yi8Var3 != null) {
                        yi8Var3.j(null);
                    }
                    iv8Var.a();
                    sj8Var.n(null, ov8.a);
                }
                return dj9Var;
            case 20:
                o09 o09Var = (o09) obj;
                o09Var.f(i09Var);
                o09Var.e(null);
                return dj9Var;
            case 21:
                o09 o09Var2 = (o09) obj;
                j09 j09Var = (j09) o09Var2.e.getValue();
                ek1 ek1Var2 = null;
                h09 h09Var = j09Var instanceof h09 ? (h09) j09Var : null;
                if (h09Var != null) {
                    mu8 mu8Var = new mu8((byte) 14);
                    sv svVar = new sv(o09Var2, h09Var, ek1Var2, (byte) 7);
                    if (!o09Var2.a()) {
                        o09Var2.d(true);
                        rr5.Y(o09Var2.b, null, null, new qo8(svVar, o09Var2, mu8Var, ek1Var2, (byte) 4), 3);
                    }
                }
                return dj9Var;
            case 22:
                o09 o09Var3 = (o09) obj;
                o09Var3.f(i09Var);
                o09Var3.e(null);
                return dj9Var;
            default:
                ((WidgetSettingsActivity) obj).finish();
                return dj9Var;
        }
    }
}
