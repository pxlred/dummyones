package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.view.Window;
import android.view.WindowManager;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class e60 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ e60(Object obj, boolean z, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02d8  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        Activity activity;
        Object tg7Var;
        char c;
        float f;
        str = null;
        str = null;
        str = null;
        String str = null;
        switch (this.X) {
            case 0:
                boolean z = this.Y;
                lj3 lj3Var = (lj3) this.Z;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                if (z) {
                    n92.I0(n92Var, -4294967296L, 0L, 0L, 0.0f, null, 0, 126);
                }
                n92.l0(n92Var, lj3Var, null, 62);
                return dj9.a;
            case 1:
                pe1 pe1Var = (pe1) this.Z;
                pe1Var.l(this.Y);
                return new e80((ki4) obj, pe1Var, (byte) 0);
            case 2:
                Context baseContext = (Context) this.Z;
                boolean z2 = this.Y;
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        activity = null;
                    } else if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                Window window = activity != null ? activity.getWindow() : null;
                if (activity != null && (activity.isFinishing() || activity.isDestroyed())) {
                    z = false;
                }
                if (!z2 || window == null || !z) {
                    return new ik((byte) 4);
                }
                WindowManager.LayoutParams attributes = window.getAttributes();
                float f2 = attributes.screenBrightness;
                attributes.screenBrightness = 1.0f;
                window.setAttributes(attributes);
                return new ns0(activity, window, f2);
            case 3:
                Drawable drawable = (Drawable) this.Z;
                boolean z3 = this.Y;
                n92 n92Var2 = (n92) obj;
                Object obj2 = dj9.a;
                n92Var2.getClass();
                float fD0 = n92Var2.D0(12.0f);
                if (drawable != null) {
                    try {
                        it0 it0VarZ = n92Var2.H0().z();
                        drawable.setBounds(0, 0, k75.m0(Float.intBitsToFloat((int) (n92Var2.b() >> 32))), k75.m0(Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L))));
                        drawable.draw(xf.b(it0VarZ));
                        tg7Var = obj2;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (tg7Var instanceof tg7) {
                        n92.M(n92Var2, -64145379515432960L, 0L, 0L, (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), null, 0.0f, 246);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var2.b() >> 32));
                        sj sjVarA = vj.a();
                        float f3 = 0.26f * fIntBitsToFloat;
                        sjVarA.h(fIntBitsToFloat * 0.5f, f3);
                        float f4 = 0.7f * fIntBitsToFloat;
                        sjVarA.g(0.74f * fIntBitsToFloat, f4);
                        sjVarA.g(f3, f4);
                        sjVarA.d();
                        n92.d1(n92Var2, sjVarA, -4294967296L, 0.0f, new bq8(fIntBitsToFloat * 0.06f, 0.0f, 0, 1, null, 22), 52);
                        c = ' ';
                        f = fD0;
                        n92.b1(n92Var2, -4294967296L, (Float.floatToRawIntBits(0.42f * fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(r1) << 32), (Float.floatToRawIntBits(r1) << 32) | (Float.floatToRawIntBits(0.54f * fIntBitsToFloat) & 4294967295L), fIntBitsToFloat * 0.05f, 1, null, 480);
                        n92.X0(n92Var2, -4294967296L, fIntBitsToFloat * 0.03f, (Float.floatToRawIntBits(r1) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat * 0.62f) & 4294967295L), 0.0f, null, 0, 120);
                    } else {
                        c = ' ';
                        f = fD0;
                    }
                }
                if (z3) {
                    float fD02 = n92Var2.D0(0.5f);
                    float f5 = f - fD02;
                    n92.M(n92Var2, 2666130975108366336L, (Float.floatToRawIntBits(fD02) << c) | (Float.floatToRawIntBits(fD02) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var2.b() >> c)) - r23) << c) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L)) - r23) & 4294967295L), (Float.floatToRawIntBits(f5) << c) | (Float.floatToRawIntBits(f5) & 4294967295L), new bq8(2.0f * fD02, 0.0f, 0, 0, null, 30), 0.0f, 224);
                }
                return obj2;
            case 4:
                ((z63) obj).r(!this.Y && ((Boolean) ((f13) this.Z).a()).booleanValue());
                return dj9.a;
            case 5:
                u15 u15Var = (u15) this.Z;
                boolean z4 = this.Y;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fFloatValue = (((Number) u15Var.b.e()).floatValue() - (u15Var.a() ? 1.0f : 0.0f)) * z63Var.a() * 68.0f;
                if (z4) {
                    fFloatValue = -fFloatValue;
                }
                z63Var.s(fFloatValue);
                return dj9.a;
            case 6:
                boolean z5 = this.Y;
                m43 m43Var = (m43) this.Z;
                r02 r02Var = (r02) obj;
                r02Var.getClass();
                return Float.valueOf(m43Var == m43.Y ? r02Var.D0(8.0f) : (!z5 || z43.b() || z43.a()) ? false : true ? r02Var.D0(10.0f) : r02Var.D0(20.0f));
            case 7:
                boolean z6 = this.Y;
                wq3 wq3Var = (wq3) this.Z;
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.Z(y34Var, "lockedSafetyMode", Boolean.FALSE);
                if (z6) {
                    String str2 = wq3Var.h;
                    if (str2 != null) {
                        List listS0 = rp8.s0(str2, new String[]{"||"}, 6);
                        if (listS0.size() == 2 && ((CharSequence) listS0.get(0)).length() > 0 && ((CharSequence) listS0.get(1)).length() > 0) {
                            str = (String) listS0.get(0);
                        }
                    }
                    if (str != null) {
                        s22.b0(y34Var, "onBehalfOfUser", str);
                    }
                }
                return dj9.a;
            case 8:
                boolean z7 = this.Y;
                h13 h13Var = (h13) this.Z;
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                if (z7) {
                    h13Var.b(bool);
                }
                return dj9.a;
            case 9:
                au4 au4Var = (au4) this.Z;
                boolean z8 = this.Y;
                String str3 = (String) obj;
                str3.getClass();
                String str4 = au4Var.a;
                str4.getClass();
                y34 y34Var2 = new y34();
                s22.b0(y34Var2, "t", "room.suggestion.done");
                s22.b0(y34Var2, "id", str4);
                s22.Z(y34Var2, "accepted", Boolean.valueOf(z8));
                s22.b0(y34Var2, "n", rp8.A0(32, str3));
                return y34Var2.a().toString();
            case DictionaryEntry.BASE_FORM /* 10 */:
                d66 d66Var = (d66) this.Z;
                boolean z9 = this.Y;
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (z63Var2.b() >> 32));
                um umVar = d66Var.c;
                um umVar2 = d66Var.d;
                um umVar3 = d66Var.e;
                float fFloatValue2 = ((Number) umVar.e()).floatValue();
                int iOrdinal = ((l56) d66Var.b.getValue()).ordinal();
                if (iOrdinal == 0) {
                    z63Var2.s(0.0f);
                    z63Var2.m(1.0f);
                } else if (iOrdinal == 1) {
                    z63Var2.s(z9 ? (1.0f - fFloatValue2) * 0.55f * fIntBitsToFloat2 : fIntBitsToFloat2 * (-0.25f) * fFloatValue2);
                    z63Var2.m(z9 ? ((Number) umVar2.e()).floatValue() : 1.0f - ((Number) umVar3.e()).floatValue());
                } else if (iOrdinal == 2) {
                    z63Var2.s(z9 ? fFloatValue2 * 0.55f * fIntBitsToFloat2 : (1.0f - fFloatValue2) * fIntBitsToFloat2 * (-0.25f));
                    z63Var2.m(z9 ? 1.0f - ((Number) umVar3.e()).floatValue() : ((Number) umVar2.e()).floatValue());
                } else {
                    if (iOrdinal != 3) {
                        k91.d();
                        return null;
                    }
                    z63Var2.s(0.0f);
                    z63Var2.m(z9 ? ((Number) umVar2.e()).floatValue() : 1.0f - ((Number) umVar3.e()).floatValue());
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                s47 s47Var = (s47) this.Z;
                boolean z10 = this.Y;
                z63 z63Var3 = (z63) obj;
                z63Var3.getClass();
                z63Var3.m(v62.A(((Number) s47Var.a.e()).floatValue(), 0.0f, 1.0f) * (z10 ? 0.36f : 0.28f));
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                we1 we1Var = (we1) this.Z;
                we1Var.l(this.Y);
                return new e80((ki4) obj, we1Var, (byte) 1);
            default:
                um umVar4 = (um) this.Z;
                boolean z11 = this.Y;
                z63 z63Var4 = (z63) obj;
                z63Var4.getClass();
                z63Var4.s(((Number) umVar4.e()).floatValue());
                if (z11) {
                    z63Var4.c(z63Var4.a() * 10.0f);
                    z63Var4.B0(hk7.b(14.0f));
                    z63Var4.r(false);
                }
                return dj9.a;
        }
    }

    public /* synthetic */ e60(boolean z, Object obj, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
    }
}
