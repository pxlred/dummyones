package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vw8 extends d71 {
    public final HashMap Z;
    public final /* synthetic */ xw8 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw8(xw8 xw8Var) {
        super(0);
        this.h0 = xw8Var;
        this.Z = new HashMap();
    }

    @Override // defpackage.d71
    public final void e(hz9 hz9Var) {
        ArrayList arrayList = this.h0.b;
        if ((hz9Var.a.d() & 519) != 0) {
            this.Z.remove(hz9Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                sz6 sz6Var = (sz6) arrayList.get(size);
                int i = sz6Var.e;
                boolean z = i > 0;
                int i2 = i - 1;
                sz6Var.e = i2;
                if (z && i2 == 0) {
                    sz6Var.c();
                }
            }
        }
    }

    @Override // defpackage.d71
    public final void f(hz9 hz9Var) {
        ArrayList arrayList = this.h0.b;
        if ((hz9Var.a.d() & 519) != 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((sz6) arrayList.get(size)).e++;
            }
        }
    }

    @Override // defpackage.d71
    public final b0a g(b0a b0aVar, List list) {
        ArrayList arrayList = this.h0.b;
        RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
        int i = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            hz9 hz9Var = (hz9) list.get(size);
            Integer num = (Integer) this.Z.get(hz9Var);
            if (num != null) {
                int iIntValue = num.intValue();
                float fA = hz9Var.a.a();
                if ((iIntValue & 1) != 0) {
                    rectF.left = fA;
                }
                if ((iIntValue & 2) != 0) {
                    rectF.top = fA;
                }
                if ((iIntValue & 4) != 0) {
                    rectF.right = fA;
                }
                if ((iIntValue & 8) != 0) {
                    rectF.bottom = fA;
                }
                i |= iIntValue;
            }
        }
        lr3 lr3VarB = lr3.b(b0aVar.a.i(519), b0aVar.a.i(64));
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            sz6 sz6Var = (sz6) arrayList.get(size2);
            lr3 lr3Var = sz6Var.d;
            ArrayList arrayList2 = sz6Var.a;
            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                a91 a91Var = (a91) arrayList2.get(size3);
                byte b = a91Var.a;
                if ((b & i) != 0) {
                    rz6 rz6Var = a91Var.b;
                    if (!rz6Var.d) {
                        rz6Var.d = true;
                        ya4 ya4Var = rz6Var.i;
                        if (ya4Var != null) {
                            ((View) ya4Var.Y).setVisibility(0);
                        }
                    }
                    if (b == 1) {
                        int i2 = lr3Var.a;
                        if (i2 > 0) {
                            a91Var.b(lr3VarB.a / i2);
                        }
                        a91Var.a(rectF.left);
                    } else if (b == 2) {
                        int i3 = lr3Var.b;
                        if (i3 > 0) {
                            a91Var.b(lr3VarB.b / i3);
                        }
                        a91Var.a(rectF.top);
                    } else if (b == 4) {
                        int i4 = lr3Var.c;
                        if (i4 > 0) {
                            a91Var.b(lr3VarB.c / i4);
                        }
                        a91Var.a(rectF.right);
                    } else if (b == 8) {
                        int i5 = lr3Var.d;
                        if (i5 > 0) {
                            a91Var.b(lr3VarB.d / i5);
                        }
                        a91Var.a(rectF.bottom);
                    }
                }
            }
        }
        return b0aVar;
    }

    @Override // defpackage.d71
    public final ka4 h(hz9 hz9Var, ka4 ka4Var) {
        if ((hz9Var.a.d() & 519) != 0) {
            lr3 lr3Var = (lr3) ka4Var.Z;
            lr3 lr3Var2 = (lr3) ka4Var.Y;
            int i = lr3Var.a != lr3Var2.a ? 1 : 0;
            if (lr3Var.b != lr3Var2.b) {
                i |= 2;
            }
            if (lr3Var.c != lr3Var2.c) {
                i |= 4;
            }
            if (lr3Var.d != lr3Var2.d) {
                i |= 8;
            }
            this.Z.put(hz9Var, Integer.valueOf(i));
        }
        return ka4Var;
    }
}
