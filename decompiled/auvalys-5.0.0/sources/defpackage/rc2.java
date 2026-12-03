package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rc2 extends qc2 {
    @Override // defpackage.pc2, defpackage.nc2
    public void b(yw8 yw8Var, yw8 yw8Var2, Window window, View view, boolean z, boolean z2) {
        yw8Var.getClass();
        yw8Var2.getClass();
        window.getClass();
        view.getClass();
        int i = 0;
        lo8.g(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int iA = yw8Var.a(z);
        int iA2 = yw8Var2.a(z2);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int i2 = 0;
            while (true) {
                if ((i2 < viewGroup.getChildCount() ? 1 : i) != 0) {
                    int i3 = i2 + 1;
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    Object tag = childAt.getTag();
                    if (tag instanceof List) {
                        List list = (List) tag;
                        if (list.size() == 4 && (list.get(i) instanceof a91)) {
                            for (Object obj : (Iterable) tag) {
                                if ((obj instanceof a91 ? (a91) obj : null) != null) {
                                    a91 a91Var = (a91) obj;
                                    byte b = a91Var.a;
                                    rz6 rz6Var = a91Var.b;
                                    ColorDrawable colorDrawable = a91Var.f;
                                    if (b == 1) {
                                        a91Var.g = true;
                                        if (a91Var.h != iA2) {
                                            a91Var.h = iA2;
                                            colorDrawable.setColor(iA2);
                                            rz6Var.e = colorDrawable;
                                            ya4 ya4Var = rz6Var.i;
                                            if (ya4Var != null) {
                                                ((View) ya4Var.Y).setBackground(colorDrawable);
                                            }
                                        }
                                    } else if (b == 2) {
                                        a91Var.g = true;
                                        if (a91Var.h != iA) {
                                            a91Var.h = iA;
                                            colorDrawable.setColor(iA);
                                            rz6Var.e = colorDrawable;
                                            ya4 ya4Var2 = rz6Var.i;
                                            if (ya4Var2 != null) {
                                                ((View) ya4Var2.Y).setBackground(colorDrawable);
                                            }
                                        }
                                    } else if (b == 4) {
                                        a91Var.g = true;
                                        if (a91Var.h != iA2) {
                                            a91Var.h = iA2;
                                            colorDrawable.setColor(iA2);
                                            rz6Var.e = colorDrawable;
                                            ya4 ya4Var3 = rz6Var.i;
                                            if (ya4Var3 != null) {
                                                ((View) ya4Var3.Y).setBackground(colorDrawable);
                                            }
                                        }
                                    } else if (b == 8) {
                                        a91Var.g = true;
                                        if (a91Var.h != iA2) {
                                            a91Var.h = iA2;
                                            colorDrawable.setColor(iA2);
                                            rz6Var.e = colorDrawable;
                                            ya4 ya4Var4 = rz6Var.i;
                                            if (ya4Var4 != null) {
                                                ((View) ya4Var4.Y).setBackground(colorDrawable);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i2 = i3;
                    i = 0;
                } else if (iA != 0 || iA2 != 0) {
                    List listZ = r55.Z(new a91(2, iA), new a91(1, iA2), new a91(4, iA2), new a91(8, iA2));
                    tz6 tz6Var = new tz6(((ViewGroup) view).getContext(), listZ);
                    tz6Var.setTag(listZ);
                    viewGroup.addView(tz6Var);
                }
            }
        }
        window.setNavigationBarContrastEnforced(yw8Var2.c == 0);
        tc7 tc7Var = new tc7(view);
        int i4 = Build.VERSION.SDK_INT;
        c0a e0aVar = i4 >= 35 ? new e0a(window, tc7Var, (byte) 1) : i4 >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0);
        e0aVar.q(!z);
        e0aVar.p(!z2);
    }
}
