package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sz6 {
    public final ArrayList a = new ArrayList();
    public final xw8 b;
    public lr3 c;
    public lr3 d;
    public int e;
    public boolean f;

    public sz6(xw8 xw8Var, ArrayList arrayList) {
        lr3 lr3Var = lr3.e;
        this.c = lr3Var;
        this.d = lr3Var;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = xw8Var.b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            lr3 lr3Var2 = xw8Var.c;
            lr3 lr3Var3 = xw8Var.d;
            this.c = lr3Var2;
            this.d = lr3Var3;
            c();
            b(xw8Var.e);
        }
        this.b = xw8Var;
    }

    public final void a(List list, boolean z) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a91 a91Var = (a91) list.get(i);
            a91Var.getClass();
            if (true == z) {
                sz6 sz6Var = a91Var.e;
                if (sz6Var != null) {
                    throw new IllegalStateException(a91Var + " (" + (i + 1) + "/" + size + ") is already controlled by " + sz6Var + " but is still added to " + this);
                }
                a91Var.e = this;
                this.a.add(a91Var);
            }
        }
    }

    public final void b(int i) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a91 a91Var = (a91) arrayList.get(size);
            if (!a91Var.g) {
                ColorDrawable colorDrawable = a91Var.f;
                if (a91Var.h != i) {
                    a91Var.h = i;
                    colorDrawable.setColor(i);
                    rz6 rz6Var = a91Var.b;
                    rz6Var.e = colorDrawable;
                    ya4 ya4Var = rz6Var.i;
                    if (ya4Var != null) {
                        ((View) ya4Var.Y).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i;
        lr3 lr3VarC;
        ArrayList arrayList = this.a;
        lr3 lr3Var = lr3.e;
        lr3 lr3VarA = lr3Var;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a91 a91Var = (a91) arrayList.get(size);
            lr3 lr3Var2 = this.c;
            lr3 lr3Var3 = this.d;
            a91Var.c = lr3Var2;
            rz6 rz6Var = a91Var.b;
            a91Var.d = lr3Var3;
            if (!rz6Var.c.equals(lr3VarA)) {
                rz6Var.c = lr3VarA;
                ya4 ya4Var = rz6Var.i;
                if (ya4Var != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ya4Var.X;
                    layoutParams.leftMargin = lr3VarA.a;
                    layoutParams.topMargin = lr3VarA.b;
                    layoutParams.rightMargin = lr3VarA.c;
                    layoutParams.bottomMargin = lr3VarA.d;
                    ((View) ya4Var.Y).setLayoutParams(layoutParams);
                }
            }
            byte b = a91Var.a;
            if (b == 1) {
                i = a91Var.c.a;
                int i2 = a91Var.d.a;
                if (rz6Var.a != i2) {
                    rz6Var.a = i2;
                    ya4 ya4Var2 = rz6Var.i;
                    if (ya4Var2 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ya4Var2.X;
                        layoutParams2.width = i2;
                        ((View) ya4Var2.Y).setLayoutParams(layoutParams2);
                    }
                }
                lr3VarC = lr3.c(i, 0, 0, 0);
            } else if (b == 2) {
                i = a91Var.c.b;
                int i3 = a91Var.d.b;
                if (rz6Var.b != i3) {
                    rz6Var.b = i3;
                    ya4 ya4Var3 = rz6Var.i;
                    if (ya4Var3 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ya4Var3.X;
                        layoutParams3.height = i3;
                        ((View) ya4Var3.Y).setLayoutParams(layoutParams3);
                    }
                }
                lr3VarC = lr3.c(0, i, 0, 0);
            } else if (b == 4) {
                i = a91Var.c.c;
                int i4 = a91Var.d.c;
                if (rz6Var.a != i4) {
                    rz6Var.a = i4;
                    ya4 ya4Var4 = rz6Var.i;
                    if (ya4Var4 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ya4Var4.X;
                        layoutParams4.width = i4;
                        ((View) ya4Var4.Y).setLayoutParams(layoutParams4);
                    }
                }
                lr3VarC = lr3.c(0, 0, i, 0);
            } else if (b != 8) {
                lr3VarC = lr3Var;
                i = 0;
            } else {
                i = a91Var.c.d;
                int i5 = a91Var.d.d;
                if (rz6Var.b != i5) {
                    rz6Var.b = i5;
                    ya4 ya4Var5 = rz6Var.i;
                    if (ya4Var5 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) ya4Var5.X;
                        layoutParams5.height = i5;
                        ((View) ya4Var5.Y).setLayoutParams(layoutParams5);
                    }
                }
                lr3VarC = lr3.c(0, 0, 0, i);
            }
            boolean z = i > 0;
            if (rz6Var.d != z) {
                rz6Var.d = z;
                ya4 ya4Var6 = rz6Var.i;
                if (ya4Var6 != null) {
                    ((View) ya4Var6.Y).setVisibility(z ? 0 : 8);
                }
            }
            float f = 0.0f;
            a91Var.a(i > 0 ? 1.0f : 0.0f);
            if (i > 0) {
                f = 1.0f;
            }
            a91Var.b(f);
            lr3VarA = lr3.a(lr3VarA, lr3VarC);
        }
    }
}
