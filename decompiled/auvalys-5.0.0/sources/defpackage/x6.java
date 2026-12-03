package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.camera2.CameraCharacteristics;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import android.view.View;
import androidx.camera.camera2.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.compat.quirk.CloseCaptureSessionOnVideoQuirk;
import androidx.camera.camera2.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.compat.quirk.FinalizeSessionOnCloseQuirk;
import androidx.camera.camera2.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.compat.quirk.QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk;
import androidx.camera.camera2.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.compat.quirk.UltraWideFlashCaptureUnderexposureQuirk;
import androidx.camera.camera2.compat.quirk.YuvImageOnePixelShiftQuirk;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.AuvalysApp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ x6(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    private final Object e() {
        sp0 sp0Var = (sp0) this.Y;
        kp0 kp0Var = lp0.i;
        lp0 lp0Var = sp0Var.b;
        kp0Var.getClass();
        return Boolean.valueOf(kp0.c(lp0Var));
    }

    private final Object g() {
        f01 f01Var = (f01) this.Y;
        return l79.a(f01Var.a.d, f01Var.e[4], f01Var.r, 0L, 1020);
    }

    private final Object h() {
        c21 c21Var = (c21) this.Y;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (z01 z01Var : c21Var.i) {
            mp5 mp5VarC = c21Var.c(z01Var);
            if (mp5VarC != null) {
                py0 py0Var = mp5VarC.b;
                String strB = c21Var.b(z01Var);
                if (linkedHashMap.get(strB) == null) {
                    linkedHashMap.put(strB, py0Var);
                }
            }
        }
        Set setEntrySet = linkedHashMap.entrySet();
        setEntrySet.getClass();
        Set<Map.Entry> set = setEntrySet;
        ArrayList arrayList = new ArrayList(j81.r0(set, 10));
        for (Map.Entry entry : set) {
            arrayList.add(new g76(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    private final Object i() {
        q31 q31Var = (q31) this.Y;
        rr5.Y(q31Var.f1(), null, null, new j9(q31Var, null, (byte) 7), 3);
        return dj9.a;
    }

    private final Object o() {
        return ((Iterable) this.Y).iterator();
    }

    private final Object p() {
        f13 f13Var = ((va1) this.Y).O0;
        if (f13Var != null) {
            f13Var.a();
        }
        return Boolean.TRUE;
    }

    private final Object q() {
        return r55.Y((g76) this.Y);
    }

    private final Object r() {
        if1 if1Var = (if1) this.Y;
        boolean zA = us3.a(0L, 0L);
        View view = if1Var.a;
        if (!zA) {
            return new g12(0L, sg0.m(view.getContext()).I(y32.e0(0L)));
        }
        Context context = view.getContext();
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                break;
            }
            ContextWrapper contextWrapper = (ContextWrapper) baseContext;
            if (contextWrapper.getBaseContext() == null) {
                break;
            }
            baseContext = contextWrapper.getBaseContext();
        }
        baseContext = null;
        if (baseContext == null) {
            Configuration configuration = context.getResources().getConfiguration();
            x02 x02VarM = sg0.m(context);
            long jA = f72.a(configuration.screenWidthDp, configuration.screenHeightDp);
            return new g12(y32.d0(x02VarM.S0(jA)), jA);
        }
        n0a.a.getClass();
        m0a m0aVar = m0a.a;
        o0a o0aVar = m0a.b;
        o0aVar.getClass();
        int i = Build.VERSION.SDK_INT;
        l0a l0aVarG = (i >= 34 ? t02.Y : i >= 30 ? zd0.Y : n69.r0).g(baseContext, o0aVar.b);
        long jWidth = (l0aVarG.a().width() << 32) | (l0aVarG.a().height() & 4294967295L);
        return new g12(jWidth, sg0.m(baseContext).I(y32.e0(jWidth)));
    }

    private final Object s() {
        return ((yq3) this.Y).s(":memory:");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:454|(1:456)|457|(1:463)|464|(1:470)|471|(1:475)|476|(5:(2:480|533)(18:(1:485)(1:484)|(1:489)|490|(2:492|(1:494)(2:495|496))(1:497)|(1:499)|500|(2:502|(1:504)(2:505|496))(1:506)|507|(2:509|(1:511))|512|(2:514|(1:516))|517|(1:521)|522|(1:524)(1:525)|526|(2:528|(1:530)(1:532))|531)|646|536|537|(1:(6:540|(8:543|(1:545)|(1:547)|548|(1:553)|552|(3:562|(1:564)|565)(3:558|(1:560)|561)|566)|567|(1:573)(1:572)|574|660)(2:575|496))(1:577))|641|534|535) */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0a60, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x0a61, code lost:
    
        r4 = r19;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014c  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        oj2 oj2Var;
        a77 a77Var;
        byte b;
        boolean z;
        a77 a77Var2;
        Bitmap bitmapCreateBitmap;
        int i;
        int i2;
        int iMin;
        double dMax;
        int i3;
        Object objAsList;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        byte b2 = this.X;
        boolean z18 = false;
        dj9 dj9Var = dj9.a;
        byte b3 = 1;
        Object obj = this.Y;
        switch (b2) {
            case 0:
                p6 p6Var = (p6) obj;
                u6 u6Var = u6.a;
                if (u6.b() == p6Var) {
                    u6.d(null);
                }
                f13 f13Var = p6Var.a;
                if (f13Var != null) {
                    f13Var.a();
                }
                return dj9Var;
            case 1:
                qa qaVar = (qa) obj;
                qaVar.v0.setValue((Configuration) dt1.M(qaVar, ch.a));
                qaVar.w0.setValue((Context) dt1.M(qaVar, ch.b));
                return dj9Var;
            case 2:
                b14.b((bc) obj);
                return dj9Var;
            case 3:
                ((md) obj).b();
                return dj9Var;
            case 4:
                r55.B(((zj) obj).Z, null);
                return dj9Var;
            case 5:
                y12.i0((rk) obj);
                return dj9Var;
            case 6:
                return ((w39) obj).k0();
            case 7:
                return dj9Var;
            case 8:
                oe9 oe9Var = (oe9) obj;
                Object objC = oe9Var.c();
                kf2 kf2Var = kf2.Z;
                return Boolean.valueOf(objC == kf2Var && oe9Var.d.getValue() == kf2Var);
            case 9:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return new u1(objArr);
            case DictionaryEntry.BASE_FORM /* 10 */:
                t14 t14Var = (t14) obj;
                return Boolean.valueOf(!((t14Var == null || t14Var.d()) ? false : true));
            case DictionaryEntry.READING /* 11 */:
                int i4 = AuvalysApp.Y;
                bq bqVar = ((AuvalysApp) obj).X;
                if (bqVar != null) {
                    return bqVar.c;
                }
                tt3.N0("graph");
                throw null;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return n62.N(Boolean.valueOf(((q7) obj) != null));
            case 13:
                return (cp) obj;
            case 14:
                fc0 fc0Var = (fc0) obj;
                BitmapFactory.Options options = new BitmapFactory.Options();
                j26 j26Var = fc0Var.b;
                cc0 cc0Var = new cc0(((el3) fc0Var.d).s0());
                a77 a77Var3 = new a77(cc0Var);
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(new sf0(a77Var3.peek(), b3), null, options);
                Exception exc = cc0Var.Y;
                if (exc != null) {
                    throw exc;
                }
                options.inJustDecodeBounds = false;
                Paint paint = yj2.a;
                String str = options.outMimeType;
                ((xj2) fc0Var.e).getClass();
                if (str != null && (str.equals("image/jpeg") || str.equals("image/webp") || str.equals("image/heic") || str.equals("image/heif"))) {
                    vj2 vj2Var = new vj2(new wj2(new sf0(a77Var3.peek(), b3)));
                    int iC = vj2Var.c(1, "Orientation");
                    boolean z19 = iC == 2 || iC == 7 || iC == 4 || iC == 5;
                    switch (vj2Var.c(1, "Orientation")) {
                        case 3:
                        case 4:
                            i3 = 180;
                            break;
                        case 5:
                        case 8:
                            i3 = 270;
                            break;
                        case 6:
                        case 7:
                            i3 = 90;
                            break;
                        default:
                            i3 = 0;
                            break;
                    }
                    oj2Var = new oj2(z19, i3);
                } else {
                    oj2Var = oj2.c;
                }
                int i5 = oj2Var.a;
                boolean z20 = oj2Var.b;
                Exception exc2 = cc0Var.Y;
                if (exc2 != null) {
                    throw exc2;
                }
                options.inMutable = false;
                o4 o4Var = bl3.c;
                ColorSpace colorSpace = (ColorSpace) y12.X(j26Var, o4Var);
                Context context = j26Var.a;
                if (colorSpace != null) {
                    options.inPreferredColorSpace = (ColorSpace) y12.X(j26Var, o4Var);
                }
                options.inPremultiplied = ((Boolean) y12.X(j26Var, bl3.d)).booleanValue();
                Bitmap.Config config = (Bitmap.Config) y12.X(j26Var, bl3.b);
                if ((z20 || i5 > 0) && (config == null || config == Bitmap.Config.HARDWARE)) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (((Boolean) y12.X(j26Var, bl3.h)).booleanValue() && config == Bitmap.Config.ARGB_8888 && tt3.o0(options.outMimeType, "image/jpeg")) {
                    config = Bitmap.Config.RGB_565;
                }
                Bitmap.Config config2 = options.outConfig;
                Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
                if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
                    config = config3;
                }
                options.inPreferredConfig = config;
                int i6 = options.outWidth;
                try {
                    if (i6 <= 0 || (i = options.outHeight) <= 0) {
                        a77Var = a77Var3;
                        b = 1;
                        options.inSampleSize = 1;
                        z = false;
                        options.inScaled = false;
                    } else {
                        int i7 = (i5 == 90 || i5 == 270) ? i : i6;
                        if (i5 != 90 && i5 != 270) {
                            i6 = i;
                        }
                        e68 e68Var = j26Var.b;
                        zo7 zo7Var = j26Var.c;
                        o4 o4Var2 = al3.b;
                        long jD = y06.D(i7, i6, e68Var, zo7Var, (e68) y12.X(j26Var, o4Var2));
                        a77Var = a77Var3;
                        int i8 = (int) (jD >> 32);
                        int i9 = (int) (jD & 4294967295L);
                        int iHighestOneBit = Integer.highestOneBit(i7 / i8);
                        int iHighestOneBit2 = Integer.highestOneBit(i6 / i9);
                        int iOrdinal = zo7Var.ordinal();
                        if (iOrdinal != 0) {
                            i2 = 1;
                            if (iOrdinal != 1) {
                                k91.d();
                                return null;
                            }
                            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                        } else {
                            i2 = 1;
                            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                        }
                        if (iMin < i2) {
                            iMin = 1;
                        }
                        options.inSampleSize = iMin;
                        double d = iMin;
                        double d2 = i7 / d;
                        double d3 = i6 / d;
                        e68 e68Var2 = (e68) y12.X(j26Var, o4Var2);
                        double d4 = i8 / d2;
                        double d5 = i9 / d3;
                        int iOrdinal2 = zo7Var.ordinal();
                        if (iOrdinal2 == 0) {
                            dMax = Math.max(d4, d5);
                        } else {
                            if (iOrdinal2 != 1) {
                                k91.d();
                                return null;
                            }
                            dMax = Math.min(d4, d5);
                        }
                        if (e68Var2.a instanceof t22) {
                            double d6 = ((t22) r5).a / d2;
                            if (dMax > d6) {
                                dMax = d6;
                            }
                        }
                        if (e68Var2.b instanceof t22) {
                            double d7 = ((t22) r5).a / d3;
                            if (dMax > d7) {
                                dMax = d7;
                            }
                        }
                        if (j26Var.d == nt6.Y && dMax > 1.0d) {
                            dMax = 1.0d;
                        }
                        boolean z21 = dMax == 1.0d;
                        options.inScaled = !z21;
                        if (!z21) {
                            if (dMax > 1.0d) {
                                options.inDensity = k75.l0(2.147483647E9d / dMax);
                                options.inTargetDensity = Integer.MAX_VALUE;
                            } else {
                                options.inDensity = Integer.MAX_VALUE;
                                options.inTargetDensity = k75.l0(2.147483647E9d * dMax);
                            }
                        }
                        z = false;
                        b = 1;
                    }
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new sf0(a77Var2, b), null, options);
                    a77Var2.close();
                    Exception exc3 = cc0Var.Y;
                    if (exc3 != null) {
                        throw exc3;
                    }
                    if (bitmapDecodeStream == null) {
                        qi0.p("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                        return null;
                    }
                    bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                    if (z20 || i5 > 0) {
                        Matrix matrix = new Matrix();
                        float width = bitmapDecodeStream.getWidth() / 2.0f;
                        float height = bitmapDecodeStream.getHeight() / 2.0f;
                        if (z20) {
                            matrix.postScale(-1.0f, 1.0f, width, height);
                        }
                        if (i5 > 0) {
                            matrix.postRotate(i5, width, height);
                        }
                        RectF rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        matrix.mapRect(rectF);
                        float f = rectF.left;
                        if (f != 0.0f || rectF.top != 0.0f) {
                            matrix.postTranslate(-f, -rectF.top);
                        }
                        if (i5 == 90 || i5 == 270) {
                            int height2 = bitmapDecodeStream.getHeight();
                            int width2 = bitmapDecodeStream.getWidth();
                            Bitmap.Config config4 = bitmapDecodeStream.getConfig();
                            if (config4 == null) {
                                config4 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config4);
                        } else {
                            int width3 = bitmapDecodeStream.getWidth();
                            int height3 = bitmapDecodeStream.getHeight();
                            Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                            if (config5 == null) {
                                config5 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                        }
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, yj2.a);
                        bitmapDecodeStream.recycle();
                        bitmapDecodeStream = bitmapCreateBitmap;
                    }
                    return new nt1(q42.l(new BitmapDrawable(context.getResources(), bitmapDecodeStream)), (options.inSampleSize > 1 || options.inScaled) ? true : z);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        s38.w0(a77Var2, th2);
                        throw th3;
                    }
                }
                a77Var2 = a77Var;
                break;
            case 15:
                return (qc7) obj;
            case 16:
                Size[] sizeArrA = ((CamcorderProfileResolutionQuirk) obj).a.a(34);
                if (sizeArrA != null) {
                    objAsList = Arrays.asList(sizeArrA);
                    objAsList.getClass();
                } else {
                    objAsList = ge2.X;
                }
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "supportedResolutions = " + objAsList);
                }
                return objAsList;
            case 17:
                return (xn0) ((kl0) obj).e.get();
            case 18:
                lq0 lq0Var = (lq0) obj;
                f57 f57Var = f57.c;
                f57Var.getClass();
                try {
                    try {
                        Object obj2 = ((AtomicReference) f57Var.a.d).get();
                        e57 e57Var = (e57) (obj2 instanceof y30 ? new sl3(null, (byte) 1) : r55.W(obj2)).get();
                        e57Var.getClass();
                        ArrayList arrayList = new ArrayList();
                        lp0 lp0Var = lq0Var.a;
                        if (lp0Var == null) {
                            if (o32.P(6, "CXCP")) {
                                Log.e("CXCP", "Failed to enable quirks: camera metadata injection failed");
                            }
                            return new h57(arrayList);
                        }
                        lp0.i.getClass();
                        if (e57Var.a(AeFpsRangeLegacyQuirk.class, kp0.c(lp0Var))) {
                            arrayList.add(new AeFpsRangeLegacyQuirk(lp0Var));
                        }
                        String str2 = Build.MANUFACTURER;
                        str2.getClass();
                        if (!str2.equalsIgnoreCase("Samsung")) {
                            String str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Samsung")) {
                                if (Build.VERSION.SDK_INT < 33) {
                                    CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
                                    key.getClass();
                                    Integer num = (Integer) ((uk0) lp0Var).h(key);
                                    z2 = num != null && num.intValue() == 0;
                                }
                            }
                        }
                        if (e57Var.a(AfRegionFlipHorizontallyQuirk.class, z2)) {
                            arrayList.add(new AfRegionFlipHorizontallyQuirk());
                        }
                        kp0.c(lp0Var);
                        if (e57Var.a(AspectRatioLegacyApi21Quirk.class, false)) {
                            arrayList.add(new AspectRatioLegacyApi21Quirk());
                        }
                        if (e57Var.a(CamcorderProfileResolutionQuirk.class, kp0.c(lp0Var))) {
                            arrayList.add(new CamcorderProfileResolutionQuirk(lq0Var.b));
                        }
                        List list = CameraNoResponseWhenEnablingFlashQuirk.a;
                        String str4 = Build.MODEL;
                        str4.getClass();
                        String upperCase = str4.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        if (list.contains(upperCase)) {
                            CameraCharacteristics.Key key2 = CameraCharacteristics.LENS_FACING;
                            key2.getClass();
                            Integer num2 = (Integer) ((uk0) lp0Var).h(key2);
                            z3 = num2 != null && num2.intValue() == 1;
                        }
                        if (e57Var.a(CameraNoResponseWhenEnablingFlashQuirk.class, z3)) {
                            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
                        }
                        if (e57Var.a(CaptureSessionStuckQuirk.class, false)) {
                            arrayList.add(new CaptureSessionStuckQuirk());
                        }
                        if (e57Var.a(CloseCaptureSessionOnVideoQuirk.class, true)) {
                            arrayList.add(new CloseCaptureSessionOnVideoQuirk());
                        }
                        if (e57Var.a(ConfigureSurfaceToSecondarySessionFailQuirk.class, kp0.c(lp0Var))) {
                            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
                        }
                        if (e57Var.a(FinalizeSessionOnCloseQuirk.class, true)) {
                            arrayList.add(new FinalizeSessionOnCloseQuirk());
                        }
                        Iterator it = FlashTooSlowQuirk.a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str5 = (String) it.next();
                                String str6 = Build.MODEL;
                                str6.getClass();
                                String upperCase2 = str6.toUpperCase(Locale.ROOT);
                                upperCase2.getClass();
                                if (zp8.N(upperCase2, str5, false)) {
                                    CameraCharacteristics.Key key3 = CameraCharacteristics.LENS_FACING;
                                    key3.getClass();
                                    Integer num3 = (Integer) ((uk0) lp0Var).h(key3);
                                    if (num3 != null && num3.intValue() == 1) {
                                        z4 = true;
                                    }
                                }
                            }
                        }
                        z4 = false;
                        if (e57Var.a(FlashTooSlowQuirk.class, z4)) {
                            arrayList.add(new FlashTooSlowQuirk());
                        }
                        List list2 = ImageCaptureFailWithAutoFlashQuirk.a;
                        String str7 = Build.MODEL;
                        str7.getClass();
                        Locale locale = Locale.ROOT;
                        String lowerCase = str7.toLowerCase(locale);
                        lowerCase.getClass();
                        if (list2.contains(lowerCase)) {
                            CameraCharacteristics.Key key4 = CameraCharacteristics.LENS_FACING;
                            key4.getClass();
                            Integer num4 = (Integer) ((uk0) lp0Var).h(key4);
                            z5 = num4 != null && num4.intValue() == 0;
                        }
                        if (e57Var.a(ImageCaptureFailWithAutoFlashQuirk.class, z5)) {
                            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
                        }
                        List list3 = ImageCaptureFlashNotFireQuirk.b;
                        String lowerCase2 = str7.toLowerCase(locale);
                        lowerCase2.getClass();
                        if (list3.contains(lowerCase2)) {
                            CameraCharacteristics.Key key5 = CameraCharacteristics.LENS_FACING;
                            key5.getClass();
                            Integer num5 = (Integer) ((uk0) lp0Var).h(key5);
                            z6 = num5 != null && num5.intValue() == 0;
                        }
                        List list4 = ImageCaptureFlashNotFireQuirk.a;
                        String lowerCase3 = str7.toLowerCase(locale);
                        lowerCase3.getClass();
                        if (e57Var.a(ImageCaptureFlashNotFireQuirk.class, z6 || list4.contains(lowerCase3))) {
                            arrayList.add(new ImageCaptureFlashNotFireQuirk());
                        }
                        List list5 = ImageCaptureWashedOutImageQuirk.a;
                        String upperCase3 = str7.toUpperCase(locale);
                        upperCase3.getClass();
                        if (list5.contains(upperCase3)) {
                            CameraCharacteristics.Key key6 = CameraCharacteristics.LENS_FACING;
                            key6.getClass();
                            Integer num6 = (Integer) ((uk0) lp0Var).h(key6);
                            z7 = num6 != null && num6.intValue() == 1;
                        }
                        if (e57Var.a(ImageCaptureWashedOutImageQuirk.class, z7)) {
                            arrayList.add(new ImageCaptureWashedOutImageQuirk());
                        }
                        List list6 = ImageCaptureWithFlashUnderexposureQuirk.a;
                        String lowerCase4 = str7.toLowerCase(locale);
                        lowerCase4.getClass();
                        if (list6.contains(lowerCase4)) {
                            CameraCharacteristics.Key key7 = CameraCharacteristics.LENS_FACING;
                            key7.getClass();
                            Integer num7 = (Integer) ((uk0) lp0Var).h(key7);
                            z8 = num7 != null && num7.intValue() == 1;
                        }
                        if (e57Var.a(ImageCaptureWithFlashUnderexposureQuirk.class, z8)) {
                            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
                        }
                        List list7 = JpegHalCorruptImageQuirk.a;
                        String str8 = Build.DEVICE;
                        str8.getClass();
                        String lowerCase5 = str8.toLowerCase(locale);
                        lowerCase5.getClass();
                        if (e57Var.a(JpegHalCorruptImageQuirk.class, list7.contains(lowerCase5))) {
                            arrayList.add(new JpegHalCorruptImageQuirk());
                        }
                        JpegCaptureDownsizingQuirk jpegCaptureDownsizingQuirk = JpegCaptureDownsizingQuirk.a;
                        Set set = JpegCaptureDownsizingQuirk.b;
                        String lowerCase6 = str7.toLowerCase(locale);
                        lowerCase6.getClass();
                        if (set.contains(lowerCase6)) {
                            CameraCharacteristics.Key key8 = CameraCharacteristics.LENS_FACING;
                            key8.getClass();
                            Integer num8 = (Integer) ((uk0) lp0Var).h(key8);
                            z9 = num8 != null && num8.intValue() == 0;
                        }
                        if (e57Var.a(JpegCaptureDownsizingQuirk.class, z9)) {
                            arrayList.add(jpegCaptureDownsizingQuirk);
                        }
                        lp0.i.getClass();
                        if (e57Var.a(PreviewOrientationIncorrectQuirk.class, kp0.c(lp0Var))) {
                            arrayList.add(new PreviewOrientationIncorrectQuirk());
                        }
                        if (e57Var.a(TextureViewIsClosedQuirk.class, false)) {
                            arrayList.add(new TextureViewIsClosedQuirk());
                        }
                        ArrayList arrayList2 = TorchFlashRequiredFor3aUpdateQuirk.a;
                        int size = arrayList2.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                Object obj3 = arrayList2.get(i10);
                                i10++;
                                String str9 = Build.MODEL;
                                str9.getClass();
                                String upperCase4 = str9.toUpperCase(Locale.ROOT);
                                upperCase4.getClass();
                                if (upperCase4.equals((String) obj3)) {
                                    CameraCharacteristics.Key key9 = CameraCharacteristics.LENS_FACING;
                                    key9.getClass();
                                    Integer num9 = (Integer) ((uk0) lp0Var).h(key9);
                                    if (num9 != null && num9.intValue() == 0) {
                                        z10 = true;
                                    }
                                }
                            }
                        }
                        z10 = false;
                        if (e57Var.a(TorchFlashRequiredFor3aUpdateQuirk.class, z10)) {
                            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk());
                        }
                        String str10 = Build.MANUFACTURER;
                        str10.getClass();
                        if (!str10.equalsIgnoreCase("Motorola")) {
                            String str11 = Build.BRAND;
                            str11.getClass();
                            if (str11.equalsIgnoreCase("Motorola")) {
                                if ("MotoG3".equalsIgnoreCase(Build.MODEL)) {
                                    z11 = true;
                                } else if (!str10.equalsIgnoreCase("Samsung")) {
                                    String str12 = Build.BRAND;
                                    str12.getClass();
                                    if (str12.equalsIgnoreCase("Samsung")) {
                                        if (!"SM-G532F".equalsIgnoreCase(Build.MODEL)) {
                                            if (!str10.equalsIgnoreCase("Samsung")) {
                                                String str13 = Build.BRAND;
                                                str13.getClass();
                                                if (str13.equalsIgnoreCase("Samsung")) {
                                                    if (!"SM-J700F".equalsIgnoreCase(Build.MODEL)) {
                                                        if (!str10.equalsIgnoreCase("Samsung")) {
                                                            String str14 = Build.BRAND;
                                                            str14.getClass();
                                                            if (str14.equalsIgnoreCase("Samsung")) {
                                                                if (!"SM-A920F".equalsIgnoreCase(Build.MODEL)) {
                                                                    if (!str10.equalsIgnoreCase("Samsung")) {
                                                                        String str15 = Build.BRAND;
                                                                        str15.getClass();
                                                                        if (str15.equalsIgnoreCase("Samsung")) {
                                                                            if (!"SM-J415F".equalsIgnoreCase(Build.MODEL)) {
                                                                                if (!str10.equalsIgnoreCase("Xiaomi")) {
                                                                                    String str16 = Build.BRAND;
                                                                                    str16.getClass();
                                                                                    if (str16.equalsIgnoreCase("Xiaomi")) {
                                                                                        if ("Mi A1".equalsIgnoreCase(Build.MODEL)) {
                                                                                        }
                                                                                    }
                                                                                    z11 = false;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (e57Var.a(YuvImageOnePixelShiftQuirk.class, z11)) {
                            arrayList.add(new YuvImageOnePixelShiftQuirk());
                        }
                        if (!str10.equalsIgnoreCase("Huawei")) {
                            String str17 = Build.BRAND;
                            str17.getClass();
                            if (str17.equalsIgnoreCase("Huawei")) {
                                if ("HUAWEI ALE-L04".equalsIgnoreCase(Build.MODEL)) {
                                    z12 = true;
                                } else if (!str10.equalsIgnoreCase("Samsung")) {
                                    String str18 = Build.BRAND;
                                    str18.getClass();
                                    if (str18.equalsIgnoreCase("Samsung")) {
                                        if (!"sm-j320f".equalsIgnoreCase(Build.MODEL)) {
                                            if (!str10.equalsIgnoreCase("Samsung")) {
                                                String str19 = Build.BRAND;
                                                str19.getClass();
                                                if (str19.equalsIgnoreCase("Samsung")) {
                                                    if (!"sm-j700f".equalsIgnoreCase(Build.MODEL)) {
                                                        if (!str10.equalsIgnoreCase("Samsung")) {
                                                            String str20 = Build.BRAND;
                                                            str20.getClass();
                                                            if (str20.equalsIgnoreCase("Samsung")) {
                                                                if (!"sm-j111f".equalsIgnoreCase(Build.MODEL)) {
                                                                    if (!str10.equalsIgnoreCase("Oppo")) {
                                                                        String str21 = Build.BRAND;
                                                                        str21.getClass();
                                                                        if (str21.equalsIgnoreCase("Oppo")) {
                                                                            if (!"A37F".equalsIgnoreCase(Build.MODEL)) {
                                                                                if (!str10.equalsIgnoreCase("Samsung")) {
                                                                                    String str22 = Build.BRAND;
                                                                                    str22.getClass();
                                                                                    if (str22.equalsIgnoreCase("Samsung")) {
                                                                                        if ("sm-j510fn".equalsIgnoreCase(Build.MODEL)) {
                                                                                        }
                                                                                    }
                                                                                    z12 = false;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (e57Var.a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, z12)) {
                            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
                        }
                        if (!str10.equalsIgnoreCase("Huawei")) {
                            String str23 = Build.BRAND;
                            str23.getClass();
                            z13 = str23.equalsIgnoreCase("Huawei");
                        }
                        if (e57Var.a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, z13)) {
                            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
                        }
                        if (!str10.equalsIgnoreCase("Samsung")) {
                            String str24 = Build.BRAND;
                            str24.getClass();
                            if (str24.equalsIgnoreCase("Samsung")) {
                                lp0.i.getClass();
                                z14 = kp0.c(lp0Var);
                            }
                        }
                        if (e57Var.a(QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk.class, z14)) {
                            arrayList.add(new QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk());
                        }
                        if (s22.N() || s22.O() || s22.R() || s22.Q()) {
                            z15 = true;
                        } else {
                            String str25 = Build.MODEL;
                            if (!"pixel 4 xl".equalsIgnoreCase(str25) || Build.VERSION.SDK_INT != 29) {
                                if (!str10.equalsIgnoreCase("Motorola")) {
                                    String str26 = Build.BRAND;
                                    str26.getClass();
                                    if (str26.equalsIgnoreCase("Motorola")) {
                                        if (!"moto e13".equalsIgnoreCase(str25)) {
                                            if (!str10.equalsIgnoreCase("Samsung")) {
                                                String str27 = Build.BRAND;
                                                str27.getClass();
                                                if (str27.equalsIgnoreCase("Samsung")) {
                                                    String str28 = Build.DEVICE;
                                                    if (!"gta8".equalsIgnoreCase(str28) && !"gta8wifi".equalsIgnoreCase(str28)) {
                                                        if (!str10.equalsIgnoreCase("Samsung")) {
                                                            String str29 = Build.BRAND;
                                                            str29.getClass();
                                                            if (str29.equalsIgnoreCase("Samsung")) {
                                                                str25.getClass();
                                                                if (!zp8.N(str25, "SM-A536", false)) {
                                                                    if (!d6.Q()) {
                                                                        z15 = false;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (e57Var.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, z15)) {
                            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
                        }
                        String str30 = Build.MODEL;
                        if ("Pixel 8".equalsIgnoreCase(str30)) {
                            CameraCharacteristics.Key key10 = CameraCharacteristics.LENS_FACING;
                            key10.getClass();
                            Integer num10 = (Integer) ((uk0) lp0Var).h(key10);
                            z16 = num10 != null && num10.intValue() == 0;
                        }
                        if (e57Var.a(TemporalNoiseQuirk.class, z16)) {
                            arrayList.add(new TemporalNoiseQuirk());
                        }
                        Set set2 = ImageCaptureFailedForVideoSnapshotQuirk.a;
                        str30.getClass();
                        String lowerCase7 = str30.toLowerCase(Locale.ROOT);
                        lowerCase7.getClass();
                        if (set2.contains(lowerCase7) || d6.Q()) {
                            z17 = true;
                        } else if (!str10.equalsIgnoreCase("Huawei")) {
                            String str31 = Build.BRAND;
                            str31.getClass();
                            if (str31.equalsIgnoreCase("Huawei")) {
                                if ("FIG-LX1".equalsIgnoreCase(str30)) {
                                }
                            }
                            z17 = false;
                        }
                        if (e57Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class, z17)) {
                            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
                        }
                        if (e57Var.a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, y76.H())) {
                            arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
                        }
                        List list8 = UltraWideFlashCaptureUnderexposureQuirk.a;
                        if (list8 == null || !list8.isEmpty()) {
                            Iterator it2 = list8.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str32 = (String) it2.next();
                                    String str33 = Build.MODEL;
                                    str33.getClass();
                                    String lowerCase8 = str33.toLowerCase(Locale.ROOT);
                                    lowerCase8.getClass();
                                    if (zp8.N(lowerCase8, str32, false)) {
                                        CameraCharacteristics.Key key11 = CameraCharacteristics.LENS_FACING;
                                        key11.getClass();
                                        Integer num11 = (Integer) ((uk0) lp0Var).h(key11);
                                        if (num11 != null && num11.intValue() == 1) {
                                            z18 = true;
                                        }
                                    }
                                }
                            }
                        }
                        if (e57Var.a(UltraWideFlashCaptureUnderexposureQuirk.class, z18)) {
                            arrayList.add(new UltraWideFlashCaptureUnderexposureQuirk());
                        }
                        h57 h57Var = new h57(arrayList);
                        o32.z("CameraQuirks", "camera2 CameraQuirks = " + h57.d(h57Var));
                        return h57Var;
                    } catch (InterruptedException e) {
                        e = e;
                        throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e);
                    }
                } catch (InterruptedException | ExecutionException e2) {
                    e = e2;
                }
                break;
            case 19:
                return e();
            case 20:
                return (cu0) ((du0) obj).a.get();
            case 21:
                return g();
            case 22:
                return h();
            case 23:
                return i();
            case 24:
                return o();
            case 25:
                return p();
            case 26:
                return q();
            case 27:
                return r();
            case 28:
                return s();
            default:
                return ((rc4) obj).d();
        }
    }
}
