package defpackage;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x4a implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ x4a(byte b) {
        this.X = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        String str;
        CaptureResult captureResult;
        li liVar;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                w86 w86Var = (w86) obj;
                w86Var.getClass();
                hl3 hl3Var = y4a.a;
                y4a.b(w86Var, 8.0f, 12.0f, 3.5f);
                w86Var.j(11.5f, 12.0f);
                w86Var.f(20.0f);
                w86Var.j(17.0f, 12.0f);
                w86Var.m(15.0f);
                w86Var.j(20.0f, 12.0f);
                w86Var.m(14.5f);
                return dj9Var;
            case 1:
                w86 w86Var2 = (w86) obj;
                um2.q(w86Var2, 12.0f, 5.0f, 19.0f);
                w86Var2.j(5.0f, 12.0f);
                w86Var2.f(19.0f);
                return dj9Var;
            case 2:
                w86 w86Var3 = (w86) obj;
                w86Var3.getClass();
                hl3 hl3Var2 = y4a.a;
                y4a.b(w86Var3, 12.0f, 12.0f, 8.0f);
                w86Var3.j(4.0f, 12.0f);
                w86Var3.f(20.0f);
                w86Var3.j(12.0f, 4.0f);
                w86Var3.d(9.6f, 6.4f, 9.6f, 17.6f, 12.0f, 20.0f);
                w86Var3.d(14.4f, 17.6f, 14.4f, 6.4f, 12.0f, 4.0f);
                return dj9Var;
            case 3:
                w86 w86Var4 = (w86) obj;
                w86Var4.getClass();
                w86Var4.j(4.6f, 12.0f);
                w86Var4.b(7.4f, 7.4f, true, false, 2.2f, -5.3f);
                w86Var4.j(4.4f, 4.8f);
                w86Var4.m(8.4f);
                w86Var4.f(8.0f);
                w86Var4.j(12.0f, 8.0f);
                w86Var4.m(12.4f);
                w86Var4.h(14.8f, 14.2f);
                return dj9Var;
            case 4:
                w86 w86Var5 = (w86) obj;
                um2.w(w86Var5, 4.5f, 6.0f, 19.5f);
                w86Var5.j(7.5f, 12.0f);
                fo0.x(w86Var5, 16.5f, 10.5f, 18.0f, 13.5f);
                return dj9Var;
            case 5:
                w86 w86Var6 = (w86) obj;
                um2.w(w86Var6, 5.0f, 6.5f, 19.0f);
                w86Var6.j(5.0f, 12.0f);
                fo0.x(w86Var6, 19.0f, 5.0f, 17.5f, 19.0f);
                return dj9Var;
            case 6:
                w86 w86Var7 = (w86) obj;
                w86Var7.getClass();
                hl3 hl3Var3 = y4a.a;
                y4a.d(w86Var7);
                return dj9Var;
            case 7:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                return dj9Var;
            case 8:
                u5a u5aVar = (u5a) obj;
                u5aVar.getClass();
                return u5aVar.b ? 0 : 1;
            case 9:
                u5a u5aVar2 = (u5a) obj;
                u5aVar2.getClass();
                List list = x5a.b;
                String str2 = u5aVar2.a;
                Iterator it = x5a.b.iterator();
                int size = 0;
                while (true) {
                    if (it.hasNext()) {
                        List list2 = (List) it.next();
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (rp8.R(str2, (String) it2.next(), false)) {
                                }
                            }
                        }
                        size++;
                    } else {
                        size = -1;
                    }
                }
                if (size < 0) {
                    size = x5a.b.size();
                }
                return Integer.valueOf(size);
            case DictionaryEntry.BASE_FORM /* 10 */:
                u5a u5aVar3 = (u5a) obj;
                u5aVar3.getClass();
                return Double.valueOf(-u5aVar3.c);
            case DictionaryEntry.READING /* 11 */:
                ((y5a) obj).getClass();
                return Boolean.TRUE;
            default:
                en0 en0Var = (en0) obj;
                en0Var.getClass();
                if (Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                tj9 tj9Var = en0Var instanceof tj9 ? (tj9) en0Var : null;
                if (tj9Var == null || (liVar = (li) tj9Var.e(li.class)) == null) {
                    str = (tj9Var == null || (captureResult = (CaptureResult) tj9Var.e(CaptureResult.class)) == null) ? null : (String) captureResult.get(CaptureResult.LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID);
                    if (str == null) {
                        CaptureResult captureResultM = en0Var.m();
                        str = captureResultM != null ? (String) captureResultM.get(CaptureResult.LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID) : null;
                    }
                } else {
                    CaptureResult.Key key = CaptureResult.LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID;
                    key.getClass();
                    str = (String) liVar.X.get(key);
                    if (str == null) {
                    }
                }
                if (str == null || str.length() == 0) {
                    return null;
                }
                return str;
        }
    }
}
