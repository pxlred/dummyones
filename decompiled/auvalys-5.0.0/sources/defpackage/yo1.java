package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yo1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ yo1(Object obj, Object obj2, boolean z, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h13
    public final Object b(Object obj) {
        float f;
        float f2;
        byte b = this.X;
        final byte b2 = 3;
        final byte b3 = 2;
        char c = 1;
        char c2 = 1;
        final byte b4 = 0;
        dj9 dj9Var = dj9.a;
        boolean z = this.Y;
        Object obj2 = this.h0;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                String str = (String) obj3;
                String str2 = (String) obj2;
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                if (!z) {
                    str = str2;
                }
                uw7.o(ww7Var, str);
                break;
            case 1:
                List list = (List) obj3;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                List list2 = ch2.b;
                lb4Var.c0(list2.size(), null, new b9(list2, (byte) 11), new ce1(802480018, true, new ki2(list2, z, list, b4)));
                List list3 = ((yg2) ((zq5) obj2).getValue()).c;
                lb4Var.c0(list3.size(), new z8(new ah2((byte) 9), list3, (byte) 18), new b9(list3, (byte) 12), new ce1(802480018, true, new ki2(list3, z, list, c == true ? 1 : 0)));
                break;
            case 2:
                um umVar = (um) obj3;
                u15 u15Var = (u15) obj2;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.q(((Number) umVar.e()).floatValue());
                z63Var.i(((Number) umVar.e()).floatValue());
                if (z && u15Var != null) {
                    float fFloatValue = ((Number) u15Var.b.e()).floatValue();
                    if (u15Var.k && fFloatValue > 0.0f) {
                        f = 0.0f;
                    }
                    z63Var.m(f);
                    z63Var.W(2);
                    break;
                }
                break;
            case 3:
                Activity activity = (Activity) obj3;
                View view = (View) obj2;
                ((k42) obj).getClass();
                Window window = activity != null ? activity.getWindow() : null;
                if (window != null && z) {
                    tc7 tc7Var = new tc7(view);
                    int i = Build.VERSION.SDK_INT;
                    c0a e0aVar = i >= 35 ? new e0a(window, tc7Var, (byte) 1) : i >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0);
                    e0aVar.r();
                    e0aVar.l(1);
                }
                break;
            case 4:
                m43 m43Var = (m43) obj3;
                dp7 dp7Var = (dp7) obj2;
                f92 f92Var = (f92) obj;
                f92Var.getClass();
                Object[] objArr = (!z || z43.b() || z43.a()) ? false : true;
                int iOrdinal = m43Var.ordinal();
                if (iOrdinal == 1) {
                    if (dp7Var == null) {
                        t81.b(f92Var, t81.a(1.6f));
                        oz.Z(f92Var, f92Var.X * 8.0f);
                    }
                    if (objArr != false) {
                        float f3 = f92Var.X * 18.0f;
                        float fB = f68.b(f92Var.Z) / 2.0f;
                        if (f3 > fB) {
                            f3 = fB;
                        }
                        w43.g(f92Var, f3, f92Var.X * 22.0f, true);
                        break;
                    }
                } else if (iOrdinal == 3) {
                    t81.b(f92Var, t81.a);
                    if (objArr != false) {
                        float f4 = f92Var.X * 12.0f;
                        float fB2 = f68.b(f92Var.Z) / 2.0f;
                        if (f4 > fB2) {
                            f4 = fB2;
                        }
                        w43.g(f92Var, f4, f92Var.X * 14.0f, false);
                        break;
                    }
                } else {
                    if (dp7Var == null) {
                        t81.b(f92Var, t81.a);
                        if (objArr == true) {
                            f = f92Var.X;
                            f2 = 10.0f;
                        } else {
                            f = f92Var.X;
                            f2 = 20.0f;
                        }
                        oz.Z(f92Var, f * f2);
                    }
                    if (objArr != false) {
                        float f5 = f92Var.X * 24.0f;
                        float fB3 = f68.b(f92Var.Z) / 2.0f;
                        if (f5 > fB3) {
                            f5 = fB3;
                        }
                        w43.g(f92Var, f5, f92Var.X * 24.0f, true);
                        break;
                    }
                }
                break;
            case 5:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                break;
            case 6:
                um umVar2 = (um) obj2;
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                float fFloatValue2 = ((Number) ((um) obj3).e()).floatValue();
                float f6 = z ? (fFloatValue2 * 0.03f) + 1.0f : (fFloatValue2 * 0.06f) + 0.94f;
                z63Var2.q(f6);
                z63Var2.i(f6);
                z63Var2.m(((Number) umVar2.e()).floatValue());
                z63Var2.N0(z ? ut8.a(0.5f, 0.5f) : ut8.a(0.5f, 1.0f));
                break;
            case 7:
                final v66 v66Var = (v66) obj3;
                final im1 im1Var = (im1) obj2;
                ww7 ww7Var2 = (ww7) obj;
                if (!z) {
                    f13 f13Var = new f13() { // from class: i66
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b5 = b3;
                            im1 im1Var2 = im1Var;
                            v66 v66Var2 = v66Var;
                            boolean z2 = false;
                            switch (b5) {
                                case 0:
                                    if (v66Var2.b()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 1:
                                    if (v66Var2.d()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 2:
                                    if (v66Var2.b()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                default:
                                    if (v66Var2.d()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                            }
                        }
                    };
                    v44[] v44VarArr = uw7.a;
                    ww7Var2.a(kw7.z, new u3(null, f13Var));
                    ww7Var2.a(kw7.B, new u3(null, new f13() { // from class: i66
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b5 = b2;
                            im1 im1Var2 = im1Var;
                            v66 v66Var2 = v66Var;
                            boolean z2 = false;
                            switch (b5) {
                                case 0:
                                    if (v66Var2.b()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 1:
                                    if (v66Var2.d()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 2:
                                    if (v66Var2.b()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                default:
                                    if (v66Var2.d()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                            }
                        }
                    }));
                    break;
                } else {
                    f13 f13Var2 = new f13() { // from class: i66
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b5 = b4;
                            im1 im1Var2 = im1Var;
                            v66 v66Var2 = v66Var;
                            boolean z2 = false;
                            switch (b5) {
                                case 0:
                                    if (v66Var2.b()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 1:
                                    if (v66Var2.d()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 2:
                                    if (v66Var2.b()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                default:
                                    if (v66Var2.d()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                            }
                        }
                    };
                    v44[] v44VarArr2 = uw7.a;
                    ww7Var2.a(kw7.y, new u3(null, f13Var2));
                    final char c3 = c2 == true ? 1 : 0;
                    ww7Var2.a(kw7.A, new u3(null, new f13() { // from class: i66
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b5 = c3;
                            im1 im1Var2 = im1Var;
                            v66 v66Var2 = v66Var;
                            boolean z2 = false;
                            switch (b5) {
                                case 0:
                                    if (v66Var2.b()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 1:
                                    if (v66Var2.d()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 2:
                                    if (v66Var2.b()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                default:
                                    if (v66Var2.d()) {
                                        rr5.Y(im1Var2, null, null, new j66(v66Var2, null, (byte) 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                            }
                        }
                    }));
                    break;
                }
            case 8:
                Bitmap bitmap = (Bitmap) obj3;
                it6 it6Var = (it6) obj2;
                dd6 dd6Var = (dd6) obj;
                dd6Var.getClass();
                int i2 = (((dd6Var.d % 360) + 360) % 360) % 180;
                float width = i2 == 0 ? bitmap.getWidth() : bitmap.getHeight();
                float height = i2 == 0 ? bitmap.getHeight() : bitmap.getWidth();
                break;
            case 9:
                Context context = (Context) obj3;
                File file = (File) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    Toast.makeText(context, R.string.lyrics_video_save_failed, 0).show();
                    break;
                } else {
                    s38.h0(context, file, z);
                    break;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                String str3 = (String) obj3;
                f88 f88Var = (f88) obj2;
                ww7 ww7Var3 = (ww7) obj;
                if (z) {
                    uw7.i(ww7Var3, 0);
                }
                vy5 vy5Var = new vy5(f88Var, (byte) 28);
                v44[] v44VarArr3 = uw7.a;
                ww7Var3.a(kw7.v, new u3(null, vy5Var));
                uw7.j(ww7Var3, str3);
                break;
            case DictionaryEntry.READING /* 11 */:
                ((ev2) obj).e(z && ((Boolean) ((xe) obj3).h0.getValue()).booleanValue() && ((ar3) ((cr3) ((br3) obj2)).a.getValue()).a != 1);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ww7 ww7Var4 = (ww7) obj;
                z10 z10Var = new z10((h13) obj3, z, (byte) 4);
                v44[] v44VarArr4 = uw7.a;
                ww7Var4.a(kw7.b, new u3(null, z10Var));
                uw7.m(ww7Var4, ((Boolean) ((pj8) obj2).getValue()).booleanValue());
                break;
            default:
                cv9 cv9Var = (cv9) obj3;
                h13 h13Var = (h13) obj2;
                bv9 bv9Var = (bv9) obj;
                if (bv9Var.getAttachedState() != cv9Var) {
                    cv9Var.f = bv9Var;
                    bv9Var.setAttachedState(cv9Var);
                    h13Var.b(cv9Var);
                }
                if (us3.a(0L, 0L)) {
                    bv9Var.getHolder().setSizeFromLayout();
                } else {
                    bv9Var.getHolder().setFixedSize(0, 0);
                }
                bv9Var.getHolder().setFormat(z ? -1 : -3);
                bv9Var.setSecure(false);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ yo1(Object obj, boolean z, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
        this.h0 = obj2;
    }

    public /* synthetic */ yo1(boolean z, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
        this.h0 = obj2;
    }
}
