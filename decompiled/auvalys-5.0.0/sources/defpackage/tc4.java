package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tc4 {
    public final View a;
    public final yq3 b;
    public rc4 e;
    public b69 f;
    public cu9 g;
    public Rect l;
    public final mc4 m;
    public h13 c = new sc4(0);
    public h13 d = new sc4(1);
    public h69 h = new h69(q79.b, 4, "");
    public ol3 i = ol3.g;
    public final ArrayList j = new ArrayList();
    public final g84 k = q42.I(fc4.Y, new il1(this, 20));

    public tc4(View view, k89 k89Var, yq3 yq3Var) {
        this.a = view;
        this.b = yq3Var;
        this.m = new mc4(k89Var, yq3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5 A[PHI: r15
      0x00a5: PHI (r15v5 int) = (r15v0 int), (r15v4 int) binds: [B:36:0x00a3, B:48:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kc7 a(EditorInfo editorInfo) {
        int i;
        int i2;
        h69 h69Var = this.h;
        String str = h69Var.a.Y;
        long j = h69Var.b;
        ol3 ol3Var = this.i;
        int i3 = ol3Var.e;
        int i4 = ol3Var.d;
        boolean z = ol3Var.a;
        int i5 = 3;
        if (i3 == 1) {
            i = z ? 6 : 0;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                qi0.p("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        vw4 vw4Var = ol3Var.f;
        if (tt3.o0(vw4Var, vw4.Z)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(j81.r0(vw4Var, 10));
            Iterator it = vw4Var.X.iterator();
            while (it.hasNext()) {
                arrayList.add(((uw4) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        if (i4 == 1) {
            i2 = 1;
        } else if (i4 == 2) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i2 = 1;
        } else if (i4 == 3) {
            i2 = 2;
        } else if (i4 == 4) {
            i2 = i5;
        } else {
            i2 = 17;
            if (i4 != 5) {
                if (i4 == 6) {
                    i2 = 33;
                } else if (i4 == 7) {
                    i2 = 129;
                } else {
                    i5 = 18;
                    if (i4 != 8) {
                        if (i4 == 9) {
                            i2 = 8194;
                        } else if (i4 == 10) {
                            i2 = 145;
                        } else if (i4 == 11) {
                            i2 = 113;
                        } else if (i4 == 12) {
                            i2 = 97;
                        } else if (i4 == 13) {
                            i2 = 49;
                        } else if (i4 == 14) {
                            i2 = 65;
                        } else if (i4 == 15) {
                            i2 = 81;
                        } else if (i4 == 16) {
                            i2 = 177;
                        } else if (i4 == 17) {
                            i2 = 193;
                        } else if (i4 == 18) {
                            i2 = 4;
                        } else {
                            i2 = 20;
                            if (i4 != 19) {
                                if (i4 == 20) {
                                    i2 = 36;
                                } else if (i4 == 21) {
                                    i2 = 4098;
                                } else if (i4 == 22) {
                                    i2 = 12290;
                                } else if (i4 == 23) {
                                    i2 = 8210;
                                } else if (i4 == 24) {
                                    i2 = 4114;
                                } else {
                                    if (i4 != 25) {
                                        qi0.p("Invalid Keyboard Type");
                                        return null;
                                    }
                                    i2 = 12306;
                                }
                            }
                        }
                    }
                }
            }
        }
        editorInfo.inputType = i2;
        if (!z && (i2 & 15) == 1) {
            i2 |= 131072;
            editorInfo.inputType = i2;
            if (ol3Var.e == 1) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((i2 & 15) == 1) {
            int i6 = ol3Var.b;
            if (i6 == 1) {
                i2 |= 4096;
                editorInfo.inputType = i2;
            } else if (i6 == 2) {
                i2 |= 8192;
                editorInfo.inputType = i2;
            } else if (i6 == 3) {
                i2 |= 16384;
                editorInfo.inputType = i2;
            }
            if (ol3Var.c) {
                i2 |= 32768;
                editorInfo.inputType = i2;
            }
            if (Build.VERSION.SDK_INT >= 37) {
                editorInfo.inputType = 2097152 | i2;
            }
        }
        int i7 = q79.c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        n62.V(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (!lq8.a || i4 == 7 || i4 == 10 || i4 == 8 || i4 == 23 || i4 == 24 || i4 == 25) {
            if (Build.VERSION.SDK_INT >= 35) {
                bd2.a(editorInfo, false);
            }
            Bundle bundle = editorInfo.extras;
            if (bundle == null) {
                bundle = new Bundle();
                editorInfo.extras = bundle;
            }
            bundle.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        } else {
            if (Build.VERSION.SDK_INT >= 35) {
                bd2.a(editorInfo, true);
            }
            Bundle bundle2 = editorInfo.extras;
            if (bundle2 == null) {
                bundle2 = new Bundle();
                editorInfo.extras = bundle2;
            }
            bundle2.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
            editorInfo.setSupportedHandwritingGestures(r55.Z(zi.j(), zi.y(), zi.v(), zi.x(), zi.z(), zi.A(), zi.B()));
            editorInfo.setSupportedHandwritingGesturePreviews(rt.i1(new Class[]{zi.j(), zi.y(), zi.v(), zi.x()}));
        }
        nc4 nc4Var = oc4.a;
        if (qd2.d()) {
            qd2.a().g(editorInfo);
        }
        kc7 kc7Var = new kc7(this.h, new or1((Object) this, (byte) 27), this.i.c, this.e, this.f, this.g);
        this.j.add(new WeakReference(kc7Var));
        return kc7Var;
    }
}
