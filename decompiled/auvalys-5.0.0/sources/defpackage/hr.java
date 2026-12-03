package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.util.Size;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.textclassifier.TextClassifier;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hr extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hr(ek1 ek1Var, Object obj, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object s(Object obj) {
        ek1 ek1Var;
        ed1 ed1VarB;
        Object next;
        x32.R(obj);
        if (!((rl9) this.j0).h.b()) {
            qo0 qo0VarA = ((rl9) this.j0).a.a();
            nl9 nl9Var = ((rl9) this.j0).a;
            nl9Var.c.b = nl9Var.a();
            sq0 sq0Var = nl9Var.b;
            qo0 qo0VarA2 = nl9Var.a();
            synchronized (sq0Var.b) {
                try {
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "Camera graph updated from " + sq0Var.e + " to " + qo0VarA2);
                    }
                    dp0 dp0Var = sq0Var.g;
                    dp0 dp0Var2 = dp0.X;
                    ek1Var = null;
                    if (dp0Var != dp0Var2) {
                        sq0Var.c(dp0.Z, null);
                        sq0Var.c(dp0Var2, null);
                    }
                    sq0Var.e = qo0VarA2;
                    sq0Var.f = null;
                    sq0Var.g = dp0Var2;
                    sq0Var.h = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (qo0VarA.s0.b()) {
                k91.e("Cannot start ", qo0VarA, " after calling close()");
                return null;
            }
            Trace.beginSection(qo0VarA + "#start");
            StringBuilder sb = new StringBuilder("Starting ");
            sb.append(qo0VarA);
            Log.i("CXCP", sb.toString());
            g63 g63Var = qo0VarA.Y;
            g63Var.getClass();
            Log.d("CXCP", g63Var + " onGraphStarting");
            g63Var.d.m(l63.c);
            for (q63 q63Var : g63Var.c) {
                q63Var.a.b(q63Var.a(), l63.c);
            }
            nk0 nk0Var = qo0VarA.i0;
            synchronized (nk0Var.r) {
                nk0Var.e();
            }
            Trace.endSection();
            Map map = (Map) ((rl9) this.j0).a.f.getValue();
            rl9 rl9Var = (rl9) this.j0;
            ny7 ny7Var = (ny7) rl9Var.j.getValue();
            ly7 ly7VarA = ((ky7) ny7Var.d.getValue()).c() ? ny7Var.a() : null;
            if (ly7VarA != null) {
                List listUnmodifiableList = Collections.unmodifiableList(ly7VarA.g.a);
                listUnmodifiableList.getClass();
                List listB = ly7VarA.b();
                listB.getClass();
                Iterator it = listB.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (!listUnmodifiableList.contains((oz1) next)) {
                        break;
                    }
                }
                oz1 oz1Var = (oz1) next;
                if (oz1Var != null) {
                }
            }
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "Setting up Surfaces with UseCaseSurfaceManager");
            }
            if (((ky7) ((ny7) ((rl9) this.j0).j.getValue()).d.getValue()).c()) {
                qm9 qm9Var = (qm9) ((rl9) this.j0).i.getValue();
                qm9Var.getClass();
                ny7 ny7Var2 = (ny7) ((rl9) this.j0).j.getValue();
                ny7Var2.getClass();
                map.getClass();
                synchronized (qm9Var.e) {
                    try {
                        if (qm9Var.f != null) {
                            throw new IllegalStateException("Surfaces should only be set up once!");
                        }
                        if (qm9Var.i != null) {
                            throw new IllegalStateException("Surfaces being setup after stopped!");
                        }
                        if (qm9Var.h != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        Object value = ny7Var2.f.getValue();
                        value.getClass();
                        List list = (List) value;
                        try {
                            mj7.E0(list);
                            qz1 qz1VarV = rr5.v(qm9Var.a.a, null, new f81((Object) ny7Var2, (Object) qm9Var, (Object) list, (Object) map, (Object) qo0VarA, (ek1) null, (byte) 18), 3);
                            qz1VarV.n0(new kc(list, (byte) 7));
                            qm9Var.f = qz1VarV;
                            ed1VarB = qz1VarV;
                        } catch (nz1 e) {
                            if (o32.P(5, "CXCP")) {
                                Log.w("CXCP", "Failed to increment DeferrableSurfaces: Surfaces closed");
                            }
                            rr5.Y(qm9Var.a.a, null, null, new nj8(ny7Var2, e, ek1Var, (byte) 8), 3);
                            ed1VarB = l6a.b(Boolean.FALSE);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ed1VarB.n0(jk.q0);
            } else if (o32.P(6, "CXCP")) {
                Log.e("CXCP", "Unable to create capture session due to conflicting configurations");
            }
        } else if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "UseCaseCamera is closed before starting the CameraGraph, skipping setup.");
        }
        return dj9.a;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws IOException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 1:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 2:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 3:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 4:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 5:
                break;
            case 6:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 7:
                ((hr) o((ek1) obj2, (ks2) obj)).q(dj9Var);
                break;
            case 8:
                break;
            case 9:
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case DictionaryEntry.READING /* 11 */:
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                break;
            case 13:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 14:
                break;
            case 15:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 16:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 17:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 18:
                break;
            case 19:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 20:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 21:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            default:
                ((hr) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.j0;
        switch (b) {
            case 0:
                return new hr(obj2, ek1Var, (byte) 0);
            case 1:
                return new hr(obj2, ek1Var, (byte) 1);
            case 2:
                return new hr(obj2, ek1Var, (byte) 2);
            case 3:
                return new hr(obj2, ek1Var, (byte) 3);
            case 4:
                return new hr(ek1Var, obj2, (byte) 4);
            case 5:
                return new hr(obj2, ek1Var, (byte) 5);
            case 6:
                return new hr(obj2, ek1Var, (byte) 6);
            case 7:
                return new hr(obj2, ek1Var, (byte) 7);
            case 8:
                return new hr(obj2, ek1Var, (byte) 8);
            case 9:
                return new hr(obj2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new hr(obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new hr(obj2, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new hr(obj2, ek1Var, (byte) 12);
            case 13:
                return new hr(obj2, ek1Var, (byte) 13);
            case 14:
                return new hr(obj2, ek1Var, (byte) 14);
            case 15:
                return new hr(obj2, ek1Var, (byte) 15);
            case 16:
                return new hr(obj2, ek1Var, (byte) 16);
            case 17:
                return new hr(obj2, ek1Var, (byte) 17);
            case 18:
                return new hr(obj2, ek1Var, (byte) 18);
            case 19:
                return new hr(obj2, ek1Var, (byte) 19);
            case 20:
                return new hr(ek1Var, obj2, (byte) 20);
            case 21:
                return new hr(obj2, ek1Var, (byte) 21);
            default:
                return new hr(obj2, ek1Var, (byte) 22);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b5  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws IOException {
        Object tg7Var;
        Bitmap bitmap;
        Bitmap bitmapDecodeByteArray;
        byte[] embeddedPicture;
        jy7 jy7Var;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                pt5 pt5Var = (pt5) this.j0;
                pt5Var.b(false);
                pt5Var.e = 0.0f;
                pt5Var.f = 0.0f;
                return dj9.a;
            case 1:
                x32.R(obj);
                e86 e86Var = di3.a;
                gi3 gi3Var = (gi3) this.j0;
                gi3Var.getClass();
                di3.a.setValue(gi3Var);
                return dj9.a;
            case 2:
                x32.R(obj);
                mm0 mm0Var = (mm0) this.j0;
                synchronized (mm0Var.b) {
                    if (mm0Var.e.isEmpty() && mm0Var.d.isEmpty()) {
                        mm0Var.c = lm0.X;
                        try {
                            Trace.beginSection("onCameraSystemStopped");
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
                return dj9.a;
            case 3:
                x32.R(obj);
                nu0 nu0Var = (nu0) this.j0;
                int i = nu0.D;
                nu0Var.l(true);
                return dj9.a;
            case 4:
                x32.R(obj);
                am9 am9Var = ((xz1) this.j0).c;
                if (am9Var != null) {
                    am9Var.close();
                }
                return dj9.a;
            case 5:
                x32.R(obj);
                n32 n32Var = (n32) this.j0;
                synchronized (n32Var.l0) {
                    if (!n32Var.q0 || n32Var.r0) {
                        return dj9.a;
                    }
                    try {
                        n32Var.K();
                    } catch (IOException unused) {
                        n32Var.s0 = true;
                    }
                    try {
                        if (n32Var.n0 >= 2000) {
                            n32Var.b0();
                        }
                    } catch (IOException unused2) {
                        n32Var.t0 = true;
                        n32Var.o0 = new z67(new yc0());
                    }
                    return dj9.a;
                }
            case 6:
                x32.R(obj);
                ((zq5) this.j0).setValue(Boolean.FALSE);
                return dj9.a;
            case 7:
                x32.R(obj);
                ((gu3) this.j0).e.incrementAndGet();
                return dj9.a;
            case 8:
                x32.R(obj);
                hv4 hv4Var = (hv4) this.j0;
                Context context = hv4Var.a;
                Uri uri = hv4Var.b;
                e68 e68Var = hv4Var.c.b;
                v22 v22Var = e68Var.a;
                int i2 = v22Var instanceof t22 ? ((t22) v22Var).a : 512;
                v22 v22Var2 = e68Var.b;
                int iB = v62.B(Math.max(i2, v22Var2 instanceof t22 ? ((t22) v22Var2).a : 512), 96, 1024);
                if (Build.VERSION.SDK_INT < 29) {
                    bitmap = null;
                } else {
                    try {
                        tg7Var = context.getContentResolver().loadThumbnail(uri, new Size(iB, iB), null);
                    } catch (Throwable th2) {
                        tg7Var = new tg7(th2);
                    }
                    if (tg7Var instanceof tg7) {
                        tg7Var = null;
                    }
                    bitmap = (Bitmap) tg7Var;
                }
                if (bitmap == null) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(context, uri);
                            embeddedPicture = mediaMetadataRetriever.getEmbeddedPicture();
                        } catch (Throwable unused3) {
                            bitmapDecodeByteArray = null;
                            bitmap = bitmapDecodeByteArray;
                            if (bitmap == null) {
                            }
                            return new yj3(new jc0(bitmap), true, zr1.Z);
                        }
                    } catch (Exception unused4) {
                        mediaMetadataRetriever.release();
                        bitmapDecodeByteArray = null;
                        bitmap = bitmapDecodeByteArray;
                        if (bitmap == null) {
                        }
                        return new yj3(new jc0(bitmap), true, zr1.Z);
                    } catch (Throwable th3) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Throwable unused5) {
                        }
                        throw th3;
                    }
                    if (embeddedPicture == null) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Throwable unused6) {
                        }
                        bitmap = null;
                        if (bitmap == null) {
                            w57.q("no cover in ", uri);
                            return null;
                        }
                    } else {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length, options);
                        int i3 = 1;
                        while (true) {
                            int i4 = i3 * 2;
                            if (options.outWidth / i4 >= iB && options.outHeight / i4 >= iB) {
                                i3 = i4;
                            }
                        }
                        int length = embeddedPicture.length;
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i3;
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(embeddedPicture, 0, length, options2);
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Throwable unused7) {
                        }
                        bitmap = bitmapDecodeByteArray;
                        if (bitmap == null) {
                        }
                    }
                }
                return new yj3(new jc0(bitmap), true, zr1.Z);
            case 9:
                x32.R(obj);
                return Boolean.valueOf(!((File) this.j0).exists());
            case DictionaryEntry.BASE_FORM /* 10 */:
                x32.R(obj);
                fy4 fy4Var = fy4.a;
                zx4 zx4Var = (zx4) this.j0;
                try {
                    WebView webView = zx4Var.a;
                    FrameLayout frameLayout = zx4Var.b;
                    webView.stopLoading();
                    ViewParent parent = frameLayout.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(frameLayout);
                    }
                    frameLayout.removeAllViews();
                    zx4Var.a.destroy();
                } catch (Throwable unused8) {
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                x32.R(obj);
                return ((lg0) this.j0).z();
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                x32.R(obj);
                return ((e77) this.j0).e();
            case 13:
                x32.R(obj);
                e86 e86Var2 = hb6.a;
                hb6.c((qq5) this.j0);
                return dj9.a;
            case 14:
                x32.R(obj);
                ue6 ue6Var = (ue6) this.j0;
                TextClassifier textClassifierC = tj1.c(ue6Var.b, ue6Var.c);
                ue6Var.f = textClassifierC;
                return textClassifierC;
            case 15:
                x32.R(obj);
                ((i56) this.j0).a();
                return dj9.a;
            case 16:
                x32.R(obj);
                th6 th6Var = (th6) this.j0;
                if (th6Var != null) {
                    yw5.a.setValue(th6Var);
                }
                return dj9.a;
            case 17:
                x32.R(obj);
                ly7 ly7Var = (ly7) this.j0;
                if (ly7Var != null && (jy7Var = ly7Var.f) != null) {
                    jy7Var.a(ly7Var);
                }
                return dj9.a;
            case 18:
                x32.R(obj);
                return ((f13) this.j0).a();
            case 19:
                x32.R(obj);
                xe xeVar = (xe) this.j0;
                if (((Boolean) xeVar.h0.getValue()).booleanValue()) {
                    kv2.a(xeVar.i0);
                }
                return dj9.a;
            case 20:
                return s(obj);
            case 21:
                x32.R(obj);
                tu9 tu9Var = (tu9) this.j0;
                su9 su9Var = tu9Var.Z;
                if (su9Var != null) {
                    ei4 ei4Var = su9Var.h0;
                    su9Var.i0.j(null);
                    r33 r33Var = su9Var.Z;
                    if (r33Var != null && ei4Var != null) {
                        ei4Var.f(r33Var);
                    }
                    if (ei4Var != null) {
                        ei4Var.f(su9Var);
                    }
                }
                tu9Var.Z = null;
                return dj9.a;
            default:
                x32.R(obj);
                ((lw9) this.j0).c.a();
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hr(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
    }
}
