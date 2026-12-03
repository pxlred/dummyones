package defpackage;

import android.media.MediaCodecInfo;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc implements lp1, cl4, bl4, vv1, gn2, ab5, lb5, re5, ui1, pf5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ tc(boolean z, ey7 ey7Var, Bundle bundle) {
        this.X = (byte) 23;
        this.Z = ey7Var;
        this.Y = bundle;
    }

    @Override // defpackage.re5
    public void a(md5 md5Var) {
        byte b = this.X;
        Object obj = this.Y;
        se5 se5Var = (se5) this.Z;
        switch (b) {
            case 20:
                ((ib1) obj).g(se5Var.g.t);
                break;
            default:
                String str = ((pb5) obj).X;
                if (TextUtils.isEmpty(str)) {
                    r55.p0("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    jj6 jj6Var = se5Var.g.t;
                    if (jj6Var.Q0(17)) {
                        la9 la9VarV0 = jj6Var.v0();
                        ka9 ka9Var = new ka9();
                        for (int i = 0; i < la9VarV0.o(); i++) {
                            if (TextUtils.equals(la9VarV0.m(i, ka9Var, 0L).b.a, str)) {
                                jj6Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        r55.p0("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 22:
                rf5 rf5Var = (rf5) obj3;
                bd9 bd9VarB = (bd9) obj2;
                jj6 jj6Var = (jj6) obj;
                im3 im3Var = bd9VarB.H;
                if (!im3Var.isEmpty()) {
                    ad9 ad9VarC = bd9VarB.a().c();
                    jj9 jj9VarH = im3Var.values().iterator();
                    while (jj9VarH.hasNext()) {
                        xc9 xc9Var = (xc9) jj9VarH.next();
                        sc9 sc9Var = (sc9) rf5Var.j.l0.get(xc9Var.a.b);
                        if (sc9Var == null || xc9Var.a.a != sc9Var.a) {
                            ad9VarC.a(xc9Var);
                        } else {
                            ad9VarC.a(new xc9(sc9Var, xc9Var.b));
                        }
                    }
                    bd9VarB = ad9VarC.b();
                }
                jj6Var.N(bd9VarB);
                break;
            case 23:
            default:
                yy2 yy2Var = (yy2) obj3;
                ((zf5) obj).h(yy2Var.Y, (tf5) yy2Var.Z, (uc5) obj2);
                break;
            case 24:
                md5 md5Var = (md5) obj2;
                tc5 tc5Var = (tc5) ((rf5) obj3).g.get();
                if (tc5Var != null && !tc5Var.j()) {
                    tc5Var.g(md5Var, false);
                    break;
                }
                break;
            case 25:
                rf5 rf5Var2 = (rf5) obj3;
                Surface surface = (Surface) obj2;
                jj6 jj6Var2 = (jj6) obj;
                ((tc5) rf5Var2.g.get()).getClass();
                if (surface != null) {
                    qf5 qf5Var = new qf5(surface);
                    rf5Var2.m = qf5Var;
                    jj6Var2.R(qf5Var);
                    break;
                } else {
                    jj6Var2.R(null);
                    rf5Var2.m = null;
                    break;
                }
        }
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 5:
                ((ze) obj).j((ye) obj3, (uc5) obj2);
                break;
            case 6:
                ((ze) obj).h((ye) obj3, (j00) obj2);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                w30 w30Var = (w30) obj3;
                ((yd9) obj).a((yf1) w30Var.a, (td9) w30Var.d, (td9) obj2);
                break;
            case 15:
                ((lh6) obj).p(((Integer) obj2).intValue(), (fc5) obj3);
                break;
            default:
                ((lh6) obj).p(((Integer) obj2).intValue(), ((zh6) ((w30) obj3).a).s());
                break;
        }
    }

    @Override // defpackage.lb5
    public void c(db5 db5Var) {
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.X;
        Object obj = this.Y;
        Object obj2 = this.Z;
        switch (b) {
            case 18:
                db5Var.o1((zh6) obj2, (xh6) obj);
                break;
            default:
                fy7 fy7Var = (fy7) obj2;
                jh6 jh6Var = (jh6) obj;
                y95 y95Var = db5Var.a;
                if (db5Var.Q0()) {
                    boolean zEquals = Objects.equals(db5Var.x, jh6Var);
                    boolean zEquals2 = Objects.equals(db5Var.w, fy7Var);
                    if (!zEquals || !zEquals2) {
                        db5Var.w = fy7Var;
                        char c = 1;
                        if (zEquals) {
                            z = false;
                        } else {
                            db5Var.x = jh6Var;
                            jh6 jh6Var2 = db5Var.z;
                            jh6 jh6VarW0 = db5Var.W0(jh6Var, db5Var.y);
                            db5Var.z = jh6VarW0;
                            z = !jh6VarW0.equals(jh6Var2);
                        }
                        if (!zEquals2 || z) {
                            jd7 jd7Var = db5Var.u;
                            jd7 jd7Var2 = db5Var.v;
                            jd7 jd7VarU1 = db5.u1(db5Var.t, db5Var.s, fy7Var, db5Var.z, db5Var.I);
                            db5Var.u = jd7VarU1;
                            db5Var.v = db5.t1(jd7VarU1, db5Var.s, db5Var.I, fy7Var, db5Var.z, db5Var.g1());
                            z2 = !db5Var.u.equals(jd7Var);
                            z3 = !db5Var.v.equals(jd7Var2);
                        } else {
                            z2 = false;
                            z3 = false;
                        }
                        if (z) {
                            db5Var.i.g(13, new ga5(db5Var, c == true ? 1 : 0));
                        }
                        if (!zEquals2) {
                            y95Var.getClass();
                            w02.L(Looper.myLooper() == y95Var.e.getLooper());
                            y95Var.d.h();
                        }
                        if (z3) {
                            y95Var.getClass();
                            w02.L(Looper.myLooper() == y95Var.e.getLooper());
                            y95Var.d.getClass();
                        }
                        if (z2) {
                            y95Var.getClass();
                            w02.L(Looper.myLooper() == y95Var.e.getLooper());
                            y95Var.d.q();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        byte b = this.X;
        Object obj = this.Y;
        db5 db5Var = (db5) this.Z;
        switch (b) {
            case DictionaryEntry.READING /* 11 */:
                ArrayList arrayList = (ArrayList) obj;
                mb5 mb5Var = db5Var.c;
                cm3 cm3VarJ = fm3.j();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    cm3VarJ.c(((fc5) arrayList.get(i2)).c(db5Var.g1(), true));
                }
                ph3Var.I(mb5Var, i, new tg0(cm3VarJ.f()));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                cg6 cg6Var = (cg6) obj;
                mb5 mb5Var2 = db5Var.c;
                Bundle bundle = new Bundle();
                bundle.putFloat(cg6.e, cg6Var.a);
                bundle.putFloat(cg6.f, cg6Var.b);
                ph3Var.p0(mb5Var2, i, bundle);
                break;
            case 13:
                ph3Var.k0(db5Var.c, i, (Surface) obj);
                break;
            case 14:
                ph3Var.v0(db5Var.c, i, ((wc5) obj).c(db5Var.g1()));
                break;
            default:
                ph3Var.z(db5Var.c, i, ((bd9) obj).c());
                break;
        }
    }

    @Override // defpackage.vv1
    public int e(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.Z;
        v81 v81Var = (v81) this.Y;
        v81Var.getClass();
        return se2.h(mediaCodecInfo, str, v81Var) ? 0 : Integer.MAX_VALUE;
    }

    @Override // defpackage.gn2
    public dn2[] f() {
        cx1 cx1Var = (cx1) this.Z;
        jx2 jx2Var = (jx2) this.Y;
        return new dn2[]{cx1Var.c.k(jx2Var) ? new fr8(cx1Var.c.w(jx2Var)) : new bx1(jx2Var)};
    }

    @Override // defpackage.cl4
    public void g(Object obj, wq2 wq2Var) {
        ze zeVar = (ze) obj;
        zeVar.i((nh6) this.Y, new yq3(wq2Var, ((ku1) this.Z).i0));
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        byte b = this.X;
        Object obj = this.Y;
        Object obj2 = this.Z;
        switch (b) {
            case 23:
                return tc5Var.p(md5Var, (ey7) obj2, (Bundle) obj);
            case 24:
            case 25:
            default:
                return tc5Var.j() ? new tl3(new uy7(-100)) : ao9.Y((tk4) ((pf5) obj2).i(tc5Var, md5Var, i), new oo1(tc5Var, md5Var, (of5) obj, (byte) 6));
            case 26:
                return tc5Var.x(md5Var, (String) obj2, (hc5) obj);
            case 27:
                return tc5Var.j() ? new tl3(new uy7(-100)) : ao9.Y((tk4) ((pf5) obj2).i(tc5Var, md5Var, i), new oo1(tc5Var, md5Var, (df5) obj, (byte) 5));
        }
    }

    @Override // defpackage.lp1
    public int j(byte[] bArr) throws IOException {
        String str = (String) this.Z;
        String str2 = (String) this.Y;
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        uRLConnectionOpenConnection.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        try {
            httpURLConnection.setConnectTimeout(8000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setRequestProperty("User-Agent", str2);
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                outputStream.close();
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    InputStream inputStream = responseCode < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    if (inputStream != null) {
                        try {
                            inputStream.read(new byte[512]);
                            inputStream.close();
                        } finally {
                        }
                    }
                } catch (Exception unused) {
                }
                httpURLConnection.disconnect();
                return responseCode;
            } finally {
            }
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
    }

    public void k(nj4 nj4Var) {
        String str = (String) this.Z;
        zq5 zq5Var = (zq5) this.Y;
        nj4Var.getClass();
        ((h13) zq5Var.getValue()).b(new jk7(str));
    }

    public void l(d40 d40Var) {
        byte b = this.X;
        Object obj = this.Y;
        Object obj2 = this.Z;
        switch (b) {
            case 1:
                ((sj8) obj2).m(d40Var);
                ((zq5) obj).setValue(d40Var.e);
                break;
            default:
                yx1 yx1Var = (yx1) obj2;
                s23 s23Var = (((nt8) obj).c.a() && d40Var.d) ? s23.Z : s23.Y;
                x06 x06Var = yx1Var.X;
                v23.d(x06Var.a, true);
                v23.c(x06Var.c);
                if (x06Var.l != s23Var) {
                    x06Var.l = s23Var;
                    x06Var.l(x06Var.m);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tc(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }
}
