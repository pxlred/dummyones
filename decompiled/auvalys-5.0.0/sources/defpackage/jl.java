package defpackage;

import android.R;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jl {
    public final kl a;
    public final hl b;
    public final hl c;
    public final View d;

    public jl(kl klVar, hl hlVar, hl hlVar2, View view) {
        this.a = klVar;
        this.b = hlVar;
        this.c = hlVar2;
        this.d = view;
    }

    public final boolean a(Menu menu) {
        int i;
        v39 v39Var = (v39) this.b.a();
        final byte b = 0;
        if (tt3.o0(v39Var, null)) {
            return false;
        }
        menu.clear();
        List list = v39Var.a;
        int size = list.size();
        final byte b2 = 1;
        int i2 = 0;
        int i3 = 1;
        int i4 = 1;
        while (i2 < size) {
            u39 u39Var = (u39) list.get(i2);
            if (u39Var instanceof c49) {
                i = i3 + 1;
                Object obj = u39Var.a;
                final c49 c49Var = (c49) u39Var;
                MenuItem menuItemAdd = menu.add(i4, tt3.o0(obj, sg0.s) ? R.id.cut : tt3.o0(obj, sg0.t) ? R.id.copy : tt3.o0(obj, sg0.u) ? R.id.paste : tt3.o0(obj, sg0.v) ? R.id.selectAll : tt3.o0(obj, sg0.w) ? R.id.autofill : i3, i3, c49Var.b);
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: il
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        byte b3 = b;
                        Object obj2 = this;
                        Object obj3 = c49Var;
                        switch (b3) {
                            case 0:
                                ((c49) obj3).d.b(((jl) obj2).a);
                                break;
                            default:
                                Context context = (Context) obj3;
                                TextClassification textClassification = (TextClassification) obj2;
                                String text = textClassification.getText();
                                yr8.i(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                                break;
                        }
                        return true;
                    }
                });
            } else {
                if (u39Var instanceof i49) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        i = i3 + 1;
                        final Context context = this.d.getContext();
                        i49 i49Var = (i49) u39Var;
                        final TextClassification textClassification = i49Var.b;
                        int i5 = i49Var.c;
                        Drawable drawable = i49Var.d;
                        if (i5 < 0) {
                            MenuItem menuItemAdd2 = menu.add(R.id.textAssist, R.id.textAssist, i3, textClassification.getLabel());
                            menuItemAdd2.setShowAsAction(2);
                            menuItemAdd2.setIcon(drawable);
                            menuItemAdd2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: il
                                @Override // android.view.MenuItem.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) {
                                    byte b3 = b2;
                                    Object obj2 = textClassification;
                                    Object obj3 = context;
                                    switch (b3) {
                                        case 0:
                                            ((c49) obj3).d.b(((jl) obj2).a);
                                            break;
                                        default:
                                            Context context2 = (Context) obj3;
                                            TextClassification textClassification2 = (TextClassification) obj2;
                                            String text = textClassification2.getText();
                                            yr8.i(PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification2.getIntent(), 201326592));
                                            break;
                                    }
                                    return true;
                                }
                            });
                        } else {
                            byte b3 = i5 == 0 ? (byte) 1 : b;
                            final RemoteAction remoteAction = (RemoteAction) textClassification.getActions().get(i5);
                            MenuItem menuItemAdd3 = menu.add(R.id.textAssist, b3 != 0 ? (byte) 16908353 : b, i3, remoteAction.getTitle());
                            menuItemAdd3.setShowAsAction(b3 == 0 ? 0 : 2);
                            if (drawable != null) {
                                menuItemAdd3.setIcon(drawable);
                            }
                            menuItemAdd3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: d89
                                @Override // android.view.MenuItem.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) {
                                    yr8.i(remoteAction.getActionIntent());
                                    return true;
                                }
                            });
                        }
                    }
                } else if (u39Var instanceof g49) {
                    i4++;
                }
                i2++;
                b = 0;
            }
            i3 = i;
            i2++;
            b = 0;
        }
        return true;
    }
}
