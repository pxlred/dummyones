package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.MainActivity;
import com.auvalys.music.core.db.AuvalysDatabase_Impl;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class il1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ il1(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.f13
    public final Object a() {
        int largeMemoryClass;
        fg1 fg1Var;
        int i = 0;
        switch (this.X) {
            case 0:
                return new t59((q26) this.Y, 0.0f);
            case 1:
                ((co1) this.Y).d.a();
                return dj9.a;
            case 2:
                ((h49) this.Y).close();
                return dj9.a;
            case 3:
                ((g92) this.Y).r1();
                return dj9.a;
            case 4:
                return new u92((v92) this.Y);
            case 5:
                p28 p28Var = (p28) this.Y;
                p28Var.a.setValue(hr5.X);
                p28Var.c.v();
                p28Var.e = 0L;
                p28Var.f = 1.0f;
                p28Var.g = 1.0f;
                jp9 jp9Var = p28Var.x;
                if (jp9Var != null) {
                    yp ypVar = jp9Var.a;
                    ip9 ip9Var = (ip9) ypVar.Y;
                    vr1[] vr1VarArr = ip9Var.d;
                    rt.F0(0, vr1VarArr.length, null, vr1VarArr);
                    ip9Var.e = 0;
                    ip9 ip9Var2 = (ip9) ypVar.Z;
                    vr1[] vr1VarArr2 = ip9Var2.d;
                    rt.F0(0, vr1VarArr2.length, null, vr1VarArr2);
                    ip9Var2.e = 0;
                    ypVar.X = 0L;
                }
                p28Var.h = ut8.a(0.5f, 0.5f);
                p28Var.i = 0L;
                p28Var.y = null;
                p28Var.z = null;
                p28Var.b = null;
                return dj9.a;
            case 6:
                File file = (File) this.Y;
                synchronized (vo2.d) {
                    vo2.c.remove(file.getAbsolutePath());
                }
                return dj9.a;
            case 7:
                ((sv2) this.Y).t1();
                return dj9.a;
            case 8:
                gz2 gz2Var = (gz2) this.Y;
                Context context = gz2Var.X;
                String str = gz2Var.Y;
                or1 or1Var = new or1((byte) 13, z);
                or1Var.Y = null;
                fz2 fz2Var = new fz2(context, str, or1Var, gz2Var.Z);
                fz2Var.setWriteAheadLoggingEnabled(gz2Var.i0);
                return fz2Var;
            case 9:
                Boolean bool = (Boolean) ((j12) this.Y).getValue();
                bool.getClass();
                return bool;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return (p08) this.Y;
            case DictionaryEntry.READING /* 11 */:
                Context context2 = ((dk3) this.Y).a;
                double d = 0.2d;
                try {
                    Object systemService = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    if (((ActivityManager) systemService).isLowRamDevice()) {
                        d = 0.15d;
                    }
                } catch (Exception unused) {
                }
                if (0.0d > d || d > 1.0d) {
                    qi0.n("percent must be in the range [0.0, 1.0].");
                    return null;
                }
                jd1 jd1Var = new jd1((byte) 7);
                try {
                    Object systemService2 = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService2.getClass();
                    ActivityManager activityManager = (ActivityManager) systemService2;
                    largeMemoryClass = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                } catch (Exception unused2) {
                    largeMemoryClass = 256;
                }
                return new s77(new yp((long) (d * largeMemoryClass * 1048576), jd1Var), jd1Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return Float.valueOf(ut8.l(((im1) this.Y).H()));
            case 13:
                Object systemService3 = ((View) ((eq) this.Y).Y).getContext().getSystemService("input_method");
                systemService3.getClass();
                return (InputMethodManager) systemService3;
            case 14:
                Object systemService4 = ((View) ((yq3) this.Y).Y).getContext().getSystemService("input_method");
                systemService4.getClass();
                return (InputMethodManager) systemService4;
            case 15:
                AuvalysDatabase_Impl auvalysDatabase_Impl = ((gu3) this.Y).a;
                return Boolean.valueOf(!auvalysDatabase_Impl.i() || auvalysDatabase_Impl.k());
            case 16:
                ArrayList arrayList = (ArrayList) this.Y;
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    arrayList2.add(n72.d0((xb8) obj));
                }
                return arrayList2;
            case 17:
                t74 t74Var = ((p74) this.Y).K0;
                t74Var.p.E0 = true;
                oz4 oz4Var = t74Var.q;
                if (oz4Var != null) {
                    oz4Var.y0 = true;
                }
                return dj9.a;
            case 18:
                v74 v74Var = (v74) this.Y;
                if (!((Boolean) v74Var.g.getValue()).booleanValue() && (fg1Var = v74Var.c) != null) {
                    fg1Var.l();
                }
                return dj9.a;
            case 19:
                g42 g42Var = ((ga4) this.Y).j;
                if (g42Var != null) {
                    y12.i0(g42Var);
                }
                return dj9.a;
            case 20:
                return new BaseInputConnection(((tc4) this.Y).a, false);
            case 21:
                v55 v55Var = (v55) ((ii4) this.Y).a.Y;
                if (!v55Var.Y) {
                    if (v55Var.Z) {
                        rt6.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    v55Var.a();
                    v55Var.Z = true;
                }
                return dj9.a;
            case 22:
                ((dx0) this.Y).a.setValue(Boolean.valueOf(!((Boolean) r8.getValue()).booleanValue()));
                return dj9.a;
            case 23:
                u45 u45Var = (u45) this.Y;
                return new g76(Long.valueOf(u45Var.a.h()), Long.valueOf(u45Var.c.h()));
            case 24:
                MainActivity mainActivity = (MainActivity) this.Y;
                int i2 = MainActivity.B0;
                mainActivity.moveTaskToBack(true);
                return dj9.a;
            case 25:
                v65 v65Var = (v65) this.Y;
                if (v65Var.w0.h() <= v65Var.x0.h()) {
                    return null;
                }
                ((t65) v65Var.C0.getValue()).getClass();
                return Float.valueOf(v65Var.r1() + r0.h());
            case 26:
                b57 b57Var = (b57) this.Y;
                if (b57Var.c) {
                    b57Var.e.a();
                }
                return dj9.a;
            case 27:
                return ((ju5) this.Y).d;
            case 28:
                return ((nu5) this.Y).r1();
            default:
                return (k77) ((p77) this.Y).a.e.getValue();
        }
    }
}
